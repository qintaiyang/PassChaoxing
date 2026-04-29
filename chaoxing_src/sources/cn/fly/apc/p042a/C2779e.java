package cn.fly.apc.p042a;

import android.os.Parcel;
import cn.fly.apc.APCException;
import cn.fly.apc.C2774a;
import cn.fly.apc.C2781b;

/* renamed from: cn.fly.apc.a.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2779e {

    /* renamed from: a */
    public C2774a f2941a;

    /* renamed from: b */
    public String f2942b;

    /* renamed from: e */
    public long f2945e;

    /* renamed from: d */
    public APCException f2944d = null;

    /* renamed from: c */
    public String f2943c = C2781b.m2906a().getPackageName();

    /* renamed from: a */
    public void m2901a(Parcel parcel, int i9) {
        parcel.writeLong(this.f2945e);
        if (this.f2941a != null) {
            parcel.writeInt(1);
            this.f2941a.m2873a(parcel, i9);
        }
        if (this.f2942b != null) {
            parcel.writeInt(2);
            parcel.writeString(this.f2942b);
        }
        this.f2943c = C2781b.m2906a().getPackageName();
        parcel.writeInt(3);
        parcel.writeString(this.f2943c);
    }

    public String toString() {
        return "InnerMessage{apcMessage=" + this.f2941a + ", businessID='" + this.f2942b + "', pkg='" + this.f2943c + "'}";
    }

    public C2779e(C2774a c2774a, String str, long j9) {
        this.f2945e = -1L;
        this.f2941a = c2774a;
        this.f2942b = str;
        this.f2945e = j9;
    }

    /* renamed from: a */
    public static C2779e m2900a(Parcel parcel) {
        C2779e c2779e = new C2779e(null, null, parcel.readLong());
        int i9 = parcel.readInt();
        if (i9 == 1) {
            c2779e.f2941a = new C2774a().m2872a(parcel);
            i9 = parcel.readInt();
        }
        if (i9 == 2) {
            c2779e.f2942b = parcel.readString();
            i9 = parcel.readInt();
        }
        if (i9 == 3) {
            c2779e.f2943c = parcel.readString();
        }
        return c2779e;
    }
}
