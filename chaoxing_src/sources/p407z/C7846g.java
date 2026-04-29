package p407z;

import a0.a;
import a0.c;
import a0.q;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.airbnb.lottie.C3140e;
import com.airbnb.lottie.InterfaceC3183s0;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.layer.AbstractC3160a;
import j0.j;
import java.util.ArrayList;
import java.util.List;
import p024c0.C2638d;
import p190e0.C5787j;
import p232i0.C6005i;
import p397y.C7793a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7846g implements InterfaceC7844e, a.b, InterfaceC7850k {

    /* renamed from: a */
    public final Path f24368a;

    /* renamed from: b */
    public final Paint f24369b;

    /* renamed from: c */
    public final AbstractC3160a f24370c;

    /* renamed from: d */
    public final String f24371d;

    /* renamed from: e */
    public final boolean f24372e;

    /* renamed from: f */
    public final List<InterfaceC7853n> f24373f;

    /* renamed from: g */
    public final a<Integer, Integer> f24374g;

    /* renamed from: h */
    public final a<Integer, Integer> f24375h;

    /* renamed from: i */
    @Nullable
    public a<ColorFilter, ColorFilter> f24376i;

    /* renamed from: j */
    public final LottieDrawable f24377j;

    /* renamed from: k */
    @Nullable
    public a<Float, Float> f24378k;

    /* renamed from: l */
    public float f24379l;

    /* renamed from: m */
    @Nullable
    public c f24380m;

    @Override // p407z.InterfaceC7842c
    /* renamed from: f */
    public void mo6209f(List<InterfaceC7842c> list, List<InterfaceC7842c> list2) {
        for (int i9 = 0; i9 < list2.size(); i9++) {
            InterfaceC7842c interfaceC7842c = list2.get(i9);
            if (interfaceC7842c instanceof InterfaceC7853n) {
                this.f24373f.add((InterfaceC7853n) interfaceC7842c);
            }
        }
    }

    @Override // p407z.InterfaceC7844e
    /* renamed from: a */
    public void mo6206a(RectF rectF, Matrix matrix, boolean z9) {
        this.f24368a.reset();
        for (int i9 = 0; i9 < this.f24373f.size(); i9++) {
            this.f24368a.addPath(this.f24373f.get(i9).getPath(), matrix);
        }
        this.f24368a.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // p407z.InterfaceC7844e
    /* renamed from: c */
    public void mo6207c(Canvas canvas, Matrix matrix, int i9) {
        if (this.f24372e) {
            return;
        }
        C3140e.m6071a("FillContent#draw");
        this.f24369b.setColor((C6005i.m20229d((int) ((((i9 / 255.0f) * ((Integer) this.f24375h.h()).intValue()) / 100.0f) * 255.0f), 0, 255) << 24) | (this.f24374g.p() & ViewCompat.MEASURED_SIZE_MASK));
        a<ColorFilter, ColorFilter> aVar = this.f24376i;
        if (aVar != null) {
            this.f24369b.setColorFilter((ColorFilter) aVar.h());
        }
        a<Float, Float> aVar2 = this.f24378k;
        if (aVar2 != null) {
            float fFloatValue = ((Float) aVar2.h()).floatValue();
            if (fFloatValue == 0.0f) {
                this.f24369b.setMaskFilter(null);
            } else if (fFloatValue != this.f24379l) {
                this.f24369b.setMaskFilter(this.f24370c.m6223w(fFloatValue));
            }
            this.f24379l = fFloatValue;
        }
        c cVar = this.f24380m;
        if (cVar != null) {
            cVar.a(this.f24369b);
        }
        this.f24368a.reset();
        for (int i10 = 0; i10 < this.f24373f.size(); i10++) {
            this.f24368a.addPath(this.f24373f.get(i10).getPath(), matrix);
        }
        canvas.drawPath(this.f24368a, this.f24369b);
        C3140e.m6072b("FillContent#draw");
    }

    @Override // p024c0.InterfaceC2639e
    /* renamed from: d */
    public <T> void mo2048d(T t9, @Nullable j<T> jVar) {
        c cVar;
        c cVar2;
        c cVar3;
        c cVar4;
        c cVar5;
        if (t9 == InterfaceC3183s0.f5556a) {
            this.f24374g.n(jVar);
            return;
        }
        if (t9 == InterfaceC3183s0.f5559d) {
            this.f24375h.n(jVar);
            return;
        }
        if (t9 == InterfaceC3183s0.f5551K) {
            a<ColorFilter, ColorFilter> aVar = this.f24376i;
            if (aVar != null) {
                this.f24370c.m6198F(aVar);
            }
            if (jVar == null) {
                this.f24376i = null;
                return;
            }
            q qVar = new q(jVar);
            this.f24376i = qVar;
            qVar.a(this);
            this.f24370c.m6210i(this.f24376i);
            return;
        }
        if (t9 == InterfaceC3183s0.f5565j) {
            a<Float, Float> aVar2 = this.f24378k;
            if (aVar2 != null) {
                aVar2.n(jVar);
                return;
            }
            q qVar2 = new q(jVar);
            this.f24378k = qVar2;
            qVar2.a(this);
            this.f24370c.m6210i(this.f24378k);
            return;
        }
        if (t9 == InterfaceC3183s0.f5560e && (cVar5 = this.f24380m) != null) {
            cVar5.b(jVar);
            return;
        }
        if (t9 == InterfaceC3183s0.f5547G && (cVar4 = this.f24380m) != null) {
            cVar4.f(jVar);
            return;
        }
        if (t9 == InterfaceC3183s0.f5548H && (cVar3 = this.f24380m) != null) {
            cVar3.c(jVar);
            return;
        }
        if (t9 == InterfaceC3183s0.f5549I && (cVar2 = this.f24380m) != null) {
            cVar2.d(jVar);
        } else {
            if (t9 != InterfaceC3183s0.f5550J || (cVar = this.f24380m) == null) {
                return;
            }
            cVar.g(jVar);
        }
    }

    /* renamed from: e */
    public void m25899e() {
        this.f24377j.invalidateSelf();
    }

    @Override // p407z.InterfaceC7842c
    public String getName() {
        return this.f24371d;
    }

    public C7846g(LottieDrawable lottieDrawable, AbstractC3160a abstractC3160a, C5787j c5787j) {
        Path path = new Path();
        this.f24368a = path;
        this.f24369b = new C7793a(1);
        this.f24373f = new ArrayList();
        this.f24370c = abstractC3160a;
        this.f24371d = c5787j.m19393d();
        this.f24372e = c5787j.m19395f();
        this.f24377j = lottieDrawable;
        if (abstractC3160a.mo6222v() != null) {
            a<Float, Float> aVarMo19064a = abstractC3160a.mo6222v().m19355a().mo19064a();
            this.f24378k = aVarMo19064a;
            aVarMo19064a.a(this);
            abstractC3160a.m6210i(this.f24378k);
        }
        if (abstractC3160a.mo6224x() != null) {
            this.f24380m = new c(this, abstractC3160a, abstractC3160a.mo6224x());
        }
        if (c5787j.m19391b() != null && c5787j.m19394e() != null) {
            path.setFillType(c5787j.m19392c());
            a<Integer, Integer> aVarMo19064a2 = c5787j.m19391b().mo19064a();
            this.f24374g = aVarMo19064a2;
            aVarMo19064a2.a(this);
            abstractC3160a.m6210i(aVarMo19064a2);
            a<Integer, Integer> aVarMo19064a3 = c5787j.m19394e().mo19064a();
            this.f24375h = aVarMo19064a3;
            aVarMo19064a3.a(this);
            abstractC3160a.m6210i(aVarMo19064a3);
            return;
        }
        this.f24374g = null;
        this.f24375h = null;
    }

    @Override // p024c0.InterfaceC2639e
    /* renamed from: g */
    public void mo2049g(C2638d c2638d, int i9, List<C2638d> list, C2638d c2638d2) {
        C6005i.m20238m(c2638d, i9, list, c2638d2, this);
    }
}
