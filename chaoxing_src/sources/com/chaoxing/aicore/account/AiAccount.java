package com.chaoxing.aicore.account;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAccount implements Parcelable {
    public static final Parcelable.Creator<AiAccount> CREATOR = new C5670a();
    private String avatar;
    private int copyRight;
    private String fid;
    private int industry;
    private String uid;
    private String userName;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.account.AiAccount$a */
    public class C5670a implements Parcelable.Creator<AiAccount> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiAccount createFromParcel(Parcel in2) {
            return new AiAccount(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AiAccount[] newArray(int size) {
            return new AiAccount[size];
        }
    }

    public AiAccount() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AiAccount(Parcel in2) {
        this.uid = in2.readString();
        this.fid = in2.readString();
        this.avatar = in2.readString();
        this.userName = in2.readString();
        this.copyRight = in2.readInt();
        this.industry = in2.readInt();
    }

    public String getAvatar() {
        return this.avatar;
    }

    public int getCopyRight() {
        return this.copyRight;
    }

    public String getFid() {
        return this.fid;
    }

    public int getIndustry() {
        return this.industry;
    }

    public String getUid() {
        return this.uid;
    }

    public String getUserName() {
        return this.userName;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public void setCopyRight(int copyRight) {
        this.copyRight = copyRight;
    }

    public void setFid(String fid) {
        this.fid = fid;
    }

    public void setIndustry(int industry) {
        this.industry = industry;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.uid);
        dest.writeString(this.fid);
        dest.writeString(this.avatar);
        dest.writeString(this.userName);
        dest.writeInt(this.copyRight);
        dest.writeInt(this.industry);
    }
}
