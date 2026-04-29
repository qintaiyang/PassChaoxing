package com.bumptech.glide.load.engine.bitmap_recycle;

import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5456n;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5450h<K extends InterfaceC5456n, V> {

    /* renamed from: a */
    public final a<K, V> f15889a = new a<>();

    /* renamed from: b */
    public final Map<K, a<K, V>> f15890b = new HashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.h$a */
    public static class a<K, V> {

        /* renamed from: a */
        public final K f15891a;

        /* renamed from: b */
        public List<V> f15892b;

        /* renamed from: c */
        public a<K, V> f15893c;

        /* renamed from: d */
        public a<K, V> f15894d;

        public a() {
            this(null);
        }

        public a(K k11) {
            this.f15894d = this;
            this.f15893c = this;
            this.f15891a = k11;
        }

        /* renamed from: a */
        public void m17728a(V v11) {
            if (this.f15892b == null) {
                this.f15892b = new ArrayList();
            }
            this.f15892b.add(v11);
        }

        /* renamed from: c */
        public int m17730c() {
            List<V> list = this.f15892b;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        @Nullable
        /* renamed from: b */
        public V m17729b() {
            int iM17730c = m17730c();
            if (iM17730c > 0) {
                return this.f15892b.remove(iM17730c - 1);
            }
            return null;
        }
    }

    /* renamed from: e */
    public static <K, V> void m17721e(a<K, V> aVar) {
        a<K, V> aVar2 = aVar.f15894d;
        aVar2.f15893c = aVar.f15893c;
        aVar.f15893c.f15894d = aVar2;
    }

    /* renamed from: g */
    public static <K, V> void m17722g(a<K, V> aVar) {
        aVar.f15893c.f15894d = aVar;
        aVar.f15894d.f15893c = aVar;
    }

    @Nullable
    /* renamed from: a */
    public V m17723a(K k11) {
        a<K, V> aVar = this.f15890b.get(k11);
        if (aVar == null) {
            aVar = new a<>(k11);
            this.f15890b.put(k11, aVar);
        } else {
            k11.mo17705a();
        }
        m17724b(aVar);
        return aVar.m17729b();
    }

    /* renamed from: d */
    public void m17726d(K k11, V v11) {
        a<K, V> aVar = this.f15890b.get(k11);
        if (aVar == null) {
            aVar = new a<>(k11);
            m17725c(aVar);
            this.f15890b.put(k11, aVar);
        } else {
            k11.mo17705a();
        }
        aVar.m17728a(v11);
    }

    @Nullable
    /* renamed from: f */
    public V m17727f() {
        for (a aVar = this.f15889a.f15894d; !aVar.equals(this.f15889a); aVar = aVar.f15894d) {
            V v11 = (V) aVar.m17729b();
            if (v11 != null) {
                return v11;
            }
            m17721e(aVar);
            this.f15890b.remove(aVar.f15891a);
            ((InterfaceC5456n) aVar.f15891a).mo17705a();
        }
        return null;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("GroupedLinkedMap( ");
        a aVar = this.f15889a.f15893c;
        boolean z11 = false;
        while (!aVar.equals(this.f15889a)) {
            sb2.append('{');
            sb2.append(aVar.f15891a);
            sb2.append(':');
            sb2.append(aVar.m17730c());
            sb2.append("}, ");
            aVar = aVar.f15893c;
            z11 = true;
        }
        if (z11) {
            sb2.delete(sb2.length() - 2, sb2.length());
        }
        sb2.append(" )");
        return sb2.toString();
    }

    /* renamed from: b */
    public final void m17724b(a<K, V> aVar) {
        m17721e(aVar);
        a<K, V> aVar2 = this.f15889a;
        aVar.f15894d = aVar2;
        aVar.f15893c = aVar2.f15893c;
        m17722g(aVar);
    }

    /* renamed from: c */
    public final void m17725c(a<K, V> aVar) {
        m17721e(aVar);
        a<K, V> aVar2 = this.f15889a;
        aVar.f15894d = aVar2.f15894d;
        aVar.f15893c = aVar2;
        m17722g(aVar);
    }
}
