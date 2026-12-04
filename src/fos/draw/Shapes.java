package fos.draw;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.Stroke;

/** Die Zeichenmethoden der Figuren, verwendet von {@link Symbol}. */
final class Shapes {

	/** Nicht instanziierbar. */
	private Shapes() {
	}

	/**
	 * Gitter, goldener Rahmen und Schatzleiste darunter.
	 *
	 * @param g Grafikkontext
	 */
	static void gitter(Graphics g) {
		g.setColor(new Color(150, 150, 150));
		for (int i = 1; i < 15; i++) {
			int j = 30 * i;
			g.drawLine(j, 0, j, 450);
			g.drawLine(0, j, 450, j);
		}
		Graphics2D g2 = (Graphics2D) g;
		Stroke oldStroke = g2.getStroke();
		g2.setColor(new Color(255, 240, 190));
		g2.fillRect(0, 455, 450, 35);
		g2.setColor(new Color(225, 200, 110));
		g2.setStroke(new BasicStroke(2));
		g2.drawRect(0, 0, 450, 450);
		g2.drawRect(0, 455, 450, 35);
		g2.setStroke(oldStroke);
	}

	/**
	 * Zeichnet einen Baum.
	 *
	 * @param g Grafikkontext
	 * @param position linke obere Ecke der Zelle
	 */
	static void baum(Graphics g, Point position) {
		int[] xPoints = {15, 18, 16, 22, 16, 24, 16, 26, 16, 16, 14, 14, 4, 14, 6, 14, 8, 14, 11};
		int[] yPoints = {4, 7, 7, 12, 12, 17, 17, 22, 22, 25, 25, 22, 22, 17, 17, 12, 12, 7, 7};
		int nPoints = xPoints.length;
		verschiebe(xPoints, yPoints, position);
		g.setColor(new Color(0, 100, 0));
		g.fillPolygon(xPoints, yPoints, nPoints);
	}

	/**
	 * Zeichnet einen Apfel.
	 *
	 * @param g Grafikkontext
	 * @param position linke obere Ecke der Zelle
	 */
	static void apfel(Graphics g, Point position) {
		g.setColor(Color.RED);
		g.fillOval(position.x + 6, position.y + 10, 20, 16);
		g.setColor(new Color(0, 96, 0));
		g.drawLine(position.x + 15, position.y + 10, position.x + 18, position.y + 6);
	}

	/**
	 * Zeichnet einen Knochen.
	 *
	 * @param g Grafikkontext
	 * @param position linke obere Ecke der Zelle
	 */
	static void knochen(Graphics g, Point position) {
		int[] xarray = {5, 3, 3, 5, 8, 10, 20, 22, 25, 27, 27, 25, 22, 20, 10, 8};
		int[] yarray = {9, 12, 18, 21, 21, 18, 18, 21, 21, 18, 12, 9, 9, 12, 12, 9};
		int num = xarray.length;

		verschiebe(xarray, yarray, position);
		g.setColor(new Color(255, 255, 200));
		g.fillPolygon(xarray, yarray, num);
		g.setColor(new Color(200, 200, 200));
		g.drawPolygon(xarray, yarray, num);
	}

	/**
	 * Zeichnet einen Bogen.
	 *
	 * @param g Grafikkontext
	 * @param position linke obere Ecke der Zelle
	 */
	static void bogen(Graphics g, Point position) {
		int[] xarray = {22, 22, 25};
		int[] yarray = {13, 17, 15};
		int num = xarray.length;

		verschiebe(xarray, yarray, position);

		g.setColor(new Color(50, 50, 50));
		g.fillPolygon(xarray, yarray, num);

		g.drawLine(13 + position.x, 5 + position.y, 8 + position.x, 15 + position.y);
		g.drawLine(8 + position.x, 15 + position.y, 13 + position.x, 25 + position.y);
		g.drawLine(8 + position.x, 15 + position.y, 24 + position.x, 15 + position.y);

		g.drawArc(6 + position.x, 5 + position.y, 10, 20, -63, 126);
		g.drawArc(7 + position.x, 5 + position.y, 10, 20, -63, 126);
	}

