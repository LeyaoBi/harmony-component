import static org.junit.Assert.assertEquals;

import org.junit.Test;

import components.harmony.Chord;
import components.harmony.HarmonyProgression1L;
import components.harmony.Pitch;
import components.harmony.Quality;

/**
 * JUnit tests for {@code HarmonyProgression1L} kernel methods.
 */
public class HarmonyProgression1LTest {

    /**
     * Returns a new test progression.
     *
     * @return a new empty progression
     */
    private HarmonyProgression1L constructorTest() {
        return new HarmonyProgression1L();
    }

    /**
     * Returns a sample chord.
     *
     * @return C major
     */
    private Chord cMajor() {
        return new Chord(Pitch.C, Quality.MAJOR);
    }

    /**
     * Returns a sample chord.
     *
     * @return G major
     */
    private Chord gMajor() {
        return new Chord(Pitch.G, Quality.MAJOR);
    }

    /**
     * Returns a sample chord.
     *
     * @return A minor
     */
    private Chord aMinor() {
        return new Chord(Pitch.A, Quality.MINOR);
    }

    @Test
    public void testConstructor() {
        HarmonyProgression1L p = this.constructorTest();

        assertEquals(0, p.length());
    }

    @Test
    public void testAddChordOne() {
        HarmonyProgression1L p = this.constructorTest();
        Chord c = this.cMajor();

        p.addChord(c);

        assertEquals(1, p.length());
        assertEquals(c, p.chordAt(0));
    }

    @Test
    public void testAddChordMultiple() {
        HarmonyProgression1L p = this.constructorTest();
        Chord c = this.cMajor();
        Chord g = this.gMajor();
        Chord a = this.aMinor();

        p.addChord(c);
        p.addChord(g);
        p.addChord(a);

        assertEquals(3, p.length());
        assertEquals(c, p.chordAt(0));
        assertEquals(g, p.chordAt(1));
        assertEquals(a, p.chordAt(2));
    }

    @Test
    public void testRemoveChordFront() {
        HarmonyProgression1L p = this.constructorTest();
        Chord c = this.cMajor();
        Chord g = this.gMajor();

        p.addChord(c);
        p.addChord(g);

        Chord removed = p.removeChord(0);

        assertEquals(c, removed);
        assertEquals(1, p.length());
        assertEquals(g, p.chordAt(0));
    }

    @Test
    public void testRemoveChordMiddle() {
        HarmonyProgression1L p = this.constructorTest();
        Chord c = this.cMajor();
        Chord g = this.gMajor();
        Chord a = this.aMinor();

        p.addChord(c);
        p.addChord(g);
        p.addChord(a);

        Chord removed = p.removeChord(1);

        assertEquals(g, removed);
        assertEquals(2, p.length());
        assertEquals(c, p.chordAt(0));
        assertEquals(a, p.chordAt(1));
    }

    @Test
    public void testRemoveChordLast() {
        HarmonyProgression1L p = this.constructorTest();
        Chord c = this.cMajor();
        Chord g = this.gMajor();

        p.addChord(c);
        p.addChord(g);

        Chord removed = p.removeChord(1);

        assertEquals(g, removed);
        assertEquals(1, p.length());
        assertEquals(c, p.chordAt(0));
    }

    @Test
    public void testChordAt() {
        HarmonyProgression1L p = this.constructorTest();
        Chord c = this.cMajor();
        Chord g = this.gMajor();

        p.addChord(c);
        p.addChord(g);

        assertEquals(c, p.chordAt(0));
        assertEquals(g, p.chordAt(1));
        assertEquals(2, p.length());
    }

    @Test
    public void testLengthEmpty() {
        HarmonyProgression1L p = this.constructorTest();

        assertEquals(0, p.length());
    }

    @Test
    public void testLengthNonEmpty() {
        HarmonyProgression1L p = this.constructorTest();

        p.addChord(this.cMajor());
        p.addChord(this.gMajor());
        p.addChord(this.aMinor());

        assertEquals(3, p.length());
    }
}