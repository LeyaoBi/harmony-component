package components.harmony;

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
        StringBuilder result = new StringBuilder();
        result.append("<");

        for (int i = 0; i < this.length(); i++) {
            if (i > 0) {
                result.append(", ");
            }
            result.append(this.chordAt(i));
        }

        result.append(">");
        return result.toString();
    }

    @Override
    public String toString() {
        return this.toDisplayString();
    }

    @Override
    public boolean equals(Object obj) {
        boolean areEqual = true;

        if (this == obj) {
            areEqual = true;
        } else if (!(obj instanceof HarmonyProgression)) {
            areEqual = false;
        } else {
            HarmonyProgression other = (HarmonyProgression) obj;

            if (this.length() != other.length()) {
                areEqual = false;
            } else {
                int i = 0;
                while (i < this.length() && areEqual) {
                    if (!this.chordAt(i).equals(other.chordAt(i))) {
                        areEqual = false;
                    }
                    i++;
                }
            }
        }

        return areEqual;
    }

    @Override
    public int hashCode() {
        int result = 1;

        for (int i = 0; i < this.length(); i++) {
            result = 31 * result + this.chordAt(i).hashCode();
        }

        return result;
    }
}
