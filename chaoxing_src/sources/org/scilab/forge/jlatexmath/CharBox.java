package org.scilab.forge.jlatexmath;

import w80.C41159e;
import w80.InterfaceC41160f;
import y80.C41612a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class CharBox extends Box {
    private final char[] arr = new char[1];

    /* renamed from: cf */
    private final CharFont f141508cf;
    private float italic;
    private final float size;

    public void addItalicCorrectionToWidth() {
        this.width += this.italic;
        this.italic = 0.0f;
    }

    @Override // org.scilab.forge.jlatexmath.Box
    public int getLastFontId() {
        return this.f141508cf.fontId;
    }

    public String toString() {
        return super.toString() + "=" + this.f141508cf.f141509c;
    }

    public CharBox(Char r22) {
        this.f141508cf = r22.getCharFont();
        this.size = r22.getMetrics().getSize();
        this.width = r22.getWidth();
        this.height = r22.getHeight();
        this.depth = r22.getDepth();
        this.italic = r22.getItalic();
    }

    @Override // org.scilab.forge.jlatexmath.Box
    public void draw(InterfaceC41160f interfaceC41160f, float f11, float f12) {
        drawDebug(interfaceC41160f, f11, f12);
        C41612a c41612aMo166519l = interfaceC41160f.mo166519l();
        interfaceC41160f.mo166513f(f11, f12);
        C41159e font = FontInfo.getFont(this.f141508cf.fontId);
        if (Math.abs(this.size - TeXFormula.FONT_SCALE_FACTOR) > 1.0E-7f) {
            float f13 = this.size;
            float f14 = TeXFormula.FONT_SCALE_FACTOR;
            interfaceC41160f.mo166521n(f13 / f14, f13 / f14);
        }
        if (interfaceC41160f.mo166517j() != font) {
            interfaceC41160f.mo166530w(font);
        }
        char[] cArr = this.arr;
        cArr[0] = this.f141508cf.f141509c;
        interfaceC41160f.mo166518k(cArr, 0, 1, 0, 0);
        interfaceC41160f.mo166529v(c41612aMo166519l);
    }
}
