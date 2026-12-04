package fos.draw;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JPanel;

/**
 * Die Zeichenfläche: Spielfeld mit Gitter und darunter die Schatzleiste. Alle
 * Koordinaten beziehen sich auf die Grundgröße {@value #BREITE}x{@value #HOEHE};
 * beim Vergrößern des Fensters wird proportional skaliert.
 */
public final class Board extends JPanel {

	private static final long serialVersionUID = 1L;

	public static final int BREITE = 455;
	public static final int HOEHE = 500;

	/** y-Koordinate für Figuren in der Schatzleiste. */
	public static final int LEISTE_Y = 457;

	private record Placed(Drawable shape, Point position) {
	}

	private final transient List<Placed> placed = new ArrayList<>();

	public Board() {
		setBackground(new Color(255, 255, 204));
		setPreferredSize(new Dimension(BREITE, HOEHE));
	}

	public void place(Drawable shape, int x, int y) {
		placed.add(new Placed(shape, new Point(x, y)));
		repaint();
	}

	public void wipe() {
		placed.clear();
		repaint();
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2d = (Graphics2D) g;
		double scale = Math.min(getWidth() / (double) BREITE, getHeight() / (double) HOEHE);
		g2d.scale(scale, scale);
		g2d.translate(2, 5);
		Shapes.gitter(g2d);
		for (Placed p : placed) {
			p.shape().draw(g2d, p.position());
		}
	}
}
