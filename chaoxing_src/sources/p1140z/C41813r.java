package p1140z;

import android.graphics.PointF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.layer.AbstractC3685a;
import java.util.ArrayList;
import java.util.List;
import p001a0.AbstractC0000a;
import p054c0.C3040a;
import p531e0.C32677h;
import p531e0.C32678i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41813r implements InterfaceC41815t, AbstractC0000a.b {

    /* renamed from: e */
    public static final float f151721e = 0.5519f;

    /* renamed from: a */
    public final LottieDrawable f151722a;

    /* renamed from: b */
    public final String f151723b;

    /* renamed from: c */
    public final AbstractC0000a<Float, Float> f151724c;

    /* renamed from: d */
    @Nullable
    public C32678i f151725d;

    /* renamed from: b */
    public static int m169093b(int i11, int i12) {
        int i13 = i11 / i12;
        return ((i11 ^ i12) >= 0 || i12 * i13 == i11) ? i13 : i13 - 1;
    }

    @Override // p001a0.AbstractC0000a.b
    /* renamed from: e */
    public void mo31e() {
        this.f151722a.invalidateSelf();
    }

    /* renamed from: g */
    public AbstractC0000a<Float, Float> m169095g() {
        return this.f151724c;
    }

    @Override // p1140z.InterfaceC41798c
    public String getName() {
        return this.f151723b;
    }

    public C41813r(LottieDrawable lottieDrawable, AbstractC3685a abstractC3685a, C32677h c32677h) {
        this.f151722a = lottieDrawable;
        this.f151723b = c32677h.m132866c();
        AbstractC0000a<Float, Float> abstractC0000aMo131785a = c32677h.m132865b().mo131785a();
        this.f151724c = abstractC0000aMo131785a;
        abstractC3685a.m9498i(abstractC0000aMo131785a);
        abstractC0000aMo131785a.m17a(this);
    }

    /* renamed from: d */
    public static int m169094d(int i11, int i12) {
        return i11 - (m169093b(i11, i12) * i12);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00a1  */
    @Override // p1140z.InterfaceC41815t
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C32678i mo169096h(C32678i c32678i) {
        PointF pointFM4828c;
        PointF pointFM4827b;
        boolean z11;
        List<C3040a> list;
        List<C3040a> listM132867a = c32678i.m132867a();
        if (listM132867a.size() > 2) {
            float fFloatValue = this.f151724c.mo24h().floatValue();
            if (fFloatValue != 0.0f) {
                C32678i c32678iM169097i = m169097i(c32678i);
                c32678iM169097i.m132872f(c32678i.m132868b().x, c32678i.m132868b().y);
                List<C3040a> listM132867a2 = c32678iM169097i.m132867a();
                boolean zM132870d = c32678i.m132870d();
                int i11 = 0;
                int i12 = 0;
                while (i11 < listM132867a.size()) {
                    C3040a c3040a = listM132867a.get(i11);
                    C3040a c3040a2 = listM132867a.get(m169094d(i11 - 1, listM132867a.size()));
                    C3040a c3040a3 = listM132867a.get(m169094d(i11 - 2, listM132867a.size()));
                    if (i11 == 0 && !zM132870d) {
                        pointFM4828c = c32678i.m132868b();
                    } else {
                        pointFM4828c = c3040a2.m4828c();
                    }
                    if (i11 == 0 && !zM132870d) {
                        pointFM4827b = pointFM4828c;
                    } else {
                        pointFM4827b = c3040a2.m4827b();
                    }
                    PointF pointFM4826a = c3040a.m4826a();
                    PointF pointFM4828c2 = c3040a3.m4828c();
                    PointF pointFM4828c3 = c3040a.m4828c();
                    if (!c32678i.m132870d() && i11 == 0) {
                        z11 = true;
                        if (i11 != listM132867a.size() - 1) {
                        }
                    } else {
                        z11 = false;
                    }
                    if (pointFM4827b.equals(pointFM4828c) && pointFM4826a.equals(pointFM4828c) && !z11) {
                        float f11 = pointFM4828c.x;
                        float f12 = f11 - pointFM4828c2.x;
                        float f13 = pointFM4828c.y;
                        float f14 = f13 - pointFM4828c2.y;
                        float f15 = pointFM4828c3.x - f11;
                        float f16 = pointFM4828c3.y - f13;
                        list = listM132867a;
                        float fHypot = (float) Math.hypot(f12, f14);
                        float fHypot2 = (float) Math.hypot(f15, f16);
                        float fMin = Math.min(fFloatValue / fHypot, 0.5f);
                        float fMin2 = Math.min(fFloatValue / fHypot2, 0.5f);
                        float f17 = pointFM4828c.x;
                        float f18 = ((pointFM4828c2.x - f17) * fMin) + f17;
                        float f19 = pointFM4828c.y;
                        float f21 = ((pointFM4828c2.y - f19) * fMin) + f19;
                        float f22 = ((pointFM4828c3.x - f17) * fMin2) + f17;
                        float f23 = ((pointFM4828c3.y - f19) * fMin2) + f19;
                        float f24 = f18 - ((f18 - f17) * 0.5519f);
                        float f25 = f21 - ((f21 - f19) * 0.5519f);
                        float f26 = f22 - ((f22 - f17) * 0.5519f);
                        float f27 = f23 - ((f23 - f19) * 0.5519f);
                        C3040a c3040a4 = listM132867a2.get(m169094d(i12 - 1, listM132867a2.size()));
                        C3040a c3040a5 = listM132867a2.get(i12);
                        c3040a4.m4830e(f18, f21);
                        c3040a4.m4832g(f18, f21);
                        if (i11 == 0) {
                            c32678iM169097i.m132872f(f18, f21);
                        }
                        c3040a5.m4829d(f24, f25);
                        C3040a c3040a6 = listM132867a2.get(i12 + 1);
                        c3040a5.m4830e(f26, f27);
                        c3040a5.m4832g(f22, f23);
                        c3040a6.m4829d(f22, f23);
                        i12 += 2;
                    } else {
                        list = listM132867a;
                        C3040a c3040a7 = listM132867a2.get(m169094d(i12 - 1, listM132867a2.size()));
                        C3040a c3040a8 = listM132867a2.get(i12);
                        c3040a7.m4830e(c3040a2.m4828c().x, c3040a2.m4828c().y);
                        c3040a7.m4832g(c3040a2.m4828c().x, c3040a2.m4828c().y);
                        c3040a8.m4829d(c3040a.m4828c().x, c3040a.m4828c().y);
                        i12++;
                    }
                    i11++;
                    listM132867a = list;
                }
                return c32678iM169097i;
            }
        }
        return c32678i;
    }

    @NonNull
    /* renamed from: i */
    public final C32678i m169097i(C32678i c32678i) {
        PointF pointFM4828c;
        PointF pointFM4827b;
        boolean z11;
        List<C3040a> listM132867a = c32678i.m132867a();
        boolean zM132870d = c32678i.m132870d();
        int i11 = 0;
        for (int size = listM132867a.size() - 1; size >= 0; size--) {
            C3040a c3040a = listM132867a.get(size);
            C3040a c3040a2 = listM132867a.get(m169094d(size - 1, listM132867a.size()));
            if (size == 0 && !zM132870d) {
                pointFM4828c = c32678i.m132868b();
            } else {
                pointFM4828c = c3040a2.m4828c();
            }
            if (size == 0 && !zM132870d) {
                pointFM4827b = pointFM4828c;
            } else {
                pointFM4827b = c3040a2.m4827b();
            }
            PointF pointFM4826a = c3040a.m4826a();
            if (!c32678i.m132870d() && size == 0 && size == listM132867a.size() - 1) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (pointFM4827b.equals(pointFM4828c) && pointFM4826a.equals(pointFM4828c) && !z11) {
                i11 += 2;
            } else {
                i11++;
            }
        }
        C32678i c32678i2 = this.f151725d;
        if (c32678i2 == null || c32678i2.m132867a().size() != i11) {
            ArrayList arrayList = new ArrayList(i11);
            for (int i12 = 0; i12 < i11; i12++) {
                arrayList.add(new C3040a());
            }
            this.f151725d = new C32678i(new PointF(0.0f, 0.0f), false, arrayList);
        }
        this.f151725d.m132871e(zM132870d);
        return this.f151725d;
    }

    @Override // p1140z.InterfaceC41798c
    /* renamed from: f */
    public void mo9497f(List<InterfaceC41798c> list, List<InterfaceC41798c> list2) {
    }
}
