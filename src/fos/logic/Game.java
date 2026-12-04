package fos.logic;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

import fos.model.Direction;
import fos.model.Element;
import fos.model.Position;
import fos.model.Power;
import fos.model.Schatz;
import fos.model.Schloss;
import fos.model.Spieler;

/** Die Spiellogik: verteilt die Elemente zufällig und wertet jeden Zug aus. */
public class Game {

	/** Anzahl der im PRO-Modus gesuchten Schätze. */
	private static final int ANZAHL_GESUCHT = 5;
	/** Anzahl der Energiequellen. */
	private static final int ANZAHL_POWER = 3;

	/** Die Spielfigur. */
	private final Spieler spieler;
	/** Der Spielmodus. */
	private final GameMode mode;
	/** Alle Elemente auf dem Brett. */
	private final List<Element> elements = new ArrayList<>();
	/** Die bereits gefundenen Schätze. */
	private final List<Schatz> gefunden = new ArrayList<>();
	/** Die noch gesuchten Schätze (nur PRO-Modus). */
	private final Deque<Schatz> gesucht = new ArrayDeque<>();
	/** Das Schloss. */
	private Schloss schloss;
	/** Der Schatz des letzten Zugs in falscher Reihenfolge, sonst {@code null}. */
	private Schatz falscherSchatz;

	/**
	 * Startet ein neues Spiel und verteilt die Elemente.
	 *
	 * @param spieler die Spielfigur
	 * @param mode der Spielmodus
	 */
	public Game(Spieler spieler, GameMode mode) {
		this.spieler = spieler;
		this.mode = mode;
		placeElements();
	}

	/** Verteilt Schloss, Schätze und Energiequellen zufällig auf freie Zellen. */
	private void placeElements() {
		List<Position> freeCells = new ArrayList<>();
		for (int col = 0; col < Position.SIZE; col++) {
			for (int row = 0; row < Position.SIZE; row++) {
				freeCells.add(new Position(col, row));
			}
		}
		freeCells.remove(spieler.getPosition());
		Collections.shuffle(freeCells);

		int next = 0;
		schloss = new Schloss(freeCells.get(next++));
		elements.add(schloss);
		for (Schatz.Art art : Schatz.Art.values()) {
			elements.add(new Schatz(freeCells.get(next++), art));
		}
		for (int i = 0; i < ANZAHL_POWER; i++) {
			elements.add(new Power(freeCells.get(next++)));
		}

		if (mode == GameMode.PRO) {
			Collections.shuffle(elements);
			for (Element e : elements) {
				if (e instanceof Schatz schatz && gesucht.size() < ANZAHL_GESUCHT) {
					gesucht.add(schatz);
				}
			}
		}
	}

	/**
	 * Alle Elemente auf dem Brett.
	 *
	 * @return unveränderliche Kopie der Elemente
	 */
	public List<Element> getElements() {
		return List.copyOf(elements);
	}

	/**
	 * Die bereits gefundenen Schätze.
	 *
	 * @return unveränderliche Kopie in Fundreihenfolge
	 */
	public List<Schatz> getGefunden() {
		return List.copyOf(gefunden);
	}

	/**
	 * Die im PRO-Modus noch gesuchten Schätze in der vorgegebenen Reihenfolge.
	 *
	 * @return unveränderliche Kopie der gesuchten Schätze
	 */
	public List<Schatz> getGesucht() {
		return List.copyOf(gesucht);
	}

	/**
	 * Der Schatz, auf dem der letzte Zug in falscher Reihenfolge endete.
	 *
	 * @return der Schatz oder {@code null}
	 */
	public Schatz getFalscherSchatz() {
		return falscherSchatz;
	}

	/**
	 * Ob das Schloss gefunden wurde.
	 *
	 * @return {@code true}, wenn gefunden
	 */
	public boolean isCastleFound() {
		return schloss.isFound();
	}

	/**
	 * Ob das Spiel zu Ende ist (Schloss gefunden oder Energie leer).
	 *
	 * @return {@code true}, wenn das Spiel vorbei ist
	 */
	public boolean isGameOver() {
		return isCastleFound() || !spieler.hasEnergy();
	}

	/**
	 * Führt einen Zug aus und wertet ihn aus.
	 *
	 * @param dir Richtung des Zugs
	 * @return das Ergebnis des Zugs
	 */
	public MoveResult move(Direction dir) {
		falscherSchatz = null;
		if (isCastleFound()) {
			return MoveResult.CASTLE_FOUND;
		}
		if (!spieler.hasEnergy()) {
			return MoveResult.OUT_OF_ENERGY;
		}
		spieler.move(dir);
		for (Element element : elements) {
			if (element.getPosition().equals(spieler.getPosition())) {
				return betrete(element);
			}
		}
		return ohneFound();
	}

	/**
	 * Ergebnis eines Zugs ohne Fund.
	 *
	 * @return {@code MOVED} oder {@code OUT_OF_ENERGY}
	 */
	private MoveResult ohneFound() {
		return spieler.hasEnergy() ? MoveResult.MOVED : MoveResult.OUT_OF_ENERGY;
	}

	/**
	 * Wertet aus, was passiert, wenn der Spieler auf ein Element tritt.
	 *
	 * @param element das betretene Element
	 * @return das Ergebnis des Zugs
	 */
	private MoveResult betrete(Element element) {
		return switch (element) {
		case Schloss s -> {
			if (mode == GameMode.PRO && !gesucht.isEmpty()) {
				yield MoveResult.CASTLE_TOO_EARLY;
			}
			s.markFound();
			yield MoveResult.CASTLE_FOUND;
		}
		case Schatz s when s.isFound() -> ohneFound();
		case Schatz s -> {
			if (mode == GameMode.PRO && s != gesucht.peek()) {
				falscherSchatz = s;
				yield MoveResult.WRONG_ORDER;
			}
			s.markFound();
			gesucht.remove(s);
			gefunden.add(s);
			yield MoveResult.TREASURE_FOUND;
		}
		case Power _ -> {
			spieler.refuel();
			yield MoveResult.REFUELED;
		}
		};
	}
}
