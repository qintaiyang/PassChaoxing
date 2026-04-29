package p1140z;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.InterfaceC3708s0;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.PolystarShape;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.AbstractC3685a;
import java.util.List;
import p001a0.AbstractC0000a;
import p054c0.C3043d;
import p641i0.C33738i;
import p669j0.C35007j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41810o implements InterfaceC41809n, AbstractC0000a.b, InterfaceC41806k {

    /* renamed from: p */
    public static final float f151682p = 0.47829f;

    /* renamed from: q */
    public static final float f151683q = 0.25f;

    /* renamed from: b */
    public final String f151685b;

    /* renamed from: c */
    public final LottieDrawable f151686c;

    /* renamed from: d */
    public final PolystarShape.Type f151687d;

    /* renamed from: e */
    public final boolean f151688e;

    /* renamed from: f */
    public final boolean f151689f;

    /* renamed from: g */
    public final AbstractC0000a<?, Float> f151690g;

    /* renamed from: h */
    public final AbstractC0000a<?, PointF> f151691h;

    /* renamed from: i */
    public final AbstractC0000a<?, Float> f151692i;

    /* renamed from: j */
    @Nullable
    public final AbstractC0000a<?, Float> f151693j;

    /* renamed from: k */
    public final AbstractC0000a<?, Float> f151694k;

    /* renamed from: l */
    @Nullable
    public final AbstractC0000a<?, Float> f151695l;

    /* renamed from: m */
    public final AbstractC0000a<?, Float> f151696m;

    /* renamed from: o */
    public boolean f151698o;

    /* renamed from: a */
    public final Path f151684a = new Path();

    /* renamed from: n */
    public final C41797b f151697n = new C41797b();

    /* renamed from: j */
    private void m169089j() {
        this.f151698o = false;
        this.f151686c.invalidateSelf();
    }

    @Override // p1140z.InterfaceC41798c
    /* renamed from: f */
    public void mo9497f(List<InterfaceC41798c> list, List<InterfaceC41798c> list2) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            InterfaceC41798c interfaceC41798c = list.get(i11);
            if (interfaceC41798c instanceof C41817v) {
                C41817v c41817v = (C41817v) interfaceC41798c;
                if (c41817v.m169103j() == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.f151697n.m169070a(c41817v);
                    c41817v.m169099b(this);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z.o$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f151699a;

        static {
            int[] iArr = new int[PolystarShape.Type.values().length];
            f151699a = iArr;
            try {
                iArr[PolystarShape.Type.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f151699a[PolystarShape.Type.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: b */
    public final void m169090b() {
        double d11;
        int iFloor = (int) Math.floor(this.f151690g.mo24h().floatValue());
        double radians = Math.toRadians((this.f151692i == null ? 0.0d : r2.mo24h().floatValue()) - 90.0d);
        double d12 = iFloor;
        float fFloatValue = this.f151696m.mo24h().floatValue() / 100.0f;
        float fFloatValue2 = this.f151694k.mo24h().floatValue();
        double d13 = fFloatValue2;
        float fCos = (float) (Math.cos(radians) * d13);
        float fSin = (float) (Math.sin(radians) * d13);
        this.f151684a.moveTo(fCos, fSin);
        double d14 = (float) (6.283185307179586d / d12);
        double d15 = radians + d14;
        double dCeil = Math.ceil(d12);
        int i11 = 0;
        while (i11 < dCeil) {
            float fCos2 = (float) (Math.cos(d15) * d13);
            int i12 = i11;
            double d16 = d15;
            float fSin2 = (float) (d13 * Math.sin(d15));
            if (fFloatValue != 0.0f) {
                d11 = dCeil;
                double dAtan2 = (float) (Math.atan2(fSin, fCos) - 1.5707963267948966d);
                float fCos3 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                double dAtan22 = (float) (Math.atan2(fSin2, fCos2) - 1.5707963267948966d);
                float f11 = fFloatValue2 * fFloatValue * 0.25f;
                this.f151684a.cubicTo(fCos - (f11 * fCos3), fSin - (f11 * fSin3), fCos2 + (((float) Math.cos(dAtan22)) * f11), fSin2 + (f11 * ((float) Math.sin(dAtan22))), fCos2, fSin2);
                fCos = fCos2;
                fSin = fSin2;
            } else {
                fSin = fSin2;
                d11 = dCeil;
                fCos = fCos2;
                this.f151684a.lineTo(fCos, fSin);
            }
            d15 = d16 + d14;
            i11 = i12 + 1;
            dCeil = d11;
        }
        PointF pointFMo24h = this.f151691h.mo24h();
        this.f151684a.offset(pointFMo24h.x, pointFMo24h.y);
        this.f151684a.close();
    }

    @Override // p054c0.InterfaceC3044e
    /* renamed from: d */
    public <T> void mo4852d(T t11, @Nullable C35007j<T> c35007j) {
        AbstractC0000a<?, Float> abstractC0000a;
        AbstractC0000a<?, Float> abstractC0000a2;
        if (t11 == InterfaceC3708s0.f7305w) {
            this.f151690g.m30n(c35007j);
            return;
        }
        if (t11 == InterfaceC3708s0.f7306x) {
            this.f151692i.m30n(c35007j);
            return;
        }
        if (t11 == InterfaceC3708s0.f7296n) {
            this.f151691h.m30n(c35007j);
            return;
        }
        if (t11 == InterfaceC3708s0.f7307y && (abstractC0000a2 = this.f151693j) != null) {
            abstractC0000a2.m30n(c35007j);
            return;
        }
        if (t11 == InterfaceC3708s0.f7308z) {
            this.f151694k.m30n(c35007j);
            return;
        }
        if (t11 == InterfaceC3708s0.f7268A && (abstractC0000a = this.f151695l) != null) {
            abstractC0000a.m30n(c35007j);
        } else if (t11 == InterfaceC3708s0.f7269B) {
            this.f151696m.m30n(c35007j);
        }
    }

    @Override // p1140z.InterfaceC41798c
    public String getName() {
        return this.f151685b;
    }

    @Override // p1140z.InterfaceC41809n
    public Path getPath() {
        if (this.f151698o) {
            return this.f151684a;
        }
        this.f151684a.reset();
        if (this.f151688e) {
            this.f151698o = true;
            return this.f151684a;
        }
        int i11 = a.f151699a[this.f151687d.ordinal()];
        if (i11 == 1) {
            m169091i();
        } else if (i11 == 2) {
            m169090b();
        }
        this.f151684a.close();
        this.f151697n.m169071b(this.f151684a);
        this.f151698o = true;
        return this.f151684a;
    }

    /* renamed from: i */
    public final void m169091i() {
        int i11;
        float f11;
        float f12;
        float fCos;
        float fSin;
        float f13;
        float f14;
        double d11;
        float f15;
        int i12;
        float f16;
        double d12;
        float f17;
        float f18;
        double d13;
        float f19;
        float f21;
        float fFloatValue = this.f151690g.mo24h().floatValue();
        double radians = Math.toRadians((this.f151692i == null ? 0.0d : r2.mo24h().floatValue()) - 90.0d);
        double d14 = fFloatValue;
        float f22 = (float) (6.283185307179586d / d14);
        if (this.f151689f) {
            f22 *= -1.0f;
        }
        float f23 = f22 / 2.0f;
        float f24 = fFloatValue - ((int) fFloatValue);
        int i13 = (f24 > 0.0f ? 1 : (f24 == 0.0f ? 0 : -1));
        if (i13 != 0) {
            radians += (1.0f - f24) * f23;
        }
        float fFloatValue2 = this.f151694k.mo24h().floatValue();
        float fFloatValue3 = this.f151693j.mo24h().floatValue();
        AbstractC0000a<?, Float> abstractC0000a = this.f151695l;
        float fFloatValue4 = abstractC0000a != null ? abstractC0000a.mo24h().floatValue() / 100.0f : 0.0f;
        AbstractC0000a<?, Float> abstractC0000a2 = this.f151696m;
        float fFloatValue5 = abstractC0000a2 != null ? abstractC0000a2.mo24h().floatValue() / 100.0f : 0.0f;
        if (i13 != 0) {
            f15 = ((fFloatValue2 - fFloatValue3) * f24) + fFloatValue3;
            i11 = i13;
            f11 = 0.0f;
            double d15 = f15;
            f12 = 2.0f;
            float fCos2 = (float) (d15 * Math.cos(radians));
            fSin = (float) (d15 * Math.sin(radians));
            this.f151684a.moveTo(fCos2, fSin);
            d11 = radians + ((f22 * f24) / 2.0f);
            f13 = f24;
            fCos = fCos2;
            f14 = f23;
        } else {
            i11 = i13;
            f11 = 0.0f;
            f12 = 2.0f;
            double d16 = fFloatValue2;
            fCos = (float) (Math.cos(radians) * d16);
            fSin = (float) (d16 * Math.sin(radians));
            this.f151684a.moveTo(fCos, fSin);
            f13 = f24;
            f14 = f23;
            d11 = radians + f14;
            f15 = 0.0f;
        }
        double dCeil = Math.ceil(d14) * 2.0d;
        int i14 = 0;
        boolean z11 = false;
        double d17 = d11;
        float f25 = fSin;
        float f26 = fCos;
        double d18 = d17;
        while (true) {
            double d19 = i14;
            if (d19 >= dCeil) {
                PointF pointFMo24h = this.f151691h.mo24h();
                this.f151684a.offset(pointFMo24h.x, pointFMo24h.y);
                this.f151684a.close();
                return;
            }
            float f27 = z11 ? fFloatValue2 : fFloatValue3;
            if (f15 == f11 || d19 != dCeil - 2.0d) {
                i12 = i14;
                f16 = f14;
            } else {
                i12 = i14;
                f16 = (f22 * f13) / f12;
            }
            if (f15 == f11 || d19 != dCeil - 1.0d) {
                d12 = d19;
                f17 = f27;
            } else {
                d12 = d19;
                f17 = f15;
            }
            double d21 = f17;
            float fCos3 = (float) (d21 * Math.cos(d18));
            float f28 = f22;
            float fSin2 = (float) (d21 * Math.sin(d18));
            if (fFloatValue4 == f11 && fFloatValue5 == f11) {
                this.f151684a.lineTo(fCos3, fSin2);
                f21 = fCos3;
                f19 = fSin2;
                f18 = f14;
                d13 = d18;
            } else {
                f18 = f14;
                d13 = d18;
                double dAtan2 = (float) (Math.atan2(f25, f26) - 1.5707963267948966d);
                float fCos4 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                float f29 = f26;
                float f31 = f25;
                f19 = fSin2;
                double dAtan22 = (float) (Math.atan2(fSin2, fCos3) - 1.5707963267948966d);
                float fCos5 = (float) Math.cos(dAtan22);
                float fSin4 = (float) Math.sin(dAtan22);
                float f32 = z11 ? fFloatValue4 : fFloatValue5;
                float f33 = z11 ? fFloatValue5 : fFloatValue4;
                float f34 = (z11 ? fFloatValue3 : fFloatValue2) * f32 * 0.47829f;
                float f35 = fCos4 * f34;
                float f36 = f34 * fSin3;
                float f37 = (z11 ? fFloatValue2 : fFloatValue3) * f33 * 0.47829f;
                float f38 = fCos5 * f37;
                float f39 = f37 * fSin4;
                if (i11 != 0) {
                    if (i12 == 0) {
                        f35 *= f13;
                        f36 *= f13;
                    } else if (d12 == dCeil - 1.0d) {
                        f38 *= f13;
                        f39 *= f13;
                    }
                }
                f21 = fCos3;
                this.f151684a.cubicTo(f29 - f35, f31 - f36, fCos3 + f38, f19 + f39, f21, f19);
            }
            d18 = d13 + f16;
            z11 = !z11;
            i14 = i12 + 1;
            f14 = f18;
            f26 = f21;
            f25 = f19;
            f22 = f28;
        }
    }

    public C41810o(LottieDrawable lottieDrawable, AbstractC3685a abstractC3685a, PolystarShape polystarShape) {
        this.f151686c = lottieDrawable;
        this.f151685b = polystarShape.m9417d();
        PolystarShape.Type typeM9423j = polystarShape.m9423j();
        this.f151687d = typeM9423j;
        this.f151688e = polystarShape.m9424k();
        this.f151689f = polystarShape.m9425l();
        AbstractC0000a<Float, Float> abstractC0000aMo131785a = polystarShape.m9420g().mo131785a();
        this.f151690g = abstractC0000aMo131785a;
        AbstractC0000a<PointF, PointF> abstractC0000aMo131785a2 = polystarShape.m9421h().mo131785a();
        this.f151691h = abstractC0000aMo131785a2;
        AbstractC0000a<Float, Float> abstractC0000aMo131785a3 = polystarShape.m9422i().mo131785a();
        this.f151692i = abstractC0000aMo131785a3;
        AbstractC0000a<Float, Float> abstractC0000aMo131785a4 = polystarShape.m9418e().mo131785a();
        this.f151694k = abstractC0000aMo131785a4;
        AbstractC0000a<Float, Float> abstractC0000aMo131785a5 = polystarShape.m9419f().mo131785a();
        this.f151696m = abstractC0000aMo131785a5;
        PolystarShape.Type type = PolystarShape.Type.STAR;
        if (typeM9423j == type) {
            this.f151693j = polystarShape.m9415b().mo131785a();
            this.f151695l = polystarShape.m9416c().mo131785a();
        } else {
            this.f151693j = null;
            this.f151695l = null;
        }
        abstractC3685a.m9498i(abstractC0000aMo131785a);
        abstractC3685a.m9498i(abstractC0000aMo131785a2);
        abstractC3685a.m9498i(abstractC0000aMo131785a3);
        abstractC3685a.m9498i(abstractC0000aMo131785a4);
        abstractC3685a.m9498i(abstractC0000aMo131785a5);
        if (typeM9423j == type) {
            abstractC3685a.m9498i(this.f151693j);
            abstractC3685a.m9498i(this.f151695l);
        }
        abstractC0000aMo131785a.m17a(this);
        abstractC0000aMo131785a2.m17a(this);
        abstractC0000aMo131785a3.m17a(this);
        abstractC0000aMo131785a4.m17a(this);
        abstractC0000aMo131785a5.m17a(this);
        if (typeM9423j == type) {
            this.f151693j.m17a(this);
            this.f151695l.m17a(this);
        }
    }

    @Override // p001a0.AbstractC0000a.b
    /* renamed from: e */
    public void mo31e() {
        m169089j();
    }

    @Override // p054c0.InterfaceC3044e
    /* renamed from: g */
    public void mo4853g(C3043d c3043d, int i11, List<C3043d> list, C3043d c3043d2) {
        C33738i.m136667m(c3043d, i11, list, c3043d2, this);
    }
}
