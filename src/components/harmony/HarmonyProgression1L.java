package components.harmony;

import java.util.ArrayList;
import java.util.List;

/**
 * Kernel implementation of HarmonyProgression using a List of Chord.
 *
 * CONVENTION: rep is not null rep contains no null entries each element in rep
 * is a valid Chord object
 *
 * CORRESPONDENCE: this progression is represented by the sequence of chords
 * stored in rep the chord at position i in rep corresponds to the chord at
 * position i in this progression the length of this progression is equal to
 * rep.size()
 */
public final class HarmonyProgression1L extends HarmonyProgressionSecondary {

    /**
     * Representation of this HarmonyProgression.
     */
    private List<Chord> rep;

    /**
     * Creates a new representation.
     */
    private void createNewRep() {
        this.rep = new ArrayList<>();
    }

    /**
     * No-argument constructor.
     */
    public HarmonyProgression1L() {
        this.createNewRep();
    }

    @Override
    public void addChord(Chord chord) {
        assert chord != null : "Violation of: chord is not null";
        this.rep.add(chord);
    }

    @Override
    public Chord removeChord(int index) {
        assert index >= 0 : "Violation of: 0 <= index";
        assert index < this.length() : "Violation of: index < |this|";

        return this.rep.remove(index);
    }

    @Override
    public Chord chordAt(int index) {
        assert index >= 0 : "Violation of: 0 <= index";
        assert index < this.length() : "Violation of: index < |this|";

        return this.rep.get(index);
    }

    @Override
    public int length() {
        return this.rep.size();
    }
}