package p1079xa;

import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xa.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class AbstractC41344a {

    /* renamed from: a */
    public Interpolator f150251a;

    /* renamed from: b */
    public a f150252b;

    /* renamed from: f */
    public long f150256f;

    /* renamed from: c */
    public boolean f150253c = false;

    /* renamed from: d */
    public boolean f150254d = true;

    /* renamed from: e */
    public long f150255e = -1;

    /* renamed from: g */
    public long f150257g = 600;

    /* renamed from: h */
    public boolean f150258h = false;

    /* renamed from: i */
    public boolean f150259i = false;

    /* renamed from: j */
    public boolean f150260j = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xa.a$a */
    public interface a {
        /* renamed from: a */
        void mo24888a(AbstractC41344a animation);

        /* renamed from: b */
        void mo24889b(AbstractC41344a animation);
    }

    /* renamed from: p */
    public void mo167366p() {
        this.f150254d = true;
        this.f150253c = false;
    }

    /* renamed from: b */
    public void m167352b() {
        if (this.f150259i && !this.f150258h) {
            a aVar = this.f150252b;
            if (aVar != null) {
                aVar.mo24888a(this);
            }
            this.f150258h = true;
        }
        this.f150255e = Long.MIN_VALUE;
        this.f150254d = false;
    }

    /* renamed from: c */
    public void m167353c() {
        if (!this.f150259i || this.f150258h) {
            return;
        }
        this.f150258h = true;
        a aVar = this.f150252b;
        if (aVar != null) {
            aVar.mo24888a(this);
        }
    }

    /* renamed from: d */
    public void m167354d(float normalizedTime, C41349f target) {
        float fMax = Math.max(Math.min(normalizedTime, 1.0f), 0.0f);
        if (this.f150260j) {
            fMax = 1.0f - fMax;
        }
        if (fMax < 0.0f || fMax > 1.0f) {
            return;
        }
        mo24915a(this.f150251a.getInterpolation(fMax), target);
    }

    /* renamed from: e */
    public void m167355e() {
        if (this.f150251a == null) {
            this.f150251a = new AccelerateDecelerateInterpolator();
        }
    }

    /* renamed from: f */
    public a m167356f() {
        return this.f150252b;
    }

    /* renamed from: g */
    public long mo167357g() {
        return this.f150257g;
    }

    /* renamed from: h */
    public Interpolator m167358h() {
        return this.f150251a;
    }

    /* renamed from: i */
    public long m167359i() {
        return this.f150256f;
    }

    /* renamed from: j */
    public long mo167360j() {
        return this.f150255e;
    }

    /* renamed from: k */
    public boolean mo167361k(long currentTime, C41349f target) {
        if (!this.f150254d) {
            return false;
        }
        if (this.f150255e == -1) {
            this.f150255e = currentTime;
        }
        long jM167359i = m167359i();
        long j11 = this.f150257g;
        float f11 = j11 != 0 ? (currentTime - (this.f150255e + jM167359i)) / j11 : currentTime < this.f150255e ? 0.0f : 1.0f;
        boolean z11 = f11 >= 1.0f;
        this.f150254d = !z11;
        float fMax = Math.max(Math.min(f11, 1.0f), 0.0f);
        if (this.f150260j) {
            fMax = 1.0f - fMax;
        }
        if (fMax >= 0.0f && fMax <= 1.0f) {
            float interpolation = this.f150251a.getInterpolation(fMax);
            if (!this.f150259i) {
                a aVar = this.f150252b;
                if (aVar != null) {
                    aVar.mo24889b(this);
                }
                mo24915a(interpolation, target);
                this.f150259i = true;
            } else if (fMax > 0.0f) {
                mo24915a(interpolation, target);
            }
        }
        if (z11 && !this.f150258h) {
            this.f150258h = true;
            a aVar2 = this.f150252b;
            if (aVar2 != null) {
                aVar2.mo24888a(this);
            }
        }
        return this.f150254d;
    }

    /* renamed from: l */
    public boolean m167362l() {
        return this.f150258h;
    }

    /* renamed from: m */
    public boolean m167363m() {
        return this.f150259i;
    }

    /* renamed from: o */
    public boolean m167365o() {
        return this.f150253c;
    }

    /* renamed from: q */
    public void m167367q(a listener) {
        this.f150252b = listener;
    }

    /* renamed from: r */
    public void mo167368r(long durationMillis) {
        if (durationMillis < 0) {
            throw new IllegalArgumentException("Animation duration cannot be negative");
        }
        this.f150257g = durationMillis;
    }

    /* renamed from: s */
    public void m167369s(Interpolator mInterpolator) {
        this.f150251a = mInterpolator;
    }

    /* renamed from: t */
    public void m167370t(boolean s11) {
        this.f150260j = s11;
    }

    /* renamed from: u */
    public void mo167371u(long startOffset) {
        this.f150256f = startOffset;
    }

    /* renamed from: v */
    public void mo167372v(long startTimeMillis) {
        this.f150255e = startTimeMillis;
        this.f150258h = false;
        this.f150259i = false;
        this.f150254d = true;
    }

    /* renamed from: w */
    public void m167373w() {
        mo167372v(-1L);
    }

    public AbstractC41344a() {
        m167355e();
    }

    /* renamed from: n */
    public void mo167364n(C41349f target) {
        mo167366p();
        this.f150253c = true;
    }

    /* renamed from: x */
    public void m167374x() {
        mo167372v(AnimationUtils.currentAnimationTimeMillis());
    }

    /* renamed from: a */
    public void mo24915a(float interpolatedTime, C41349f target) {
    }
}
