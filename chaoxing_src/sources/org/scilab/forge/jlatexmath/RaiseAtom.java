package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class RaiseAtom extends Atom {
    private Atom base;

    /* renamed from: d */
    private float f141532d;
    private int dunit;

    /* renamed from: h */
    private float f141533h;
    private int hunit;

    /* renamed from: r */
    private float f141534r;
    private int runit;

    @Override // org.scilab.forge.jlatexmath.Atom
    public Box createBox(TeXEnvironment teXEnvironment) {
        Box boxCreateBox = this.base.createBox(teXEnvironment);
        int i11 = this.runit;
        if (i11 == -1) {
            boxCreateBox.setShift(0.0f);
        } else {
            boxCreateBox.setShift((-this.f141534r) * SpaceAtom.getFactor(i11, teXEnvironment));
        }
        if (this.hunit == -1) {
            return boxCreateBox;
        }
        HorizontalBox horizontalBox = new HorizontalBox(boxCreateBox);
        horizontalBox.setHeight(this.f141533h * SpaceAtom.getFactor(this.hunit, teXEnvironment));
        int i12 = this.dunit;
        if (i12 == -1) {
            horizontalBox.setDepth(0.0f);
            return horizontalBox;
        }
        horizontalBox.setDepth(this.f141532d * SpaceAtom.getFactor(i12, teXEnvironment));
        return horizontalBox;
    }

    @Override // org.scilab.forge.jlatexmath.Atom
    public int getLeftType() {
        return this.base.getLeftType();
    }

    @Override // org.scilab.forge.jlatexmath.Atom
    public int getRightType() {
        return this.base.getRightType();
    }

    public RaiseAtom(Atom atom, int i11, float f11, int i12, float f12, int i13, float f13) {
        this.base = atom;
        this.runit = i11;
        this.f141534r = f11;
        this.hunit = i12;
        this.f141533h = f12;
        this.dunit = i13;
        this.f141532d = f13;
    }
}
