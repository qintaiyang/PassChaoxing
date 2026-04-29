package p1140z;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.airbnb.lottie.C3665e;
import com.airbnb.lottie.InterfaceC3708s0;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.AbstractC3685a;
import java.util.ArrayList;
import java.util.List;
import p001a0.AbstractC0000a;
import p001a0.C0002c;
import p001a0.C0003d;
import p001a0.C0005f;
import p001a0.C0016q;
import p054c0.C3043d;
import p1105y.C41500a;
import p500d0.C32330b;
import p500d0.C32332d;
import p641i0.C33738i;
import p641i0.C33739j;
import p669j0.C35007j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC41796a implements AbstractC0000a.b, InterfaceC41806k, InterfaceC41800e {

    /* renamed from: e */
    public final LottieDrawable f151592e;

    /* renamed from: f */
    public final AbstractC3685a f151593f;

    /* renamed from: h */
    public final float[] f151595h;

    /* renamed from: i */
    public final Paint f151596i;

    /* renamed from: j */
    public final AbstractC0000a<?, Float> f151597j;

    /* renamed from: k */
    public final AbstractC0000a<?, Integer> f151598k;

    /* renamed from: l */
    public final List<AbstractC0000a<?, Float>> f151599l;

    /* renamed from: m */
    @Nullable
    public final AbstractC0000a<?, Float> f151600m;

    /* renamed from: n */
    @Nullable
    public AbstractC0000a<ColorFilter, ColorFilter> f151601n;

    /* renamed from: o */
    @Nullable
    public AbstractC0000a<Float, Float> f151602o;

    /* renamed from: p */
    public float f151603p;

    /* renamed from: q */
    @Nullable
    public C0002c f151604q;

    /* renamed from: a */
    public final PathMeasure f151588a = new PathMeasure();

    /* renamed from: b */
    public final Path f151589b = new Path();

    /* renamed from: c */
    public final Path f151590c = new Path();

    /* renamed from: d */
    public final RectF f151591d = new RectF();

    /* renamed from: g */
    public final List<b> f151594g = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z.a$b */
    public static final class b {

        /* renamed from: a */
        public final List<InterfaceC41809n> f151605a;

        /* renamed from: b */
        @Nullable
        public final C41817v f151606b;

        public b(@Nullable C41817v c41817v) {
            this.f151605a = new ArrayList();
            this.f151606b = c41817v;
        }
    }

    @Override // p1140z.InterfaceC41800e
    /* renamed from: a */
    public void mo9495a(RectF rectF, Matrix matrix, boolean z11) {
        C3665e.m9360a("StrokeContent#getBounds");
        this.f151589b.reset();
        for (int i11 = 0; i11 < this.f151594g.size(); i11++) {
            b bVar = this.f151594g.get(i11);
            for (int i12 = 0; i12 < bVar.f151605a.size(); i12++) {
                this.f151589b.addPath(((InterfaceC41809n) bVar.f151605a.get(i12)).getPath(), matrix);
            }
        }
        this.f151589b.computeBounds(this.f151591d, false);
        float fM49p = ((C0003d) this.f151597j).m49p();
        RectF rectF2 = this.f151591d;
        float f11 = fM49p / 2.0f;
        rectF2.set(rectF2.left - f11, rectF2.top - f11, rectF2.right + f11, rectF2.bottom + f11);
        rectF.set(this.f151591d);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        C3665e.m9361b("StrokeContent#getBounds");
    }

    /* renamed from: b */
    public final void m169066b(Matrix matrix) {
        C3665e.m9360a("StrokeContent#applyDashPattern");
        if (this.f151599l.isEmpty()) {
            C3665e.m9361b("StrokeContent#applyDashPattern");
            return;
        }
        float fM136674g = C33739j.m136674g(matrix);
        for (int i11 = 0; i11 < this.f151599l.size(); i11++) {
            this.f151595h[i11] = this.f151599l.get(i11).mo24h().floatValue();
            if (i11 % 2 == 0) {
                float[] fArr = this.f151595h;
                if (fArr[i11] < 1.0f) {
                    fArr[i11] = 1.0f;
                }
            } else {
                float[] fArr2 = this.f151595h;
                if (fArr2[i11] < 0.1f) {
                    fArr2[i11] = 0.1f;
                }
            }
            float[] fArr3 = this.f151595h;
            fArr3[i11] = fArr3[i11] * fM136674g;
        }
        AbstractC0000a<?, Float> abstractC0000a = this.f151600m;
        this.f151596i.setPathEffect(new DashPathEffect(this.f151595h, abstractC0000a == null ? 0.0f : fM136674g * abstractC0000a.mo24h().floatValue()));
        C3665e.m9361b("StrokeContent#applyDashPattern");
    }

    @Override // p1140z.InterfaceC41800e
    /* renamed from: c */
    public void mo9496c(Canvas canvas, Matrix matrix, int i11) {
        C3665e.m9360a("StrokeContent#draw");
        if (C33739j.m136675h(matrix)) {
            C3665e.m9361b("StrokeContent#draw");
            return;
        }
        this.f151596i.setAlpha(C33738i.m136658d((int) ((((i11 / 255.0f) * ((C0005f) this.f151598k).m53p()) / 100.0f) * 255.0f), 0, 255));
        this.f151596i.setStrokeWidth(((C0003d) this.f151597j).m49p() * C33739j.m136674g(matrix));
        if (this.f151596i.getStrokeWidth() <= 0.0f) {
            C3665e.m9361b("StrokeContent#draw");
            return;
        }
        m169066b(matrix);
        AbstractC0000a<ColorFilter, ColorFilter> abstractC0000a = this.f151601n;
        if (abstractC0000a != null) {
            this.f151596i.setColorFilter(abstractC0000a.mo24h());
        }
        AbstractC0000a<Float, Float> abstractC0000a2 = this.f151602o;
        if (abstractC0000a2 != null) {
            float fFloatValue = abstractC0000a2.mo24h().floatValue();
            if (fFloatValue == 0.0f) {
                this.f151596i.setMaskFilter(null);
            } else if (fFloatValue != this.f151603p) {
                this.f151596i.setMaskFilter(this.f151593f.m9511w(fFloatValue));
            }
            this.f151603p = fFloatValue;
        }
        C0002c c0002c = this.f151604q;
        if (c0002c != null) {
            c0002c.m41a(this.f151596i);
        }
        for (int i12 = 0; i12 < this.f151594g.size(); i12++) {
            b bVar = this.f151594g.get(i12);
            if (bVar.f151606b != null) {
                m169067i(canvas, bVar, matrix);
            } else {
                C3665e.m9360a("StrokeContent#buildPath");
                this.f151589b.reset();
                for (int size = bVar.f151605a.size() - 1; size >= 0; size--) {
                    this.f151589b.addPath(((InterfaceC41809n) bVar.f151605a.get(size)).getPath(), matrix);
                }
                C3665e.m9361b("StrokeContent#buildPath");
                C3665e.m9360a("StrokeContent#drawPath");
                canvas.drawPath(this.f151589b, this.f151596i);
                C3665e.m9361b("StrokeContent#drawPath");
            }
        }
        C3665e.m9361b("StrokeContent#draw");
    }

    @Override // p054c0.InterfaceC3044e
    @CallSuper
    /* renamed from: d */
    public <T> void mo4852d(T t11, @Nullable C35007j<T> c35007j) {
        C0002c c0002c;
        C0002c c0002c2;
        C0002c c0002c3;
        C0002c c0002c4;
        C0002c c0002c5;
        if (t11 == InterfaceC3708s0.f7286d) {
            this.f151598k.m30n(c35007j);
            return;
        }
        if (t11 == InterfaceC3708s0.f7301s) {
            this.f151597j.m30n(c35007j);
            return;
        }
        if (t11 == InterfaceC3708s0.f7278K) {
            AbstractC0000a<ColorFilter, ColorFilter> abstractC0000a = this.f151601n;
            if (abstractC0000a != null) {
                this.f151593f.m9487F(abstractC0000a);
            }
            if (c35007j == null) {
                this.f151601n = null;
                return;
            }
            C0016q c0016q = new C0016q(c35007j);
            this.f151601n = c0016q;
            c0016q.m17a(this);
            this.f151593f.m9498i(this.f151601n);
            return;
        }
        if (t11 == InterfaceC3708s0.f7292j) {
            AbstractC0000a<Float, Float> abstractC0000a2 = this.f151602o;
            if (abstractC0000a2 != null) {
                abstractC0000a2.m30n(c35007j);
                return;
            }
            C0016q c0016q2 = new C0016q(c35007j);
            this.f151602o = c0016q2;
            c0016q2.m17a(this);
            this.f151593f.m9498i(this.f151602o);
            return;
        }
        if (t11 == InterfaceC3708s0.f7287e && (c0002c5 = this.f151604q) != null) {
            c0002c5.m42b(c35007j);
            return;
        }
        if (t11 == InterfaceC3708s0.f7274G && (c0002c4 = this.f151604q) != null) {
            c0002c4.m45f(c35007j);
            return;
        }
        if (t11 == InterfaceC3708s0.f7275H && (c0002c3 = this.f151604q) != null) {
            c0002c3.m43c(c35007j);
            return;
        }
        if (t11 == InterfaceC3708s0.f7276I && (c0002c2 = this.f151604q) != null) {
            c0002c2.m44d(c35007j);
        } else {
            if (t11 != InterfaceC3708s0.f7277J || (c0002c = this.f151604q) == null) {
                return;
            }
            c0002c.m46g(c35007j);
        }
    }

    @Override // p001a0.AbstractC0000a.b
    /* renamed from: e */
    public void mo31e() {
        this.f151592e.invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0120  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m169067i(Canvas canvas, b bVar, Matrix matrix) {
        C3665e.m9360a("StrokeContent#applyTrimPath");
        if (bVar.f151606b == null) {
            C3665e.m9361b("StrokeContent#applyTrimPath");
            return;
        }
        this.f151589b.reset();
        for (int size = bVar.f151605a.size() - 1; size >= 0; size--) {
            this.f151589b.addPath(((InterfaceC41809n) bVar.f151605a.get(size)).getPath(), matrix);
        }
        float fFloatValue = bVar.f151606b.m169102i().mo24h().floatValue() / 100.0f;
        float fFloatValue2 = bVar.f151606b.m169100d().mo24h().floatValue() / 100.0f;
        float fFloatValue3 = bVar.f151606b.m169101g().mo24h().floatValue() / 360.0f;
        if (fFloatValue < 0.01f && fFloatValue2 > 0.99f) {
            canvas.drawPath(this.f151589b, this.f151596i);
            C3665e.m9361b("StrokeContent#applyTrimPath");
            return;
        }
        this.f151588a.setPath(this.f151589b, false);
        float length = this.f151588a.getLength();
        while (this.f151588a.nextContour()) {
            length += this.f151588a.getLength();
        }
        float f11 = fFloatValue3 * length;
        float f12 = (fFloatValue * length) + f11;
        float fMin = Math.min((fFloatValue2 * length) + f11, (f12 + length) - 1.0f);
        float f13 = 0.0f;
        for (int size2 = bVar.f151605a.size() - 1; size2 >= 0; size2--) {
            this.f151590c.set(((InterfaceC41809n) bVar.f151605a.get(size2)).getPath());
            this.f151590c.transform(matrix);
            this.f151588a.setPath(this.f151590c, false);
            float length2 = this.f151588a.getLength();
            if (fMin > length) {
                float f14 = fMin - length;
                if (f14 >= f13 + length2 || f13 >= f14) {
                    float f15 = f13 + length2;
                    if (f15 >= f12 && f13 <= fMin) {
                        if (f15 > fMin || f12 >= f13) {
                            C33739j.m136668a(this.f151590c, f12 < f13 ? 0.0f : (f12 - f13) / length2, fMin > f15 ? 1.0f : (fMin - f13) / length2, 0.0f);
                            canvas.drawPath(this.f151590c, this.f151596i);
                        } else {
                            canvas.drawPath(this.f151590c, this.f151596i);
                        }
                    }
                } else {
                    C33739j.m136668a(this.f151590c, f12 > length ? (f12 - length) / length2 : 0.0f, Math.min(f14 / length2, 1.0f), 0.0f);
                    canvas.drawPath(this.f151590c, this.f151596i);
                }
            }
            f13 += length2;
        }
        C3665e.m9361b("StrokeContent#applyTrimPath");
    }

    public AbstractC41796a(LottieDrawable lottieDrawable, AbstractC3685a abstractC3685a, Paint.Cap cap, Paint.Join join, float f11, C32332d c32332d, C32330b c32330b, List<C32330b> list, C32330b c32330b2) {
        C41500a c41500a = new C41500a(1);
        this.f151596i = c41500a;
        this.f151603p = 0.0f;
        this.f151592e = lottieDrawable;
        this.f151593f = abstractC3685a;
        c41500a.setStyle(Paint.Style.STROKE);
        c41500a.setStrokeCap(cap);
        c41500a.setStrokeJoin(join);
        c41500a.setStrokeMiter(f11);
        this.f151598k = c32332d.mo131785a();
        this.f151597j = c32330b.mo131785a();
        if (c32330b2 == null) {
            this.f151600m = null;
        } else {
            this.f151600m = c32330b2.mo131785a();
        }
        this.f151599l = new ArrayList(list.size());
        this.f151595h = new float[list.size()];
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.f151599l.add(list.get(i11).mo131785a());
        }
        abstractC3685a.m9498i(this.f151598k);
        abstractC3685a.m9498i(this.f151597j);
        for (int i12 = 0; i12 < this.f151599l.size(); i12++) {
            abstractC3685a.m9498i(this.f151599l.get(i12));
        }
        AbstractC0000a<?, Float> abstractC0000a = this.f151600m;
        if (abstractC0000a != null) {
            abstractC3685a.m9498i(abstractC0000a);
        }
        this.f151598k.m17a(this);
        this.f151597j.m17a(this);
        for (int i13 = 0; i13 < list.size(); i13++) {
            this.f151599l.get(i13).m17a(this);
        }
        AbstractC0000a<?, Float> abstractC0000a2 = this.f151600m;
        if (abstractC0000a2 != null) {
            abstractC0000a2.m17a(this);
        }
        if (abstractC3685a.mo9510v() != null) {
            AbstractC0000a<Float, Float> abstractC0000aMo131785a = abstractC3685a.mo9510v().m132837a().mo131785a();
            this.f151602o = abstractC0000aMo131785a;
            abstractC0000aMo131785a.m17a(this);
            abstractC3685a.m9498i(this.f151602o);
        }
        if (abstractC3685a.mo9512x() != null) {
            this.f151604q = new C0002c(this, abstractC3685a, abstractC3685a.mo9512x());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
    @Override // p1140z.InterfaceC41798c
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo9497f(List<InterfaceC41798c> list, List<InterfaceC41798c> list2) {
        C41817v c41817v = null;
        for (int size = list.size() - 1; size >= 0; size--) {
            InterfaceC41798c interfaceC41798c = list.get(size);
            if (interfaceC41798c instanceof C41817v) {
                C41817v c41817v2 = (C41817v) interfaceC41798c;
                if (c41817v2.m169103j() == ShapeTrimPath.Type.INDIVIDUALLY) {
                    c41817v = c41817v2;
                }
            }
        }
        if (c41817v != null) {
            c41817v.m169099b(this);
        }
        b bVar = null;
        for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
            InterfaceC41798c interfaceC41798c2 = list2.get(size2);
            if (interfaceC41798c2 instanceof C41817v) {
                C41817v c41817v3 = (C41817v) interfaceC41798c2;
                if (c41817v3.m169103j() == ShapeTrimPath.Type.INDIVIDUALLY) {
                    if (bVar != null) {
                        this.f151594g.add(bVar);
                    }
                    bVar = new b(c41817v3);
                    c41817v3.m169099b(this);
                } else if (interfaceC41798c2 instanceof InterfaceC41809n) {
                    if (bVar == null) {
                        bVar = new b(c41817v);
                    }
                    bVar.f151605a.add((InterfaceC41809n) interfaceC41798c2);
                }
            }
        }
        if (bVar != null) {
            this.f151594g.add(bVar);
        }
    }

    @Override // p054c0.InterfaceC3044e
    /* renamed from: g */
    public void mo4853g(C3043d c3043d, int i11, List<C3043d> list, C3043d c3043d2) {
        C33738i.m136667m(c3043d, i11, list, c3043d2, this);
    }
}
