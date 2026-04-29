package com.liulishuo.okdownload.core.file;

import androidx.annotation.NonNull;
import com.liulishuo.okdownload.core.C28829c;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.liulishuo.okdownload.core.file.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28848e {

    /* renamed from: c */
    public static final String f108563c = "FileLock";

    /* renamed from: d */
    public static final long f108564d = TimeUnit.MILLISECONDS.toNanos(100);

    /* renamed from: a */
    @NonNull
    public final Map<String, AtomicInteger> f108565a;

    /* renamed from: b */
    @NonNull
    public final Map<String, Thread> f108566b;

    public C28848e(@NonNull Map<String, AtomicInteger> map, @NonNull Map<String, Thread> map2) {
        this.f108565a = map;
        this.f108566b = map2;
    }

    /* renamed from: a */
    public void m115226a(@NonNull String str) {
        AtomicInteger atomicInteger;
        Thread thread;
        synchronized (this.f108565a) {
            atomicInteger = this.f108565a.get(str);
        }
        if (atomicInteger == null || atomicInteger.decrementAndGet() != 0) {
            return;
        }
        C28829c.m115075i(f108563c, "decreaseLock decrease lock-count to 0 " + str);
        synchronized (this.f108566b) {
            try {
                thread = this.f108566b.get(str);
                if (thread != null) {
                    this.f108566b.remove(str);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (thread != null) {
            C28829c.m115075i(f108563c, "decreaseLock " + str + " unpark locked thread " + atomicInteger);
            m115230e(thread);
        }
        synchronized (this.f108565a) {
            this.f108565a.remove(str);
        }
    }

    /* renamed from: b */
    public void m115227b(@NonNull String str) {
        AtomicInteger atomicInteger;
        synchronized (this.f108565a) {
            atomicInteger = this.f108565a.get(str);
        }
        if (atomicInteger == null) {
            atomicInteger = new AtomicInteger(0);
            synchronized (this.f108565a) {
                this.f108565a.put(str, atomicInteger);
            }
        }
        C28829c.m115075i(f108563c, "increaseLock increase lock-count to " + atomicInteger.incrementAndGet() + str);
    }

    /* renamed from: d */
    public void m115229d() {
        LockSupport.park(Long.valueOf(f108564d));
    }

    /* renamed from: f */
    public void m115231f(@NonNull String str) {
        AtomicInteger atomicInteger;
        synchronized (this.f108565a) {
            atomicInteger = this.f108565a.get(str);
        }
        if (atomicInteger == null || atomicInteger.get() <= 0) {
            return;
        }
        synchronized (this.f108566b) {
            this.f108566b.put(str, Thread.currentThread());
        }
        C28829c.m115075i(f108563c, "waitForRelease start " + str);
        while (!m115228c(atomicInteger)) {
            m115229d();
        }
        C28829c.m115075i(f108563c, "waitForRelease finish " + str);
    }

    /* renamed from: c */
    public boolean m115228c(AtomicInteger atomicInteger) {
        if (atomicInteger.get() <= 0) {
            return true;
        }
        return false;
    }

    /* renamed from: e */
    public void m115230e(@NonNull Thread thread) {
        LockSupport.unpark(thread);
    }

    public C28848e() {
        this(new HashMap(), new HashMap());
    }
}
