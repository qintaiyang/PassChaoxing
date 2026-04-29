package p232i0;

import android.view.Choreographer;
import androidx.annotation.FloatRange;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.airbnb.lottie.C3140e;
import com.airbnb.lottie.C3152k;
import com.baidu.mapapi.map.WeightedLatLng;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i0.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ChoreographerFrameCallbackC6003g extends AbstractC5999c implements Choreographer.FrameCallback {

    /* renamed from: j */
    @Nullable
    public C3152k f18710j;

    /* renamed from: c */
    public float f18703c = 1.0f;

    /* renamed from: d */
    public boolean f18704d = false;

    /* renamed from: e */
    public long f18705e = 0;

    /* renamed from: f */
    public float f18706f = 0.0f;

    /* renamed from: g */
    public int f18707g = 0;

    /* renamed from: h */
    public float f18708h = -2.1474836E9f;

    /* renamed from: i */
    public float f18709i = 2.1474836E9f;

    /* renamed from: k */
    @VisibleForTesting
    public boolean f18711k = false;

    /* renamed from: B */
    public void m20202B(int i9) {
        m20201A(i9, (int) this.f18709i);
    }

    /* renamed from: f */
    public void m20205f() {
        this.f18710j = null;
        this.f18708h = -2.1474836E9f;
        this.f18709i = 2.1474836E9f;
    }

    @MainThread
    /* renamed from: r */
    public void m20215r() {
        this.f18711k = true;
        m20190d(m20213p());
        m20222y((int) (m20213p() ? m20210m() : m20211n()));
        this.f18705e = 0L;
        this.f18707g = 0;
        m20216s();
    }

    @MainThread
    /* renamed from: t */
    public void m20217t() {
        m20218u(true);
    }

    @MainThread
    /* renamed from: v */
    public void m20219v() {
        this.f18711k = true;
        m20216s();
        this.f18705e = 0L;
        if (m20213p() && m20208k() == m20211n()) {
            this.f18706f = m20210m();
        } else {
            if (m20213p() || m20208k() != m20210m()) {
                return;
            }
            this.f18706f = m20211n();
        }
    }

    /* renamed from: A */
    public void m20201A(float f10, float f11) {
        if (f10 > f11) {
            throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f10), Float.valueOf(f11)));
        }
        C3152k c3152k = this.f18710j;
        float fM6096r = c3152k == null ? -3.4028235E38f : c3152k.m6096r();
        C3152k c3152k2 = this.f18710j;
        float fM6084f = c3152k2 == null ? Float.MAX_VALUE : c3152k2.m6084f();
        float fM20228c = C6005i.m20228c(f10, fM6096r, fM6084f);
        float fM20228c2 = C6005i.m20228c(f11, fM6096r, fM6084f);
        if (fM20228c == this.f18708h && fM20228c2 == this.f18709i) {
            return;
        }
        this.f18708h = fM20228c;
        this.f18709i = fM20228c2;
        m20222y((int) C6005i.m20228c(this.f18706f, fM20228c, fM20228c2));
    }

    /* renamed from: C */
    public void m20203C(float f10) {
        this.f18703c = f10;
    }

    /* renamed from: D */
    public final void m20204D() {
        if (this.f18710j == null) {
            return;
        }
        float f10 = this.f18706f;
        if (f10 < this.f18708h || f10 > this.f18709i) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.f18708h), Float.valueOf(this.f18709i), Float.valueOf(this.f18706f)));
        }
    }

    @Override // android.animation.ValueAnimator
    @FloatRange(from = 0.0d, m33to = WeightedLatLng.DEFAULT_INTENSITY)
    public float getAnimatedFraction() {
        float fM20211n;
        float fM20210m;
        float fM20211n2;
        if (this.f18710j == null) {
            return 0.0f;
        }
        if (m20213p()) {
            fM20211n = m20210m() - this.f18706f;
            fM20210m = m20210m();
            fM20211n2 = m20211n();
        } else {
            fM20211n = this.f18706f - m20211n();
            fM20210m = m20210m();
            fM20211n2 = m20211n();
        }
        return fM20211n / (fM20210m - fM20211n2);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        C3152k c3152k = this.f18710j;
        if (c3152k == null) {
            return 0L;
        }
        return (long) c3152k.m6082d();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.f18711k;
    }

    @FloatRange(from = 0.0d, m33to = WeightedLatLng.DEFAULT_INTENSITY)
    /* renamed from: j */
    public float m20207j() {
        C3152k c3152k = this.f18710j;
        if (c3152k == null) {
            return 0.0f;
        }
        return (this.f18706f - c3152k.m6096r()) / (this.f18710j.m6084f() - this.f18710j.m6096r());
    }

    /* renamed from: k */
    public float m20208k() {
        return this.f18706f;
    }

    /* renamed from: l */
    public final float m20209l() {
        C3152k c3152k = this.f18710j;
        if (c3152k == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / c3152k.m6087i()) / Math.abs(this.f18703c);
    }

    /* renamed from: m */
    public float m20210m() {
        C3152k c3152k = this.f18710j;
        if (c3152k == null) {
            return 0.0f;
        }
        float f10 = this.f18709i;
        return f10 == 2.1474836E9f ? c3152k.m6084f() : f10;
    }

    /* renamed from: n */
    public float m20211n() {
        C3152k c3152k = this.f18710j;
        if (c3152k == null) {
            return 0.0f;
        }
        float f10 = this.f18708h;
        return f10 == -2.1474836E9f ? c3152k.m6096r() : f10;
    }

    /* renamed from: o */
    public float m20212o() {
        return this.f18703c;
    }

    /* renamed from: x */
    public void m20221x(C3152k c3152k) {
        boolean z9 = this.f18710j == null;
        this.f18710j = c3152k;
        if (z9) {
            m20201A(Math.max(this.f18708h, c3152k.m6096r()), Math.min(this.f18709i, c3152k.m6084f()));
        } else {
            m20201A((int) c3152k.m6096r(), (int) c3152k.m6084f());
        }
        float f10 = this.f18706f;
        this.f18706f = 0.0f;
        m20222y((int) f10);
        m20191e();
    }

    /* renamed from: y */
    public void m20222y(float f10) {
        if (this.f18706f == f10) {
            return;
        }
        this.f18706f = C6005i.m20228c(f10, m20211n(), m20210m());
        this.f18705e = 0L;
        m20191e();
    }

    /* renamed from: z */
    public void m20223z(float f10) {
        m20201A(this.f18708h, f10);
    }

    @Override // p232i0.AbstractC5999c
    /* renamed from: a */
    public void mo20187a() {
        super.mo20187a();
        m20188b(m20213p());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    @MainThread
    public void cancel() {
        mo20187a();
        m20217t();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j9) {
        float fM20211n;
        float fM20210m;
        m20216s();
        if (this.f18710j != null && isRunning()) {
            C3140e.m6071a("LottieValueAnimator#doFrame");
            long j10 = this.f18705e;
            long j11 = 0;
            if (j10 != 0) {
                j11 = j9 - j10;
            }
            float fM20209l = j11 / m20209l();
            float f10 = this.f18706f;
            if (m20213p()) {
                fM20209l = -fM20209l;
            }
            float f11 = f10 + fM20209l;
            this.f18706f = f11;
            boolean zM20230e = C6005i.m20230e(f11, m20211n(), m20210m());
            this.f18706f = C6005i.m20228c(this.f18706f, m20211n(), m20210m());
            this.f18705e = j9;
            m20191e();
            if (!zM20230e) {
                if (getRepeatCount() != -1 && this.f18707g >= getRepeatCount()) {
                    if (this.f18703c < 0.0f) {
                        fM20210m = m20211n();
                    } else {
                        fM20210m = m20210m();
                    }
                    this.f18706f = fM20210m;
                    m20217t();
                    m20188b(m20213p());
                } else {
                    m20189c();
                    this.f18707g++;
                    if (getRepeatMode() == 2) {
                        this.f18704d = !this.f18704d;
                        m20220w();
                    } else {
                        if (m20213p()) {
                            fM20211n = m20210m();
                        } else {
                            fM20211n = m20211n();
                        }
                        this.f18706f = fM20211n;
                    }
                    this.f18705e = j9;
                }
            }
            m20204D();
            C3140e.m6072b("LottieValueAnimator#doFrame");
        }
    }

    @MainThread
    /* renamed from: g */
    public void m20206g() {
        m20217t();
        m20188b(m20213p());
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(m20207j());
    }

    /* renamed from: p */
    public final boolean m20213p() {
        if (m20212o() < 0.0f) {
            return true;
        }
        return false;
    }

    @MainThread
    /* renamed from: q */
    public void m20214q() {
        m20217t();
    }

    /* renamed from: s */
    public void m20216s() {
        if (isRunning()) {
            m20218u(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i9) {
        super.setRepeatMode(i9);
        if (i9 != 2 && this.f18704d) {
            this.f18704d = false;
            m20220w();
        }
    }

    @MainThread
    /* renamed from: u */
    public void m20218u(boolean z9) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z9) {
            this.f18711k = false;
        }
    }

    /* renamed from: w */
    public void m20220w() {
        m20203C(-m20212o());
    }
}
