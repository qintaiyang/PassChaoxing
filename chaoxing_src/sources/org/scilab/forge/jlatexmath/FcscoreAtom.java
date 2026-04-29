package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class FcscoreAtom extends Atom {

    /* renamed from: N */
    private int f141513N;

    @Override // org.scilab.forge.jlatexmath.Atom
    public Box createBox(TeXEnvironment teXEnvironment) {
        float factor = SpaceAtom.getFactor(5, teXEnvironment) * 12.0f;
        int i11 = this.f141513N;
        return new FcscoreBox(i11 == 5 ? 4 : i11, 1.0f * factor, 0.07f * factor, factor * 0.125f, i11 == 5);
    }

    @Override // org.scilab.forge.jlatexmath.Atom
    public int getLeftType() {
        return 0;
    }

    @Override // org.scilab.forge.jlatexmath.Atom
    public int getRightType() {
        return 0;
    }

    public FcscoreAtom(int i11) {
        this.f141513N = i11;
    }
}
