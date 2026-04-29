package com.chaoxing.core.util;

import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.util.AbstractC6776e;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.core.util.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class AbstractC6772a<T extends AbstractC6776e> {

    /* renamed from: g */
    public static final String f20983g = "a";

    /* renamed from: a */
    public volatile boolean f20984a = false;

    /* renamed from: b */
    public final ReentrantReadWriteLock f20985b;

    /* renamed from: c */
    public final Lock f20986c;

    /* renamed from: d */
    public final Lock f20987d;

    /* renamed from: e */
    public final HashMap<AbstractC6772a<T>.a, AbstractC6772a<T>.a> f20988e;

    /* renamed from: f */
    public final AbstractC6772a<T>.a f20989f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.core.util.a$a */
    public class a {

        /* renamed from: a */
        public T f20990a;

        /* renamed from: b */
        public boolean f20991b;

        public a(T listener) {
            this.f20990a = listener;
        }

        public boolean equals(Object o11) {
            Object obj = ((a) o11).f20990a;
            T t11 = this.f20990a;
            return obj == t11 || t11.equals(obj);
        }

        public int hashCode() {
            return this.f20990a.hashCode();
        }
    }

    /* renamed from: a */
    public void m24657a(T listener) {
        AbstractC6772a<T>.a aVar;
        this.f20986c.lock();
        try {
            synchronized (this.f20989f) {
                AbstractC6772a<T>.a aVar2 = this.f20989f;
                aVar2.f20990a = listener;
                aVar = this.f20988e.get(aVar2);
            }
            if (aVar != null) {
                aVar.f20991b = false;
            } else {
                AbstractC6772a<T>.a aVarM24658b = m24658b(listener);
                this.f20988e.put(aVarM24658b, aVarM24658b);
            }
            this.f20986c.unlock();
        } catch (Throwable th2) {
            this.f20986c.unlock();
            throw th2;
        }
    }

    /* renamed from: b */
    public final AbstractC6772a<T>.a m24658b(T listener) {
        return new a(listener);
    }

    /* renamed from: c */
    public void m24659c(int type, Object... params) {
        this.f20986c.lock();
        try {
            for (AbstractC6772a<T>.a aVar : this.f20988e.keySet()) {
                try {
                    if (aVar.f20991b) {
                        this.f20984a = true;
                    } else {
                        aVar.f20990a.m24681a(type, params);
                    }
                } catch (Exception e11) {
                    C6335d.m22919d().mo22908e(f20983g, (String) null, e11);
                }
            }
            this.f20986c.unlock();
            if (this.f20984a) {
                m24660d();
            }
        } catch (Throwable th2) {
            this.f20986c.unlock();
            throw th2;
        }
    }

    /* renamed from: d */
    public final void m24660d() {
        this.f20987d.lock();
        try {
            if (this.f20984a) {
                Iterator<AbstractC6772a<T>.a> it = this.f20988e.keySet().iterator();
                while (it.hasNext()) {
                    if (it.next().f20991b) {
                        it.remove();
                    }
                }
                this.f20984a = false;
            }
            this.f20987d.unlock();
        } catch (Throwable th2) {
            this.f20987d.unlock();
            throw th2;
        }
    }

    /* renamed from: e */
    public void m24661e(T listener) {
        AbstractC6772a<T>.a aVar;
        this.f20986c.lock();
        try {
            synchronized (this.f20989f) {
                AbstractC6772a<T>.a aVar2 = this.f20989f;
                aVar2.f20990a = listener;
                aVar = this.f20988e.get(aVar2);
            }
            if (aVar != null) {
                aVar.f20991b = true;
            }
        } finally {
            this.f20986c.unlock();
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append("@");
        sb2.append(hashCode());
        sb2.append("@size:" + this.f20988e.size() + "@[");
        for (AbstractC6772a<T>.a aVar : this.f20988e.keySet()) {
            sb2.append("(" + aVar.f20990a + "," + aVar.f20991b + "),");
        }
        sb2.append("]");
        return sb2.toString();
    }

    public AbstractC6772a() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f20985b = reentrantReadWriteLock;
        this.f20986c = reentrantReadWriteLock.readLock();
        this.f20987d = reentrantReadWriteLock.writeLock();
        this.f20988e = new HashMap<>();
        this.f20989f = new a(null);
    }
}
