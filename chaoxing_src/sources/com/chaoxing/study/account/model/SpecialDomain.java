package com.chaoxing.study.account.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SpecialDomain implements Parcelable {
    public static final Parcelable.Creator<SpecialDomain> CREATOR = new C24092a();
    private String domain;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.model.SpecialDomain$a */
    public class C24092a implements Parcelable.Creator<SpecialDomain> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SpecialDomain createFromParcel(Parcel parcel) {
            return new SpecialDomain(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SpecialDomain[] newArray(int i11) {
            return new SpecialDomain[i11];
        }
    }

    public SpecialDomain() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SpecialDomain(Parcel parcel) {
        this.domain = parcel.readString();
        this.url = parcel.readString();
    }

    public String getDomain() {
        return this.domain;
    }

    public String getUrl() {
        return this.url;
    }

    public void setDomain(String str) {
        this.domain = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeString(this.domain);
        parcel.writeString(this.url);
    }
}
