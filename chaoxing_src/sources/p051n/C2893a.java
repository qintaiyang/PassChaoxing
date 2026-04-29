package p051n;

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
public class C2893a {

    /* renamed from: a */
    public static List<a> f3835a = new ArrayList();

    /* renamed from: b */
    public static final ReentrantReadWriteLock f3836b;

    /* renamed from: c */
    public static final ReentrantReadWriteLock.ReadLock f3837c;

    /* renamed from: d */
    public static final ReentrantReadWriteLock.WriteLock f3838d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: n.a$a */
    public static class a implements Comparable<a> {

        /* renamed from: a */
        public final Cache f3839a;

        /* renamed from: b */
        public final InterfaceC2894b f3840b;

        /* renamed from: c */
        public final int f3841c;

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            return this.f3841c - aVar.f3841c;
        }

        public a(Cache cache, InterfaceC2894b interfaceC2894b, int i2) {
            this.f3839a = cache;
            this.f3840b = interfaceC2894b;
            this.f3841c = i2;
        }
    }

    /* renamed from: b */
    public static void m4165b() {
        ALog.m1721w("anet.CacheManager", "clearAllCache", null, new Object[0]);
        Iterator<a> it = f3835a.iterator();
        while (it.hasNext()) {
            try {
                it.next().f3839a.clear();
            } catch (Exception unused) {
            }
        }
    }

    static {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        f3836b = reentrantReadWriteLock;
        f3837c = reentrantReadWriteLock.readLock();
        f3838d = reentrantReadWriteLock.writeLock();
    }

    /* renamed from: a */
    public static void m4164a(Cache cache, InterfaceC2894b interfaceC2894b, int i2) {
        try {
            if (cache == null) {
                throw new IllegalArgumentException("cache is null");
            }
            if (interfaceC2894b == null) {
                throw new IllegalArgumentException("prediction is null");
            }
            ReentrantReadWriteLock.WriteLock writeLock = f3838d;
            writeLock.lock();
            f3835a.add(new a(cache, interfaceC2894b, i2));
            Collections.sort(f3835a);
            writeLock.unlock();
        } catch (Throwable th) {
            f3838d.unlock();
            throw th;
        }
    }

    /* renamed from: c */
    public static Cache m4166c(String str, Map<String, String> map) {
        try {
            f3837c.lock();
            for (a aVar : f3835a) {
                if (aVar.f3840b.handleCache(str, map)) {
                    return aVar.f3839a;
                }
            }
            f3837c.unlock();
            return null;
        } finally {
            f3837c.unlock();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001b, code lost:
    
        r0.remove();
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m4167d(Cache cache) {
        try {
            f3838d.lock();
            ListIterator<a> listIterator = f3835a.listIterator();
            while (true) {
                if (!listIterator.hasNext()) {
                    break;
                } else if (listIterator.next().f3839a == cache) {
                    break;
                }
            }
        } finally {
            f3838d.unlock();
        }
    }
}
