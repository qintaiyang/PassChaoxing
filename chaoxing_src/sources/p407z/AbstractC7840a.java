package p407z;

import a0.a;
import a0.c;
import a0.q;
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
import com.airbnb.lottie.C3140e;
import com.airbnb.lottie.InterfaceC3183s0;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.AbstractC3160a;
import j0.j;
import java.util.ArrayList;
import java.util.List;
import p024c0.C2638d;
import p178d0.C5656b;
import p178d0.C5658d;
import p232i0.C6005i;
import p232i0.C6006j;
import p397y.C7793a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC7840a implements a.b, InterfaceC7850k, InterfaceC7844e {

    /* renamed from: e */
    public final LottieDrawable f24332e;

    /* renamed from: f */
    public final AbstractC3160a f24333f;

    /* renamed from: h */
    public final float[] f24335h;

    /* renamed from: i */
    public final Paint f24336i;

    /* renamed from: j */
    public final a0.a<?, Float> f24337j;

    /* renamed from: k */
    public final a0.a<?, Integer> f24338k;

    /* renamed from: l */
    public final List<a0.a<?, Float>> f24339l;

    /* renamed from: m */
    @Nullable
    public final a0.a<?, Float> f24340m;

    /* renamed from: n */
    @Nullable
    public a0.a<ColorFilter, ColorFilter> f24341n;

    /* renamed from: o */
    @Nullable
    public a0.a<Float, Float> f24342o;

    /* renamed from: p */
    public float f24343p;

    /* renamed from: q */
    @Nullable
    public c f24344q;

    /* renamed from: a */
    public final PathMeasure f24328a = new PathMeasure();

    /* renamed from: b */
    public final Path f24329b = new Path();

    /* renamed from: c */
    public final Path f24330c = new Path();

    /* renamed from: d */
    public final RectF f24331d = new RectF();

    /* renamed from: g */
    public final List<b> f24334g = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z.a$b */
    public static final class b {

        /* renamed from: a */
        public final List<InterfaceC7853n> f24345a;

        /* renamed from: b */
        @Nullable
        public final C7861v f24346b;

        public b(@Nullable C7861v c7861v) {
            this.f24345a = new ArrayList();
            this.f24346b = c7861v;
        }
    }

    @Override // p407z.InterfaceC7844e
    /* renamed from: a */
    public void mo6206a(RectF rectF, Matrix matrix, boolean z9) {
        C3140e.m6071a("StrokeContent#getBounds");
        this.f24329b.reset();
        for (int i9 = 0; i9 < this.f24334g.size(); i9++) {
            b bVar = this.f24334g.get(i9);
            for (int i10 = 0; i10 < bVar.f24345a.size(); i10++) {
                this.f24329b.addPath(((InterfaceC7853n) bVar.f24345a.get(i10)).getPath(), matrix);
            }
        }
        this.f24329b.computeBounds(this.f24331d, false);
        float fP = this.f24337j.p();
        RectF rectF2 = this.f24331d;
        float f10 = fP / 2.0f;
        rectF2.set(rectF2.left - f10, rectF2.top - f10, rectF2.right + f10, rectF2.bottom + f10);
        rectF.set(this.f24331d);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        C3140e.m6072b("StrokeContent#getBounds");
    }

    /* renamed from: b */
    public final void m25884b(Matrix matrix) {
        C3140e.m6071a("StrokeContent#applyDashPattern");
        if (this.f24339l.isEmpty()) {
            C3140e.m6072b("StrokeContent#applyDashPattern");
            return;
        }
        float fM20245g = C6006j.m20245g(matrix);
        for (int i9 = 0; i9 < this.f24339l.size(); i9++) {
            this.f24335h[i9] = ((Float) this.f24339l.get(i9).h()).floatValue();
            if (i9 % 2 == 0) {
                float[] fArr = this.f24335h;
                if (fArr[i9] < 1.0f) {
                    fArr[i9] = 1.0f;
                }
            } else {
                float[] fArr2 = this.f24335h;
                if (fArr2[i9] < 0.1f) {
                    fArr2[i9] = 0.1f;
                }
            }
            float[] fArr3 = this.f24335h;
            fArr3[i9] = fArr3[i9] * fM20245g;
        }
        a0.a<?, Float> aVar = this.f24340m;
        this.f24336i.setPathEffect(new DashPathEffect(this.f24335h, aVar == null ? 0.0f : fM20245g * ((Float) aVar.h()).floatValue()));
        C3140e.m6072b("StrokeContent#applyDashPattern");
    }

    @Override // p407z.InterfaceC7844e
    /* renamed from: c */
    public void mo6207c(Canvas canvas, Matrix matrix, int i9) {
        C3140e.m6071a("StrokeContent#draw");
        if (C6006j.m20246h(matrix)) {
            C3140e.m6072b("StrokeContent#draw");
            return;
        }
        this.f24336i.setAlpha(C6005i.m20229d((int) ((((i9 / 255.0f) * this.f24338k.p()) / 100.0f) * 255.0f), 0, 255));
        this.f24336i.setStrokeWidth(this.f24337j.p() * C6006j.m20245g(matrix));
        if (this.f24336i.getStrokeWidth() <= 0.0f) {
            C3140e.m6072b("StrokeContent#draw");
            return;
        }
        m25884b(matrix);
        a0.a<ColorFilter, ColorFilter> aVar = this.f24341n;
        if (aVar != null) {
            this.f24336i.setColorFilter((ColorFilter) aVar.h());
        }
        a0.a<Float, Float> aVar2 = this.f24342o;
        if (aVar2 != null) {
            float fFloatValue = ((Float) aVar2.h()).floatValue();
            if (fFloatValue == 0.0f) {
                this.f24336i.setMaskFilter(null);
            } else if (fFloatValue != this.f24343p) {
                this.f24336i.setMaskFilter(this.f24333f.m6223w(fFloatValue));
            }
            this.f24343p = fFloatValue;
        }
        c cVar = this.f24344q;
        if (cVar != null) {
            cVar.a(this.f24336i);
        }
        for (int i10 = 0; i10 < this.f24334g.size(); i10++) {
            b bVar = this.f24334g.get(i10);
            if (bVar.f24346b != null) {
                m25886i(canvas, bVar, matrix);
            } else {
                C3140e.m6071a("StrokeContent#buildPath");
                this.f24329b.reset();
                for (int size = bVar.f24345a.size() - 1; size >= 0; size--) {
                    this.f24329b.addPath(((InterfaceC7853n) bVar.f24345a.get(size)).getPath(), matrix);
                }
                C3140e.m6072b("StrokeContent#buildPath");
                C3140e.m6071a("StrokeContent#drawPath");
                canvas.drawPath(this.f24329b, this.f24336i);
                C3140e.m6072b("StrokeContent#drawPath");
            }
        }
        C3140e.m6072b("StrokeContent#draw");
    }

    @Override // p024c0.InterfaceC2639e
    @CallSuper
    /* renamed from: d */
    public <T> void mo2048d(T t9, @Nullable j<T> jVar) {
        c cVar;
        c cVar2;
        c cVar3;
        c cVar4;
        c cVar5;
        if (t9 == InterfaceC3183s0.f5559d) {
            this.f24338k.n(jVar);
            return;
        }
        if (t9 == InterfaceC3183s0.f5574s) {
            this.f24337j.n(jVar);
            return;
        }
        if (t9 == InterfaceC3183s0.f5551K) {
            a0.a<ColorFilter, ColorFilter> aVar = this.f24341n;
            if (aVar != null) {
                this.f24333f.m6198F(aVar);
            }
            if (jVar == null) {
                this.f24341n = null;
                return;
            }
            q qVar = new q(jVar);
            this.f24341n = qVar;
            qVar.a(this);
            this.f24333f.m6210i(this.f24341n);
            return;
        }
        if (t9 == InterfaceC3183s0.f5565j) {
            a0.a<Float, Float> aVar2 = this.f24342o;
            if (aVar2 != null) {
                aVar2.n(jVar);
                return;
            }
            q qVar2 = new q(jVar);
            this.f24342o = qVar2;
            qVar2.a(this);
            this.f24333f.m6210i(this.f24342o);
            return;
        }
        if (t9 == InterfaceC3183s0.f5560e && (cVar5 = this.f24344q) != null) {
            cVar5.b(jVar);
            return;
        }
        if (t9 == InterfaceC3183s0.f5547G && (cVar4 = this.f24344q) != null) {
            cVar4.f(jVar);
            return;
        }
        if (t9 == InterfaceC3183s0.f5548H && (cVar3 = this.f24344q) != null) {
            cVar3.c(jVar);
            return;
        }
        if (t9 == InterfaceC3183s0.f5549I && (cVar2 = this.f24344q) != null) {
            cVar2.d(jVar);
        } else {
            if (t9 != InterfaceC3183s0.f5550J || (cVar = this.f24344q) == null) {
                return;
            }
            cVar.g(jVar);
        }
    }

    /* renamed from: e */
    public void m25885e() {
        this.f24332e.invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0120  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m25886i(Canvas canvas, b bVar, Matrix matrix) {
        C3140e.m6071a("StrokeContent#applyTrimPath");
        if (bVar.f24346b == null) {
            C3140e.m6072b("StrokeContent#applyTrimPath");
            return;
        }
        this.f24329b.reset();
        for (int size = bVar.f24345a.size() - 1; size >= 0; size--) {
            this.f24329b.addPath(((InterfaceC7853n) bVar.f24345a.get(size)).getPath(), matrix);
        }
        float fFloatValue = ((Float) bVar.f24346b.m25931i().h()).floatValue() / 100.0f;
        float fFloatValue2 = ((Float) bVar.f24346b.m25928d().h()).floatValue() / 100.0f;
        float fFloatValue3 = ((Float) bVar.f24346b.m25930g().h()).floatValue() / 360.0f;
        if (fFloatValue < 0.01f && fFloatValue2 > 0.99f) {
            canvas.drawPath(this.f24329b, this.f24336i);
            C3140e.m6072b("StrokeContent#applyTrimPath");
            return;
        }
        this.f24328a.setPath(this.f24329b, false);
        float length = this.f24328a.getLength();
        while (this.f24328a.nextContour()) {
            length += this.f24328a.getLength();
        }
        float f10 = fFloatValue3 * length;
        float f11 = (fFloatValue * length) + f10;
        float fMin = Math.min((fFloatValue2 * length) + f10, (f11 + length) - 1.0f);
        float f12 = 0.0f;
        for (int size2 = bVar.f24345a.size() - 1; size2 >= 0; size2--) {
            this.f24330c.set(((InterfaceC7853n) bVar.f24345a.get(size2)).getPath());
            this.f24330c.transform(matrix);
            this.f24328a.setPath(this.f24330c, false);
            float length2 = this.f24328a.getLength();
            if (fMin > length) {
                float f13 = fMin - length;
                if (f13 >= f12 + length2 || f12 >= f13) {
                    float f14 = f12 + length2;
                    if (f14 >= f11 && f12 <= fMin) {
                        if (f14 > fMin || f11 >= f12) {
                            C6006j.m20239a(this.f24330c, f11 < f12 ? 0.0f : (f11 - f12) / length2, fMin > f14 ? 1.0f : (fMin - f12) / length2, 0.0f);
                            canvas.drawPath(this.f24330c, this.f24336i);
                        } else {
                            canvas.drawPath(this.f24330c, this.f24336i);
                        }
                    }
                } else {
                    C6006j.m20239a(this.f24330c, f11 > length ? (f11 - length) / length2 : 0.0f, Math.min(f13 / length2, 1.0f), 0.0f);
                    canvas.drawPath(this.f24330c, this.f24336i);
                }
            }
            f12 += length2;
        }
        C3140e.m6072b("StrokeContent#applyTrimPath");
    }

    public AbstractC7840a(LottieDrawable lottieDrawable, AbstractC3160a abstractC3160a, Paint.Cap cap, Paint.Join join, float f10, C5658d c5658d, C5656b c5656b, List<C5656b> list, C5656b c5656b2) {
        C7793a c7793a = new C7793a(1);
        this.f24336i = c7793a;
        this.f24343p = 0.0f;
        this.f24332e = lottieDrawable;
        this.f24333f = abstractC3160a;
        c7793a.setStyle(Paint.Style.STROKE);
        c7793a.setStrokeCap(cap);
        c7793a.setStrokeJoin(join);
        c7793a.setStrokeMiter(f10);
        this.f24338k = c5658d.mo19064a();
        this.f24337j = c5656b.mo19064a();
        if (c5656b2 == null) {
            this.f24340m = null;
        } else {
            this.f24340m = c5656b2.mo19064a();
        }
        this.f24339l = new ArrayList(list.size());
        this.f24335h = new float[list.size()];
        for (int i9 = 0; i9 < list.size(); i9++) {
            this.f24339l.add(list.get(i9).mo19064a());
        }
        abstractC3160a.m6210i(this.f24338k);
        abstractC3160a.m6210i(this.f24337j);
        for (int i10 = 0; i10 < this.f24339l.size(); i10++) {
            abstractC3160a.m6210i(this.f24339l.get(i10));
        }
        a0.a<?, Float> aVar = this.f24340m;
        if (aVar != null) {
            abstractC3160a.m6210i(aVar);
        }
        this.f24338k.a(this);
        this.f24337j.a(this);
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.f24339l.get(i11).a(this);
        }
        a0.a<?, Float> aVar2 = this.f24340m;
        if (aVar2 != null) {
            aVar2.a(this);
        }
        if (abstractC3160a.mo6222v() != null) {
            a0.a<Float, Float> aVarMo19064a = abstractC3160a.mo6222v().m19355a().mo19064a();
            this.f24342o = aVarMo19064a;
            aVarMo19064a.a(this);
            abstractC3160a.m6210i(this.f24342o);
        }
        if (abstractC3160a.mo6224x() != null) {
            this.f24344q = new c(this, abstractC3160a, abstractC3160a.mo6224x());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
    @Override // p407z.InterfaceC7842c
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo6209f(List<InterfaceC7842c> list, List<InterfaceC7842c> list2) {
        C7861v c7861v = null;
        for (int size = list.size() - 1; size >= 0; size--) {
            InterfaceC7842c interfaceC7842c = list.get(size);
            if (interfaceC7842c instanceof C7861v) {
                C7861v c7861v2 = (C7861v) interfaceC7842c;
                if (c7861v2.m25932j() == ShapeTrimPath.Type.INDIVIDUALLY) {
                    c7861v = c7861v2;
                }
            }
        }
        if (c7861v != null) {
            c7861v.m25927b(this);
        }
        b bVar = null;
        for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
            InterfaceC7842c interfaceC7842c2 = list2.get(size2);
            if (interfaceC7842c2 instanceof C7861v) {
                C7861v c7861v3 = (C7861v) interfaceC7842c2;
                if (c7861v3.m25932j() == ShapeTrimPath.Type.INDIVIDUALLY) {
                    if (bVar != null) {
                        this.f24334g.add(bVar);
                    }
                    bVar = new b(c7861v3);
                    c7861v3.m25927b(this);
                } else if (interfaceC7842c2 instanceof InterfaceC7853n) {
                    if (bVar == null) {
                        bVar = new b(c7861v);
                    }
                    bVar.f24345a.add((InterfaceC7853n) interfaceC7842c2);
                }
            }
        }
        if (bVar != null) {
            this.f24334g.add(bVar);
        }
    }

    @Override // p024c0.InterfaceC2639e
    /* renamed from: g */
    public void mo2049g(C2638d c2638d, int i9, List<C2638d> list, C2638d c2638d2) {
        C6005i.m20238m(c2638d, i9, list, c2638d2, this);
    }
}
