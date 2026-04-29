package p1032vz;

import android.graphics.Camera;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: vz.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C40845a extends Animation {

    /* renamed from: q */
    public static final boolean f148648q;

    /* renamed from: r */
    public static final WeakHashMap<View, C40845a> f148649r;

    /* renamed from: a */
    public final WeakReference<View> f148650a;

    /* renamed from: c */
    public boolean f148652c;

    /* renamed from: e */
    public float f148654e;

    /* renamed from: f */
    public float f148655f;

    /* renamed from: g */
    public float f148656g;

    /* renamed from: h */
    public float f148657h;

    /* renamed from: i */
    public float f148658i;

    /* renamed from: l */
    public float f148661l;

    /* renamed from: m */
    public float f148662m;

    /* renamed from: b */
    public final Camera f148651b = new Camera();

    /* renamed from: d */
    public float f148653d = 1.0f;

    /* renamed from: j */
    public float f148659j = 1.0f;

    /* renamed from: k */
    public float f148660k = 1.0f;

    /* renamed from: n */
    public final RectF f148663n = new RectF();

    /* renamed from: o */
    public final RectF f148664o = new RectF();

    /* renamed from: p */
    public final Matrix f148665p = new Matrix();

    static {
        f148648q = Integer.valueOf(Build.VERSION.SDK).intValue() < 11;
        f148649r = new WeakHashMap<>();
    }

    /* renamed from: I */
    public static C40845a m165855I(View view) {
        WeakHashMap<View, C40845a> weakHashMap = f148649r;
        C40845a c40845a = weakHashMap.get(view);
        if (c40845a != null && c40845a == view.getAnimation()) {
            return c40845a;
        }
        C40845a c40845a2 = new C40845a(view);
        weakHashMap.put(view, c40845a2);
        return c40845a2;
    }

    /* renamed from: A */
    public void m165856A(float f11) {
        if (this.f148660k != f11) {
            m165880s();
            this.f148660k = f11;
            m165879r();
        }
    }

    /* renamed from: B */
    public void m165857B(int i11) {
        View view = this.f148650a.get();
        if (view != null) {
            view.scrollTo(i11, view.getScrollY());
        }
    }

    /* renamed from: C */
    public void m165858C(int i11) {
        View view = this.f148650a.get();
        if (view != null) {
            view.scrollTo(view.getScrollX(), i11);
        }
    }

    /* renamed from: D */
    public void m165859D(float f11) {
        if (this.f148661l != f11) {
            m165880s();
            this.f148661l = f11;
            m165879r();
        }
    }

    /* renamed from: E */
    public void m165860E(float f11) {
        if (this.f148662m != f11) {
            m165880s();
            this.f148662m = f11;
            m165879r();
        }
    }

    /* renamed from: F */
    public void m165861F(float f11) {
        if (this.f148650a.get() != null) {
            m165859D(f11 - r0.getLeft());
        }
    }

    /* renamed from: G */
    public void m165862G(float f11) {
        if (this.f148650a.get() != null) {
            m165860E(f11 - r0.getTop());
        }
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f11, Transformation transformation) {
        View view = this.f148650a.get();
        if (view != null) {
            transformation.setAlpha(this.f148653d);
            m165863H(transformation.getMatrix(), view);
        }
    }

    /* renamed from: b */
    public float m165865b() {
        return this.f148653d;
    }

    /* renamed from: c */
    public float m165866c() {
        return this.f148654e;
    }

    /* renamed from: d */
    public float m165867d() {
        return this.f148655f;
    }

    /* renamed from: e */
    public float m165868e() {
        return this.f148658i;
    }

    /* renamed from: f */
    public float m165869f() {
        return this.f148656g;
    }

    /* renamed from: g */
    public float m165870g() {
        return this.f148657h;
    }

    /* renamed from: j */
    public float m165871j() {
        return this.f148659j;
    }

    /* renamed from: k */
    public float m165872k() {
        return this.f148660k;
    }

    /* renamed from: l */
    public int m165873l() {
        View view = this.f148650a.get();
        if (view == null) {
            return 0;
        }
        return view.getScrollX();
    }

    /* renamed from: m */
    public int m165874m() {
        View view = this.f148650a.get();
        if (view == null) {
            return 0;
        }
        return view.getScrollY();
    }

    /* renamed from: n */
    public float m165875n() {
        return this.f148661l;
    }

    /* renamed from: o */
    public float m165876o() {
        return this.f148662m;
    }

    /* renamed from: p */
    public float m165877p() {
        if (this.f148650a.get() == null) {
            return 0.0f;
        }
        return r0.getLeft() + this.f148661l;
    }

    /* renamed from: q */
    public float m165878q() {
        if (this.f148650a.get() == null) {
            return 0.0f;
        }
        return r0.getTop() + this.f148662m;
    }

    /* renamed from: r */
    public final void m165879r() {
        View view = this.f148650a.get();
        if (view == null || view.getParent() == null) {
            return;
        }
        RectF rectF = this.f148664o;
        m165864a(rectF, view);
        rectF.union(this.f148663n);
        ((View) view.getParent()).invalidate((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    /* renamed from: s */
    public final void m165880s() {
        View view = this.f148650a.get();
        if (view != null) {
            m165864a(this.f148663n, view);
        }
    }

    /* renamed from: t */
    public void m165881t(float f11) {
        if (this.f148653d != f11) {
            this.f148653d = f11;
            View view = this.f148650a.get();
            if (view != null) {
                view.invalidate();
            }
        }
    }

    /* renamed from: u */
    public void m165882u(float f11) {
        if (this.f148652c && this.f148654e == f11) {
            return;
        }
        m165880s();
        this.f148652c = true;
        this.f148654e = f11;
        m165879r();
    }

    /* renamed from: v */
    public void m165883v(float f11) {
        if (this.f148652c && this.f148655f == f11) {
            return;
        }
        m165880s();
        this.f148652c = true;
        this.f148655f = f11;
        m165879r();
    }

    /* renamed from: w */
    public void m165884w(float f11) {
        if (this.f148658i != f11) {
            m165880s();
            this.f148658i = f11;
            m165879r();
        }
    }

    /* renamed from: x */
    public void m165885x(float f11) {
        if (this.f148656g != f11) {
            m165880s();
            this.f148656g = f11;
            m165879r();
        }
    }

    /* renamed from: y */
    public void m165886y(float f11) {
        if (this.f148657h != f11) {
            m165880s();
            this.f148657h = f11;
            m165879r();
        }
    }

    /* renamed from: z */
    public void m165887z(float f11) {
        if (this.f148659j != f11) {
            m165880s();
            this.f148659j = f11;
            m165879r();
        }
    }

    public C40845a(View view) {
        setDuration(0L);
        setFillAfter(true);
        view.setAnimation(this);
        this.f148650a = new WeakReference<>(view);
    }

    /* renamed from: H */
    public final void m165863H(Matrix matrix, View view) {
        float f11;
        float f12;
        float width = view.getWidth();
        float height = view.getHeight();
        boolean z11 = this.f148652c;
        if (z11) {
            f11 = this.f148654e;
        } else {
            f11 = width / 2.0f;
        }
        if (z11) {
            f12 = this.f148655f;
        } else {
            f12 = height / 2.0f;
        }
        float f13 = this.f148656g;
        float f14 = this.f148657h;
        float f15 = this.f148658i;
        if (f13 != 0.0f || f14 != 0.0f || f15 != 0.0f) {
            Camera camera = this.f148651b;
            camera.save();
            camera.rotateX(f13);
            camera.rotateY(f14);
            camera.rotateZ(-f15);
            camera.getMatrix(matrix);
            camera.restore();
            matrix.preTranslate(-f11, -f12);
            matrix.postTranslate(f11, f12);
        }
        float f16 = this.f148659j;
        float f17 = this.f148660k;
        if (f16 != 1.0f || f17 != 1.0f) {
            matrix.postScale(f16, f17);
            matrix.postTranslate((-(f11 / width)) * ((f16 * width) - width), (-(f12 / height)) * ((f17 * height) - height));
        }
        matrix.postTranslate(this.f148661l, this.f148662m);
    }

    /* renamed from: a */
    public final void m165864a(RectF rectF, View view) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        Matrix matrix = this.f148665p;
        matrix.reset();
        m165863H(matrix, view);
        this.f148665p.mapRect(rectF);
        rectF.offset(view.getLeft(), view.getTop());
        float f11 = rectF.right;
        float f12 = rectF.left;
        if (f11 < f12) {
            rectF.right = f12;
            rectF.left = f11;
        }
        float f13 = rectF.bottom;
        float f14 = rectF.top;
        if (f13 < f14) {
            rectF.top = f13;
            rectF.bottom = f14;
        }
    }
}
