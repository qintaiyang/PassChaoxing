package com.networkbench.com.google.gson.internal;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class LinkedTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {
    private static final Comparator<Comparable> NATURAL_ORDER = new Comparator<Comparable>() { // from class: com.networkbench.com.google.gson.internal.LinkedTreeMap.1
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    };

    /* renamed from: f */
    static final /* synthetic */ boolean f112661f = true;

    /* renamed from: a */
    Comparator<? super K> f112662a;

    /* renamed from: b */
    C29781d<K, V> f112663b;

    /* renamed from: c */
    int f112664c;

    /* renamed from: d */
    int f112665d;

    /* renamed from: e */
    final C29781d<K, V> f112666e;
    private LinkedTreeMap<K, V>.C29778a entrySet;
    private LinkedTreeMap<K, V>.C29779b keySet;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.com.google.gson.internal.LinkedTreeMap$a */
    public class C29778a extends AbstractSet<Map.Entry<K, V>> {
        public C29778a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && LinkedTreeMap.this.m120388a((Map.Entry<?, ?>) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new AbstractC29780c() { // from class: com.networkbench.com.google.gson.internal.LinkedTreeMap.a.1
                {
                    LinkedTreeMap linkedTreeMap = LinkedTreeMap.this;
                }

                @Override // java.util.Iterator
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public Map.Entry<K, V> next() {
                    return m120393b();
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            C29781d<K, V> c29781dM120388a;
            if (!(obj instanceof Map.Entry) || (c29781dM120388a = LinkedTreeMap.this.m120388a((Map.Entry<?, ?>) obj)) == null) {
                return false;
            }
            LinkedTreeMap.this.m120389a((C29781d) c29781dM120388a, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedTreeMap.this.f112664c;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.com.google.gson.internal.LinkedTreeMap$b */
    public class C29779b extends AbstractSet<K> {
        public C29779b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return LinkedTreeMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new AbstractC29780c() { // from class: com.networkbench.com.google.gson.internal.LinkedTreeMap.b.1
                {
                    LinkedTreeMap linkedTreeMap = LinkedTreeMap.this;
                }

                @Override // java.util.Iterator
                public K next() {
                    return m120393b().f112680f;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return LinkedTreeMap.this.m120390b(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedTreeMap.this.f112664c;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.com.google.gson.internal.LinkedTreeMap$c */
    public abstract class AbstractC29780c<T> implements Iterator<T> {

        /* renamed from: b */
        C29781d<K, V> f112671b;

        /* renamed from: c */
        C29781d<K, V> f112672c;

        /* renamed from: d */
        int f112673d;

        private AbstractC29780c() {
            this.f112671b = LinkedTreeMap.this.f112666e.f112678d;
            this.f112672c = null;
            this.f112673d = LinkedTreeMap.this.f112665d;
        }

        /* renamed from: b */
        public final C29781d<K, V> m120393b() {
            C29781d<K, V> c29781d = this.f112671b;
            LinkedTreeMap linkedTreeMap = LinkedTreeMap.this;
            if (c29781d == linkedTreeMap.f112666e) {
                throw new NoSuchElementException();
            }
            if (linkedTreeMap.f112665d != this.f112673d) {
                throw new ConcurrentModificationException();
            }
            this.f112671b = c29781d.f112678d;
            this.f112672c = c29781d;
            return c29781d;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f112671b != LinkedTreeMap.this.f112666e;
        }

        @Override // java.util.Iterator
        public final void remove() {
            C29781d<K, V> c29781d = this.f112672c;
            if (c29781d == null) {
                throw new IllegalStateException();
            }
            LinkedTreeMap.this.m120389a((C29781d) c29781d, true);
            this.f112672c = null;
            this.f112673d = LinkedTreeMap.this.f112665d;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.com.google.gson.internal.LinkedTreeMap$d */
    public static final class C29781d<K, V> implements Map.Entry<K, V> {

        /* renamed from: a */
        C29781d<K, V> f112675a;

        /* renamed from: b */
        C29781d<K, V> f112676b;

        /* renamed from: c */
        C29781d<K, V> f112677c;

        /* renamed from: d */
        C29781d<K, V> f112678d;

        /* renamed from: e */
        C29781d<K, V> f112679e;

        /* renamed from: f */
        final K f112680f;

        /* renamed from: g */
        V f112681g;

        /* renamed from: h */
        int f112682h;

        public C29781d() {
            this.f112680f = null;
            this.f112679e = this;
            this.f112678d = this;
        }

        /* renamed from: a */
        public C29781d<K, V> m120394a() {
            C29781d<K, V> c29781d = this;
            for (C29781d<K, V> c29781d2 = this.f112676b; c29781d2 != null; c29781d2 = c29781d2.f112676b) {
                c29781d = c29781d2;
            }
            return c29781d;
        }

        /* renamed from: b */
        public C29781d<K, V> m120395b() {
            C29781d<K, V> c29781d = this;
            for (C29781d<K, V> c29781d2 = this.f112677c; c29781d2 != null; c29781d2 = c29781d2.f112677c) {
                c29781d = c29781d2;
            }
            return c29781d;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                K k11 = this.f112680f;
                if (k11 != null ? k11.equals(entry.getKey()) : entry.getKey() == null) {
                    V v11 = this.f112681g;
                    if (v11 == null) {
                        if (entry.getValue() == null) {
                            return true;
                        }
                    } else if (v11.equals(entry.getValue())) {
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f112680f;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f112681g;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k11 = this.f112680f;
            int iHashCode = k11 == null ? 0 : k11.hashCode();
            V v11 = this.f112681g;
            return iHashCode ^ (v11 != null ? v11.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v11) {
            V v12 = this.f112681g;
            this.f112681g = v11;
            return v12;
        }

        public String toString() {
            return this.f112680f + "=" + this.f112681g;
        }

        public C29781d(C29781d<K, V> c29781d, K k11, C29781d<K, V> c29781d2, C29781d<K, V> c29781d3) {
            this.f112675a = c29781d;
            this.f112680f = k11;
            this.f112682h = 1;
            this.f112678d = c29781d2;
            this.f112679e = c29781d3;
            c29781d3.f112678d = this;
            c29781d2.f112679e = this;
        }
    }

    public LinkedTreeMap() {
        this(NATURAL_ORDER);
    }

    /* renamed from: a */
    public C29781d<K, V> m120387a(K k11, boolean z11) {
        int iCompareTo;
        C29781d<K, V> c29781d;
        Comparator<? super K> comparator = this.f112662a;
        C29781d<K, V> c29781d2 = this.f112663b;
        if (c29781d2 != null) {
            Comparable comparable = comparator == NATURAL_ORDER ? (Comparable) k11 : null;
            while (true) {
                iCompareTo = comparable != null ? comparable.compareTo(c29781d2.f112680f) : comparator.compare(k11, c29781d2.f112680f);
                if (iCompareTo == 0) {
                    return c29781d2;
                }
                C29781d<K, V> c29781d3 = iCompareTo < 0 ? c29781d2.f112676b : c29781d2.f112677c;
                if (c29781d3 == null) {
                    break;
                }
                c29781d2 = c29781d3;
            }
        } else {
            iCompareTo = 0;
        }
        if (!z11) {
            return null;
        }
        C29781d<K, V> c29781d4 = this.f112666e;
        if (c29781d2 != null) {
            c29781d = new C29781d<>(c29781d2, k11, c29781d4, c29781d4.f112679e);
            if (iCompareTo < 0) {
                c29781d2.f112676b = c29781d;
            } else {
                c29781d2.f112677c = c29781d;
            }
            rebalance(c29781d2, true);
        } else {
            if (comparator == NATURAL_ORDER && !(k11 instanceof Comparable)) {
                throw new ClassCastException(k11.getClass().getName() + " is not Comparable");
            }
            c29781d = new C29781d<>(c29781d2, k11, c29781d4, c29781d4.f112679e);
            this.f112663b = c29781d;
        }
        this.f112664c++;
        this.f112665d++;
        return c29781d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.f112663b = null;
        this.f112664c = 0;
        this.f112665d++;
        C29781d<K, V> c29781d = this.f112666e;
        c29781d.f112679e = c29781d;
        c29781d.f112678d = c29781d;
    }

    public LinkedTreeMap(Comparator<? super K> comparator) {
        this.f112664c = 0;
        this.f112665d = 0;
        this.f112666e = new C29781d<>();
        this.f112662a = comparator == null ? NATURAL_ORDER : comparator;
    }

    private boolean equal(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    private void rebalance(C29781d<K, V> c29781d, boolean z11) {
        while (c29781d != null) {
            C29781d<K, V> c29781d2 = c29781d.f112676b;
            C29781d<K, V> c29781d3 = c29781d.f112677c;
            int i11 = c29781d2 != null ? c29781d2.f112682h : 0;
            int i12 = c29781d3 != null ? c29781d3.f112682h : 0;
            int i13 = i11 - i12;
            if (i13 == -2) {
                C29781d<K, V> c29781d4 = c29781d3.f112676b;
                C29781d<K, V> c29781d5 = c29781d3.f112677c;
                int i14 = (c29781d4 != null ? c29781d4.f112682h : 0) - (c29781d5 != null ? c29781d5.f112682h : 0);
                if (i14 == -1 || (i14 == 0 && !z11)) {
                    rotateLeft(c29781d);
                } else {
                    if (!f112661f && i14 != 1) {
                        throw new AssertionError();
                    }
                    rotateRight(c29781d3);
                    rotateLeft(c29781d);
                }
                if (z11) {
                    return;
                }
            } else if (i13 == 2) {
                C29781d<K, V> c29781d6 = c29781d2.f112676b;
                C29781d<K, V> c29781d7 = c29781d2.f112677c;
                int i15 = (c29781d6 != null ? c29781d6.f112682h : 0) - (c29781d7 != null ? c29781d7.f112682h : 0);
                if (i15 == 1 || (i15 == 0 && !z11)) {
                    rotateRight(c29781d);
                } else {
                    if (!f112661f && i15 != -1) {
                        throw new AssertionError();
                    }
                    rotateLeft(c29781d2);
                    rotateRight(c29781d);
                }
                if (z11) {
                    return;
                }
            } else if (i13 == 0) {
                c29781d.f112682h = i11 + 1;
                if (z11) {
                    return;
                }
            } else {
                if (!f112661f && i13 != -1 && i13 != 1) {
                    throw new AssertionError();
                }
                c29781d.f112682h = Math.max(i11, i12) + 1;
                if (!z11) {
                    return;
                }
            }
            c29781d = c29781d.f112675a;
        }
    }

    private void replaceInParent(C29781d<K, V> c29781d, C29781d<K, V> c29781d2) {
        C29781d<K, V> c29781d3 = c29781d.f112675a;
        c29781d.f112675a = null;
        if (c29781d2 != null) {
            c29781d2.f112675a = c29781d3;
        }
        if (c29781d3 == null) {
            this.f112663b = c29781d2;
            return;
        }
        if (c29781d3.f112676b == c29781d) {
            c29781d3.f112676b = c29781d2;
        } else {
            if (!f112661f && c29781d3.f112677c != c29781d) {
                throw new AssertionError();
            }
            c29781d3.f112677c = c29781d2;
        }
    }

    private void rotateLeft(C29781d<K, V> c29781d) {
        C29781d<K, V> c29781d2 = c29781d.f112676b;
        C29781d<K, V> c29781d3 = c29781d.f112677c;
        C29781d<K, V> c29781d4 = c29781d3.f112676b;
        C29781d<K, V> c29781d5 = c29781d3.f112677c;
        c29781d.f112677c = c29781d4;
        if (c29781d4 != null) {
            c29781d4.f112675a = c29781d;
        }
        replaceInParent(c29781d, c29781d3);
        c29781d3.f112676b = c29781d;
        c29781d.f112675a = c29781d3;
        int iMax = Math.max(c29781d2 != null ? c29781d2.f112682h : 0, c29781d4 != null ? c29781d4.f112682h : 0) + 1;
        c29781d.f112682h = iMax;
        c29781d3.f112682h = Math.max(iMax, c29781d5 != null ? c29781d5.f112682h : 0) + 1;
    }

    private void rotateRight(C29781d<K, V> c29781d) {
        C29781d<K, V> c29781d2 = c29781d.f112676b;
        C29781d<K, V> c29781d3 = c29781d.f112677c;
        C29781d<K, V> c29781d4 = c29781d2.f112676b;
        C29781d<K, V> c29781d5 = c29781d2.f112677c;
        c29781d.f112676b = c29781d5;
        if (c29781d5 != null) {
            c29781d5.f112675a = c29781d;
        }
        replaceInParent(c29781d, c29781d2);
        c29781d2.f112677c = c29781d;
        c29781d.f112675a = c29781d2;
        int iMax = Math.max(c29781d3 != null ? c29781d3.f112682h : 0, c29781d5 != null ? c29781d5.f112682h : 0) + 1;
        c29781d.f112682h = iMax;
        c29781d2.f112682h = Math.max(iMax, c29781d4 != null ? c29781d4.f112682h : 0) + 1;
    }

    private Object writeReplace() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        LinkedTreeMap<K, V>.C29778a c29778a = this.entrySet;
        if (c29778a != null) {
            return c29778a;
        }
        LinkedTreeMap<K, V>.C29778a c29778a2 = new C29778a();
        this.entrySet = c29778a2;
        return c29778a2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        LinkedTreeMap<K, V>.C29779b c29779b = this.keySet;
        if (c29779b != null) {
            return c29779b;
        }
        LinkedTreeMap<K, V>.C29779b c29779b2 = new C29779b();
        this.keySet = c29779b2;
        return c29779b2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k11, V v11) {
        if (k11 == null) {
            throw new NullPointerException("key == null");
        }
        C29781d<K, V> c29781dM120387a = m120387a((LinkedTreeMap<K, V>) k11, true);
        V v12 = c29781dM120387a.f112681g;
        c29781dM120387a.f112681g = v11;
        return v12;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f112664c;
    }

    /* renamed from: b */
    public C29781d<K, V> m120390b(Object obj) {
        C29781d<K, V> c29781dM120386a = m120386a(obj);
        if (c29781dM120386a != null) {
            m120389a((C29781d) c29781dM120386a, true);
        }
        return c29781dM120386a;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (m120386a(obj) != null) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        C29781d<K, V> c29781dM120386a = m120386a(obj);
        if (c29781dM120386a != null) {
            return c29781dM120386a.f112681g;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        C29781d<K, V> c29781dM120390b = m120390b(obj);
        if (c29781dM120390b != null) {
            return c29781dM120390b.f112681g;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public C29781d<K, V> m120386a(Object obj) {
        if (obj != 0) {
            try {
                return m120387a((LinkedTreeMap<K, V>) obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    /* renamed from: a */
    public C29781d<K, V> m120388a(Map.Entry<?, ?> entry) {
        C29781d<K, V> c29781dM120386a = m120386a(entry.getKey());
        if (c29781dM120386a == null || !equal(c29781dM120386a.f112681g, entry.getValue())) {
            return null;
        }
        return c29781dM120386a;
    }

    /* renamed from: a */
    public void m120389a(C29781d<K, V> c29781d, boolean z11) {
        int i11;
        if (z11) {
            C29781d<K, V> c29781d2 = c29781d.f112679e;
            c29781d2.f112678d = c29781d.f112678d;
            c29781d.f112678d.f112679e = c29781d2;
        }
        C29781d<K, V> c29781d3 = c29781d.f112676b;
        C29781d<K, V> c29781d4 = c29781d.f112677c;
        C29781d<K, V> c29781d5 = c29781d.f112675a;
        int i12 = 0;
        if (c29781d3 != null && c29781d4 != null) {
            C29781d<K, V> c29781dM120395b = c29781d3.f112682h > c29781d4.f112682h ? c29781d3.m120395b() : c29781d4.m120394a();
            m120389a((C29781d) c29781dM120395b, false);
            C29781d<K, V> c29781d6 = c29781d.f112676b;
            if (c29781d6 != null) {
                i11 = c29781d6.f112682h;
                c29781dM120395b.f112676b = c29781d6;
                c29781d6.f112675a = c29781dM120395b;
                c29781d.f112676b = null;
            } else {
                i11 = 0;
            }
            C29781d<K, V> c29781d7 = c29781d.f112677c;
            if (c29781d7 != null) {
                i12 = c29781d7.f112682h;
                c29781dM120395b.f112677c = c29781d7;
                c29781d7.f112675a = c29781dM120395b;
                c29781d.f112677c = null;
            }
            c29781dM120395b.f112682h = Math.max(i11, i12) + 1;
            replaceInParent(c29781d, c29781dM120395b);
            return;
        }
        if (c29781d3 != null) {
            replaceInParent(c29781d, c29781d3);
            c29781d.f112676b = null;
        } else if (c29781d4 != null) {
            replaceInParent(c29781d, c29781d4);
            c29781d.f112677c = null;
        } else {
            replaceInParent(c29781d, null);
        }
        rebalance(c29781d5, false);
        this.f112664c--;
        this.f112665d++;
    }
}
