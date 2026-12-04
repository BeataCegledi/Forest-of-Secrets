package fos.model;

/**
 * Rasterposition auf dem Spielbrett (Spalte und Zeile, jeweils 0 bis {@link #SIZE} - 1).
 *
 * @param col Spalte
 * @param row Zeile
 */
public record Position(int col, int row) {

	/** Kantenlänge einer Zelle in Pixeln. */
	public static final int CELL = 30;

	/** Anzahl der Zellen pro Seite. */
	public static final int SIZE = 15;

	/**
	 * Verschiebt diese Position.
	 *
	 * @param delta Verschiebung in Zellen
	 * @return die neue, verschobene Position
	 */
	public Position plus(Position delta) {
		return new Position(col + delta.col, row + delta.row);
	}

	/**
	 * x-Koordinate der linken oberen Zellenecke in Pixeln.
	 *
	 * @return x in Pixeln
	 */
	public int toPixelX() {
		return col * CELL;
	}

	/**
	 * y-Koordinate der linken oberen Zellenecke in Pixeln.
	 *
	 * @return y in Pixeln
	 */
	public int toPixelY() {
		return row * CELL;
	}
}
