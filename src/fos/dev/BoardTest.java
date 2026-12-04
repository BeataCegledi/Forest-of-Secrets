package fos.dev;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

import fos.draw.Board;
import fos.draw.Symbol;
import fos.model.Position;

/** Sichtprüfung des Boards: zeigt alle Figuren an festen Positionen, ohne Spiellogik. */
public class BoardTest {

	/** Nicht instanziierbar. */
	private BoardTest() {
	}

	/**
	 * Zeigt das Testfenster.
	 *
	 * @param args Kommandozeilenargumente (unbenutzt)
	 */
	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			Board board = new Board();
			Symbol[] alle = Symbol.values();
			for (int i = 0; i < alle.length; i++) {
				Position pos = new Position(i % Position.SIZE, i / Position.SIZE);
				board.place(alle[i], pos.toPixelX(), pos.toPixelY());
			}
			JFrame frame = new JFrame("Board-Test");
			frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			frame.add(board);
			frame.pack();
			frame.setLocationRelativeTo(null);
			frame.setVisible(true);
		});
	}
}
