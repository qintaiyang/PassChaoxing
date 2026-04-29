package p407z;

import a0.a;
import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.InterfaceC3183s0;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.PolystarShape;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.AbstractC3160a;
import j0.j;
import java.util.List;
import p024c0.C2638d;
import p232i0.C6005i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7854o implements InterfaceC7853n, a.b, InterfaceC7850k {

    /* renamed from: p */
    public static final float f24422p = 0.47829f;

    /* renamed from: q */
    public static final float f24423q = 0.25f;

    /* renamed from: b */
    public final String f24425b;

    /* renamed from: c */
    public final LottieDrawable f24426c;

    /* renamed from: d */
    public final PolystarShape.Type f24427d;

    /* renamed from: e */
    public final boolean f24428e;

    /* renamed from: f */
    public final boolean f24429f;

    /* renamed from: g */
    public final a0.a<?, Float> f24430g;

    /* renamed from: h */
    public final a0.a<?, PointF> f24431h;

    /* renamed from: i */
    public final a0.a<?, Float> f24432i;

    /* renamed from: j */
    @Nullable
    public final a0.a<?, Float> f24433j;

    /* renamed from: k */
    public final a0.a<?, Float> f24434k;

    /* renamed from: l */
    @Nullable
    public final a0.a<?, Float> f24435l;

    /* renamed from: m */
    public final a0.a<?, Float> f24436m;

    /* renamed from: o */
    public boolean f24438o;

    /* renamed from: a */
    public final Path f24424a = new Path();

    /* renamed from: n */
    public final C7841b f24437n = new C7841b();

    /* renamed from: j */
    private void m25912j() {
        this.f24438o = false;
        this.f24426c.invalidateSelf();
    }

    @Override // p407z.InterfaceC7842c
    /* renamed from: f */
    public void mo6209f(List<InterfaceC7842c> list, List<InterfaceC7842c> list2) {
        for (int i9 = 0; i9 < list.size(); i9++) {
            InterfaceC7842c interfaceC7842c = list.get(i9);
            if (interfaceC7842c instanceof C7861v) {
                C7861v c7861v = (C7861v) interfaceC7842c;
                if (c7861v.m25932j() == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.f24437n.m25889a(c7861v);
                    c7861v.m25927b(this);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z.o$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f24439a;

        static {
            int[] iArr = new int[PolystarShape.Type.values().length];
            f24439a = iArr;
            try {
                iArr[PolystarShape.Type.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24439a[PolystarShape.Type.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: b */
    public final void m25913b() {
        double d10;
        int iFloor = (int) Math.floor(((Float) this.f24430g.h()).floatValue());
        double radians = Math.toRadians((this.f24432i == null ? 0.0d : ((Float) r2.h()).floatValue()) - 90.0d);
        double d11 = iFloor;
        float fFloatValue = ((Float) this.f24436m.h()).floatValue() / 100.0f;
        float fFloatValue2 = ((Float) this.f24434k.h()).floatValue();
        double d12 = fFloatValue2;
        float fCos = (float) (Math.cos(radians) * d12);
        float fSin = (float) (Math.sin(radians) * d12);
        this.f24424a.moveTo(fCos, fSin);
        double d13 = (float) (6.283185307179586d / d11);
        double d14 = radians + d13;
        double dCeil = Math.ceil(d11);
        int i9 = 0;
        while (i9 < dCeil) {
            float fCos2 = (float) (Math.cos(d14) * d12);
            int i10 = i9;
            double d15 = d14;
            float fSin2 = (float) (d12 * Math.sin(d14));
            if (fFloatValue != 0.0f) {
                d10 = dCeil;
                double dAtan2 = (float) (Math.atan2(fSin, fCos) - 1.5707963267948966d);
                float fCos3 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                double dAtan22 = (float) (Math.atan2(fSin2, fCos2) - 1.5707963267948966d);
                float f10 = fFloatValue2 * fFloatValue * 0.25f;
                this.f24424a.cubicTo(fCos - (f10 * fCos3), fSin - (f10 * fSin3), fCos2 + (((float) Math.cos(dAtan22)) * f10), fSin2 + (f10 * ((float) Math.sin(dAtan22))), fCos2, fSin2);
                fCos = fCos2;
                fSin = fSin2;
            } else {
                fSin = fSin2;
                d10 = dCeil;
                fCos = fCos2;
                this.f24424a.lineTo(fCos, fSin);
            }
            d14 = d15 + d13;
            i9 = i10 + 1;
            dCeil = d10;
        }
        PointF pointF = (PointF) this.f24431h.h();
        this.f24424a.offset(pointF.x, pointF.y);
        this.f24424a.close();
    }

    @Override // p024c0.InterfaceC2639e
    /* renamed from: d */
    public <T> void mo2048d(T t9, @Nullable j<T> jVar) {
        a0.a<?, Float> aVar;
        a0.a<?, Float> aVar2;
        if (t9 == InterfaceC3183s0.f5578w) {
            this.f24430g.n(jVar);
            return;
        }
        if (t9 == InterfaceC3183s0.f5579x) {
            this.f24432i.n(jVar);
            return;
        }
        if (t9 == InterfaceC3183s0.f5569n) {
            this.f24431h.n(jVar);
            return;
        }
        if (t9 == InterfaceC3183s0.f5580y && (aVar2 = this.f24433j) != null) {
            aVar2.n(jVar);
            return;
        }
        if (t9 == InterfaceC3183s0.f5581z) {
            this.f24434k.n(jVar);
            return;
        }
        if (t9 == InterfaceC3183s0.f5541A && (aVar = this.f24435l) != null) {
            aVar.n(jVar);
        } else if (t9 == InterfaceC3183s0.f5542B) {
            this.f24436m.n(jVar);
        }
    }

    @Override // p407z.InterfaceC7842c
    public String getName() {
        return this.f24425b;
    }

    @Override // p407z.InterfaceC7853n
    public Path getPath() {
        if (this.f24438o) {
            return this.f24424a;
        }
        this.f24424a.reset();
        if (this.f24428e) {
            this.f24438o = true;
            return this.f24424a;
        }
        int i9 = a.f24439a[this.f24427d.ordinal()];
        if (i9 == 1) {
            m25915i();
        } else if (i9 == 2) {
            m25913b();
        }
        this.f24424a.close();
        this.f24437n.m25890b(this.f24424a);
        this.f24438o = true;
        return this.f24424a;
    }

    /* renamed from: i */
    public final void m25915i() {
        int i9;
        float f10;
        float f11;
        float fCos;
        float fSin;
        float f12;
        float f13;
        double d10;
        float f14;
        int i10;
        float f15;
        double d11;
        float f16;
        float f17;
        double d12;
        float f18;
        float f19;
        float fFloatValue = ((Float) this.f24430g.h()).floatValue();
        double radians = Math.toRadians((this.f24432i == null ? 0.0d : ((Float) r2.h()).floatValue()) - 90.0d);
        double d13 = fFloatValue;
        float f20 = (float) (6.283185307179586d / d13);
        if (this.f24429f) {
            f20 *= -1.0f;
        }
        float f21 = f20 / 2.0f;
        float f22 = fFloatValue - ((int) fFloatValue);
        int i11 = (f22 > 0.0f ? 1 : (f22 == 0.0f ? 0 : -1));
        if (i11 != 0) {
            radians += (1.0f - f22) * f21;
        }
        float fFloatValue2 = ((Float) this.f24434k.h()).floatValue();
        float fFloatValue3 = ((Float) this.f24433j.h()).floatValue();
        a0.a<?, Float> aVar = this.f24435l;
        float fFloatValue4 = aVar != null ? ((Float) aVar.h()).floatValue() / 100.0f : 0.0f;
        a0.a<?, Float> aVar2 = this.f24436m;
        float fFloatValue5 = aVar2 != null ? ((Float) aVar2.h()).floatValue() / 100.0f : 0.0f;
        if (i11 != 0) {
            f14 = ((fFloatValue2 - fFloatValue3) * f22) + fFloatValue3;
            i9 = i11;
            f10 = 0.0f;
            double d14 = f14;
            f11 = 2.0f;
            float fCos2 = (float) (d14 * Math.cos(radians));
            fSin = (float) (d14 * Math.sin(radians));
            this.f24424a.moveTo(fCos2, fSin);
            d10 = radians + ((f20 * f22) / 2.0f);
            f12 = f22;
            fCos = fCos2;
            f13 = f21;
        } else {
            i9 = i11;
            f10 = 0.0f;
            f11 = 2.0f;
            double d15 = fFloatValue2;
            fCos = (float) (Math.cos(radians) * d15);
            fSin = (float) (d15 * Math.sin(radians));
            this.f24424a.moveTo(fCos, fSin);
            f12 = f22;
            f13 = f21;
            d10 = radians + f13;
            f14 = 0.0f;
        }
        double dCeil = Math.ceil(d13) * 2.0d;
        int i12 = 0;
        boolean z9 = false;
        double d16 = d10;
        float f23 = fSin;
        float f24 = fCos;
        double d17 = d16;
        while (true) {
            double d18 = i12;
            if (d18 >= dCeil) {
                PointF pointF = (PointF) this.f24431h.h();
                this.f24424a.offset(pointF.x, pointF.y);
                this.f24424a.close();
                return;
            }
            float f25 = z9 ? fFloatValue2 : fFloatValue3;
            if (f14 == f10 || d18 != dCeil - 2.0d) {
                i10 = i12;
                f15 = f13;
            } else {
                i10 = i12;
                f15 = (f20 * f12) / f11;
            }
            if (f14 == f10 || d18 != dCeil - 1.0d) {
                d11 = d18;
                f16 = f25;
            } else {
                d11 = d18;
                f16 = f14;
            }
            double d19 = f16;
            float fCos3 = (float) (d19 * Math.cos(d17));
            float f26 = f20;
            float fSin2 = (float) (d19 * Math.sin(d17));
            if (fFloatValue4 == f10 && fFloatValue5 == f10) {
                this.f24424a.lineTo(fCos3, fSin2);
                f19 = fCos3;
                f18 = fSin2;
                f17 = f13;
                d12 = d17;
            } else {
                f17 = f13;
                d12 = d17;
                double dAtan2 = (float) (Math.atan2(f23, f24) - 1.5707963267948966d);
                float fCos4 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                float f27 = f24;
                float f28 = f23;
                f18 = fSin2;
                double dAtan22 = (float) (Math.atan2(fSin2, fCos3) - 1.5707963267948966d);
                float fCos5 = (float) Math.cos(dAtan22);
                float fSin4 = (float) Math.sin(dAtan22);
                float f29 = z9 ? fFloatValue4 : fFloatValue5;
                float f30 = z9 ? fFloatValue5 : fFloatValue4;
                float f31 = (z9 ? fFloatValue3 : fFloatValue2) * f29 * 0.47829f;
                float f32 = fCos4 * f31;
                float f33 = f31 * fSin3;
                float f34 = (z9 ? fFloatValue2 : fFloatValue3) * f30 * 0.47829f;
                float f35 = fCos5 * f34;
                float f36 = f34 * fSin4;
                if (i9 != 0) {
                    if (i10 == 0) {
                        f32 *= f12;
                        f33 *= f12;
                    } else if (d11 == dCeil - 1.0d) {
                        f35 *= f12;
                        f36 *= f12;
                    }
                }
                f19 = fCos3;
                this.f24424a.cubicTo(f27 - f32, f28 - f33, fCos3 + f35, f18 + f36, f19, f18);
            }
            d17 = d12 + f15;
            z9 = !z9;
            i12 = i10 + 1;
            f13 = f17;
            f24 = f19;
            f23 = f18;
            f20 = f26;
        }
    }

    public C7854o(LottieDrawable lottieDrawable, AbstractC3160a abstractC3160a, PolystarShape polystarShape) {
        this.f24426c = lottieDrawable;
        this.f24425b = polystarShape.m6128d();
        PolystarShape.Type typeM6134j = polystarShape.m6134j();
        this.f24427d = typeM6134j;
        this.f24428e = polystarShape.m6135k();
        this.f24429f = polystarShape.m6136l();
        a0.a<Float, Float> aVarMo19064a = polystarShape.m6131g().mo19064a();
        this.f24430g = aVarMo19064a;
        a0.a<PointF, PointF> aVarMo19064a2 = polystarShape.m6132h().mo19064a();
        this.f24431h = aVarMo19064a2;
        a0.a<Float, Float> aVarMo19064a3 = polystarShape.m6133i().mo19064a();
        this.f24432i = aVarMo19064a3;
        a0.a<Float, Float> aVarMo19064a4 = polystarShape.m6129e().mo19064a();
        this.f24434k = aVarMo19064a4;
        a0.a<Float, Float> aVarMo19064a5 = polystarShape.m6130f().mo19064a();
        this.f24436m = aVarMo19064a5;
        PolystarShape.Type type = PolystarShape.Type.STAR;
        if (typeM6134j == type) {
            this.f24433j = polystarShape.m6126b().mo19064a();
            this.f24435l = polystarShape.m6127c().mo19064a();
        } else {
            this.f24433j = null;
            this.f24435l = null;
        }
        abstractC3160a.m6210i(aVarMo19064a);
        abstractC3160a.m6210i(aVarMo19064a2);
        abstractC3160a.m6210i(aVarMo19064a3);
        abstractC3160a.m6210i(aVarMo19064a4);
        abstractC3160a.m6210i(aVarMo19064a5);
        if (typeM6134j == type) {
            abstractC3160a.m6210i(this.f24433j);
            abstractC3160a.m6210i(this.f24435l);
        }
        aVarMo19064a.a(this);
        aVarMo19064a2.a(this);
        aVarMo19064a3.a(this);
        aVarMo19064a4.a(this);
        aVarMo19064a5.a(this);
        if (typeM6134j == type) {
            this.f24433j.a(this);
            this.f24435l.a(this);
        }
    }

    /* renamed from: e */
    public void m25914e() {
        m25912j();
    }

    @Override // p024c0.InterfaceC2639e
    /* renamed from: g */
    public void mo2049g(C2638d c2638d, int i9, List<C2638d> list, C2638d c2638d2) {
        C6005i.m20238m(c2638d, i9, list, c2638d2, this);
    }
}
