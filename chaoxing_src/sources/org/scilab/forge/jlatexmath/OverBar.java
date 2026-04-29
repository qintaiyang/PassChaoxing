package org.scilab.forge.jlatexmath;

import w80.InterfaceC41160f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class OverBar extends VerticalBox {
    public OverBar(Box box, float f11, float f12) {
        add(new StrutBox(0.0f, f12, 0.0f, 0.0f));
        add(new HorizontalRule(f12, box.getWidth(), 0.0f));
        add(new StrutBox(0.0f, f11, 0.0f, 0.0f));
        add(box);
    }

    @Override // org.scilab.forge.jlatexmath.VerticalBox, org.scilab.forge.jlatexmath.Box
    public /* bridge */ /* synthetic */ void add(int i11, Box box) {
        super.add(i11, box);
    }

    @Override // org.scilab.forge.jlatexmath.VerticalBox, org.scilab.forge.jlatexmath.Box
    public /* bridge */ /* synthetic */ void draw(InterfaceC41160f interfaceC41160f, float f11, float f12) {
        super.draw(interfaceC41160f, f11, f12);
    }

    @Override // org.scilab.forge.jlatexmath.VerticalBox, org.scilab.forge.jlatexmath.Box
    public /* bridge */ /* synthetic */ int getLastFontId() {
        return super.getLastFontId();
    }

    @Override // org.scilab.forge.jlatexmath.VerticalBox
    public /* bridge */ /* synthetic */ int getSize() {
        return super.getSize();
    }
}
