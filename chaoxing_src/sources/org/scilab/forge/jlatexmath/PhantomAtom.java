package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class PhantomAtom extends Atom implements Row {

    /* renamed from: d */
    private boolean f141528d;
    private RowAtom elements;

    /* renamed from: h */
    private boolean f141529h;

    /* renamed from: w */
    private boolean f141530w;

    public PhantomAtom(Atom atom) {
        this.f141530w = true;
        this.f141529h = true;
        this.f141528d = true;
        if (atom == null) {
            this.elements = new RowAtom();
        } else {
            this.elements = new RowAtom(atom);
        }
    }

    @Override // org.scilab.forge.jlatexmath.Atom
    public Box createBox(TeXEnvironment teXEnvironment) {
        Box boxCreateBox = this.elements.createBox(teXEnvironment);
        return new StrutBox(this.f141530w ? boxCreateBox.getWidth() : 0.0f, this.f141529h ? boxCreateBox.getHeight() : 0.0f, this.f141528d ? boxCreateBox.getDepth() : 0.0f, boxCreateBox.getShift());
    }

    @Override // org.scilab.forge.jlatexmath.Atom
    public int getLeftType() {
        return this.elements.getLeftType();
    }

    @Override // org.scilab.forge.jlatexmath.Atom
    public int getRightType() {
        return this.elements.getRightType();
    }

    @Override // org.scilab.forge.jlatexmath.Row
    public void setPreviousAtom(Dummy dummy) {
        this.elements.setPreviousAtom(dummy);
    }

    public PhantomAtom(Atom atom, boolean z11, boolean z12, boolean z13) {
        this(atom);
        this.f141530w = z11;
        this.f141529h = z12;
        this.f141528d = z13;
    }
}
