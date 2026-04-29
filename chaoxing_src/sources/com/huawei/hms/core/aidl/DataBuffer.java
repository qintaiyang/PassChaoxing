package com.huawei.hms.core.aidl;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class DataBuffer implements Parcelable {
    public static final Parcelable.Creator<DataBuffer> CREATOR = new C27307a();
    public String URI;

    /* renamed from: a */
    private int f102888a;

    /* renamed from: b */
    private Bundle f102889b;
    public Bundle header;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.core.aidl.DataBuffer$a */
    public class C27307a implements Parcelable.Creator<DataBuffer> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DataBuffer createFromParcel(Parcel parcel) {
            return new DataBuffer(parcel, (C27307a) null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DataBuffer[] newArray(int i11) {
            return new DataBuffer[i11];
        }
    }

    public /* synthetic */ DataBuffer(Parcel parcel, C27307a c27307a) {
        this(parcel);
    }

    /* renamed from: a */
    private static ClassLoader m109765a(Class cls) {
        return cls.getClassLoader();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private DataBuffer(Parcel parcel) {
        this.header = null;
        this.f102888a = 1;
        this.f102889b = null;
        m109766a(parcel);
    }

    /* renamed from: a */
    private void m109766a(Parcel parcel) {
        this.f102888a = parcel.readInt();
        this.URI = parcel.readString();
        this.header = parcel.readBundle(m109765a(Bundle.class));
        this.f102889b = parcel.readBundle(m109765a(Bundle.class));
    }

    public DataBuffer addBody(Bundle bundle) {
        this.f102889b = bundle;
        return this;
    }

    public Bundle getBody() {
        return this.f102889b;
    }

    public int getBodySize() {
        return this.f102889b == null ? 0 : 1;
    }

    public int getProtocol() {
        return this.f102888a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        if (parcel == null) {
            return;
        }
        parcel.writeInt(this.f102888a);
        parcel.writeString(this.URI);
        parcel.writeBundle(this.header);
        parcel.writeBundle(this.f102889b);
    }

    public DataBuffer() {
        this.header = null;
        this.f102888a = 1;
        this.f102889b = null;
    }

    public DataBuffer(String str) {
        this.header = null;
        this.f102888a = 1;
        this.f102889b = null;
        this.URI = str;
    }

    public DataBuffer(String str, int i11) {
        this.header = null;
        this.f102889b = null;
        this.URI = str;
        this.f102888a = i11;
    }
}
