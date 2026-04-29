package p641i0;

import android.view.Choreographer;
import androidx.annotation.FloatRange;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.airbnb.lottie.C3665e;
import com.airbnb.lottie.C3677k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i0.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ChoreographerFrameCallbackC33736g extends AbstractC33732c implements Choreographer.FrameCallback {

    /* renamed from: j */
    @Nullable
    public C3677k f129088j;

    /* renamed from: c */
    public float f129081c = 1.0f;

    /* renamed from: d */
    public boolean f129082d = false;

    /* renamed from: e */
    public long f129083e = 0;

    /* renamed from: f */
    public float f129084f = 0.0f;

    /* renamed from: g */
    public int f129085g = 0;

    /* renamed from: h */
    public float f129086h = -2.1474836E9f;

    /* renamed from: i */
    public float f129087i = 2.1474836E9f;

    /* renamed from: k */
    @VisibleForTesting
    public boolean f129089k = false;

    /* renamed from: B */
    public void m136631B(int i11) {
        m136630A(i11, (int) this.f129087i);
    }

    /* renamed from: f */
    public void m136634f() {
        this.f129088j = null;
        this.f129086h = -2.1474836E9f;
        this.f129087i = 2.1474836E9f;
    }

    @MainThread
    /* renamed from: r */
    public void m136644r() {
        this.f129089k = true;
        m136619d(m136642p());
        m136651y((int) (m136642p() ? m136639m() : m136640n()));
        this.f129083e = 0L;
        this.f129085g = 0;
        m136645s();
    }

    @MainThread
    /* renamed from: t */
    public void m136646t() {
        m136647u(true);
    }

    @MainThread
    /* renamed from: v */
    public void m136648v() {
        this.f129089k = true;
        m136645s();
        this.f129083e = 0L;
        if (m136642p() && m136637k() == m136640n()) {
            this.f129084f = m136639m();
        } else {
            if (m136642p() || m136637k() != m136639m()) {
                return;
            }
            this.f129084f = m136640n();
        }
    }

    /* renamed from: A */
    public void m136630A(float f11, float f12) {
        if (f11 > f12) {
            throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f11), Float.valueOf(f12)));
        }
        C3677k c3677k = this.f129088j;
        float fM9385r = c3677k == null ? -3.4028235E38f : c3677k.m9385r();
        C3677k c3677k2 = this.f129088j;
        float fM9373f = c3677k2 == null ? Float.MAX_VALUE : c3677k2.m9373f();
        float fM136657c = C33738i.m136657c(f11, fM9385r, fM9373f);
        float fM136657c2 = C33738i.m136657c(f12, fM9385r, fM9373f);
        if (fM136657c == this.f129086h && fM136657c2 == this.f129087i) {
            return;
        }
        this.f129086h = fM136657c;
        this.f129087i = fM136657c2;
        m136651y((int) C33738i.m136657c(this.f129084f, fM136657c, fM136657c2));
    }

    /* renamed from: C */
    public void m136632C(float f11) {
        this.f129081c = f11;
    }

    /* renamed from: D */
    public final void m136633D() {
        if (this.f129088j == null) {
            return;
        }
        float f11 = this.f129084f;
        if (f11 < this.f129086h || f11 > this.f129087i) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.f129086h), Float.valueOf(this.f129087i), Float.valueOf(this.f129084f)));
        }
    }

    @Override // android.animation.ValueAnimator
    @FloatRange(from = 0.0d, m969to = 1.0d)
    public float getAnimatedFraction() {
        float fM136640n;
        float fM136639m;
        float fM136640n2;
        if (this.f129088j == null) {
            return 0.0f;
        }
        if (m136642p()) {
            fM136640n = m136639m() - this.f129084f;
            fM136639m = m136639m();
            fM136640n2 = m136640n();
        } else {
            fM136640n = this.f129084f - m136640n();
            fM136639m = m136639m();
            fM136640n2 = m136640n();
        }
        return fM136640n / (fM136639m - fM136640n2);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        C3677k c3677k = this.f129088j;
        if (c3677k == null) {
            return 0L;
        }
        return (long) c3677k.m9371d();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.f129089k;
    }

    @FloatRange(from = 0.0d, m969to = 1.0d)
    /* renamed from: j */
    public float m136636j() {
        C3677k c3677k = this.f129088j;
        if (c3677k == null) {
            return 0.0f;
        }
        return (this.f129084f - c3677k.m9385r()) / (this.f129088j.m9373f() - this.f129088j.m9385r());
    }

    /* renamed from: k */
    public float m136637k() {
        return this.f129084f;
    }

    /* renamed from: l */
    public final float m136638l() {
        C3677k c3677k = this.f129088j;
        if (c3677k == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / c3677k.m9376i()) / Math.abs(this.f129081c);
    }

    /* renamed from: m */
    public float m136639m() {
        C3677k c3677k = this.f129088j;
        if (c3677k == null) {
            return 0.0f;
        }
        float f11 = this.f129087i;
        return f11 == 2.1474836E9f ? c3677k.m9373f() : f11;
    }

    /* renamed from: n */
    public float m136640n() {
        C3677k c3677k = this.f129088j;
        if (c3677k == null) {
            return 0.0f;
        }
        float f11 = this.f129086h;
        return f11 == -2.1474836E9f ? c3677k.m9385r() : f11;
    }

    /* renamed from: o */
    public float m136641o() {
        return this.f129081c;
    }

    /* renamed from: x */
    public void m136650x(C3677k c3677k) {
        boolean z11 = this.f129088j == null;
        this.f129088j = c3677k;
        if (z11) {
            m136630A(Math.max(this.f129086h, c3677k.m9385r()), Math.min(this.f129087i, c3677k.m9373f()));
        } else {
            m136630A((int) c3677k.m9385r(), (int) c3677k.m9373f());
        }
        float f11 = this.f129084f;
        this.f129084f = 0.0f;
        m136651y((int) f11);
        m136620e();
    }

    /* renamed from: y */
    public void m136651y(float f11) {
        if (this.f129084f == f11) {
            return;
        }
        this.f129084f = C33738i.m136657c(f11, m136640n(), m136639m());
        this.f129083e = 0L;
        m136620e();
    }

    /* renamed from: z */
    public void m136652z(float f11) {
        m136630A(this.f129086h, f11);
    }

    @Override // p641i0.AbstractC33732c
    /* renamed from: a */
    public void mo136616a() {
        super.mo136616a();
        m136617b(m136642p());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    @MainThread
    public void cancel() {
        mo136616a();
        m136646t();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j11) {
        float fM136640n;
        float fM136639m;
        m136645s();
        if (this.f129088j != null && isRunning()) {
            C3665e.m9360a("LottieValueAnimator#doFrame");
            long j12 = this.f129083e;
            long j13 = 0;
            if (j12 != 0) {
                j13 = j11 - j12;
            }
            float fM136638l = j13 / m136638l();
            float f11 = this.f129084f;
            if (m136642p()) {
                fM136638l = -fM136638l;
            }
            float f12 = f11 + fM136638l;
            this.f129084f = f12;
            boolean zM136659e = C33738i.m136659e(f12, m136640n(), m136639m());
            this.f129084f = C33738i.m136657c(this.f129084f, m136640n(), m136639m());
            this.f129083e = j11;
            m136620e();
            if (!zM136659e) {
                if (getRepeatCount() != -1 && this.f129085g >= getRepeatCount()) {
                    if (this.f129081c < 0.0f) {
                        fM136639m = m136640n();
                    } else {
                        fM136639m = m136639m();
                    }
                    this.f129084f = fM136639m;
                    m136646t();
                    m136617b(m136642p());
                } else {
                    m136618c();
                    this.f129085g++;
                    if (getRepeatMode() == 2) {
                        this.f129082d = !this.f129082d;
                        m136649w();
                    } else {
                        if (m136642p()) {
                            fM136640n = m136639m();
                        } else {
                            fM136640n = m136640n();
                        }
                        this.f129084f = fM136640n;
                    }
                    this.f129083e = j11;
                }
            }
            m136633D();
            C3665e.m9361b("LottieValueAnimator#doFrame");
        }
    }

    @MainThread
    /* renamed from: g */
    public void m136635g() {
        m136646t();
        m136617b(m136642p());
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(m136636j());
    }

    /* renamed from: p */
    public final boolean m136642p() {
        if (m136641o() < 0.0f) {
            return true;
        }
        return false;
    }

    @MainThread
    /* renamed from: q */
    public void m136643q() {
        m136646t();
    }

    /* renamed from: s */
    public void m136645s() {
        if (isRunning()) {
            m136647u(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i11) {
        super.setRepeatMode(i11);
        if (i11 != 2 && this.f129082d) {
            this.f129082d = false;
            m136649w();
        }
    }

    @MainThread
    /* renamed from: u */
    public void m136647u(boolean z11) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z11) {
            this.f129089k = false;
        }
    }

    /* renamed from: w */
    public void m136649w() {
        m136632C(-m136641o());
    }
}
