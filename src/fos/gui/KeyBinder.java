package fos.gui;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.JComponent;
import javax.swing.KeyStroke;

/** Verbindet Tasten mit Aktionen; sie wirken, solange das Fenster den Fokus hat. */
final class KeyBinder {

	private KeyBinder() {
	}

	/**
	 * @param key Tastenname wie in {@link KeyStroke#getKeyStroke(String)}, z. B. "UP"
	 * @throws IllegalArgumentException bei unbekanntem Tastennamen
	 */
	static void bind(JComponent component, String key, Runnable action) {
		KeyStroke stroke = KeyStroke.getKeyStroke(key);
		if (stroke == null) {
			throw new IllegalArgumentException("Unbekannte Taste: " + key);
		}
		component.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(stroke, key);
		component.getActionMap().put(key, new AbstractAction() {
			private static final long serialVersionUID = 1L;

			@Override
			public void actionPerformed(ActionEvent e) {
				action.run();
			}
		});
	}
}
