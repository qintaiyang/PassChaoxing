package com.chaoxing.study.mine;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class QrcodeInfo implements Parcelable {
    public static final Parcelable.Creator<QrcodeInfo> CREATOR = new C24668a();
    private String expireTips;
    private String inviteCode;
    private String inviteCodeUrl;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.QrcodeInfo$a */
    public class C24668a implements Parcelable.Creator<QrcodeInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public QrcodeInfo createFromParcel(Parcel in2) {
            return new QrcodeInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public QrcodeInfo[] newArray(int size) {
            return new QrcodeInfo[size];
        }
    }

    public QrcodeInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public QrcodeInfo(Parcel in2) {
        this.inviteCode = in2.readString();
        this.inviteCodeUrl = in2.readString();
        this.expireTips = in2.readString();
    }

    public String getExpireTips() {
        return this.expireTips;
    }

    public String getInviteCode() {
        return this.inviteCode;
    }

    public String getInviteCodeUrl() {
        return this.inviteCodeUrl;
    }

    public void setExpireTips(String expireTips) {
        this.expireTips = expireTips;
    }

    public void setInviteCode(String inviteCode) {
        this.inviteCode = inviteCode;
    }

    public void setInviteCodeUrl(String inviteCodeUrl) {
        this.inviteCodeUrl = inviteCodeUrl;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.inviteCode);
        dest.writeString(this.inviteCodeUrl);
        dest.writeString(this.expireTips);
    }
}
