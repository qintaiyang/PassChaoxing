package com.chaoxing.securitylib.cert;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class OnlineCert implements Parcelable {
    public static final Parcelable.Creator<OnlineCert> CREATOR = new C24023a();
    private String certificateExpireTime;
    private String certificateMd5;
    private String certificateUrl;
    private long certificateVersion;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.securitylib.cert.OnlineCert$a */
    public class C24023a implements Parcelable.Creator<OnlineCert> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public OnlineCert createFromParcel(Parcel parcel) {
            return new OnlineCert(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public OnlineCert[] newArray(int i11) {
            return new OnlineCert[i11];
        }
    }

    public OnlineCert() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public OnlineCert(Parcel parcel) {
        this.certificateVersion = parcel.readLong();
        this.certificateExpireTime = parcel.readString();
        this.certificateUrl = parcel.readString();
        this.certificateMd5 = parcel.readString();
    }

    public String getCertificateExpireTime() {
        return this.certificateExpireTime;
    }

    public String getCertificateMd5() {
        return this.certificateMd5;
    }

    public String getCertificateUrl() {
        return this.certificateUrl;
    }

    public long getCertificateVersion() {
        return this.certificateVersion;
    }

    public void setCertificateExpireTime(String str) {
        this.certificateExpireTime = str;
    }

    public void setCertificateMd5(String str) {
        this.certificateMd5 = str;
    }

    public void setCertificateUrl(String str) {
        this.certificateUrl = str;
    }

    public void setCertificateVersion(long j11) {
        this.certificateVersion = j11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeLong(this.certificateVersion);
        parcel.writeString(this.certificateExpireTime);
        parcel.writeString(this.certificateUrl);
        parcel.writeString(this.certificateMd5);
    }
}
