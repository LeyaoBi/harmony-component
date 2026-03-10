package components.harmony;

/**
 * Kernel interface for HarmonyProgression.
 */
public interface HarmonyProgressionKernel {

    /**
     * Adds {@code c} to the end of this progression.
     *
     * @param c
     *            the chord to add
     * @updates this
     * @requires c is not null
     * @ensures this = #this * <c>
     */
    void addChord(Chord c);

    /**
     * Removes and returns the chord at position {@code index}.
     *
     * @param index
     *            the position of the chord to remove
     * @return the removed chord
     * @updates this
     * @requires 0 <= index < |this|
     * @ensures removeChord = #this[index]
     */
    Chord removeChord(int index);

    /**
     * Reports the chord at position {@code index}.
     *
     * @param index
     *            the position of the chord
     * @return the chord at {@code index}
     * @requires 0 <= index < |this|
     * @ensures chordAt = this[index]
     */
    Chord chordAt(int index);

    /**
     * Reports the number of chords in this progression.
     *
     * @return the number of chords in this progression
     * @ensures length = |this|
     */
    int length();
}