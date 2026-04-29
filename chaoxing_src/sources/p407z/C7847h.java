package p407z;

import a0.a;
import a0.c;
import a0.q;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.C3140e;
import com.airbnb.lottie.InterfaceC3183s0;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.layer.AbstractC3160a;
import j0.j;
import java.util.ArrayList;
import java.util.List;
import p024c0.C2638d;
import p190e0.C5781d;
import p190e0.C5782e;
import p232i0.C6005i;
import p397y.C7793a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7847h implements InterfaceC7844e, a.b, InterfaceC7850k {

    /* renamed from: v */
    public static final int f24381v = 32;

    /* renamed from: a */
    @NonNull
    public final String f24382a;

    /* renamed from: b */
    public final boolean f24383b;

    /* renamed from: c */
    public final AbstractC3160a f24384c;

    /* renamed from: d */
    public final LongSparseArray<LinearGradient> f24385d = new LongSparseArray<>();

    /* renamed from: e */
    public final LongSparseArray<RadialGradient> f24386e = new LongSparseArray<>();

    /* renamed from: f */
    public final Path f24387f;

    /* renamed from: g */
    public final Paint f24388g;

    /* renamed from: h */
    public final RectF f24389h;

    /* renamed from: i */
    public final List<InterfaceC7853n> f24390i;

    /* renamed from: j */
    public final GradientType f24391j;

    /* renamed from: k */
    public final a<C5781d, C5781d> f24392k;

    /* renamed from: l */
    public final a<Integer, Integer> f24393l;

    /* renamed from: m */
    public final a<PointF, PointF> f24394m;

    /* renamed from: n */
    public final a<PointF, PointF> f24395n;

    /* renamed from: o */
    @Nullable
    public a<ColorFilter, ColorFilter> f24396o;

    /* renamed from: p */
    @Nullable
    public q f24397p;

    /* renamed from: q */
    public final LottieDrawable f24398q;

    /* renamed from: r */
    public final int f24399r;

    /* renamed from: s */
    @Nullable
    public a<Float, Float> f24400s;

    /* renamed from: t */
    public float f24401t;

    /* renamed from: u */
    @Nullable
    public c f24402u;

    @Override // p407z.InterfaceC7842c
    /* renamed from: f */
    public void mo6209f(List<InterfaceC7842c> list, List<InterfaceC7842c> list2) {
        for (int i9 = 0; i9 < list2.size(); i9++) {
            InterfaceC7842c interfaceC7842c = list2.get(i9);
            if (interfaceC7842c instanceof InterfaceC7853n) {
                this.f24390i.add((InterfaceC7853n) interfaceC7842c);
            }
        }
    }

    /* renamed from: b */
    private int[] m25900b(int[] iArr) {
        q qVar = this.f24397p;
        if (qVar != null) {
            Integer[] numArr = (Integer[]) qVar.h();
            int i9 = 0;
            if (iArr.length == numArr.length) {
                while (i9 < iArr.length) {
                    iArr[i9] = numArr[i9].intValue();
                    i9++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i9 < numArr.length) {
                    iArr[i9] = numArr[i9].intValue();
                    i9++;
                }
            }
        }
        return iArr;
    }

    /* renamed from: i */
    private int m25901i() {
        int iRound = Math.round(this.f24394m.f() * this.f24399r);
        int iRound2 = Math.round(this.f24395n.f() * this.f24399r);
        int iRound3 = Math.round(this.f24392k.f() * this.f24399r);
        int i9 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i9 = i9 * 31 * iRound2;
        }
        return iRound3 != 0 ? i9 * 31 * iRound3 : i9;
    }

    @Override // p407z.InterfaceC7844e
    /* renamed from: a */
    public void mo6206a(RectF rectF, Matrix matrix, boolean z9) {
        this.f24387f.reset();
        for (int i9 = 0; i9 < this.f24390i.size(); i9++) {
            this.f24387f.addPath(this.f24390i.get(i9).getPath(), matrix);
        }
        this.f24387f.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // p407z.InterfaceC7844e
    /* renamed from: c */
    public void mo6207c(Canvas canvas, Matrix matrix, int i9) {
        if (this.f24383b) {
            return;
        }
        C3140e.m6071a("GradientFillContent#draw");
        this.f24387f.reset();
        for (int i10 = 0; i10 < this.f24390i.size(); i10++) {
            this.f24387f.addPath(this.f24390i.get(i10).getPath(), matrix);
        }
        this.f24387f.computeBounds(this.f24389h, false);
        Shader shaderM25902j = this.f24391j == GradientType.LINEAR ? m25902j() : m25903k();
        shaderM25902j.setLocalMatrix(matrix);
        this.f24388g.setShader(shaderM25902j);
        a<ColorFilter, ColorFilter> aVar = this.f24396o;
        if (aVar != null) {
            this.f24388g.setColorFilter((ColorFilter) aVar.h());
        }
        a<Float, Float> aVar2 = this.f24400s;
        if (aVar2 != null) {
            float fFloatValue = ((Float) aVar2.h()).floatValue();
            if (fFloatValue == 0.0f) {
                this.f24388g.setMaskFilter(null);
            } else if (fFloatValue != this.f24401t) {
                this.f24388g.setMaskFilter(new BlurMaskFilter(fFloatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.f24401t = fFloatValue;
        }
        c cVar = this.f24402u;
        if (cVar != null) {
            cVar.a(this.f24388g);
        }
        this.f24388g.setAlpha(C6005i.m20229d((int) ((((i9 / 255.0f) * ((Integer) this.f24393l.h()).intValue()) / 100.0f) * 255.0f), 0, 255));
        canvas.drawPath(this.f24387f, this.f24388g);
        C3140e.m6072b("GradientFillContent#draw");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p024c0.InterfaceC2639e
    /* renamed from: d */
    public <T> void mo2048d(T t9, @Nullable j<T> jVar) {
        c cVar;
        c cVar2;
        c cVar3;
        c cVar4;
        c cVar5;
        if (t9 == InterfaceC3183s0.f5559d) {
            this.f24393l.n(jVar);
            return;
        }
        if (t9 == InterfaceC3183s0.f5551K) {
            a<ColorFilter, ColorFilter> aVar = this.f24396o;
            if (aVar != null) {
                this.f24384c.m6198F(aVar);
            }
            if (jVar == null) {
                this.f24396o = null;
                return;
            }
            q qVar = new q(jVar);
            this.f24396o = qVar;
            qVar.a(this);
            this.f24384c.m6210i(this.f24396o);
            return;
        }
        if (t9 == InterfaceC3183s0.f5552L) {
            a<?, ?> aVar2 = this.f24397p;
            if (aVar2 != null) {
                this.f24384c.m6198F(aVar2);
            }
            if (jVar == null) {
                this.f24397p = null;
                return;
            }
            this.f24385d.clear();
            this.f24386e.clear();
            q qVar2 = new q(jVar);
            this.f24397p = qVar2;
            qVar2.a(this);
            this.f24384c.m6210i(this.f24397p);
            return;
        }
        if (t9 == InterfaceC3183s0.f5565j) {
            a<Float, Float> aVar3 = this.f24400s;
            if (aVar3 != null) {
                aVar3.n(jVar);
                return;
            }
            q qVar3 = new q(jVar);
            this.f24400s = qVar3;
            qVar3.a(this);
            this.f24384c.m6210i(this.f24400s);
            return;
        }
        if (t9 == InterfaceC3183s0.f5560e && (cVar5 = this.f24402u) != null) {
            cVar5.b(jVar);
            return;
        }
        if (t9 == InterfaceC3183s0.f5547G && (cVar4 = this.f24402u) != null) {
            cVar4.f(jVar);
            return;
        }
        if (t9 == InterfaceC3183s0.f5548H && (cVar3 = this.f24402u) != null) {
            cVar3.c(jVar);
            return;
        }
        if (t9 == InterfaceC3183s0.f5549I && (cVar2 = this.f24402u) != null) {
            cVar2.d(jVar);
        } else {
            if (t9 != InterfaceC3183s0.f5550J || (cVar = this.f24402u) == null) {
                return;
            }
            cVar.g(jVar);
        }
    }

    /* renamed from: e */
    public void m25904e() {
        this.f24398q.invalidateSelf();
    }

    @Override // p407z.InterfaceC7842c
    public String getName() {
        return this.f24382a;
    }

    public C7847h(LottieDrawable lottieDrawable, AbstractC3160a abstractC3160a, C5782e c5782e) {
        Path path = new Path();
        this.f24387f = path;
        this.f24388g = new C7793a(1);
        this.f24389h = new RectF();
        this.f24390i = new ArrayList();
        this.f24401t = 0.0f;
        this.f24384c = abstractC3160a;
        this.f24382a = c5782e.m19369f();
        this.f24383b = c5782e.m19372i();
        this.f24398q = lottieDrawable;
        this.f24391j = c5782e.m19368e();
        path.setFillType(c5782e.m19366c());
        this.f24399r = (int) (lottieDrawable.m5999N().m6082d() / 32.0f);
        a<C5781d, C5781d> aVarMo19064a = c5782e.m19367d().mo19064a();
        this.f24392k = aVarMo19064a;
        aVarMo19064a.a(this);
        abstractC3160a.m6210i(aVarMo19064a);
        a<Integer, Integer> aVarMo19064a2 = c5782e.m19370g().mo19064a();
        this.f24393l = aVarMo19064a2;
        aVarMo19064a2.a(this);
        abstractC3160a.m6210i(aVarMo19064a2);
        a<PointF, PointF> aVarMo19064a3 = c5782e.m19371h().mo19064a();
        this.f24394m = aVarMo19064a3;
        aVarMo19064a3.a(this);
        abstractC3160a.m6210i(aVarMo19064a3);
        a<PointF, PointF> aVarMo19064a4 = c5782e.m19365b().mo19064a();
        this.f24395n = aVarMo19064a4;
        aVarMo19064a4.a(this);
        abstractC3160a.m6210i(aVarMo19064a4);
        if (abstractC3160a.mo6222v() != null) {
            a<Float, Float> aVarMo19064a5 = abstractC3160a.mo6222v().m19355a().mo19064a();
            this.f24400s = aVarMo19064a5;
            aVarMo19064a5.a(this);
            abstractC3160a.m6210i(this.f24400s);
        }
        if (abstractC3160a.mo6224x() != null) {
            this.f24402u = new c(this, abstractC3160a, abstractC3160a.mo6224x());
        }
    }

    /* renamed from: j */
    private LinearGradient m25902j() {
        long jM25901i = m25901i();
        LinearGradient linearGradient = this.f24385d.get(jM25901i);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointF = (PointF) this.f24394m.h();
        PointF pointF2 = (PointF) this.f24395n.h();
        C5781d c5781d = (C5781d) this.f24392k.h();
        LinearGradient linearGradient2 = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, m25900b(c5781d.m19361a()), c5781d.m19362b(), Shader.TileMode.CLAMP);
        this.f24385d.put(jM25901i, linearGradient2);
        return linearGradient2;
    }

    /* renamed from: k */
    private RadialGradient m25903k() {
        float f10;
        long jM25901i = m25901i();
        RadialGradient radialGradient = this.f24386e.get(jM25901i);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointF = (PointF) this.f24394m.h();
        PointF pointF2 = (PointF) this.f24395n.h();
        C5781d c5781d = (C5781d) this.f24392k.h();
        int[] iArrM25900b = m25900b(c5781d.m19361a());
        float[] fArrM19362b = c5781d.m19362b();
        float f11 = pointF.x;
        float f12 = pointF.y;
        float fHypot = (float) Math.hypot(pointF2.x - f11, pointF2.y - f12);
        if (fHypot <= 0.0f) {
            f10 = 0.001f;
        } else {
            f10 = fHypot;
        }
        RadialGradient radialGradient2 = new RadialGradient(f11, f12, f10, iArrM25900b, fArrM19362b, Shader.TileMode.CLAMP);
        this.f24386e.put(jM25901i, radialGradient2);
        return radialGradient2;
    }

    @Override // p024c0.InterfaceC2639e
    /* renamed from: g */
    public void mo2049g(C2638d c2638d, int i9, List<C2638d> list, C2638d c2638d2) {
        C6005i.m20238m(c2638d, i9, list, c2638d2, this);
    }
}
