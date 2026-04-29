package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class SmashedAtom extends Atom {

    /* renamed from: at */
    private Atom f141551at;

    /* renamed from: d */
    private boolean f141552d;

    /* renamed from: h */
    private boolean f141553h;

    public SmashedAtom(Atom atom, String str) {
        this.f141553h = true;
        this.f141552d = true;
        this.f141551at = atom;
        if ("t".equals(str)) {
            this.f141552d = false;
        } else if ("b".equals(str)) {
            this.f141553h = false;
        }
    }

    @Override // org.scilab.forge.jlatexmath.Atom
    public Box createBox(TeXEnvironment teXEnvironment) {
        Box boxCreateBox = this.f141551at.createBox(teXEnvironment);
        if (this.f141553h) {
            boxCreateBox.setHeight(0.0f);
        }
        if (this.f141552d) {
            boxCreateBox.setDepth(0.0f);
        }
        return boxCreateBox;
    }

    public SmashedAtom(Atom atom) {
        this.f141553h = true;
        this.f141552d = true;
        this.f141551at = atom;
    }
}
