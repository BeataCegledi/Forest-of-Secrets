package fos.draw;

import java.awt.Graphics;
import java.awt.Point;

/** Alle Figuren, die das {@link Board} zeichnen kann. */
public enum Symbol implements Drawable {
	/** Ein Baum. */
	BAUM(Shapes::baum),
	/** Ein Apfel. */
	APFEL(Shapes::apfel),
	/** Ein Knochen. */
	KNOCHEN(Shapes::knochen),
	/** Ein Bogen. */
	BOGEN(Shapes::bogen),
	/** Ein Auto. */
	AUTO(Shapes::auto),
	/** Ein Schloss. */
	SCHLOSS(Shapes::schloss),
	/** Eine Kette. */
	KETTE(Shapes::kette),
	/** Eine Münze. */
	MUENZE(Shapes::muenze),
	/** Eine Krone. */
	KRONE(Shapes::krone),
	/** Ein Diamant. */
	DIAMANT(Shapes::diamant),
	/** Ein Hund. */
	HUND(Shapes::hund),
	/** Eine Tankstelle. */
	TANKSTELLE(Shapes::tankstelle),
	/** Ein Herz. */
	HERZ(Shapes::herz),
	/** Ein Ring. */
	RING(Shapes::ring),
	/** Ein Schwert. */
	SCHWERT(Shapes::schwert);

	/** Die Zeichenmethode der Figur. */
	private final Drawable shape;

	/**
	 * Legt ein Symbol an.
	 *
	 * @param shape die Zeichenmethode
	 */
	Symbol(Drawable shape) {
		this.shape = shape;
	}

	@Override
	public void draw(Graphics g, Point position) {
		shape.draw(g, position);
	}
}
