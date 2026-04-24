import components.harmony.Chord;
import components.harmony.HarmonyProgression;
import components.harmony.HarmonyProgression1L;
import components.harmony.Pitch;
import components.harmony.Quality;

/**
 * Simple demo showing how to build and inspect a harmony progression.
 */
public final class HarmonyProgressionDemo {

    /**
     * Private constructor to prevent instantiation.
     */
    private HarmonyProgressionDemo() {
    }

    /**
     * Main method.
     *
     * @param args
     *            command-line arguments
     */
    public static void main(String[] args) {
        HarmonyProgression progression = new HarmonyProgression1L();

        Chord cMajor = new Chord(Pitch.C, Quality.MAJOR);
        Chord gMajor = new Chord(Pitch.G, Quality.MAJOR);
        Chord aMinor = new Chord(Pitch.A, Quality.MINOR);
        Chord fMajor = new Chord(Pitch.F, Quality.MAJOR);

        progression.addChord(cMajor);
        progression.addChord(gMajor);
        progression.addChord(aMinor);
        progression.addChord(fMajor);

        System.out.println("Harmony Progression Demo");
        System.out.println("------------------------");
        System.out.println("Progression: " + progression.toDisplayString());
        System.out.println("Length: " + progression.length());
        System.out.println("Is empty? " + progression.isEmpty());
        System.out.println(
                "Contains A MINOR? " + progression.containsChord(aMinor));
        System.out.println("First chord: " + progression.chordAt(0));
        System.out.println(
                "Last chord: " + progression.chordAt(progression.length() - 1));
    }
}