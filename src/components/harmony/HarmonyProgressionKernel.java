package components.harmony;

/**
 * Kernel interface for HarmonyProgression.
 */
public interface HarmonyProgressionKernel {

    void addChord(Chord chord);

    Chord removeChord(int index);

    Chord chordAt(int index);

    int length();
}