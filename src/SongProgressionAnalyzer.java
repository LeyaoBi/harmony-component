import components.harmony.Chord;
import components.harmony.HarmonyProgression;
import components.harmony.HarmonyProgression1L;
import components.harmony.Pitch;
import components.harmony.Quality;

/**
 * Example program that analyzes a song progression.
 */
public final class SongProgressionAnalyzer {

    /**
     * Private constructor to prevent instantiation.
     */
    private SongProgressionAnalyzer() {
    }

    /**
     * Reports how many major chords are in the progression.
     *
     * @param progression
     *            the progression to analyze
     * @return number of major chords
     */
    private static int countMajorChords(HarmonyProgression progression) {
        int count = 0;

        for (int i = 0; i < progression.length(); i++) {
            if (progression.chordAt(i).quality() == Quality.MAJOR) {
                count++;
            }
        }

        return count;
    }

    /**
     * Reports how many minor chords are in the progression.
     *
     * @param progression
     *            the progression to analyze
     * @return number of minor chords
     */
    private static int countMinorChords(HarmonyProgression progression) {
        int count = 0;

        for (int i = 0; i < progression.length(); i++) {
            if (progression.chordAt(i).quality() == Quality.MINOR) {
                count++;
            }
        }

        return count;
    }

    /**
     * Main method.
     *
     * @param args
     *            command-line arguments
     */
    public static void main(String[] args) {
        HarmonyProgression song = new HarmonyProgression1L();

        Chord cMajor = new Chord(Pitch.C, Quality.MAJOR);
        Chord gMajor = new Chord(Pitch.G, Quality.MAJOR);
        Chord aMinor = new Chord(Pitch.A, Quality.MINOR);
        Chord fMajor = new Chord(Pitch.F, Quality.MAJOR);
        Chord eDim = new Chord(Pitch.E, Quality.DIMINISHED);

        song.addChord(cMajor);
        song.addChord(gMajor);
        song.addChord(aMinor);
        song.addChord(fMajor);
        song.addChord(eDim);

        System.out.println("Song Progression Analyzer");
        System.out.println("-------------------------");
        System.out.println("Song progression: " + song.toDisplayString());
        System.out.println("Total chords: " + song.length());
        System.out.println("Major chords: " + countMajorChords(song));
        System.out.println("Minor chords: " + countMinorChords(song));
        System.out
                .println("Contains E DIMINISHED? " + song.containsChord(eDim));

        Chord removed = song.removeChord(song.length() - 1);
        System.out.println("Removed last chord: " + removed);
        System.out.println("Updated progression: " + song.toDisplayString());
    }
}