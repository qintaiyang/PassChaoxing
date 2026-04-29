package com.chaoxing.mobile.group.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupAdMapBean implements Parcelable {
    public static final Parcelable.Creator<GroupAdMapBean> CREATOR = new C13687a();
    private String activeLink;
    private String activeLinkAPP;
    private int appImgHeight;
    private String appImgUrl;
    private int appImgWidth;
    private String bbsid;
    private long createTime;
    private long createrPuid;

    /* renamed from: id */
    private int f46916id;
    private int moduleType;
    private int onlineOrNot;
    private int pcImgHeight;
    private String pcImgUrl;
    private int pcImgWidth;
    private int sortValue;
    private String title;
    private long updateTime;
    private String uuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.GroupAdMapBean$a */
    public class C13687a implements Parcelable.Creator<GroupAdMapBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public GroupAdMapBean createFromParcel(Parcel in2) {
            return new GroupAdMapBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public GroupAdMapBean[] newArray(int size) {
            return new GroupAdMapBean[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getActiveLink() {
        return this.activeLink;
    }

    public String getActiveLinkAPP() {
        return this.activeLinkAPP;
    }

    public int getAppImgHeight() {
        return this.appImgHeight;
    }

    public String getAppImgUrl() {
        return this.appImgUrl;
    }

    public int getAppImgWidth() {
        return this.appImgWidth;
    }

    public String getBbsid() {
        return this.bbsid;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public long getCreaterPuid() {
        return this.createrPuid;
    }

    public int getId() {
        return this.f46916id;
    }

    public int getModuleType() {
        return this.moduleType;
    }

    public int getOnlineOrNot() {
        return this.onlineOrNot;
    }

    public int getPcImgHeight() {
        return this.pcImgHeight;
    }

    public String getPcImgUrl() {
        return this.pcImgUrl;
    }

    public int getPcImgWidth() {
        return this.pcImgWidth;
    }

    public int getSortValue() {
        return this.sortValue;
    }

    public String getTitle() {
        return this.title;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setActiveLink(String activeLink) {
        this.activeLink = activeLink;
    }

    public void setActiveLinkAPP(String activeLinkAPP) {
        this.activeLinkAPP = activeLinkAPP;
    }

    public void setAppImgHeight(int appImgHeight) {
        this.appImgHeight = appImgHeight;
    }

    public void setAppImgUrl(String appImgUrl) {
        this.appImgUrl = appImgUrl;
    }

    public void setAppImgWidth(int appImgWidth) {
        this.appImgWidth = appImgWidth;
    }

    public void setBbsid(String bbsid) {
        this.bbsid = bbsid;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public void setCreaterPuid(long createrPuid) {
        this.createrPuid = createrPuid;
    }

    public void setId(int id2) {
        this.f46916id = id2;
    }

    public void setModuleType(int moduleType) {
        this.moduleType = moduleType;
    }

    public void setOnlineOrNot(int onlineOrNot) {
        this.onlineOrNot = onlineOrNot;
    }

    public void setPcImgHeight(int pcImgHeight) {
        this.pcImgHeight = pcImgHeight;
    }

    public void setPcImgUrl(String pcImgUrl) {
        this.pcImgUrl = pcImgUrl;
    }

    public void setPcImgWidth(int pcImgWidth) {
        this.pcImgWidth = pcImgWidth;
    }

    public void setSortValue(int sortValue) {
        this.sortValue = sortValue;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.activeLink);
        dest.writeString(this.activeLinkAPP);
        dest.writeInt(this.appImgHeight);
        dest.writeString(this.appImgUrl);
        dest.writeInt(this.appImgWidth);
        dest.writeString(this.bbsid);
        dest.writeLong(this.createTime);
        dest.writeLong(this.createrPuid);
        dest.writeInt(this.f46916id);
        dest.writeInt(this.moduleType);
        dest.writeInt(this.onlineOrNot);
        dest.writeInt(this.pcImgHeight);
        dest.writeString(this.pcImgUrl);
        dest.writeInt(this.pcImgWidth);
        dest.writeInt(this.sortValue);
        dest.writeString(this.title);
        dest.writeLong(this.updateTime);
        dest.writeString(this.uuid);
    }

    public GroupAdMapBean(Parcel in2) {
        this.activeLink = in2.readString();
        this.activeLinkAPP = in2.readString();
        this.appImgHeight = in2.readInt();
        this.appImgUrl = in2.readString();
        this.appImgWidth = in2.readInt();
        this.bbsid = in2.readString();
        this.createTime = in2.readLong();
        this.createrPuid = in2.readLong();
        this.f46916id = in2.readInt();
        this.moduleType = in2.readInt();
        this.onlineOrNot = in2.readInt();
        this.pcImgHeight = in2.readInt();
        this.pcImgUrl = in2.readString();
        this.pcImgWidth = in2.readInt();
        this.sortValue = in2.readInt();
        this.title = in2.readString();
        this.updateTime = in2.readLong();
        this.uuid = in2.readString();
    }
}
