package com.liulishuo.okdownload;

import android.os.SystemClock;
import com.liulishuo.okdownload.core.C28829c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.liulishuo.okdownload.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28860m {

    /* renamed from: a */
    public long f108674a;

    /* renamed from: b */
    public long f108675b;

    /* renamed from: c */
    public long f108676c;

    /* renamed from: d */
    public long f108677d;

    /* renamed from: e */
    public long f108678e;

    /* renamed from: f */
    public long f108679f;

    /* renamed from: b */
    public synchronized void m115350b(long j11) {
        try {
            if (this.f108674a == 0) {
                long jM115361n = m115361n();
                this.f108674a = jM115361n;
                this.f108677d = jM115361n;
            }
            this.f108675b += j11;
            this.f108679f += j11;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: c */
    public synchronized void m115351c() {
        this.f108678e = m115361n();
    }

    /* renamed from: d */
    public synchronized void m115352d() {
        long jM115361n = m115361n();
        long j11 = this.f108675b;
        long jMax = Math.max(1L, jM115361n - this.f108674a);
        this.f108675b = 0L;
        this.f108674a = jM115361n;
        this.f108676c = (long) ((j11 / jMax) * 1000.0f);
    }

    /* renamed from: e */
    public synchronized long m115353e() {
        long jM115361n = m115361n() - this.f108674a;
        if (jM115361n < 1000) {
            long j11 = this.f108676c;
            if (j11 != 0) {
                return j11;
            }
        }
        if (this.f108676c == 0 && jM115361n < 500) {
            return 0L;
        }
        return m115355g();
    }

    /* renamed from: f */
    public synchronized long m115354f() {
        long jM115361n;
        try {
            jM115361n = this.f108678e;
            if (jM115361n == 0) {
                jM115361n = m115361n();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (long) ((this.f108679f / Math.max(1L, jM115361n - this.f108677d)) * 1000.0f);
    }

    /* renamed from: h */
    public synchronized long m115356h() {
        return m115361n() - this.f108674a;
    }

    /* renamed from: o */
    public synchronized void m115362o() {
        this.f108674a = 0L;
        this.f108675b = 0L;
        this.f108676c = 0L;
        this.f108677d = 0L;
        this.f108678e = 0L;
        this.f108679f = 0L;
    }

    /* renamed from: k */
    public static String m115348k(long j11, boolean z11) {
        return C28829c.m115083q(j11, z11) + "/s";
    }

    /* renamed from: m */
    public String m115360m() {
        return m115348k(this.f108676c, true);
    }

    /* renamed from: a */
    public String m115349a() {
        return m115364q();
    }

    /* renamed from: g */
    public long m115355g() {
        m115352d();
        return this.f108676c;
    }

    /* renamed from: i */
    public String m115357i() {
        return m115348k(m115355g(), false);
    }

    /* renamed from: j */
    public String m115358j() {
        return m115348k(m115355g(), true);
    }

    /* renamed from: l */
    public String m115359l() {
        return m115358j();
    }

    /* renamed from: n */
    public long m115361n() {
        return SystemClock.uptimeMillis();
    }

    /* renamed from: p */
    public String m115363p() {
        return m115348k(m115353e(), true);
    }

    /* renamed from: q */
    public String m115364q() {
        return m115348k(m115354f(), true);
    }
}
