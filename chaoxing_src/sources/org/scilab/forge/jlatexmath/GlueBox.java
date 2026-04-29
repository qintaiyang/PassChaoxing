package org.scilab.forge.jlatexmath;

import w80.InterfaceC41160f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class GlueBox extends Box {
    protected float shrink;
    protected float stretch;

    @Override // org.scilab.forge.jlatexmath.Box
    public int getLastFontId() {
        return -1;
    }

    public GlueBox(float f11, float f12, float f13) {
        this.width = f11;
        this.stretch = f12;
        this.shrink = f13;
    }

    @Override // org.scilab.forge.jlatexmath.Box
    public void draw(InterfaceC41160f interfaceC41160f, float f11, float f12) {
    }
}
