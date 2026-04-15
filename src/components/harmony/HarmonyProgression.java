package components.harmony;

/**
 * Enhanced interface for HarmonyProgression.
 */
public interface HarmonyProgression extends HarmonyProgressionKernel {

    boolean isEmpty();

    void clear();

    boolean containsChord(Chord chord);

    String toDisplayString();
}