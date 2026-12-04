package fos.model;

/** Das in einem Baum versteckte Schloss. Wer es findet, gewinnt das Spiel. */
public final class Schloss extends Element {

	private boolean found;

	public Schloss(Position position) {
		super(position);
	}

	public boolean isFound() {
		return found;
	}

	public void markFound() {
		found = true;
	}
}
