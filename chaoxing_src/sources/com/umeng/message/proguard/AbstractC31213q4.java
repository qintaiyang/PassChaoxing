package com.umeng.message.proguard;

import android.content.res.Configuration;
import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.q4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC31213q4 {

    /* renamed from: a */
    public final AtomicLong f120170a = new AtomicLong(-1);

    /* renamed from: b */
    public final AtomicLong f120171b = new AtomicLong(0);

    /* renamed from: c */
    public boolean f120172c = false;

    /* renamed from: d */
    public float f120173d = -1.0f;

    /* renamed from: e */
    public float f120174e = -1.0f;

    /* renamed from: f */
    public float f120175f = -1.0f;

    /* renamed from: g */
    public float f120176g = -1.0f;

    /* renamed from: h */
    public float f120177h = -1.0f;

    /* renamed from: i */
    public float f120178i = -1.0f;

    /* renamed from: j */
    public float f120179j = -1.0f;

    /* renamed from: k */
    public float f120180k = -1.0f;

    /* renamed from: a */
    public void mo126794a(Configuration configuration) {
    }

    /* renamed from: b */
    public abstract void mo126704b();

    /* renamed from: c */
    public abstract void mo126705c();

    /* renamed from: a */
    public final void m126797a(boolean z11) {
        if (this.f120172c == z11) {
            return;
        }
        this.f120172c = z11;
        if (z11) {
            if (this.f120170a.get() == -1) {
                this.f120170a.set(SystemClock.elapsedRealtime());
            }
        } else {
            if (this.f120170a.get() != -1) {
                AtomicLong atomicLong = this.f120171b;
                atomicLong.set((SystemClock.elapsedRealtime() + atomicLong.get()) - this.f120170a.get());
            }
            this.f120170a.set(-1L);
        }
    }

    /* renamed from: a */
    public final long m126796a() {
        long j11 = this.f120171b.get();
        return this.f120170a.get() != -1 ? (SystemClock.elapsedRealtime() - this.f120170a.get()) + j11 : j11;
    }

    /* renamed from: d */
    public void mo126706d() {
    }

    /* renamed from: e */
    public void mo126707e() {
    }
}
