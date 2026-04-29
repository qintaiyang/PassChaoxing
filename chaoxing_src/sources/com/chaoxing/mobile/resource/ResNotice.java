package com.chaoxing.mobile.resource;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ResNotice implements Parcelable {
    public static final Parcelable.Creator<ResNotice> CREATOR = new C20884a();
    private String createrId;
    private String createrName;
    private String createrPuid;

    /* renamed from: id */
    private int f76678id;
    private String idCode;
    private long insertTime;
    private String logo;
    private String shareUrl;
    private int sourceType;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResNotice$a */
    public class C20884a implements Parcelable.Creator<ResNotice> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResNotice createFromParcel(Parcel source) {
            return new ResNotice(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ResNotice[] newArray(int size) {
            return new ResNotice[size];
        }
    }

    public ResNotice() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ResNotice(Parcel in2) {
        this.f76678id = in2.readInt();
        this.title = in2.readString();
        this.logo = in2.readString();
        this.idCode = in2.readString();
        this.createrId = in2.readString();
        this.createrPuid = in2.readString();
        this.createrName = in2.readString();
        this.insertTime = in2.readLong();
        this.sourceType = in2.readInt();
        this.shareUrl = in2.readString();
    }

    public String getCreaterId() {
        return this.createrId;
    }

    public String getCreaterName() {
        return this.createrName;
    }

    public String getCreaterPuid() {
        return this.createrPuid;
    }

    public int getId() {
        return this.f76678id;
    }

    public String getIdCode() {
        return this.idCode;
    }

    public long getInsertTime() {
        return this.insertTime;
    }

    public String getLogo() {
        return this.logo;
    }

    public String getShareUrl() {
        return this.shareUrl;
    }

    public int getSourceType() {
        return this.sourceType;
    }

    public String getTitle() {
        return this.title;
    }

    public void setCreaterId(String createrId) {
        this.createrId = createrId;
    }

    public void setCreaterName(String createrName) {
        this.createrName = createrName;
    }

    public void setCreaterPuid(String createrPuid) {
        this.createrPuid = createrPuid;
    }

    public void setId(int id2) {
        this.f76678id = id2;
    }

    public void setIdCode(String idCode) {
        this.idCode = idCode;
    }

    public void setInsertTime(long insertTime) {
        this.insertTime = insertTime;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public void setShareUrl(String shareUrl) {
        this.shareUrl = shareUrl;
    }

    public void setSourceType(int sourceType) {
        this.sourceType = sourceType;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.f76678id);
        dest.writeString(this.title);
        dest.writeString(this.logo);
        dest.writeString(this.idCode);
        dest.writeString(this.createrId);
        dest.writeString(this.createrPuid);
        dest.writeString(this.createrName);
        dest.writeLong(this.insertTime);
        dest.writeInt(this.sourceType);
        dest.writeString(this.shareUrl);
    }
}
