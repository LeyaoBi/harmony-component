package components.harmony;

/**
 * A {@code Chord} represents a musical chord defined by a root pitch and a
 * chord quality.
 *
 * @mathmodel (root, quality)
 */
public interface Chord {

    /**
     * Sets the root pitch of this chord.
     *
     * @param root
     *            the new root pitch
     * @requires root != null
     * @ensures this.root = root
     */
    void setRoot(Pitch root);

    /**
     * Sets the quality of this chord.
     *
     * @param quality
     *            the new chord quality
     * @requires quality != null
     * @ensures this.quality = quality
     */
    void setQuality(Quality quality);

    /**
     * Returns the root pitch of this chord.
     *
     * @return the root pitch
     * @ensures root = this.root
     */
    Pitch root();

    /**
     * Returns the quality of this chord.
     *
     * @return the chord quality
     * @ensures quality = this.quality
     */
    Quality quality();
}
