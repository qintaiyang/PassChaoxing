package com.huawei.hms.scankit.p319p;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.s6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27758s6 implements Parcelable {
    public static final Parcelable.Creator<C27758s6> CREATOR = new a();

    /* renamed from: a */
    private final String f104694a;

    /* renamed from: b */
    private final byte[] f104695b;

    /* renamed from: c */
    private final int f104696c;

    /* renamed from: d */
    private C27776u6[] f104697d;

    /* renamed from: e */
    private BarcodeFormat f104698e;

    /* renamed from: f */
    private final long f104699f;

    /* renamed from: g */
    private boolean f104700g;

    /* renamed from: h */
    private final boolean f104701h;

    /* renamed from: i */
    private final float f104702i;

    /* renamed from: j */
    private int f104703j;

    /* renamed from: k */
    private List<Rect> f104704k;

    /* renamed from: l */
    private boolean f104705l;

    /* renamed from: m */
    private int f104706m;

    /* renamed from: n */
    private List<Rect> f104707n;

    /* renamed from: o */
    private long f104708o;

    /* renamed from: p */
    private long f104709p;

    /* renamed from: q */
    private boolean f104710q;

    /* renamed from: r */
    private boolean f104711r;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.s6$a */
    public class a implements Parcelable.Creator<C27758s6> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C27758s6 createFromParcel(Parcel parcel) {
            return new C27758s6(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C27758s6[] newArray(int i11) {
            return new C27758s6[i11];
        }
    }

    public C27758s6(float f11) {
        this.f104700g = false;
        this.f104710q = false;
        this.f104711r = false;
        this.f104702i = f11;
        this.f104694a = null;
        this.f104695b = new byte[0];
        this.f104696c = 0;
        this.f104697d = new C27776u6[0];
        this.f104698e = BarcodeFormat.NONE;
        this.f104699f = 0L;
        this.f104701h = false;
        this.f104703j = 0;
        this.f104705l = false;
        this.f104706m = 0;
        this.f104704k = new ArrayList();
        this.f104707n = new ArrayList();
    }

    /* renamed from: a */
    public void m112024a(float f11) {
        if (f11 < 20.0f) {
            this.f104703j = 0;
            return;
        }
        if (f11 < 50.0f) {
            this.f104703j = 2;
            return;
        }
        if (f11 < 90.0f) {
            this.f104703j = 1;
            return;
        }
        if (f11 < 140.0f) {
            this.f104703j = 0;
        } else if (f11 < 190.0f) {
            this.f104703j = -1;
        } else if (f11 <= 255.0f) {
            this.f104703j = -2;
        }
    }

    /* renamed from: b */
    public void m112031b(float f11) {
        if (f11 < 50.0f) {
            this.f104706m = 2;
            return;
        }
        if (f11 < 90.0f) {
            this.f104706m = 1;
            return;
        }
        if (f11 < 140.0f) {
            this.f104706m = 0;
        } else if (f11 < 190.0f) {
            this.f104706m = -1;
        } else if (f11 <= 255.0f) {
            this.f104706m = -2;
        }
    }

    /* renamed from: c */
    public void m112037c(boolean z11) {
        this.f104700g = z11;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: c */
    public BarcodeFormat m112036c() {
        return this.f104698e;
    }

    /* renamed from: d */
    public List<Rect> m112038d() {
        return this.f104704k;
    }

    /* renamed from: e */
    public long m112039e() {
        return this.f104708o;
    }

    /* renamed from: f */
    public int m112040f() {
        return this.f104703j;
    }

    /* renamed from: g */
    public List<Rect> m112041g() {
        return this.f104707n;
    }

    /* renamed from: h */
    public int m112042h() {
        return this.f104706m;
    }

    /* renamed from: i */
    public byte[] m112043i() {
        return this.f104695b;
    }

    /* renamed from: j */
    public C27776u6[] m112044j() {
        return this.f104697d;
    }

    /* renamed from: k */
    public String m112045k() {
        return this.f104694a;
    }

    /* renamed from: l */
    public float m112046l() {
        return this.f104702i;
    }

    /* renamed from: m */
    public boolean m112047m() {
        return this.f104710q;
    }

    /* renamed from: n */
    public boolean m112048n() {
        return this.f104705l;
    }

    /* renamed from: o */
    public boolean m112049o() {
        return this.f104711r;
    }

    /* renamed from: p */
    public boolean m112050p() {
        return this.f104700g;
    }

    public String toString() {
        return this.f104694a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f104694a);
        parcel.writeByteArray(this.f104695b);
        parcel.writeInt(this.f104696c);
        parcel.writeTypedArray(this.f104697d, i11);
        parcel.writeParcelable(this.f104698e, i11);
        parcel.writeLong(this.f104699f);
        parcel.writeInt(this.f104700g ? 1 : 0);
        parcel.writeInt(this.f104701h ? 1 : 0);
        parcel.writeFloat(this.f104702i);
        parcel.writeInt(this.f104703j);
        parcel.writeList(this.f104704k);
        parcel.writeLong(this.f104708o);
        parcel.writeLong(this.f104709p);
        parcel.writeInt(this.f104710q ? 1 : 0);
    }

    /* renamed from: b */
    public void m112033b(C27656i2 c27656i2) {
        int iM111441d = (int) c27656i2.m111441d();
        int iM111442e = (int) c27656i2.m111442e();
        this.f104707n.add(new Rect(iM111441d, iM111442e, ((int) c27656i2.m111443f()) + iM111441d, ((int) c27656i2.m111440c()) + iM111442e));
    }

    /* renamed from: a */
    public void m112027a(C27656i2 c27656i2) {
        int iM111441d = (int) c27656i2.m111441d();
        int iM111442e = (int) c27656i2.m111442e();
        this.f104704k.add(new Rect(iM111441d, iM111442e, ((int) c27656i2.m111443f()) + iM111441d, ((int) c27656i2.m111440c()) + iM111442e));
    }

    /* renamed from: b */
    public void m112034b(boolean z11) {
        this.f104705l = z11;
    }

    /* renamed from: a */
    public void m112025a(int i11) {
        this.f104706m = i11;
    }

    /* renamed from: b */
    public void m112032b(long j11) {
        this.f104708o = j11;
    }

    /* renamed from: a */
    public void m112029a(C27776u6[] c27776u6Arr) {
        C27776u6[] c27776u6Arr2 = this.f104697d;
        if (c27776u6Arr2 == null) {
            this.f104697d = c27776u6Arr;
            return;
        }
        if (c27776u6Arr == null || c27776u6Arr.length <= 0) {
            return;
        }
        C27776u6[] c27776u6Arr3 = new C27776u6[c27776u6Arr2.length + c27776u6Arr.length];
        System.arraycopy(c27776u6Arr2, 0, c27776u6Arr3, 0, c27776u6Arr2.length);
        System.arraycopy(c27776u6Arr, 0, c27776u6Arr3, c27776u6Arr2.length, c27776u6Arr.length);
        this.f104697d = c27776u6Arr3;
    }

    /* renamed from: b */
    public long m112030b() {
        return this.f104709p;
    }

    /* renamed from: b */
    public void m112035b(C27776u6[] c27776u6Arr) {
        this.f104697d = c27776u6Arr;
    }

    public C27758s6(float f11, boolean z11) {
        this.f104700g = false;
        this.f104710q = false;
        this.f104711r = false;
        this.f104702i = f11;
        this.f104694a = null;
        this.f104695b = new byte[0];
        this.f104696c = 0;
        this.f104697d = new C27776u6[0];
        this.f104698e = BarcodeFormat.NONE;
        this.f104699f = 0L;
        this.f104701h = false;
        this.f104703j = 0;
        this.f104705l = false;
        this.f104706m = 0;
        this.f104711r = z11;
        this.f104704k = new ArrayList();
        this.f104707n = new ArrayList();
    }

    /* renamed from: a */
    public void m112026a(long j11) {
        this.f104709p = j11;
    }

    /* renamed from: a */
    public void m112028a(boolean z11) {
        this.f104710q = z11;
    }

    /* renamed from: a */
    public void m112023a() {
        this.f104697d = new C27776u6[0];
    }

    public C27758s6(String str, byte[] bArr, C27776u6[] c27776u6Arr, BarcodeFormat barcodeFormat) {
        this(str, bArr, c27776u6Arr, barcodeFormat, System.currentTimeMillis());
    }

    public C27758s6(String str, byte[] bArr, C27776u6[] c27776u6Arr, BarcodeFormat barcodeFormat, long j11) {
        this(str, bArr, bArr == null ? 0 : bArr.length * 8, c27776u6Arr, barcodeFormat, j11);
    }

    public C27758s6(String str, byte[] bArr, int i11, C27776u6[] c27776u6Arr, BarcodeFormat barcodeFormat, long j11) {
        this.f104700g = false;
        this.f104710q = false;
        this.f104711r = false;
        this.f104694a = str;
        this.f104695b = bArr;
        this.f104696c = i11;
        this.f104697d = c27776u6Arr;
        this.f104698e = barcodeFormat;
        this.f104699f = j11;
        this.f104702i = 1.0f;
        this.f104701h = false;
    }

    public C27758s6(Parcel parcel) {
        this.f104700g = false;
        this.f104710q = false;
        this.f104711r = false;
        this.f104694a = parcel.readString();
        this.f104695b = parcel.createByteArray();
        this.f104696c = parcel.readInt();
        this.f104697d = (C27776u6[]) parcel.createTypedArray(C27776u6.CREATOR);
        this.f104698e = (BarcodeFormat) parcel.readParcelable(C27758s6.class.getClassLoader());
        this.f104699f = parcel.readLong();
        this.f104700g = parcel.readInt() == 1;
        this.f104701h = parcel.readInt() == 1;
        this.f104702i = parcel.readFloat();
        this.f104703j = parcel.readInt();
        if (this.f104704k == null) {
            this.f104704k = new ArrayList();
        }
        parcel.readList(this.f104704k, C27758s6.class.getClassLoader());
        this.f104708o = parcel.readLong();
        this.f104709p = parcel.readLong();
        this.f104710q = parcel.readInt() == 1;
    }
}
