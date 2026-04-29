package com.squareup.moshi;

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
final class LinkedHashTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Comparator<Comparable> NATURAL_ORDER = new C30139a();
    final Comparator<? super K> comparator;
    private LinkedHashTreeMap<K, V>.C30142d entrySet;
    final C30145g<K, V> header;
    private LinkedHashTreeMap<K, V>.C30143e keySet;
    int modCount;
    int size;
    C30145g<K, V>[] table;
    int threshold;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.LinkedHashTreeMap$b */
    public static final class C30140b<K, V> {

        /* renamed from: a */
        public C30145g<K, V> f114575a;

        /* renamed from: b */
        public int f114576b;

        /* renamed from: c */
        public int f114577c;

        /* renamed from: d */
        public int f114578d;

        /* renamed from: a */
        public void m122003a(C30145g<K, V> c30145g) {
            c30145g.f114590c = null;
            c30145g.f114588a = null;
            c30145g.f114589b = null;
            c30145g.f114596i = 1;
            int i11 = this.f114576b;
            if (i11 > 0) {
                int i12 = this.f114578d;
                if ((i12 & 1) == 0) {
                    this.f114578d = i12 + 1;
                    this.f114576b = i11 - 1;
                    this.f114577c++;
                }
            }
            c30145g.f114588a = this.f114575a;
            this.f114575a = c30145g;
            int i13 = this.f114578d;
            int i14 = i13 + 1;
            this.f114578d = i14;
            int i15 = this.f114576b;
            if (i15 > 0 && (i14 & 1) == 0) {
                this.f114578d = i13 + 2;
                this.f114576b = i15 - 1;
                this.f114577c++;
            }
            int i16 = 4;
            while (true) {
                int i17 = i16 - 1;
                if ((this.f114578d & i17) != i17) {
                    return;
                }
                int i18 = this.f114577c;
                if (i18 == 0) {
                    C30145g<K, V> c30145g2 = this.f114575a;
                    C30145g<K, V> c30145g3 = c30145g2.f114588a;
                    C30145g<K, V> c30145g4 = c30145g3.f114588a;
                    c30145g3.f114588a = c30145g4.f114588a;
                    this.f114575a = c30145g3;
                    c30145g3.f114589b = c30145g4;
                    c30145g3.f114590c = c30145g2;
                    c30145g3.f114596i = c30145g2.f114596i + 1;
                    c30145g4.f114588a = c30145g3;
                    c30145g2.f114588a = c30145g3;
                } else if (i18 == 1) {
                    C30145g<K, V> c30145g5 = this.f114575a;
                    C30145g<K, V> c30145g6 = c30145g5.f114588a;
                    this.f114575a = c30145g6;
                    c30145g6.f114590c = c30145g5;
                    c30145g6.f114596i = c30145g5.f114596i + 1;
                    c30145g5.f114588a = c30145g6;
                    this.f114577c = 0;
                } else if (i18 == 2) {
                    this.f114577c = 0;
                }
                i16 *= 2;
            }
        }

        /* renamed from: c */
        public C30145g<K, V> m122005c() {
            C30145g<K, V> c30145g = this.f114575a;
            if (c30145g.f114588a == null) {
                return c30145g;
            }
            throw new IllegalStateException();
        }

        /* renamed from: b */
        public void m122004b(int i11) {
            this.f114576b = ((Integer.highestOneBit(i11) * 2) - 1) - i11;
            this.f114578d = 0;
            this.f114577c = 0;
            this.f114575a = null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.LinkedHashTreeMap$c */
    public static class C30141c<K, V> {

        /* renamed from: a */
        public C30145g<K, V> f114579a;

        /* renamed from: b */
        public void m122007b(C30145g<K, V> c30145g) {
            C30145g<K, V> c30145g2 = null;
            while (c30145g != null) {
                c30145g.f114588a = c30145g2;
                c30145g2 = c30145g;
                c30145g = c30145g.f114589b;
            }
            this.f114579a = c30145g2;
        }

        /* renamed from: a */
        public C30145g<K, V> m122006a() {
            C30145g<K, V> c30145g = this.f114579a;
            if (c30145g == null) {
                return null;
            }
            C30145g<K, V> c30145g2 = c30145g.f114588a;
            c30145g.f114588a = null;
            C30145g<K, V> c30145g3 = c30145g.f114590c;
            while (true) {
                C30145g<K, V> c30145g4 = c30145g2;
                c30145g2 = c30145g3;
                if (c30145g2 == null) {
                    this.f114579a = c30145g4;
                    return c30145g;
                }
                c30145g2.f114588a = c30145g4;
                c30145g3 = c30145g2.f114589b;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.LinkedHashTreeMap$d */
    public final class C30142d extends AbstractSet<Map.Entry<K, V>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.squareup.moshi.LinkedHashTreeMap$d$a */
        public class a extends LinkedHashTreeMap<K, V>.AbstractC30144f<Map.Entry<K, V>> {
            public a() {
                super();
            }

            @Override // java.util.Iterator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> next() {
                return m122009a();
            }
        }

        public C30142d() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedHashTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && LinkedHashTreeMap.this.findByEntry((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            C30145g<K, V> c30145gFindByEntry;
            if (!(obj instanceof Map.Entry) || (c30145gFindByEntry = LinkedHashTreeMap.this.findByEntry((Map.Entry) obj)) == null) {
                return false;
            }
            LinkedHashTreeMap.this.removeInternal(c30145gFindByEntry, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedHashTreeMap.this.size;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.LinkedHashTreeMap$e */
    public final class C30143e extends AbstractSet<K> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.squareup.moshi.LinkedHashTreeMap$e$a */
        public class a extends LinkedHashTreeMap<K, V>.AbstractC30144f<K> {
            public a() {
                super();
            }

            @Override // java.util.Iterator
            public K next() {
                return m122009a().f114593f;
            }
        }

        public C30143e() {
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
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return LinkedHashTreeMap.this.removeInternalByKey(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedHashTreeMap.this.size;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.LinkedHashTreeMap$f */
    public abstract class AbstractC30144f<T> implements Iterator<T> {

        /* renamed from: a */
        public C30145g<K, V> f114584a;

        /* renamed from: b */
        public C30145g<K, V> f114585b = null;

        /* renamed from: c */
        public int f114586c;

        public AbstractC30144f() {
            this.f114584a = LinkedHashTreeMap.this.header.f114591d;
            this.f114586c = LinkedHashTreeMap.this.modCount;
        }

        /* renamed from: a */
        public final C30145g<K, V> m122009a() {
            C30145g<K, V> c30145g = this.f114584a;
            LinkedHashTreeMap linkedHashTreeMap = LinkedHashTreeMap.this;
            if (c30145g == linkedHashTreeMap.header) {
                throw new NoSuchElementException();
            }
            if (linkedHashTreeMap.modCount != this.f114586c) {
                throw new ConcurrentModificationException();
            }
            this.f114584a = c30145g.f114591d;
            this.f114585b = c30145g;
            return c30145g;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f114584a != LinkedHashTreeMap.this.header;
        }

        @Override // java.util.Iterator
        public final void remove() {
            C30145g<K, V> c30145g = this.f114585b;
            if (c30145g == null) {
                throw new IllegalStateException();
            }
            LinkedHashTreeMap.this.removeInternal(c30145g, true);
            this.f114585b = null;
            this.f114586c = LinkedHashTreeMap.this.modCount;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.LinkedHashTreeMap$g */
    public static final class C30145g<K, V> implements Map.Entry<K, V> {

        /* renamed from: a */
        public C30145g<K, V> f114588a;

        /* renamed from: b */
        public C30145g<K, V> f114589b;

        /* renamed from: c */
        public C30145g<K, V> f114590c;

        /* renamed from: d */
        public C30145g<K, V> f114591d;

        /* renamed from: e */
        public C30145g<K, V> f114592e;

        /* renamed from: f */
        public final K f114593f;

        /* renamed from: g */
        public final int f114594g;

        /* renamed from: h */
        public V f114595h;

        /* renamed from: i */
        public int f114596i;

        public C30145g() {
            this.f114593f = null;
            this.f114594g = -1;
            this.f114592e = this;
            this.f114591d = this;
        }

        /* renamed from: a */
        public C30145g<K, V> m122010a() {
            C30145g<K, V> c30145g = this;
            for (C30145g<K, V> c30145g2 = this.f114589b; c30145g2 != null; c30145g2 = c30145g2.f114589b) {
                c30145g = c30145g2;
            }
            return c30145g;
        }

        /* renamed from: b */
        public C30145g<K, V> m122011b() {
            C30145g<K, V> c30145g = this;
            for (C30145g<K, V> c30145g2 = this.f114590c; c30145g2 != null; c30145g2 = c30145g2.f114590c) {
                c30145g = c30145g2;
            }
            return c30145g;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                K k11 = this.f114593f;
                if (k11 != null ? k11.equals(entry.getKey()) : entry.getKey() == null) {
                    V v11 = this.f114595h;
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
            return this.f114593f;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f114595h;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k11 = this.f114593f;
            int iHashCode = k11 == null ? 0 : k11.hashCode();
            V v11 = this.f114595h;
            return iHashCode ^ (v11 != null ? v11.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v11) {
            V v12 = this.f114595h;
            this.f114595h = v11;
            return v12;
        }

        public String toString() {
            return this.f114593f + "=" + this.f114595h;
        }

        public C30145g(C30145g<K, V> c30145g, K k11, int i11, C30145g<K, V> c30145g2, C30145g<K, V> c30145g3) {
            this.f114588a = c30145g;
            this.f114593f = k11;
            this.f114594g = i11;
            this.f114596i = 1;
            this.f114591d = c30145g2;
            this.f114592e = c30145g3;
            c30145g3.f114591d = this;
            c30145g2.f114592e = this;
        }
    }

    public LinkedHashTreeMap() {
        this(null);
    }

    private void doubleCapacity() {
        C30145g<K, V>[] c30145gArrDoubleCapacity = doubleCapacity(this.table);
        this.table = c30145gArrDoubleCapacity;
        this.threshold = (c30145gArrDoubleCapacity.length / 2) + (c30145gArrDoubleCapacity.length / 4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C30145g<K, V> findByObject(Object obj) {
        if (obj != 0) {
            try {
                return find(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    public void removeInternal(C30145g<K, V> c30145g, boolean z11) {
        int i11;
        if (z11) {
            C30145g<K, V> c30145g2 = c30145g.f114592e;
            c30145g2.f114591d = c30145g.f114591d;
            c30145g.f114591d.f114592e = c30145g2;
            c30145g.f114592e = null;
            c30145g.f114591d = null;
        }
        C30145g<K, V> c30145g3 = c30145g.f114589b;
        C30145g<K, V> c30145g4 = c30145g.f114590c;
        C30145g<K, V> c30145g5 = c30145g.f114588a;
        int i12 = 0;
        if (c30145g3 == null || c30145g4 == null) {
            if (c30145g3 != null) {
                replaceInParent(c30145g, c30145g3);
                c30145g.f114589b = null;
            } else if (c30145g4 != null) {
                replaceInParent(c30145g, c30145g4);
                c30145g.f114590c = null;
            } else {
                replaceInParent(c30145g, null);
            }
            rebalance(c30145g5, false);
            this.size--;
            this.modCount++;
            return;
        }
        C30145g<K, V> c30145gM122011b = c30145g3.f114596i > c30145g4.f114596i ? c30145g3.m122011b() : c30145g4.m122010a();
        removeInternal(c30145gM122011b, false);
        C30145g<K, V> c30145g6 = c30145g.f114589b;
        if (c30145g6 != null) {
            i11 = c30145g6.f114596i;
            c30145gM122011b.f114589b = c30145g6;
            c30145g6.f114588a = c30145gM122011b;
            c30145g.f114589b = null;
        } else {
            i11 = 0;
        }
        C30145g<K, V> c30145g7 = c30145g.f114590c;
        if (c30145g7 != null) {
            i12 = c30145g7.f114596i;
            c30145gM122011b.f114590c = c30145g7;
            c30145g7.f114588a = c30145gM122011b;
            c30145g.f114590c = null;
        }
        c30145gM122011b.f114596i = Math.max(i11, i12) + 1;
        replaceInParent(c30145g, c30145gM122011b);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.LinkedHashTreeMap$a */
    public class C30139a implements Comparator<Comparable> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    public LinkedHashTreeMap(Comparator<? super K> comparator) {
        this.size = 0;
        this.modCount = 0;
        this.comparator = comparator == null ? NATURAL_ORDER : comparator;
        this.header = new C30145g<>();
        C30145g<K, V>[] c30145gArr = new C30145g[16];
        this.table = c30145gArr;
        this.threshold = (c30145gArr.length / 2) + (c30145gArr.length / 4);
    }

    private boolean equal(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    private void rebalance(C30145g<K, V> c30145g, boolean z11) {
        while (c30145g != null) {
            C30145g<K, V> c30145g2 = c30145g.f114589b;
            C30145g<K, V> c30145g3 = c30145g.f114590c;
            int i11 = c30145g2 != null ? c30145g2.f114596i : 0;
            int i12 = c30145g3 != null ? c30145g3.f114596i : 0;
            int i13 = i11 - i12;
            if (i13 == -2) {
                C30145g<K, V> c30145g4 = c30145g3.f114589b;
                C30145g<K, V> c30145g5 = c30145g3.f114590c;
                int i14 = (c30145g4 != null ? c30145g4.f114596i : 0) - (c30145g5 != null ? c30145g5.f114596i : 0);
                if (i14 != -1 && (i14 != 0 || z11)) {
                    rotateRight(c30145g3);
                }
                rotateLeft(c30145g);
                if (z11) {
                    return;
                }
            } else if (i13 == 2) {
                C30145g<K, V> c30145g6 = c30145g2.f114589b;
                C30145g<K, V> c30145g7 = c30145g2.f114590c;
                int i15 = (c30145g6 != null ? c30145g6.f114596i : 0) - (c30145g7 != null ? c30145g7.f114596i : 0);
                if (i15 != 1 && (i15 != 0 || z11)) {
                    rotateLeft(c30145g2);
                }
                rotateRight(c30145g);
                if (z11) {
                    return;
                }
            } else if (i13 == 0) {
                c30145g.f114596i = i11 + 1;
                if (z11) {
                    return;
                }
            } else {
                c30145g.f114596i = Math.max(i11, i12) + 1;
                if (!z11) {
                    return;
                }
            }
            c30145g = c30145g.f114588a;
        }
    }

    private void replaceInParent(C30145g<K, V> c30145g, C30145g<K, V> c30145g2) {
        C30145g<K, V> c30145g3 = c30145g.f114588a;
        c30145g.f114588a = null;
        if (c30145g2 != null) {
            c30145g2.f114588a = c30145g3;
        }
        if (c30145g3 == null) {
            int i11 = c30145g.f114594g;
            this.table[i11 & (r0.length - 1)] = c30145g2;
        } else if (c30145g3.f114589b == c30145g) {
            c30145g3.f114589b = c30145g2;
        } else {
            c30145g3.f114590c = c30145g2;
        }
    }

    private void rotateLeft(C30145g<K, V> c30145g) {
        C30145g<K, V> c30145g2 = c30145g.f114589b;
        C30145g<K, V> c30145g3 = c30145g.f114590c;
        C30145g<K, V> c30145g4 = c30145g3.f114589b;
        C30145g<K, V> c30145g5 = c30145g3.f114590c;
        c30145g.f114590c = c30145g4;
        if (c30145g4 != null) {
            c30145g4.f114588a = c30145g;
        }
        replaceInParent(c30145g, c30145g3);
        c30145g3.f114589b = c30145g;
        c30145g.f114588a = c30145g3;
        int iMax = Math.max(c30145g2 != null ? c30145g2.f114596i : 0, c30145g4 != null ? c30145g4.f114596i : 0) + 1;
        c30145g.f114596i = iMax;
        c30145g3.f114596i = Math.max(iMax, c30145g5 != null ? c30145g5.f114596i : 0) + 1;
    }

    private void rotateRight(C30145g<K, V> c30145g) {
        C30145g<K, V> c30145g2 = c30145g.f114589b;
        C30145g<K, V> c30145g3 = c30145g.f114590c;
        C30145g<K, V> c30145g4 = c30145g2.f114589b;
        C30145g<K, V> c30145g5 = c30145g2.f114590c;
        c30145g.f114589b = c30145g5;
        if (c30145g5 != null) {
            c30145g5.f114588a = c30145g;
        }
        replaceInParent(c30145g, c30145g2);
        c30145g2.f114590c = c30145g;
        c30145g.f114588a = c30145g2;
        int iMax = Math.max(c30145g3 != null ? c30145g3.f114596i : 0, c30145g5 != null ? c30145g5.f114596i : 0) + 1;
        c30145g.f114596i = iMax;
        c30145g2.f114596i = Math.max(iMax, c30145g4 != null ? c30145g4.f114596i : 0) + 1;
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
        Arrays.fill(this.table, (Object) null);
        this.size = 0;
        this.modCount++;
        C30145g<K, V> c30145g = this.header;
        C30145g<K, V> c30145g2 = c30145g.f114591d;
        while (c30145g2 != c30145g) {
            C30145g<K, V> c30145g3 = c30145g2.f114591d;
            c30145g2.f114592e = null;
            c30145g2.f114591d = null;
            c30145g2 = c30145g3;
        }
        c30145g.f114592e = c30145g;
        c30145g.f114591d = c30145g;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        LinkedHashTreeMap<K, V>.C30142d c30142d = this.entrySet;
        if (c30142d != null) {
            return c30142d;
        }
        LinkedHashTreeMap<K, V>.C30142d c30142d2 = new C30142d();
        this.entrySet = c30142d2;
        return c30142d2;
    }

    public C30145g<K, V> find(K k11, boolean z11) {
        int i11;
        C30145g<K, V> c30145g;
        Comparator<? super K> comparator = this.comparator;
        C30145g<K, V>[] c30145gArr = this.table;
        int iSecondaryHash = secondaryHash(k11.hashCode());
        int length = (c30145gArr.length - 1) & iSecondaryHash;
        C30145g<K, V> c30145g2 = c30145gArr[length];
        if (c30145g2 != null) {
            Comparable comparable = comparator == NATURAL_ORDER ? (Comparable) k11 : null;
            while (true) {
                int iCompareTo = comparable != null ? comparable.compareTo(c30145g2.f114593f) : comparator.compare(k11, c30145g2.f114593f);
                if (iCompareTo == 0) {
                    return c30145g2;
                }
                C30145g<K, V> c30145g3 = iCompareTo < 0 ? c30145g2.f114589b : c30145g2.f114590c;
                if (c30145g3 == null) {
                    i11 = iCompareTo;
                    break;
                }
                c30145g2 = c30145g3;
            }
        } else {
            i11 = 0;
        }
        if (!z11) {
            return null;
        }
        C30145g<K, V> c30145g4 = this.header;
        if (c30145g2 != null) {
            C30145g<K, V> c30145g5 = c30145g2;
            c30145g = new C30145g<>(c30145g5, k11, iSecondaryHash, c30145g4, c30145g4.f114592e);
            if (i11 < 0) {
                c30145g5.f114589b = c30145g;
            } else {
                c30145g5.f114590c = c30145g;
            }
            rebalance(c30145g5, true);
        } else {
            if (comparator == NATURAL_ORDER && !(k11 instanceof Comparable)) {
                throw new ClassCastException(k11.getClass().getName() + " is not Comparable");
            }
            c30145g = new C30145g<>(c30145g2, k11, iSecondaryHash, c30145g4, c30145g4.f114592e);
            c30145gArr[length] = c30145g;
        }
        int i12 = this.size;
        this.size = i12 + 1;
        if (i12 > this.threshold) {
            doubleCapacity();
        }
        this.modCount++;
        return c30145g;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        LinkedHashTreeMap<K, V>.C30143e c30143e = this.keySet;
        if (c30143e != null) {
            return c30143e;
        }
        LinkedHashTreeMap<K, V>.C30143e c30143e2 = new C30143e();
        this.keySet = c30143e2;
        return c30143e2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k11, V v11) {
        if (k11 == null) {
            throw new NullPointerException("key == null");
        }
        C30145g<K, V> c30145gFind = find(k11, true);
        V v12 = c30145gFind.f114595h;
        c30145gFind.f114595h = v11;
        return v12;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    public static <K, V> C30145g<K, V>[] doubleCapacity(C30145g<K, V>[] c30145gArr) {
        int length = c30145gArr.length;
        C30145g<K, V>[] c30145gArr2 = new C30145g[length * 2];
        C30141c c30141c = new C30141c();
        C30140b c30140b = new C30140b();
        C30140b c30140b2 = new C30140b();
        for (int i11 = 0; i11 < length; i11++) {
            C30145g<K, V> c30145g = c30145gArr[i11];
            if (c30145g != null) {
                c30141c.m122007b(c30145g);
                int i12 = 0;
                int i13 = 0;
                while (true) {
                    C30145g<K, V> c30145gM122006a = c30141c.m122006a();
                    if (c30145gM122006a == null) {
                        break;
                    }
                    if ((c30145gM122006a.f114594g & length) == 0) {
                        i12++;
                    } else {
                        i13++;
                    }
                }
                c30140b.m122004b(i12);
                c30140b2.m122004b(i13);
                c30141c.m122007b(c30145g);
                while (true) {
                    C30145g<K, V> c30145gM122006a2 = c30141c.m122006a();
                    if (c30145gM122006a2 == null) {
                        break;
                    }
                    if ((c30145gM122006a2.f114594g & length) == 0) {
                        c30140b.m122003a(c30145gM122006a2);
                    } else {
                        c30140b2.m122003a(c30145gM122006a2);
                    }
                }
                c30145gArr2[i11] = i12 > 0 ? c30140b.m122005c() : null;
                c30145gArr2[i11 + length] = i13 > 0 ? c30140b2.m122005c() : null;
            }
        }
        return c30145gArr2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (findByObject(obj) != null) {
            return true;
        }
        return false;
    }

    public C30145g<K, V> findByEntry(Map.Entry<?, ?> entry) {
        C30145g<K, V> c30145gFindByObject = findByObject(entry.getKey());
        if (c30145gFindByObject != null && equal(c30145gFindByObject.f114595h, entry.getValue())) {
            return c30145gFindByObject;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        C30145g<K, V> c30145gFindByObject = findByObject(obj);
        if (c30145gFindByObject != null) {
            return c30145gFindByObject.f114595h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        C30145g<K, V> c30145gRemoveInternalByKey = removeInternalByKey(obj);
        if (c30145gRemoveInternalByKey != null) {
            return c30145gRemoveInternalByKey.f114595h;
        }
        return null;
    }

    public C30145g<K, V> removeInternalByKey(Object obj) {
        C30145g<K, V> c30145gFindByObject = findByObject(obj);
        if (c30145gFindByObject != null) {
            removeInternal(c30145gFindByObject, true);
        }
        return c30145gFindByObject;
    }
}
