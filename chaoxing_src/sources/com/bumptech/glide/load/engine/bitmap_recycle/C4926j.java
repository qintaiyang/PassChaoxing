package com.bumptech.glide.load.engine.bitmap_recycle;

import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import p028c4.C2669l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4926j implements InterfaceC4918b {

    /* renamed from: h */
    public static final int f14169h = 4194304;

    /* renamed from: i */
    @VisibleForTesting
    public static final int f14170i = 8;

    /* renamed from: j */
    public static final int f14171j = 2;

    /* renamed from: b */
    public final C4924h<a, Object> f14172b;

    /* renamed from: c */
    public final b f14173c;

    /* renamed from: d */
    public final Map<Class<?>, NavigableMap<Integer, Integer>> f14174d;

    /* renamed from: e */
    public final Map<Class<?>, InterfaceC4917a<?>> f14175e;

    /* renamed from: f */
    public final int f14176f;

    /* renamed from: g */
    public int f14177g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.j$a */
    public static final class a implements InterfaceC4930n {

        /* renamed from: a */
        public final b f14178a;

        /* renamed from: b */
        public int f14179b;

        /* renamed from: c */
        public Class<?> f14180c;

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4930n
        /* renamed from: a */
        public void mo14435a() {
            this.f14178a.m14441c(this);
        }

        /* renamed from: b */
        public void m14475b(int i9, Class<?> cls) {
            this.f14179b = i9;
            this.f14180c = cls;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.f14179b == aVar.f14179b && this.f14180c == aVar.f14180c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i9 = this.f14179b * 31;
            Class<?> cls = this.f14180c;
            return i9 + (cls != null ? cls.hashCode() : 0);
        }

        public String toString() {
            return "Key{size=" + this.f14179b + "array=" + this.f14180c + '}';
        }

        public a(b bVar) {
            this.f14178a = bVar;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.j$b */
    public static final class b extends AbstractC4920d<a> {
        @Override // com.bumptech.glide.load.engine.bitmap_recycle.AbstractC4920d
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public a mo14437a() {
            return new a(this);
        }

        /* renamed from: e */
        public a m14477e(int i9, Class<?> cls) {
            a aVarM14440b = m14440b();
            aVarM14440b.m14475b(i9, cls);
            return aVarM14440b;
        }
    }

    @VisibleForTesting
    public C4926j() {
        this.f14172b = new C4924h<>();
        this.f14173c = new b();
        this.f14174d = new HashMap();
        this.f14175e = new HashMap();
        this.f14176f = 4194304;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4918b
    /* renamed from: a */
    public synchronized void mo14423a(int i9) {
        try {
            if (i9 >= 40) {
                mo14424b();
            } else if (i9 >= 20 || i9 == 15) {
                m14465h(this.f14176f / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4918b
    /* renamed from: b */
    public synchronized void mo14424b() {
        m14465h(0);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4918b
    /* renamed from: c */
    public synchronized <T> T mo14425c(int i9, Class<T> cls) {
        Integer numCeilingKey;
        try {
            numCeilingKey = m14471n(cls).ceilingKey(Integer.valueOf(i9));
        } catch (Throwable th) {
            throw th;
        }
        return (T) m14470m(m14474q(i9, numCeilingKey) ? this.f14173c.m14477e(numCeilingKey.intValue(), cls) : this.f14173c.m14477e(i9, cls), cls);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4918b
    /* renamed from: d */
    public synchronized <T> T mo14426d(int i9, Class<T> cls) {
        return (T) m14470m(this.f14173c.m14477e(i9, cls), cls);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4918b
    public synchronized <T> void put(T t9) {
        Class<?> cls = t9.getClass();
        InterfaceC4917a<T> interfaceC4917aM14467j = m14467j(cls);
        int iMo14421a = interfaceC4917aM14467j.mo14421a(t9);
        int iMo14422b = interfaceC4917aM14467j.mo14422b() * iMo14421a;
        if (m14473p(iMo14422b)) {
            a aVarM14477e = this.f14173c.m14477e(iMo14421a, cls);
            this.f14172b.m14456d(aVarM14477e, t9);
            NavigableMap<Integer, Integer> navigableMapM14471n = m14471n(cls);
            Integer num = navigableMapM14471n.get(Integer.valueOf(aVarM14477e.f14179b));
            Integer numValueOf = Integer.valueOf(aVarM14477e.f14179b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapM14471n.put(numValueOf, Integer.valueOf(iIntValue));
            this.f14177g += iMo14422b;
            m14464g();
        }
    }

    /* renamed from: g */
    public final void m14464g() {
        m14465h(this.f14176f);
    }

    /* renamed from: h */
    public final void m14465h(int i9) {
        while (this.f14177g > i9) {
            Object objM14457f = this.f14172b.m14457f();
            C2669l.m2151d(objM14457f);
            InterfaceC4917a interfaceC4917aM14466i = m14466i(objM14457f);
            this.f14177g -= interfaceC4917aM14466i.mo14421a(objM14457f) * interfaceC4917aM14466i.mo14422b();
            m14463f(interfaceC4917aM14466i.mo14421a(objM14457f), objM14457f.getClass());
            if (Log.isLoggable(interfaceC4917aM14466i.getTag(), 2)) {
                Log.v(interfaceC4917aM14466i.getTag(), "evicted: " + interfaceC4917aM14466i.mo14421a(objM14457f));
            }
        }
    }

    /* renamed from: j */
    public final <T> InterfaceC4917a<T> m14467j(Class<T> cls) {
        InterfaceC4917a<T> c4923g;
        InterfaceC4917a<T> interfaceC4917a = (InterfaceC4917a) this.f14175e.get(cls);
        if (interfaceC4917a != null) {
            return interfaceC4917a;
        }
        if (cls.equals(int[].class)) {
            c4923g = new C4925i();
        } else {
            if (!cls.equals(byte[].class)) {
                throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
            }
            c4923g = new C4923g();
        }
        this.f14175e.put(cls, c4923g);
        return c4923g;
    }

    @Nullable
    /* renamed from: k */
    public final <T> T m14468k(a aVar) {
        return (T) this.f14172b.m14453a(aVar);
    }

    /* renamed from: l */
    public int m14469l() {
        int iIntValue = 0;
        for (Class<?> cls : this.f14174d.keySet()) {
            for (Integer num : this.f14174d.get(cls).keySet()) {
                iIntValue += num.intValue() * this.f14174d.get(cls).get(num).intValue() * m14467j(cls).mo14422b();
            }
        }
        return iIntValue;
    }

    /* renamed from: n */
    public final NavigableMap<Integer, Integer> m14471n(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.f14174d.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f14174d.put(cls, treeMap);
        return treeMap;
    }

    /* renamed from: o */
    public final boolean m14472o() {
        int i9 = this.f14177g;
        return i9 == 0 || this.f14176f / i9 >= 2;
    }

    /* renamed from: p */
    public final boolean m14473p(int i9) {
        return i9 <= this.f14176f / 2;
    }

    /* renamed from: q */
    public final boolean m14474q(int i9, Integer num) {
        if (num != null) {
            return m14472o() || num.intValue() <= i9 * 8;
        }
        return false;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4918b
    @Deprecated
    /* renamed from: e */
    public <T> void mo14427e(T t9, Class<T> cls) {
        put(t9);
    }

    /* renamed from: f */
    public final void m14463f(int i9, Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMapM14471n = m14471n(cls);
        Integer num = navigableMapM14471n.get(Integer.valueOf(i9));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapM14471n.remove(Integer.valueOf(i9));
                return;
            } else {
                navigableMapM14471n.put(Integer.valueOf(i9), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i9 + ", this: " + this);
    }

    /* renamed from: i */
    public final <T> InterfaceC4917a<T> m14466i(T t9) {
        return m14467j(t9.getClass());
    }

    /* renamed from: m */
    public final <T> T m14470m(a aVar, Class<T> cls) {
        InterfaceC4917a<T> interfaceC4917aM14467j = m14467j(cls);
        T t9 = (T) m14468k(aVar);
        if (t9 != null) {
            this.f14177g -= interfaceC4917aM14467j.mo14421a(t9) * interfaceC4917aM14467j.mo14422b();
            m14463f(interfaceC4917aM14467j.mo14421a(t9), cls);
        }
        if (t9 == null) {
            if (Log.isLoggable(interfaceC4917aM14467j.getTag(), 2)) {
                Log.v(interfaceC4917aM14467j.getTag(), "Allocated " + aVar.f14179b + " bytes");
            }
            return interfaceC4917aM14467j.newArray(aVar.f14179b);
        }
        return t9;
    }

    public C4926j(int i9) {
        this.f14172b = new C4924h<>();
        this.f14173c = new b();
        this.f14174d = new HashMap();
        this.f14175e = new HashMap();
        this.f14176f = i9;
    }
}
