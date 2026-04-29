package cn.fly.apc.p027a;

import android.os.Parcel;
import cn.fly.apc.APCException;
import cn.fly.apc.C2691a;
import cn.fly.apc.C2698b;

/* renamed from: cn.fly.apc.a.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2696e {

    /* renamed from: a */
    public C2691a f2699a;

    /* renamed from: b */
    public String f2700b;

    /* renamed from: e */
    public long f2703e;

    /* renamed from: d */
    public APCException f2702d = null;

    /* renamed from: c */
    public String f2701c = C2698b.m2601a().getPackageName();

    /* renamed from: a */
    public void m2596a(Parcel parcel, int i2) {
        parcel.writeLong(this.f2703e);
        if (this.f2699a != null) {
            parcel.writeInt(1);
            this.f2699a.m2568a(parcel, i2);
        }
        if (this.f2700b != null) {
            parcel.writeInt(2);
            parcel.writeString(this.f2700b);
        }
        this.f2701c = C2698b.m2601a().getPackageName();
        parcel.writeInt(3);
        parcel.writeString(this.f2701c);
    }

    public String toString() {
        return "InnerMessage{apcMessage=" + this.f2699a + ", businessID='" + this.f2700b + "', pkg='" + this.f2701c + "'}";
    }

    public C2696e(C2691a c2691a, String str, long j2) {
        this.f2703e = -1L;
        this.f2699a = c2691a;
        this.f2700b = str;
        this.f2703e = j2;
    }

    /* renamed from: a */
    public static C2696e m2595a(Parcel parcel) {
        C2696e c2696e = new C2696e(null, null, parcel.readLong());
        int i2 = parcel.readInt();
        if (i2 == 1) {
            c2696e.f2699a = new C2691a().m2567a(parcel);
            i2 = parcel.readInt();
        }
        if (i2 == 2) {
            c2696e.f2700b = parcel.readString();
            i2 = parcel.readInt();
        }
        if (i2 == 3) {
            c2696e.f2701c = parcel.readString();
        }
        return c2696e;
    }
}
