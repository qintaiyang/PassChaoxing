package cn.fly.apc;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* renamed from: cn.fly.apc.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2691a {

    /* renamed from: d */
    public Object f2669d;

    /* renamed from: e */
    public Bundle f2670e;

    /* renamed from: a */
    public int f2666a = -1;

    /* renamed from: b */
    public int f2667b = -1;

    /* renamed from: c */
    public int f2668c = -1;

    /* renamed from: f */
    public int f2671f = -1;

    /* renamed from: a */
    public void m2568a(Parcel parcel, int i2) {
        parcel.writeInt(this.f2666a);
        parcel.writeInt(this.f2667b);
        parcel.writeInt(this.f2668c);
        Object obj = this.f2669d;
        if (obj != null) {
            if (obj instanceof Serializable) {
                parcel.writeInt(2);
                parcel.writeSerializable((Serializable) this.f2669d);
            } else if (obj instanceof Parcelable) {
                parcel.writeInt(3);
                parcel.writeParcelable((Parcelable) this.f2669d, i2);
            }
        }
        if (this.f2670e == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeBundle(this.f2670e);
        }
    }

    public String toString() {
        return "APCMessage{what=" + this.f2666a + ", arg1=" + this.f2667b + ", arg2=" + this.f2668c + ", obj=" + this.f2669d + ", data=" + this.f2670e + '}';
    }

    /* renamed from: a */
    public C2691a m2567a(Parcel parcel) {
        this.f2666a = parcel.readInt();
        this.f2667b = parcel.readInt();
        this.f2668c = parcel.readInt();
        int i2 = parcel.readInt();
        if (i2 == 2) {
            this.f2669d = parcel.readSerializable();
            i2 = parcel.readInt();
        } else if (i2 == 3) {
            this.f2669d = parcel.readParcelable(getClass().getClassLoader());
            i2 = parcel.readInt();
        }
        if (i2 == 1) {
            this.f2670e = parcel.readBundle();
        }
        return this;
    }
}
