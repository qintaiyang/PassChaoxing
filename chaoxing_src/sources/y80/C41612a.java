package y80;

import android.graphics.Canvas;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y80.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C41612a implements Cloneable {

    /* renamed from: a */
    public final C41612a f151061a;

    /* renamed from: b */
    public final Canvas f151062b;

    /* renamed from: c */
    public int f151063c = -1;

    /* renamed from: d */
    public double f151064d = 1.0d;

    /* renamed from: e */
    public double f151065e = 1.0d;

    /* renamed from: f */
    public float f151066f;

    /* renamed from: g */
    public float f151067g;

    /* renamed from: b */
    public static C41612a m168501b(Canvas canvas) {
        return new C41612a(null, canvas);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C41612a clone() {
        C41612a c41612a = new C41612a(this, this.f151062b);
        c41612a.m168509k(this.f151064d, this.f151065e);
        c41612a.m168510l(this.f151066f, this.f151067g);
        c41612a.f151063c = this.f151062b.save();
        return c41612a;
    }

    /* renamed from: c */
    public Canvas m168503c() {
        return this.f151062b;
    }

    /* renamed from: d */
    public double m168504d() {
        return this.f151064d;
    }

    /* renamed from: e */
    public double m168505e() {
        return this.f151065e;
    }

    /* renamed from: f */
    public C41612a m168506f() {
        int i11 = this.f151063c;
        if (i11 != -1) {
            this.f151062b.restoreToCount(i11);
            this.f151063c = -1;
        }
        C41612a c41612a = this.f151061a;
        if (c41612a != null) {
            return c41612a;
        }
        throw new IllegalStateException("Cannot restore root transform instance");
    }

    /* renamed from: g */
    public C41612a m168507g() {
        C41612a c41612a = new C41612a(this, this.f151062b);
        c41612a.m168509k(this.f151064d, this.f151065e);
        c41612a.m168510l(this.f151066f, this.f151067g);
        c41612a.f151063c = this.f151062b.save();
        return c41612a;
    }

    /* renamed from: k */
    public void m168509k(double d11, double d12) {
        this.f151064d = d11;
        this.f151065e = d12;
    }

    /* renamed from: l */
    public void m168510l(float f11, float f12) {
        this.f151066f = f11;
        this.f151067g = f12;
    }

    /* renamed from: m */
    public void m168511m(float f11, float f12) {
        this.f151062b.translate(f11, f12);
        m168510l(f11, f12);
    }

    /* renamed from: n */
    public float m168512n() {
        return this.f151066f;
    }

    /* renamed from: o */
    public float m168513o() {
        return this.f151067g;
    }

    public C41612a(@Nullable C41612a c41612a, @NonNull Canvas canvas) {
        this.f151061a = c41612a;
        this.f151062b = canvas;
    }

    /* renamed from: j */
    public void m168508j(double d11, double d12) {
        m168509k(d11, d12);
        this.f151062b.scale((float) d11, (float) d12);
    }
}
