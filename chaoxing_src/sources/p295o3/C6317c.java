package p295o3;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import p028c4.C2669l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o3.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C6317c {

    /* renamed from: a */
    public final Map<String, a> f19481a = new HashMap();

    /* renamed from: b */
    public final b f19482b = new b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: o3.c$a */
    public static class a {

        /* renamed from: a */
        public final Lock f19483a = new ReentrantLock();

        /* renamed from: b */
        public int f19484b;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: o3.c$b */
    public static class b {

        /* renamed from: b */
        public static final int f19485b = 10;

        /* renamed from: a */
        public final Queue<a> f19486a = new ArrayDeque();

        /* renamed from: a */
        public a m21076a() {
            a aVarPoll;
            synchronized (this.f19486a) {
                aVarPoll = this.f19486a.poll();
            }
            return aVarPoll == null ? new a() : aVarPoll;
        }

        /* renamed from: b */
        public void m21077b(a aVar) {
            synchronized (this.f19486a) {
                try {
                    if (this.f19486a.size() < 10) {
                        this.f19486a.offer(aVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* renamed from: a */
    public void m21074a(String str) {
        a aVarM21076a;
        synchronized (this) {
            try {
                aVarM21076a = this.f19481a.get(str);
                if (aVarM21076a == null) {
                    aVarM21076a = this.f19482b.m21076a();
                    this.f19481a.put(str, aVarM21076a);
                }
                aVarM21076a.f19484b++;
            } catch (Throwable th) {
                throw th;
            }
        }
        aVarM21076a.f19483a.lock();
    }

    /* renamed from: b */
    public void m21075b(String str) {
        a aVar;
        synchronized (this) {
            try {
                aVar = (a) C2669l.m2151d(this.f19481a.get(str));
                int i9 = aVar.f19484b;
                if (i9 < 1) {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + aVar.f19484b);
                }
                int i10 = i9 - 1;
                aVar.f19484b = i10;
                if (i10 == 0) {
                    a aVarRemove = this.f19481a.remove(str);
                    if (!aVarRemove.equals(aVar)) {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + aVar + ", but actually removed: " + aVarRemove + ", safeKey: " + str);
                    }
                    this.f19482b.m21077b(aVarRemove);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        aVar.f19483a.unlock();
    }
}
