package p001a0;

import android.graphics.Matrix;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.InterfaceC3708s0;
import com.airbnb.lottie.model.layer.AbstractC3685a;
import java.util.Collections;
import p001a0.AbstractC0000a;
import p500d0.C32340l;
import p669j0.C34998a;
import p669j0.C35007j;
import p669j0.C35008k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a0.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0015p {

    /* renamed from: a */
    public final Matrix f67a = new Matrix();

    /* renamed from: b */
    public final Matrix f68b;

    /* renamed from: c */
    public final Matrix f69c;

    /* renamed from: d */
    public final Matrix f70d;

    /* renamed from: e */
    public final float[] f71e;

    /* renamed from: f */
    @Nullable
    public AbstractC0000a<PointF, PointF> f72f;

    /* renamed from: g */
    @Nullable
    public AbstractC0000a<?, PointF> f73g;

    /* renamed from: h */
    @Nullable
    public AbstractC0000a<C35008k, C35008k> f74h;

    /* renamed from: i */
    @Nullable
    public AbstractC0000a<Float, Float> f75i;

    /* renamed from: j */
    @Nullable
    public AbstractC0000a<Integer, Integer> f76j;

    /* renamed from: k */
    @Nullable
    public C0003d f77k;

    /* renamed from: l */
    @Nullable
    public C0003d f78l;

    /* renamed from: m */
    @Nullable
    public AbstractC0000a<?, Float> f79m;

    /* renamed from: n */
    @Nullable
    public AbstractC0000a<?, Float> f80n;

    /* renamed from: d */
    public final void m77d() {
        for (int i11 = 0; i11 < 9; i11++) {
            this.f71e[i11] = 0.0f;
        }
    }

    /* renamed from: a */
    public void m74a(AbstractC3685a abstractC3685a) {
        abstractC3685a.m9498i(this.f76j);
        abstractC3685a.m9498i(this.f79m);
        abstractC3685a.m9498i(this.f80n);
        abstractC3685a.m9498i(this.f72f);
        abstractC3685a.m9498i(this.f73g);
        abstractC3685a.m9498i(this.f74h);
        abstractC3685a.m9498i(this.f75i);
        abstractC3685a.m9498i(this.f77k);
        abstractC3685a.m9498i(this.f78l);
    }

    /* renamed from: b */
    public void m75b(AbstractC0000a.b bVar) {
        AbstractC0000a<Integer, Integer> abstractC0000a = this.f76j;
        if (abstractC0000a != null) {
            abstractC0000a.m17a(bVar);
        }
        AbstractC0000a<?, Float> abstractC0000a2 = this.f79m;
        if (abstractC0000a2 != null) {
            abstractC0000a2.m17a(bVar);
        }
        AbstractC0000a<?, Float> abstractC0000a3 = this.f80n;
        if (abstractC0000a3 != null) {
            abstractC0000a3.m17a(bVar);
        }
        AbstractC0000a<PointF, PointF> abstractC0000a4 = this.f72f;
        if (abstractC0000a4 != null) {
            abstractC0000a4.m17a(bVar);
        }
        AbstractC0000a<?, PointF> abstractC0000a5 = this.f73g;
        if (abstractC0000a5 != null) {
            abstractC0000a5.m17a(bVar);
        }
        AbstractC0000a<C35008k, C35008k> abstractC0000a6 = this.f74h;
        if (abstractC0000a6 != null) {
            abstractC0000a6.m17a(bVar);
        }
        AbstractC0000a<Float, Float> abstractC0000a7 = this.f75i;
        if (abstractC0000a7 != null) {
            abstractC0000a7.m17a(bVar);
        }
        C0003d c0003d = this.f77k;
        if (c0003d != null) {
            c0003d.m17a(bVar);
        }
        C0003d c0003d2 = this.f78l;
        if (c0003d2 != null) {
            c0003d2.m17a(bVar);
        }
    }

    /* renamed from: c */
    public <T> boolean m76c(T t11, @Nullable C35007j<T> c35007j) {
        Float fValueOf = Float.valueOf(100.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        if (t11 == InterfaceC3708s0.f7288f) {
            AbstractC0000a<PointF, PointF> abstractC0000a = this.f72f;
            if (abstractC0000a == null) {
                this.f72f = new C0016q(c35007j, new PointF());
                return true;
            }
            abstractC0000a.m30n(c35007j);
            return true;
        }
        if (t11 == InterfaceC3708s0.f7289g) {
            AbstractC0000a<?, PointF> abstractC0000a2 = this.f73g;
            if (abstractC0000a2 == null) {
                this.f73g = new C0016q(c35007j, new PointF());
                return true;
            }
            abstractC0000a2.m30n(c35007j);
            return true;
        }
        if (t11 == InterfaceC3708s0.f7290h) {
            AbstractC0000a<?, PointF> abstractC0000a3 = this.f73g;
            if (abstractC0000a3 instanceof C0013n) {
                ((C0013n) abstractC0000a3).m69r(c35007j);
                return true;
            }
        }
        if (t11 == InterfaceC3708s0.f7291i) {
            AbstractC0000a<?, PointF> abstractC0000a4 = this.f73g;
            if (abstractC0000a4 instanceof C0013n) {
                ((C0013n) abstractC0000a4).m70s(c35007j);
                return true;
            }
        }
        if (t11 == InterfaceC3708s0.f7297o) {
            AbstractC0000a<C35008k, C35008k> abstractC0000a5 = this.f74h;
            if (abstractC0000a5 == null) {
                this.f74h = new C0016q(c35007j, new C35008k());
                return true;
            }
            abstractC0000a5.m30n(c35007j);
            return true;
        }
        if (t11 == InterfaceC3708s0.f7298p) {
            AbstractC0000a<Float, Float> abstractC0000a6 = this.f75i;
            if (abstractC0000a6 == null) {
                this.f75i = new C0016q(c35007j, fValueOf2);
                return true;
            }
            abstractC0000a6.m30n(c35007j);
            return true;
        }
        if (t11 == InterfaceC3708s0.f7285c) {
            AbstractC0000a<Integer, Integer> abstractC0000a7 = this.f76j;
            if (abstractC0000a7 == null) {
                this.f76j = new C0016q(c35007j, 100);
                return true;
            }
            abstractC0000a7.m30n(c35007j);
            return true;
        }
        if (t11 == InterfaceC3708s0.f7270C) {
            AbstractC0000a<?, Float> abstractC0000a8 = this.f79m;
            if (abstractC0000a8 == null) {
                this.f79m = new C0016q(c35007j, fValueOf);
                return true;
            }
            abstractC0000a8.m30n(c35007j);
            return true;
        }
        if (t11 == InterfaceC3708s0.f7271D) {
            AbstractC0000a<?, Float> abstractC0000a9 = this.f80n;
            if (abstractC0000a9 == null) {
                this.f80n = new C0016q(c35007j, fValueOf);
                return true;
            }
            abstractC0000a9.m30n(c35007j);
            return true;
        }
        if (t11 == InterfaceC3708s0.f7299q) {
            if (this.f77k == null) {
                this.f77k = new C0003d(Collections.singletonList(new C34998a(fValueOf2)));
            }
            this.f77k.m30n(c35007j);
            return true;
        }
        if (t11 != InterfaceC3708s0.f7300r) {
            return false;
        }
        if (this.f78l == null) {
            this.f78l = new C0003d(Collections.singletonList(new C34998a(fValueOf2)));
        }
        this.f78l.m30n(c35007j);
        return true;
    }

    @Nullable
    /* renamed from: e */
    public AbstractC0000a<?, Float> m78e() {
        return this.f80n;
    }

    /* renamed from: f */
    public Matrix m79f() {
        PointF pointFMo24h;
        this.f67a.reset();
        AbstractC0000a<?, PointF> abstractC0000a = this.f73g;
        if (abstractC0000a != null && (pointFMo24h = abstractC0000a.mo24h()) != null) {
            float f11 = pointFMo24h.x;
            if (f11 != 0.0f || pointFMo24h.y != 0.0f) {
                this.f67a.preTranslate(f11, pointFMo24h.y);
            }
        }
        AbstractC0000a<Float, Float> abstractC0000a2 = this.f75i;
        if (abstractC0000a2 != null) {
            float fFloatValue = abstractC0000a2 instanceof C0016q ? abstractC0000a2.mo24h().floatValue() : ((C0003d) abstractC0000a2).m49p();
            if (fFloatValue != 0.0f) {
                this.f67a.preRotate(fFloatValue);
            }
        }
        if (this.f77k != null) {
            float fCos = this.f78l == null ? 0.0f : (float) Math.cos(Math.toRadians((-r3.m49p()) + 90.0f));
            float fSin = this.f78l == null ? 1.0f : (float) Math.sin(Math.toRadians((-r5.m49p()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(r0.m49p()));
            m77d();
            float[] fArr = this.f71e;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f12 = -fSin;
            fArr[3] = f12;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            this.f68b.setValues(fArr);
            m77d();
            float[] fArr2 = this.f71e;
            fArr2[0] = 1.0f;
            fArr2[3] = fTan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.f69c.setValues(fArr2);
            m77d();
            float[] fArr3 = this.f71e;
            fArr3[0] = fCos;
            fArr3[1] = f12;
            fArr3[3] = fSin;
            fArr3[4] = fCos;
            fArr3[8] = 1.0f;
            this.f70d.setValues(fArr3);
            this.f69c.preConcat(this.f68b);
            this.f70d.preConcat(this.f69c);
            this.f67a.preConcat(this.f70d);
        }
        AbstractC0000a<C35008k, C35008k> abstractC0000a3 = this.f74h;
        if (abstractC0000a3 != null) {
            C35008k c35008kMo24h = abstractC0000a3.mo24h();
            if (c35008kMo24h.m139020b() != 1.0f || c35008kMo24h.m139021c() != 1.0f) {
                this.f67a.preScale(c35008kMo24h.m139020b(), c35008kMo24h.m139021c());
            }
        }
        AbstractC0000a<PointF, PointF> abstractC0000a4 = this.f72f;
        if (abstractC0000a4 != null) {
            PointF pointFMo24h2 = abstractC0000a4.mo24h();
            float f13 = pointFMo24h2.x;
            if (f13 != 0.0f || pointFMo24h2.y != 0.0f) {
                this.f67a.preTranslate(-f13, -pointFMo24h2.y);
            }
        }
        return this.f67a;
    }

    /* renamed from: g */
    public Matrix m80g(float f11) {
        AbstractC0000a<?, PointF> abstractC0000a = this.f73g;
        PointF pointFMo24h = abstractC0000a == null ? null : abstractC0000a.mo24h();
        AbstractC0000a<C35008k, C35008k> abstractC0000a2 = this.f74h;
        C35008k c35008kMo24h = abstractC0000a2 == null ? null : abstractC0000a2.mo24h();
        this.f67a.reset();
        if (pointFMo24h != null) {
            this.f67a.preTranslate(pointFMo24h.x * f11, pointFMo24h.y * f11);
        }
        if (c35008kMo24h != null) {
            double d11 = f11;
            this.f67a.preScale((float) Math.pow(c35008kMo24h.m139020b(), d11), (float) Math.pow(c35008kMo24h.m139021c(), d11));
        }
        AbstractC0000a<Float, Float> abstractC0000a3 = this.f75i;
        if (abstractC0000a3 != null) {
            float fFloatValue = abstractC0000a3.mo24h().floatValue();
            AbstractC0000a<PointF, PointF> abstractC0000a4 = this.f72f;
            PointF pointFMo24h2 = abstractC0000a4 != null ? abstractC0000a4.mo24h() : null;
            this.f67a.preRotate(fFloatValue * f11, pointFMo24h2 == null ? 0.0f : pointFMo24h2.x, pointFMo24h2 != null ? pointFMo24h2.y : 0.0f);
        }
        return this.f67a;
    }

    @Nullable
    /* renamed from: h */
    public AbstractC0000a<?, Integer> m81h() {
        return this.f76j;
    }

    @Nullable
    /* renamed from: i */
    public AbstractC0000a<?, Float> m82i() {
        return this.f79m;
    }

    /* renamed from: j */
    public void m83j(float f11) {
        AbstractC0000a<Integer, Integer> abstractC0000a = this.f76j;
        if (abstractC0000a != null) {
            abstractC0000a.mo29m(f11);
        }
        AbstractC0000a<?, Float> abstractC0000a2 = this.f79m;
        if (abstractC0000a2 != null) {
            abstractC0000a2.mo29m(f11);
        }
        AbstractC0000a<?, Float> abstractC0000a3 = this.f80n;
        if (abstractC0000a3 != null) {
            abstractC0000a3.mo29m(f11);
        }
        AbstractC0000a<PointF, PointF> abstractC0000a4 = this.f72f;
        if (abstractC0000a4 != null) {
            abstractC0000a4.mo29m(f11);
        }
        AbstractC0000a<?, PointF> abstractC0000a5 = this.f73g;
        if (abstractC0000a5 != null) {
            abstractC0000a5.mo29m(f11);
        }
        AbstractC0000a<C35008k, C35008k> abstractC0000a6 = this.f74h;
        if (abstractC0000a6 != null) {
            abstractC0000a6.mo29m(f11);
        }
        AbstractC0000a<Float, Float> abstractC0000a7 = this.f75i;
        if (abstractC0000a7 != null) {
            abstractC0000a7.mo29m(f11);
        }
        C0003d c0003d = this.f77k;
        if (c0003d != null) {
            c0003d.mo29m(f11);
        }
        C0003d c0003d2 = this.f78l;
        if (c0003d2 != null) {
            c0003d2.mo29m(f11);
        }
    }

    public C0015p(C32340l c32340l) {
        AbstractC0000a<PointF, PointF> abstractC0000aMo131785a;
        AbstractC0000a<PointF, PointF> abstractC0000aMo131785a2;
        AbstractC0000a<C35008k, C35008k> abstractC0000aMo131785a3;
        AbstractC0000a<Float, Float> abstractC0000aMo131785a4;
        C0003d c0003d;
        C0003d c0003d2;
        if (c32340l.m131790c() == null) {
            abstractC0000aMo131785a = null;
        } else {
            abstractC0000aMo131785a = c32340l.m131790c().mo131785a();
        }
        this.f72f = abstractC0000aMo131785a;
        if (c32340l.m131793f() == null) {
            abstractC0000aMo131785a2 = null;
        } else {
            abstractC0000aMo131785a2 = c32340l.m131793f().mo131785a();
        }
        this.f73g = abstractC0000aMo131785a2;
        if (c32340l.m131795h() == null) {
            abstractC0000aMo131785a3 = null;
        } else {
            abstractC0000aMo131785a3 = c32340l.m131795h().mo131785a();
        }
        this.f74h = abstractC0000aMo131785a3;
        if (c32340l.m131794g() == null) {
            abstractC0000aMo131785a4 = null;
        } else {
            abstractC0000aMo131785a4 = c32340l.m131794g().mo131785a();
        }
        this.f75i = abstractC0000aMo131785a4;
        if (c32340l.m131796i() == null) {
            c0003d = null;
        } else {
            c0003d = (C0003d) c32340l.m131796i().mo131785a();
        }
        this.f77k = c0003d;
        if (c0003d != null) {
            this.f68b = new Matrix();
            this.f69c = new Matrix();
            this.f70d = new Matrix();
            this.f71e = new float[9];
        } else {
            this.f68b = null;
            this.f69c = null;
            this.f70d = null;
            this.f71e = null;
        }
        if (c32340l.m131797j() == null) {
            c0003d2 = null;
        } else {
            c0003d2 = (C0003d) c32340l.m131797j().mo131785a();
        }
        this.f78l = c0003d2;
        if (c32340l.m131792e() != null) {
            this.f76j = c32340l.m131792e().mo131785a();
        }
        if (c32340l.m131798k() != null) {
            this.f79m = c32340l.m131798k().mo131785a();
        } else {
            this.f79m = null;
        }
        if (c32340l.m131791d() != null) {
            this.f80n = c32340l.m131791d().mo131785a();
        } else {
            this.f80n = null;
        }
    }
}
