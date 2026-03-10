package components.harmony;

/**
 * Enhanced interface for HarmonyProgression.
 */
public interface HarmonyProgression extends HarmonyProgressionKernel {

    /**
     * Reports whether this progression is empty.
     *
     * @return true iff this progression has no chords
     * @ensures isEmpty = (|this| = 0)
     */
    boolean isEmpty();

    /**
     * Removes all chords from this progression.
     *
     * @clears this
     * @ensures this = <>
     */
    void clear();

    /**
     * Reports whether {@code chord} appears in this progression.
     *
     * @param chord
     *            the chord to check for
     * @return true iff {@code chord} appears in this progression
     * @requires chord /= null
     * @ensures containsChord = (chord is in this)
     */
    boolean containsChord(Chord chord);

    /**
     * Returns a string representation of this progression.
     *
     * @return a string representation of this progression
     * @ensures toDisplayString = [string representation of this]
     */
    String toDisplayString();
}