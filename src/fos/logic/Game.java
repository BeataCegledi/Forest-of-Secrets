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

	private static final int ANZAHL_GESUCHT = 5;
	private static final int ANZAHL_POWER = 3;

	private final Spieler spieler;
	private final GameMode mode;
	private final List<Element> elements = new ArrayList<>();
	private final List<Schatz> gefunden = new ArrayList<>();
	private final Deque<Schatz> gesucht = new ArrayDeque<>();
	private Schloss schloss;
	private Schatz falscherSchatz;

	public Game(Spieler spieler, GameMode mode) {
		this.spieler = spieler;
		this.mode = mode;
		placeElements();
	}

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

	public List<Element> getElements() {
		return List.copyOf(elements);
	}

	public List<Schatz> getGefunden() {
		return List.copyOf(gefunden);
	}

	/** Die im PRO-Modus noch gesuchten Schätze in der vorgegebenen Reihenfolge. */
	public List<Schatz> getGesucht() {
		return List.copyOf(gesucht);
	}

	/** Der Schatz, auf dem der letzte Zug in falscher Reihenfolge endete, sonst {@code null}. */
	public Schatz getFalscherSchatz() {
		return falscherSchatz;
	}

	public boolean isCastleFound() {
		return schloss.isFound();
	}

	public boolean isGameOver() {
		return isCastleFound() || !spieler.hasEnergy();
	}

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

	private MoveResult ohneFound() {
		return spieler.hasEnergy() ? MoveResult.MOVED : MoveResult.OUT_OF_ENERGY;
	}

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
