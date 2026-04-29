package com.airbnb.lottie.model.layer;

import a0.a;
import a0.d;
import a0.h;
import a0.p;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import androidx.annotation.CallSuper;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import com.airbnb.lottie.C3140e;
import com.airbnb.lottie.C3152k;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.model.layer.AbstractC3160a;
import com.airbnb.lottie.model.layer.Layer;
import com.baidu.mapapi.map.WeightedLatLng;
import j0.j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p024c0.C2638d;
import p024c0.InterfaceC2639e;
import p190e0.C5778a;
import p190e0.C5786i;
import p201f0.C5826b;
import p201f0.C5827c;
import p201f0.C5828d;
import p201f0.C5829e;
import p201f0.C5830f;
import p222h0.C5954j;
import p232i0.C6002f;
import p232i0.C6006j;
import p397y.C7793a;
import p407z.InterfaceC7842c;
import p407z.InterfaceC7844e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.airbnb.lottie.model.layer.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC3160a implements InterfaceC7844e, a.b, InterfaceC2639e {

    /* renamed from: D */
    public static final int f5400D = 2;

    /* renamed from: E */
    public static final int f5401E = 16;

    /* renamed from: F */
    public static final int f5402F = 1;

    /* renamed from: G */
    public static final int f5403G = 19;

    /* renamed from: A */
    @Nullable
    public Paint f5404A;

    /* renamed from: B */
    public float f5405B;

    /* renamed from: C */
    @Nullable
    public BlurMaskFilter f5406C;

    /* renamed from: a */
    public final Path f5407a = new Path();

    /* renamed from: b */
    public final Matrix f5408b = new Matrix();

    /* renamed from: c */
    public final Matrix f5409c = new Matrix();

    /* renamed from: d */
    public final Paint f5410d = new C7793a(1);

    /* renamed from: e */
    public final Paint f5411e;

    /* renamed from: f */
    public final Paint f5412f;

    /* renamed from: g */
    public final Paint f5413g;

    /* renamed from: h */
    public final Paint f5414h;

    /* renamed from: i */
    public final RectF f5415i;

    /* renamed from: j */
    public final RectF f5416j;

    /* renamed from: k */
    public final RectF f5417k;

    /* renamed from: l */
    public final RectF f5418l;

    /* renamed from: m */
    public final RectF f5419m;

    /* renamed from: n */
    public final String f5420n;

    /* renamed from: o */
    public final Matrix f5421o;

    /* renamed from: p */
    public final LottieDrawable f5422p;

    /* renamed from: q */
    public final Layer f5423q;

    /* renamed from: r */
    @Nullable
    public h f5424r;

    /* renamed from: s */
    @Nullable
    public d f5425s;

    /* renamed from: t */
    @Nullable
    public AbstractC3160a f5426t;

    /* renamed from: u */
    @Nullable
    public AbstractC3160a f5427u;

    /* renamed from: v */
    public List<AbstractC3160a> f5428v;

    /* renamed from: w */
    public final List<a0.a<?, ?>> f5429w;

    /* renamed from: x */
    public final p f5430x;

    /* renamed from: y */
    public boolean f5431y;

    /* renamed from: z */
    public boolean f5432z;

    /* renamed from: t */
    public abstract void mo6221t(Canvas canvas, Matrix matrix, int i9);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.airbnb.lottie.model.layer.a$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f5433a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f5434b;

        static {
            int[] iArr = new int[Mask.MaskMode.values().length];
            f5434b = iArr;
            try {
                iArr[Mask.MaskMode.MASK_MODE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5434b[Mask.MaskMode.MASK_MODE_SUBTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5434b[Mask.MaskMode.MASK_MODE_INTERSECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5434b[Mask.MaskMode.MASK_MODE_ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[Layer.LayerType.values().length];
            f5433a = iArr2;
            try {
                iArr2[Layer.LayerType.SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f5433a[Layer.LayerType.PRE_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f5433a[Layer.LayerType.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f5433a[Layer.LayerType.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f5433a[Layer.LayerType.NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f5433a[Layer.LayerType.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f5433a[Layer.LayerType.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    @Nullable
    /* renamed from: u */
    public static AbstractC3160a m6192u(C3161b c3161b, Layer layer, LottieDrawable lottieDrawable, C3152k c3152k) {
        switch (a.f5433a[layer.m6171f().ordinal()]) {
            case 1:
                return new C5828d(lottieDrawable, layer, c3161b);
            case 2:
                return new C3161b(lottieDrawable, layer, c3152k.m6094p(layer.m6178m()), c3152k);
            case 3:
                return new C5829e(lottieDrawable, layer);
            case 4:
                return new C5826b(lottieDrawable, layer);
            case 5:
                return new C5827c(lottieDrawable, layer);
            case 6:
                return new C5830f(lottieDrawable, layer);
            default:
                C6002f.m20199e("Unknown layer type " + layer.m6171f());
                return null;
        }
    }

    /* renamed from: A */
    public boolean m6193A() {
        return this.f5426t != null;
    }

    /* renamed from: B */
    public final void m6194B(RectF rectF, Matrix matrix) {
        this.f5417k.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (m6226z()) {
            int size = this.f5424r.b().size();
            for (int i9 = 0; i9 < size; i9++) {
                Mask mask = (Mask) this.f5424r.b().get(i9);
                Path path = (Path) ((a0.a) this.f5424r.a().get(i9)).h();
                if (path != null) {
                    this.f5407a.set(path);
                    this.f5407a.transform(matrix);
                    int i10 = a.f5434b[mask.m6118a().ordinal()];
                    if (i10 == 1 || i10 == 2) {
                        return;
                    }
                    if ((i10 == 3 || i10 == 4) && mask.m6121d()) {
                        return;
                    }
                    this.f5407a.computeBounds(this.f5419m, false);
                    if (i9 == 0) {
                        this.f5417k.set(this.f5419m);
                    } else {
                        RectF rectF2 = this.f5417k;
                        rectF2.set(Math.min(rectF2.left, this.f5419m.left), Math.min(this.f5417k.top, this.f5419m.top), Math.max(this.f5417k.right, this.f5419m.right), Math.max(this.f5417k.bottom, this.f5419m.bottom));
                    }
                }
            }
            if (rectF.intersect(this.f5417k)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    /* renamed from: D */
    public final void m6196D() {
        this.f5422p.invalidateSelf();
    }

    /* renamed from: E */
    public final void m6197E(float f10) {
        this.f5422p.m5999N().m6093o().m6346e(this.f5423q.m6174i(), f10);
    }

    /* renamed from: F */
    public void m6198F(a0.a<?, ?> aVar) {
        this.f5429w.remove(aVar);
    }

    /* renamed from: H */
    public void m6200H(@Nullable AbstractC3160a abstractC3160a) {
        this.f5426t = abstractC3160a;
    }

    /* renamed from: I */
    public void mo6201I(boolean z9) {
        if (z9 && this.f5404A == null) {
            this.f5404A = new C7793a();
        }
        this.f5432z = z9;
    }

    /* renamed from: J */
    public void m6202J(@Nullable AbstractC3160a abstractC3160a) {
        this.f5427u = abstractC3160a;
    }

    /* renamed from: K */
    public void mo6203K(@FloatRange(from = 0.0d, m33to = WeightedLatLng.DEFAULT_INTENSITY) float f10) {
        this.f5430x.j(f10);
        if (this.f5424r != null) {
            for (int i9 = 0; i9 < this.f5424r.a().size(); i9++) {
                ((a0.a) this.f5424r.a().get(i9)).m(f10);
            }
        }
        d dVar = this.f5425s;
        if (dVar != null) {
            dVar.m(f10);
        }
        AbstractC3160a abstractC3160a = this.f5426t;
        if (abstractC3160a != null) {
            abstractC3160a.mo6203K(f10);
        }
        for (int i10 = 0; i10 < this.f5429w.size(); i10++) {
            this.f5429w.get(i10).m(f10);
        }
    }

    /* renamed from: L */
    public final void m6204L(boolean z9) {
        if (z9 != this.f5431y) {
            this.f5431y = z9;
            m6196D();
        }
    }

    /* renamed from: M */
    public final void m6205M() {
        if (this.f5423q.m6170e().isEmpty()) {
            m6204L(true);
            return;
        }
        d dVar = new d(this.f5423q.m6170e());
        this.f5425s = dVar;
        dVar.l();
        this.f5425s.a(new a.b() { // from class: f0.a
            /* renamed from: e */
            public final void m19645e() {
                AbstractC3160a abstractC3160a = this.f18281a;
                abstractC3160a.m6204L(abstractC3160a.f5425s.p() == 1.0f);
            }
        });
        m6204L(((Float) this.f5425s.h()).floatValue() == 1.0f);
        m6210i(this.f5425s);
    }

    @Override // p407z.InterfaceC7844e
    @CallSuper
    /* renamed from: a */
    public void mo6206a(RectF rectF, Matrix matrix, boolean z9) {
        this.f5415i.set(0.0f, 0.0f, 0.0f, 0.0f);
        m6219r();
        this.f5421o.set(matrix);
        if (z9) {
            List<AbstractC3160a> list = this.f5428v;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f5421o.preConcat(this.f5428v.get(size).f5430x.f());
                }
            } else {
                AbstractC3160a abstractC3160a = this.f5427u;
                if (abstractC3160a != null) {
                    this.f5421o.preConcat(abstractC3160a.f5430x.f());
                }
            }
        }
        this.f5421o.preConcat(this.f5430x.f());
    }

    @Override // p407z.InterfaceC7844e
    /* renamed from: c */
    public void mo6207c(Canvas canvas, Matrix matrix, int i9) {
        Paint paint;
        C3140e.m6071a(this.f5420n);
        if (!this.f5431y || this.f5423q.m6189x()) {
            C3140e.m6072b(this.f5420n);
            return;
        }
        m6219r();
        C3140e.m6071a("Layer#parentMatrix");
        this.f5408b.reset();
        this.f5408b.set(matrix);
        for (int size = this.f5428v.size() - 1; size >= 0; size--) {
            this.f5408b.preConcat(this.f5428v.get(size).f5430x.f());
        }
        C3140e.m6072b("Layer#parentMatrix");
        int iIntValue = (int) ((((i9 / 255.0f) * (this.f5430x.h() == null ? 100 : ((Integer) this.f5430x.h().h()).intValue())) / 100.0f) * 255.0f);
        if (!m6193A() && !m6226z()) {
            this.f5408b.preConcat(this.f5430x.f());
            C3140e.m6071a("Layer#drawLayer");
            mo6221t(canvas, this.f5408b, iIntValue);
            C3140e.m6072b("Layer#drawLayer");
            m6197E(C3140e.m6072b(this.f5420n));
            return;
        }
        C3140e.m6071a("Layer#computeBounds");
        mo6206a(this.f5415i, this.f5408b, false);
        m6195C(this.f5415i, matrix);
        this.f5408b.preConcat(this.f5430x.f());
        m6194B(this.f5415i, this.f5408b);
        this.f5416j.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        canvas.getMatrix(this.f5409c);
        if (!this.f5409c.isIdentity()) {
            Matrix matrix2 = this.f5409c;
            matrix2.invert(matrix2);
            this.f5409c.mapRect(this.f5416j);
        }
        if (!this.f5415i.intersect(this.f5416j)) {
            this.f5415i.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
        C3140e.m6072b("Layer#computeBounds");
        if (this.f5415i.width() >= 1.0f && this.f5415i.height() >= 1.0f) {
            C3140e.m6071a("Layer#saveLayer");
            this.f5410d.setAlpha(255);
            C6006j.m20252n(canvas, this.f5415i, this.f5410d);
            C3140e.m6072b("Layer#saveLayer");
            m6220s(canvas);
            C3140e.m6071a("Layer#drawLayer");
            mo6221t(canvas, this.f5408b, iIntValue);
            C3140e.m6072b("Layer#drawLayer");
            if (m6226z()) {
                m6216o(canvas, this.f5408b);
            }
            if (m6193A()) {
                C3140e.m6071a("Layer#drawMatte");
                C3140e.m6071a("Layer#saveLayer");
                C6006j.m20253o(canvas, this.f5415i, this.f5413g, 19);
                C3140e.m6072b("Layer#saveLayer");
                m6220s(canvas);
                this.f5426t.mo6207c(canvas, matrix, iIntValue);
                C3140e.m6071a("Layer#restoreLayer");
                canvas.restore();
                C3140e.m6072b("Layer#restoreLayer");
                C3140e.m6072b("Layer#drawMatte");
            }
            C3140e.m6071a("Layer#restoreLayer");
            canvas.restore();
            C3140e.m6072b("Layer#restoreLayer");
        }
        if (this.f5432z && (paint = this.f5404A) != null) {
            paint.setStyle(Paint.Style.STROKE);
            this.f5404A.setColor(-251901);
            this.f5404A.setStrokeWidth(4.0f);
            canvas.drawRect(this.f5415i, this.f5404A);
            this.f5404A.setStyle(Paint.Style.FILL);
            this.f5404A.setColor(1357638635);
            canvas.drawRect(this.f5415i, this.f5404A);
        }
        m6197E(C3140e.m6072b(this.f5420n));
    }

    @Override // p024c0.InterfaceC2639e
    @CallSuper
    /* renamed from: d */
    public <T> void mo2048d(T t9, @Nullable j<T> jVar) {
        this.f5430x.c(t9, jVar);
    }

    @Override // p024c0.InterfaceC2639e
    /* renamed from: g */
    public void mo2049g(C2638d c2638d, int i9, List<C2638d> list, C2638d c2638d2) {
        AbstractC3160a abstractC3160a = this.f5426t;
        if (abstractC3160a != null) {
            C2638d c2638dM2038a = c2638d2.m2038a(abstractC3160a.getName());
            if (c2638d.m2040c(this.f5426t.getName(), i9)) {
                list.add(c2638dM2038a.m2047j(this.f5426t));
            }
            if (c2638d.m2046i(getName(), i9)) {
                this.f5426t.mo6199G(c2638d, c2638d.m2042e(this.f5426t.getName(), i9) + i9, list, c2638dM2038a);
            }
        }
        if (c2638d.m2045h(getName(), i9)) {
            if (!"__container".equals(getName())) {
                c2638d2 = c2638d2.m2038a(getName());
                if (c2638d.m2040c(getName(), i9)) {
                    list.add(c2638d2.m2047j(this));
                }
            }
            if (c2638d.m2046i(getName(), i9)) {
                mo6199G(c2638d, i9 + c2638d.m2042e(getName(), i9), list, c2638d2);
            }
        }
    }

    @Override // p407z.InterfaceC7842c
    public String getName() {
        return this.f5423q.m6174i();
    }

    /* renamed from: i */
    public void m6210i(@Nullable a0.a<?, ?> aVar) {
        if (aVar == null) {
            return;
        }
        this.f5429w.add(aVar);
    }

    /* renamed from: k */
    public final void m6212k(Canvas canvas, Matrix matrix, a0.a<C5786i, Path> aVar, a0.a<Integer, Integer> aVar2) {
        C6006j.m20252n(canvas, this.f5415i, this.f5411e);
        this.f5407a.set((Path) aVar.h());
        this.f5407a.transform(matrix);
        this.f5410d.setAlpha((int) (((Integer) aVar2.h()).intValue() * 2.55f));
        canvas.drawPath(this.f5407a, this.f5410d);
        canvas.restore();
    }

    /* renamed from: l */
    public final void m6213l(Canvas canvas, Matrix matrix, a0.a<C5786i, Path> aVar, a0.a<Integer, Integer> aVar2) {
        C6006j.m20252n(canvas, this.f5415i, this.f5410d);
        canvas.drawRect(this.f5415i, this.f5410d);
        this.f5407a.set((Path) aVar.h());
        this.f5407a.transform(matrix);
        this.f5410d.setAlpha((int) (((Integer) aVar2.h()).intValue() * 2.55f));
        canvas.drawPath(this.f5407a, this.f5412f);
        canvas.restore();
    }

    /* renamed from: m */
    public final void m6214m(Canvas canvas, Matrix matrix, a0.a<C5786i, Path> aVar, a0.a<Integer, Integer> aVar2) {
        C6006j.m20252n(canvas, this.f5415i, this.f5411e);
        canvas.drawRect(this.f5415i, this.f5410d);
        this.f5412f.setAlpha((int) (((Integer) aVar2.h()).intValue() * 2.55f));
        this.f5407a.set((Path) aVar.h());
        this.f5407a.transform(matrix);
        canvas.drawPath(this.f5407a, this.f5412f);
        canvas.restore();
    }

    /* renamed from: n */
    public final void m6215n(Canvas canvas, Matrix matrix, a0.a<C5786i, Path> aVar, a0.a<Integer, Integer> aVar2) {
        C6006j.m20252n(canvas, this.f5415i, this.f5412f);
        canvas.drawRect(this.f5415i, this.f5410d);
        this.f5412f.setAlpha((int) (((Integer) aVar2.h()).intValue() * 2.55f));
        this.f5407a.set((Path) aVar.h());
        this.f5407a.transform(matrix);
        canvas.drawPath(this.f5407a, this.f5412f);
        canvas.restore();
    }

    /* renamed from: o */
    public final void m6216o(Canvas canvas, Matrix matrix) {
        C3140e.m6071a("Layer#saveLayer");
        C6006j.m20253o(canvas, this.f5415i, this.f5411e, 19);
        if (Build.VERSION.SDK_INT < 28) {
            m6220s(canvas);
        }
        C3140e.m6072b("Layer#saveLayer");
        for (int i9 = 0; i9 < this.f5424r.b().size(); i9++) {
            Mask mask = (Mask) this.f5424r.b().get(i9);
            a0.a<C5786i, Path> aVar = (a0.a) this.f5424r.a().get(i9);
            a0.a<Integer, Integer> aVar2 = (a0.a) this.f5424r.c().get(i9);
            int i10 = a.f5434b[mask.m6118a().ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    if (i9 == 0) {
                        this.f5410d.setColor(-16777216);
                        this.f5410d.setAlpha(255);
                        canvas.drawRect(this.f5415i, this.f5410d);
                    }
                    if (mask.m6121d()) {
                        m6215n(canvas, matrix, aVar, aVar2);
                    } else {
                        m6217p(canvas, matrix, aVar);
                    }
                } else if (i10 != 3) {
                    if (i10 == 4) {
                        if (mask.m6121d()) {
                            m6213l(canvas, matrix, aVar, aVar2);
                        } else {
                            m6211j(canvas, matrix, aVar, aVar2);
                        }
                    }
                } else if (mask.m6121d()) {
                    m6214m(canvas, matrix, aVar, aVar2);
                } else {
                    m6212k(canvas, matrix, aVar, aVar2);
                }
            } else if (m6218q()) {
                this.f5410d.setAlpha(255);
                canvas.drawRect(this.f5415i, this.f5410d);
            }
        }
        C3140e.m6071a("Layer#restoreLayer");
        canvas.restore();
        C3140e.m6072b("Layer#restoreLayer");
    }

    /* renamed from: q */
    public final boolean m6218q() {
        if (this.f5424r.a().isEmpty()) {
            return false;
        }
        for (int i9 = 0; i9 < this.f5424r.b().size(); i9++) {
            if (((Mask) this.f5424r.b().get(i9)).m6118a() != Mask.MaskMode.MASK_MODE_NONE) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: r */
    public final void m6219r() {
        if (this.f5428v != null) {
            return;
        }
        if (this.f5427u == null) {
            this.f5428v = Collections.EMPTY_LIST;
            return;
        }
        this.f5428v = new ArrayList();
        for (AbstractC3160a abstractC3160a = this.f5427u; abstractC3160a != null; abstractC3160a = abstractC3160a.f5427u) {
            this.f5428v.add(abstractC3160a);
        }
    }

    /* renamed from: s */
    public final void m6220s(Canvas canvas) {
        C3140e.m6071a("Layer#clearLayer");
        RectF rectF = this.f5415i;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.f5414h);
        C3140e.m6072b("Layer#clearLayer");
    }

    @Nullable
    /* renamed from: v */
    public C5778a mo6222v() {
        return this.f5423q.m6166a();
    }

    /* renamed from: w */
    public BlurMaskFilter m6223w(float f10) {
        if (this.f5405B == f10) {
            return this.f5406C;
        }
        BlurMaskFilter blurMaskFilter = new BlurMaskFilter(f10 / 2.0f, BlurMaskFilter.Blur.NORMAL);
        this.f5406C = blurMaskFilter;
        this.f5405B = f10;
        return blurMaskFilter;
    }

    @Nullable
    /* renamed from: x */
    public C5954j mo6224x() {
        return this.f5423q.m6168c();
    }

    /* renamed from: y */
    public Layer m6225y() {
        return this.f5423q;
    }

    /* renamed from: z */
    public boolean m6226z() {
        h hVar = this.f5424r;
        return (hVar == null || hVar.a().isEmpty()) ? false : true;
    }

    public AbstractC3160a(LottieDrawable lottieDrawable, Layer layer) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.f5411e = new C7793a(1, mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.f5412f = new C7793a(1, mode2);
        C7793a c7793a = new C7793a(1);
        this.f5413g = c7793a;
        this.f5414h = new C7793a(PorterDuff.Mode.CLEAR);
        this.f5415i = new RectF();
        this.f5416j = new RectF();
        this.f5417k = new RectF();
        this.f5418l = new RectF();
        this.f5419m = new RectF();
        this.f5421o = new Matrix();
        this.f5429w = new ArrayList();
        this.f5431y = true;
        this.f5405B = 0.0f;
        this.f5422p = lottieDrawable;
        this.f5423q = layer;
        this.f5420n = layer.m6174i() + "#draw";
        if (layer.m6173h() == Layer.MatteType.INVERT) {
            c7793a.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            c7793a.setXfermode(new PorterDuffXfermode(mode));
        }
        p pVarM19068b = layer.m6188w().m19068b();
        this.f5430x = pVarM19068b;
        pVarM19068b.b(this);
        if (layer.m6172g() != null && !layer.m6172g().isEmpty()) {
            h hVar = new h(layer.m6172g());
            this.f5424r = hVar;
            Iterator it = hVar.a().iterator();
            while (it.hasNext()) {
                ((a0.a) it.next()).a(this);
            }
            for (a0.a<?, ?> aVar : this.f5424r.c()) {
                m6210i(aVar);
                aVar.a(this);
            }
        }
        m6205M();
    }

    /* renamed from: C */
    public final void m6195C(RectF rectF, Matrix matrix) {
        if (m6193A() && this.f5423q.m6173h() != Layer.MatteType.INVERT) {
            this.f5418l.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.f5426t.mo6206a(this.f5418l, matrix, true);
            if (!rectF.intersect(this.f5418l)) {
                rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
            }
        }
    }

    /* renamed from: e */
    public void m6208e() {
        m6196D();
    }

    /* renamed from: j */
    public final void m6211j(Canvas canvas, Matrix matrix, a0.a<C5786i, Path> aVar, a0.a<Integer, Integer> aVar2) {
        this.f5407a.set((Path) aVar.h());
        this.f5407a.transform(matrix);
        this.f5410d.setAlpha((int) (((Integer) aVar2.h()).intValue() * 2.55f));
        canvas.drawPath(this.f5407a, this.f5410d);
    }

    /* renamed from: p */
    public final void m6217p(Canvas canvas, Matrix matrix, a0.a<C5786i, Path> aVar) {
        this.f5407a.set((Path) aVar.h());
        this.f5407a.transform(matrix);
        canvas.drawPath(this.f5407a, this.f5412f);
    }

    @Override // p407z.InterfaceC7842c
    /* renamed from: f */
    public void mo6209f(List<InterfaceC7842c> list, List<InterfaceC7842c> list2) {
    }

    /* renamed from: G */
    public void mo6199G(C2638d c2638d, int i9, List<C2638d> list, C2638d c2638d2) {
    }
}
