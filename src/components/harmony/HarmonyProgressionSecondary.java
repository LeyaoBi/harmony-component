package components.harmony;

/**
 * Layered implementations of secondary methods for {@code HarmonyProgression}.
 */
public abstract class HarmonyProgressionSecondary
        implements HarmonyProgression {

    @Override
    public boolean isEmpty() {
        return this.length() == 0;
    }

    @Override
    public void clear() {
        while (this.length() > 0) {
            this.removeChord(this.length() - 1);
        }
    }

    @Override
    public boolean containsChord(Chord chord) {
        assert chord != null : "Violation of: chord is not null";

        boolean found = false;
        int i = 0;

        while (i < this.length() && !found) {
            if (this.chordAt(i).equals(chord)) {
                found = true;
            }
            i++;
        }

        return found;
    }

    @Override
    public String toDisplayString() {
        String result = "<";

        for (int i = 0; i < this.length(); i++) {
            result += this.chordAt(i).toString();

            if (i < this.length() - 1) {
                result += ", ";
            }
        }

        result += ">";

        return result;
    }

    @Override
    public String toString() {
        return this.toDisplayString();
    }
}