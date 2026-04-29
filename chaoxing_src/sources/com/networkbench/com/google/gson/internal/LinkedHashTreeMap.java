package com.networkbench.com.google.gson.internal;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class LinkedHashTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {
    private static final Comparator<Comparable> NATURAL_ORDER = new Comparator<Comparable>() { // from class: com.networkbench.com.google.gson.internal.LinkedHashTreeMap.1
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    };

    /* renamed from: g */
    static final /* synthetic */ boolean f112632g = true;

    /* renamed from: a */
    Comparator<? super K> f112633a;

    /* renamed from: b */
    C29776f<K, V>[] f112634b;

    /* renamed from: c */
    final C29776f<K, V> f112635c;

    /* renamed from: d */
    int f112636d;

    /* renamed from: e */
    int f112637e;
    private LinkedHashTreeMap<K, V>.C29773c entrySet;

    /* renamed from: f */
    int f112638f;
    private LinkedHashTreeMap<K, V>.C29774d keySet;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.com.google.gson.internal.LinkedHashTreeMap$c */
    public class C29773c extends AbstractSet<Map.Entry<K, V>> {
        public C29773c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedHashTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && LinkedHashTreeMap.this.m120373a((Map.Entry<?, ?>) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new AbstractC29775e() { // from class: com.networkbench.com.google.gson.internal.LinkedHashTreeMap.c.1
                {
                    LinkedHashTreeMap linkedHashTreeMap = LinkedHashTreeMap.this;
                }

                @Override // java.util.Iterator
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public Map.Entry<K, V> next() {
                    return m120383b();
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            C29776f<K, V> c29776fM120373a;
            if (!(obj instanceof Map.Entry) || (c29776fM120373a = LinkedHashTreeMap.this.m120373a((Map.Entry<?, ?>) obj)) == null) {
                return false;
            }
            LinkedHashTreeMap.this.m120374a((C29776f) c29776fM120373a, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedHashTreeMap.this.f112636d;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.com.google.gson.internal.LinkedHashTreeMap$d */
    public class C29774d extends AbstractSet<K> {
        public C29774d() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedHashTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return LinkedHashTreeMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new AbstractC29775e() { // from class: com.networkbench.com.google.gson.internal.LinkedHashTreeMap.d.1
                {
                    LinkedHashTreeMap linkedHashTreeMap = LinkedHashTreeMap.this;
                }

                @Override // java.util.Iterator
                public K next() {
                    return m120383b().f112657f;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return LinkedHashTreeMap.this.m120375b(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedHashTreeMap.this.f112636d;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.com.google.gson.internal.LinkedHashTreeMap$e */
    public abstract class AbstractC29775e<T> implements Iterator<T> {

        /* renamed from: b */
        C29776f<K, V> f112648b;

        /* renamed from: c */
        C29776f<K, V> f112649c;

        /* renamed from: d */
        int f112650d;

        private AbstractC29775e() {
            this.f112648b = LinkedHashTreeMap.this.f112635c.f112655d;
            this.f112649c = null;
            this.f112650d = LinkedHashTreeMap.this.f112637e;
        }

        /* renamed from: b */
        public final C29776f<K, V> m120383b() {
            C29776f<K, V> c29776f = this.f112648b;
            LinkedHashTreeMap linkedHashTreeMap = LinkedHashTreeMap.this;
            if (c29776f == linkedHashTreeMap.f112635c) {
                throw new NoSuchElementException();
            }
            if (linkedHashTreeMap.f112637e != this.f112650d) {
                throw new ConcurrentModificationException();
            }
            this.f112648b = c29776f.f112655d;
            this.f112649c = c29776f;
            return c29776f;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f112648b != LinkedHashTreeMap.this.f112635c;
        }

        @Override // java.util.Iterator
        public final void remove() {
            C29776f<K, V> c29776f = this.f112649c;
            if (c29776f == null) {
                throw new IllegalStateException();
            }
            LinkedHashTreeMap.this.m120374a((C29776f) c29776f, true);
            this.f112649c = null;
            this.f112650d = LinkedHashTreeMap.this.f112637e;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.com.google.gson.internal.LinkedHashTreeMap$f */
    public static final class C29776f<K, V> implements Map.Entry<K, V> {

        /* renamed from: a */
        C29776f<K, V> f112652a;

        /* renamed from: b */
        C29776f<K, V> f112653b;

        /* renamed from: c */
        C29776f<K, V> f112654c;

        /* renamed from: d */
        C29776f<K, V> f112655d;

        /* renamed from: e */
        C29776f<K, V> f112656e;

        /* renamed from: f */
        final K f112657f;

        /* renamed from: g */
        final int f112658g;

        /* renamed from: h */
        V f112659h;

        /* renamed from: i */
        int f112660i;

        public C29776f() {
            this.f112657f = null;
            this.f112658g = -1;
            this.f112656e = this;
            this.f112655d = this;
        }

        /* renamed from: a */
        public C29776f<K, V> m120384a() {
            C29776f<K, V> c29776f = this;
            for (C29776f<K, V> c29776f2 = this.f112653b; c29776f2 != null; c29776f2 = c29776f2.f112653b) {
                c29776f = c29776f2;
            }
            return c29776f;
        }

        /* renamed from: b */
        public C29776f<K, V> m120385b() {
            C29776f<K, V> c29776f = this;
            for (C29776f<K, V> c29776f2 = this.f112654c; c29776f2 != null; c29776f2 = c29776f2.f112654c) {
                c29776f = c29776f2;
            }
            return c29776f;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                K k11 = this.f112657f;
                if (k11 != null ? k11.equals(entry.getKey()) : entry.getKey() == null) {
                    V v11 = this.f112659h;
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
            return this.f112657f;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f112659h;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k11 = this.f112657f;
            int iHashCode = k11 == null ? 0 : k11.hashCode();
            V v11 = this.f112659h;
            return iHashCode ^ (v11 != null ? v11.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v11) {
            V v12 = this.f112659h;
            this.f112659h = v11;
            return v12;
        }

        public String toString() {
            return this.f112657f + "=" + this.f112659h;
        }

        public C29776f(C29776f<K, V> c29776f, K k11, int i11, C29776f<K, V> c29776f2, C29776f<K, V> c29776f3) {
            this.f112652a = c29776f;
            this.f112657f = k11;
            this.f112658g = i11;
            this.f112660i = 1;
            this.f112655d = c29776f2;
            this.f112656e = c29776f3;
            c29776f3.f112655d = this;
            c29776f2.f112656e = this;
        }
    }

    public LinkedHashTreeMap() {
        this(NATURAL_ORDER);
    }

    /* renamed from: a */
    public C29776f<K, V> m120372a(K k11, boolean z11) {
        int i11;
        C29776f<K, V> c29776f;
        Comparator<? super K> comparator = this.f112633a;
        C29776f<K, V>[] c29776fArr = this.f112634b;
        int iSecondaryHash = secondaryHash(k11.hashCode());
        int length = (c29776fArr.length - 1) & iSecondaryHash;
        C29776f<K, V> c29776f2 = c29776fArr[length];
        if (c29776f2 != null) {
            Comparable comparable = comparator == NATURAL_ORDER ? (Comparable) k11 : null;
            while (true) {
                int iCompareTo = comparable != null ? comparable.compareTo(c29776f2.f112657f) : comparator.compare(k11, c29776f2.f112657f);
                if (iCompareTo == 0) {
                    return c29776f2;
                }
                C29776f<K, V> c29776f3 = iCompareTo < 0 ? c29776f2.f112653b : c29776f2.f112654c;
                if (c29776f3 == null) {
                    i11 = iCompareTo;
                    break;
                }
                c29776f2 = c29776f3;
            }
        } else {
            i11 = 0;
        }
        if (!z11) {
            return null;
        }
        C29776f<K, V> c29776f4 = this.f112635c;
        if (c29776f2 != null) {
            C29776f<K, V> c29776f5 = c29776f2;
            c29776f = new C29776f<>(c29776f5, k11, iSecondaryHash, c29776f4, c29776f4.f112656e);
            if (i11 < 0) {
                c29776f5.f112653b = c29776f;
            } else {
                c29776f5.f112654c = c29776f;
            }
            rebalance(c29776f5, true);
        } else {
            if (comparator == NATURAL_ORDER && !(k11 instanceof Comparable)) {
                throw new ClassCastException(k11.getClass().getName() + " is not Comparable");
            }
            c29776f = new C29776f<>(c29776f2, k11, iSecondaryHash, c29776f4, c29776f4.f112656e);
            c29776fArr[length] = c29776f;
        }
        int i12 = this.f112636d;
        this.f112636d = i12 + 1;
        if (i12 > this.f112638f) {
            doubleCapacity();
        }
        this.f112637e++;
        return c29776f;
    }

    public LinkedHashTreeMap(Comparator<? super K> comparator) {
        this.f112636d = 0;
        this.f112637e = 0;
        this.f112633a = comparator == null ? NATURAL_ORDER : comparator;
        this.f112635c = new C29776f<>();
        C29776f<K, V>[] c29776fArr = new C29776f[16];
        this.f112634b = c29776fArr;
        this.f112638f = (c29776fArr.length / 2) + (c29776fArr.length / 4);
    }

    private void doubleCapacity() {
        C29776f<K, V>[] c29776fArrM120370a = m120370a((C29776f[]) this.f112634b);
        this.f112634b = c29776fArrM120370a;
        this.f112638f = (c29776fArrM120370a.length / 2) + (c29776fArrM120370a.length / 4);
    }

    private boolean equal(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    private void rebalance(C29776f<K, V> c29776f, boolean z11) {
        while (c29776f != null) {
            C29776f<K, V> c29776f2 = c29776f.f112653b;
            C29776f<K, V> c29776f3 = c29776f.f112654c;
            int i11 = c29776f2 != null ? c29776f2.f112660i : 0;
            int i12 = c29776f3 != null ? c29776f3.f112660i : 0;
            int i13 = i11 - i12;
            if (i13 == -2) {
                C29776f<K, V> c29776f4 = c29776f3.f112653b;
                C29776f<K, V> c29776f5 = c29776f3.f112654c;
                int i14 = (c29776f4 != null ? c29776f4.f112660i : 0) - (c29776f5 != null ? c29776f5.f112660i : 0);
                if (i14 == -1 || (i14 == 0 && !z11)) {
                    rotateLeft(c29776f);
                } else {
                    if (!f112632g && i14 != 1) {
                        throw new AssertionError();
                    }
                    rotateRight(c29776f3);
                    rotateLeft(c29776f);
                }
                if (z11) {
                    return;
                }
            } else if (i13 == 2) {
                C29776f<K, V> c29776f6 = c29776f2.f112653b;
                C29776f<K, V> c29776f7 = c29776f2.f112654c;
                int i15 = (c29776f6 != null ? c29776f6.f112660i : 0) - (c29776f7 != null ? c29776f7.f112660i : 0);
                if (i15 == 1 || (i15 == 0 && !z11)) {
                    rotateRight(c29776f);
                } else {
                    if (!f112632g && i15 != -1) {
                        throw new AssertionError();
                    }
                    rotateLeft(c29776f2);
                    rotateRight(c29776f);
                }
                if (z11) {
                    return;
                }
            } else if (i13 == 0) {
                c29776f.f112660i = i11 + 1;
                if (z11) {
                    return;
                }
            } else {
                if (!f112632g && i13 != -1 && i13 != 1) {
                    throw new AssertionError();
                }
                c29776f.f112660i = Math.max(i11, i12) + 1;
                if (!z11) {
                    return;
                }
            }
            c29776f = c29776f.f112652a;
        }
    }

    private void replaceInParent(C29776f<K, V> c29776f, C29776f<K, V> c29776f2) {
        C29776f<K, V> c29776f3 = c29776f.f112652a;
        c29776f.f112652a = null;
        if (c29776f2 != null) {
            c29776f2.f112652a = c29776f3;
        }
        if (c29776f3 == null) {
            int i11 = c29776f.f112658g;
            this.f112634b[i11 & (r0.length - 1)] = c29776f2;
        } else if (c29776f3.f112653b == c29776f) {
            c29776f3.f112653b = c29776f2;
        } else {
            if (!f112632g && c29776f3.f112654c != c29776f) {
                throw new AssertionError();
            }
            c29776f3.f112654c = c29776f2;
        }
    }

    private void rotateLeft(C29776f<K, V> c29776f) {
        C29776f<K, V> c29776f2 = c29776f.f112653b;
        C29776f<K, V> c29776f3 = c29776f.f112654c;
        C29776f<K, V> c29776f4 = c29776f3.f112653b;
        C29776f<K, V> c29776f5 = c29776f3.f112654c;
        c29776f.f112654c = c29776f4;
        if (c29776f4 != null) {
            c29776f4.f112652a = c29776f;
        }
        replaceInParent(c29776f, c29776f3);
        c29776f3.f112653b = c29776f;
        c29776f.f112652a = c29776f3;
        int iMax = Math.max(c29776f2 != null ? c29776f2.f112660i : 0, c29776f4 != null ? c29776f4.f112660i : 0) + 1;
        c29776f.f112660i = iMax;
        c29776f3.f112660i = Math.max(iMax, c29776f5 != null ? c29776f5.f112660i : 0) + 1;
    }

    private void rotateRight(C29776f<K, V> c29776f) {
        C29776f<K, V> c29776f2 = c29776f.f112653b;
        C29776f<K, V> c29776f3 = c29776f.f112654c;
        C29776f<K, V> c29776f4 = c29776f2.f112653b;
        C29776f<K, V> c29776f5 = c29776f2.f112654c;
        c29776f.f112653b = c29776f5;
        if (c29776f5 != null) {
            c29776f5.f112652a = c29776f;
        }
        replaceInParent(c29776f, c29776f2);
        c29776f2.f112654c = c29776f;
        c29776f.f112652a = c29776f2;
        int iMax = Math.max(c29776f3 != null ? c29776f3.f112660i : 0, c29776f5 != null ? c29776f5.f112660i : 0) + 1;
        c29776f.f112660i = iMax;
        c29776f2.f112660i = Math.max(iMax, c29776f4 != null ? c29776f4.f112660i : 0) + 1;
    }

    private static int secondaryHash(int i11) {
        int i12 = i11 ^ ((i11 >>> 20) ^ (i11 >>> 12));
        return (i12 >>> 4) ^ ((i12 >>> 7) ^ i12);
    }

    private Object writeReplace() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Arrays.fill(this.f112634b, (Object) null);
        this.f112636d = 0;
        this.f112637e++;
        C29776f<K, V> c29776f = this.f112635c;
        C29776f<K, V> c29776f2 = c29776f.f112655d;
        while (c29776f2 != c29776f) {
            C29776f<K, V> c29776f3 = c29776f2.f112655d;
            c29776f2.f112656e = null;
            c29776f2.f112655d = null;
            c29776f2 = c29776f3;
        }
        c29776f.f112656e = c29776f;
        c29776f.f112655d = c29776f;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        LinkedHashTreeMap<K, V>.C29773c c29773c = this.entrySet;
        if (c29773c != null) {
            return c29773c;
        }
        LinkedHashTreeMap<K, V>.C29773c c29773c2 = new C29773c();
        this.entrySet = c29773c2;
        return c29773c2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        LinkedHashTreeMap<K, V>.C29774d c29774d = this.keySet;
        if (c29774d != null) {
            return c29774d;
        }
        LinkedHashTreeMap<K, V>.C29774d c29774d2 = new C29774d();
        this.keySet = c29774d2;
        return c29774d2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k11, V v11) {
        if (k11 == null) {
            throw new NullPointerException("key == null");
        }
        C29776f<K, V> c29776fM120372a = m120372a((LinkedHashTreeMap<K, V>) k11, true);
        V v12 = c29776fM120372a.f112659h;
        c29776fM120372a.f112659h = v11;
        return v12;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f112636d;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.com.google.gson.internal.LinkedHashTreeMap$b */
    public static class C29772b<K, V> {

        /* renamed from: a */
        private C29776f<K, V> f112643a;

        /* renamed from: a */
        public void m120381a(C29776f<K, V> c29776f) {
            C29776f<K, V> c29776f2 = null;
            while (c29776f != null) {
                c29776f.f112652a = c29776f2;
                c29776f2 = c29776f;
                c29776f = c29776f.f112653b;
            }
            this.f112643a = c29776f2;
        }

        /* renamed from: a */
        public C29776f<K, V> m120380a() {
            C29776f<K, V> c29776f = this.f112643a;
            if (c29776f == null) {
                return null;
            }
            C29776f<K, V> c29776f2 = c29776f.f112652a;
            c29776f.f112652a = null;
            C29776f<K, V> c29776f3 = c29776f.f112654c;
            while (true) {
                C29776f<K, V> c29776f4 = c29776f2;
                c29776f2 = c29776f3;
                if (c29776f2 != null) {
                    c29776f2.f112652a = c29776f4;
                    c29776f3 = c29776f2.f112653b;
                } else {
                    this.f112643a = c29776f4;
                    return c29776f;
                }
            }
        }
    }

    /* renamed from: b */
    public C29776f<K, V> m120375b(Object obj) {
        C29776f<K, V> c29776fM120371a = m120371a(obj);
        if (c29776fM120371a != null) {
            m120374a((C29776f) c29776fM120371a, true);
        }
        return c29776fM120371a;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (m120371a(obj) != null) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        C29776f<K, V> c29776fM120371a = m120371a(obj);
        if (c29776fM120371a != null) {
            return c29776fM120371a.f112659h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        C29776f<K, V> c29776fM120375b = m120375b(obj);
        if (c29776fM120375b != null) {
            return c29776fM120375b.f112659h;
        }
        return null;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.com.google.gson.internal.LinkedHashTreeMap$a */
    public static final class C29771a<K, V> {

        /* renamed from: a */
        private C29776f<K, V> f112639a;

        /* renamed from: b */
        private int f112640b;

        /* renamed from: c */
        private int f112641c;

        /* renamed from: d */
        private int f112642d;

        /* renamed from: a */
        public void m120378a(int i11) {
            this.f112640b = ((Integer.highestOneBit(i11) * 2) - 1) - i11;
            this.f112642d = 0;
            this.f112641c = 0;
            this.f112639a = null;
        }

        /* renamed from: a */
        public void m120379a(C29776f<K, V> c29776f) {
            c29776f.f112654c = null;
            c29776f.f112652a = null;
            c29776f.f112653b = null;
            c29776f.f112660i = 1;
            int i11 = this.f112640b;
            if (i11 > 0) {
                int i12 = this.f112642d;
                if ((i12 & 1) == 0) {
                    this.f112642d = i12 + 1;
                    this.f112640b = i11 - 1;
                    this.f112641c++;
                }
            }
            c29776f.f112652a = this.f112639a;
            this.f112639a = c29776f;
            int i13 = this.f112642d;
            int i14 = i13 + 1;
            this.f112642d = i14;
            int i15 = this.f112640b;
            if (i15 > 0 && (i14 & 1) == 0) {
                this.f112642d = i13 + 2;
                this.f112640b = i15 - 1;
                this.f112641c++;
            }
            int i16 = 4;
            while (true) {
                int i17 = i16 - 1;
                if ((this.f112642d & i17) != i17) {
                    return;
                }
                int i18 = this.f112641c;
                if (i18 == 0) {
                    C29776f<K, V> c29776f2 = this.f112639a;
                    C29776f<K, V> c29776f3 = c29776f2.f112652a;
                    C29776f<K, V> c29776f4 = c29776f3.f112652a;
                    c29776f3.f112652a = c29776f4.f112652a;
                    this.f112639a = c29776f3;
                    c29776f3.f112653b = c29776f4;
                    c29776f3.f112654c = c29776f2;
                    c29776f3.f112660i = c29776f2.f112660i + 1;
                    c29776f4.f112652a = c29776f3;
                    c29776f2.f112652a = c29776f3;
                } else if (i18 == 1) {
                    C29776f<K, V> c29776f5 = this.f112639a;
                    C29776f<K, V> c29776f6 = c29776f5.f112652a;
                    this.f112639a = c29776f6;
                    c29776f6.f112654c = c29776f5;
                    c29776f6.f112660i = c29776f5.f112660i + 1;
                    c29776f5.f112652a = c29776f6;
                    this.f112641c = 0;
                } else if (i18 == 2) {
                    this.f112641c = 0;
                }
                i16 *= 2;
            }
        }

        /* renamed from: a */
        public C29776f<K, V> m120377a() {
            C29776f<K, V> c29776f = this.f112639a;
            if (c29776f.f112652a == null) {
                return c29776f;
            }
            throw new IllegalStateException();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public C29776f<K, V> m120371a(Object obj) {
        if (obj != 0) {
            try {
                return m120372a((LinkedHashTreeMap<K, V>) obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    /* renamed from: a */
    public C29776f<K, V> m120373a(Map.Entry<?, ?> entry) {
        C29776f<K, V> c29776fM120371a = m120371a(entry.getKey());
        if (c29776fM120371a == null || !equal(c29776fM120371a.f112659h, entry.getValue())) {
            return null;
        }
        return c29776fM120371a;
    }

    /* renamed from: a */
    public void m120374a(C29776f<K, V> c29776f, boolean z11) {
        int i11;
        if (z11) {
            C29776f<K, V> c29776f2 = c29776f.f112656e;
            c29776f2.f112655d = c29776f.f112655d;
            c29776f.f112655d.f112656e = c29776f2;
            c29776f.f112656e = null;
            c29776f.f112655d = null;
        }
        C29776f<K, V> c29776f3 = c29776f.f112653b;
        C29776f<K, V> c29776f4 = c29776f.f112654c;
        C29776f<K, V> c29776f5 = c29776f.f112652a;
        int i12 = 0;
        if (c29776f3 != null && c29776f4 != null) {
            C29776f<K, V> c29776fM120385b = c29776f3.f112660i > c29776f4.f112660i ? c29776f3.m120385b() : c29776f4.m120384a();
            m120374a((C29776f) c29776fM120385b, false);
            C29776f<K, V> c29776f6 = c29776f.f112653b;
            if (c29776f6 != null) {
                i11 = c29776f6.f112660i;
                c29776fM120385b.f112653b = c29776f6;
                c29776f6.f112652a = c29776fM120385b;
                c29776f.f112653b = null;
            } else {
                i11 = 0;
            }
            C29776f<K, V> c29776f7 = c29776f.f112654c;
            if (c29776f7 != null) {
                i12 = c29776f7.f112660i;
                c29776fM120385b.f112654c = c29776f7;
                c29776f7.f112652a = c29776fM120385b;
                c29776f.f112654c = null;
            }
            c29776fM120385b.f112660i = Math.max(i11, i12) + 1;
            replaceInParent(c29776f, c29776fM120385b);
            return;
        }
        if (c29776f3 != null) {
            replaceInParent(c29776f, c29776f3);
            c29776f.f112653b = null;
        } else if (c29776f4 != null) {
            replaceInParent(c29776f, c29776f4);
            c29776f.f112654c = null;
        } else {
            replaceInParent(c29776f, null);
        }
        rebalance(c29776f5, false);
        this.f112636d--;
        this.f112637e++;
    }

    /* renamed from: a */
    public static <K, V> C29776f<K, V>[] m120370a(C29776f<K, V>[] c29776fArr) {
        int length = c29776fArr.length;
        C29776f<K, V>[] c29776fArr2 = new C29776f[length * 2];
        C29772b c29772b = new C29772b();
        C29771a c29771a = new C29771a();
        C29771a c29771a2 = new C29771a();
        for (int i11 = 0; i11 < length; i11++) {
            C29776f<K, V> c29776f = c29776fArr[i11];
            if (c29776f != null) {
                c29772b.m120381a(c29776f);
                int i12 = 0;
                int i13 = 0;
                while (true) {
                    C29776f<K, V> c29776fM120380a = c29772b.m120380a();
                    if (c29776fM120380a == null) {
                        break;
                    }
                    if ((c29776fM120380a.f112658g & length) == 0) {
                        i12++;
                    } else {
                        i13++;
                    }
                }
                c29771a.m120378a(i12);
                c29771a2.m120378a(i13);
                c29772b.m120381a(c29776f);
                while (true) {
                    C29776f<K, V> c29776fM120380a2 = c29772b.m120380a();
                    if (c29776fM120380a2 == null) {
                        break;
                    }
                    if ((c29776fM120380a2.f112658g & length) == 0) {
                        c29771a.m120379a(c29776fM120380a2);
                    } else {
                        c29771a2.m120379a(c29776fM120380a2);
                    }
                }
                c29776fArr2[i11] = i12 > 0 ? c29771a.m120377a() : null;
                c29776fArr2[i11 + length] = i13 > 0 ? c29771a2.m120377a() : null;
            }
        }
        return c29776fArr2;
    }
}
