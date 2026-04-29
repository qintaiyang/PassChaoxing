package androidx.collection;

import androidx.collection.internal.ContainerHelpersKt;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import kotlin.collections.C35407q;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;
import p50.InterfaceC38926k;
import p563f2.C32947a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSimpleArrayMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SimpleArrayMap.kt\nandroidx/collection/SimpleArrayMap\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,769:1\n297#1,5:770\n297#1,5:775\n1#2:780\n*S KotlinDebug\n*F\n+ 1 SimpleArrayMap.kt\nandroidx/collection/SimpleArrayMap\n*L\n276#1:770,5\n291#1:775,5\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class SimpleArrayMap<K, V> {

    @NotNull
    private Object[] array;

    @NotNull
    private int[] hashes;
    private int size;

    @InterfaceC38926k
    public SimpleArrayMap() {
        this(0, 1, null);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof SimpleArrayMap) {
                if (size() != ((SimpleArrayMap) obj).size()) {
                    return false;
                }
                SimpleArrayMap simpleArrayMap = (SimpleArrayMap) obj;
                int i11 = this.size;
                for (int i12 = 0; i12 < i11; i12++) {
                    K kKeyAt = keyAt(i12);
                    V vValueAt = valueAt(i12);
                    Object obj2 = simpleArrayMap.get(kKeyAt);
                    if (vValueAt == null) {
                        if (obj2 != null || !simpleArrayMap.containsKey(kKeyAt)) {
                            return false;
                        }
                    } else if (!C35645f0.m144267g(vValueAt, obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || size() != ((Map) obj).size()) {
                return false;
            }
            int i13 = this.size;
            for (int i14 = 0; i14 < i13; i14++) {
                K kKeyAt2 = keyAt(i14);
                V vValueAt2 = valueAt(i14);
                Object obj3 = ((Map) obj).get(kKeyAt2);
                if (vValueAt2 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(kKeyAt2)) {
                        return false;
                    }
                } else if (!C35645f0.m144267g(vValueAt2, obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    @Nullable
    public V remove(K k11) {
        int iIndexOfKey = indexOfKey(k11);
        if (iIndexOfKey >= 0) {
            return removeAt(iIndexOfKey);
        }
        return null;
    }

    @Nullable
    public V replace(K k11, V v11) {
        int iIndexOfKey = indexOfKey(k11);
        if (iIndexOfKey >= 0) {
            return setValueAt(iIndexOfKey, v11);
        }
        return null;
    }

    @InterfaceC38926k
    public SimpleArrayMap(int i11) {
        this.hashes = i11 == 0 ? ContainerHelpersKt.EMPTY_INTS : new int[i11];
        this.array = i11 == 0 ? ContainerHelpersKt.EMPTY_OBJECTS : new Object[i11 << 1];
    }

    private final int indexOf(K k11, int i11) {
        int i12 = this.size;
        if (i12 == 0) {
            return -1;
        }
        int iBinarySearch = ContainerHelpersKt.binarySearch(this.hashes, i12, i11);
        if (iBinarySearch < 0 || C35645f0.m144267g(k11, this.array[iBinarySearch << 1])) {
            return iBinarySearch;
        }
        int i13 = iBinarySearch + 1;
        while (i13 < i12 && this.hashes[i13] == i11) {
            if (C35645f0.m144267g(k11, this.array[i13 << 1])) {
                return i13;
            }
            i13++;
        }
        for (int i14 = iBinarySearch - 1; i14 >= 0 && this.hashes[i14] == i11; i14--) {
            if (C35645f0.m144267g(k11, this.array[i14 << 1])) {
                return i14;
            }
        }
        return ~i13;
    }

    private final int indexOfNull() {
        int i11 = this.size;
        if (i11 == 0) {
            return -1;
        }
        int iBinarySearch = ContainerHelpersKt.binarySearch(this.hashes, i11, 0);
        if (iBinarySearch < 0 || this.array[iBinarySearch << 1] == null) {
            return iBinarySearch;
        }
        int i12 = iBinarySearch + 1;
        while (i12 < i11 && this.hashes[i12] == 0) {
            if (this.array[i12 << 1] == null) {
                return i12;
            }
            i12++;
        }
        for (int i13 = iBinarySearch - 1; i13 >= 0 && this.hashes[i13] == 0; i13--) {
            if (this.array[i13 << 1] == null) {
                return i13;
            }
        }
        return ~i12;
    }

    @InterfaceC38925j(name = "__restricted$indexOfValue")
    public final int __restricted$indexOfValue(V v11) {
        int i11 = this.size * 2;
        Object[] objArr = this.array;
        if (v11 == null) {
            for (int i12 = 1; i12 < i11; i12 += 2) {
                if (objArr[i12] == null) {
                    return i12 >> 1;
                }
            }
            return -1;
        }
        for (int i13 = 1; i13 < i11; i13 += 2) {
            if (C35645f0.m144267g(v11, objArr[i13])) {
                return i13 >> 1;
            }
        }
        return -1;
    }

    public void clear() {
        if (this.size > 0) {
            this.hashes = ContainerHelpersKt.EMPTY_INTS;
            this.array = ContainerHelpersKt.EMPTY_OBJECTS;
            this.size = 0;
        }
        if (this.size > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public void ensureCapacity(int i11) {
        int i12 = this.size;
        int[] iArr = this.hashes;
        if (iArr.length < i11) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, i11);
            C35645f0.m144275o(iArrCopyOf, "copyOf(this, newSize)");
            this.hashes = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.array, i11 * 2);
            C35645f0.m144275o(objArrCopyOf, "copyOf(this, newSize)");
            this.array = objArrCopyOf;
        }
        if (this.size != i12) {
            throw new ConcurrentModificationException();
        }
    }

    public int hashCode() {
        int[] iArr = this.hashes;
        Object[] objArr = this.array;
        int i11 = this.size;
        int i12 = 1;
        int i13 = 0;
        int iHashCode = 0;
        while (i13 < i11) {
            Object obj = objArr[i12];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i13];
            i13++;
            i12 += 2;
        }
        return iHashCode;
    }

    public int indexOfKey(K k11) {
        return k11 == null ? indexOfNull() : indexOf(k11, k11.hashCode());
    }

    public boolean isEmpty() {
        return this.size <= 0;
    }

    public K keyAt(int i11) {
        if (i11 >= 0 && i11 < this.size) {
            return (K) this.array[i11 << 1];
        }
        throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i11).toString());
    }

    @Nullable
    public V put(K k11, V v11) {
        int i11 = this.size;
        int iHashCode = k11 != null ? k11.hashCode() : 0;
        int iIndexOf = k11 != null ? indexOf(k11, iHashCode) : indexOfNull();
        if (iIndexOf >= 0) {
            int i12 = (iIndexOf << 1) + 1;
            Object[] objArr = this.array;
            V v12 = (V) objArr[i12];
            objArr[i12] = v11;
            return v12;
        }
        int i13 = ~iIndexOf;
        int[] iArr = this.hashes;
        if (i11 >= iArr.length) {
            int i14 = 8;
            if (i11 >= 8) {
                i14 = (i11 >> 1) + i11;
            } else if (i11 < 4) {
                i14 = 4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i14);
            C35645f0.m144275o(iArrCopyOf, "copyOf(this, newSize)");
            this.hashes = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.array, i14 << 1);
            C35645f0.m144275o(objArrCopyOf, "copyOf(this, newSize)");
            this.array = objArrCopyOf;
            if (i11 != this.size) {
                throw new ConcurrentModificationException();
            }
        }
        if (i13 < i11) {
            int[] iArr2 = this.hashes;
            int i15 = i13 + 1;
            C35407q.m143115z0(iArr2, iArr2, i15, i13, i11);
            Object[] objArr2 = this.array;
            C35407q.m142834B0(objArr2, objArr2, i15 << 1, i13 << 1, this.size << 1);
        }
        int i16 = this.size;
        if (i11 == i16) {
            int[] iArr3 = this.hashes;
            if (i13 < iArr3.length) {
                iArr3[i13] = iHashCode;
                Object[] objArr3 = this.array;
                int i17 = i13 << 1;
                objArr3[i17] = k11;
                objArr3[i17 + 1] = v11;
                this.size = i16 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public void putAll(@NotNull SimpleArrayMap<? extends K, ? extends V> map) {
        C35645f0.m144276p(map, "map");
        int i11 = map.size;
        ensureCapacity(this.size + i11);
        if (this.size != 0) {
            for (int i12 = 0; i12 < i11; i12++) {
                put(map.keyAt(i12), map.valueAt(i12));
            }
        } else if (i11 > 0) {
            C35407q.m143115z0(map.hashes, this.hashes, 0, 0, i11);
            C35407q.m142834B0(map.array, this.array, 0, 0, i11 << 1);
            this.size = i11;
        }
    }

    public V removeAt(int i11) {
        int i12;
        if (i11 < 0 || i11 >= (i12 = this.size)) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i11).toString());
        }
        Object[] objArr = this.array;
        int i13 = i11 << 1;
        V v11 = (V) objArr[i13 + 1];
        if (i12 <= 1) {
            clear();
            return v11;
        }
        int i14 = i12 - 1;
        int[] iArr = this.hashes;
        if (iArr.length <= 8 || i12 >= iArr.length / 3) {
            if (i11 < i14) {
                int i15 = i11 + 1;
                C35407q.m143115z0(iArr, iArr, i11, i15, i12);
                Object[] objArr2 = this.array;
                C35407q.m142834B0(objArr2, objArr2, i13, i15 << 1, i12 << 1);
            }
            Object[] objArr3 = this.array;
            int i16 = i14 << 1;
            objArr3[i16] = null;
            objArr3[i16 + 1] = null;
        } else {
            int i17 = i12 > 8 ? i12 + (i12 >> 1) : 8;
            int[] iArrCopyOf = Arrays.copyOf(iArr, i17);
            C35645f0.m144275o(iArrCopyOf, "copyOf(this, newSize)");
            this.hashes = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.array, i17 << 1);
            C35645f0.m144275o(objArrCopyOf, "copyOf(this, newSize)");
            this.array = objArrCopyOf;
            if (i12 != this.size) {
                throw new ConcurrentModificationException();
            }
            if (i11 > 0) {
                C35407q.m143115z0(iArr, this.hashes, 0, 0, i11);
                C35407q.m142834B0(objArr, this.array, 0, 0, i13);
            }
            if (i11 < i14) {
                int i18 = i11 + 1;
                C35407q.m143115z0(iArr, this.hashes, i11, i18, i12);
                C35407q.m142834B0(objArr, this.array, i13, i18 << 1, i12 << 1);
            }
        }
        if (i12 != this.size) {
            throw new ConcurrentModificationException();
        }
        this.size = i14;
        return v11;
    }

    public V setValueAt(int i11, V v11) {
        if (i11 < 0 || i11 >= this.size) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i11).toString());
        }
        int i12 = (i11 << 1) + 1;
        Object[] objArr = this.array;
        V v12 = (V) objArr[i12];
        objArr[i12] = v11;
        return v12;
    }

    public int size() {
        return this.size;
    }

    public V valueAt(int i11) {
        if (i11 >= 0 && i11 < this.size) {
            return (V) this.array[(i11 << 1) + 1];
        }
        throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i11).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final <T extends V> T getOrDefaultInternal(Object obj, T t11) {
        int iIndexOfKey = indexOfKey(obj);
        if (iIndexOfKey >= 0) {
            return (T) this.array[(iIndexOfKey << 1) + 1];
        }
        return t11;
    }

    public boolean containsKey(K k11) {
        if (indexOfKey(k11) >= 0) {
            return true;
        }
        return false;
    }

    public boolean containsValue(V v11) {
        if (__restricted$indexOfValue(v11) >= 0) {
            return true;
        }
        return false;
    }

    @Nullable
    public V get(K k11) {
        int iIndexOfKey = indexOfKey(k11);
        if (iIndexOfKey >= 0) {
            return (V) this.array[(iIndexOfKey << 1) + 1];
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public V getOrDefault(@Nullable Object obj, V v11) {
        int iIndexOfKey = indexOfKey(obj);
        if (iIndexOfKey >= 0) {
            return (V) this.array[(iIndexOfKey << 1) + 1];
        }
        return v11;
    }

    @Nullable
    public V putIfAbsent(K k11, V v11) {
        V v12 = get(k11);
        if (v12 == null) {
            return put(k11, v11);
        }
        return v12;
    }

    public boolean remove(K k11, V v11) {
        int iIndexOfKey = indexOfKey(k11);
        if (iIndexOfKey < 0 || !C35645f0.m144267g(v11, valueAt(iIndexOfKey))) {
            return false;
        }
        removeAt(iIndexOfKey);
        return true;
    }

    public boolean replace(K k11, V v11, V v12) {
        int iIndexOfKey = indexOfKey(k11);
        if (iIndexOfKey < 0 || !C35645f0.m144267g(v11, valueAt(iIndexOfKey))) {
            return false;
        }
        setValueAt(iIndexOfKey, v12);
        return true;
    }

    @NotNull
    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.size * 28);
        sb2.append('{');
        int i11 = this.size;
        for (int i12 = 0; i12 < i11; i12++) {
            if (i12 > 0) {
                sb2.append(", ");
            }
            K kKeyAt = keyAt(i12);
            if (kKeyAt != sb2) {
                sb2.append(kKeyAt);
            } else {
                sb2.append("(this Map)");
            }
            sb2.append(C32947a.f126952h);
            V vValueAt = valueAt(i12);
            if (vValueAt != sb2) {
                sb2.append(vValueAt);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        C35645f0.m144275o(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    public /* synthetic */ SimpleArrayMap(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i11);
    }

    public SimpleArrayMap(@Nullable SimpleArrayMap<? extends K, ? extends V> simpleArrayMap) {
        this(0, 1, null);
        if (simpleArrayMap != null) {
            putAll(simpleArrayMap);
        }
    }
}
