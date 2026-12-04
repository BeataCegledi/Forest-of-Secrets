package fos.model;

/** Eine Energiequelle: Erreicht der Spieler sie, ist seine Energie wieder voll. */
public final class Power extends Element {

	/**
	 * Legt eine Energiequelle an.
	 *
	 * @param position Position auf dem Brett
	 */
	public Power(Position position) {
		super(position);
	}
}
