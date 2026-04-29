package p800o3;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import p058c4.C3114l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o3.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C38074c {

    /* renamed from: a */
    public final Map<String, a> f140602a = new HashMap();

    /* renamed from: b */
    public final b f140603b = new b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: o3.c$a */
    public static class a {

        /* renamed from: a */
        public final Lock f140604a = new ReentrantLock();

        /* renamed from: b */
        public int f140605b;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: o3.c$b */
    public static class b {

        /* renamed from: b */
        public static final int f140606b = 10;

        /* renamed from: a */
        public final Queue<a> f140607a = new ArrayDeque();

        /* renamed from: a */
        public a m156779a() {
            a aVarPoll;
            synchronized (this.f140607a) {
                aVarPoll = this.f140607a.poll();
            }
            return aVarPoll == null ? new a() : aVarPoll;
        }

        /* renamed from: b */
        public void m156780b(a aVar) {
            synchronized (this.f140607a) {
                try {
                    if (this.f140607a.size() < 10) {
                        this.f140607a.offer(aVar);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* renamed from: a */
    public void m156777a(String str) {
        a aVarM156779a;
        synchronized (this) {
            try {
                aVarM156779a = this.f140602a.get(str);
                if (aVarM156779a == null) {
                    aVarM156779a = this.f140603b.m156779a();
                    this.f140602a.put(str, aVarM156779a);
                }
                aVarM156779a.f140605b++;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        aVarM156779a.f140604a.lock();
    }

    /* renamed from: b */
    public void m156778b(String str) {
        a aVar;
        synchronized (this) {
            try {
                aVar = (a) C3114l.m5082d(this.f140602a.get(str));
                int i11 = aVar.f140605b;
                if (i11 < 1) {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + aVar.f140605b);
                }
                int i12 = i11 - 1;
                aVar.f140605b = i12;
                if (i12 == 0) {
                    a aVarRemove = this.f140602a.remove(str);
                    if (!aVarRemove.equals(aVar)) {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + aVar + ", but actually removed: " + aVarRemove + ", safeKey: " + str);
                    }
                    this.f140603b.m156780b(aVarRemove);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        aVar.f140604a.unlock();
    }
}
