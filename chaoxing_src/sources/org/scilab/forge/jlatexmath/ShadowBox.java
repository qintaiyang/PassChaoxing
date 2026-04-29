package org.scilab.forge.jlatexmath;

import w80.C41156b;
import w80.InterfaceC41160f;
import w80.InterfaceC41166l;
import y80.AbstractC41615d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class ShadowBox extends FramedBox {
    private float shadowRule;

    public ShadowBox(FramedBox framedBox, float f11) {
        super(framedBox.box, framedBox.thickness, framedBox.space);
        this.shadowRule = f11;
        this.depth += f11;
        this.width += f11;
    }

    @Override // org.scilab.forge.jlatexmath.FramedBox, org.scilab.forge.jlatexmath.Box
    public void draw(InterfaceC41160f interfaceC41160f, float f11, float f12) {
        float f13 = this.thickness;
        float f14 = f13 / 2.0f;
        this.box.draw(interfaceC41160f, this.space + f11 + f13, f12);
        InterfaceC41166l interfaceC41166lMo166524q = interfaceC41160f.mo166524q();
        interfaceC41160f.mo166516i(new C41156b(this.thickness, 0, 0));
        float f15 = this.height;
        float f16 = this.width;
        float f17 = this.shadowRule;
        float f18 = this.thickness;
        interfaceC41160f.mo166523p(new AbstractC41615d.a(f11 + f14, (f12 - f15) + f14, (f16 - f17) - f18, ((f15 + this.depth) - f17) - f18));
        float fAbs = (float) Math.abs(1.0d / interfaceC41160f.mo166519l().m168504d());
        interfaceC41160f.mo166516i(new C41156b(fAbs, 0, 0));
        float f19 = this.shadowRule;
        interfaceC41160f.mo166512e(new AbstractC41615d.a((f11 + f19) - fAbs, ((this.depth + f12) - f19) - fAbs, this.width - f19, f19));
        float f21 = f11 + this.width;
        float f22 = this.shadowRule;
        float f23 = (f21 - f22) - fAbs;
        float f24 = this.height;
        interfaceC41160f.mo166512e(new AbstractC41615d.a(f23, (f12 - f24) + f14 + f22, f22, ((this.depth + f24) - (2.0f * f22)) - f14));
        interfaceC41160f.mo166516i(interfaceC41166lMo166524q);
    }

    @Override // org.scilab.forge.jlatexmath.FramedBox, org.scilab.forge.jlatexmath.Box
    public int getLastFontId() {
        return this.box.getLastFontId();
    }
}
