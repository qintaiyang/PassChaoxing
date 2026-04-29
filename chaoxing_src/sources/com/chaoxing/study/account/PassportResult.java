package com.chaoxing.study.account;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PassportResult implements Parcelable {
    public static final Parcelable.Creator<PassportResult> CREATOR = new C24051a();
    private String bindUrl;
    private String ignoreUrl;
    private String mes;
    private boolean status;
    private int type;
    private String url;
    private String webUrl;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.PassportResult$a */
    public class C24051a implements Parcelable.Creator<PassportResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PassportResult createFromParcel(Parcel parcel) {
            return new PassportResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PassportResult[] newArray(int i11) {
            return new PassportResult[i11];
        }
    }

    public PassportResult() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PassportResult(Parcel parcel) {
        this.status = parcel.readByte() != 0;
        this.mes = parcel.readString();
        this.type = parcel.readInt();
        this.url = parcel.readString();
        this.webUrl = parcel.readString();
        this.bindUrl = parcel.readString();
        this.ignoreUrl = parcel.readString();
    }

    public String getBindUrl() {
        return this.bindUrl;
    }

    public String getIgnoreUrl() {
        return this.ignoreUrl;
    }

    public String getMes() {
        return this.mes;
    }

    public int getType() {
        return this.type;
    }

    public String getUrl() {
        return this.url;
    }

    public String getWebUrl() {
        return this.webUrl;
    }

    public boolean isStatus() {
        return this.status;
    }

    public void setBindUrl(String str) {
        this.bindUrl = str;
    }

    public void setIgnoreUrl(String str) {
        this.ignoreUrl = str;
    }

    public void setMes(String str) {
        this.mes = str;
    }

    public void setStatus(boolean z11) {
        this.status = z11;
    }

    public void setType(int i11) {
        this.type = i11;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setWebUrl(String str) {
        this.webUrl = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeByte(this.status ? (byte) 1 : (byte) 0);
        parcel.writeString(this.mes);
        parcel.writeInt(this.type);
        parcel.writeString(this.url);
        parcel.writeString(this.webUrl);
        parcel.writeString(this.bindUrl);
        parcel.writeString(this.ignoreUrl);
    }
}
