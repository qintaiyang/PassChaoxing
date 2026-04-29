package p669j0;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import com.airbnb.lottie.C3677k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j0.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C34998a<T> {

    /* renamed from: q */
    public static final float f132431q = -3987645.8f;

    /* renamed from: r */
    public static final int f132432r = 784923401;

    /* renamed from: a */
    @Nullable
    public final C3677k f132433a;

    /* renamed from: b */
    @Nullable
    public final T f132434b;

    /* renamed from: c */
    @Nullable
    public T f132435c;

    /* renamed from: d */
    @Nullable
    public final Interpolator f132436d;

    /* renamed from: e */
    @Nullable
    public final Interpolator f132437e;

    /* renamed from: f */
    @Nullable
    public final Interpolator f132438f;

    /* renamed from: g */
    public final float f132439g;

    /* renamed from: h */
    @Nullable
    public Float f132440h;

    /* renamed from: i */
    public float f132441i;

    /* renamed from: j */
    public float f132442j;

    /* renamed from: k */
    public int f132443k;

    /* renamed from: l */
    public int f132444l;

    /* renamed from: m */
    public float f132445m;

    /* renamed from: n */
    public float f132446n;

    /* renamed from: o */
    public PointF f132447o;

    /* renamed from: p */
    public PointF f132448p;

    public C34998a(C3677k c3677k, @Nullable T t11, @Nullable T t12, @Nullable Interpolator interpolator, float f11, @Nullable Float f12) {
        this.f132441i = -3987645.8f;
        this.f132442j = -3987645.8f;
        this.f132443k = f132432r;
        this.f132444l = f132432r;
        this.f132445m = Float.MIN_VALUE;
        this.f132446n = Float.MIN_VALUE;
        this.f132447o = null;
        this.f132448p = null;
        this.f132433a = c3677k;
        this.f132434b = t11;
        this.f132435c = t12;
        this.f132436d = interpolator;
        this.f132437e = null;
        this.f132438f = null;
        this.f132439g = f11;
        this.f132440h = f12;
    }

    /* renamed from: b */
    public float m138991b() {
        if (this.f132433a == null) {
            return 1.0f;
        }
        if (this.f132446n == Float.MIN_VALUE) {
            if (this.f132440h == null) {
                this.f132446n = 1.0f;
            } else {
                this.f132446n = m138994e() + ((this.f132440h.floatValue() - this.f132439g) / this.f132433a.m9372e());
            }
        }
        return this.f132446n;
    }

    /* renamed from: c */
    public float m138992c() {
        if (this.f132442j == -3987645.8f) {
            this.f132442j = ((Float) this.f132435c).floatValue();
        }
        return this.f132442j;
    }

    /* renamed from: d */
    public int m138993d() {
        if (this.f132444l == 784923401) {
            this.f132444l = ((Integer) this.f132435c).intValue();
        }
        return this.f132444l;
    }

    /* renamed from: e */
    public float m138994e() {
        C3677k c3677k = this.f132433a;
        if (c3677k == null) {
            return 0.0f;
        }
        if (this.f132445m == Float.MIN_VALUE) {
            this.f132445m = (this.f132439g - c3677k.m9385r()) / this.f132433a.m9372e();
        }
        return this.f132445m;
    }

    /* renamed from: f */
    public float m138995f() {
        if (this.f132441i == -3987645.8f) {
            this.f132441i = ((Float) this.f132434b).floatValue();
        }
        return this.f132441i;
    }

    /* renamed from: g */
    public int m138996g() {
        if (this.f132443k == 784923401) {
            this.f132443k = ((Integer) this.f132434b).intValue();
        }
        return this.f132443k;
    }

    /* renamed from: h */
    public boolean m138997h() {
        return this.f132436d == null && this.f132437e == null && this.f132438f == null;
    }

    public String toString() {
        return "Keyframe{startValue=" + this.f132434b + ", endValue=" + this.f132435c + ", startFrame=" + this.f132439g + ", endFrame=" + this.f132440h + ", interpolator=" + this.f132436d + '}';
    }

    /* renamed from: a */
    public boolean m138990a(@FloatRange(from = 0.0d, m969to = 1.0d) float f11) {
        if (f11 >= m138994e() && f11 < m138991b()) {
            return true;
        }
        return false;
    }

    public C34998a(C3677k c3677k, @Nullable T t11, @Nullable T t12, @Nullable Interpolator interpolator, @Nullable Interpolator interpolator2, float f11, @Nullable Float f12) {
        this.f132441i = -3987645.8f;
        this.f132442j = -3987645.8f;
        this.f132443k = f132432r;
        this.f132444l = f132432r;
        this.f132445m = Float.MIN_VALUE;
        this.f132446n = Float.MIN_VALUE;
        this.f132447o = null;
        this.f132448p = null;
        this.f132433a = c3677k;
        this.f132434b = t11;
        this.f132435c = t12;
        this.f132436d = null;
        this.f132437e = interpolator;
        this.f132438f = interpolator2;
        this.f132439g = f11;
        this.f132440h = f12;
    }

    public C34998a(C3677k c3677k, @Nullable T t11, @Nullable T t12, @Nullable Interpolator interpolator, @Nullable Interpolator interpolator2, @Nullable Interpolator interpolator3, float f11, @Nullable Float f12) {
        this.f132441i = -3987645.8f;
        this.f132442j = -3987645.8f;
        this.f132443k = f132432r;
        this.f132444l = f132432r;
        this.f132445m = Float.MIN_VALUE;
        this.f132446n = Float.MIN_VALUE;
        this.f132447o = null;
        this.f132448p = null;
        this.f132433a = c3677k;
        this.f132434b = t11;
        this.f132435c = t12;
        this.f132436d = interpolator;
        this.f132437e = interpolator2;
        this.f132438f = interpolator3;
        this.f132439g = f11;
        this.f132440h = f12;
    }

    public C34998a(T t11) {
        this.f132441i = -3987645.8f;
        this.f132442j = -3987645.8f;
        this.f132443k = f132432r;
        this.f132444l = f132432r;
        this.f132445m = Float.MIN_VALUE;
        this.f132446n = Float.MIN_VALUE;
        this.f132447o = null;
        this.f132448p = null;
        this.f132433a = null;
        this.f132434b = t11;
        this.f132435c = t11;
        this.f132436d = null;
        this.f132437e = null;
        this.f132438f = null;
        this.f132439g = Float.MIN_VALUE;
        this.f132440h = Float.valueOf(Float.MAX_VALUE);
    }
}
