package fos.logic;

/** Ergebnis eines Spielzugs mit der passenden Meldung für den Spieler. */
public enum MoveResult {
	MOVED("Weiter geht's."),
	TREASURE_FOUND("Schatz gefunden!"),
	WRONG_ORDER("Falsche Reihenfolge! Der Schatz bleibt im Baum."),
	CASTLE_TOO_EARLY("Das Schloss ist noch verschlossen. Finde zuerst alle Schätze!"),
	REFUELED("Energie wieder aufgetankt."),
	CASTLE_FOUND("Herzlichen Glückwunsch! Schloss gefunden!"),
	OUT_OF_ENERGY("Keine Energie mehr. Das Spiel ist vorbei.");

	private final String message;

	MoveResult(String message) {
		this.message = message;
	}

	public String message() {
		return message;
	}
}