	/**
	 * Zeichnet ein Auto.
	 *
	 * @param g Grafikkontext
	 * @param position linke obere Ecke der Zelle
	 */
	static void auto(Graphics g, Point position) {
		int[] xarray = {28, 2, 2, 6, 8, 19, 22, 28};
		int[] yarray = {19, 19, 16, 14, 11, 11, 13, 15};
		int num = xarray.length;

		verschiebe(xarray, yarray, position);

		g.setColor(new Color(255, 0, 0));
		g.fillPolygon(xarray, yarray, num);
		g.setColor(Color.BLACK);
		g.fillOval(position.x + 4, position.y + 17, 4, 4);
		g.fillOval(position.x + 22, position.y + 17, 4, 4);
	}

	/**
	 * Zeichnet ein Schloss.
	 *
	 * @param g Grafikkontext
	 * @param position linke obere Ecke der Zelle
	 */
	static void schloss(Graphics g, Point position) {
		Color mainWallColor = new Color(169, 169, 169);
		Color roofColor = new Color(139, 69, 19);
		Color towerColor = new Color(192, 192, 192);
		Color doorColor = new Color(101, 67, 33);
		Color windowColor = new Color(0, 191, 255);

		g.setColor(mainWallColor);
		g.fillRect(position.x + 6, position.y + 12, 14, 10);

		g.setColor(towerColor);
		g.fillRect(position.x, position.y + 8, 6, 14);
		g.fillRect(position.x + 20, position.y + 8, 6, 14);

		g.fillRect(position.x + 6, position.y + 10, 2, 2);
		g.fillRect(position.x + 8, position.y + 10, 2, 2);
		g.fillRect(position.x + 10, position.y + 10, 2, 2);
		g.fillRect(position.x + 12, position.y + 10, 2, 2);
		g.fillRect(position.x + 14, position.y + 10, 2, 2);
		g.fillRect(position.x + 16, position.y + 10, 2, 2);
		g.fillRect(position.x + 18, position.y + 10, 2, 2);

		g.setColor(roofColor);
		int[] roofX = {position.x + 6, position.x + 13, position.x + 20};
		int[] roofY = {position.y + 12, position.y, position.y + 12};
		g.fillPolygon(roofX, roofY, 3);

		int[] leftTowerRoofX = {position.x, position.x + 3, position.x + 6};
		int[] leftTowerRoofY = {position.y + 8, position.y + 2, position.y + 8};
		g.fillPolygon(leftTowerRoofX, leftTowerRoofY, 3);

		int[] rightTowerRoofX = {position.x + 20, position.x + 23, position.x + 26};
		int[] rightTowerRoofY = {position.y + 8, position.y + 2, position.y + 8};
		g.fillPolygon(rightTowerRoofX, rightTowerRoofY, 3);

		g.setColor(doorColor);
		g.fillRect(position.x + 11, position.y + 16, 4, 6);

		g.setColor(windowColor);
		g.fillRect(position.x + 7, position.y + 14, 2, 2);
		g.fillRect(position.x + 15, position.y + 14, 2, 2);
		g.fillRect(position.x + 11, position.y + 14, 2, 2);
	}

	/**
	 * Zeichnet eine Kette.
	 *
	 * @param g Grafikkontext
	 * @param position linke obere Ecke der Zelle
	 */
	static void kette(Graphics g, Point position) {
		int[] xarray = {14, 12, 10, 8, 6, 5, 5, 6, 7, 8, 9, 11, 13, 15, 17, 19, 20, 21, 22, 23, 23, 22, 20, 18, 16};
		int[] yarray = {4, 4, 5, 6, 8, 10, 12, 14, 16, 18, 20, 22, 24, 24, 22, 20, 18, 16, 14, 12, 10, 8, 6, 5, 4};
		int num = xarray.length;

		Color white = new Color(248, 248, 255);
		Color grey = new Color(80, 80, 80);

		for (int i = 0; i < num; i++) {
			int adjustedX = xarray[i] + position.x;
			int adjustedY = yarray[i] + position.y;

			g.setColor(grey);
			g.drawOval(adjustedX, adjustedY, 3, 3);
			g.setColor(white);
			g.fillOval(adjustedX, adjustedY, 3, 3);
		}
	}

