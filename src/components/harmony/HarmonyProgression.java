package components.harmony;

import java.util.ArrayList;
import java.util.List;

public class HarmonyProgression {

    private List<Chord> progression;

    public HarmonyProgression() {
        this.progression = new ArrayList<>();
    }

    public void addChord(Chord chord) {
        this.progression.add(chord);
    }

    public void removeChord(Chord chord) {
        this.progression.remove(chord);
    }

    public int length() {
        return this.progression.size();
    }

    public void clear() {
        this.progression.clear();
    }

    public void display() {
        for (Chord c : this.progression) {
            System.out.println(c.root() + " " + c.quality());
        }
    }

    public static void main(String[] args) {
        Chord cMajor = new Chord() {
            private Pitch root = Pitch.C;
            private Quality quality = Quality.MAJOR;

            @Override
            public void setRoot(Pitch root) {
                this.root = root;
            }

            @Override
            public void setQuality(Quality quality) {
                this.quality = quality;
            }

            @Override
            public Pitch root() {
                return this.root;
            }

            @Override
            public Quality quality() {
                return this.quality;
            }
        };
        HarmonyProgression progression = new HarmonyProgression();
        progression.addChord(cMajor);

        System.out.println("Progression length: " + progression.length());
        progression.display();
    }
}
