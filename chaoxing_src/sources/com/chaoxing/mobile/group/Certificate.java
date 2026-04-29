package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class Certificate implements Parcelable {
    public static final Parcelable.Creator<Certificate> CREATOR = new C13493a();
    private String certificate;
    private String icon;
    private String level;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.Certificate$a */
    public class C13493a implements Parcelable.Creator<Certificate> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Certificate createFromParcel(Parcel in2) {
            return new Certificate(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Certificate[] newArray(int size) {
            return new Certificate[size];
        }
    }

    public Certificate() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Certificate(Parcel in2) {
        this.certificate = in2.readString();
        this.icon = in2.readString();
        this.level = in2.readString();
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

    public void setCertificate(String certificate) {
        this.certificate = certificate;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.certificate);
        dest.writeString(this.icon);
        dest.writeString(this.level);
    }
}
