package com.huawei.hms.scankit.p319p;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.u6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27776u6 implements Parcelable {
    public static final Parcelable.Creator<C27776u6> CREATOR = new a();

    /* renamed from: a */
    private final float f104777a;

    /* renamed from: b */
    private final float f104778b;

    /* renamed from: c */
    private int f104779c;

    /* renamed from: d */
    private boolean f104780d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.u6$a */
    public class a implements Parcelable.Creator<C27776u6> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C27776u6 createFromParcel(Parcel parcel) {
            return new C27776u6(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C27776u6[] newArray(int i11) {
            return new C27776u6[i11];
        }
    }

    public C27776u6(float f11, float f12, int i11) {
        this.f104780d = false;
        this.f104777a = f11;
        this.f104778b = f12;
        this.f104779c = i11;
    }

    /* renamed from: a */
    public int mo111334a() {
        return this.f104779c;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: a */
    public static void m112151a(C27776u6[] c27776u6Arr) {
        float fM112149a = m112149a(c27776u6Arr[0], c27776u6Arr[1]);
        float fM112149a2 = m112149a(c27776u6Arr[1], c27776u6Arr[2]);
        float fM112149a3 = m112149a(c27776u6Arr[0], c27776u6Arr[2]);
        int[] iArrM112152a = m112152a(fM112149a2, fM112149a, fM112149a3);
        int i11 = iArrM112152a[0];
        int i12 = iArrM112152a[1];
        int i13 = iArrM112152a[2];
        C27776u6 c27776u6 = c27776u6Arr[i11];
        C27776u6 c27776u62 = c27776u6Arr[i12];
        C27776u6 c27776u63 = c27776u6Arr[i13];
        float[] fArr = {fM112149a2, fM112149a3, fM112149a};
        if (C27746r3.f104640j % 2 == 0) {
            int i14 = ((fArr[i12] / fArr[i11]) > 1.1d ? 1 : ((fArr[i12] / fArr[i11]) == 1.1d ? 0 : -1));
        }
        if (m112150a(c27776u62, c27776u6, c27776u63) < 0.0f) {
            c27776u62 = c27776u63;
            c27776u63 = c27776u62;
        }
        c27776u6Arr[0] = c27776u62;
        c27776u6Arr[1] = c27776u6;
        c27776u6Arr[2] = c27776u63;
    }

    /* renamed from: b */
    public final float m112153b() {
        return this.f104777a;
    }

    /* renamed from: c */
    public final float m112154c() {
        return this.f104778b;
    }

    /* renamed from: d */
    public boolean mo111292d() {
        return this.f104780d;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C27776u6) {
            C27776u6 c27776u6 = (C27776u6) obj;
            if (Math.abs(this.f104777a - c27776u6.f104777a) < 1.0E-4d && Math.abs(this.f104778b - c27776u6.f104778b) < 1.0E-4d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.f104777a) * 31) + Float.floatToIntBits(this.f104778b);
    }

    public final String toString() {
        return "(" + this.f104777a + ',' + this.f104778b + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeFloat(this.f104777a);
        parcel.writeFloat(this.f104778b);
    }

    public C27776u6(float f11, float f12) {
        this.f104779c = 0;
        this.f104780d = false;
        this.f104777a = f11;
        this.f104778b = f12;
    }

    public C27776u6(float f11, float f12, boolean z11) {
        this.f104779c = 0;
        this.f104777a = f11;
        this.f104778b = f12;
        this.f104780d = z11;
    }

    public C27776u6(Parcel parcel) {
        this.f104779c = 0;
        this.f104780d = false;
        this.f104777a = parcel.readFloat();
        this.f104778b = parcel.readFloat();
    }

    /* renamed from: a */
    private static int[] m112152a(float f11, float f12, float f13) {
        int i11 = 1;
        int i12 = 2;
        int i13 = 0;
        if (f11 >= f12 && f11 >= f13) {
            i11 = 0;
            if (f12 <= f13) {
                i12 = 1;
                i13 = 2;
            }
            i13 = 1;
        } else if (f13 < f11 || f13 < f12) {
            i11 = 2;
            if (f11 > f11) {
                i12 = 0;
                i13 = 1;
            } else {
                i12 = 1;
            }
        } else if (f11 > f12) {
            i12 = 0;
            i13 = 2;
        }
        return new int[]{i11, i12, i13};
    }

    /* renamed from: a */
    public static float m112149a(C27776u6 c27776u6, C27776u6 c27776u62) {
        return C27756s4.m112007a(c27776u6.f104777a, c27776u6.f104778b, c27776u62.f104777a, c27776u62.f104778b);
    }

    /* renamed from: a */
    private static float m112150a(C27776u6 c27776u6, C27776u6 c27776u62, C27776u6 c27776u63) {
        float f11 = c27776u62.f104777a;
        float f12 = c27776u62.f104778b;
        return ((c27776u63.f104777a - f11) * (c27776u6.f104778b - f12)) - ((c27776u63.f104778b - f12) * (c27776u6.f104777a - f11));
    }
}
