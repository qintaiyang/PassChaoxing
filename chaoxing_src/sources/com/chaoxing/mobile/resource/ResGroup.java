package com.chaoxing.mobile.resource;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ResGroup implements Parcelable {
    public static final Parcelable.Creator<ResGroup> CREATOR = new C20880a();
    private String bbsid;
    private String createRealName;
    private long createTime;
    private String createrId;
    private String createrPuid;
    private int ctype;

    /* renamed from: id */
    private String f76677id;
    private String introduce;
    private int isFolder;
    private String logo;
    private String name;
    private String shareUrl;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResGroup$a */
    public class C20880a implements Parcelable.Creator<ResGroup> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResGroup createFromParcel(Parcel in2) {
            return new ResGroup(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ResGroup[] newArray(int size) {
            return new ResGroup[size];
        }
    }

    public ResGroup() {
        this.ctype = 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getBbsid() {
        return this.bbsid;
    }

    public String getCreateRealName() {
        return this.createRealName;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public String getCreaterId() {
        return this.createrId;
    }

    public String getCreaterPuid() {
        return this.createrPuid;
    }

    public int getCtype() {
        return this.ctype;
    }

    public String getId() {
        return this.f76677id;
    }

    public String getIntroduce() {
        return this.introduce;
    }

    public int getIsFolder() {
        return this.isFolder;
    }

    public String getLogo() {
        return this.logo;
    }

    public String getName() {
        return this.name;
    }

    public String getShareUrl() {
        return this.shareUrl;
    }

    public void setBbsid(String bbsid) {
        this.bbsid = bbsid;
    }

    public void setCreateRealName(String createRealName) {
        this.createRealName = createRealName;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public void setCreaterId(String createrId) {
        this.createrId = createrId;
    }

    public void setCreaterPuid(String createrPuid) {
        this.createrPuid = createrPuid;
    }

    public void setCtype(int ctype) {
        this.ctype = ctype;
    }

    public void setId(String id2) {
        this.f76677id = id2;
    }

    public void setIntroduce(String introduce) {
        this.introduce = introduce;
    }

    public void setIsFolder(int isFolder) {
        this.isFolder = isFolder;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setShareUrl(String shareUrl) {
        this.shareUrl = shareUrl;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f76677id);
        dest.writeString(this.bbsid);
        dest.writeString(this.name);
        dest.writeString(this.logo);
        dest.writeString(this.shareUrl);
        dest.writeString(this.createrId);
        dest.writeString(this.createrPuid);
        dest.writeString(this.createRealName);
        dest.writeLong(this.createTime);
        dest.writeInt(this.ctype);
        dest.writeString(this.introduce);
        dest.writeInt(this.isFolder);
    }

    public ResGroup(Parcel in2) {
        this.ctype = 1;
        this.f76677id = in2.readString();
        this.bbsid = in2.readString();
        this.name = in2.readString();
        this.logo = in2.readString();
        this.shareUrl = in2.readString();
        this.createrId = in2.readString();
        this.createrPuid = in2.readString();
        this.createRealName = in2.readString();
        this.createTime = in2.readLong();
        this.ctype = in2.readInt();
        this.introduce = in2.readString();
        this.isFolder = in2.readInt();
    }
}
