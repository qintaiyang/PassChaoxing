package org.scilab.forge.jlatexmath;

import w80.InterfaceC41160f;
import y80.C41612a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class OverUnderBox extends Box {
    private final Box base;
    private final Box del;
    private final float kern;
    private final boolean over;
    private final Box script;

    @Override // org.scilab.forge.jlatexmath.Box
    public int getLastFontId() {
        return this.base.getLastFontId();
    }

    public OverUnderBox(Box box, Box box2, Box box3, float f11, boolean z11) {
        float width;
        float f12;
        float width2;
        this.base = box;
        this.del = box2;
        this.script = box3;
        this.kern = f11;
        this.over = z11;
        this.width = box.getWidth();
        float f13 = box.height;
        float f14 = 0.0f;
        if (z11) {
            width = box2.getWidth();
        } else {
            width = 0.0f;
        }
        float f15 = f13 + width;
        if (z11 && box3 != null) {
            f12 = box3.height + box3.depth + f11;
        } else {
            f12 = 0.0f;
        }
        this.height = f15 + f12;
        float f16 = box.depth;
        if (z11) {
            width2 = 0.0f;
        } else {
            width2 = box2.getWidth();
        }
        float f17 = f16 + width2;
        if (!z11 && box3 != null) {
            f14 = box3.height + box3.depth + f11;
        }
        this.depth = f17 + f14;
    }

    @Override // org.scilab.forge.jlatexmath.Box
    public void draw(InterfaceC41160f interfaceC41160f, float f11, float f12) {
        drawDebug(interfaceC41160f, f11, f12);
        this.base.draw(interfaceC41160f, f11, f12);
        float width = (f12 - this.base.height) - this.del.getWidth();
        Box box = this.del;
        box.setDepth(box.getHeight() + this.del.getDepth());
        this.del.setHeight(0.0f);
        if (this.over) {
            Box box2 = this.del;
            C41612a c41612aMo166519l = interfaceC41160f.mo166519l();
            interfaceC41160f.mo166513f(f11 + ((box2.height + box2.depth) * 0.75d), width);
            interfaceC41160f.mo166526s(1.5707963267948966d);
            this.del.draw(interfaceC41160f, 0.0f, 0.0f);
            interfaceC41160f.mo166529v(c41612aMo166519l);
            Box box3 = this.script;
            if (box3 != null) {
                box3.draw(interfaceC41160f, f11, (width - this.kern) - box3.depth);
            }
        }
        float f13 = f12 + this.base.depth;
        if (!this.over) {
            C41612a c41612aMo166519l2 = interfaceC41160f.mo166519l();
            interfaceC41160f.mo166513f(f11 + ((this.del.getHeight() + this.del.depth) * 0.75d), f13);
            interfaceC41160f.mo166526s(1.5707963267948966d);
            this.del.draw(interfaceC41160f, 0.0f, 0.0f);
            interfaceC41160f.mo166529v(c41612aMo166519l2);
            float width2 = f13 + this.del.getWidth();
            Box box4 = this.script;
            if (box4 != null) {
                box4.draw(interfaceC41160f, f11, width2 + this.kern + box4.height);
            }
        }
    }
}
