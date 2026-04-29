package cn.fly.apc;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* renamed from: cn.fly.apc.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2774a {

    /* renamed from: d */
    public Object f2911d;

    /* renamed from: e */
    public Bundle f2912e;

    /* renamed from: a */
    public int f2908a = -1;

    /* renamed from: b */
    public int f2909b = -1;

    /* renamed from: c */
    public int f2910c = -1;

    /* renamed from: f */
    public int f2913f = -1;

    /* renamed from: a */
    public void m2873a(Parcel parcel, int i9) {
        parcel.writeInt(this.f2908a);
        parcel.writeInt(this.f2909b);
        parcel.writeInt(this.f2910c);
        Object obj = this.f2911d;
        if (obj != null) {
            if (obj instanceof Serializable) {
                parcel.writeInt(2);
                parcel.writeSerializable((Serializable) this.f2911d);
            } else if (obj instanceof Parcelable) {
                parcel.writeInt(3);
                parcel.writeParcelable((Parcelable) this.f2911d, i9);
            }
        }
        if (this.f2912e == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeBundle(this.f2912e);
        }
    }

    public String toString() {
        return "APCMessage{what=" + this.f2908a + ", arg1=" + this.f2909b + ", arg2=" + this.f2910c + ", obj=" + this.f2911d + ", data=" + this.f2912e + '}';
    }

    /* renamed from: a */
    public C2774a m2872a(Parcel parcel) {
        this.f2908a = parcel.readInt();
        this.f2909b = parcel.readInt();
        this.f2910c = parcel.readInt();
        int i9 = parcel.readInt();
        if (i9 == 2) {
            this.f2911d = parcel.readSerializable();
            i9 = parcel.readInt();
        } else if (i9 == 3) {
            this.f2911d = parcel.readParcelable(getClass().getClassLoader());
            i9 = parcel.readInt();
        }
        if (i9 == 1) {
            this.f2912e = parcel.readBundle();
        }
        return this;
    }
}
