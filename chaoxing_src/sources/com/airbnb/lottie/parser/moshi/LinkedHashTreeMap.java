package com.airbnb.lottie.parser.moshi;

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
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
final class LinkedHashTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Comparator<Comparable> NATURAL_ORDER = new C3694a();
    Comparator<? super K> comparator;
    private LinkedHashTreeMap<K, V>.C3697d entrySet;
    final C3700g<K, V> header;
    private LinkedHashTreeMap<K, V>.C3698e keySet;
    int modCount;
    int size;
    C3700g<K, V>[] table;
    int threshold;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.airbnb.lottie.parser.moshi.LinkedHashTreeMap$b */
    public static final class C3695b<K, V> {

        /* renamed from: a */
        public C3700g<K, V> f7195a;

        /* renamed from: b */
        public int f7196b;

        /* renamed from: c */
        public int f7197c;

        /* renamed from: d */
        public int f7198d;

        /* renamed from: a */
        public void m9547a(C3700g<K, V> c3700g) {
            c3700g.f7210c = null;
            c3700g.f7208a = null;
            c3700g.f7209b = null;
            c3700g.f7216i = 1;
            int i11 = this.f7196b;
            if (i11 > 0) {
                int i12 = this.f7198d;
                if ((i12 & 1) == 0) {
                    this.f7198d = i12 + 1;
                    this.f7196b = i11 - 1;
                    this.f7197c++;
                }
            }
            c3700g.f7208a = this.f7195a;
            this.f7195a = c3700g;
            int i13 = this.f7198d;
            int i14 = i13 + 1;
            this.f7198d = i14;
            int i15 = this.f7196b;
            if (i15 > 0 && (i14 & 1) == 0) {
                this.f7198d = i13 + 2;
                this.f7196b = i15 - 1;
                this.f7197c++;
            }
            int i16 = 4;
            while (true) {
                int i17 = i16 - 1;
                if ((this.f7198d & i17) != i17) {
                    return;
                }
                int i18 = this.f7197c;
                if (i18 == 0) {
                    C3700g<K, V> c3700g2 = this.f7195a;
                    C3700g<K, V> c3700g3 = c3700g2.f7208a;
                    C3700g<K, V> c3700g4 = c3700g3.f7208a;
                    c3700g3.f7208a = c3700g4.f7208a;
                    this.f7195a = c3700g3;
                    c3700g3.f7209b = c3700g4;
                    c3700g3.f7210c = c3700g2;
                    c3700g3.f7216i = c3700g2.f7216i + 1;
                    c3700g4.f7208a = c3700g3;
                    c3700g2.f7208a = c3700g3;
                } else if (i18 == 1) {
                    C3700g<K, V> c3700g5 = this.f7195a;
                    C3700g<K, V> c3700g6 = c3700g5.f7208a;
                    this.f7195a = c3700g6;
                    c3700g6.f7210c = c3700g5;
                    c3700g6.f7216i = c3700g5.f7216i + 1;
                    c3700g5.f7208a = c3700g6;
                    this.f7197c = 0;
                } else if (i18 == 2) {
                    this.f7197c = 0;
                }
                i16 *= 2;
            }
        }

        /* renamed from: c */
        public C3700g<K, V> m9549c() {
            C3700g<K, V> c3700g = this.f7195a;
            if (c3700g.f7208a == null) {
                return c3700g;
            }
            throw new IllegalStateException();
        }

        /* renamed from: b */
        public void m9548b(int i11) {
            this.f7196b = ((Integer.highestOneBit(i11) * 2) - 1) - i11;
            this.f7198d = 0;
            this.f7197c = 0;
            this.f7195a = null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.airbnb.lottie.parser.moshi.LinkedHashTreeMap$c */
    public static class C3696c<K, V> {

        /* renamed from: a */
        public C3700g<K, V> f7199a;

        /* renamed from: b */
        public void m9551b(C3700g<K, V> c3700g) {
            C3700g<K, V> c3700g2 = null;
            while (c3700g != null) {
                c3700g.f7208a = c3700g2;
                c3700g2 = c3700g;
                c3700g = c3700g.f7209b;
            }
            this.f7199a = c3700g2;
        }

        /* renamed from: a */
        public C3700g<K, V> m9550a() {
            C3700g<K, V> c3700g = this.f7199a;
            if (c3700g == null) {
                return null;
            }
            C3700g<K, V> c3700g2 = c3700g.f7208a;
            c3700g.f7208a = null;
            C3700g<K, V> c3700g3 = c3700g.f7210c;
            while (true) {
                C3700g<K, V> c3700g4 = c3700g2;
                c3700g2 = c3700g3;
                if (c3700g2 == null) {
                    this.f7199a = c3700g4;
                    return c3700g;
                }
                c3700g2.f7208a = c3700g4;
                c3700g3 = c3700g2.f7209b;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.airbnb.lottie.parser.moshi.LinkedHashTreeMap$d */
    public final class C3697d extends AbstractSet<Map.Entry<K, V>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.airbnb.lottie.parser.moshi.LinkedHashTreeMap$d$a */
        public class a extends LinkedHashTreeMap<K, V>.AbstractC3699f<Map.Entry<K, V>> {
            public a() {
                super();
            }

            @Override // java.util.Iterator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> next() {
                return m9553a();
            }
        }

        public C3697d() {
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
            C3700g<K, V> c3700gFindByEntry;
            if (!(obj instanceof Map.Entry) || (c3700gFindByEntry = LinkedHashTreeMap.this.findByEntry((Map.Entry) obj)) == null) {
                return false;
            }
            LinkedHashTreeMap.this.removeInternal(c3700gFindByEntry, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedHashTreeMap.this.size;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.airbnb.lottie.parser.moshi.LinkedHashTreeMap$e */
    public final class C3698e extends AbstractSet<K> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.airbnb.lottie.parser.moshi.LinkedHashTreeMap$e$a */
        public class a extends LinkedHashTreeMap<K, V>.AbstractC3699f<K> {
            public a() {
                super();
            }

            @Override // java.util.Iterator
            public K next() {
                return m9553a().f7213f;
            }
        }

        public C3698e() {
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
    /* renamed from: com.airbnb.lottie.parser.moshi.LinkedHashTreeMap$f */
    public abstract class AbstractC3699f<T> implements Iterator<T> {

        /* renamed from: a */
        public C3700g<K, V> f7204a;

        /* renamed from: b */
        public C3700g<K, V> f7205b = null;

        /* renamed from: c */
        public int f7206c;

        public AbstractC3699f() {
            this.f7204a = LinkedHashTreeMap.this.header.f7211d;
            this.f7206c = LinkedHashTreeMap.this.modCount;
        }

        /* renamed from: a */
        public final C3700g<K, V> m9553a() {
            C3700g<K, V> c3700g = this.f7204a;
            LinkedHashTreeMap linkedHashTreeMap = LinkedHashTreeMap.this;
            if (c3700g == linkedHashTreeMap.header) {
                throw new NoSuchElementException();
            }
            if (linkedHashTreeMap.modCount != this.f7206c) {
                throw new ConcurrentModificationException();
            }
            this.f7204a = c3700g.f7211d;
            this.f7205b = c3700g;
            return c3700g;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f7204a != LinkedHashTreeMap.this.header;
        }

        @Override // java.util.Iterator
        public final void remove() {
            C3700g<K, V> c3700g = this.f7205b;
            if (c3700g == null) {
                throw new IllegalStateException();
            }
            LinkedHashTreeMap.this.removeInternal(c3700g, true);
            this.f7205b = null;
            this.f7206c = LinkedHashTreeMap.this.modCount;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.airbnb.lottie.parser.moshi.LinkedHashTreeMap$g */
    public static final class C3700g<K, V> implements Map.Entry<K, V> {

        /* renamed from: a */
        public C3700g<K, V> f7208a;

        /* renamed from: b */
        public C3700g<K, V> f7209b;

        /* renamed from: c */
        public C3700g<K, V> f7210c;

        /* renamed from: d */
        public C3700g<K, V> f7211d;

        /* renamed from: e */
        public C3700g<K, V> f7212e;

        /* renamed from: f */
        public final K f7213f;

        /* renamed from: g */
        public final int f7214g;

        /* renamed from: h */
        public V f7215h;

        /* renamed from: i */
        public int f7216i;

        public C3700g() {
            this.f7213f = null;
            this.f7214g = -1;
            this.f7212e = this;
            this.f7211d = this;
        }

        /* renamed from: a */
        public C3700g<K, V> m9554a() {
            C3700g<K, V> c3700g = this;
            for (C3700g<K, V> c3700g2 = this.f7209b; c3700g2 != null; c3700g2 = c3700g2.f7209b) {
                c3700g = c3700g2;
            }
            return c3700g;
        }

        /* renamed from: b */
        public C3700g<K, V> m9555b() {
            C3700g<K, V> c3700g = this;
            for (C3700g<K, V> c3700g2 = this.f7210c; c3700g2 != null; c3700g2 = c3700g2.f7210c) {
                c3700g = c3700g2;
            }
            return c3700g;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                K k11 = this.f7213f;
                if (k11 != null ? k11.equals(entry.getKey()) : entry.getKey() == null) {
                    V v11 = this.f7215h;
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
            return this.f7213f;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f7215h;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k11 = this.f7213f;
            int iHashCode = k11 == null ? 0 : k11.hashCode();
            V v11 = this.f7215h;
            return iHashCode ^ (v11 != null ? v11.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v11) {
            V v12 = this.f7215h;
            this.f7215h = v11;
            return v12;
        }

        public String toString() {
            return this.f7213f + "=" + this.f7215h;
        }

        public C3700g(C3700g<K, V> c3700g, K k11, int i11, C3700g<K, V> c3700g2, C3700g<K, V> c3700g3) {
            this.f7208a = c3700g;
            this.f7213f = k11;
            this.f7214g = i11;
            this.f7216i = 1;
            this.f7211d = c3700g2;
            this.f7212e = c3700g3;
            c3700g3.f7211d = this;
            c3700g2.f7212e = this;
        }
    }

    public LinkedHashTreeMap() {
        this(null);
    }

    private void doubleCapacity() {
        C3700g<K, V>[] c3700gArrDoubleCapacity = doubleCapacity(this.table);
        this.table = c3700gArrDoubleCapacity;
        this.threshold = (c3700gArrDoubleCapacity.length / 2) + (c3700gArrDoubleCapacity.length / 4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C3700g<K, V> findByObject(Object obj) {
        if (obj != 0) {
            try {
                return find(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    public void removeInternal(C3700g<K, V> c3700g, boolean z11) {
        int i11;
        if (z11) {
            C3700g<K, V> c3700g2 = c3700g.f7212e;
            c3700g2.f7211d = c3700g.f7211d;
            c3700g.f7211d.f7212e = c3700g2;
            c3700g.f7212e = null;
            c3700g.f7211d = null;
        }
        C3700g<K, V> c3700g3 = c3700g.f7209b;
        C3700g<K, V> c3700g4 = c3700g.f7210c;
        C3700g<K, V> c3700g5 = c3700g.f7208a;
        int i12 = 0;
        if (c3700g3 == null || c3700g4 == null) {
            if (c3700g3 != null) {
                replaceInParent(c3700g, c3700g3);
                c3700g.f7209b = null;
            } else if (c3700g4 != null) {
                replaceInParent(c3700g, c3700g4);
                c3700g.f7210c = null;
            } else {
                replaceInParent(c3700g, null);
            }
            rebalance(c3700g5, false);
            this.size--;
            this.modCount++;
            return;
        }
        C3700g<K, V> c3700gM9555b = c3700g3.f7216i > c3700g4.f7216i ? c3700g3.m9555b() : c3700g4.m9554a();
        removeInternal(c3700gM9555b, false);
        C3700g<K, V> c3700g6 = c3700g.f7209b;
        if (c3700g6 != null) {
            i11 = c3700g6.f7216i;
            c3700gM9555b.f7209b = c3700g6;
            c3700g6.f7208a = c3700gM9555b;
            c3700g.f7209b = null;
        } else {
            i11 = 0;
        }
        C3700g<K, V> c3700g7 = c3700g.f7210c;
        if (c3700g7 != null) {
            i12 = c3700g7.f7216i;
            c3700gM9555b.f7210c = c3700g7;
            c3700g7.f7208a = c3700gM9555b;
            c3700g.f7210c = null;
        }
        c3700gM9555b.f7216i = Math.max(i11, i12) + 1;
        replaceInParent(c3700g, c3700gM9555b);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.airbnb.lottie.parser.moshi.LinkedHashTreeMap$a */
    public class C3694a implements Comparator<Comparable> {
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
        this.header = new C3700g<>();
        C3700g<K, V>[] c3700gArr = new C3700g[16];
        this.table = c3700gArr;
        this.threshold = (c3700gArr.length / 2) + (c3700gArr.length / 4);
    }

    private boolean equal(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    private void rebalance(C3700g<K, V> c3700g, boolean z11) {
        while (c3700g != null) {
            C3700g<K, V> c3700g2 = c3700g.f7209b;
            C3700g<K, V> c3700g3 = c3700g.f7210c;
            int i11 = c3700g2 != null ? c3700g2.f7216i : 0;
            int i12 = c3700g3 != null ? c3700g3.f7216i : 0;
            int i13 = i11 - i12;
            if (i13 == -2) {
                C3700g<K, V> c3700g4 = c3700g3.f7209b;
                C3700g<K, V> c3700g5 = c3700g3.f7210c;
                int i14 = (c3700g4 != null ? c3700g4.f7216i : 0) - (c3700g5 != null ? c3700g5.f7216i : 0);
                if (i14 == -1 || (i14 == 0 && !z11)) {
                    rotateLeft(c3700g);
                } else {
                    rotateRight(c3700g3);
                    rotateLeft(c3700g);
                }
                if (z11) {
                    return;
                }
            } else if (i13 == 2) {
                C3700g<K, V> c3700g6 = c3700g2.f7209b;
                C3700g<K, V> c3700g7 = c3700g2.f7210c;
                int i15 = (c3700g6 != null ? c3700g6.f7216i : 0) - (c3700g7 != null ? c3700g7.f7216i : 0);
                if (i15 == 1 || (i15 == 0 && !z11)) {
                    rotateRight(c3700g);
                } else {
                    rotateLeft(c3700g2);
                    rotateRight(c3700g);
                }
                if (z11) {
                    return;
                }
            } else if (i13 == 0) {
                c3700g.f7216i = i11 + 1;
                if (z11) {
                    return;
                }
            } else {
                c3700g.f7216i = Math.max(i11, i12) + 1;
                if (!z11) {
                    return;
                }
            }
            c3700g = c3700g.f7208a;
        }
    }

    private void replaceInParent(C3700g<K, V> c3700g, C3700g<K, V> c3700g2) {
        C3700g<K, V> c3700g3 = c3700g.f7208a;
        c3700g.f7208a = null;
        if (c3700g2 != null) {
            c3700g2.f7208a = c3700g3;
        }
        if (c3700g3 == null) {
            int i11 = c3700g.f7214g;
            this.table[i11 & (r0.length - 1)] = c3700g2;
        } else if (c3700g3.f7209b == c3700g) {
            c3700g3.f7209b = c3700g2;
        } else {
            c3700g3.f7210c = c3700g2;
        }
    }

    private void rotateLeft(C3700g<K, V> c3700g) {
        C3700g<K, V> c3700g2 = c3700g.f7209b;
        C3700g<K, V> c3700g3 = c3700g.f7210c;
        C3700g<K, V> c3700g4 = c3700g3.f7209b;
        C3700g<K, V> c3700g5 = c3700g3.f7210c;
        c3700g.f7210c = c3700g4;
        if (c3700g4 != null) {
            c3700g4.f7208a = c3700g;
        }
        replaceInParent(c3700g, c3700g3);
        c3700g3.f7209b = c3700g;
        c3700g.f7208a = c3700g3;
        int iMax = Math.max(c3700g2 != null ? c3700g2.f7216i : 0, c3700g4 != null ? c3700g4.f7216i : 0) + 1;
        c3700g.f7216i = iMax;
        c3700g3.f7216i = Math.max(iMax, c3700g5 != null ? c3700g5.f7216i : 0) + 1;
    }

    private void rotateRight(C3700g<K, V> c3700g) {
        C3700g<K, V> c3700g2 = c3700g.f7209b;
        C3700g<K, V> c3700g3 = c3700g.f7210c;
        C3700g<K, V> c3700g4 = c3700g2.f7209b;
        C3700g<K, V> c3700g5 = c3700g2.f7210c;
        c3700g.f7209b = c3700g5;
        if (c3700g5 != null) {
            c3700g5.f7208a = c3700g;
        }
        replaceInParent(c3700g, c3700g2);
        c3700g2.f7210c = c3700g;
        c3700g.f7208a = c3700g2;
        int iMax = Math.max(c3700g3 != null ? c3700g3.f7216i : 0, c3700g5 != null ? c3700g5.f7216i : 0) + 1;
        c3700g.f7216i = iMax;
        c3700g2.f7216i = Math.max(iMax, c3700g4 != null ? c3700g4.f7216i : 0) + 1;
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
        C3700g<K, V> c3700g = this.header;
        C3700g<K, V> c3700g2 = c3700g.f7211d;
        while (c3700g2 != c3700g) {
            C3700g<K, V> c3700g3 = c3700g2.f7211d;
            c3700g2.f7212e = null;
            c3700g2.f7211d = null;
            c3700g2 = c3700g3;
        }
        c3700g.f7212e = c3700g;
        c3700g.f7211d = c3700g;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        LinkedHashTreeMap<K, V>.C3697d c3697d = this.entrySet;
        if (c3697d != null) {
            return c3697d;
        }
        LinkedHashTreeMap<K, V>.C3697d c3697d2 = new C3697d();
        this.entrySet = c3697d2;
        return c3697d2;
    }

    public C3700g<K, V> find(K k11, boolean z11) {
        int i11;
        C3700g<K, V> c3700g;
        Comparator<? super K> comparator = this.comparator;
        C3700g<K, V>[] c3700gArr = this.table;
        int iSecondaryHash = secondaryHash(k11.hashCode());
        int length = (c3700gArr.length - 1) & iSecondaryHash;
        C3700g<K, V> c3700g2 = c3700gArr[length];
        if (c3700g2 != null) {
            Comparable comparable = comparator == NATURAL_ORDER ? (Comparable) k11 : null;
            while (true) {
                int iCompareTo = comparable != null ? comparable.compareTo(c3700g2.f7213f) : comparator.compare(k11, c3700g2.f7213f);
                if (iCompareTo == 0) {
                    return c3700g2;
                }
                C3700g<K, V> c3700g3 = iCompareTo < 0 ? c3700g2.f7209b : c3700g2.f7210c;
                if (c3700g3 == null) {
                    i11 = iCompareTo;
                    break;
                }
                c3700g2 = c3700g3;
            }
        } else {
            i11 = 0;
        }
        if (!z11) {
            return null;
        }
        C3700g<K, V> c3700g4 = this.header;
        if (c3700g2 != null) {
            C3700g<K, V> c3700g5 = c3700g2;
            c3700g = new C3700g<>(c3700g5, k11, iSecondaryHash, c3700g4, c3700g4.f7212e);
            if (i11 < 0) {
                c3700g5.f7209b = c3700g;
            } else {
                c3700g5.f7210c = c3700g;
            }
            rebalance(c3700g5, true);
        } else {
            if (comparator == NATURAL_ORDER && !(k11 instanceof Comparable)) {
                throw new ClassCastException(k11.getClass().getName() + " is not Comparable");
            }
            c3700g = new C3700g<>(c3700g2, k11, iSecondaryHash, c3700g4, c3700g4.f7212e);
            c3700gArr[length] = c3700g;
        }
        int i12 = this.size;
        this.size = i12 + 1;
        if (i12 > this.threshold) {
            doubleCapacity();
        }
        this.modCount++;
        return c3700g;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        LinkedHashTreeMap<K, V>.C3698e c3698e = this.keySet;
        if (c3698e != null) {
            return c3698e;
        }
        LinkedHashTreeMap<K, V>.C3698e c3698e2 = new C3698e();
        this.keySet = c3698e2;
        return c3698e2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k11, V v11) {
        if (k11 == null) {
            throw new NullPointerException("key == null");
        }
        C3700g<K, V> c3700gFind = find(k11, true);
        V v12 = c3700gFind.f7215h;
        c3700gFind.f7215h = v11;
        return v12;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    public static <K, V> C3700g<K, V>[] doubleCapacity(C3700g<K, V>[] c3700gArr) {
        int length = c3700gArr.length;
        C3700g<K, V>[] c3700gArr2 = new C3700g[length * 2];
        C3696c c3696c = new C3696c();
        C3695b c3695b = new C3695b();
        C3695b c3695b2 = new C3695b();
        for (int i11 = 0; i11 < length; i11++) {
            C3700g<K, V> c3700g = c3700gArr[i11];
            if (c3700g != null) {
                c3696c.m9551b(c3700g);
                int i12 = 0;
                int i13 = 0;
                while (true) {
                    C3700g<K, V> c3700gM9550a = c3696c.m9550a();
                    if (c3700gM9550a == null) {
                        break;
                    }
                    if ((c3700gM9550a.f7214g & length) == 0) {
                        i12++;
                    } else {
                        i13++;
                    }
                }
                c3695b.m9548b(i12);
                c3695b2.m9548b(i13);
                c3696c.m9551b(c3700g);
                while (true) {
                    C3700g<K, V> c3700gM9550a2 = c3696c.m9550a();
                    if (c3700gM9550a2 == null) {
                        break;
                    }
                    if ((c3700gM9550a2.f7214g & length) == 0) {
                        c3695b.m9547a(c3700gM9550a2);
                    } else {
                        c3695b2.m9547a(c3700gM9550a2);
                    }
                }
                c3700gArr2[i11] = i12 > 0 ? c3695b.m9549c() : null;
                c3700gArr2[i11 + length] = i13 > 0 ? c3695b2.m9549c() : null;
            }
        }
        return c3700gArr2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (findByObject(obj) != null) {
            return true;
        }
        return false;
    }

    public C3700g<K, V> findByEntry(Map.Entry<?, ?> entry) {
        C3700g<K, V> c3700gFindByObject = findByObject(entry.getKey());
        if (c3700gFindByObject != null && equal(c3700gFindByObject.f7215h, entry.getValue())) {
            return c3700gFindByObject;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        C3700g<K, V> c3700gFindByObject = findByObject(obj);
        if (c3700gFindByObject != null) {
            return c3700gFindByObject.f7215h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        C3700g<K, V> c3700gRemoveInternalByKey = removeInternalByKey(obj);
        if (c3700gRemoveInternalByKey != null) {
            return c3700gRemoveInternalByKey.f7215h;
        }
        return null;
    }

    public C3700g<K, V> removeInternalByKey(Object obj) {
        C3700g<K, V> c3700gFindByObject = findByObject(obj);
        if (c3700gFindByObject != null) {
            removeInternal(c3700gFindByObject, true);
        }
        return c3700gFindByObject;
    }
}
