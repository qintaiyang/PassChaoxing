package kotlin.collections.builders;

import java.io.InvalidObjectException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.collections.AbstractC35368d;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p563f2.C32947a;
import p774n2.C37850f;
import r50.InterfaceC39455d;
import r50.InterfaceC39458g;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nMapBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapBuilder.kt\nkotlin/collections/builders/MapBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,751:1\n1#2:752\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class MapBuilder<K, V> implements Map<K, V>, Serializable, InterfaceC39458g {

    @NotNull
    public static final C35350a Companion = new C35350a(null);

    @NotNull
    private static final MapBuilder Empty;
    private static final int INITIAL_CAPACITY = 8;
    private static final int INITIAL_MAX_PROBE_DISTANCE = 2;
    private static final int MAGIC = -1640531527;
    private static final int TOMBSTONE = -1;

    @Nullable
    private C35361c<K, V> entriesView;

    @NotNull
    private int[] hashArray;
    private int hashShift;
    private boolean isReadOnly;

    @NotNull
    private K[] keysArray;

    @Nullable
    private C35362d<K> keysView;
    private int length;
    private int maxProbeDistance;
    private int modCount;

    @NotNull
    private int[] presenceArray;
    private int size;

    @Nullable
    private V[] valuesArray;

    @Nullable
    private C35363e<V> valuesView;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.collections.builders.MapBuilder$a */
    public static final class C35350a {
        public /* synthetic */ C35350a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: c */
        public final int m142432c(int i11) {
            return Integer.highestOneBit(C41577u.m168385u(i11, 1) * 3);
        }

        public C35350a() {
        }

        /* renamed from: d */
        public final int m142433d(int i11) {
            return Integer.numberOfLeadingZeros(i11) + 1;
        }

        @NotNull
        /* renamed from: e */
        public final MapBuilder m142434e() {
            return MapBuilder.Empty;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.collections.builders.MapBuilder$b */
    public static final class C35351b<K, V> extends C35353d<K, V> implements Iterator<Map.Entry<K, V>>, InterfaceC39455d {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C35351b(@NotNull MapBuilder<K, V> map) {
            super(map);
            C35645f0.m144276p(map, "map");
        }

        /* renamed from: m */
        public final void m142436m(@NotNull StringBuilder sb2) {
            C35645f0.m144276p(sb2, "sb");
            if (m142440c() >= ((MapBuilder) m142442h()).length) {
                throw new NoSuchElementException();
            }
            int iM142440c = m142440c();
            m142444j(iM142440c + 1);
            m142445k(iM142440c);
            Object obj = ((MapBuilder) m142442h()).keysArray[m142441d()];
            if (obj == m142442h()) {
                sb2.append("(this Map)");
            } else {
                sb2.append(obj);
            }
            sb2.append(C32947a.f126952h);
            Object[] objArr = ((MapBuilder) m142442h()).valuesArray;
            C35645f0.m144273m(objArr);
            Object obj2 = objArr[m142441d()];
            if (obj2 == m142442h()) {
                sb2.append("(this Map)");
            } else {
                sb2.append(obj2);
            }
            m142443i();
        }

        @Override // java.util.Iterator
        @NotNull
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public C35352c<K, V> next() {
            m142439a();
            if (m142440c() < ((MapBuilder) m142442h()).length) {
                int iM142440c = m142440c();
                m142444j(iM142440c + 1);
                m142445k(iM142440c);
                C35352c<K, V> c35352c = new C35352c<>(m142442h(), m142441d());
                m142443i();
                return c35352c;
            }
            throw new NoSuchElementException();
        }

        /* renamed from: n */
        public final int m142437n() {
            int iHashCode;
            if (m142440c() < ((MapBuilder) m142442h()).length) {
                int iM142440c = m142440c();
                m142444j(iM142440c + 1);
                m142445k(iM142440c);
                Object obj = ((MapBuilder) m142442h()).keysArray[m142441d()];
                int iHashCode2 = 0;
                if (obj != null) {
                    iHashCode = obj.hashCode();
                } else {
                    iHashCode = 0;
                }
                Object[] objArr = ((MapBuilder) m142442h()).valuesArray;
                C35645f0.m144273m(objArr);
                Object obj2 = objArr[m142441d()];
                if (obj2 != null) {
                    iHashCode2 = obj2.hashCode();
                }
                int i11 = iHashCode ^ iHashCode2;
                m142443i();
                return i11;
            }
            throw new NoSuchElementException();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.collections.builders.MapBuilder$c */
    public static final class C35352c<K, V> implements Map.Entry<K, V>, InterfaceC39458g.a {

        /* renamed from: a */
        @NotNull
        public final MapBuilder<K, V> f133402a;

        /* renamed from: b */
        public final int f133403b;

        /* renamed from: c */
        public final int f133404c;

        public C35352c(@NotNull MapBuilder<K, V> map, int i11) {
            C35645f0.m144276p(map, "map");
            this.f133402a = map;
            this.f133403b = i11;
            this.f133404c = ((MapBuilder) map).modCount;
        }

        /* renamed from: a */
        private final void m142438a() {
            if (((MapBuilder) this.f133402a).modCount != this.f133404c) {
                throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
            }
        }

        @Override // java.util.Map.Entry
        public boolean equals(@Nullable Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return C35645f0.m144267g(entry.getKey(), getKey()) && C35645f0.m144267g(entry.getValue(), getValue());
        }

        @NotNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(getKey());
            sb2.append(C32947a.f126952h);
            sb2.append(getValue());
            return sb2.toString();
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            m142438a();
            return (K) ((MapBuilder) this.f133402a).keysArray[this.f133403b];
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            m142438a();
            Object[] objArr = ((MapBuilder) this.f133402a).valuesArray;
            C35645f0.m144273m(objArr);
            return (V) objArr[this.f133403b];
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            int iHashCode;
            K key = getKey();
            int iHashCode2 = 0;
            if (key != null) {
                iHashCode = key.hashCode();
            } else {
                iHashCode = 0;
            }
            V value = getValue();
            if (value != null) {
                iHashCode2 = value.hashCode();
            }
            return iHashCode ^ iHashCode2;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v11) {
            m142438a();
            this.f133402a.checkIsMutable$kotlin_stdlib();
            Object[] objArrAllocateValuesArray = this.f133402a.allocateValuesArray();
            int i11 = this.f133403b;
            V v12 = (V) objArrAllocateValuesArray[i11];
            objArrAllocateValuesArray[i11] = v11;
            return v12;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nMapBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapBuilder.kt\nkotlin/collections/builders/MapBuilder$Itr\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,751:1\n1#2:752\n*E\n"})
    /* renamed from: kotlin.collections.builders.MapBuilder$d */
    public static class C35353d<K, V> {

        /* renamed from: a */
        @NotNull
        public final MapBuilder<K, V> f133405a;

        /* renamed from: b */
        public int f133406b;

        /* renamed from: c */
        public int f133407c;

        /* renamed from: d */
        public int f133408d;

        public C35353d(@NotNull MapBuilder<K, V> map) {
            C35645f0.m144276p(map, "map");
            this.f133405a = map;
            this.f133407c = -1;
            this.f133408d = ((MapBuilder) map).modCount;
            m142443i();
        }

        /* renamed from: a */
        public final void m142439a() {
            if (((MapBuilder) this.f133405a).modCount != this.f133408d) {
                throw new ConcurrentModificationException();
            }
        }

        /* renamed from: c */
        public final int m142440c() {
            return this.f133406b;
        }

        /* renamed from: d */
        public final int m142441d() {
            return this.f133407c;
        }

        @NotNull
        /* renamed from: h */
        public final MapBuilder<K, V> m142442h() {
            return this.f133405a;
        }

        public final boolean hasNext() {
            return this.f133406b < ((MapBuilder) this.f133405a).length;
        }

        /* renamed from: i */
        public final void m142443i() {
            while (this.f133406b < ((MapBuilder) this.f133405a).length) {
                int[] iArr = ((MapBuilder) this.f133405a).presenceArray;
                int i11 = this.f133406b;
                if (iArr[i11] >= 0) {
                    return;
                } else {
                    this.f133406b = i11 + 1;
                }
            }
        }

        /* renamed from: j */
        public final void m142444j(int i11) {
            this.f133406b = i11;
        }

        /* renamed from: k */
        public final void m142445k(int i11) {
            this.f133407c = i11;
        }

        public final void remove() {
            m142439a();
            if (this.f133407c != -1) {
                this.f133405a.checkIsMutable$kotlin_stdlib();
                this.f133405a.removeEntryAt(this.f133407c);
                this.f133407c = -1;
                this.f133408d = ((MapBuilder) this.f133405a).modCount;
                return;
            }
            throw new IllegalStateException("Call next() before removing element from the iterator.");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.collections.builders.MapBuilder$e */
    public static final class C35354e<K, V> extends C35353d<K, V> implements Iterator<K>, InterfaceC39455d {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C35354e(@NotNull MapBuilder<K, V> map) {
            super(map);
            C35645f0.m144276p(map, "map");
        }

        @Override // java.util.Iterator
        public K next() {
            m142439a();
            if (m142440c() < ((MapBuilder) m142442h()).length) {
                int iM142440c = m142440c();
                m142444j(iM142440c + 1);
                m142445k(iM142440c);
                K k11 = (K) ((MapBuilder) m142442h()).keysArray[m142441d()];
                m142443i();
                return k11;
            }
            throw new NoSuchElementException();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.collections.builders.MapBuilder$f */
    public static final class C35355f<K, V> extends C35353d<K, V> implements Iterator<V>, InterfaceC39455d {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C35355f(@NotNull MapBuilder<K, V> map) {
            super(map);
            C35645f0.m144276p(map, "map");
        }

        @Override // java.util.Iterator
        public V next() {
            m142439a();
            if (m142440c() < ((MapBuilder) m142442h()).length) {
                int iM142440c = m142440c();
                m142444j(iM142440c + 1);
                m142445k(iM142440c);
                Object[] objArr = ((MapBuilder) m142442h()).valuesArray;
                C35645f0.m144273m(objArr);
                V v11 = (V) objArr[m142441d()];
                m142443i();
                return v11;
            }
            throw new NoSuchElementException();
        }
    }

    private MapBuilder(K[] kArr, V[] vArr, int[] iArr, int[] iArr2, int i11, int i12) {
        this.keysArray = kArr;
        this.valuesArray = vArr;
        this.presenceArray = iArr;
        this.hashArray = iArr2;
        this.maxProbeDistance = i11;
        this.length = i12;
        this.hashShift = Companion.m142433d(getHashSize());
    }

    static {
        MapBuilder mapBuilder = new MapBuilder(0);
        mapBuilder.isReadOnly = true;
        Empty = mapBuilder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final V[] allocateValuesArray() {
        V[] vArr = this.valuesArray;
        if (vArr != null) {
            return vArr;
        }
        V[] vArr2 = (V[]) C35360b.m142452d(getCapacity$kotlin_stdlib());
        this.valuesArray = vArr2;
        return vArr2;
    }

    private final void compact(boolean z11) {
        int i11;
        V[] vArr = this.valuesArray;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            i11 = this.length;
            if (i12 >= i11) {
                break;
            }
            int[] iArr = this.presenceArray;
            int i14 = iArr[i12];
            if (i14 >= 0) {
                K[] kArr = this.keysArray;
                kArr[i13] = kArr[i12];
                if (vArr != null) {
                    vArr[i13] = vArr[i12];
                }
                if (z11) {
                    iArr[i13] = i14;
                    this.hashArray[i14] = i13 + 1;
                }
                i13++;
            }
            i12++;
        }
        C35360b.m142455g(this.keysArray, i13, i11);
        if (vArr != null) {
            C35360b.m142455g(vArr, i13, this.length);
        }
        this.length = i13;
    }

    private final void ensureCapacity(int i11) {
        if (i11 < 0) {
            throw new OutOfMemoryError();
        }
        if (i11 > getCapacity$kotlin_stdlib()) {
            int iM142479e = AbstractC35368d.Companion.m142479e(getCapacity$kotlin_stdlib(), i11);
            this.keysArray = (K[]) C35360b.m142453e(this.keysArray, iM142479e);
            V[] vArr = this.valuesArray;
            this.valuesArray = vArr != null ? (V[]) C35360b.m142453e(vArr, iM142479e) : null;
            int[] iArrCopyOf = Arrays.copyOf(this.presenceArray, iM142479e);
            C35645f0.m144275o(iArrCopyOf, "copyOf(...)");
            this.presenceArray = iArrCopyOf;
            int iM142432c = Companion.m142432c(iM142479e);
            if (iM142432c > getHashSize()) {
                rehash(iM142432c);
            }
        }
    }

    private final int findValue(V v11) {
        int i11 = this.length;
        while (true) {
            i11--;
            if (i11 < 0) {
                return -1;
            }
            if (this.presenceArray[i11] >= 0) {
                V[] vArr = this.valuesArray;
                C35645f0.m144273m(vArr);
                if (C35645f0.m144267g(vArr[i11], v11)) {
                    return i11;
                }
            }
        }
    }

    private final int getHashSize() {
        return this.hashArray.length;
    }

    private final int hash(K k11) {
        return ((k11 != null ? k11.hashCode() : 0) * (-1640531527)) >>> this.hashShift;
    }

    private final boolean putRehash(int i11) {
        int iHash = hash(this.keysArray[i11]);
        int i12 = this.maxProbeDistance;
        while (true) {
            int[] iArr = this.hashArray;
            if (iArr[iHash] == 0) {
                iArr[iHash] = i11 + 1;
                this.presenceArray[i11] = iHash;
                return true;
            }
            i12--;
            if (i12 < 0) {
                return false;
            }
            iHash = iHash == 0 ? getHashSize() - 1 : iHash - 1;
        }
    }

    private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final void registerModification() {
        this.modCount++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeEntryAt(int i11) {
        C35360b.m142454f(this.keysArray, i11);
        V[] vArr = this.valuesArray;
        if (vArr != null) {
            C35360b.m142454f(vArr, i11);
        }
        removeHashAt(this.presenceArray[i11]);
        this.presenceArray[i11] = -1;
        this.size = size() - 1;
        registerModification();
    }

    private final void removeHashAt(int i11) {
        int iM168251B = C41577u.m168251B(this.maxProbeDistance * 2, getHashSize() / 2);
        int i12 = 0;
        int i13 = i11;
        do {
            i11 = i11 == 0 ? getHashSize() - 1 : i11 - 1;
            i12++;
            if (i12 > this.maxProbeDistance) {
                this.hashArray[i13] = 0;
                return;
            }
            int[] iArr = this.hashArray;
            int i14 = iArr[i11];
            if (i14 == 0) {
                iArr[i13] = 0;
                return;
            }
            if (i14 < 0) {
                iArr[i13] = -1;
            } else {
                int i15 = i14 - 1;
                if (((hash(this.keysArray[i15]) - i11) & (getHashSize() - 1)) >= i12) {
                    this.hashArray[i13] = i14;
                    this.presenceArray[i15] = i13;
                }
                iM168251B--;
            }
            i13 = i11;
            i12 = 0;
            iM168251B--;
        } while (iM168251B >= 0);
        this.hashArray[i13] = -1;
    }

    private final Object writeReplace() throws NotSerializableException {
        if (this.isReadOnly) {
            return new SerializedMap(this);
        }
        throw new NotSerializableException("The map cannot be serialized while it is being built.");
    }

    public final void checkIsMutable$kotlin_stdlib() {
        if (this.isReadOnly) {
            throw new UnsupportedOperationException();
        }
    }

    public final boolean containsAllEntries$kotlin_stdlib(@NotNull Collection<?> m11) {
        C35645f0.m144276p(m11, "m");
        for (Object obj : m11) {
            if (obj != null) {
                try {
                    if (!containsEntry$kotlin_stdlib((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean containsEntry$kotlin_stdlib(@NotNull Map.Entry<? extends K, ? extends V> entry) {
        C35645f0.m144276p(entry, "entry");
        int iFindKey = findKey(entry.getKey());
        if (iFindKey < 0) {
            return false;
        }
        V[] vArr = this.valuesArray;
        C35645f0.m144273m(vArr);
        return C35645f0.m144267g(vArr[iFindKey], entry.getValue());
    }

    @NotNull
    public final C35351b<K, V> entriesIterator$kotlin_stdlib() {
        return new C35351b<>(this);
    }

    @Override // java.util.Map
    public boolean equals(@Nullable Object obj) {
        if (obj != this) {
            return (obj instanceof Map) && contentEquals((Map) obj);
        }
        return true;
    }

    public final int getCapacity$kotlin_stdlib() {
        return this.keysArray.length;
    }

    @NotNull
    public Set<Map.Entry<K, V>> getEntries() {
        C35361c<K, V> c35361c = this.entriesView;
        if (c35361c != null) {
            return c35361c;
        }
        C35361c<K, V> c35361c2 = new C35361c<>(this);
        this.entriesView = c35361c2;
        return c35361c2;
    }

    @NotNull
    public Set<K> getKeys() {
        C35362d<K> c35362d = this.keysView;
        if (c35362d != null) {
            return c35362d;
        }
        C35362d<K> c35362d2 = new C35362d<>(this);
        this.keysView = c35362d2;
        return c35362d2;
    }

    public int getSize() {
        return this.size;
    }

    @NotNull
    public Collection<V> getValues() {
        C35363e<V> c35363e = this.valuesView;
        if (c35363e != null) {
            return c35363e;
        }
        C35363e<V> c35363e2 = new C35363e<>(this);
        this.valuesView = c35363e2;
        return c35363e2;
    }

    public final boolean isReadOnly$kotlin_stdlib() {
        return this.isReadOnly;
    }

    @NotNull
    public final C35354e<K, V> keysIterator$kotlin_stdlib() {
        return new C35354e<>(this);
    }

    @Override // java.util.Map
    public void putAll(@NotNull Map<? extends K, ? extends V> from) {
        C35645f0.m144276p(from, "from");
        checkIsMutable$kotlin_stdlib();
        putAllEntries(from.entrySet());
    }

    public final boolean removeEntry$kotlin_stdlib(@NotNull Map.Entry<? extends K, ? extends V> entry) {
        C35645f0.m144276p(entry, "entry");
        checkIsMutable$kotlin_stdlib();
        int iFindKey = findKey(entry.getKey());
        if (iFindKey < 0) {
            return false;
        }
        V[] vArr = this.valuesArray;
        C35645f0.m144273m(vArr);
        if (!C35645f0.m144267g(vArr[iFindKey], entry.getValue())) {
            return false;
        }
        removeEntryAt(iFindKey);
        return true;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder((size() * 3) + 2);
        sb2.append("{");
        C35351b<K, V> c35351bEntriesIterator$kotlin_stdlib = entriesIterator$kotlin_stdlib();
        int i11 = 0;
        while (c35351bEntriesIterator$kotlin_stdlib.hasNext()) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            c35351bEntriesIterator$kotlin_stdlib.m142436m(sb2);
            i11++;
        }
        sb2.append(C37850f.f139769d);
        String string = sb2.toString();
        C35645f0.m144275o(string, "toString(...)");
        return string;
    }

    @NotNull
    public final C35355f<K, V> valuesIterator$kotlin_stdlib() {
        return new C35355f<>(this);
    }

    private final boolean contentEquals(Map<?, ?> map) {
        if (size() == map.size() && containsAllEntries$kotlin_stdlib(map.entrySet())) {
            return true;
        }
        return false;
    }

    private final void ensureExtraCapacity(int i11) {
        if (shouldCompact(i11)) {
            compact(true);
        } else {
            ensureCapacity(this.length + i11);
        }
    }

    private final int findKey(K k11) {
        int iHash = hash(k11);
        int i11 = this.maxProbeDistance;
        while (true) {
            int i12 = this.hashArray[iHash];
            if (i12 == 0) {
                return -1;
            }
            if (i12 > 0) {
                int i13 = i12 - 1;
                if (C35645f0.m144267g(this.keysArray[i13], k11)) {
                    return i13;
                }
            }
            i11--;
            if (i11 < 0) {
                return -1;
            }
            int i14 = iHash - 1;
            if (iHash == 0) {
                iHash = getHashSize() - 1;
            } else {
                iHash = i14;
            }
        }
    }

    private final boolean putAllEntries(Collection<? extends Map.Entry<? extends K, ? extends V>> collection) {
        boolean z11 = false;
        if (collection.isEmpty()) {
            return false;
        }
        ensureExtraCapacity(collection.size());
        Iterator<? extends Map.Entry<? extends K, ? extends V>> it = collection.iterator();
        while (it.hasNext()) {
            if (putEntry(it.next())) {
                z11 = true;
            }
        }
        return z11;
    }

    private final boolean putEntry(Map.Entry<? extends K, ? extends V> entry) {
        int iAddKey$kotlin_stdlib = addKey$kotlin_stdlib(entry.getKey());
        V[] vArrAllocateValuesArray = allocateValuesArray();
        if (iAddKey$kotlin_stdlib >= 0) {
            vArrAllocateValuesArray[iAddKey$kotlin_stdlib] = entry.getValue();
            return true;
        }
        int i11 = (-iAddKey$kotlin_stdlib) - 1;
        if (!C35645f0.m144267g(entry.getValue(), vArrAllocateValuesArray[i11])) {
            vArrAllocateValuesArray[i11] = entry.getValue();
            return true;
        }
        return false;
    }

    private final void rehash(int i11) {
        registerModification();
        int i12 = 0;
        if (this.length > size()) {
            compact(false);
        }
        this.hashArray = new int[i11];
        this.hashShift = Companion.m142433d(i11);
        while (i12 < this.length) {
            int i13 = i12 + 1;
            if (putRehash(i12)) {
                i12 = i13;
            } else {
                throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
            }
        }
    }

    private final boolean shouldCompact(int i11) {
        int capacity$kotlin_stdlib = getCapacity$kotlin_stdlib();
        int i12 = this.length;
        int i13 = capacity$kotlin_stdlib - i12;
        int size = i12 - size();
        if (i13 < i11 && i13 + size >= i11 && size >= getCapacity$kotlin_stdlib() / 4) {
            return true;
        }
        return false;
    }

    public final int addKey$kotlin_stdlib(K k11) {
        checkIsMutable$kotlin_stdlib();
        while (true) {
            int iHash = hash(k11);
            int iM168251B = C41577u.m168251B(this.maxProbeDistance * 2, getHashSize() / 2);
            int i11 = 0;
            while (true) {
                int i12 = this.hashArray[iHash];
                if (i12 <= 0) {
                    if (this.length >= getCapacity$kotlin_stdlib()) {
                        ensureExtraCapacity(1);
                    } else {
                        int i13 = this.length;
                        int i14 = i13 + 1;
                        this.length = i14;
                        this.keysArray[i13] = k11;
                        this.presenceArray[i13] = iHash;
                        this.hashArray[iHash] = i14;
                        this.size = size() + 1;
                        registerModification();
                        if (i11 > this.maxProbeDistance) {
                            this.maxProbeDistance = i11;
                        }
                        return i13;
                    }
                } else {
                    if (C35645f0.m144267g(this.keysArray[i12 - 1], k11)) {
                        return -i12;
                    }
                    i11++;
                    if (i11 > iM168251B) {
                        rehash(getHashSize() * 2);
                        break;
                    }
                    int i15 = iHash - 1;
                    if (iHash == 0) {
                        iHash = getHashSize() - 1;
                    } else {
                        iHash = i15;
                    }
                }
            }
        }
    }

    @NotNull
    public final Map<K, V> build() {
        checkIsMutable$kotlin_stdlib();
        this.isReadOnly = true;
        if (size() > 0) {
            return this;
        }
        MapBuilder mapBuilder = Empty;
        C35645f0.m144274n(mapBuilder, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return mapBuilder;
    }

    @Override // java.util.Map
    public void clear() {
        checkIsMutable$kotlin_stdlib();
        int i11 = this.length - 1;
        if (i11 >= 0) {
            int i12 = 0;
            while (true) {
                int[] iArr = this.presenceArray;
                int i13 = iArr[i12];
                if (i13 >= 0) {
                    this.hashArray[i13] = 0;
                    iArr[i12] = -1;
                }
                if (i12 == i11) {
                    break;
                } else {
                    i12++;
                }
            }
        }
        C35360b.m142455g(this.keysArray, 0, this.length);
        V[] vArr = this.valuesArray;
        if (vArr != null) {
            C35360b.m142455g(vArr, 0, this.length);
        }
        this.size = 0;
        this.length = 0;
        registerModification();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        if (findKey(obj) >= 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        if (findValue(obj) >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
        return getEntries();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    @Nullable
    public V get(Object obj) {
        int iFindKey = findKey(obj);
        if (iFindKey < 0) {
            return null;
        }
        V[] vArr = this.valuesArray;
        C35645f0.m144273m(vArr);
        return vArr[iFindKey];
    }

    @Override // java.util.Map
    public int hashCode() {
        C35351b<K, V> c35351bEntriesIterator$kotlin_stdlib = entriesIterator$kotlin_stdlib();
        int iM142437n = 0;
        while (c35351bEntriesIterator$kotlin_stdlib.hasNext()) {
            iM142437n += c35351bEntriesIterator$kotlin_stdlib.m142437n();
        }
        return iM142437n;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        if (size() == 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<K> keySet() {
        return getKeys();
    }

    @Override // java.util.Map
    @Nullable
    public V put(K k11, V v11) {
        checkIsMutable$kotlin_stdlib();
        int iAddKey$kotlin_stdlib = addKey$kotlin_stdlib(k11);
        V[] vArrAllocateValuesArray = allocateValuesArray();
        if (iAddKey$kotlin_stdlib < 0) {
            int i11 = (-iAddKey$kotlin_stdlib) - 1;
            V v12 = vArrAllocateValuesArray[i11];
            vArrAllocateValuesArray[i11] = v11;
            return v12;
        }
        vArrAllocateValuesArray[iAddKey$kotlin_stdlib] = v11;
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    @Nullable
    public V remove(Object obj) {
        checkIsMutable$kotlin_stdlib();
        int iFindKey = findKey(obj);
        if (iFindKey < 0) {
            return null;
        }
        V[] vArr = this.valuesArray;
        C35645f0.m144273m(vArr);
        V v11 = vArr[iFindKey];
        removeEntryAt(iFindKey);
        return v11;
    }

    public final boolean removeKey$kotlin_stdlib(K k11) {
        checkIsMutable$kotlin_stdlib();
        int iFindKey = findKey(k11);
        if (iFindKey < 0) {
            return false;
        }
        removeEntryAt(iFindKey);
        return true;
    }

    public final boolean removeValue$kotlin_stdlib(V v11) {
        checkIsMutable$kotlin_stdlib();
        int iFindValue = findValue(v11);
        if (iFindValue < 0) {
            return false;
        }
        removeEntryAt(iFindValue);
        return true;
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.Map
    public final /* bridge */ Collection<V> values() {
        return getValues();
    }

    public MapBuilder() {
        this(8);
    }

    public MapBuilder(int i11) {
        this(C35360b.m142452d(i11), null, new int[i11], new int[Companion.m142432c(i11)], 2, 0);
    }
}
