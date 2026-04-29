package com.chaoxing.mobile.user.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class Certificate implements Parcelable {
    public static final Parcelable.Creator<Certificate> CREATOR = new C22723a();
    private String certificate;
    private String icon;
    private String level;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.user.bean.Certificate$a */
    public class C22723a implements Parcelable.Creator<Certificate> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Certificate createFromParcel(Parcel parcel) {
            return new Certificate(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Certificate[] newArray(int i11) {
            return new Certificate[i11];
        }
    }

    public Certificate() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Certificate(Parcel parcel) {
        this.certificate = parcel.readString();
        this.icon = parcel.readString();
        this.level = parcel.readString();
    }

    public String getCertificate() {
        return this.certificate;
    }

    public String getIcon() {
        return this.icon;
    }

    public String getLevel() {
        return this.level;
    }

    public void setCertificate(String str) {
        this.certificate = str;
    }

    public void setIcon(String str) {
        this.icon = str;
    }

    public void setLevel(String str) {
        this.level = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeString(this.certificate);
        parcel.writeString(this.icon);
        parcel.writeString(this.level);
    }
}
