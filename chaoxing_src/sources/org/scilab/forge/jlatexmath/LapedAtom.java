package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class LapedAtom extends Atom {

    /* renamed from: at */
    private Atom f141520at;
    private char type;

    @Override // org.scilab.forge.jlatexmath.Atom
    public Box createBox(TeXEnvironment teXEnvironment) {
        Box boxCreateBox = this.f141520at.createBox(teXEnvironment);
        VerticalBox verticalBox = new VerticalBox();
        verticalBox.add(boxCreateBox);
        verticalBox.setWidth(0.0f);
        char c11 = this.type;
        if (c11 == 'l') {
            boxCreateBox.setShift(-boxCreateBox.getWidth());
            return verticalBox;
        }
        if (c11 != 'r') {
            boxCreateBox.setShift((-boxCreateBox.getWidth()) / 2.0f);
            return verticalBox;
        }
        boxCreateBox.setShift(0.0f);
        return verticalBox;
    }

    public LapedAtom(Atom atom, char c11) {
        this.f141520at = atom;
        this.type = c11;
    }
}
