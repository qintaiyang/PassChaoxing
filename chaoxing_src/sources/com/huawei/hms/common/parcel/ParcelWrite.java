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
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ParcelWrite {

    /* renamed from: b */
    public static final int f102859b = 65262;

    /* renamed from: a */
    public Parcel f102860a;

    /* renamed from: a */
    private int m109730a(int i11) {
        this.f102860a.writeInt(i11 | SupportMenu.CATEGORY_MASK);
        this.f102860a.writeInt(0);
        return this.f102860a.dataPosition();
    }

    public void writeBigDecimalArray(int i11, BigDecimal[] bigDecimalArr, boolean z11) {
        if (bigDecimalArr == null) {
            if (z11) {
                m109731a(i11, 0);
                return;
            }
            return;
        }
        int iM109730a = m109730a(i11);
        int length = bigDecimalArr.length;
        this.f102860a.writeInt(length);
        for (int i12 = 0; i12 < length; i12++) {
            this.f102860a.writeByteArray(bigDecimalArr[i12].unscaledValue().toByteArray());
            this.f102860a.writeInt(bigDecimalArr[i12].scale());
        }
        m109733b(iM109730a);
    }

    public void writeBigIntegerArray(int i11, BigInteger[] bigIntegerArr, boolean z11) {
        if (bigIntegerArr == null) {
            if (z11) {
                m109731a(i11, 0);
                return;
            }
            return;
        }
        int iM109730a = m109730a(i11);
        this.f102860a.writeInt(bigIntegerArr.length);
        for (BigInteger bigInteger : bigIntegerArr) {
            this.f102860a.writeByteArray(bigInteger.toByteArray());
        }
        m109733b(iM109730a);
    }

    public void writeBoolean(int i11, boolean z11) {
        m109731a(i11, 4);
        this.f102860a.writeInt(z11 ? 1 : 0);
    }

    public void writeBooleanList(int i11, List<Boolean> list, boolean z11) {
        if (list == null) {
            if (z11) {
                m109731a(i11, 0);
                return;
            }
            return;
        }
        int iM109730a = m109730a(i11);
        int size = list.size();
        this.f102860a.writeInt(size);
        for (int i12 = 0; i12 < size; i12++) {
            this.f102860a.writeInt(list.get(i12).booleanValue() ? 1 : 0);
        }
        m109733b(iM109730a);
    }

    public void writeBooleanObject(int i11, Boolean bool) {
        writeBooleanObject(i11, bool, false);
    }

    public void writeByte(int i11, byte b11) {
        m109731a(i11, 4);
        this.f102860a.writeInt(b11);
    }

    public void writeByteArrayArray(int i11, byte[][] bArr, boolean z11) {
        if (bArr == null) {
            if (z11) {
                m109731a(i11, 0);
                return;
            }
            return;
        }
        int iM109730a = m109730a(i11);
        this.f102860a.writeInt(bArr.length);
        for (byte[] bArr2 : bArr) {
            this.f102860a.writeByteArray(bArr2);
        }
        m109733b(iM109730a);
    }

    public void writeByteArraySparseArray(int i11, SparseArray<byte[]> sparseArray, boolean z11) {
        if (sparseArray == null) {
            if (z11) {
                m109731a(i11, 0);
                return;
            }
            return;
        }
        int iM109730a = m109730a(i11);
        int size = sparseArray.size();
        this.f102860a.writeInt(size);
        for (int i12 = 0; i12 < size; i12++) {
            this.f102860a.writeInt(sparseArray.keyAt(i12));
            this.f102860a.writeByteArray(sparseArray.valueAt(i12));
        }
        m109733b(iM109730a);
    }

    public void writeChar(int i11, char c11) {
        m109731a(i11, 4);
        this.f102860a.writeInt(c11);
    }

    public void writeDoubleList(int i11, List<Double> list, boolean z11) {
        if (list == null) {
            if (z11) {
                m109731a(i11, 0);
                return;
            }
            return;
        }
        int iM109730a = m109730a(i11);
        int size = list.size();
        this.f102860a.writeInt(size);
        for (int i12 = 0; i12 < size; i12++) {
            this.f102860a.writeDouble(list.get(i12).doubleValue());
        }
        m109733b(iM109730a);
    }

    public void writeDoubleSparseArray(int i11, SparseArray<Double> sparseArray, boolean z11) {
        if (sparseArray == null) {
            if (z11) {
                m109731a(i11, 0);
                return;
            }
            return;
        }
        int iM109730a = m109730a(i11);
        int size = sparseArray.size();
        this.f102860a.writeInt(size);
        for (int i12 = 0; i12 < size; i12++) {
            this.f102860a.writeInt(sparseArray.keyAt(i12));
            this.f102860a.writeDouble(sparseArray.valueAt(i12).doubleValue());
        }
        m109733b(iM109730a);
    }

    public void writeFloat(int i11, float f11) {
        m109731a(i11, 4);
        this.f102860a.writeFloat(f11);
    }

    public void writeFloatList(int i11, List<Float> list, boolean z11) {
        if (list == null) {
            if (z11) {
                m109731a(i11, 0);
                return;
            }
            return;
        }
        int iM109730a = m109730a(i11);
        int size = list.size();
        this.f102860a.writeInt(size);
        for (int i12 = 0; i12 < size; i12++) {
            this.f102860a.writeFloat(list.get(i12).floatValue());
        }
        m109733b(iM109730a);
    }

    public void writeFloatSparseArray(int i11, SparseArray<Float> sparseArray, boolean z11) {
        if (sparseArray == null) {
            if (z11) {
                m109731a(i11, 0);
                return;
            }
            return;
        }
        int iM109730a = m109730a(i11);
        int size = sparseArray.size();
        this.f102860a.writeInt(size);
        for (int i12 = 0; i12 < size; i12++) {
            this.f102860a.writeInt(sparseArray.keyAt(i12));
            this.f102860a.writeFloat(sparseArray.valueAt(i12).floatValue());
        }
        m109733b(iM109730a);
    }

    public void writeIBinderSparseArray(int i11, SparseArray<IBinder> sparseArray, boolean z11) {
        if (sparseArray == null) {
            if (z11) {
                m109731a(i11, 0);
                return;
            }
            return;
        }
        int iM109730a = m109730a(i11);
        int size = sparseArray.size();
        this.f102860a.writeInt(size);
        for (int i12 = 0; i12 < size; i12++) {
            this.f102860a.writeInt(sparseArray.keyAt(i12));
            this.f102860a.writeStrongBinder(sparseArray.valueAt(i12));
        }
        m109733b(iM109730a);
    }

    public void writeInt(int i11, int i12) {
        m109731a(i11, 4);
        this.f102860a.writeInt(i12);
    }

    public void writeIntegerList(int i11, List<Integer> list, boolean z11) {
        if (list == null) {
            if (z11) {
                m109731a(i11, 0);
                return;
            }
            return;
        }
        int iM109730a = m109730a(i11);
        int size = list.size();
        this.f102860a.writeInt(size);
        for (int i12 = 0; i12 < size; i12++) {
            this.f102860a.writeInt(list.get(i12).intValue());
        }
        m109733b(iM109730a);
    }

    public void writeLongList(int i11, List<Long> list, boolean z11) {
        if (list == null) {
            if (z11) {
                m109731a(i11, 0);
                return;
            }
            return;
        }
        int iM109730a = m109730a(i11);
        int size = list.size();
        this.f102860a.writeInt(size);
        for (int i12 = 0; i12 < size; i12++) {
            this.f102860a.writeLong(list.get(i12).longValue());
        }
        m109733b(iM109730a);
    }

    public void writeParcel(int i11, Parcel parcel, boolean z11) {
        if (parcel == null) {
            if (z11) {
                m109731a(i11, 0);
            }
        } else {
            int iM109730a = m109730a(i11);
            this.f102860a.appendFrom(parcel, 0, parcel.dataSize());
            m109733b(iM109730a);
        }
    }

    public void writeParcelArray(int i11, Parcel[] parcelArr, boolean z11) {
        if (parcelArr == null) {
            if (z11) {
                m109731a(i11, 0);
                return;
            }
            return;
        }
        int iM109730a = m109730a(i11);
        this.f102860a.writeInt(parcelArr.length);
        for (Parcel parcel : parcelArr) {
            if (parcel != null) {
                this.f102860a.writeInt(parcel.dataSize());
                this.f102860a.appendFrom(parcel, 0, parcel.dataSize());
            } else {
                this.f102860a.writeInt(0);
            }
        }
        m109733b(iM109730a);
    }

    public void writeParcelList(int i11, List<Parcel> list, boolean z11) {
        if (list == null) {
            if (z11) {
                m109731a(i11, 0);
                return;
            }
            return;
        }
        int iM109730a = m109730a(i11);
        int size = list.size();
        this.f102860a.writeInt(size);
        for (int i12 = 0; i12 < size; i12++) {
            Parcel parcel = list.get(i12);
            if (parcel != null) {
                this.f102860a.writeInt(parcel.dataSize());
                this.f102860a.appendFrom(parcel, 0, parcel.dataSize());
            } else {
                this.f102860a.writeInt(0);
            }
        }
        m109733b(iM109730a);
    }

    public void writeParcelSparseArray(int i11, SparseArray<Parcel> sparseArray, boolean z11) {
        if (sparseArray == null) {
            if (z11) {
                m109731a(i11, 0);
                return;
            }
            return;
        }
        int iM109730a = m109730a(i11);
        int size = sparseArray.size();
        this.f102860a.writeInt(size);
        for (int i12 = 0; i12 < size; i12++) {
            this.f102860a.writeInt(sparseArray.keyAt(i12));
            Parcel parcelValueAt = sparseArray.valueAt(i12);
            if (parcelValueAt != null) {
                this.f102860a.writeInt(parcelValueAt.dataSize());
                this.f102860a.appendFrom(parcelValueAt, 0, parcelValueAt.dataSize());
            } else {
                this.f102860a.writeInt(0);
            }
        }
        m109733b(iM109730a);
    }

    public void writeShort(int i11, short s11) {
        m109731a(i11, 4);
        this.f102860a.writeInt(s11);
    }

    public void writeSparseIntArray(int i11, SparseIntArray sparseIntArray, boolean z11) {
        if (sparseIntArray == null) {
            if (z11) {
                m109731a(i11, 0);
                return;
            }
            return;
        }
        int iM109730a = m109730a(i11);
        int size = sparseIntArray.size();
        this.f102860a.writeInt(size);
        for (int i12 = 0; i12 < size; i12++) {
            this.f102860a.writeInt(sparseIntArray.keyAt(i12));
            this.f102860a.writeInt(sparseIntArray.valueAt(i12));
        }
        m109733b(iM109730a);
    }

    public void writeSparseLongArray(int i11, SparseLongArray sparseLongArray, boolean z11) {
        if (sparseLongArray == null) {
            if (z11) {
                m109731a(i11, 0);
                return;
            }
            return;
        }
        int iM109730a = m109730a(i11);
        int size = sparseLongArray.size();
        this.f102860a.writeInt(size);
        for (int i12 = 0; i12 < size; i12++) {
            this.f102860a.writeInt(sparseLongArray.keyAt(i12));
            this.f102860a.writeLong(sparseLongArray.valueAt(i12));
        }
        m109733b(iM109730a);
    }

    public void writeStringSparseArray(int i11, SparseArray<String> sparseArray, boolean z11) {
        if (sparseArray == null) {
            if (z11) {
                m109731a(i11, 0);
                return;
            }
            return;
        }
        int iM109730a = m109730a(i11);
        int size = sparseArray.size();
        this.f102860a.writeInt(size);
        for (int i12 = 0; i12 < size; i12++) {
            this.f102860a.writeInt(sparseArray.keyAt(i12));
            this.f102860a.writeString(sparseArray.valueAt(i12));
        }
        m109733b(iM109730a);
    }

    public <T extends Parcelable> void writeTypedArray(int i11, T[] tArr, int i12, boolean z11) {
        if (tArr == null) {
            if (z11) {
                m109731a(i11, 0);
                return;
            }
            return;
        }
        int iM109730a = m109730a(i11);
        this.f102860a.writeInt(tArr.length);
        for (T t11 : tArr) {
            if (t11 == null) {
                this.f102860a.writeInt(0);
            } else {
                m109732a((ParcelWrite) t11, i12);
            }
        }
        m109733b(iM109730a);
    }

    public <T extends Parcelable> void writeTypedList(int i11, List<T> list, boolean z11) {
        if (list == null) {
            if (z11) {
                m109731a(i11, 0);
                return;
            }
            return;
        }
        int iM109730a = m109730a(i11);
        int size = list.size();
        this.f102860a.writeInt(size);
        for (int i12 = 0; i12 < size; i12++) {
            T t11 = list.get(i12);
            if (t11 == null) {
                this.f102860a.writeInt(0);
            } else {
                m109732a((ParcelWrite) t11, 0);
            }
        }
        m109733b(iM109730a);
    }

    public <T extends Parcelable> void writeTypedSparseArray(int i11, SparseArray<T> sparseArray, boolean z11) {
        if (sparseArray == null) {
            if (z11) {
                m109731a(i11, 0);
                return;
            }
            return;
        }
        int iM109730a = m109730a(i11);
        int size = sparseArray.size();
        this.f102860a.writeInt(size);
        for (int i12 = 0; i12 < size; i12++) {
            this.f102860a.writeInt(sparseArray.keyAt(i12));
            T tValueAt = sparseArray.valueAt(i12);
            if (tValueAt == null) {
                this.f102860a.writeInt(0);
            } else {
                m109732a((ParcelWrite) tValueAt, 0);
            }
        }
        m109733b(iM109730a);
    }

    /* renamed from: a */
    private void m109731a(int i11, int i12) {
        if (i12 < 65535) {
            this.f102860a.writeInt(i11 | (i12 << 16));
        } else {
            this.f102860a.writeInt(i11 | SupportMenu.CATEGORY_MASK);
            this.f102860a.writeInt(i12);
        }
    }

    /* renamed from: b */
    private void m109733b(int i11) {
        int iDataPosition = this.f102860a.dataPosition();
        this.f102860a.setDataPosition(i11 - 4);
        this.f102860a.writeInt(iDataPosition - i11);
        this.f102860a.setDataPosition(iDataPosition);
    }

    public void writeBigDecimal(int i11, BigDecimal bigDecimal, boolean z11) {
        if (bigDecimal == null) {
            if (z11) {
                m109731a(i11, 0);
            }
        } else {
            int iM109730a = m109730a(i11);
            this.f102860a.writeByteArray(bigDecimal.unscaledValue().toByteArray());
            this.f102860a.writeInt(bigDecimal.scale());
            m109733b(iM109730a);
        }
    }

    public void writeBigInteger(int i11, BigInteger bigInteger, boolean z11) {
        if (bigInteger == null) {
            if (z11) {
                m109731a(i11, 0);
            }
        } else {
            int iM109730a = m109730a(i11);
            this.f102860a.writeByteArray(bigInteger.toByteArray());
            m109733b(iM109730a);
        }
    }

    public void writeBooleanArray(int i11, boolean[] zArr, boolean z11) {
        if (zArr == null) {
            if (z11) {
                m109731a(i11, 0);
            }
        } else {
            int iM109730a = m109730a(i11);
            this.f102860a.writeBooleanArray(zArr);
            m109733b(iM109730a);
        }
    }

    public void writeBooleanObject(int i11, Boolean bool, boolean z11) {
        if (bool != null) {
            m109731a(i11, 4);
            this.f102860a.writeInt(bool.booleanValue() ? 1 : 0);
        } else if (z11) {
            m109731a(i11, 0);
        }
    }

    public void writeBundle(int i11, Bundle bundle, boolean z11) {
        if (bundle == null) {
            if (z11) {
                m109731a(i11, 0);
            }
        } else {
            int iM109730a = m109730a(i11);
            this.f102860a.writeBundle(bundle);
            m109733b(iM109730a);
        }
    }

    public void writeByteArray(int i11, byte[] bArr, boolean z11) {
        if (bArr == null) {
            if (z11) {
                m109731a(i11, 0);
            }
        } else {
            int iM109730a = m109730a(i11);
            this.f102860a.writeByteArray(bArr);
            m109733b(iM109730a);
        }
    }

    public void writeCharArray(int i11, char[] cArr, boolean z11) {
        if (cArr == null) {
            if (z11) {
                m109731a(i11, 0);
            }
        } else {
            int iM109730a = m109730a(i11);
            this.f102860a.writeCharArray(cArr);
            m109733b(iM109730a);
        }
    }

    public void writeDouble(int i11, double d11) {
        m109731a(i11, 8);
        this.f102860a.writeDouble(d11);
    }

    public void writeDoubleArray(int i11, double[] dArr, boolean z11) {
        if (dArr == null) {
            if (z11) {
                m109731a(i11, 0);
            }
        } else {
            int iM109730a = m109730a(i11);
            this.f102860a.writeDoubleArray(dArr);
            m109733b(iM109730a);
        }
    }

    public void writeDoubleObject(int i11, Double d11, boolean z11) {
        if (d11 != null) {
            m109731a(i11, 8);
            this.f102860a.writeDouble(d11.doubleValue());
        } else if (z11) {
            m109731a(i11, 0);
        }
    }

    public void writeFloatArray(int i11, float[] fArr, boolean z11) {
        if (fArr == null) {
            if (z11) {
                m109731a(i11, 0);
            }
        } else {
            int iM109730a = m109730a(i11);
            this.f102860a.writeFloatArray(fArr);
            m109733b(iM109730a);
        }
    }

    public void writeFloatObject(int i11, Float f11, boolean z11) {
        if (f11 != null) {
            m109731a(i11, 4);
            this.f102860a.writeFloat(f11.floatValue());
        } else if (z11) {
            m109731a(i11, 0);
        }
    }

    public void writeIBinder(int i11, IBinder iBinder, boolean z11) {
        if (iBinder == null) {
            if (z11) {
                m109731a(i11, 0);
            }
        } else {
            int iM109730a = m109730a(i11);
            this.f102860a.writeStrongBinder(iBinder);
            m109733b(iM109730a);
        }
    }

    public void writeIBinderArray(int i11, IBinder[] iBinderArr, boolean z11) {
        if (iBinderArr == null) {
            if (z11) {
                m109731a(i11, 0);
            }
        } else {
            int iM109730a = m109730a(i11);
            this.f102860a.writeBinderArray(iBinderArr);
            m109733b(iM109730a);
        }
    }

    public void writeIBinderList(int i11, List<IBinder> list, boolean z11) {
        if (list == null) {
            if (z11) {
                m109731a(i11, 0);
            }
        } else {
            int iM109730a = m109730a(i11);
            this.f102860a.writeBinderList(list);
            m109733b(iM109730a);
        }
    }

    public void writeIntArray(int i11, int[] iArr, boolean z11) {
        if (iArr == null) {
            if (z11) {
                m109731a(i11, 0);
            }
        } else {
            int iM109730a = m109730a(i11);
            this.f102860a.writeIntArray(iArr);
            m109733b(iM109730a);
        }
    }

    public void writeIntegerObject(int i11, Integer num, boolean z11) {
        if (num != null) {
            m109731a(i11, 4);
            this.f102860a.writeInt(num.intValue());
        } else if (z11) {
            m109731a(i11, 0);
        }
    }

    public void writeList(int i11, List list, boolean z11) {
        if (list == null) {
            if (z11) {
                m109731a(i11, 0);
            }
        } else {
            int iM109730a = m109730a(i11);
            this.f102860a.writeList(list);
            m109733b(iM109730a);
        }
    }

    public void writeLong(int i11, long j11) {
        m109731a(i11, 8);
        this.f102860a.writeLong(j11);
    }

    public void writeLongArray(int i11, long[] jArr, boolean z11) {
        if (jArr == null) {
            if (z11) {
                m109731a(i11, 0);
            }
        } else {
            int iM109730a = m109730a(i11);
            this.f102860a.writeLongArray(jArr);
            m109733b(iM109730a);
        }
    }

    public void writeLongObject(int i11, Long l11, boolean z11) {
        if (l11 != null) {
            m109731a(i11, 8);
            this.f102860a.writeLong(l11.longValue());
        } else if (z11) {
            m109731a(i11, 0);
        }
    }

    public void writeParcelable(int i11, Parcelable parcelable, int i12, boolean z11) {
        if (parcelable == null) {
            if (z11) {
                m109731a(i11, 0);
            }
        } else {
            int iM109730a = m109730a(i11);
            parcelable.writeToParcel(this.f102860a, i12);
            m109733b(iM109730a);
        }
    }

    public void writeSparseBooleanArray(int i11, SparseBooleanArray sparseBooleanArray, boolean z11) {
        if (sparseBooleanArray == null) {
            if (z11) {
                m109731a(i11, 0);
            }
        } else {
            int iM109730a = m109730a(i11);
            this.f102860a.writeSparseBooleanArray(sparseBooleanArray);
            m109733b(iM109730a);
        }
    }

    public void writeString(int i11, String str, boolean z11) {
        if (str == null) {
            if (z11) {
                m109731a(i11, 0);
            }
        } else {
            int iM109730a = m109730a(i11);
            this.f102860a.writeString(str);
            m109733b(iM109730a);
        }
    }

    public void writeStringArray(int i11, String[] strArr, boolean z11) {
        if (strArr == null) {
            if (z11) {
                m109731a(i11, 0);
            }
        } else {
            int iM109730a = m109730a(i11);
            this.f102860a.writeStringArray(strArr);
            m109733b(iM109730a);
        }
    }

    public void writeStringList(int i11, List<String> list, boolean z11) {
        if (list == null) {
            if (z11) {
                m109731a(i11, 0);
            }
        } else {
            int iM109730a = m109730a(i11);
            this.f102860a.writeStringList(list);
            m109733b(iM109730a);
        }
    }

    public ParcelWrite(Parcel parcel) {
        this.f102860a = parcel;
    }

    /* renamed from: a */
    private <T extends Parcelable> void m109732a(T t11, int i11) {
        int iDataPosition = this.f102860a.dataPosition();
        this.f102860a.writeInt(1);
        int iDataPosition2 = this.f102860a.dataPosition();
        t11.writeToParcel(this.f102860a, i11);
        int iDataPosition3 = this.f102860a.dataPosition();
        this.f102860a.setDataPosition(iDataPosition);
        this.f102860a.writeInt(iDataPosition3 - iDataPosition2);
        this.f102860a.setDataPosition(iDataPosition3);
    }

    public int beginObjectHeader() {
        return m109730a(65262);
    }

    public void finishObjectHeader(int i11) {
        m109733b(i11);
    }
}
