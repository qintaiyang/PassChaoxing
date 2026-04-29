package p900qw;

import android.animation.ValueAnimator;
import p501d1.InterfaceC32369r;
import p793nw.C38025d;
import p841ow.InterpolatorC38840b;
import pw.C39143d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: qw.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C39338j extends C39143d {
    @Override // pw.C39143d, pw.AbstractC39145f
    /* renamed from: s */
    public ValueAnimator mo159363s() {
        Float fValueOf = Float.valueOf(1.0f);
        float[] fArr = {0.0f, 0.7f, 1.0f};
        return new C38025d(this).m156631m(fArr, Float.valueOf(0.0f), fValueOf, fValueOf).m156619a(fArr, 255, Integer.valueOf(InterfaceC32369r.f125198e1), 0).m156621c(1000L).m156626h(InterpolatorC38840b.m158625b(0.21f, 0.53f, 0.56f, 0.8f, fArr)).m156620b();
    }

    public C39338j() {
        m159372D(0.0f);
    }
}
