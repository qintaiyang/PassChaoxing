package org.scilab.forge.jlatexmath;

import w80.InterfaceC41160f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class StrutBox extends Box {
    @Override // org.scilab.forge.jlatexmath.Box
    public int getLastFontId() {
        return -1;
    }

    public StrutBox(float f11, float f12, float f13, float f14) {
        this.width = f11;
        this.height = f12;
        this.depth = f13;
        this.shift = f14;
    }

    @Override // org.scilab.forge.jlatexmath.Box
    public void draw(InterfaceC41160f interfaceC41160f, float f11, float f12) {
    }
}
