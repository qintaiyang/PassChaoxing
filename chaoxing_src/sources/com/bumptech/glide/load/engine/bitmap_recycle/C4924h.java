package com.bumptech.glide.load.engine.bitmap_recycle;

import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4930n;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4924h<K extends InterfaceC4930n, V> {

    /* renamed from: a */
    public final a<K, V> f14162a = new a<>();

    /* renamed from: b */
    public final Map<K, a<K, V>> f14163b = new HashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.h$a */
    public static class a<K, V> {

        /* renamed from: a */
        public final K f14164a;

        /* renamed from: b */
        public List<V> f14165b;

        /* renamed from: c */
        public a<K, V> f14166c;

        /* renamed from: d */
        public a<K, V> f14167d;

        public a() {
            this(null);
        }

        public a(K k9) {
            this.f14167d = this;
            this.f14166c = this;
            this.f14164a = k9;
        }

        /* renamed from: a */
        public void m14458a(V v9) {
            if (this.f14165b == null) {
                this.f14165b = new ArrayList();
            }
            this.f14165b.add(v9);
        }

        /* renamed from: c */
        public int m14460c() {
            List<V> list = this.f14165b;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        @Nullable
        /* renamed from: b */
        public V m14459b() {
            int iM14460c = m14460c();
            if (iM14460c > 0) {
                return this.f14165b.remove(iM14460c - 1);
            }
            return null;
        }
    }

    /* renamed from: e */
    public static <K, V> void m14451e(a<K, V> aVar) {
        a<K, V> aVar2 = aVar.f14167d;
        aVar2.f14166c = aVar.f14166c;
        aVar.f14166c.f14167d = aVar2;
    }

    /* renamed from: g */
    public static <K, V> void m14452g(a<K, V> aVar) {
        aVar.f14166c.f14167d = aVar;
        aVar.f14167d.f14166c = aVar;
    }

    @Nullable
    /* renamed from: a */
    public V m14453a(K k9) {
        a<K, V> aVar = this.f14163b.get(k9);
        if (aVar == null) {
            aVar = new a<>(k9);
            this.f14163b.put(k9, aVar);
        } else {
            k9.mo14435a();
        }
        m14454b(aVar);
        return aVar.m14459b();
    }

    /* renamed from: d */
    public void m14456d(K k9, V v9) {
        a<K, V> aVar = this.f14163b.get(k9);
        if (aVar == null) {
            aVar = new a<>(k9);
            m14455c(aVar);
            this.f14163b.put(k9, aVar);
        } else {
            k9.mo14435a();
        }
        aVar.m14458a(v9);
    }

    @Nullable
    /* renamed from: f */
    public V m14457f() {
        for (a aVar = this.f14162a.f14167d; !aVar.equals(this.f14162a); aVar = aVar.f14167d) {
            V v9 = (V) aVar.m14459b();
            if (v9 != null) {
                return v9;
            }
            m14451e(aVar);
            this.f14163b.remove(aVar.f14164a);
            ((InterfaceC4930n) aVar.f14164a).mo14435a();
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
        a aVar = this.f14162a.f14166c;
        boolean z9 = false;
        while (!aVar.equals(this.f14162a)) {
            sb.append('{');
            sb.append(aVar.f14164a);
            sb.append(':');
            sb.append(aVar.m14460c());
            sb.append("}, ");
            aVar = aVar.f14166c;
            z9 = true;
        }
        if (z9) {
            sb.delete(sb.length() - 2, sb.length());
        }
        sb.append(" )");
        return sb.toString();
    }

    /* renamed from: b */
    public final void m14454b(a<K, V> aVar) {
        m14451e(aVar);
        a<K, V> aVar2 = this.f14162a;
        aVar.f14167d = aVar2;
        aVar.f14166c = aVar2.f14166c;
        m14452g(aVar);
    }

    /* renamed from: c */
    public final void m14455c(a<K, V> aVar) {
        m14451e(aVar);
        a<K, V> aVar2 = this.f14162a;
        aVar.f14167d = aVar2.f14167d;
        aVar.f14166c = aVar2;
        m14452g(aVar);
    }
}
