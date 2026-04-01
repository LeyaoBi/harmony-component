package components.harmony;

public class Chord {

    private Pitch root;
    private Quality quality;

    public Chord(Pitch root, Quality quality) {
        this.root = root;
        this.quality = quality;
    }

    public final Pitch root() {
        return this.root;
    }

    public final Quality quality() {
        return this.quality;
    }

    @Override
    public final boolean equals(Object obj) {
        if (!(obj instanceof Chord)) {
            return false;
        }
        Chord other = (Chord) obj;
        return this.root == other.root && this.quality == other.quality;
    }

    @Override
    public final int hashCode() {
        return this.root.hashCode() * 31 + this.quality.hashCode();
    }

    @Override
    public final String toString() {
        return this.root + " " + this.quality;
    }
}