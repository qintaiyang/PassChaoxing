package org.scilab.forge.jlatexmath;

import w80.C41159e;
import w80.InterfaceC41160f;
import x80.C41329b;
import y80.AbstractC41615d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class JavaFontRenderingBox extends Box {
    private static C41159e font = new C41159e("Serif", 0, 10);
    private float size;
    private C41329b text;

    public JavaFontRenderingBox(String str, int i11, float f11, C41159e c41159e, boolean z11) {
        this.size = f11;
        C41329b c41329b = new C41329b(str, c41159e.m166547e(i11), null);
        this.text = c41329b;
        AbstractC41615d abstractC41615dM167262b = c41329b.m167262b();
        this.height = ((-abstractC41615dM167262b.mo168518d()) * f11) / 10.0f;
        this.depth = ((abstractC41615dM167262b.mo168515a() * f11) / 10.0f) - this.height;
        this.width = (((abstractC41615dM167262b.mo168516b() + abstractC41615dM167262b.mo168517c()) + 0.4f) * f11) / 10.0f;
    }

    @Override // org.scilab.forge.jlatexmath.Box
    public int getLastFontId() {
        return 0;
    }

    public static void setFont(String str) {
        font = new C41159e(str, 0, 10);
    }

    @Override // org.scilab.forge.jlatexmath.Box
    public void draw(InterfaceC41160f interfaceC41160f, float f11, float f12) {
        drawDebug(interfaceC41160f, f11, f12);
        interfaceC41160f.mo166513f(f11, f12);
        float f13 = this.size;
        interfaceC41160f.mo166521n(f13 * 0.1d, f13 * 0.1d);
        this.text.m167261a(interfaceC41160f, 0, 0);
        float f14 = this.size;
        interfaceC41160f.mo166521n(10.0f / f14, 10.0f / f14);
        interfaceC41160f.mo166513f(-f11, -f12);
    }

    public JavaFontRenderingBox(String str, int i11, float f11) {
        this(str, i11, f11, font, true);
    }
}
