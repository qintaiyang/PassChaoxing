package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class VCenteredAtom extends Atom {
    private final Atom atom;

    @Override // org.scilab.forge.jlatexmath.Atom
    public Box createBox(TeXEnvironment teXEnvironment) {
        Box boxCreateBox = this.atom.createBox(teXEnvironment);
        boxCreateBox.setShift((-((boxCreateBox.getHeight() + boxCreateBox.getDepth()) / 2.0f)) - teXEnvironment.getTeXFont().getAxisHeight(teXEnvironment.getStyle()));
        return new HorizontalBox(boxCreateBox);
    }

    public VCenteredAtom(Atom atom) {
        this.atom = atom;
    }
}
