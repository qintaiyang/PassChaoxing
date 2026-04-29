package org.scilab.forge.jlatexmath;

import w80.InterfaceC41160f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class ScaleBox extends Box {
    private Box box;
    private double xscl;
    private double yscl;

    public ScaleBox(Box box, double d11, double d12) {
        this.box = box;
        this.xscl = (Double.isNaN(d11) || Double.isInfinite(d11)) ? 0.0d : d11;
        this.yscl = (Double.isNaN(d12) || Double.isInfinite(d12)) ? 0.0d : d12;
        this.width = box.width * ((float) Math.abs(this.xscl));
        double d13 = this.yscl;
        this.height = (d13 > 0.0d ? box.height : -box.depth) * ((float) d13);
        this.depth = (d13 > 0.0d ? box.depth : -box.height) * ((float) d13);
        this.shift = box.shift * ((float) d13);
    }

    @Override // org.scilab.forge.jlatexmath.Box
    public int getLastFontId() {
        return this.box.getLastFontId();
    }

    @Override // org.scilab.forge.jlatexmath.Box
    public void draw(InterfaceC41160f interfaceC41160f, float f11, float f12) {
        float f13;
        drawDebug(interfaceC41160f, f11, f12);
        double d11 = this.xscl;
        if (d11 != 0.0d && this.yscl != 0.0d) {
            if (d11 < 0.0d) {
                f13 = this.width;
            } else {
                f13 = 0.0f;
            }
            interfaceC41160f.mo166513f(f11 + f13, f12);
            interfaceC41160f.mo166521n(this.xscl, this.yscl);
            this.box.draw(interfaceC41160f, 0.0f, 0.0f);
            interfaceC41160f.mo166521n(1.0d / this.xscl, 1.0d / this.yscl);
            interfaceC41160f.mo166513f((-f11) - f13, -f12);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ScaleBox(Box box, float f11) {
        double d11 = f11;
        this(box, d11, d11);
    }
}
