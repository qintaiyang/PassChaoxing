package com.huawei.hms.common.parcel;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.util.SparseLongArray;
import androidx.core.internal.view.SupportMenu;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ParcelReader {

    /* renamed from: c */
    public static final int f102853c = 0;

    /* renamed from: d */
    public static final int f102854d = 1;

    /* renamed from: e */
    public static final int f102855e = 65262;

    /* renamed from: a */
    public HashMap<Integer, Integer[]> f102856a = new HashMap<>();

    /* renamed from: b */
    public Parcel f102857b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ParseException extends RuntimeException {
        public ParseException(String str, Parcel parcel) {
            super(str);
        }
    }

    /* renamed from: a */
    private int m109725a(int i11) {
        if (i11 < 0) {
            return 0;
        }
        if (i11 > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        return i11;
    }

    /* renamed from: b */
    private int m109728b(int i11) {
        Integer[] numArr = this.f102856a.get(Integer.valueOf(i11));
        if (numArr != null) {
            this.f102857b.setDataPosition(numArr[0].intValue());
            return numArr[1].intValue();
        }
        throw new ParseException("Field is null:" + numArr, this.f102857b);
    }

    /* renamed from: a */
    private void m109726a() {
        int i11 = this.f102857b.readInt();
        int i12 = i11 & 65535;
        int i13 = (i11 & SupportMenu.CATEGORY_MASK) != -65536 ? (i11 >> 16) & 65535 : this.f102857b.readInt();
        if (i12 != 65262) {
            throw new ParseException("Parse header error, not 65262. Got 0x" + Integer.toHexString(i12), this.f102857b);
        }
        int iDataPosition = this.f102857b.dataPosition();
        int i14 = i13 + iDataPosition;
        if (i14 < iDataPosition || i14 > this.f102857b.dataSize()) {
            throw new ParseException("invalid size, start=" + iDataPosition + " end=" + i14, this.f102857b);
        }
        while (this.f102857b.dataPosition() < i14) {
            int i15 = this.f102857b.readInt();
            int i16 = i15 & 65535;
            int i17 = (i15 & SupportMenu.CATEGORY_MASK) != -65536 ? (i15 >> 16) & 65535 : this.f102857b.readInt();
            int iDataPosition2 = this.f102857b.dataPosition();
            this.f102856a.put(Integer.valueOf(i16), new Integer[]{Integer.valueOf(iDataPosition2), Integer.valueOf(i17)});
            this.f102857b.setDataPosition(iDataPosition2 + i17);
        }
        if (this.f102857b.dataPosition() == i14) {
            return;
        }
        throw new ParseException("the dataPosition is not" + i14, this.f102857b);
    }

    /* renamed from: b */
    private int m109729b(int i11, int i12) {
        Integer[] numArr = this.f102856a.get(Integer.valueOf(i11));
        if (numArr != null) {
            this.f102857b.setDataPosition(numArr[0].intValue());
            m109727a(i11, i12);
            return i12;
        }
        throw new ParseException("Field is null:" + numArr, this.f102857b);
    }

    public BigDecimal createBigDecimal(int i11, BigDecimal bigDecimal) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return bigDecimal;
        }
        int iM109728b = m109728b(i11);
        if (iM109728b == 0) {
            return null;
        }
        int iDataPosition = this.f102857b.dataPosition();
        byte[] bArrCreateByteArray = this.f102857b.createByteArray();
        int i12 = this.f102857b.readInt();
        this.f102857b.setDataPosition(iDataPosition + iM109728b);
        return new BigDecimal(new BigInteger(bArrCreateByteArray), i12);
    }

    public BigDecimal[] createBigDecimalArray(int i11, BigDecimal[] bigDecimalArr) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return bigDecimalArr;
        }
        int iM109728b = m109728b(i11);
        if (iM109728b == 0) {
            return null;
        }
        int iDataPosition = this.f102857b.dataPosition();
        int iM109725a = m109725a(this.f102857b.readInt());
        BigDecimal[] bigDecimalArr2 = new BigDecimal[iM109725a];
        for (int i12 = 0; i12 < iM109725a; i12++) {
            byte[] bArrCreateByteArray = this.f102857b.createByteArray();
            bigDecimalArr2[i12] = new BigDecimal(new BigInteger(bArrCreateByteArray), this.f102857b.readInt());
        }
        this.f102857b.setDataPosition(iDataPosition + iM109728b);
        return bigDecimalArr2;
    }

    public BigInteger createBigInteger(int i11, BigInteger bigInteger) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return bigInteger;
        }
        int iM109728b = m109728b(i11);
        if (iM109728b == 0) {
            return null;
        }
        int iDataPosition = this.f102857b.dataPosition();
        byte[] bArrCreateByteArray = this.f102857b.createByteArray();
        this.f102857b.setDataPosition(iDataPosition + iM109728b);
        return new BigInteger(bArrCreateByteArray);
    }

    public BigInteger[] createBigIntegerArray(int i11, BigInteger[] bigIntegerArr) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return bigIntegerArr;
        }
        int iM109728b = m109728b(i11);
        if (iM109728b == 0) {
            return null;
        }
        int iDataPosition = this.f102857b.dataPosition();
        int iM109725a = m109725a(this.f102857b.readInt());
        BigInteger[] bigIntegerArr2 = new BigInteger[iM109725a];
        for (int i12 = 0; i12 < iM109725a; i12++) {
            bigIntegerArr2[i12] = new BigInteger(this.f102857b.createByteArray());
        }
        this.f102857b.setDataPosition(iDataPosition + iM109728b);
        return bigIntegerArr2;
    }

    public boolean[] createBooleanArray(int i11, boolean[] zArr) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return zArr;
        }
        int iM109728b = m109728b(i11);
        if (iM109728b == 0) {
            return null;
        }
        int iDataPosition = this.f102857b.dataPosition();
        boolean[] zArrCreateBooleanArray = this.f102857b.createBooleanArray();
        this.f102857b.setDataPosition(iDataPosition + iM109728b);
        return zArrCreateBooleanArray;
    }

    public ArrayList<Boolean> createBooleanList(int i11, ArrayList<Boolean> arrayList) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return arrayList;
        }
        int iM109728b = m109728b(i11);
        if (iM109728b == 0) {
            return null;
        }
        int iDataPosition = this.f102857b.dataPosition();
        ArrayList<Boolean> arrayList2 = new ArrayList<>();
        int iM109725a = m109725a(this.f102857b.readInt());
        for (int i12 = 0; i12 < iM109725a; i12++) {
            arrayList2.add(Boolean.valueOf(this.f102857b.readInt() != 0));
        }
        this.f102857b.setDataPosition(iDataPosition + iM109728b);
        return arrayList2;
    }

    public byte[] createByteArray(int i11, byte[] bArr) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return bArr;
        }
        int iM109728b = m109728b(i11);
        if (iM109728b == 0) {
            return null;
        }
        int iDataPosition = this.f102857b.dataPosition();
        byte[] bArrCreateByteArray = this.f102857b.createByteArray();
        this.f102857b.setDataPosition(iDataPosition + iM109728b);
        return bArrCreateByteArray;
    }

    public byte[][] createByteArrayArray(int i11, byte[][] bArr) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return bArr;
        }
        int iM109728b = m109728b(i11);
        if (iM109728b == 0) {
            return null;
        }
        int iDataPosition = this.f102857b.dataPosition();
        int iM109725a = m109725a(this.f102857b.readInt());
        byte[][] bArr2 = new byte[iM109725a][];
        for (int i12 = 0; i12 < iM109725a; i12++) {
            bArr2[i12] = this.f102857b.createByteArray();
        }
        this.f102857b.setDataPosition(iDataPosition + iM109728b);
        return bArr2;
    }

    public SparseArray<byte[]> createByteArraySparseArray(int i11, SparseArray<byte[]> sparseArray) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return sparseArray;
        }
        int iM109728b = m109728b(i11);
        if (iM109728b == 0) {
            return null;
        }
        int iDataPosition = this.f102857b.dataPosition();
        int iM109725a = m109725a(this.f102857b.readInt());
        SparseArray<byte[]> sparseArray2 = new SparseArray<>(iM109725a);
        for (int i12 = 0; i12 < iM109725a; i12++) {
            sparseArray2.append(this.f102857b.readInt(), this.f102857b.createByteArray());
        }
        this.f102857b.setDataPosition(iDataPosition + iM109728b);
        return sparseArray2;
    }

    public char[] createCharArray(int i11, char[] cArr) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return cArr;
        }
        int iM109728b = m109728b(i11);
        if (iM109728b == 0) {
            return null;
        }
        int iDataPosition = this.f102857b.dataPosition();
        char[] cArrCreateCharArray = this.f102857b.createCharArray();
        this.f102857b.setDataPosition(iDataPosition + iM109728b);
        return cArrCreateCharArray;
    }

    public double[] createDoubleArray(int i11, double[] dArr) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return dArr;
        }
        int iM109728b = m109728b(i11);
        if (iM109728b == 0) {
            return null;
        }
        int iDataPosition = this.f102857b.dataPosition();
        double[] dArrCreateDoubleArray = this.f102857b.createDoubleArray();
        this.f102857b.setDataPosition(iDataPosition + iM109728b);
        return dArrCreateDoubleArray;
    }

    public ArrayList<Double> createDoubleList(int i11, ArrayList<Double> arrayList) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return arrayList;
        }
        int iM109728b = m109728b(i11);
        if (iM109728b == 0) {
            return null;
        }
        int iDataPosition = this.f102857b.dataPosition();
        ArrayList<Double> arrayList2 = new ArrayList<>();
        int iM109725a = m109725a(this.f102857b.readInt());
        for (int i12 = 0; i12 < iM109725a; i12++) {
            arrayList2.add(Double.valueOf(this.f102857b.readDouble()));
        }
        this.f102857b.setDataPosition(iDataPosition + iM109728b);
        return arrayList2;
    }

    public SparseArray<Double> createDoubleSparseArray(int i11, SparseArray<Double> sparseArray) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return sparseArray;
        }
        int iM109728b = m109728b(i11);
        if (iM109728b == 0) {
            return null;
        }
        int iDataPosition = this.f102857b.dataPosition();
        SparseArray<Double> sparseArray2 = new SparseArray<>();
        int iM109725a = m109725a(this.f102857b.readInt());
        for (int i12 = 0; i12 < iM109725a; i12++) {
            sparseArray2.append(this.f102857b.readInt(), Double.valueOf(this.f102857b.readDouble()));
        }
        this.f102857b.setDataPosition(iDataPosition + iM109728b);
        return sparseArray2;
    }

    public float[] createFloatArray(int i11, float[] fArr) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return fArr;
        }
        int iM109728b = m109728b(i11);
        if (iM109728b == 0) {
            return null;
        }
        int iDataPosition = this.f102857b.dataPosition();
        float[] fArrCreateFloatArray = this.f102857b.createFloatArray();
        this.f102857b.setDataPosition(iDataPosition + iM109728b);
        return fArrCreateFloatArray;
    }

    public ArrayList<Float> createFloatList(int i11, ArrayList<Float> arrayList) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return arrayList;
        }
        int iM109728b = m109728b(i11);
        if (iM109728b == 0) {
            return null;
        }
        int iDataPosition = this.f102857b.dataPosition();
        ArrayList<Float> arrayList2 = new ArrayList<>();
        int iM109725a = m109725a(this.f102857b.readInt());
        for (int i12 = 0; i12 < iM109725a; i12++) {
            arrayList2.add(Float.valueOf(this.f102857b.readFloat()));
        }
        this.f102857b.setDataPosition(iDataPosition + iM109728b);
        return arrayList2;
    }

    public SparseArray<Float> createFloatSparseArray(int i11, SparseArray<Float> sparseArray) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return sparseArray;
        }
        int iM109728b = m109728b(i11);
        if (iM109728b == 0) {
            return null;
        }
        int iDataPosition = this.f102857b.dataPosition();
        SparseArray<Float> sparseArray2 = new SparseArray<>();
        int iM109725a = m109725a(this.f102857b.readInt());
        for (int i12 = 0; i12 < iM109725a; i12++) {
            sparseArray2.append(this.f102857b.readInt(), Float.valueOf(this.f102857b.readFloat()));
        }
        this.f102857b.setDataPosition(iDataPosition + iM109728b);
        return sparseArray2;
    }

    public IBinder[] createIBinderArray(int i11, IBinder[] iBinderArr) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return iBinderArr;
        }
        int iM109728b = m109728b(i11);
        if (iM109728b == 0) {
            return null;
        }
        int iDataPosition = this.f102857b.dataPosition();
        IBinder[] iBinderArrCreateBinderArray = this.f102857b.createBinderArray();
        this.f102857b.setDataPosition(iDataPosition + iM109728b);
        return iBinderArrCreateBinderArray;
    }

    public ArrayList<IBinder> createIBinderList(int i11, ArrayList<IBinder> arrayList) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return arrayList;
        }
        int iM109728b = m109728b(i11);
        if (iM109728b == 0) {
            return null;
        }
        int iDataPosition = this.f102857b.dataPosition();
        ArrayList<IBinder> arrayListCreateBinderArrayList = this.f102857b.createBinderArrayList();
        this.f102857b.setDataPosition(iDataPosition + iM109728b);
        return arrayListCreateBinderArrayList;
    }

    public SparseArray<IBinder> createIBinderSparseArray(int i11, SparseArray<IBinder> sparseArray) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return sparseArray;
        }
        int iM109728b = m109728b(i11);
        if (iM109728b == 0) {
            return null;
        }
        int iDataPosition = this.f102857b.dataPosition();
        int iM109725a = m109725a(this.f102857b.readInt());
        SparseArray<IBinder> sparseArray2 = new SparseArray<>(iM109725a);
        for (int i12 = 0; i12 < iM109725a; i12++) {
            sparseArray2.append(this.f102857b.readInt(), this.f102857b.readStrongBinder());
        }
        this.f102857b.setDataPosition(iDataPosition + iM109728b);
        return sparseArray2;
    }

    public int[] createIntArray(int i11, int[] iArr) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return iArr;
        }
        int iM109728b = m109728b(i11);
        if (iM109728b == 0) {
            return null;
        }
        int iDataPosition = this.f102857b.dataPosition();
        int[] iArrCreateIntArray = this.f102857b.createIntArray();
        this.f102857b.setDataPosition(iDataPosition + iM109728b);
        return iArrCreateIntArray;
    }

    public ArrayList<Integer> createIntegerList(int i11, ArrayList<Integer> arrayList) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return arrayList;
        }
        int iM109728b = m109728b(i11);
        if (iM109728b == 0) {
            return null;
        }
        int iDataPosition = this.f102857b.dataPosition();
        ArrayList<Integer> arrayList2 = new ArrayList<>();
        int iM109725a = m109725a(this.f102857b.readInt());
        for (int i12 = 0; i12 < iM109725a; i12++) {
            arrayList2.add(Integer.valueOf(this.f102857b.readInt()));
        }
        this.f102857b.setDataPosition(iDataPosition + iM109728b);
        return arrayList2;
    }

    public long[] createLongArray(int i11, long[] jArr) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return jArr;
        }
        int iM109728b = m109728b(i11);
        if (iM109728b == 0) {
            return null;
        }
        int iDataPosition = this.f102857b.dataPosition();
        long[] jArrCreateLongArray = this.f102857b.createLongArray();
        this.f102857b.setDataPosition(iDataPosition + iM109728b);
        return jArrCreateLongArray;
    }

    public ArrayList<Long> createLongList(int i11, ArrayList<Long> arrayList) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return arrayList;
        }
        int iM109728b = m109728b(i11);
        if (iM109728b == 0) {
            return null;
        }
        int iDataPosition = this.f102857b.dataPosition();
        ArrayList<Long> arrayList2 = new ArrayList<>();
        int iM109725a = m109725a(this.f102857b.readInt());
        for (int i12 = 0; i12 < iM109725a; i12++) {
            arrayList2.add(Long.valueOf(this.f102857b.readLong()));
        }
        this.f102857b.setDataPosition(iDataPosition + iM109728b);
        return arrayList2;
    }

    public Parcel createParcel(int i11, Parcel parcel) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return parcel;
        }
        int iM109728b = m109728b(i11);
        if (iM109728b == 0) {
            return null;
        }
        int iDataPosition = this.f102857b.dataPosition();
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.appendFrom(this.f102857b, iDataPosition, iM109728b);
        this.f102857b.setDataPosition(iDataPosition + iM109728b);
        return parcelObtain;
    }

    public Parcel[] createParcelArray(int i11, Parcel[] parcelArr) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return parcelArr;
        }
        int iM109728b = m109728b(i11);
        if (iM109728b == 0) {
            return null;
        }
        int iDataPosition = this.f102857b.dataPosition();
        int iM109725a = m109725a(this.f102857b.readInt());
        Parcel[] parcelArr2 = new Parcel[iM109725a];
        for (int i12 = 0; i12 < iM109725a; i12++) {
            int i13 = this.f102857b.readInt();
            if (i13 != 0) {
                int iDataPosition2 = this.f102857b.dataPosition();
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.appendFrom(this.f102857b, iDataPosition2, i13);
                parcelArr2[i12] = parcelObtain;
                this.f102857b.setDataPosition(iDataPosition2 + i13);
            } else {
                parcelArr2[i12] = null;
            }
        }
        this.f102857b.setDataPosition(iDataPosition + iM109728b);
        return parcelArr2;
    }

    public ArrayList<Parcel> createParcelList(int i11, ArrayList<Parcel> arrayList) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return arrayList;
        }
        int iM109728b = m109728b(i11);
        if (iM109728b == 0) {
            return null;
        }
        int iDataPosition = this.f102857b.dataPosition();
        int iM109725a = m109725a(this.f102857b.readInt());
        ArrayList<Parcel> arrayList2 = new ArrayList<>();
        for (int i12 = 0; i12 < iM109725a; i12++) {
            int i13 = this.f102857b.readInt();
            if (i13 != 0) {
                int iDataPosition2 = this.f102857b.dataPosition();
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.appendFrom(this.f102857b, iDataPosition2, i13);
                arrayList2.add(parcelObtain);
                this.f102857b.setDataPosition(iDataPosition2 + i13);
            } else {
                arrayList2.add(null);
            }
        }
        this.f102857b.setDataPosition(iDataPosition + iM109728b);
        return arrayList2;
    }

    public SparseArray<Parcel> createParcelSparseArray(int i11, SparseArray<Parcel> sparseArray) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return sparseArray;
        }
        int iM109728b = m109728b(i11);
        if (iM109728b == 0) {
            return null;
        }
        int iDataPosition = this.f102857b.dataPosition();
        int iM109725a = m109725a(this.f102857b.readInt());
        SparseArray<Parcel> sparseArray2 = new SparseArray<>();
        for (int i12 = 0; i12 < iM109725a; i12++) {
            int i13 = this.f102857b.readInt();
            int i14 = this.f102857b.readInt();
            if (i14 != 0) {
                int iDataPosition2 = this.f102857b.dataPosition();
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.appendFrom(this.f102857b, iDataPosition2, i14);
                sparseArray2.append(i13, parcelObtain);
                this.f102857b.setDataPosition(iDataPosition2 + i14);
            } else {
                sparseArray2.append(i13, null);
            }
        }
        this.f102857b.setDataPosition(iDataPosition + iM109728b);
        return sparseArray2;
    }

    public SparseBooleanArray createSparseBooleanArray(int i11, SparseBooleanArray sparseBooleanArray) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return sparseBooleanArray;
        }
        int iM109728b = m109728b(i11);
        if (iM109728b == 0) {
            return null;
        }
        int iDataPosition = this.f102857b.dataPosition();
        SparseBooleanArray sparseBooleanArray2 = this.f102857b.readSparseBooleanArray();
        this.f102857b.setDataPosition(iDataPosition + iM109728b);
        return sparseBooleanArray2;
    }

    public SparseIntArray createSparseIntArray(int i11, SparseIntArray sparseIntArray) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return sparseIntArray;
        }
        int iM109728b = m109728b(i11);
        if (iM109728b == 0) {
            return null;
        }
        int iDataPosition = this.f102857b.dataPosition();
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        int iM109725a = m109725a(this.f102857b.readInt());
        for (int i12 = 0; i12 < iM109725a; i12++) {
            sparseIntArray2.append(this.f102857b.readInt(), this.f102857b.readInt());
        }
        this.f102857b.setDataPosition(iDataPosition + iM109728b);
        return sparseIntArray2;
    }

    public SparseLongArray createSparseLongArray(int i11, SparseLongArray sparseLongArray) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return sparseLongArray;
        }
        int iM109728b = m109728b(i11);
        if (iM109728b == 0) {
            return null;
        }
        int iDataPosition = this.f102857b.dataPosition();
        SparseLongArray sparseLongArray2 = new SparseLongArray();
        int iM109725a = m109725a(this.f102857b.readInt());
        for (int i12 = 0; i12 < iM109725a; i12++) {
            sparseLongArray2.append(this.f102857b.readInt(), this.f102857b.readLong());
        }
        this.f102857b.setDataPosition(iDataPosition + iM109728b);
        return sparseLongArray2;
    }

    public String createString(int i11, String str) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return str;
        }
        int iM109728b = m109728b(i11);
        if (iM109728b == 0) {
            return null;
        }
        int iDataPosition = this.f102857b.dataPosition();
        String string = this.f102857b.readString();
        this.f102857b.setDataPosition(iDataPosition + iM109728b);
        return string;
    }

    public String[] createStringArray(int i11, String[] strArr) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return strArr;
        }
        int iM109728b = m109728b(i11);
        if (iM109728b == 0) {
            return null;
        }
        int iDataPosition = this.f102857b.dataPosition();
        String[] strArrCreateStringArray = this.f102857b.createStringArray();
        this.f102857b.setDataPosition(iDataPosition + iM109728b);
        return strArrCreateStringArray;
    }

    public ArrayList<String> createStringList(int i11, ArrayList<String> arrayList) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return arrayList;
        }
        int iM109728b = m109728b(i11);
        if (iM109728b == 0) {
            return null;
        }
        int iDataPosition = this.f102857b.dataPosition();
        ArrayList<String> arrayListCreateStringArrayList = this.f102857b.createStringArrayList();
        this.f102857b.setDataPosition(iDataPosition + iM109728b);
        return arrayListCreateStringArrayList;
    }

    public SparseArray<String> createStringSparseArray(int i11, SparseArray<String> sparseArray) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return sparseArray;
        }
        int iM109728b = m109728b(i11);
        if (iM109728b == 0) {
            return null;
        }
        int iDataPosition = this.f102857b.dataPosition();
        SparseArray<String> sparseArray2 = new SparseArray<>();
        int iM109725a = m109725a(this.f102857b.readInt());
        for (int i12 = 0; i12 < iM109725a; i12++) {
            sparseArray2.append(this.f102857b.readInt(), this.f102857b.readString());
        }
        this.f102857b.setDataPosition(iDataPosition + iM109728b);
        return sparseArray2;
    }

    public <T> T[] createTypedArray(int i11, Parcelable.Creator<T> creator, T[] tArr) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return tArr;
        }
        int iM109728b = m109728b(i11);
        if (iM109728b == 0) {
            return null;
        }
        int iDataPosition = this.f102857b.dataPosition();
        T[] tArr2 = (T[]) this.f102857b.createTypedArray(creator);
        this.f102857b.setDataPosition(iDataPosition + iM109728b);
        return tArr2;
    }

    public <T> ArrayList<T> createTypedList(int i11, Parcelable.Creator<T> creator, ArrayList<T> arrayList) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return arrayList;
        }
        int iM109728b = m109728b(i11);
        if (iM109728b == 0) {
            return null;
        }
        int iDataPosition = this.f102857b.dataPosition();
        ArrayList<T> arrayListCreateTypedArrayList = this.f102857b.createTypedArrayList(creator);
        this.f102857b.setDataPosition(iDataPosition + iM109728b);
        return arrayListCreateTypedArrayList;
    }

    public <T> SparseArray<T> createTypedSparseArray(int i11, Parcelable.Creator<T> creator, SparseArray<T> sparseArray) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return sparseArray;
        }
        int iM109728b = m109728b(i11);
        if (iM109728b == 0) {
            return null;
        }
        int iDataPosition = this.f102857b.dataPosition();
        int iM109725a = m109725a(this.f102857b.readInt());
        SparseArray<T> sparseArray2 = new SparseArray<>();
        for (int i12 = 0; i12 < iM109725a; i12++) {
            sparseArray2.append(this.f102857b.readInt(), this.f102857b.readInt() != 0 ? creator.createFromParcel(this.f102857b) : null);
        }
        this.f102857b.setDataPosition(iDataPosition + iM109728b);
        return sparseArray2;
    }

    public boolean readBoolean(int i11, boolean z11) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return z11;
        }
        m109729b(i11, 4);
        return this.f102857b.readInt() != 0;
    }

    public Boolean readBooleanObject(int i11, Boolean bool) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return bool;
        }
        if (m109728b(i11) == 0) {
            return null;
        }
        m109727a(i11, 4);
        int i12 = this.f102857b.readInt();
        if (i12 == 0) {
            return Boolean.FALSE;
        }
        if (i12 != 1) {
            return null;
        }
        return Boolean.TRUE;
    }

    public Bundle readBundle(int i11, Bundle bundle) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return bundle;
        }
        int iM109728b = m109728b(i11);
        if (iM109728b == 0) {
            return null;
        }
        int iDataPosition = this.f102857b.dataPosition();
        Bundle bundle2 = this.f102857b.readBundle();
        this.f102857b.setDataPosition(iDataPosition + iM109728b);
        return bundle2;
    }

    public byte readByte(int i11, byte b11) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return b11;
        }
        m109729b(i11, 4);
        return (byte) this.f102857b.readInt();
    }

    public char readChar(int i11, char c11) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return c11;
        }
        m109729b(i11, 4);
        return (char) this.f102857b.readInt();
    }

    public double readDouble(int i11, double d11) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return d11;
        }
        m109729b(i11, 8);
        return this.f102857b.readDouble();
    }

    public Double readDoubleObject(int i11, Double d11) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return d11;
        }
        int iM109728b = m109728b(i11);
        if (iM109728b == 0) {
            return null;
        }
        m109727a(iM109728b, 8);
        return Double.valueOf(this.f102857b.readDouble());
    }

    public float readFloat(int i11, float f11) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return f11;
        }
        m109729b(i11, 4);
        return this.f102857b.readFloat();
    }

    public Float readFloatObject(int i11, Float f11) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return f11;
        }
        if (m109728b(i11) == 0) {
            return null;
        }
        m109727a(i11, 4);
        return Float.valueOf(this.f102857b.readFloat());
    }

    public IBinder readIBinder(int i11, IBinder iBinder) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return iBinder;
        }
        int iM109728b = m109728b(i11);
        if (iM109728b == 0) {
            return null;
        }
        int iDataPosition = this.f102857b.dataPosition();
        IBinder strongBinder = this.f102857b.readStrongBinder();
        this.f102857b.setDataPosition(iDataPosition + iM109728b);
        return strongBinder;
    }

    public int readInt(int i11, int i12) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return i12;
        }
        m109729b(i11, 4);
        return this.f102857b.readInt();
    }

    public Integer readIntegerObject(int i11, Integer num) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return num;
        }
        int iM109728b = m109728b(i11);
        if (iM109728b == 0) {
            return null;
        }
        m109727a(iM109728b, 4);
        return Integer.valueOf(this.f102857b.readInt());
    }

    public void readList(int i11, List list, ClassLoader classLoader) {
        if (this.f102856a.containsKey(Integer.valueOf(i11))) {
            int iM109728b = m109728b(i11);
            int iDataPosition = this.f102857b.dataPosition();
            if (iM109728b != 0) {
                this.f102857b.readList(list, classLoader);
                this.f102857b.setDataPosition(iDataPosition + iM109728b);
            }
        }
    }

    public long readLong(int i11, long j11) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return j11;
        }
        m109729b(i11, 8);
        return this.f102857b.readLong();
    }

    public Long readLongObject(int i11, Long l11) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return l11;
        }
        int iM109728b = m109728b(i11);
        if (iM109728b == 0) {
            return null;
        }
        m109727a(iM109728b, 8);
        return Long.valueOf(this.f102857b.readLong());
    }

    public <T extends Parcelable> T readParcelable(int i11, Parcelable.Creator<T> creator, T t11) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return t11;
        }
        int iM109728b = m109728b(i11);
        if (iM109728b == 0) {
            return null;
        }
        int iDataPosition = this.f102857b.dataPosition();
        T tCreateFromParcel = creator.createFromParcel(this.f102857b);
        this.f102857b.setDataPosition(iDataPosition + iM109728b);
        return tCreateFromParcel;
    }

    public short readShort(int i11, short s11) {
        if (!this.f102856a.containsKey(Integer.valueOf(i11))) {
            return s11;
        }
        m109729b(i11, 4);
        return (short) this.f102857b.readInt();
    }

    public ParcelReader(Parcel parcel) {
        this.f102857b = parcel;
        m109726a();
    }

    /* renamed from: a */
    private void m109727a(int i11, int i12) {
        Integer[] numArr = this.f102856a.get(Integer.valueOf(i11));
        if (numArr == null) {
            throw new ParseException("Field is null:" + numArr, this.f102857b);
        }
        int iIntValue = numArr[1].intValue();
        if (iIntValue == i12) {
            return;
        }
        throw new ParseException("the field size is not " + i12 + " got " + iIntValue + " (0x" + Integer.toHexString(iIntValue) + ")", this.f102857b);
    }
}
