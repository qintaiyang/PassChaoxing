package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class ResizeAtom extends Atom {
    private Atom base;

    /* renamed from: h */
    private float f141535h;
    private int hunit;
    private boolean keepaspectratio;

    /* renamed from: w */
    private float f141536w;
    private int wunit;

    @Override // org.scilab.forge.jlatexmath.Atom
    public Box createBox(TeXEnvironment teXEnvironment) {
        double dMin;
        double d11;
        double d12;
        Box boxCreateBox = this.base.createBox(teXEnvironment);
        int i11 = this.wunit;
        if (i11 == -1 && this.hunit == -1) {
            return boxCreateBox;
        }
        if (i11 == -1 || this.hunit == -1) {
            dMin = (i11 == -1 || this.hunit != -1) ? (this.f141535h * SpaceAtom.getFactor(this.hunit, teXEnvironment)) / boxCreateBox.height : (this.f141536w * SpaceAtom.getFactor(i11, teXEnvironment)) / boxCreateBox.width;
        } else {
            double factor = (this.f141536w * SpaceAtom.getFactor(i11, teXEnvironment)) / boxCreateBox.width;
            double factor2 = (this.f141535h * SpaceAtom.getFactor(this.hunit, teXEnvironment)) / boxCreateBox.height;
            if (!this.keepaspectratio) {
                d11 = factor2;
                d12 = factor;
                return new ScaleBox(boxCreateBox, d12, d11);
            }
            dMin = Math.min(factor, factor2);
        }
        d12 = dMin;
        d11 = d12;
        return new ScaleBox(boxCreateBox, d12, d11);
    }

    @Override // org.scilab.forge.jlatexmath.Atom
    public int getLeftType() {
        return this.base.getLeftType();
    }

    @Override // org.scilab.forge.jlatexmath.Atom
    public int getRightType() {
        return this.base.getRightType();
    }

    public ResizeAtom(Atom atom, String str, String str2, boolean z11) {
        this.type = atom.type;
        this.base = atom;
        this.keepaspectratio = z11;
        float[] length = SpaceAtom.getLength(str == null ? "" : str);
        float[] length2 = SpaceAtom.getLength(str2 == null ? "" : str2);
        if (length.length != 2) {
            this.wunit = -1;
        } else {
            this.wunit = (int) length[0];
            this.f141536w = length[1];
        }
        if (length2.length != 2) {
            this.hunit = -1;
        } else {
            this.hunit = (int) length2[0];
            this.f141535h = length2[1];
        }
    }
}
