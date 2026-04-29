package com.chaoxing.beacon;

import android.os.ParcelUuid;
import android.util.ArrayMap;
import android.util.Log;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.beacon.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6535j {

    /* renamed from: h */
    public static final String f20115h = "ScanRecordUtil";

    /* renamed from: i */
    public static final int f20116i = 1;

    /* renamed from: j */
    public static final int f20117j = 2;

    /* renamed from: k */
    public static final int f20118k = 3;

    /* renamed from: l */
    public static final int f20119l = 4;

    /* renamed from: m */
    public static final int f20120m = 5;

    /* renamed from: n */
    public static final int f20121n = 6;

    /* renamed from: o */
    public static final int f20122o = 7;

    /* renamed from: p */
    public static final int f20123p = 8;

    /* renamed from: q */
    public static final int f20124q = 9;

    /* renamed from: r */
    public static final int f20125r = 10;

    /* renamed from: s */
    public static final int f20126s = 22;

    /* renamed from: t */
    public static final int f20127t = 255;

    /* renamed from: a */
    public final int f20128a;

    /* renamed from: b */
    @Nullable
    public final List<ParcelUuid> f20129b;

    /* renamed from: c */
    public final SparseArray<byte[]> f20130c;

    /* renamed from: d */
    public final Map<ParcelUuid, byte[]> f20131d;

    /* renamed from: e */
    public final int f20132e;

    /* renamed from: f */
    public final String f20133f;

    /* renamed from: g */
    public final byte[] f20134g;

    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009d  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C6535j m23702k(byte[] bArr) {
        byte[] bArr2;
        if (bArr == null) {
            return null;
        }
        Log.e("ScanRecordUtilMYX23P", "进入parseFromBytes");
        ArrayList arrayList = new ArrayList();
        SparseArray sparseArray = new SparseArray();
        ArrayMap arrayMap = new ArrayMap();
        int i11 = 0;
        String str = null;
        int i12 = -1;
        byte b11 = -2147483648;
        try {
            while (i11 < bArr.length) {
                try {
                    int i13 = i11 + 1;
                    int i14 = bArr[i11] & 255;
                    if (i14 == 0) {
                        bArr2 = bArr;
                        return new C6535j(!arrayList.isEmpty() ? null : arrayList, sparseArray, arrayMap, i12, b11, str, bArr2);
                    }
                    int i15 = i14 - 1;
                    int i16 = i11 + 2;
                    int i17 = bArr[i13] & 255;
                    if (i17 == 22) {
                        arrayMap.put(C6530e.m23694v(m23701a(bArr, i16, 2)), m23701a(bArr, i11 + 4, i14 - 3));
                    } else if (i17 != 255) {
                        switch (i17) {
                            case 1:
                                i12 = bArr[i16] & 255;
                                break;
                            case 2:
                            case 3:
                                m23703l(bArr, i16, i15, 2, arrayList);
                                break;
                            case 4:
                            case 5:
                                m23703l(bArr, i16, i15, 4, arrayList);
                                break;
                            case 6:
                            case 7:
                                m23703l(bArr, i16, i15, 16, arrayList);
                                break;
                            case 8:
                            case 9:
                                str = new String(m23701a(bArr, i16, i15));
                                break;
                            case 10:
                                b11 = bArr[i16];
                                break;
                        }
                    } else {
                        sparseArray.put(((bArr[i11 + 3] & 255) << 8) + (255 & bArr[i16]), m23701a(bArr, i11 + 4, i14 - 3));
                    }
                    i11 = i16 + i15;
                } catch (Exception unused) {
                    bArr2 = bArr;
                }
            }
            return new C6535j(!arrayList.isEmpty() ? null : arrayList, sparseArray, arrayMap, i12, b11, str, bArr2);
        } catch (Exception unused2) {
            Log.e(f20115h, "unable to parse scan record: " + Arrays.toString(bArr2));
            return new C6535j(null, null, null, -1, Integer.MIN_VALUE, null, bArr2);
        }
        bArr2 = bArr;
    }

    /* renamed from: a */
    public static byte[] m23701a(byte[] bArr, int i11, int i12) {
        byte[] bArr2 = new byte[i12];
        System.arraycopy(bArr, i11, bArr2, 0, i12);
        return bArr2;
    }

    /* renamed from: l */
    public static int m23703l(byte[] bArr, int i11, int i12, int i13, List<ParcelUuid> list) {
        while (i12 > 0) {
            list.add(C6530e.m23694v(m23701a(bArr, i11, i13)));
            i12 -= i13;
            i11 += i13;
        }
        return i11;
    }

    /* renamed from: b */
    public int m23704b() {
        return this.f20128a;
    }

    /* renamed from: c */
    public byte[] m23705c() {
        return this.f20134g;
    }

    @Nullable
    /* renamed from: d */
    public String m23706d() {
        return this.f20133f;
    }

    /* renamed from: e */
    public SparseArray<byte[]> m23707e() {
        return this.f20130c;
    }

    @Nullable
    /* renamed from: f */
    public byte[] m23708f(int i11) {
        return this.f20130c.get(i11);
    }

    /* renamed from: g */
    public Map<ParcelUuid, byte[]> m23709g() {
        return this.f20131d;
    }

    @Nullable
    /* renamed from: h */
    public byte[] m23710h(ParcelUuid parcelUuid) {
        if (parcelUuid == null) {
            return null;
        }
        return this.f20131d.get(parcelUuid);
    }

    /* renamed from: i */
    public List<ParcelUuid> m23711i() {
        return this.f20129b;
    }

    /* renamed from: j */
    public int m23712j() {
        return this.f20132e;
    }

    public String toString() {
        return "ScanRecord [mAdvertiseFlags=" + this.f20128a + ", mServiceUuids=" + this.f20129b + ", mManufacturerSpecificData=" + C6527b.m23671d(this.f20130c) + ", mServiceData=" + C6527b.m23672e(this.f20131d) + ", mTxPowerLevel=" + this.f20132e + ", mDeviceName=" + this.f20133f + "]";
    }

    public C6535j(List<ParcelUuid> list, SparseArray<byte[]> sparseArray, Map<ParcelUuid, byte[]> map, int i11, int i12, String str, byte[] bArr) {
        this.f20129b = list;
        this.f20130c = sparseArray;
        this.f20131d = map;
        this.f20133f = str;
        this.f20128a = i11;
        this.f20132e = i12;
        this.f20134g = bArr;
    }
}
