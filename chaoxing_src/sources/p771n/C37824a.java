package p771n;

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
public class C37824a {

    /* renamed from: a */
    public static List<a> f139649a = new ArrayList();

    /* renamed from: b */
    public static final ReentrantReadWriteLock f139650b;

    /* renamed from: c */
    public static final ReentrantReadWriteLock.ReadLock f139651c;

    /* renamed from: d */
    public static final ReentrantReadWriteLock.WriteLock f139652d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: n.a$a */
    public static class a implements Comparable<a> {

        /* renamed from: a */
        public final Cache f139653a;

        /* renamed from: b */
        public final InterfaceC37825b f139654b;

        /* renamed from: c */
        public final int f139655c;

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            return this.f139655c - aVar.f139655c;
        }

        public a(Cache cache, InterfaceC37825b interfaceC37825b, int i11) {
            this.f139653a = cache;
            this.f139654b = interfaceC37825b;
            this.f139655c = i11;
        }
    }

    /* renamed from: b */
    public static void m155586b() {
        ALog.m2657w("anet.CacheManager", "clearAllCache", null, new Object[0]);
        Iterator<a> it = f139649a.iterator();
        while (it.hasNext()) {
            try {
                it.next().f139653a.clear();
            } catch (Exception unused) {
            }
        }
    }

    static {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        f139650b = reentrantReadWriteLock;
        f139651c = reentrantReadWriteLock.readLock();
        f139652d = reentrantReadWriteLock.writeLock();
    }

    /* renamed from: a */
    public static void m155585a(Cache cache, InterfaceC37825b interfaceC37825b, int i11) {
        try {
            if (cache == null) {
                throw new IllegalArgumentException("cache is null");
            }
            if (interfaceC37825b == null) {
                throw new IllegalArgumentException("prediction is null");
            }
            ReentrantReadWriteLock.WriteLock writeLock = f139652d;
            writeLock.lock();
            f139649a.add(new a(cache, interfaceC37825b, i11));
            Collections.sort(f139649a);
            writeLock.unlock();
        } catch (Throwable th2) {
            f139652d.unlock();
            throw th2;
        }
    }

    /* renamed from: c */
    public static Cache m155587c(String str, Map<String, String> map) {
        try {
            f139651c.lock();
            for (a aVar : f139649a) {
                if (aVar.f139654b.handleCache(str, map)) {
                    return aVar.f139653a;
                }
            }
            f139651c.unlock();
            return null;
        } finally {
            f139651c.unlock();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001b, code lost:
    
        r0.remove();
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m155588d(Cache cache) {
        try {
            f139652d.lock();
            ListIterator<a> listIterator = f139649a.listIterator();
            while (true) {
                if (!listIterator.hasNext()) {
                    break;
                } else if (listIterator.next().f139653a == cache) {
                    break;
                }
            }
        } finally {
            f139652d.unlock();
        }
    }
}
