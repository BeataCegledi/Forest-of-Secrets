package fos.logic;

/**
 * NORMAL: Schätze in beliebiger Reihenfolge.
 * PRO: Die gesuchten Schätze müssen der Reihe nach gefunden werden, erst danach zählt das Schloss.
 */
public enum GameMode {
	/** Schätze in beliebiger Reihenfolge. */
	NORMAL,
	/** Schätze in vorgegebener Reihenfolge, erst danach das Schloss. */
	PRO
}
