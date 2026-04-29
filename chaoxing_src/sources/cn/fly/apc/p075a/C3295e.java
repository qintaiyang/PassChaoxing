package cn.fly.apc.p075a;

import android.os.Parcel;
import cn.fly.apc.APCException;
import cn.fly.apc.C3290a;
import cn.fly.apc.C3297b;

/* renamed from: cn.fly.apc.a.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3295e {

    /* renamed from: a */
    public C3290a f4648a;

    /* renamed from: b */
    public String f4649b;

    /* renamed from: e */
    public long f4652e;

    /* renamed from: d */
    public APCException f4651d = null;

    /* renamed from: c */
    public String f4650c = C3297b.m6197a().getPackageName();

    /* renamed from: a */
    public void m6192a(Parcel parcel, int i11) {
        parcel.writeLong(this.f4652e);
        if (this.f4648a != null) {
            parcel.writeInt(1);
            this.f4648a.m6164a(parcel, i11);
        }
        if (this.f4649b != null) {
            parcel.writeInt(2);
            parcel.writeString(this.f4649b);
        }
        this.f4650c = C3297b.m6197a().getPackageName();
        parcel.writeInt(3);
        parcel.writeString(this.f4650c);
    }

    public String toString() {
        return "InnerMessage{apcMessage=" + this.f4648a + ", businessID='" + this.f4649b + "', pkg='" + this.f4650c + "'}";
    }

    public C3295e(C3290a c3290a, String str, long j11) {
        this.f4652e = -1L;
        this.f4648a = c3290a;
        this.f4649b = str;
        this.f4652e = j11;
    }

    /* renamed from: a */
    public static C3295e m6191a(Parcel parcel) {
        C3295e c3295e = new C3295e(null, null, parcel.readLong());
        int i11 = parcel.readInt();
        if (i11 == 1) {
            c3295e.f4648a = new C3290a().m6163a(parcel);
            i11 = parcel.readInt();
        }
        if (i11 == 2) {
            c3295e.f4649b = parcel.readString();
            i11 = parcel.readInt();
        }
        if (i11 == 3) {
            c3295e.f4650c = parcel.readString();
        }
        return c3295e;
    }
}
