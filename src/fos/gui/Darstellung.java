package fos.gui;

import fos.draw.Symbol;
import fos.model.Element;
import fos.model.Power;
import fos.model.Schatz;
import fos.model.Schloss;
import fos.model.Spieler;

/** Ordnet den Spielobjekten ihr {@link Symbol} zu. Nur hier treffen Model und Zeichnen aufeinander. */
public final class Darstellung {

	/** Nicht instanziierbar. */
	private Darstellung() {
	}

	/**
	 * Das aktuelle Aussehen eines Elements: Schätze und Schloss bleiben Bäume, bis
	 * sie gefunden sind; die Energiequelle passt zur Spielfigur.
	 *
	 * @param element das Spielobjekt
	 * @param spielerArt die Spielfigur
	 * @return das passende Symbol
	 */
	public static Symbol symbol(Element element, Spieler.Art spielerArt) {
		return switch (element) {
		case Schatz s -> s.isFound() ? symbol(s.getArt()) : Symbol.BAUM;
		case Schloss s -> s.isFound() ? Symbol.SCHLOSS : Symbol.BAUM;
		case Power _ -> powerSymbol(spielerArt);
		};
	}

	/**
	 * Das Symbol eines gefundenen Schatzes.
	 *
	 * @param art Art des Schatzes
	 * @return das passende Symbol
	 */
	public static Symbol symbol(Schatz.Art art) {
		return switch (art) {
		case APFEL -> Symbol.APFEL;
		case BOGEN -> Symbol.BOGEN;
		case KETTE -> Symbol.KETTE;
		case MUENZE -> Symbol.MUENZE;
		case KRONE -> Symbol.KRONE;
		case DIAMANT -> Symbol.DIAMANT;
		case HERZ -> Symbol.HERZ;
		case RING -> Symbol.RING;
		case SCHWERT -> Symbol.SCHWERT;
		};
	}

	/**
	 * Das Symbol der Spielfigur.
	 *
	 * @param art Art der Spielfigur
	 * @return das passende Symbol
	 */
	public static Symbol symbol(Spieler.Art art) {
		return switch (art) {
		case AUTO -> Symbol.AUTO;
		case HUND -> Symbol.HUND;
		};
	}

	/**
	 * Das Symbol der Energiequelle (Tankstelle oder Knochen).
	 *
	 * @param spielerArt die Spielfigur
	 * @return das passende Symbol
	 */
	private static Symbol powerSymbol(Spieler.Art spielerArt) {
		return switch (spielerArt) {
		case AUTO -> Symbol.TANKSTELLE;
		case HUND -> Symbol.KNOCHEN;
		};
	}
}
