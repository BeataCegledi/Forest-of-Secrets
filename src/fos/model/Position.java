package fos.model;

/** Rasterposition auf dem Spielbrett (Spalte und Zeile, jeweils 0 bis {@link #SIZE} - 1). */
public record Position(int col, int row) {

	/** Kantenlänge einer Zelle in Pixeln. */
	public static final int CELL = 30;

	/** Anzahl der Zellen pro Seite. */
	public static final int SIZE = 15;

	public Position plus(Position delta) {
		return new Position(col + delta.col, row + delta.row);
	}

	public int toPixelX() {
		return col * CELL;
	}

	public int toPixelY() {
		return row * CELL;
	}
}
