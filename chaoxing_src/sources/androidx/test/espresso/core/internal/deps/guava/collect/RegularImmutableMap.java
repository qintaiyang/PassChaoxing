package androidx.test.espresso.core.internal.deps.guava.collect;

import androidx.test.espresso.core.internal.deps.guava.base.Preconditions;
import androidx.test.espresso.core.internal.deps.guava.collect.ImmutableMap;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final class RegularImmutableMap<K, V> extends ImmutableMap<K, V> {
    static final ImmutableMap EMPTY = new RegularImmutableMap(null, new Object[0], 0);
    private static final long serialVersionUID = 0;
    final transient Object[] alternatingKeysAndValues;
    private final transient Object hashTable;
    private final transient int size;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class EntrySet extends ImmutableSet {
        private final transient Object[] alternatingKeysAndValues;
        private final transient int keyOffset;
        private final transient ImmutableMap map;
        private final transient int size;

        @Override // androidx.test.espresso.core.internal.deps.guava.collect.ImmutableSet, androidx.test.espresso.core.internal.deps.guava.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public UnmodifiableIterator iterator() {
            return asList().iterator();
        }

        @Override // androidx.test.espresso.core.internal.deps.guava.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (value != null && value.equals(this.map.get(key))) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.test.espresso.core.internal.deps.guava.collect.ImmutableSet
        public ImmutableList createAsList() {
            return new ImmutableList() { // from class: androidx.test.espresso.core.internal.deps.guava.collect.RegularImmutableMap.EntrySet.1
                @Override // java.util.List
                public Map.Entry get(int i11) {
                    Preconditions.checkElementIndex(i11, EntrySet.this.size);
                    int i12 = i11 + i11;
                    Object obj = EntrySet.this.alternatingKeysAndValues[EntrySet.this.keyOffset + i12];
                    obj.getClass();
                    Object obj2 = EntrySet.this.alternatingKeysAndValues[i12 + (EntrySet.this.keyOffset ^ 1)];
                    obj2.getClass();
                    return new AbstractMap.SimpleImmutableEntry(obj, obj2);
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
                public int size() {
                    return EntrySet.this.size;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.size;
        }

        public EntrySet(ImmutableMap immutableMap, Object[] objArr, int i11, int i12) {
            this.map = immutableMap;
            this.alternatingKeysAndValues = objArr;
            this.keyOffset = i11;
            this.size = i12;
        }

        @Override // androidx.test.espresso.core.internal.deps.guava.collect.ImmutableCollection
        public int copyIntoArray(Object[] objArr, int i11) {
            return asList().copyIntoArray(objArr, i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class KeySet extends ImmutableSet {
        private final transient ImmutableList list;
        private final transient ImmutableMap map;

        @Override // androidx.test.espresso.core.internal.deps.guava.collect.ImmutableSet, androidx.test.espresso.core.internal.deps.guava.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public UnmodifiableIterator iterator() {
            return asList().iterator();
        }

        @Override // androidx.test.espresso.core.internal.deps.guava.collect.ImmutableSet
        public ImmutableList asList() {
            return this.list;
        }

        @Override // androidx.test.espresso.core.internal.deps.guava.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return this.map.get(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.map.size();
        }

        public KeySet(ImmutableMap immutableMap, ImmutableList immutableList) {
            this.map = immutableMap;
            this.list = immutableList;
        }

        @Override // androidx.test.espresso.core.internal.deps.guava.collect.ImmutableCollection
        public int copyIntoArray(Object[] objArr, int i11) {
            return asList().copyIntoArray(objArr, i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class KeysOrValuesAsList extends ImmutableList {
        private final transient Object[] alternatingKeysAndValues;
        private final transient int offset;
        private final transient int size;

        @Override // java.util.List
        public Object get(int i11) {
            Preconditions.checkElementIndex(i11, this.size);
            Object obj = this.alternatingKeysAndValues[i11 + i11 + this.offset];
            obj.getClass();
            return obj;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.size;
        }

        public KeysOrValuesAsList(Object[] objArr, int i11, int i12) {
            this.alternatingKeysAndValues = objArr;
            this.offset = i11;
            this.size = i12;
        }
    }

    @Override // androidx.test.espresso.core.internal.deps.guava.collect.ImmutableMap, java.util.Map
    public V get(Object obj) {
        V v11 = (V) get(this.hashTable, this.alternatingKeysAndValues, this.size, 0, obj);
        if (v11 == null) {
            return null;
        }
        return v11;
    }

    @Override // androidx.test.espresso.core.internal.deps.guava.collect.ImmutableMap
    public boolean isPartialView() {
        return false;
    }

    public static RegularImmutableMap create(int i11, Object[] objArr, ImmutableMap.Builder builder) {
        if (i11 == 0) {
            return (RegularImmutableMap) EMPTY;
        }
        if (i11 == 1) {
            Object obj = objArr[0];
            obj.getClass();
            Object obj2 = objArr[1];
            obj2.getClass();
            CollectPreconditions.checkEntryNotNull(obj, obj2);
            return new RegularImmutableMap(null, objArr, 1);
        }
        Preconditions.checkPositionIndex(i11, objArr.length >> 1);
        Object objCreateHashTable = createHashTable(objArr, i11, ImmutableSet.chooseTableSize(i11), 0);
        if (objCreateHashTable instanceof Object[]) {
            Object[] objArr2 = (Object[]) objCreateHashTable;
            ImmutableMap.Builder.DuplicateKey duplicateKey = (ImmutableMap.Builder.DuplicateKey) objArr2[2];
            if (builder == null) {
                throw duplicateKey.exception();
            }
            builder.duplicateKey = duplicateKey;
            Object obj3 = objArr2[0];
            int iIntValue = ((Integer) objArr2[1]).intValue();
            objArr = Arrays.copyOf(objArr, iIntValue + iIntValue);
            objCreateHashTable = obj3;
            i11 = iIntValue;
        }
        return new RegularImmutableMap(objCreateHashTable, objArr, i11);
    }

    private static Object createHashTable(Object[] objArr, int i11, int i12, int i13) {
        ImmutableMap.Builder.DuplicateKey duplicateKey = null;
        int i14 = 1;
        if (i11 == 1) {
            Object obj = objArr[i13];
            obj.getClass();
            Object obj2 = objArr[i13 ^ 1];
            obj2.getClass();
            CollectPreconditions.checkEntryNotNull(obj, obj2);
            return null;
        }
        int i15 = i12 - 1;
        if (i12 <= 128) {
            byte[] bArr = new byte[i12];
            Arrays.fill(bArr, (byte) -1);
            int i16 = 0;
            for (int i17 = 0; i17 < i11; i17++) {
                int i18 = i17 + i17 + i13;
                int i19 = i16 + i16 + i13;
                Object obj3 = objArr[i18];
                obj3.getClass();
                Object obj4 = objArr[i18 ^ 1];
                obj4.getClass();
                CollectPreconditions.checkEntryNotNull(obj3, obj4);
                int iSmear = Hashing.smear(obj3.hashCode());
                while (true) {
                    int i21 = iSmear & i15;
                    int i22 = bArr[i21] & 255;
                    if (i22 == 255) {
                        bArr[i21] = (byte) i19;
                        if (i16 < i17) {
                            objArr[i19] = obj3;
                            objArr[i19 ^ 1] = obj4;
                        }
                        i16++;
                    } else {
                        if (obj3.equals(objArr[i22])) {
                            int i23 = i22 ^ 1;
                            Object obj5 = objArr[i23];
                            obj5.getClass();
                            duplicateKey = new ImmutableMap.Builder.DuplicateKey(obj3, obj4, obj5);
                            objArr[i23] = obj4;
                            break;
                        }
                        iSmear = i21 + 1;
                    }
                }
            }
            return i16 == i11 ? bArr : new Object[]{bArr, Integer.valueOf(i16), duplicateKey};
        }
        if (i12 <= 32768) {
            short[] sArr = new short[i12];
            Arrays.fill(sArr, (short) -1);
            int i24 = 0;
            for (int i25 = 0; i25 < i11; i25++) {
                int i26 = i25 + i25 + i13;
                int i27 = i24 + i24 + i13;
                Object obj6 = objArr[i26];
                obj6.getClass();
                Object obj7 = objArr[i26 ^ 1];
                obj7.getClass();
                CollectPreconditions.checkEntryNotNull(obj6, obj7);
                int iSmear2 = Hashing.smear(obj6.hashCode());
                while (true) {
                    int i28 = iSmear2 & i15;
                    char c11 = (char) sArr[i28];
                    if (c11 == 65535) {
                        sArr[i28] = (short) i27;
                        if (i24 < i25) {
                            objArr[i27] = obj6;
                            objArr[i27 ^ 1] = obj7;
                        }
                        i24++;
                    } else {
                        if (obj6.equals(objArr[c11])) {
                            int i29 = c11 ^ 1;
                            Object obj8 = objArr[i29];
                            obj8.getClass();
                            duplicateKey = new ImmutableMap.Builder.DuplicateKey(obj6, obj7, obj8);
                            objArr[i29] = obj7;
                            break;
                        }
                        iSmear2 = i28 + 1;
                    }
                }
            }
            return i24 == i11 ? sArr : new Object[]{sArr, Integer.valueOf(i24), duplicateKey};
        }
        int[] iArr = new int[i12];
        Arrays.fill(iArr, -1);
        int i31 = 0;
        int i32 = 0;
        while (i31 < i11) {
            int i33 = i31 + i31 + i13;
            int i34 = i32 + i32 + i13;
            Object obj9 = objArr[i33];
            obj9.getClass();
            Object obj10 = objArr[i33 ^ i14];
            obj10.getClass();
            CollectPreconditions.checkEntryNotNull(obj9, obj10);
            int iSmear3 = Hashing.smear(obj9.hashCode());
            while (true) {
                int i35 = iSmear3 & i15;
                int i36 = iArr[i35];
                if (i36 == -1) {
                    iArr[i35] = i34;
                    if (i32 < i31) {
                        objArr[i34] = obj9;
                        objArr[i34 ^ 1] = obj10;
                    }
                    i32++;
                } else {
                    if (obj9.equals(objArr[i36])) {
                        int i37 = i36 ^ 1;
                        Object obj11 = objArr[i37];
                        obj11.getClass();
                        duplicateKey = new ImmutableMap.Builder.DuplicateKey(obj9, obj10, obj11);
                        objArr[i37] = obj10;
                        break;
                    }
                    iSmear3 = i35 + 1;
                }
            }
            i31++;
            i14 = 1;
        }
        return i32 == i11 ? iArr : new Object[]{iArr, Integer.valueOf(i32), duplicateKey};
    }

    public static Object get(Object obj, Object[] objArr, int i11, int i12, Object obj2) {
        if (obj2 == null) {
            return null;
        }
        if (i11 == 1) {
            Object obj3 = objArr[i12];
            obj3.getClass();
            if (!obj3.equals(obj2)) {
                return null;
            }
            Object obj4 = objArr[i12 ^ 1];
            obj4.getClass();
            return obj4;
        }
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length - 1;
            int iSmear = Hashing.smear(obj2.hashCode());
            while (true) {
                int i13 = iSmear & length;
                int i14 = bArr[i13] & 255;
                if (i14 == 255) {
                    return null;
                }
                if (obj2.equals(objArr[i14])) {
                    return objArr[i14 ^ 1];
                }
                iSmear = i13 + 1;
            }
        } else if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            int length2 = sArr.length - 1;
            int iSmear2 = Hashing.smear(obj2.hashCode());
            while (true) {
                int i15 = iSmear2 & length2;
                char c11 = (char) sArr[i15];
                if (c11 == 65535) {
                    return null;
                }
                if (obj2.equals(objArr[c11])) {
                    return objArr[c11 ^ 1];
                }
                iSmear2 = i15 + 1;
            }
        } else {
            int[] iArr = (int[]) obj;
            int length3 = iArr.length - 1;
            int iSmear3 = Hashing.smear(obj2.hashCode());
            while (true) {
                int i16 = iSmear3 & length3;
                int i17 = iArr[i16];
                if (i17 == -1) {
                    return null;
                }
                if (obj2.equals(objArr[i17])) {
                    return objArr[i17 ^ 1];
                }
                iSmear3 = i16 + 1;
            }
        }
    }

    @Override // androidx.test.espresso.core.internal.deps.guava.collect.ImmutableMap
    public ImmutableSet createEntrySet() {
        return new EntrySet(this, this.alternatingKeysAndValues, 0, this.size);
    }

    @Override // androidx.test.espresso.core.internal.deps.guava.collect.ImmutableMap
    public ImmutableSet createKeySet() {
        return new KeySet(this, new KeysOrValuesAsList(this.alternatingKeysAndValues, 0, this.size));
    }

    @Override // androidx.test.espresso.core.internal.deps.guava.collect.ImmutableMap
    public ImmutableCollection createValues() {
        return new KeysOrValuesAsList(this.alternatingKeysAndValues, 1, this.size);
    }

    @Override // java.util.Map
    public int size() {
        return this.size;
    }

    private RegularImmutableMap(Object obj, Object[] objArr, int i11) {
        this.hashTable = obj;
        this.alternatingKeysAndValues = objArr;
        this.size = i11;
    }
}
