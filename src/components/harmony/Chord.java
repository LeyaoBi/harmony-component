package components.harmony;

/**
 * Simple immutable chord type.
 */
public final class Chord {

    private final Pitch root;
    private final Quality quality;

    public Chord(Pitch root, Quality quality) {
        assert root != null : "Violation of: root is not null";
        assert quality != null : "Violation of: quality is not null";
        this.root = root;
        this.quality = quality;
    }

    public Pitch root() {
        return this.root;
    }

    public Quality quality() {
        return this.quality;
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Chord)) {
            return false;
        }
        Chord other = (Chord) obj;
        return this.root == other.root && this.quality == other.quality;
    }

    @Override
    public int hashCode() {
        return 31 * this.root.hashCode() + this.quality.hashCode();
    }

    @Override
    public String toString() {
        return this.root + " " + this.quality;
    }
}