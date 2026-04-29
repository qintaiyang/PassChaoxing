package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class MonoScaleAtom extends ScaleAtom {
    private float factor;

    /* JADX WARN: Illegal instructions before constructor call */
    public MonoScaleAtom(Atom atom, float f11) {
        double d11 = f11;
        super(atom, d11, d11);
        this.factor = f11;
    }

    @Override // org.scilab.forge.jlatexmath.ScaleAtom, org.scilab.forge.jlatexmath.Atom
    public Box createBox(TeXEnvironment teXEnvironment) {
        TeXEnvironment teXEnvironmentCopy = teXEnvironment.copy();
        float scaleFactor = teXEnvironmentCopy.getScaleFactor();
        teXEnvironmentCopy.setScaleFactor(this.factor);
        return new ScaleBox(this.base.createBox(teXEnvironmentCopy), this.factor / scaleFactor);
    }
}
