package org.scilab.forge.jlatexmath;

import w80.C41156b;
import w80.InterfaceC41160f;
import w80.InterfaceC41166l;
import y80.C41616e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class OvalBox extends FramedBox {
    public OvalBox(FramedBox framedBox) {
        super(framedBox.box, framedBox.thickness, framedBox.space);
    }

    @Override // org.scilab.forge.jlatexmath.FramedBox, org.scilab.forge.jlatexmath.Box
    public void draw(InterfaceC41160f interfaceC41160f, float f11, float f12) {
        this.box.draw(interfaceC41160f, this.space + f11 + this.thickness, f12);
        InterfaceC41166l interfaceC41166lMo166524q = interfaceC41160f.mo166524q();
        interfaceC41160f.mo166516i(new C41156b(this.thickness, 0, 0));
        float f13 = this.thickness;
        float f14 = f13 / 2.0f;
        float fMin = Math.min(this.width - f13, (this.height + this.depth) - f13) * 0.5f;
        float f15 = f11 + f14;
        float f16 = this.height;
        float f17 = (f12 - f16) + f14;
        float f18 = this.width;
        float f19 = this.thickness;
        interfaceC41160f.mo166520m(new C41616e.a(f15, f17, f18 - f19, (f16 + this.depth) - f19, fMin, fMin));
        interfaceC41160f.mo166516i(interfaceC41166lMo166524q);
    }

    @Override // org.scilab.forge.jlatexmath.FramedBox, org.scilab.forge.jlatexmath.Box
    public int getLastFontId() {
        return this.box.getLastFontId();
    }
}
