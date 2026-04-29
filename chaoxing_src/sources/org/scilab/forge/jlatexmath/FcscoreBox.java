package org.scilab.forge.jlatexmath;

import w80.C41156b;
import w80.InterfaceC41160f;
import w80.InterfaceC41166l;
import y80.C41612a;
import y80.C41613b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class FcscoreBox extends Box {

    /* renamed from: N */
    private int f141514N;
    private float space;
    private boolean strike;
    private float thickness;

    @Override // org.scilab.forge.jlatexmath.Box
    public int getLastFontId() {
        return -1;
    }

    @Override // org.scilab.forge.jlatexmath.Box
    public void draw(InterfaceC41160f interfaceC41160f, float f11, float f12) {
        C41612a c41612aMo166519l = interfaceC41160f.mo166519l();
        InterfaceC41166l interfaceC41166lMo166524q = interfaceC41160f.mo166524q();
        double dM168504d = c41612aMo166519l.m168504d();
        double dM168505e = c41612aMo166519l.m168505e();
        if (dM168504d == dM168505e) {
            C41612a c41612aClone = c41612aMo166519l.clone();
            c41612aClone.m168508j(1.0d / dM168504d, 1.0d / dM168505e);
            interfaceC41160f.mo166529v(c41612aClone);
        } else {
            dM168504d = 1.0d;
        }
        int i11 = 0;
        interfaceC41160f.mo166516i(new C41156b((float) (this.thickness * dM168504d), 0, 0));
        float f13 = this.thickness / 2.0f;
        C41613b.a aVar = new C41613b.a();
        float f14 = this.space;
        float f15 = (float) (((f11 + f14) * dM168504d) + ((f14 / 2.0f) * dM168504d));
        int iRound = (int) Math.round((f14 + this.thickness) * dM168504d);
        while (i11 < this.f141514N) {
            double d11 = f15 + (f13 * dM168504d);
            double d12 = dM168504d;
            int i12 = iRound;
            aVar.m168514a(d11, (f12 - this.height) * dM168504d, d11, f12 * d12);
            interfaceC41160f.mo166514g(aVar);
            f15 += i12;
            i11++;
            iRound = i12;
            dM168504d = d12;
        }
        double d13 = dM168504d;
        float f16 = f15;
        if (this.strike) {
            float f17 = this.space;
            float f18 = this.height;
            aVar.m168514a((f11 + f17) * d13, (f12 - (f18 / 2.0f)) * d13, f16 - ((f17 * d13) / 2.0d), (f12 - (f18 / 2.0f)) * d13);
            interfaceC41160f.mo166514g(aVar);
        }
        interfaceC41160f.mo166529v(c41612aMo166519l);
        interfaceC41160f.mo166516i(interfaceC41166lMo166524q);
    }

    public FcscoreBox(int i11, float f11, float f12, float f13, boolean z11) {
        this.f141514N = i11;
        this.width = (i11 * (f12 + f13)) + (2.0f * f13);
        this.height = f11;
        this.depth = 0.0f;
        this.strike = z11;
        this.space = f13;
        this.thickness = f12;
    }
}
