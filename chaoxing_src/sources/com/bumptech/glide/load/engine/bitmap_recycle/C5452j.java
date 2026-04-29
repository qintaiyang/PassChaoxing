package com.bumptech.glide.load.engine.bitmap_recycle;

import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import p058c4.C3114l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5452j implements InterfaceC5444b {

    /* renamed from: h */
    public static final int f15896h = 4194304;

    /* renamed from: i */
    @VisibleForTesting
    public static final int f15897i = 8;

    /* renamed from: j */
    public static final int f15898j = 2;

    /* renamed from: b */
    public final C5450h<a, Object> f15899b;

    /* renamed from: c */
    public final b f15900c;

    /* renamed from: d */
    public final Map<Class<?>, NavigableMap<Integer, Integer>> f15901d;

    /* renamed from: e */
    public final Map<Class<?>, InterfaceC5443a<?>> f15902e;

    /* renamed from: f */
    public final int f15903f;

    /* renamed from: g */
    public int f15904g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.j$a */
    public static final class a implements InterfaceC5456n {

        /* renamed from: a */
        public final b f15905a;

        /* renamed from: b */
        public int f15906b;

        /* renamed from: c */
        public Class<?> f15907c;

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5456n
        /* renamed from: a */
        public void mo17705a() {
            this.f15905a.m17711c(this);
        }

        /* renamed from: b */
        public void m17745b(int i11, Class<?> cls) {
            this.f15906b = i11;
            this.f15907c = cls;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.f15906b == aVar.f15906b && this.f15907c == aVar.f15907c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i11 = this.f15906b * 31;
            Class<?> cls = this.f15907c;
            return i11 + (cls != null ? cls.hashCode() : 0);
        }

        public String toString() {
            return "Key{size=" + this.f15906b + "array=" + this.f15907c + '}';
        }

        public a(b bVar) {
            this.f15905a = bVar;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.j$b */
    public static final class b extends AbstractC5446d<a> {
        @Override // com.bumptech.glide.load.engine.bitmap_recycle.AbstractC5446d
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public a mo17707a() {
            return new a(this);
        }

        /* renamed from: e */
        public a m17747e(int i11, Class<?> cls) {
            a aVarM17710b = m17710b();
            aVarM17710b.m17745b(i11, cls);
            return aVarM17710b;
        }
    }

    @VisibleForTesting
    public C5452j() {
        this.f15899b = new C5450h<>();
        this.f15900c = new b();
        this.f15901d = new HashMap();
        this.f15902e = new HashMap();
        this.f15903f = 4194304;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5444b
    /* renamed from: a */
    public synchronized void mo17693a(int i11) {
        try {
            if (i11 >= 40) {
                mo17694b();
            } else if (i11 >= 20 || i11 == 15) {
                m17735h(this.f15903f / 2);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5444b
    /* renamed from: b */
    public synchronized void mo17694b() {
        m17735h(0);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5444b
    /* renamed from: c */
    public synchronized <T> T mo17695c(int i11, Class<T> cls) {
        Integer numCeilingKey;
        try {
            numCeilingKey = m17741n(cls).ceilingKey(Integer.valueOf(i11));
        } catch (Throwable th2) {
            throw th2;
        }
        return (T) m17740m(m17744q(i11, numCeilingKey) ? this.f15900c.m17747e(numCeilingKey.intValue(), cls) : this.f15900c.m17747e(i11, cls), cls);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5444b
    /* renamed from: d */
    public synchronized <T> T mo17696d(int i11, Class<T> cls) {
        return (T) m17740m(this.f15900c.m17747e(i11, cls), cls);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5444b
    public synchronized <T> void put(T t11) {
        Class<?> cls = t11.getClass();
        InterfaceC5443a<T> interfaceC5443aM17737j = m17737j(cls);
        int iMo17691a = interfaceC5443aM17737j.mo17691a(t11);
        int iMo17692b = interfaceC5443aM17737j.mo17692b() * iMo17691a;
        if (m17743p(iMo17692b)) {
            a aVarM17747e = this.f15900c.m17747e(iMo17691a, cls);
            this.f15899b.m17726d(aVarM17747e, t11);
            NavigableMap<Integer, Integer> navigableMapM17741n = m17741n(cls);
            Integer num = navigableMapM17741n.get(Integer.valueOf(aVarM17747e.f15906b));
            Integer numValueOf = Integer.valueOf(aVarM17747e.f15906b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapM17741n.put(numValueOf, Integer.valueOf(iIntValue));
            this.f15904g += iMo17692b;
            m17734g();
        }
    }

    /* renamed from: g */
    public final void m17734g() {
        m17735h(this.f15903f);
    }

    /* renamed from: h */
    public final void m17735h(int i11) {
        while (this.f15904g > i11) {
            Object objM17727f = this.f15899b.m17727f();
            C3114l.m5082d(objM17727f);
            InterfaceC5443a interfaceC5443aM17736i = m17736i(objM17727f);
            this.f15904g -= interfaceC5443aM17736i.mo17691a(objM17727f) * interfaceC5443aM17736i.mo17692b();
            m17733f(interfaceC5443aM17736i.mo17691a(objM17727f), objM17727f.getClass());
            if (Log.isLoggable(interfaceC5443aM17736i.getTag(), 2)) {
                Log.v(interfaceC5443aM17736i.getTag(), "evicted: " + interfaceC5443aM17736i.mo17691a(objM17727f));
            }
        }
    }

    /* renamed from: j */
    public final <T> InterfaceC5443a<T> m17737j(Class<T> cls) {
        InterfaceC5443a<T> c5449g;
        InterfaceC5443a<T> interfaceC5443a = (InterfaceC5443a) this.f15902e.get(cls);
        if (interfaceC5443a != null) {
            return interfaceC5443a;
        }
        if (cls.equals(int[].class)) {
            c5449g = new C5451i();
        } else {
            if (!cls.equals(byte[].class)) {
                throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
            }
            c5449g = new C5449g();
        }
        this.f15902e.put(cls, c5449g);
        return c5449g;
    }

    @Nullable
    /* renamed from: k */
    public final <T> T m17738k(a aVar) {
        return (T) this.f15899b.m17723a(aVar);
    }

    /* renamed from: l */
    public int m17739l() {
        int iIntValue = 0;
        for (Class<?> cls : this.f15901d.keySet()) {
            for (Integer num : this.f15901d.get(cls).keySet()) {
                iIntValue += num.intValue() * this.f15901d.get(cls).get(num).intValue() * m17737j(cls).mo17692b();
            }
        }
        return iIntValue;
    }

    /* renamed from: n */
    public final NavigableMap<Integer, Integer> m17741n(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.f15901d.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f15901d.put(cls, treeMap);
        return treeMap;
    }

    /* renamed from: o */
    public final boolean m17742o() {
        int i11 = this.f15904g;
        return i11 == 0 || this.f15903f / i11 >= 2;
    }

    /* renamed from: p */
    public final boolean m17743p(int i11) {
        return i11 <= this.f15903f / 2;
    }

    /* renamed from: q */
    public final boolean m17744q(int i11, Integer num) {
        if (num != null) {
            return m17742o() || num.intValue() <= i11 * 8;
        }
        return false;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5444b
    @Deprecated
    /* renamed from: e */
    public <T> void mo17697e(T t11, Class<T> cls) {
        put(t11);
    }

    /* renamed from: f */
    public final void m17733f(int i11, Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMapM17741n = m17741n(cls);
        Integer num = navigableMapM17741n.get(Integer.valueOf(i11));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapM17741n.remove(Integer.valueOf(i11));
                return;
            } else {
                navigableMapM17741n.put(Integer.valueOf(i11), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i11 + ", this: " + this);
    }

    /* renamed from: i */
    public final <T> InterfaceC5443a<T> m17736i(T t11) {
        return m17737j(t11.getClass());
    }

    /* renamed from: m */
    public final <T> T m17740m(a aVar, Class<T> cls) {
        InterfaceC5443a<T> interfaceC5443aM17737j = m17737j(cls);
        T t11 = (T) m17738k(aVar);
        if (t11 != null) {
            this.f15904g -= interfaceC5443aM17737j.mo17691a(t11) * interfaceC5443aM17737j.mo17692b();
            m17733f(interfaceC5443aM17737j.mo17691a(t11), cls);
        }
        if (t11 == null) {
            if (Log.isLoggable(interfaceC5443aM17737j.getTag(), 2)) {
                Log.v(interfaceC5443aM17737j.getTag(), "Allocated " + aVar.f15906b + " bytes");
            }
            return interfaceC5443aM17737j.newArray(aVar.f15906b);
        }
        return t11;
    }

    public C5452j(int i11) {
        this.f15899b = new C5450h<>();
        this.f15900c = new b();
        this.f15901d = new HashMap();
        this.f15902e = new HashMap();
        this.f15903f = i11;
    }
}
