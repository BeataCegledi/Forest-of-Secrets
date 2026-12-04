package fos.gui;

import javax.swing.SwingUtilities;

/** Einstiegspunkt: öffnet das Hauptfenster. */
public class Main {

	/** Nicht instanziierbar. */
	private Main() {
	}

	/**
	 * Startet das Spiel.
	 *
	 * @param args Kommandozeilenargumente (unbenutzt)
	 */
	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> new MainFrame().show());
	}
}