	/**
	 * Zeichnet eine Münze.
	 *
	 * @param g Grafikkontext
	 * @param position linke obere Ecke der Zelle
	 */
	static void muenze(Graphics g, Point position) {
		g.setColor(new Color(120, 120, 120));
		g.fillOval(position.x + 5, position.y + 5, 24, 24);

		g.setColor(new Color(176, 224, 239));
		g.fillOval(position.x + 6, position.y + 6, 22, 22);

		g.setFont(new Font("Arial", Font.BOLD, 12));
		g.setColor(Color.BLACK);
		g.drawString("50", position.x + 10, position.y + 20);
	}

	/**
	 * Zeichnet eine Krone.
	 *
	 * @param g Grafikkontext
	 * @param position linke obere Ecke der Zelle
	 */
	static void krone(Graphics g, Point position) {
		int[] xcrown = {15, 12, 10, 8, 5, 5, 25, 25, 22, 20, 18};
		int[] ycrown = {12, 19, 15, 19, 15, 22, 22, 15, 19, 15, 19};

		verschiebe(xcrown, ycrown, position);

		g.setColor(new Color(184, 134, 11));
		g.fillPolygon(xcrown, ycrown, xcrown.length);

		g.setColor(Color.BLACK);
		g.drawLine(position.x + 15, position.y + 7, position.x + 15, position.y + 11);
		g.drawLine(position.x + 13, position.y + 9, position.x + 17, position.y + 9);
	}

	/**
	 * Zeichnet einen Diamanten.
	 *
	 * @param g Grafikkontext
	 * @param position linke obere Ecke der Zelle
	 */
	static void diamant(Graphics g, Point position) {
		int[] xOuter = {15, 8, 8, 15, 22, 22};
		int[] yOuter = {5, 9, 21, 25, 21, 9};

		verschiebe(xOuter, yOuter, position);

		g.setColor(new Color(240, 255, 255));
		g.fillPolygon(xOuter, yOuter, xOuter.length);

		g.setColor(new Color(150, 150, 150));
		g.drawPolygon(xOuter, yOuter, xOuter.length);

		int[] xInner = {15, 13, 13, 15, 17, 17};
		int[] yInner = {5, 10, 20, 26, 20, 10};

		verschiebe(xInner, yInner, position);

		g.drawPolygon(xInner, yInner, xInner.length);

		g.drawLine(8 + position.x, 9 + position.y, 13 + position.x, 10 + position.y);
		g.drawLine(13 + position.x, 10 + position.y, 17 + position.x, 10 + position.y);
		g.drawLine(17 + position.x, 10 + position.y, 22 + position.x, 9 + position.y);

		g.drawLine(8 + position.x, 21 + position.y, 13 + position.x, 20 + position.y);
		g.drawLine(13 + position.x, 20 + position.y, 17 + position.x, 20 + position.y);
		g.drawLine(17 + position.x, 20 + position.y, 22 + position.x, 21 + position.y);
	}

	/**
	 * Zeichnet einen Hund.
	 *
	 * @param g Grafikkontext
	 * @param position linke obere Ecke der Zelle
	 */
	static void hund(Graphics g, Point position) {
		int[] xArray = {7, 6, 9, 5, 6, 7, 11, 20, 20, 21, 23, 27, 27, 25, 24, 21, 19, 10, 8, 8};
		int[] yArray = {8, 11, 14, 24, 24, 22, 18, 19, 24, 24, 12, 11, 9, 9, 8, 8, 13, 13, 11, 8};

		verschiebe(xArray, yArray, position);

		g.setColor(new Color(165, 52, 52));
		g.fillPolygon(xArray, yArray, xArray.length);
	}

