package com.google.gson.internal;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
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
import java.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class LinkedTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Comparator<Comparable> NATURAL_ORDER = new C26868a();
    private final boolean allowNullValues;
    private final Comparator<? super K> comparator;
    private LinkedTreeMap<K, V>.C26869b entrySet;
    final C26872e<K, V> header;
    private LinkedTreeMap<K, V>.C26870c keySet;
    int modCount;
    C26872e<K, V> root;
    int size;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.internal.LinkedTreeMap$b */
    public class C26869b extends AbstractSet<Map.Entry<K, V>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.google.gson.internal.LinkedTreeMap$b$a */
        public class a extends LinkedTreeMap<K, V>.AbstractC26871d<Map.Entry<K, V>> {
            public a() {
                super();
            }

            @Override // java.util.Iterator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> next() {
                return m108077a();
            }
        }

        public C26869b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && LinkedTreeMap.this.findByEntry((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            C26872e<K, V> c26872eFindByEntry;
            if (!(obj instanceof Map.Entry) || (c26872eFindByEntry = LinkedTreeMap.this.findByEntry((Map.Entry) obj)) == null) {
                return false;
            }
            LinkedTreeMap.this.removeInternal(c26872eFindByEntry, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedTreeMap.this.size;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.internal.LinkedTreeMap$c */
    public final class C26870c extends AbstractSet<K> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.google.gson.internal.LinkedTreeMap$c$a */
        public class a extends LinkedTreeMap<K, V>.AbstractC26871d<K> {
            public a() {
                super();
            }

            @Override // java.util.Iterator
            public K next() {
                return m108077a().f101273f;
            }
        }

        public C26870c() {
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
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return LinkedTreeMap.this.removeInternalByKey(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedTreeMap.this.size;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.internal.LinkedTreeMap$d */
    public abstract class AbstractC26871d<T> implements Iterator<T> {

        /* renamed from: a */
        public C26872e<K, V> f101264a;

        /* renamed from: b */
        public C26872e<K, V> f101265b = null;

        /* renamed from: c */
        public int f101266c;

        public AbstractC26871d() {
            this.f101264a = LinkedTreeMap.this.header.f101271d;
            this.f101266c = LinkedTreeMap.this.modCount;
        }

        /* renamed from: a */
        public final C26872e<K, V> m108077a() {
            C26872e<K, V> c26872e = this.f101264a;
            LinkedTreeMap linkedTreeMap = LinkedTreeMap.this;
            if (c26872e == linkedTreeMap.header) {
                throw new NoSuchElementException();
            }
            if (linkedTreeMap.modCount != this.f101266c) {
                throw new ConcurrentModificationException();
            }
            this.f101264a = c26872e.f101271d;
            this.f101265b = c26872e;
            return c26872e;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f101264a != LinkedTreeMap.this.header;
        }

        @Override // java.util.Iterator
        public final void remove() {
            C26872e<K, V> c26872e = this.f101265b;
            if (c26872e == null) {
                throw new IllegalStateException();
            }
            LinkedTreeMap.this.removeInternal(c26872e, true);
            this.f101265b = null;
            this.f101266c = LinkedTreeMap.this.modCount;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.internal.LinkedTreeMap$e */
    public static final class C26872e<K, V> implements Map.Entry<K, V> {

        /* renamed from: a */
        public C26872e<K, V> f101268a;

        /* renamed from: b */
        public C26872e<K, V> f101269b;

        /* renamed from: c */
        public C26872e<K, V> f101270c;

        /* renamed from: d */
        public C26872e<K, V> f101271d;

        /* renamed from: e */
        public C26872e<K, V> f101272e;

        /* renamed from: f */
        public final K f101273f;

        /* renamed from: g */
        public final boolean f101274g;

        /* renamed from: h */
        public V f101275h;

        /* renamed from: i */
        public int f101276i;

        public C26872e(boolean z11) {
            this.f101273f = null;
            this.f101274g = z11;
            this.f101272e = this;
            this.f101271d = this;
        }

        /* renamed from: a */
        public C26872e<K, V> m108078a() {
            C26872e<K, V> c26872e = this;
            for (C26872e<K, V> c26872e2 = this.f101269b; c26872e2 != null; c26872e2 = c26872e2.f101269b) {
                c26872e = c26872e2;
            }
            return c26872e;
        }

        /* renamed from: b */
        public C26872e<K, V> m108079b() {
            C26872e<K, V> c26872e = this;
            for (C26872e<K, V> c26872e2 = this.f101270c; c26872e2 != null; c26872e2 = c26872e2.f101270c) {
                c26872e = c26872e2;
            }
            return c26872e;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                K k11 = this.f101273f;
                if (k11 != null ? k11.equals(entry.getKey()) : entry.getKey() == null) {
                    V v11 = this.f101275h;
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
            return this.f101273f;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f101275h;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k11 = this.f101273f;
            int iHashCode = k11 == null ? 0 : k11.hashCode();
            V v11 = this.f101275h;
            return iHashCode ^ (v11 != null ? v11.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v11) {
            if (v11 == null && !this.f101274g) {
                throw new NullPointerException("value == null");
            }
            V v12 = this.f101275h;
            this.f101275h = v11;
            return v12;
        }

        public String toString() {
            return this.f101273f + "=" + this.f101275h;
        }

        public C26872e(boolean z11, C26872e<K, V> c26872e, K k11, C26872e<K, V> c26872e2, C26872e<K, V> c26872e3) {
            this.f101268a = c26872e;
            this.f101273f = k11;
            this.f101274g = z11;
            this.f101276i = 1;
            this.f101271d = c26872e2;
            this.f101272e = c26872e3;
            c26872e3.f101271d = this;
            c26872e2.f101272e = this;
        }
    }

    public LinkedTreeMap() {
        this(NATURAL_ORDER, true);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.root = null;
        this.size = 0;
        this.modCount++;
        C26872e<K, V> c26872e = this.header;
        c26872e.f101272e = c26872e;
        c26872e.f101271d = c26872e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C26872e<K, V> findByObject(Object obj) {
        if (obj != 0) {
            try {
                return find(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.internal.LinkedTreeMap$a */
    public class C26868a implements Comparator<Comparable> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    public LinkedTreeMap(boolean z11) {
        this(NATURAL_ORDER, z11);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Deserialization is unsupported");
    }

    private void rebalance(C26872e<K, V> c26872e, boolean z11) {
        while (c26872e != null) {
            C26872e<K, V> c26872e2 = c26872e.f101269b;
            C26872e<K, V> c26872e3 = c26872e.f101270c;
            int i11 = c26872e2 != null ? c26872e2.f101276i : 0;
            int i12 = c26872e3 != null ? c26872e3.f101276i : 0;
            int i13 = i11 - i12;
            if (i13 == -2) {
                C26872e<K, V> c26872e4 = c26872e3.f101269b;
                C26872e<K, V> c26872e5 = c26872e3.f101270c;
                int i14 = (c26872e4 != null ? c26872e4.f101276i : 0) - (c26872e5 != null ? c26872e5.f101276i : 0);
                if (i14 == -1 || (i14 == 0 && !z11)) {
                    rotateLeft(c26872e);
                } else {
                    rotateRight(c26872e3);
                    rotateLeft(c26872e);
                }
                if (z11) {
                    return;
                }
            } else if (i13 == 2) {
                C26872e<K, V> c26872e6 = c26872e2.f101269b;
                C26872e<K, V> c26872e7 = c26872e2.f101270c;
                int i15 = (c26872e6 != null ? c26872e6.f101276i : 0) - (c26872e7 != null ? c26872e7.f101276i : 0);
                if (i15 == 1 || (i15 == 0 && !z11)) {
                    rotateRight(c26872e);
                } else {
                    rotateLeft(c26872e2);
                    rotateRight(c26872e);
                }
                if (z11) {
                    return;
                }
            } else if (i13 == 0) {
                c26872e.f101276i = i11 + 1;
                if (z11) {
                    return;
                }
            } else {
                c26872e.f101276i = Math.max(i11, i12) + 1;
                if (!z11) {
                    return;
                }
            }
            c26872e = c26872e.f101268a;
        }
    }

    private void replaceInParent(C26872e<K, V> c26872e, C26872e<K, V> c26872e2) {
        C26872e<K, V> c26872e3 = c26872e.f101268a;
        c26872e.f101268a = null;
        if (c26872e2 != null) {
            c26872e2.f101268a = c26872e3;
        }
        if (c26872e3 == null) {
            this.root = c26872e2;
        } else if (c26872e3.f101269b == c26872e) {
            c26872e3.f101269b = c26872e2;
        } else {
            c26872e3.f101270c = c26872e2;
        }
    }

    private void rotateLeft(C26872e<K, V> c26872e) {
        C26872e<K, V> c26872e2 = c26872e.f101269b;
        C26872e<K, V> c26872e3 = c26872e.f101270c;
        C26872e<K, V> c26872e4 = c26872e3.f101269b;
        C26872e<K, V> c26872e5 = c26872e3.f101270c;
        c26872e.f101270c = c26872e4;
        if (c26872e4 != null) {
            c26872e4.f101268a = c26872e;
        }
        replaceInParent(c26872e, c26872e3);
        c26872e3.f101269b = c26872e;
        c26872e.f101268a = c26872e3;
        int iMax = Math.max(c26872e2 != null ? c26872e2.f101276i : 0, c26872e4 != null ? c26872e4.f101276i : 0) + 1;
        c26872e.f101276i = iMax;
        c26872e3.f101276i = Math.max(iMax, c26872e5 != null ? c26872e5.f101276i : 0) + 1;
    }

    private void rotateRight(C26872e<K, V> c26872e) {
        C26872e<K, V> c26872e2 = c26872e.f101269b;
        C26872e<K, V> c26872e3 = c26872e.f101270c;
        C26872e<K, V> c26872e4 = c26872e2.f101269b;
        C26872e<K, V> c26872e5 = c26872e2.f101270c;
        c26872e.f101269b = c26872e5;
        if (c26872e5 != null) {
            c26872e5.f101268a = c26872e;
        }
        replaceInParent(c26872e, c26872e2);
        c26872e2.f101270c = c26872e;
        c26872e.f101268a = c26872e2;
        int iMax = Math.max(c26872e3 != null ? c26872e3.f101276i : 0, c26872e5 != null ? c26872e5.f101276i : 0) + 1;
        c26872e.f101276i = iMax;
        c26872e2.f101276i = Math.max(iMax, c26872e4 != null ? c26872e4.f101276i : 0) + 1;
    }

    private Object writeReplace() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        LinkedTreeMap<K, V>.C26869b c26869b = this.entrySet;
        if (c26869b != null) {
            return c26869b;
        }
        LinkedTreeMap<K, V>.C26869b c26869b2 = new C26869b();
        this.entrySet = c26869b2;
        return c26869b2;
    }

    public C26872e<K, V> find(K k11, boolean z11) {
        int iCompareTo;
        C26872e<K, V> c26872e;
        Comparator<? super K> comparator = this.comparator;
        C26872e<K, V> c26872e2 = this.root;
        if (c26872e2 != null) {
            Comparable comparable = comparator == NATURAL_ORDER ? (Comparable) k11 : null;
            while (true) {
                iCompareTo = comparable != null ? comparable.compareTo(c26872e2.f101273f) : comparator.compare(k11, c26872e2.f101273f);
                if (iCompareTo == 0) {
                    return c26872e2;
                }
                C26872e<K, V> c26872e3 = iCompareTo < 0 ? c26872e2.f101269b : c26872e2.f101270c;
                if (c26872e3 == null) {
                    break;
                }
                c26872e2 = c26872e3;
            }
        } else {
            iCompareTo = 0;
        }
        C26872e<K, V> c26872e4 = c26872e2;
        if (!z11) {
            return null;
        }
        C26872e<K, V> c26872e5 = this.header;
        if (c26872e4 != null) {
            c26872e = new C26872e<>(this.allowNullValues, c26872e4, k11, c26872e5, c26872e5.f101272e);
            if (iCompareTo < 0) {
                c26872e4.f101269b = c26872e;
            } else {
                c26872e4.f101270c = c26872e;
            }
            rebalance(c26872e4, true);
        } else {
            if (comparator == NATURAL_ORDER && !(k11 instanceof Comparable)) {
                throw new ClassCastException(k11.getClass().getName() + " is not Comparable");
            }
            c26872e = new C26872e<>(this.allowNullValues, c26872e4, k11, c26872e5, c26872e5.f101272e);
            this.root = c26872e;
        }
        this.size++;
        this.modCount++;
        return c26872e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        LinkedTreeMap<K, V>.C26870c c26870c = this.keySet;
        if (c26870c != null) {
            return c26870c;
        }
        LinkedTreeMap<K, V>.C26870c c26870c2 = new C26870c();
        this.keySet = c26870c2;
        return c26870c2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k11, V v11) {
        if (k11 == null) {
            throw new NullPointerException("key == null");
        }
        if (v11 == null && !this.allowNullValues) {
            throw new NullPointerException("value == null");
        }
        C26872e<K, V> c26872eFind = find(k11, true);
        V v12 = c26872eFind.f101275h;
        c26872eFind.f101275h = v11;
        return v12;
    }

    public void removeInternal(C26872e<K, V> c26872e, boolean z11) {
        int i11;
        if (z11) {
            C26872e<K, V> c26872e2 = c26872e.f101272e;
            c26872e2.f101271d = c26872e.f101271d;
            c26872e.f101271d.f101272e = c26872e2;
        }
        C26872e<K, V> c26872e3 = c26872e.f101269b;
        C26872e<K, V> c26872e4 = c26872e.f101270c;
        C26872e<K, V> c26872e5 = c26872e.f101268a;
        int i12 = 0;
        if (c26872e3 == null || c26872e4 == null) {
            if (c26872e3 != null) {
                replaceInParent(c26872e, c26872e3);
                c26872e.f101269b = null;
            } else if (c26872e4 != null) {
                replaceInParent(c26872e, c26872e4);
                c26872e.f101270c = null;
            } else {
                replaceInParent(c26872e, null);
            }
            rebalance(c26872e5, false);
            this.size--;
            this.modCount++;
            return;
        }
        C26872e<K, V> c26872eM108079b = c26872e3.f101276i > c26872e4.f101276i ? c26872e3.m108079b() : c26872e4.m108078a();
        removeInternal(c26872eM108079b, false);
        C26872e<K, V> c26872e6 = c26872e.f101269b;
        if (c26872e6 != null) {
            i11 = c26872e6.f101276i;
            c26872eM108079b.f101269b = c26872e6;
            c26872e6.f101268a = c26872eM108079b;
            c26872e.f101269b = null;
        } else {
            i11 = 0;
        }
        C26872e<K, V> c26872e7 = c26872e.f101270c;
        if (c26872e7 != null) {
            i12 = c26872e7.f101276i;
            c26872eM108079b.f101270c = c26872e7;
            c26872e7.f101268a = c26872eM108079b;
            c26872e.f101270c = null;
        }
        c26872eM108079b.f101276i = Math.max(i11, i12) + 1;
        replaceInParent(c26872e, c26872eM108079b);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    public LinkedTreeMap(Comparator<? super K> comparator, boolean z11) {
        this.size = 0;
        this.modCount = 0;
        this.comparator = comparator == null ? NATURAL_ORDER : comparator;
        this.allowNullValues = z11;
        this.header = new C26872e<>(z11);
    }

    private boolean equal(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (findByObject(obj) != null) {
            return true;
        }
        return false;
    }

    public C26872e<K, V> findByEntry(Map.Entry<?, ?> entry) {
        C26872e<K, V> c26872eFindByObject = findByObject(entry.getKey());
        if (c26872eFindByObject != null && equal(c26872eFindByObject.f101275h, entry.getValue())) {
            return c26872eFindByObject;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        C26872e<K, V> c26872eFindByObject = findByObject(obj);
        if (c26872eFindByObject != null) {
            return c26872eFindByObject.f101275h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        C26872e<K, V> c26872eRemoveInternalByKey = removeInternalByKey(obj);
        if (c26872eRemoveInternalByKey != null) {
            return c26872eRemoveInternalByKey.f101275h;
        }
        return null;
    }

    public C26872e<K, V> removeInternalByKey(Object obj) {
        C26872e<K, V> c26872eFindByObject = findByObject(obj);
        if (c26872eFindByObject != null) {
            removeInternal(c26872eFindByObject, true);
        }
        return c26872eFindByObject;
    }
}
