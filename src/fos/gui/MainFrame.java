package fos.gui;

import java.awt.Component;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

/** Das einzige Fenster der Anwendung; es zeigt abwechselnd {@link StartPanel} und {@link GamePanel}. */
public class MainFrame {

	private final JFrame frame = new JFrame("Forest of Secrets");

	public MainFrame() {
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setContentPane(new StartPanel());
		frame.pack();
		frame.setLocationRelativeTo(null);
	}

	public void show() {
		frame.setVisible(true);
	}

	/** Ersetzt den Inhalt des Fensters, in dem {@code von} liegt, durch {@code neu}. */
	static void zeige(Component von, JPanel neu) {
		JFrame fenster = (JFrame) SwingUtilities.windowForComponent(von);
		fenster.setContentPane(neu);
		fenster.pack();
		fenster.setLocationRelativeTo(null);
	}
}
