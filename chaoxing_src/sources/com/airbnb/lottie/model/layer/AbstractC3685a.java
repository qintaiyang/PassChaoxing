package com.airbnb.lottie.model.layer;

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
import com.airbnb.lottie.C3665e;
import com.airbnb.lottie.C3677k;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.model.layer.AbstractC3685a;
import com.airbnb.lottie.model.layer.Layer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p001a0.AbstractC0000a;
import p001a0.C0003d;
import p001a0.C0007h;
import p001a0.C0015p;
import p054c0.C3043d;
import p054c0.InterfaceC3044e;
import p1105y.C41500a;
import p1140z.InterfaceC41798c;
import p1140z.InterfaceC41800e;
import p531e0.C32670a;
import p531e0.C32678i;
import p561f0.C32931b;
import p561f0.C32932c;
import p561f0.C32933d;
import p561f0.C32934e;
import p561f0.C32935f;
import p610h0.C33478j;
import p641i0.C33735f;
import p641i0.C33739j;
import p669j0.C35007j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.airbnb.lottie.model.layer.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC3685a implements InterfaceC41800e, AbstractC0000a.b, InterfaceC3044e {

    /* renamed from: D */
    public static final int f7127D = 2;

    /* renamed from: E */
    public static final int f7128E = 16;

    /* renamed from: F */
    public static final int f7129F = 1;

    /* renamed from: G */
    public static final int f7130G = 19;

    /* renamed from: A */
    @Nullable
    public Paint f7131A;

    /* renamed from: B */
    public float f7132B;

    /* renamed from: C */
    @Nullable
    public BlurMaskFilter f7133C;

    /* renamed from: a */
    public final Path f7134a = new Path();

    /* renamed from: b */
    public final Matrix f7135b = new Matrix();

    /* renamed from: c */
    public final Matrix f7136c = new Matrix();

    /* renamed from: d */
    public final Paint f7137d = new C41500a(1);

    /* renamed from: e */
    public final Paint f7138e;

    /* renamed from: f */
    public final Paint f7139f;

    /* renamed from: g */
    public final Paint f7140g;

    /* renamed from: h */
    public final Paint f7141h;

    /* renamed from: i */
    public final RectF f7142i;

    /* renamed from: j */
    public final RectF f7143j;

    /* renamed from: k */
    public final RectF f7144k;

    /* renamed from: l */
    public final RectF f7145l;

    /* renamed from: m */
    public final RectF f7146m;

    /* renamed from: n */
    public final String f7147n;

    /* renamed from: o */
    public final Matrix f7148o;

    /* renamed from: p */
    public final LottieDrawable f7149p;

    /* renamed from: q */
    public final Layer f7150q;

    /* renamed from: r */
    @Nullable
    public C0007h f7151r;

    /* renamed from: s */
    @Nullable
    public C0003d f7152s;

    /* renamed from: t */
    @Nullable
    public AbstractC3685a f7153t;

    /* renamed from: u */
    @Nullable
    public AbstractC3685a f7154u;

    /* renamed from: v */
    public List<AbstractC3685a> f7155v;

    /* renamed from: w */
    public final List<AbstractC0000a<?, ?>> f7156w;

    /* renamed from: x */
    public final C0015p f7157x;

    /* renamed from: y */
    public boolean f7158y;

    /* renamed from: z */
    public boolean f7159z;

    /* renamed from: t */
    public abstract void mo9509t(Canvas canvas, Matrix matrix, int i11);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.airbnb.lottie.model.layer.a$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f7160a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f7161b;

        static {
            int[] iArr = new int[Mask.MaskMode.values().length];
            f7161b = iArr;
            try {
                iArr[Mask.MaskMode.MASK_MODE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7161b[Mask.MaskMode.MASK_MODE_SUBTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7161b[Mask.MaskMode.MASK_MODE_INTERSECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7161b[Mask.MaskMode.MASK_MODE_ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[Layer.LayerType.values().length];
            f7160a = iArr2;
            try {
                iArr2[Layer.LayerType.SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f7160a[Layer.LayerType.PRE_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f7160a[Layer.LayerType.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f7160a[Layer.LayerType.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f7160a[Layer.LayerType.NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f7160a[Layer.LayerType.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f7160a[Layer.LayerType.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    @Nullable
    /* renamed from: u */
    public static AbstractC3685a m9481u(C3686b c3686b, Layer layer, LottieDrawable lottieDrawable, C3677k c3677k) {
        switch (a.f7160a[layer.m9460f().ordinal()]) {
            case 1:
                return new C32933d(lottieDrawable, layer, c3686b);
            case 2:
                return new C3686b(lottieDrawable, layer, c3677k.m9383p(layer.m9467m()), c3677k);
            case 3:
                return new C32934e(lottieDrawable, layer);
            case 4:
                return new C32931b(lottieDrawable, layer);
            case 5:
                return new C32932c(lottieDrawable, layer);
            case 6:
                return new C32935f(lottieDrawable, layer);
            default:
                C33735f.m136628e("Unknown layer type " + layer.m9460f());
                return null;
        }
    }

    /* renamed from: A */
    public boolean m9482A() {
        return this.f7153t != null;
    }

    /* renamed from: B */
    public final void m9483B(RectF rectF, Matrix matrix) {
        this.f7144k.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (m9514z()) {
            int size = this.f7151r.m57b().size();
            for (int i11 = 0; i11 < size; i11++) {
                Mask mask = this.f7151r.m57b().get(i11);
                Path pathMo24h = this.f7151r.m56a().get(i11).mo24h();
                if (pathMo24h != null) {
                    this.f7134a.set(pathMo24h);
                    this.f7134a.transform(matrix);
                    int i12 = a.f7161b[mask.m9407a().ordinal()];
                    if (i12 == 1 || i12 == 2) {
                        return;
                    }
                    if ((i12 == 3 || i12 == 4) && mask.m9410d()) {
                        return;
                    }
                    this.f7134a.computeBounds(this.f7146m, false);
                    if (i11 == 0) {
                        this.f7144k.set(this.f7146m);
                    } else {
                        RectF rectF2 = this.f7144k;
                        rectF2.set(Math.min(rectF2.left, this.f7146m.left), Math.min(this.f7144k.top, this.f7146m.top), Math.max(this.f7144k.right, this.f7146m.right), Math.max(this.f7144k.bottom, this.f7146m.bottom));
                    }
                }
            }
            if (rectF.intersect(this.f7144k)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    /* renamed from: D */
    public final void m9485D() {
        this.f7149p.invalidateSelf();
    }

    /* renamed from: E */
    public final void m9486E(float f11) {
        this.f7149p.m9289N().m9382o().m9634e(this.f7150q.m9463i(), f11);
    }

    /* renamed from: F */
    public void m9487F(AbstractC0000a<?, ?> abstractC0000a) {
        this.f7156w.remove(abstractC0000a);
    }

    /* renamed from: H */
    public void m9489H(@Nullable AbstractC3685a abstractC3685a) {
        this.f7153t = abstractC3685a;
    }

    /* renamed from: I */
    public void mo9490I(boolean z11) {
        if (z11 && this.f7131A == null) {
            this.f7131A = new C41500a();
        }
        this.f7159z = z11;
    }

    /* renamed from: J */
    public void m9491J(@Nullable AbstractC3685a abstractC3685a) {
        this.f7154u = abstractC3685a;
    }

    /* renamed from: K */
    public void mo9492K(@FloatRange(from = 0.0d, m969to = 1.0d) float f11) {
        this.f7157x.m83j(f11);
        if (this.f7151r != null) {
            for (int i11 = 0; i11 < this.f7151r.m56a().size(); i11++) {
                this.f7151r.m56a().get(i11).mo29m(f11);
            }
        }
        C0003d c0003d = this.f7152s;
        if (c0003d != null) {
            c0003d.mo29m(f11);
        }
        AbstractC3685a abstractC3685a = this.f7153t;
        if (abstractC3685a != null) {
            abstractC3685a.mo9492K(f11);
        }
        for (int i12 = 0; i12 < this.f7156w.size(); i12++) {
            this.f7156w.get(i12).mo29m(f11);
        }
    }

    /* renamed from: L */
    public final void m9493L(boolean z11) {
        if (z11 != this.f7158y) {
            this.f7158y = z11;
            m9485D();
        }
    }

    /* renamed from: M */
    public final void m9494M() {
        if (this.f7150q.m9459e().isEmpty()) {
            m9493L(true);
            return;
        }
        C0003d c0003d = new C0003d(this.f7150q.m9459e());
        this.f7152s = c0003d;
        c0003d.m28l();
        this.f7152s.m17a(new AbstractC0000a.b() { // from class: f0.a
            @Override // p001a0.AbstractC0000a.b
            /* renamed from: e */
            public final void mo31e() {
                AbstractC3685a abstractC3685a = this.f126887a;
                abstractC3685a.m9493L(abstractC3685a.f7152s.m49p() == 1.0f);
            }
        });
        m9493L(this.f7152s.mo24h().floatValue() == 1.0f);
        m9498i(this.f7152s);
    }

    @Override // p1140z.InterfaceC41800e
    @CallSuper
    /* renamed from: a */
    public void mo9495a(RectF rectF, Matrix matrix, boolean z11) {
        this.f7142i.set(0.0f, 0.0f, 0.0f, 0.0f);
        m9507r();
        this.f7148o.set(matrix);
        if (z11) {
            List<AbstractC3685a> list = this.f7155v;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f7148o.preConcat(this.f7155v.get(size).f7157x.m79f());
                }
            } else {
                AbstractC3685a abstractC3685a = this.f7154u;
                if (abstractC3685a != null) {
                    this.f7148o.preConcat(abstractC3685a.f7157x.m79f());
                }
            }
        }
        this.f7148o.preConcat(this.f7157x.m79f());
    }

    @Override // p1140z.InterfaceC41800e
    /* renamed from: c */
    public void mo9496c(Canvas canvas, Matrix matrix, int i11) {
        Paint paint;
        C3665e.m9360a(this.f7147n);
        if (!this.f7158y || this.f7150q.m9478x()) {
            C3665e.m9361b(this.f7147n);
            return;
        }
        m9507r();
        C3665e.m9360a("Layer#parentMatrix");
        this.f7135b.reset();
        this.f7135b.set(matrix);
        for (int size = this.f7155v.size() - 1; size >= 0; size--) {
            this.f7135b.preConcat(this.f7155v.get(size).f7157x.m79f());
        }
        C3665e.m9361b("Layer#parentMatrix");
        int iIntValue = (int) ((((i11 / 255.0f) * (this.f7157x.m81h() == null ? 100 : this.f7157x.m81h().mo24h().intValue())) / 100.0f) * 255.0f);
        if (!m9482A() && !m9514z()) {
            this.f7135b.preConcat(this.f7157x.m79f());
            C3665e.m9360a("Layer#drawLayer");
            mo9509t(canvas, this.f7135b, iIntValue);
            C3665e.m9361b("Layer#drawLayer");
            m9486E(C3665e.m9361b(this.f7147n));
            return;
        }
        C3665e.m9360a("Layer#computeBounds");
        mo9495a(this.f7142i, this.f7135b, false);
        m9484C(this.f7142i, matrix);
        this.f7135b.preConcat(this.f7157x.m79f());
        m9483B(this.f7142i, this.f7135b);
        this.f7143j.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        canvas.getMatrix(this.f7136c);
        if (!this.f7136c.isIdentity()) {
            Matrix matrix2 = this.f7136c;
            matrix2.invert(matrix2);
            this.f7136c.mapRect(this.f7143j);
        }
        if (!this.f7142i.intersect(this.f7143j)) {
            this.f7142i.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
        C3665e.m9361b("Layer#computeBounds");
        if (this.f7142i.width() >= 1.0f && this.f7142i.height() >= 1.0f) {
            C3665e.m9360a("Layer#saveLayer");
            this.f7137d.setAlpha(255);
            C33739j.m136681n(canvas, this.f7142i, this.f7137d);
            C3665e.m9361b("Layer#saveLayer");
            m9508s(canvas);
            C3665e.m9360a("Layer#drawLayer");
            mo9509t(canvas, this.f7135b, iIntValue);
            C3665e.m9361b("Layer#drawLayer");
            if (m9514z()) {
                m9504o(canvas, this.f7135b);
            }
            if (m9482A()) {
                C3665e.m9360a("Layer#drawMatte");
                C3665e.m9360a("Layer#saveLayer");
                C33739j.m136682o(canvas, this.f7142i, this.f7140g, 19);
                C3665e.m9361b("Layer#saveLayer");
                m9508s(canvas);
                this.f7153t.mo9496c(canvas, matrix, iIntValue);
                C3665e.m9360a("Layer#restoreLayer");
                canvas.restore();
                C3665e.m9361b("Layer#restoreLayer");
                C3665e.m9361b("Layer#drawMatte");
            }
            C3665e.m9360a("Layer#restoreLayer");
            canvas.restore();
            C3665e.m9361b("Layer#restoreLayer");
        }
        if (this.f7159z && (paint = this.f7131A) != null) {
            paint.setStyle(Paint.Style.STROKE);
            this.f7131A.setColor(-251901);
            this.f7131A.setStrokeWidth(4.0f);
            canvas.drawRect(this.f7142i, this.f7131A);
            this.f7131A.setStyle(Paint.Style.FILL);
            this.f7131A.setColor(1357638635);
            canvas.drawRect(this.f7142i, this.f7131A);
        }
        m9486E(C3665e.m9361b(this.f7147n));
    }

    @Override // p054c0.InterfaceC3044e
    @CallSuper
    /* renamed from: d */
    public <T> void mo4852d(T t11, @Nullable C35007j<T> c35007j) {
        this.f7157x.m76c(t11, c35007j);
    }

    @Override // p054c0.InterfaceC3044e
    /* renamed from: g */
    public void mo4853g(C3043d c3043d, int i11, List<C3043d> list, C3043d c3043d2) {
        AbstractC3685a abstractC3685a = this.f7153t;
        if (abstractC3685a != null) {
            C3043d c3043dM4842a = c3043d2.m4842a(abstractC3685a.getName());
            if (c3043d.m4844c(this.f7153t.getName(), i11)) {
                list.add(c3043dM4842a.m4851j(this.f7153t));
            }
            if (c3043d.m4850i(getName(), i11)) {
                this.f7153t.mo9488G(c3043d, c3043d.m4846e(this.f7153t.getName(), i11) + i11, list, c3043dM4842a);
            }
        }
        if (c3043d.m4849h(getName(), i11)) {
            if (!"__container".equals(getName())) {
                c3043d2 = c3043d2.m4842a(getName());
                if (c3043d.m4844c(getName(), i11)) {
                    list.add(c3043d2.m4851j(this));
                }
            }
            if (c3043d.m4850i(getName(), i11)) {
                mo9488G(c3043d, i11 + c3043d.m4846e(getName(), i11), list, c3043d2);
            }
        }
    }

    @Override // p1140z.InterfaceC41798c
    public String getName() {
        return this.f7150q.m9463i();
    }

    /* renamed from: i */
    public void m9498i(@Nullable AbstractC0000a<?, ?> abstractC0000a) {
        if (abstractC0000a == null) {
            return;
        }
        this.f7156w.add(abstractC0000a);
    }

    /* renamed from: k */
    public final void m9500k(Canvas canvas, Matrix matrix, AbstractC0000a<C32678i, Path> abstractC0000a, AbstractC0000a<Integer, Integer> abstractC0000a2) {
        C33739j.m136681n(canvas, this.f7142i, this.f7138e);
        this.f7134a.set(abstractC0000a.mo24h());
        this.f7134a.transform(matrix);
        this.f7137d.setAlpha((int) (abstractC0000a2.mo24h().intValue() * 2.55f));
        canvas.drawPath(this.f7134a, this.f7137d);
        canvas.restore();
    }

    /* renamed from: l */
    public final void m9501l(Canvas canvas, Matrix matrix, AbstractC0000a<C32678i, Path> abstractC0000a, AbstractC0000a<Integer, Integer> abstractC0000a2) {
        C33739j.m136681n(canvas, this.f7142i, this.f7137d);
        canvas.drawRect(this.f7142i, this.f7137d);
        this.f7134a.set(abstractC0000a.mo24h());
        this.f7134a.transform(matrix);
        this.f7137d.setAlpha((int) (abstractC0000a2.mo24h().intValue() * 2.55f));
        canvas.drawPath(this.f7134a, this.f7139f);
        canvas.restore();
    }

    /* renamed from: m */
    public final void m9502m(Canvas canvas, Matrix matrix, AbstractC0000a<C32678i, Path> abstractC0000a, AbstractC0000a<Integer, Integer> abstractC0000a2) {
        C33739j.m136681n(canvas, this.f7142i, this.f7138e);
        canvas.drawRect(this.f7142i, this.f7137d);
        this.f7139f.setAlpha((int) (abstractC0000a2.mo24h().intValue() * 2.55f));
        this.f7134a.set(abstractC0000a.mo24h());
        this.f7134a.transform(matrix);
        canvas.drawPath(this.f7134a, this.f7139f);
        canvas.restore();
    }

    /* renamed from: n */
    public final void m9503n(Canvas canvas, Matrix matrix, AbstractC0000a<C32678i, Path> abstractC0000a, AbstractC0000a<Integer, Integer> abstractC0000a2) {
        C33739j.m136681n(canvas, this.f7142i, this.f7139f);
        canvas.drawRect(this.f7142i, this.f7137d);
        this.f7139f.setAlpha((int) (abstractC0000a2.mo24h().intValue() * 2.55f));
        this.f7134a.set(abstractC0000a.mo24h());
        this.f7134a.transform(matrix);
        canvas.drawPath(this.f7134a, this.f7139f);
        canvas.restore();
    }

    /* renamed from: o */
    public final void m9504o(Canvas canvas, Matrix matrix) {
        C3665e.m9360a("Layer#saveLayer");
        C33739j.m136682o(canvas, this.f7142i, this.f7138e, 19);
        if (Build.VERSION.SDK_INT < 28) {
            m9508s(canvas);
        }
        C3665e.m9361b("Layer#saveLayer");
        for (int i11 = 0; i11 < this.f7151r.m57b().size(); i11++) {
            Mask mask = this.f7151r.m57b().get(i11);
            AbstractC0000a<C32678i, Path> abstractC0000a = this.f7151r.m56a().get(i11);
            AbstractC0000a<Integer, Integer> abstractC0000a2 = this.f7151r.m58c().get(i11);
            int i12 = a.f7161b[mask.m9407a().ordinal()];
            if (i12 != 1) {
                if (i12 == 2) {
                    if (i11 == 0) {
                        this.f7137d.setColor(-16777216);
                        this.f7137d.setAlpha(255);
                        canvas.drawRect(this.f7142i, this.f7137d);
                    }
                    if (mask.m9410d()) {
                        m9503n(canvas, matrix, abstractC0000a, abstractC0000a2);
                    } else {
                        m9505p(canvas, matrix, abstractC0000a);
                    }
                } else if (i12 != 3) {
                    if (i12 == 4) {
                        if (mask.m9410d()) {
                            m9501l(canvas, matrix, abstractC0000a, abstractC0000a2);
                        } else {
                            m9499j(canvas, matrix, abstractC0000a, abstractC0000a2);
                        }
                    }
                } else if (mask.m9410d()) {
                    m9502m(canvas, matrix, abstractC0000a, abstractC0000a2);
                } else {
                    m9500k(canvas, matrix, abstractC0000a, abstractC0000a2);
                }
            } else if (m9506q()) {
                this.f7137d.setAlpha(255);
                canvas.drawRect(this.f7142i, this.f7137d);
            }
        }
        C3665e.m9360a("Layer#restoreLayer");
        canvas.restore();
        C3665e.m9361b("Layer#restoreLayer");
    }

    /* renamed from: q */
    public final boolean m9506q() {
        if (this.f7151r.m56a().isEmpty()) {
            return false;
        }
        for (int i11 = 0; i11 < this.f7151r.m57b().size(); i11++) {
            if (this.f7151r.m57b().get(i11).m9407a() != Mask.MaskMode.MASK_MODE_NONE) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: r */
    public final void m9507r() {
        if (this.f7155v != null) {
            return;
        }
        if (this.f7154u == null) {
            this.f7155v = Collections.EMPTY_LIST;
            return;
        }
        this.f7155v = new ArrayList();
        for (AbstractC3685a abstractC3685a = this.f7154u; abstractC3685a != null; abstractC3685a = abstractC3685a.f7154u) {
            this.f7155v.add(abstractC3685a);
        }
    }

    /* renamed from: s */
    public final void m9508s(Canvas canvas) {
        C3665e.m9360a("Layer#clearLayer");
        RectF rectF = this.f7142i;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.f7141h);
        C3665e.m9361b("Layer#clearLayer");
    }

    @Nullable
    /* renamed from: v */
    public C32670a mo9510v() {
        return this.f7150q.m9455a();
    }

    /* renamed from: w */
    public BlurMaskFilter m9511w(float f11) {
        if (this.f7132B == f11) {
            return this.f7133C;
        }
        BlurMaskFilter blurMaskFilter = new BlurMaskFilter(f11 / 2.0f, BlurMaskFilter.Blur.NORMAL);
        this.f7133C = blurMaskFilter;
        this.f7132B = f11;
        return blurMaskFilter;
    }

    @Nullable
    /* renamed from: x */
    public C33478j mo9512x() {
        return this.f7150q.m9457c();
    }

    /* renamed from: y */
    public Layer m9513y() {
        return this.f7150q;
    }

    /* renamed from: z */
    public boolean m9514z() {
        C0007h c0007h = this.f7151r;
        return (c0007h == null || c0007h.m56a().isEmpty()) ? false : true;
    }

    public AbstractC3685a(LottieDrawable lottieDrawable, Layer layer) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.f7138e = new C41500a(1, mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.f7139f = new C41500a(1, mode2);
        C41500a c41500a = new C41500a(1);
        this.f7140g = c41500a;
        this.f7141h = new C41500a(PorterDuff.Mode.CLEAR);
        this.f7142i = new RectF();
        this.f7143j = new RectF();
        this.f7144k = new RectF();
        this.f7145l = new RectF();
        this.f7146m = new RectF();
        this.f7148o = new Matrix();
        this.f7156w = new ArrayList();
        this.f7158y = true;
        this.f7132B = 0.0f;
        this.f7149p = lottieDrawable;
        this.f7150q = layer;
        this.f7147n = layer.m9463i() + "#draw";
        if (layer.m9462h() == Layer.MatteType.INVERT) {
            c41500a.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            c41500a.setXfermode(new PorterDuffXfermode(mode));
        }
        C0015p c0015pM131789b = layer.m9477w().m131789b();
        this.f7157x = c0015pM131789b;
        c0015pM131789b.m75b(this);
        if (layer.m9461g() != null && !layer.m9461g().isEmpty()) {
            C0007h c0007h = new C0007h(layer.m9461g());
            this.f7151r = c0007h;
            Iterator<AbstractC0000a<C32678i, Path>> it = c0007h.m56a().iterator();
            while (it.hasNext()) {
                it.next().m17a(this);
            }
            for (AbstractC0000a<Integer, Integer> abstractC0000a : this.f7151r.m58c()) {
                m9498i(abstractC0000a);
                abstractC0000a.m17a(this);
            }
        }
        m9494M();
    }

    /* renamed from: C */
    public final void m9484C(RectF rectF, Matrix matrix) {
        if (m9482A() && this.f7150q.m9462h() != Layer.MatteType.INVERT) {
            this.f7145l.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.f7153t.mo9495a(this.f7145l, matrix, true);
            if (!rectF.intersect(this.f7145l)) {
                rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
            }
        }
    }

    @Override // p001a0.AbstractC0000a.b
    /* renamed from: e */
    public void mo31e() {
        m9485D();
    }

    /* renamed from: j */
    public final void m9499j(Canvas canvas, Matrix matrix, AbstractC0000a<C32678i, Path> abstractC0000a, AbstractC0000a<Integer, Integer> abstractC0000a2) {
        this.f7134a.set(abstractC0000a.mo24h());
        this.f7134a.transform(matrix);
        this.f7137d.setAlpha((int) (abstractC0000a2.mo24h().intValue() * 2.55f));
        canvas.drawPath(this.f7134a, this.f7137d);
    }

    /* renamed from: p */
    public final void m9505p(Canvas canvas, Matrix matrix, AbstractC0000a<C32678i, Path> abstractC0000a) {
        this.f7134a.set(abstractC0000a.mo24h());
        this.f7134a.transform(matrix);
        canvas.drawPath(this.f7134a, this.f7139f);
    }

    @Override // p1140z.InterfaceC41798c
    /* renamed from: f */
    public void mo9497f(List<InterfaceC41798c> list, List<InterfaceC41798c> list2) {
    }

    /* renamed from: G */
    public void mo9488G(C3043d c3043d, int i11, List<C3043d> list, C3043d c3043d2) {
    }
}
