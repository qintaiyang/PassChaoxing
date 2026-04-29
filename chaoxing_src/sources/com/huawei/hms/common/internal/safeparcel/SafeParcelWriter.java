package com.huawei.hms.common.internal.safeparcel;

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
public class SafeParcelWriter {
    /* renamed from: a */
    private static void m109722a(Parcel parcel, int i11, int i12) {
        if (parcel == null) {
            return;
        }
        if (i12 < 65535) {
            parcel.writeInt(i11 | (i12 << 16));
        } else {
            parcel.writeInt(i11 | SupportMenu.CATEGORY_MASK);
            parcel.writeInt(i12);
        }
    }

    /* renamed from: b */
    private static void m109724b(Parcel parcel, int i11) {
        if (parcel == null) {
            return;
        }
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i11 - 4);
        parcel.writeInt(iDataPosition - i11);
        parcel.setDataPosition(iDataPosition);
    }

    public static int beginObjectHeader(Parcel parcel) {
        return m109721a(parcel, 20293);
    }

    public static void writeBigDecimal(Parcel parcel, int i11, BigDecimal bigDecimal, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (bigDecimal == null) {
            if (z11) {
                m109722a(parcel, i11, 0);
            }
        } else {
            int iM109721a = m109721a(parcel, i11);
            parcel.writeByteArray(bigDecimal.unscaledValue().toByteArray());
            parcel.writeInt(bigDecimal.scale());
            m109724b(parcel, iM109721a);
        }
    }

    public static void writeBigDecimalArray(Parcel parcel, int i11, BigDecimal[] bigDecimalArr, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (bigDecimalArr == null) {
            if (z11) {
                m109722a(parcel, i11, 0);
                return;
            }
            return;
        }
        int iM109721a = m109721a(parcel, i11);
        int length = bigDecimalArr.length;
        parcel.writeInt(length);
        for (int i12 = 0; i12 < length; i12++) {
            parcel.writeByteArray(bigDecimalArr[i12].unscaledValue().toByteArray());
            parcel.writeInt(bigDecimalArr[i12].scale());
        }
        m109724b(parcel, iM109721a);
    }

    public static void writeBigInteger(Parcel parcel, int i11, BigInteger bigInteger, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (bigInteger != null) {
            int iM109721a = m109721a(parcel, i11);
            parcel.writeByteArray(bigInteger.toByteArray());
            m109724b(parcel, iM109721a);
        } else if (z11) {
            m109722a(parcel, i11, 0);
        }
    }

    public static void writeBigIntegerArray(Parcel parcel, int i11, BigInteger[] bigIntegerArr, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (bigIntegerArr == null) {
            if (z11) {
                m109722a(parcel, i11, 0);
                return;
            }
            return;
        }
        int iM109721a = m109721a(parcel, i11);
        parcel.writeInt(bigIntegerArr.length);
        for (BigInteger bigInteger : bigIntegerArr) {
            parcel.writeByteArray(bigInteger.toByteArray());
        }
        m109724b(parcel, iM109721a);
    }

    public static void writeBoolean(Parcel parcel, int i11, boolean z11) {
        if (parcel == null) {
            return;
        }
        m109722a(parcel, i11, 4);
        if (z11) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
        }
    }

    public static void writeBooleanArray(Parcel parcel, int i11, boolean[] zArr, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (zArr != null) {
            int iM109721a = m109721a(parcel, i11);
            parcel.writeBooleanArray(zArr);
            m109724b(parcel, iM109721a);
        } else if (z11) {
            m109722a(parcel, i11, 0);
        }
    }

    public static void writeBooleanList(Parcel parcel, int i11, List<Boolean> list, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (list == null) {
            if (z11) {
                m109722a(parcel, i11, 0);
                return;
            }
            return;
        }
        int iM109721a = m109721a(parcel, i11);
        int size = list.size();
        parcel.writeInt(size);
        for (int i12 = 0; i12 < size; i12++) {
            parcel.writeInt(list.get(i12).booleanValue() ? 1 : 0);
        }
        m109724b(parcel, iM109721a);
    }

    public static void writeBooleanObject(Parcel parcel, int i11, Boolean bool, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (bool != null) {
            m109722a(parcel, i11, 4);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        } else if (z11) {
            m109722a(parcel, i11, 0);
        }
    }

    public static void writeBundle(Parcel parcel, int i11, Bundle bundle, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (bundle != null) {
            int iM109721a = m109721a(parcel, i11);
            parcel.writeBundle(bundle);
            m109724b(parcel, iM109721a);
        } else if (z11) {
            m109722a(parcel, i11, 0);
        }
    }

    public static void writeByte(Parcel parcel, int i11, byte b11) {
        if (parcel == null) {
            return;
        }
        m109722a(parcel, i11, 4);
        parcel.writeInt(b11);
    }

    public static void writeByteArray(Parcel parcel, int i11, byte[] bArr, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (bArr != null) {
            int iM109721a = m109721a(parcel, i11);
            parcel.writeByteArray(bArr);
            m109724b(parcel, iM109721a);
        } else if (z11) {
            m109722a(parcel, i11, 0);
        }
    }

    public static void writeByteArrayArray(Parcel parcel, int i11, byte[][] bArr, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (bArr == null) {
            if (z11) {
                m109722a(parcel, i11, 0);
                return;
            }
            return;
        }
        int iM109721a = m109721a(parcel, i11);
        parcel.writeInt(bArr.length);
        for (byte[] bArr2 : bArr) {
            parcel.writeByteArray(bArr2);
        }
        m109724b(parcel, iM109721a);
    }

    public static void writeByteArraySparseArray(Parcel parcel, int i11, SparseArray<byte[]> sparseArray, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (sparseArray == null) {
            if (z11) {
                m109722a(parcel, i11, 0);
                return;
            }
            return;
        }
        int iM109721a = m109721a(parcel, i11);
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i12 = 0; i12 < size; i12++) {
            parcel.writeInt(sparseArray.keyAt(i12));
            parcel.writeByteArray(sparseArray.valueAt(i12));
        }
        m109724b(parcel, iM109721a);
    }

    public static void writeChar(Parcel parcel, int i11, char c11) {
        if (parcel == null) {
            return;
        }
        m109722a(parcel, i11, 4);
        parcel.writeInt(c11);
    }

    public static void writeCharArray(Parcel parcel, int i11, char[] cArr, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (cArr != null) {
            int iM109721a = m109721a(parcel, i11);
            parcel.writeCharArray(cArr);
            m109724b(parcel, iM109721a);
        } else if (z11) {
            m109722a(parcel, i11, 0);
        }
    }

    public static void writeDouble(Parcel parcel, int i11, double d11) {
        if (parcel == null) {
            return;
        }
        m109722a(parcel, i11, 8);
        parcel.writeDouble(d11);
    }

    public static void writeDoubleArray(Parcel parcel, int i11, double[] dArr, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (dArr != null) {
            int iM109721a = m109721a(parcel, i11);
            parcel.writeDoubleArray(dArr);
            m109724b(parcel, iM109721a);
        } else if (z11) {
            m109722a(parcel, i11, 0);
        }
    }

    public static void writeDoubleList(Parcel parcel, int i11, List<Double> list, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (list == null) {
            if (z11) {
                m109722a(parcel, i11, 0);
                return;
            }
            return;
        }
        int iM109721a = m109721a(parcel, i11);
        int size = list.size();
        parcel.writeInt(size);
        for (int i12 = 0; i12 < size; i12++) {
            parcel.writeDouble(list.get(i12).doubleValue());
        }
        m109724b(parcel, iM109721a);
    }

    public static void writeDoubleObject(Parcel parcel, int i11, Double d11, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (d11 != null) {
            m109722a(parcel, i11, 8);
            parcel.writeDouble(d11.doubleValue());
        } else if (z11) {
            m109722a(parcel, i11, 0);
        }
    }

    public static void writeDoubleSparseArray(Parcel parcel, int i11, SparseArray<Double> sparseArray, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (sparseArray == null) {
            if (z11) {
                m109722a(parcel, i11, 0);
                return;
            }
            return;
        }
        int iM109721a = m109721a(parcel, i11);
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i12 = 0; i12 < size; i12++) {
            parcel.writeInt(sparseArray.keyAt(i12));
            parcel.writeDouble(sparseArray.valueAt(i12).doubleValue());
        }
        m109724b(parcel, iM109721a);
    }

    public static void writeFloat(Parcel parcel, int i11, float f11) {
        if (parcel == null) {
            return;
        }
        m109722a(parcel, i11, 4);
        parcel.writeFloat(f11);
    }

    public static void writeFloatArray(Parcel parcel, int i11, float[] fArr, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (fArr != null) {
            int iM109721a = m109721a(parcel, i11);
            parcel.writeFloatArray(fArr);
            m109724b(parcel, iM109721a);
        } else if (z11) {
            m109722a(parcel, i11, 0);
        }
    }

    public static void writeFloatList(Parcel parcel, int i11, List<Float> list, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (list == null) {
            if (z11) {
                m109722a(parcel, i11, 0);
                return;
            }
            return;
        }
        int iM109721a = m109721a(parcel, i11);
        int size = list.size();
        parcel.writeInt(size);
        for (int i12 = 0; i12 < size; i12++) {
            parcel.writeFloat(list.get(i12).floatValue());
        }
        m109724b(parcel, iM109721a);
    }

    public static void writeFloatObject(Parcel parcel, int i11, Float f11, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (f11 != null) {
            m109722a(parcel, i11, 4);
            parcel.writeFloat(f11.floatValue());
        } else if (z11) {
            m109722a(parcel, i11, 0);
        }
    }

    public static void writeFloatSparseArray(Parcel parcel, int i11, SparseArray<Float> sparseArray, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (sparseArray == null) {
            if (z11) {
                m109722a(parcel, i11, 0);
                return;
            }
            return;
        }
        int iM109721a = m109721a(parcel, i11);
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i12 = 0; i12 < size; i12++) {
            parcel.writeInt(sparseArray.keyAt(i12));
            parcel.writeFloat(sparseArray.valueAt(i12).floatValue());
        }
        m109724b(parcel, iM109721a);
    }

    public static void writeIBinder(Parcel parcel, int i11, IBinder iBinder, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (iBinder != null) {
            int iM109721a = m109721a(parcel, i11);
            parcel.writeStrongBinder(iBinder);
            m109724b(parcel, iM109721a);
        } else if (z11) {
            m109722a(parcel, i11, 0);
        }
    }

    public static void writeIBinderArray(Parcel parcel, int i11, IBinder[] iBinderArr, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (iBinderArr != null) {
            int iM109721a = m109721a(parcel, i11);
            parcel.writeBinderArray(iBinderArr);
            m109724b(parcel, iM109721a);
        } else if (z11) {
            m109722a(parcel, i11, 0);
        }
    }

    public static void writeIBinderList(Parcel parcel, int i11, List<IBinder> list, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (list != null) {
            int iM109721a = m109721a(parcel, i11);
            parcel.writeBinderList(list);
            m109724b(parcel, iM109721a);
        } else if (z11) {
            m109722a(parcel, i11, 0);
        }
    }

    public static void writeIBinderSparseArray(Parcel parcel, int i11, SparseArray<IBinder> sparseArray, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (sparseArray == null) {
            if (z11) {
                m109722a(parcel, i11, 0);
                return;
            }
            return;
        }
        int iM109721a = m109721a(parcel, i11);
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i12 = 0; i12 < size; i12++) {
            parcel.writeInt(sparseArray.keyAt(i12));
            parcel.writeStrongBinder(sparseArray.valueAt(i12));
        }
        m109724b(parcel, iM109721a);
    }

    public static void writeInt(Parcel parcel, int i11, int i12) {
        if (parcel == null) {
            return;
        }
        m109722a(parcel, i11, 4);
        parcel.writeInt(i12);
    }

    public static void writeIntArray(Parcel parcel, int i11, int[] iArr, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (iArr != null) {
            int iM109721a = m109721a(parcel, i11);
            parcel.writeIntArray(iArr);
            m109724b(parcel, iM109721a);
        } else if (z11) {
            m109722a(parcel, i11, 0);
        }
    }

    public static void writeIntegerList(Parcel parcel, int i11, List<Integer> list, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (list == null) {
            if (z11) {
                m109722a(parcel, i11, 0);
                return;
            }
            return;
        }
        int iM109721a = m109721a(parcel, i11);
        int size = list.size();
        parcel.writeInt(size);
        for (int i12 = 0; i12 < size; i12++) {
            parcel.writeInt(list.get(i12).intValue());
        }
        m109724b(parcel, iM109721a);
    }

    public static void writeIntegerObject(Parcel parcel, int i11, Integer num, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (num != null) {
            m109722a(parcel, i11, 4);
            parcel.writeInt(num.intValue());
        } else if (z11) {
            m109722a(parcel, i11, 0);
        }
    }

    public static void writeList(Parcel parcel, int i11, List list, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (list != null) {
            int iM109721a = m109721a(parcel, i11);
            parcel.writeList(list);
            m109724b(parcel, iM109721a);
        } else if (z11) {
            m109722a(parcel, i11, 0);
        }
    }

    public static void writeLong(Parcel parcel, int i11, long j11) {
        if (parcel == null) {
            return;
        }
        m109722a(parcel, i11, 8);
        parcel.writeLong(j11);
    }

    public static void writeLongArray(Parcel parcel, int i11, long[] jArr, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (jArr != null) {
            int iM109721a = m109721a(parcel, i11);
            parcel.writeLongArray(jArr);
            m109724b(parcel, iM109721a);
        } else if (z11) {
            m109722a(parcel, i11, 0);
        }
    }

    public static void writeLongList(Parcel parcel, int i11, List<Long> list, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (list == null) {
            if (z11) {
                m109722a(parcel, i11, 0);
                return;
            }
            return;
        }
        int iM109721a = m109721a(parcel, i11);
        int size = list.size();
        parcel.writeInt(size);
        for (int i12 = 0; i12 < size; i12++) {
            parcel.writeLong(list.get(i12).longValue());
        }
        m109724b(parcel, iM109721a);
    }

    public static void writeLongObject(Parcel parcel, int i11, Long l11, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (l11 != null) {
            m109722a(parcel, i11, 8);
            parcel.writeLong(l11.longValue());
        } else if (z11) {
            m109722a(parcel, i11, 0);
        }
    }

    public static void writeParcel(Parcel parcel, int i11, Parcel parcel2, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (parcel2 != null) {
            int iM109721a = m109721a(parcel, i11);
            parcel.appendFrom(parcel2, 0, parcel2.dataSize());
            m109724b(parcel, iM109721a);
        } else if (z11) {
            m109722a(parcel, i11, 0);
        }
    }

    public static void writeParcelArray(Parcel parcel, int i11, Parcel[] parcelArr, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (parcelArr == null) {
            if (z11) {
                m109722a(parcel, i11, 0);
                return;
            }
            return;
        }
        int iM109721a = m109721a(parcel, i11);
        int length = parcelArr.length;
        parcel.writeInt(length);
        for (int i12 = 0; i12 < length; i12++) {
            Parcel parcel2 = parcelArr[i12];
            if (parcel2 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(parcel2.dataSize());
                Parcel parcel3 = parcelArr[i12];
                parcel.appendFrom(parcel3, 0, parcel3.dataSize());
            }
        }
        m109724b(parcel, iM109721a);
    }

    public static void writeParcelList(Parcel parcel, int i11, List<Parcel> list, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (list == null) {
            if (z11) {
                m109722a(parcel, i11, 0);
                return;
            }
            return;
        }
        int iM109721a = m109721a(parcel, i11);
        int size = list.size();
        parcel.writeInt(size);
        for (int i12 = 0; i12 < size; i12++) {
            Parcel parcel2 = list.get(i12);
            if (parcel2 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(parcel2.dataSize());
                parcel.appendFrom(parcel2, 0, parcel2.dataSize());
            }
        }
        m109724b(parcel, iM109721a);
    }

    public static void writeParcelSparseArray(Parcel parcel, int i11, SparseArray<Parcel> sparseArray, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (sparseArray == null) {
            if (z11) {
                m109722a(parcel, i11, 0);
                return;
            }
            return;
        }
        int iM109721a = m109721a(parcel, i11);
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i12 = 0; i12 < size; i12++) {
            parcel.writeInt(sparseArray.keyAt(i12));
            Parcel parcelValueAt = sparseArray.valueAt(i12);
            if (parcelValueAt == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(parcelValueAt.dataSize());
                parcel.appendFrom(parcelValueAt, 0, parcelValueAt.dataSize());
            }
        }
        m109724b(parcel, iM109721a);
    }

    public static void writeParcelable(Parcel parcel, int i11, Parcelable parcelable, int i12, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (parcelable != null) {
            int iM109721a = m109721a(parcel, i11);
            parcelable.writeToParcel(parcel, i12);
            m109724b(parcel, iM109721a);
        } else if (z11) {
            m109722a(parcel, i11, 0);
        }
    }

    public static void writeShort(Parcel parcel, int i11, short s11) {
        if (parcel == null) {
            return;
        }
        m109722a(parcel, i11, 4);
        parcel.writeInt(s11);
    }

    public static void writeSparseBooleanArray(Parcel parcel, int i11, SparseBooleanArray sparseBooleanArray, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (sparseBooleanArray != null) {
            int iM109721a = m109721a(parcel, i11);
            parcel.writeSparseBooleanArray(sparseBooleanArray);
            m109724b(parcel, iM109721a);
        } else if (z11) {
            m109722a(parcel, i11, 0);
        }
    }

    public static void writeSparseIntArray(Parcel parcel, int i11, SparseIntArray sparseIntArray, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (sparseIntArray == null) {
            if (z11) {
                m109722a(parcel, i11, 0);
                return;
            }
            return;
        }
        int iM109721a = m109721a(parcel, i11);
        int size = sparseIntArray.size();
        parcel.writeInt(size);
        for (int i12 = 0; i12 < size; i12++) {
            parcel.writeInt(sparseIntArray.keyAt(i12));
            parcel.writeInt(sparseIntArray.valueAt(i12));
        }
        m109724b(parcel, iM109721a);
    }

    public static void writeSparseLongArray(Parcel parcel, int i11, SparseLongArray sparseLongArray, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (sparseLongArray == null) {
            if (z11) {
                m109722a(parcel, i11, 0);
                return;
            }
            return;
        }
        int iM109721a = m109721a(parcel, i11);
        int size = sparseLongArray.size();
        parcel.writeInt(size);
        for (int i12 = 0; i12 < size; i12++) {
            parcel.writeInt(sparseLongArray.keyAt(i12));
            parcel.writeLong(sparseLongArray.valueAt(i12));
        }
        m109724b(parcel, iM109721a);
    }

    public static void writeString(Parcel parcel, int i11, String str, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (str != null) {
            int iM109721a = m109721a(parcel, i11);
            parcel.writeString(str);
            m109724b(parcel, iM109721a);
        } else if (z11) {
            m109722a(parcel, i11, 0);
        }
    }

    public static void writeStringArray(Parcel parcel, int i11, String[] strArr, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (strArr != null) {
            int iM109721a = m109721a(parcel, i11);
            parcel.writeStringArray(strArr);
            m109724b(parcel, iM109721a);
        } else if (z11) {
            m109722a(parcel, i11, 0);
        }
    }

    public static void writeStringList(Parcel parcel, int i11, List<String> list, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (list != null) {
            int iM109721a = m109721a(parcel, i11);
            parcel.writeStringList(list);
            m109724b(parcel, iM109721a);
        } else if (z11) {
            m109722a(parcel, i11, 0);
        }
    }

    public static void writeStringSparseArray(Parcel parcel, int i11, SparseArray<String> sparseArray, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (sparseArray == null) {
            if (z11) {
                m109722a(parcel, i11, 0);
                return;
            }
            return;
        }
        int iM109721a = m109721a(parcel, i11);
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i12 = 0; i12 < size; i12++) {
            parcel.writeInt(sparseArray.keyAt(i12));
            parcel.writeString(sparseArray.valueAt(i12));
        }
        m109724b(parcel, iM109721a);
    }

    public static <P extends Parcelable> void writeTypedArray(Parcel parcel, int i11, P[] pArr, int i12, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (pArr == null) {
            if (z11) {
                m109722a(parcel, i11, 0);
                return;
            }
            return;
        }
        int iM109721a = m109721a(parcel, i11);
        parcel.writeInt(iM109721a);
        for (P p11 : pArr) {
            if (p11 != null) {
                m109723a(parcel, p11, i12);
            } else {
                parcel.writeInt(0);
            }
        }
        m109724b(parcel, iM109721a);
    }

    public static <T extends Parcelable> void writeTypedList(Parcel parcel, int i11, List<T> list, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (list == null) {
            if (z11) {
                m109722a(parcel, i11, 0);
                return;
            }
            return;
        }
        int iM109721a = m109721a(parcel, i11);
        int size = list.size();
        parcel.writeInt(size);
        for (int i12 = 0; i12 < size; i12++) {
            T t11 = list.get(i12);
            if (t11 != null) {
                m109723a(parcel, t11, 0);
            } else {
                parcel.writeInt(0);
            }
        }
        m109724b(parcel, iM109721a);
    }

    public static <T extends Parcelable> void writeTypedSparseArray(Parcel parcel, int i11, SparseArray<T> sparseArray, boolean z11) {
        if (parcel == null) {
            return;
        }
        if (sparseArray == null) {
            if (z11) {
                m109722a(parcel, i11, 0);
                return;
            }
            return;
        }
        int iM109721a = m109721a(parcel, i11);
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i12 = 0; i12 < size; i12++) {
            parcel.writeInt(sparseArray.keyAt(i12));
            T tValueAt = sparseArray.valueAt(i12);
            if (tValueAt != null) {
                m109723a(parcel, tValueAt, 0);
            } else {
                parcel.writeInt(0);
            }
        }
        m109724b(parcel, iM109721a);
    }

    private SafeParcelWriter() {
    }

    public static void finishObjectHeader(Parcel parcel, int i11) {
        m109724b(parcel, i11);
    }

    /* renamed from: a */
    private static int m109721a(Parcel parcel, int i11) {
        parcel.writeInt(i11 | SupportMenu.CATEGORY_MASK);
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    /* renamed from: a */
    private static <P extends Parcelable> void m109723a(Parcel parcel, P p11, int i11) {
        if (parcel == null) {
            return;
        }
        int iDataPosition = parcel.dataPosition();
        parcel.writeInt(1);
        int iDataPosition2 = parcel.dataPosition();
        p11.writeToParcel(parcel, i11);
        int iDataPosition3 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition3 - iDataPosition2);
        parcel.setDataPosition(iDataPosition3);
    }
}
