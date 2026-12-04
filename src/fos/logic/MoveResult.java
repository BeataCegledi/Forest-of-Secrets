package fos.logic;

/** Ergebnis eines Spielzugs mit der passenden Meldung für den Spieler. */
public enum MoveResult {
	/** Normaler Schritt. */
	MOVED("Weiter geht's."),
	/** Ein Schatz wurde gefunden. */
	TREASURE_FOUND("Schatz gefunden!"),
	/** Ein Schatz wurde in falscher Reihenfolge betreten. */
	WRONG_ORDER("Falsche Reihenfolge! Der Schatz bleibt im Baum."),
	/** Das Schloss wurde zu früh betreten. */
	CASTLE_TOO_EARLY("Das Schloss ist noch verschlossen. Finde zuerst alle Schätze!"),
	/** Die Energie wurde aufgetankt. */
	REFUELED("Energie wieder aufgetankt."),
	/** Das Schloss wurde gefunden, das Spiel ist gewonnen. */
	CASTLE_FOUND("Herzlichen Glückwunsch! Schloss gefunden!"),
	/** Die Energie ist leer, das Spiel ist verloren. */
	OUT_OF_ENERGY("Keine Energie mehr. Das Spiel ist vorbei.");

	/** Meldung für den Spieler. */
	private final String message;

	/**
	 * Legt ein Ergebnis an.
	 *
	 * @param message Meldung für den Spieler
	 */
	MoveResult(String message) {
		this.message = message;
	}

	/**
	 * Meldung für den Spieler.
	 *
	 * @return die Meldung
	 */
	public String message() {
		return message;
	}
}
