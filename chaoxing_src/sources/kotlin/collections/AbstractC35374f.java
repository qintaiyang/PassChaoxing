package kotlin.collections;

import androidx.activity.C0264s;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.InterfaceC35332b1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p563f2.C32947a;
import p774n2.C37850f;
import q50.InterfaceC39210l;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nAbstractMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractMap.kt\nkotlin/collections/AbstractMap\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,153:1\n1761#2,3:154\n1740#2,3:157\n295#2,2:160\n*S KotlinDebug\n*F\n+ 1 AbstractMap.kt\nkotlin/collections/AbstractMap\n*L\n28#1:154,3\n60#1:157,3\n141#1:160,2\n*E\n"})
@InterfaceC35332b1(version = "1.1")
/* renamed from: kotlin.collections.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC35374f<K, V> implements Map<K, V>, InterfaceC39452a {

    /* renamed from: c */
    @NotNull
    public static final a f133421c = new a(null);

    /* renamed from: a */
    @Nullable
    public volatile Set<? extends K> f133422a;

    /* renamed from: b */
    @Nullable
    public volatile Collection<? extends V> f133423b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nAbstractMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractMap.kt\nkotlin/collections/AbstractMap$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,153:1\n1#2:154\n*E\n"})
    /* renamed from: kotlin.collections.f$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        /* renamed from: a */
        public final boolean m142501a(@NotNull Map.Entry<?, ?> e11, @Nullable Object obj) {
            C35645f0.m144276p(e11, "e");
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return C35645f0.m144267g(e11.getKey(), entry.getKey()) && C35645f0.m144267g(e11.getValue(), entry.getValue());
        }

        /* renamed from: b */
        public final int m142502b(@NotNull Map.Entry<?, ?> e11) {
            C35645f0.m144276p(e11, "e");
            Object key = e11.getKey();
            int iHashCode = key != null ? key.hashCode() : 0;
            Object value = e11.getValue();
            return iHashCode ^ (value != null ? value.hashCode() : 0);
        }

        @NotNull
        /* renamed from: c */
        public final String m142503c(@NotNull Map.Entry<?, ?> e11) {
            C35645f0.m144276p(e11, "e");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(e11.getKey());
            sb2.append(C32947a.f126952h);
            sb2.append(e11.getValue());
            return sb2.toString();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.collections.f$b */
    public static final class b extends AbstractC35389k<K> {

        /* renamed from: b */
        public final /* synthetic */ AbstractC35374f<K, V> f133424b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.collections.f$b$a */
        public static final class a implements Iterator<K>, InterfaceC39452a {

            /* renamed from: a */
            public final /* synthetic */ Iterator<Map.Entry<K, V>> f133425a;

            /* JADX WARN: Multi-variable type inference failed */
            public a(Iterator<? extends Map.Entry<? extends K, ? extends V>> it) {
                this.f133425a = it;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f133425a.hasNext();
            }

            @Override // java.util.Iterator
            public K next() {
                return this.f133425a.next().getKey();
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(AbstractC35374f<K, ? extends V> abstractC35374f) {
            this.f133424b = abstractC35374f;
        }

        @Override // kotlin.collections.AbstractC35343b, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return this.f133424b.containsKey(obj);
        }

        @Override // kotlin.collections.AbstractC35343b
        public int getSize() {
            return this.f133424b.size();
        }

        @Override // kotlin.collections.AbstractC35389k, kotlin.collections.AbstractC35343b, java.util.Collection, java.lang.Iterable
        public Iterator<K> iterator() {
            return new a(this.f133424b.entrySet().iterator());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.collections.f$c */
    public static final class c extends AbstractC35343b<V> {

        /* renamed from: a */
        public final /* synthetic */ AbstractC35374f<K, V> f133426a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.collections.f$c$a */
        public static final class a implements Iterator<V>, InterfaceC39452a {

            /* renamed from: a */
            public final /* synthetic */ Iterator<Map.Entry<K, V>> f133427a;

            /* JADX WARN: Multi-variable type inference failed */
            public a(Iterator<? extends Map.Entry<? extends K, ? extends V>> it) {
                this.f133427a = it;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f133427a.hasNext();
            }

            @Override // java.util.Iterator
            public V next() {
                return this.f133427a.next().getValue();
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c(AbstractC35374f<K, ? extends V> abstractC35374f) {
            this.f133426a = abstractC35374f;
        }

        @Override // kotlin.collections.AbstractC35343b, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return this.f133426a.containsValue(obj);
        }

        @Override // kotlin.collections.AbstractC35343b
        public int getSize() {
            return this.f133426a.size();
        }

        @Override // kotlin.collections.AbstractC35343b, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return new a(this.f133426a.entrySet().iterator());
        }
    }

    /* renamed from: c */
    public final boolean m142493c(@Nullable Map.Entry<?, ?> entry) {
        if (entry == null) {
            return false;
        }
        Object key = entry.getKey();
        Object value = entry.getValue();
        C35645f0.m144274n(this, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
        V v11 = get(key);
        if (!C35645f0.m144267g(value, v11)) {
            return false;
        }
        if (v11 != null) {
            return true;
        }
        C35645f0.m144274n(this, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.containsKey, *>");
        return containsKey(key);
    }

    /* renamed from: d */
    public abstract Set<Map.Entry<K, V>> m142494d();

    @Override // java.util.Map
    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (size() != map.size()) {
            return false;
        }
        Set<Map.Entry<K, V>> setEntrySet = map.entrySet();
        if (C0264s.m968a(setEntrySet) && setEntrySet.isEmpty()) {
            return true;
        }
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            if (!m142493c((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: m */
    public static final CharSequence m142492m(AbstractC35374f abstractC35374f, Map.Entry it) {
        C35645f0.m144276p(it, "it");
        return abstractC35374f.m142500l(it);
    }

    @Override // java.util.Map
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @NotNull
    /* renamed from: g */
    public Set<K> m142495g() {
        if (this.f133422a == null) {
            this.f133422a = new b(this);
        }
        Set<? extends K> set = this.f133422a;
        C35645f0.m144273m(set);
        return set;
    }

    @NotNull
    /* renamed from: i */
    public Collection<V> m142497i() {
        if (this.f133423b == null) {
            this.f133423b = new c(this);
        }
        Collection<? extends V> collection = this.f133423b;
        C35645f0.m144273m(collection);
        return collection;
    }

    /* renamed from: k */
    public final String m142499k(Object obj) {
        return obj == this ? "(this Map)" : String.valueOf(obj);
    }

    /* renamed from: l */
    public final String m142500l(Map.Entry<? extends K, ? extends V> entry) {
        return m142499k(entry.getKey()) + C32947a.f126952h + m142499k(entry.getValue());
    }

    @Override // java.util.Map
    public V put(K k11, V v11) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public V remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        if (m142498j(obj) != null) {
            return true;
        }
        return false;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        Set<Map.Entry<K, V>> setEntrySet = entrySet();
        if (C0264s.m968a(setEntrySet) && setEntrySet.isEmpty()) {
            return false;
        }
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            if (C35645f0.m144267g(((Map.Entry) it.next()).getValue(), obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
        return m142494d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    @Nullable
    public V get(Object obj) {
        Map.Entry<K, V> entryM142498j = m142498j(obj);
        if (entryM142498j != null) {
            return entryM142498j.getValue();
        }
        return null;
    }

    /* renamed from: h */
    public int m142496h() {
        return entrySet().size();
    }

    @Override // java.util.Map
    public int hashCode() {
        return entrySet().hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        if (size() == 0) {
            return true;
        }
        return false;
    }

    /* renamed from: j */
    public final Map.Entry<K, V> m142498j(K k11) {
        Object next;
        Iterator<T> it = entrySet().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (C35645f0.m144267g(((Map.Entry) next).getKey(), k11)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (Map.Entry) next;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<K> keySet() {
        return m142495g();
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return m142496h();
    }

    @NotNull
    public String toString() {
        return C35411r0.m143370r3(entrySet(), ", ", "{", C37850f.f139769d, 0, null, new InterfaceC39210l() { // from class: kotlin.collections.e
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return AbstractC35374f.m142492m(this.f133420a, (Map.Entry) obj);
            }
        }, 24, null);
    }

    @Override // java.util.Map
    public final /* bridge */ Collection<V> values() {
        return m142497i();
    }
}
