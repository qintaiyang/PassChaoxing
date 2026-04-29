package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class StyleAtom extends Atom {

    /* renamed from: at */
    private Atom f141555at;
    private int style;

    public StyleAtom(int i11, Atom atom) {
        this.style = i11;
        this.f141555at = atom;
    }

    @Override // org.scilab.forge.jlatexmath.Atom
    public Box createBox(TeXEnvironment teXEnvironment) {
        int style = teXEnvironment.getStyle();
        teXEnvironment.setStyle(this.style);
        Box boxCreateBox = this.f141555at.createBox(teXEnvironment);
        teXEnvironment.setStyle(style);
        return boxCreateBox;
    }
}
