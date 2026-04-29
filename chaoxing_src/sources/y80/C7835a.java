package y80;

import android.graphics.Canvas;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y80.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7835a implements Cloneable {

    /* renamed from: a */
    public final C7835a f24305a;

    /* renamed from: b */
    public final Canvas f24306b;

    /* renamed from: c */
    public int f24307c = -1;

    /* renamed from: d */
    public double f24308d = 1.0d;

    /* renamed from: e */
    public double f24309e = 1.0d;

    /* renamed from: f */
    public float f24310f;

    /* renamed from: g */
    public float f24311g;

    /* renamed from: b */
    public static C7835a m25866b(Canvas canvas) {
        return new C7835a(null, canvas);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C7835a clone() {
        C7835a c7835a = new C7835a(this, this.f24306b);
        c7835a.m25874k(this.f24308d, this.f24309e);
        c7835a.m25875l(this.f24310f, this.f24311g);
        c7835a.f24307c = this.f24306b.save();
        return c7835a;
    }

    /* renamed from: c */
    public Canvas m25868c() {
        return this.f24306b;
    }

    /* renamed from: d */
    public double m25869d() {
        return this.f24308d;
    }

    /* renamed from: e */
    public double m25870e() {
        return this.f24309e;
    }

    /* renamed from: f */
    public C7835a m25871f() {
        int i9 = this.f24307c;
        if (i9 != -1) {
            this.f24306b.restoreToCount(i9);
            this.f24307c = -1;
        }
        C7835a c7835a = this.f24305a;
        if (c7835a != null) {
            return c7835a;
        }
        throw new IllegalStateException("Cannot restore root transform instance");
    }

    /* renamed from: g */
    public C7835a m25872g() {
        C7835a c7835a = new C7835a(this, this.f24306b);
        c7835a.m25874k(this.f24308d, this.f24309e);
        c7835a.m25875l(this.f24310f, this.f24311g);
        c7835a.f24307c = this.f24306b.save();
        return c7835a;
    }

    /* renamed from: k */
    public void m25874k(double d10, double d11) {
        this.f24308d = d10;
        this.f24309e = d11;
    }

    /* renamed from: l */
    public void m25875l(float f10, float f11) {
        this.f24310f = f10;
        this.f24311g = f11;
    }

    /* renamed from: m */
    public void m25876m(float f10, float f11) {
        this.f24306b.translate(f10, f11);
        m25875l(f10, f11);
    }

    /* renamed from: n */
    public float m25877n() {
        return this.f24310f;
    }

    /* renamed from: o */
    public float m25878o() {
        return this.f24311g;
    }

    public C7835a(@Nullable C7835a c7835a, @NonNull Canvas canvas) {
        this.f24305a = c7835a;
        this.f24306b = canvas;
    }

    /* renamed from: j */
    public void m25873j(double d10, double d11) {
        m25874k(d10, d11);
        this.f24306b.scale((float) d10, (float) d11);
    }
}
