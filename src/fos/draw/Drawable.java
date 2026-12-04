package fos.draw;

import java.awt.Graphics;
import java.awt.Point;

/** Etwas, das sich in eine Zelle des {@link Board} zeichnen lässt. */
@FunctionalInterface
public interface Drawable {

	/**
	 * Zeichnet in die 30x30-Zelle, deren linke obere Ecke {@code position} ist.
	 *
	 * @param g Grafikkontext
	 * @param position linke obere Ecke der Zelle
	 */
	void draw(Graphics g, Point position);
}
