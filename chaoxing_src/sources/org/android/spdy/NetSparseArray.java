package org.android.spdy;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class NetSparseArray<E> implements Cloneable {
    private static final Object DELETED = new Object();
    private boolean mGarbage;
    private int[] mKeys;
    private int mSize;
    private Object[] mValues;

    public NetSparseArray() {
        this(10);
    }

    private static int binarySearch(int[] iArr, int i11, int i12, int i13) {
        int i14 = i12 + i11;
        int i15 = i11 - 1;
        int i16 = i14;
        while (i16 - i15 > 1) {
            int i17 = (i16 + i15) / 2;
            if (iArr[i17] < i13) {
                i15 = i17;
            } else {
                i16 = i17;
            }
        }
        return i16 == i14 ? ~i14 : iArr[i16] == i13 ? i16 : ~i16;
    }

    public E get(int i11) {
        return get(i11, null);
    }

    public void toArray(E[] eArr) {
        for (int i11 = 0; i11 < eArr.length; i11++) {
            eArr[i11] = this.mValues[i11];
        }
    }

    public NetSparseArray(int i11) {
        this.mGarbage = false;
        this.mKeys = new int[i11];
        this.mValues = new Object[i11];
        this.mSize = 0;
    }

    /* renamed from: gc */
    private void m158060gc() {
        int i11 = this.mSize;
        int[] iArr = this.mKeys;
        Object[] objArr = this.mValues;
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            Object obj = objArr[i13];
            if (obj != DELETED) {
                if (i13 != i12) {
                    iArr[i12] = iArr[i13];
                    objArr[i12] = obj;
                    objArr[i13] = null;
                }
                i12++;
            }
        }
        this.mGarbage = false;
        this.mSize = i12;
    }

    public void append(int i11, E e11) {
        int i12 = this.mSize;
        if (i12 != 0 && i11 <= this.mKeys[i12 - 1]) {
            put(i11, e11);
            return;
        }
        if (this.mGarbage && i12 >= this.mKeys.length) {
            m158060gc();
        }
        int i13 = this.mSize;
        int[] iArr = this.mKeys;
        if (i13 >= iArr.length) {
            int i14 = i13 + 1;
            int[] iArr2 = new int[i14];
            Object[] objArr = new Object[i14];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            Object[] objArr2 = this.mValues;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.mKeys = iArr2;
            this.mValues = objArr;
        }
        this.mKeys[i13] = i11;
        this.mValues[i13] = e11;
        this.mSize = i13 + 1;
    }

    public void clear() {
        int i11 = this.mSize;
        Object[] objArr = this.mValues;
        for (int i12 = 0; i12 < i11; i12++) {
            objArr[i12] = null;
        }
        this.mSize = 0;
        this.mGarbage = false;
    }

    public void delete(int i11) {
        int iBinarySearch = binarySearch(this.mKeys, 0, this.mSize, i11);
        if (iBinarySearch >= 0) {
            Object[] objArr = this.mValues;
            Object obj = objArr[iBinarySearch];
            Object obj2 = DELETED;
            if (obj != obj2) {
                objArr[iBinarySearch] = obj2;
                this.mGarbage = true;
            }
        }
    }

    public E get(int i11, E e11) {
        E e12;
        int iBinarySearch = binarySearch(this.mKeys, 0, this.mSize, i11);
        return (iBinarySearch < 0 || (e12 = (E) this.mValues[iBinarySearch]) == DELETED) ? e11 : e12;
    }

    public int indexOfKey(int i11) {
        if (this.mGarbage) {
            m158060gc();
        }
        return binarySearch(this.mKeys, 0, this.mSize, i11);
    }

    public int indexOfValue(E e11) {
        if (this.mGarbage) {
            m158060gc();
        }
        for (int i11 = 0; i11 < this.mSize; i11++) {
            if (this.mValues[i11] == e11) {
                return i11;
            }
        }
        return -1;
    }

    public int keyAt(int i11) {
        if (this.mGarbage) {
            m158060gc();
        }
        return this.mKeys[i11];
    }

    public void put(int i11, E e11) {
        int iBinarySearch = binarySearch(this.mKeys, 0, this.mSize, i11);
        if (iBinarySearch >= 0) {
            this.mValues[iBinarySearch] = e11;
            return;
        }
        int i12 = ~iBinarySearch;
        int i13 = this.mSize;
        if (i12 < i13) {
            Object[] objArr = this.mValues;
            if (objArr[i12] == DELETED) {
                this.mKeys[i12] = i11;
                objArr[i12] = e11;
                return;
            }
        }
        if (this.mGarbage && i13 >= this.mKeys.length) {
            m158060gc();
            i12 = ~binarySearch(this.mKeys, 0, this.mSize, i11);
        }
        int i14 = this.mSize;
        int[] iArr = this.mKeys;
        if (i14 >= iArr.length) {
            int i15 = i14 + 20;
            int[] iArr2 = new int[i15];
            Object[] objArr2 = new Object[i15];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            Object[] objArr3 = this.mValues;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.mKeys = iArr2;
            this.mValues = objArr2;
        }
        int i16 = this.mSize;
        if (i16 - i12 != 0) {
            int[] iArr3 = this.mKeys;
            int i17 = i12 + 1;
            System.arraycopy(iArr3, i12, iArr3, i17, i16 - i12);
            Object[] objArr4 = this.mValues;
            System.arraycopy(objArr4, i12, objArr4, i17, this.mSize - i12);
        }
        this.mKeys[i12] = i11;
        this.mValues[i12] = e11;
        this.mSize++;
    }

    public void removeAt(int i11) {
        Object[] objArr = this.mValues;
        Object obj = objArr[i11];
        Object obj2 = DELETED;
        if (obj != obj2) {
            objArr[i11] = obj2;
            this.mGarbage = true;
        }
    }

    public void setValueAt(int i11, E e11) {
        if (this.mGarbage) {
            m158060gc();
        }
        this.mValues[i11] = e11;
    }

    public int size() {
        if (this.mGarbage) {
            m158060gc();
        }
        return this.mSize;
    }

    public E valueAt(int i11) {
        if (this.mGarbage) {
            m158060gc();
        }
        return (E) this.mValues[i11];
    }

    public void remove(int i11) {
        delete(i11);
    }
}
