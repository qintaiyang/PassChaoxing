package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class RuleAtom extends Atom {

    /* renamed from: h */
    private float f141548h;
    private int hunit;

    /* renamed from: r */
    private float f141549r;
    private int runit;

    /* renamed from: w */
    private float f141550w;
    private int wunit;

    @Override // org.scilab.forge.jlatexmath.Atom
    public Box createBox(TeXEnvironment teXEnvironment) {
        return new HorizontalRule(this.f141548h * SpaceAtom.getFactor(this.hunit, teXEnvironment), this.f141550w * SpaceAtom.getFactor(this.wunit, teXEnvironment), this.f141549r * SpaceAtom.getFactor(this.runit, teXEnvironment));
    }

    public RuleAtom(int i11, float f11, int i12, float f12, int i13, float f13) {
        this.wunit = i11;
        this.hunit = i12;
        this.runit = i13;
        this.f141550w = f11;
        this.f141548h = f12;
        this.f141549r = f13;
    }
}
