package org.scilab.forge.jlatexmath;

import w80.InterfaceC41160f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class ReflectBox extends Box {
    private Box box;

    @Override // org.scilab.forge.jlatexmath.Box
    public int getLastFontId() {
        return this.box.getLastFontId();
    }

    public ReflectBox(Box box) {
        this.box = box;
        this.width = box.width;
        this.height = box.height;
        this.depth = box.depth;
        this.shift = box.shift;
    }

    @Override // org.scilab.forge.jlatexmath.Box
    public void draw(InterfaceC41160f interfaceC41160f, float f11, float f12) {
        drawDebug(interfaceC41160f, f11, f12);
        interfaceC41160f.mo166513f(f11, f12);
        interfaceC41160f.mo166521n(-1.0d, 1.0d);
        this.box.draw(interfaceC41160f, -this.width, 0.0f);
        interfaceC41160f.mo166521n(-1.0d, 1.0d);
        interfaceC41160f.mo166513f(-f11, -f12);
    }
}