	/**
	 * Zeichnet eine Tankstelle.
	 *
	 * @param g Grafikkontext
	 * @param position linke obere Ecke der Zelle
	 */
	static void tankstelle(Graphics g, Point position) {
		int[] xarray = {14, 11, 10, 10, 20, 20, 19, 16};
		int[] yarray = {4, 6, 8, 25, 25, 8, 6, 4};
		int num = xarray.length;

		verschiebe(xarray, yarray, position);

		g.setColor(Color.DARK_GRAY);
		g.fillPolygon(xarray, yarray, num);

		int[] xTank = {20, 20, 22, 22, 20, 20, 23, 23};
		int[] yTank = {9, 10, 11, 12, 13, 14, 13, 10};
		verschiebe(xTank, yTank, position);
		g.setColor(Color.BLACK);
		g.fillPolygon(xTank, yTank, xTank.length);

		int[] xPump = {20, 20, 22, 22, 20, 20, 23, 23};
		int[] yPump = {14, 15, 16, 22, 23, 25, 23, 16};
		verschiebe(xPump, yPump, position);
		g.setColor(new Color(200, 200, 200));
		g.fillPolygon(xPump, yPump, xPump.length);
	}

	/**
	 * Zeichnet ein Herz.
	 *
	 * @param g Grafikkontext
	 * @param position linke obere Ecke der Zelle
	 */
	static void herz(Graphics g, Point position) {
		int[] xArray = {6, 15, 24};
		int[] yArray = {13, 24, 13};

		verschiebe(xArray, yArray, position);

		g.setColor(new Color(255, 0, 0));
		g.fillOval(position.x + 6, position.y + 6, 10, 12);
		g.fillOval(position.x + 15, position.y + 6, 10, 12);
		g.fillPolygon(xArray, yArray, xArray.length);
	}

	/**
	 * Zeichnet einen Ring.
	 *
	 * @param g Grafikkontext
	 * @param position linke obere Ecke der Zelle
	 */
	static void ring(Graphics g, Point position) {
		int[] xArray = {12, 10, 10, 12, 18, 20, 20, 18};
		int[] yArray = {4, 6, 7, 9, 9, 6, 7, 4};

		verschiebe(xArray, yArray, position);

		g.setColor(new Color(184, 134, 11));
		g.drawOval(position.x + 6, position.y + 8, 18, 18);
		g.drawOval(position.x + 7, position.y + 9, 16, 16);
		g.drawOval(position.x + 8, position.y + 10, 14, 14);
		g.drawOval(position.x + 9, position.y + 11, 12, 12);

		g.setColor(Color.RED);
		g.fillPolygon(xArray, yArray, xArray.length);
	}

	/**
	 * Zeichnet ein Schwert.
	 *
	 * @param g Grafikkontext
	 * @param position linke obere Ecke der Zelle
	 */
	static void schwert(Graphics g, Point position) {
		int[] xArray = {15, 13, 13, 10, 8, 10, 13, 13, 15, 17, 17, 20, 22, 20, 17, 17};
		int[] yArray = {3, 5, 10, 10, 11, 12, 12, 25, 28, 25, 12, 12, 11, 10, 10, 5};

		verschiebe(xArray, yArray, position);

		g.setColor(new Color(25, 25, 112));
		g.fillPolygon(xArray, yArray, xArray.length);

		g.setColor(Color.BLACK);
		g.drawPolygon(xArray, yArray, xArray.length);
	}

	/**
	 * Verschiebt die Polygonpunkte um die Zellenposition.
	 *
	 * @param xs x-Koordinaten (werden verändert)
	 * @param ys y-Koordinaten (werden verändert)
	 * @param position linke obere Ecke der Zelle
	 */
	private static void verschiebe(int[] xs, int[] ys, Point position) {
		for (int i = 0; i < xs.length; i++) {
			xs[i] += position.x;
			ys[i] += position.y;
		}
	}
}
