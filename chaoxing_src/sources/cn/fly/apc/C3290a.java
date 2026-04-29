package cn.fly.apc;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* renamed from: cn.fly.apc.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3290a {

    /* renamed from: d */
    public Object f4618d;

    /* renamed from: e */
    public Bundle f4619e;

    /* renamed from: a */
    public int f4615a = -1;

    /* renamed from: b */
    public int f4616b = -1;

    /* renamed from: c */
    public int f4617c = -1;

    /* renamed from: f */
    public int f4620f = -1;

    /* renamed from: a */
    public void m6164a(Parcel parcel, int i11) {
        parcel.writeInt(this.f4615a);
        parcel.writeInt(this.f4616b);
        parcel.writeInt(this.f4617c);
        Object obj = this.f4618d;
        if (obj != null) {
            if (obj instanceof Serializable) {
                parcel.writeInt(2);
                parcel.writeSerializable((Serializable) this.f4618d);
            } else if (obj instanceof Parcelable) {
                parcel.writeInt(3);
                parcel.writeParcelable((Parcelable) this.f4618d, i11);
            }
        }
        if (this.f4619e == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeBundle(this.f4619e);
        }
    }

    public String toString() {
        return "APCMessage{what=" + this.f4615a + ", arg1=" + this.f4616b + ", arg2=" + this.f4617c + ", obj=" + this.f4618d + ", data=" + this.f4619e + '}';
    }

    /* renamed from: a */
    public C3290a m6163a(Parcel parcel) {
        this.f4615a = parcel.readInt();
        this.f4616b = parcel.readInt();
        this.f4617c = parcel.readInt();
        int i11 = parcel.readInt();
        if (i11 == 2) {
            this.f4618d = parcel.readSerializable();
            i11 = parcel.readInt();
        } else if (i11 == 3) {
            this.f4618d = parcel.readParcelable(getClass().getClassLoader());
            i11 = parcel.readInt();
        }
        if (i11 == 1) {
            this.f4619e = parcel.readBundle();
        }
        return this;
    }
}
