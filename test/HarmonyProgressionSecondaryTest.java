import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import components.harmony.Chord;
import components.harmony.HarmonyProgression;
import components.harmony.HarmonyProgression1L;
import components.harmony.Pitch;
import components.harmony.Quality;

/**
 * JUnit tests for secondary methods of {@code HarmonyProgression}.
 */
public class HarmonyProgressionSecondaryTest {

    /**
     * Returns a new test progression.
     *
     * @return a new empty progression
     */
    private HarmonyProgression constructorTest() {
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
    public void testIsEmptyTrue() {
        HarmonyProgression p = this.constructorTest();

        assertTrue(p.isEmpty());
        assertEquals(0, p.length());
    }

    @Test
    public void testIsEmptyFalse() {
        HarmonyProgression p = this.constructorTest();

        p.addChord(this.cMajor());

        assertFalse(p.isEmpty());
        assertEquals(1, p.length());
        assertEquals(this.cMajor(), p.chordAt(0));
    }

    @Test
    public void testClearEmpty() {
        HarmonyProgression p = this.constructorTest();

        p.clear();

        assertTrue(p.isEmpty());
        assertEquals(0, p.length());
    }

    @Test
    public void testClearNonEmpty() {
        HarmonyProgression p = this.constructorTest();

        p.addChord(this.cMajor());
        p.addChord(this.gMajor());
        p.addChord(this.aMinor());

        p.clear();

        assertTrue(p.isEmpty());
        assertEquals(0, p.length());
    }

    @Test
    public void testContainsChordTrue() {
        HarmonyProgression p = this.constructorTest();
        Chord c = this.cMajor();
        Chord g = this.gMajor();

        p.addChord(c);
        p.addChord(g);

        assertTrue(p.containsChord(g));

        /*
         * Check that containsChord does not change the progression.
         */
        assertEquals(2, p.length());
        assertEquals(c, p.chordAt(0));
        assertEquals(g, p.chordAt(1));
    }

    @Test
    public void testContainsChordFalse() {
        HarmonyProgression p = this.constructorTest();
        Chord c = this.cMajor();
        Chord g = this.gMajor();
        Chord a = this.aMinor();

        p.addChord(c);
        p.addChord(g);

        assertFalse(p.containsChord(a));

        /*
         * Check that containsChord does not change the progression.
         */
        assertEquals(2, p.length());
        assertEquals(c, p.chordAt(0));
        assertEquals(g, p.chordAt(1));
    }

    @Test
    public void testToDisplayStringEmpty() {
        HarmonyProgression p = this.constructorTest();

        assertEquals("<>", p.toDisplayString());
        assertEquals(0, p.length());
    }

    @Test
    public void testToDisplayStringNonEmpty() {
        HarmonyProgression p = this.constructorTest();
        Chord c = this.cMajor();
        Chord g = this.gMajor();
        Chord a = this.aMinor();

        p.addChord(c);
        p.addChord(g);
        p.addChord(a);

        String expected = "<" + c.toString() + ", " + g.toString() + ", "
                + a.toString() + ">";

        assertEquals(expected, p.toDisplayString());

        /*
         * Check that toDisplayString does not change the progression.
         */
        assertEquals(3, p.length());
        assertEquals(c, p.chordAt(0));
        assertEquals(g, p.chordAt(1));
        assertEquals(a, p.chordAt(2));
    }

    @Test
    public void testToStringMatchesDisplayString() {
        HarmonyProgression p = this.constructorTest();

        p.addChord(this.cMajor());
        p.addChord(this.gMajor());

        assertEquals(p.toDisplayString(), p.toString());
    }
}