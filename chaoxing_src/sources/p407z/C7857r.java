package p407z;

import a0.a;
import android.graphics.PointF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.layer.AbstractC3160a;
import java.util.ArrayList;
import java.util.List;
import p024c0.C2635a;
import p190e0.C5785h;
import p190e0.C5786i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7857r implements InterfaceC7859t, a.b {

    /* renamed from: e */
    public static final float f24461e = 0.5519f;

    /* renamed from: a */
    public final LottieDrawable f24462a;

    /* renamed from: b */
    public final String f24463b;

    /* renamed from: c */
    public final a<Float, Float> f24464c;

    /* renamed from: d */
    @Nullable
    public C5786i f24465d;

    /* renamed from: b */
    public static int m25919b(int i9, int i10) {
        int i11 = i9 / i10;
        return ((i9 ^ i10) >= 0 || i10 * i11 == i9) ? i11 : i11 - 1;
    }

    /* renamed from: e */
    public void m25921e() {
        this.f24462a.invalidateSelf();
    }

    /* renamed from: g */
    public a<Float, Float> m25922g() {
        return this.f24464c;
    }

    @Override // p407z.InterfaceC7842c
    public String getName() {
        return this.f24463b;
    }

    public C7857r(LottieDrawable lottieDrawable, AbstractC3160a abstractC3160a, C5785h c5785h) {
        this.f24462a = lottieDrawable;
        this.f24463b = c5785h.m19384c();
        a<Float, Float> aVarMo19064a = c5785h.m19383b().mo19064a();
        this.f24464c = aVarMo19064a;
        abstractC3160a.m6210i(aVarMo19064a);
        aVarMo19064a.a(this);
    }

    /* renamed from: d */
    public static int m25920d(int i9, int i10) {
        return i9 - (m25919b(i9, i10) * i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00a1  */
    @Override // p407z.InterfaceC7859t
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C5786i mo25923h(C5786i c5786i) {
        PointF pointFM2024c;
        PointF pointFM2023b;
        boolean z9;
        List<C2635a> list;
        List<C2635a> listM19385a = c5786i.m19385a();
        if (listM19385a.size() > 2) {
            float fFloatValue = ((Float) this.f24464c.h()).floatValue();
            if (fFloatValue != 0.0f) {
                C5786i c5786iM25924i = m25924i(c5786i);
                c5786iM25924i.m19390f(c5786i.m19386b().x, c5786i.m19386b().y);
                List<C2635a> listM19385a2 = c5786iM25924i.m19385a();
                boolean zM19388d = c5786i.m19388d();
                int i9 = 0;
                int i10 = 0;
                while (i9 < listM19385a.size()) {
                    C2635a c2635a = listM19385a.get(i9);
                    C2635a c2635a2 = listM19385a.get(m25920d(i9 - 1, listM19385a.size()));
                    C2635a c2635a3 = listM19385a.get(m25920d(i9 - 2, listM19385a.size()));
                    if (i9 == 0 && !zM19388d) {
                        pointFM2024c = c5786i.m19386b();
                    } else {
                        pointFM2024c = c2635a2.m2024c();
                    }
                    if (i9 == 0 && !zM19388d) {
                        pointFM2023b = pointFM2024c;
                    } else {
                        pointFM2023b = c2635a2.m2023b();
                    }
                    PointF pointFM2022a = c2635a.m2022a();
                    PointF pointFM2024c2 = c2635a3.m2024c();
                    PointF pointFM2024c3 = c2635a.m2024c();
                    if (!c5786i.m19388d() && i9 == 0) {
                        z9 = true;
                        if (i9 != listM19385a.size() - 1) {
                        }
                    } else {
                        z9 = false;
                    }
                    if (pointFM2023b.equals(pointFM2024c) && pointFM2022a.equals(pointFM2024c) && !z9) {
                        float f10 = pointFM2024c.x;
                        float f11 = f10 - pointFM2024c2.x;
                        float f12 = pointFM2024c.y;
                        float f13 = f12 - pointFM2024c2.y;
                        float f14 = pointFM2024c3.x - f10;
                        float f15 = pointFM2024c3.y - f12;
                        list = listM19385a;
                        float fHypot = (float) Math.hypot(f11, f13);
                        float fHypot2 = (float) Math.hypot(f14, f15);
                        float fMin = Math.min(fFloatValue / fHypot, 0.5f);
                        float fMin2 = Math.min(fFloatValue / fHypot2, 0.5f);
                        float f16 = pointFM2024c.x;
                        float f17 = ((pointFM2024c2.x - f16) * fMin) + f16;
                        float f18 = pointFM2024c.y;
                        float f19 = ((pointFM2024c2.y - f18) * fMin) + f18;
                        float f20 = ((pointFM2024c3.x - f16) * fMin2) + f16;
                        float f21 = ((pointFM2024c3.y - f18) * fMin2) + f18;
                        float f22 = f17 - ((f17 - f16) * 0.5519f);
                        float f23 = f19 - ((f19 - f18) * 0.5519f);
                        float f24 = f20 - ((f20 - f16) * 0.5519f);
                        float f25 = f21 - ((f21 - f18) * 0.5519f);
                        C2635a c2635a4 = listM19385a2.get(m25920d(i10 - 1, listM19385a2.size()));
                        C2635a c2635a5 = listM19385a2.get(i10);
                        c2635a4.m2026e(f17, f19);
                        c2635a4.m2028g(f17, f19);
                        if (i9 == 0) {
                            c5786iM25924i.m19390f(f17, f19);
                        }
                        c2635a5.m2025d(f22, f23);
                        C2635a c2635a6 = listM19385a2.get(i10 + 1);
                        c2635a5.m2026e(f24, f25);
                        c2635a5.m2028g(f20, f21);
                        c2635a6.m2025d(f20, f21);
                        i10 += 2;
                    } else {
                        list = listM19385a;
                        C2635a c2635a7 = listM19385a2.get(m25920d(i10 - 1, listM19385a2.size()));
                        C2635a c2635a8 = listM19385a2.get(i10);
                        c2635a7.m2026e(c2635a2.m2024c().x, c2635a2.m2024c().y);
                        c2635a7.m2028g(c2635a2.m2024c().x, c2635a2.m2024c().y);
                        c2635a8.m2025d(c2635a.m2024c().x, c2635a.m2024c().y);
                        i10++;
                    }
                    i9++;
                    listM19385a = list;
                }
                return c5786iM25924i;
            }
        }
        return c5786i;
    }

    @NonNull
    /* renamed from: i */
    public final C5786i m25924i(C5786i c5786i) {
        PointF pointFM2024c;
        PointF pointFM2023b;
        boolean z9;
        List<C2635a> listM19385a = c5786i.m19385a();
        boolean zM19388d = c5786i.m19388d();
        int i9 = 0;
        for (int size = listM19385a.size() - 1; size >= 0; size--) {
            C2635a c2635a = listM19385a.get(size);
            C2635a c2635a2 = listM19385a.get(m25920d(size - 1, listM19385a.size()));
            if (size == 0 && !zM19388d) {
                pointFM2024c = c5786i.m19386b();
            } else {
                pointFM2024c = c2635a2.m2024c();
            }
            if (size == 0 && !zM19388d) {
                pointFM2023b = pointFM2024c;
            } else {
                pointFM2023b = c2635a2.m2023b();
            }
            PointF pointFM2022a = c2635a.m2022a();
            if (!c5786i.m19388d() && size == 0 && size == listM19385a.size() - 1) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (pointFM2023b.equals(pointFM2024c) && pointFM2022a.equals(pointFM2024c) && !z9) {
                i9 += 2;
            } else {
                i9++;
            }
        }
        C5786i c5786i2 = this.f24465d;
        if (c5786i2 == null || c5786i2.m19385a().size() != i9) {
            ArrayList arrayList = new ArrayList(i9);
            for (int i10 = 0; i10 < i9; i10++) {
                arrayList.add(new C2635a());
            }
            this.f24465d = new C5786i(new PointF(0.0f, 0.0f), false, arrayList);
        }
        this.f24465d.m19389e(zM19388d);
        return this.f24465d;
    }

    @Override // p407z.InterfaceC7842c
    /* renamed from: f */
    public void mo6209f(List<InterfaceC7842c> list, List<InterfaceC7842c> list2) {
    }
}
