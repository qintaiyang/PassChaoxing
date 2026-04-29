package p281n;

import anet.channel.util.ALog;
import anetwork.channel.cache.Cache;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C6254a {

    /* renamed from: a */
    public static List<a> f19210a = new ArrayList();

    /* renamed from: b */
    public static final ReentrantReadWriteLock f19211b;

    /* renamed from: c */
    public static final ReentrantReadWriteLock.ReadLock f19212c;

    /* renamed from: d */
    public static final ReentrantReadWriteLock.WriteLock f19213d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: n.a$a */
    public static class a implements Comparable<a> {

        /* renamed from: a */
        public final Cache f19214a;

        /* renamed from: b */
        public final InterfaceC6255b f19215b;

        /* renamed from: c */
        public final int f19216c;

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            return this.f19216c - aVar.f19216c;
        }

        public a(Cache cache, InterfaceC6255b interfaceC6255b, int i9) {
            this.f19214a = cache;
            this.f19215b = interfaceC6255b;
            this.f19216c = i9;
        }
    }

    /* renamed from: b */
    public static void m20787b() {
        ALog.m1721w("anet.CacheManager", "clearAllCache", null, new Object[0]);
        Iterator<a> it = f19210a.iterator();
        while (it.hasNext()) {
            try {
                it.next().f19214a.clear();
            } catch (Exception unused) {
            }
        }
    }

    static {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        f19211b = reentrantReadWriteLock;
        f19212c = reentrantReadWriteLock.readLock();
        f19213d = reentrantReadWriteLock.writeLock();
    }

    /* renamed from: a */
    public static void m20786a(Cache cache, InterfaceC6255b interfaceC6255b, int i9) {
        try {
            if (cache == null) {
                throw new IllegalArgumentException("cache is null");
            }
            if (interfaceC6255b == null) {
                throw new IllegalArgumentException("prediction is null");
            }
            ReentrantReadWriteLock.WriteLock writeLock = f19213d;
            writeLock.lock();
            f19210a.add(new a(cache, interfaceC6255b, i9));
            Collections.sort(f19210a);
            writeLock.unlock();
        } catch (Throwable th) {
            f19213d.unlock();
            throw th;
        }
    }

    /* renamed from: c */
    public static Cache m20788c(String str, Map<String, String> map) {
        try {
            f19212c.lock();
            for (a aVar : f19210a) {
                if (aVar.f19215b.handleCache(str, map)) {
                    return aVar.f19214a;
                }
            }
            f19212c.unlock();
            return null;
        } finally {
            f19212c.unlock();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001b, code lost:
    
        r0.remove();
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m20789d(Cache cache) {
        try {
            f19213d.lock();
            ListIterator<a> listIterator = f19210a.listIterator();
            while (true) {
                if (!listIterator.hasNext()) {
                    break;
                } else if (listIterator.next().f19214a == cache) {
                    break;
                }
            }
        } finally {
            f19213d.unlock();
        }
    }
}
