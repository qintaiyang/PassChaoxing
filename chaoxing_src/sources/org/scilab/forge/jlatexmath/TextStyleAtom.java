package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class TextStyleAtom extends Atom {

    /* renamed from: at */
    private Atom f141559at;
    private String style;

    public TextStyleAtom(Atom atom, String str) {
        this.style = str;
        this.f141559at = atom;
    }

    @Override // org.scilab.forge.jlatexmath.Atom
    public Box createBox(TeXEnvironment teXEnvironment) {
        String textStyle = teXEnvironment.getTextStyle();
        teXEnvironment.setTextStyle(this.style);
        Box boxCreateBox = this.f141559at.createBox(teXEnvironment);
        teXEnvironment.setTextStyle(textStyle);
        return boxCreateBox;
    }
}
