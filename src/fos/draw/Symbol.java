package fos.draw;

import java.awt.Graphics;
import java.awt.Point;

/** Alle Figuren, die das {@link Board} zeichnen kann. */
public enum Symbol implements Drawable {
	BAUM(Shapes::baum),
	APFEL(Shapes::apfel),
	KNOCHEN(Shapes::knochen),
	BOGEN(Shapes::bogen),
	AUTO(Shapes::auto),
	SCHLOSS(Shapes::schloss),
	KETTE(Shapes::kette),
	MUENZE(Shapes::muenze),
	KRONE(Shapes::krone),
	DIAMANT(Shapes::diamant),
	HUND(Shapes::hund),
	TANKSTELLE(Shapes::tankstelle),
	HERZ(Shapes::herz),
	RING(Shapes::ring),
	SCHWERT(Shapes::schwert);

	private final Drawable shape;

	Symbol(Drawable shape) {
		this.shape = shape;
	}

	@Override
	public void draw(Graphics g, Point position) {
		shape.draw(g, position);
	}
}
