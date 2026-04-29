package com.iflytek.cloud;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class IdentityResult implements Parcelable {
    public static final Parcelable.Creator<IdentityResult> CREATOR = new z895z();

    /* renamed from: a */
    private String f105858a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class z895z implements Parcelable.Creator<IdentityResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public IdentityResult createFromParcel(Parcel parcel) {
            return new IdentityResult(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public IdentityResult[] newArray(int i11) {
            return new IdentityResult[i11];
        }
    }

    public /* synthetic */ IdentityResult(Parcel parcel, z895z z895zVar) {
        this(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public IdentityResult(String str) {
        this.f105858a = "";
        if (str != null) {
            this.f105858a = str;
        }
    }

    public String getResultString() {
        return this.f105858a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f105858a);
    }

    private IdentityResult(Parcel parcel) {
        this.f105858a = "";
        this.f105858a = parcel.readString();
    }
}
