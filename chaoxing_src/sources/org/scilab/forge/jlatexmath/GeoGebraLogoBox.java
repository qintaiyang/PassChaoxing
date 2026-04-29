package org.scilab.forge.jlatexmath;

import w80.C41156b;
import w80.C41157c;
import w80.InterfaceC41160f;
import w80.InterfaceC41166l;
import y80.C41612a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class GeoGebraLogoBox extends Box {
    private static final C41157c gray = new C41157c(102, 102, 102);
    private static final C41157c blue = new C41157c(153, 153, 255);

    /* renamed from: st */
    private static final C41156b f141517st = new C41156b(3.8f, 0, 0, 4.0f);

    @Override // org.scilab.forge.jlatexmath.Box
    public int getLastFontId() {
        return 0;
    }

    private static void drawCircle(InterfaceC41160f interfaceC41160f, float f11, float f12) {
        interfaceC41160f.mo166531x(blue);
        interfaceC41160f.mo166513f(f11, f12);
        interfaceC41160f.mo166525r(0, 0, 8, 8, 0, 360);
        interfaceC41160f.mo166531x(C41157c.f149460j);
        interfaceC41160f.mo166515h(0, 0, 8, 8, 0, 360);
        interfaceC41160f.mo166513f(-f11, -f12);
    }

    public GeoGebraLogoBox(float f11, float f12) {
        this.depth = 0.0f;
        this.height = f12;
        this.width = f11;
        this.shift = 0.0f;
    }

    @Override // org.scilab.forge.jlatexmath.Box
    public void draw(InterfaceC41160f interfaceC41160f, float f11, float f12) {
        C41612a c41612aMo166519l = interfaceC41160f.mo166519l();
        C41157c c41157cMo166508a = interfaceC41160f.mo166508a();
        InterfaceC41166l interfaceC41166lMo166524q = interfaceC41160f.mo166524q();
        float f13 = this.height;
        interfaceC41160f.mo166513f(((0.25f * f13) / 2.15f) + f11, f12 - (f13 * 0.81395346f));
        interfaceC41160f.mo166531x(gray);
        interfaceC41160f.mo166516i(f141517st);
        float f14 = this.height;
        interfaceC41160f.mo166521n((f14 * 0.05f) / 2.15f, (f14 * 0.05f) / 2.15f);
        interfaceC41160f.mo166527t(-0.4537856055185257d, 20.5d, 17.5d);
        interfaceC41160f.mo166515h(0, 0, 43, 32, 0, 360);
        interfaceC41160f.mo166527t(0.4537856055185257d, 20.5d, 17.5d);
        interfaceC41160f.mo166516i(interfaceC41166lMo166524q);
        drawCircle(interfaceC41160f, 16.0f, -5.0f);
        drawCircle(interfaceC41160f, -1.0f, 7.0f);
        drawCircle(interfaceC41160f, 5.0f, 28.0f);
        drawCircle(interfaceC41160f, 27.0f, 24.0f);
        drawCircle(interfaceC41160f, 36.0f, 3.0f);
        interfaceC41160f.mo166516i(interfaceC41166lMo166524q);
        interfaceC41160f.mo166529v(c41612aMo166519l);
        interfaceC41160f.mo166531x(c41157cMo166508a);
    }
}
