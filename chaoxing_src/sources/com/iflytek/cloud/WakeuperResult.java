package com.iflytek.cloud;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class WakeuperResult implements Parcelable {
    public static final Parcelable.Creator<WakeuperResult> CREATOR = new z895z();

    /* renamed from: a */
    private String f105910a;

    /* renamed from: b */
    private byte[] f105911b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class z895z implements Parcelable.Creator<WakeuperResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WakeuperResult createFromParcel(Parcel parcel) {
            return new WakeuperResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WakeuperResult[] newArray(int i11) {
            return new WakeuperResult[i11];
        }
    }

    public WakeuperResult(String str, byte[] bArr) {
        this(str);
        this.f105911b = bArr;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public byte[] getBuffer() {
        return this.f105911b;
    }

    public String getResultString() {
        return this.f105910a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f105910a);
    }

    public WakeuperResult(Parcel parcel) {
        this.f105910a = "";
        this.f105911b = null;
        this.f105910a = parcel.readString();
    }

    public WakeuperResult(String str) {
        this.f105910a = "";
        this.f105911b = null;
        if (str != null) {
            this.f105910a = str;
        }
    }
}
