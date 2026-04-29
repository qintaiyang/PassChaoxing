package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class GraphicsAtom extends Atom {
    private Atom base;

    /* renamed from: h */
    private int f141518h;

    /* renamed from: w */
    private int f141519w;
    private boolean first = true;
    private int interp = -1;

    @Override // org.scilab.forge.jlatexmath.Atom
    public Box createBox(TeXEnvironment teXEnvironment) {
        return null;
    }

    public GraphicsAtom(String str, String str2) {
        draw();
    }

    public void draw() {
    }
}
