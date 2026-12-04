package fos.model;

/** Ein in einem Baum versteckter Schatz. */
public final class Schatz extends Element {

	public enum Art {
		APFEL, BOGEN, KETTE, MUENZE, KRONE, DIAMANT, HERZ, RING, SCHWERT
	}

	private final Art art;
	private boolean found;

	public Schatz(Position position, Art art) {
		super(position);
		this.art = art;
	}

	public Art getArt() {
		return art;
	}

	public boolean isFound() {
		return found;
	}

	public void markFound() {
		found = true;
	}
}
