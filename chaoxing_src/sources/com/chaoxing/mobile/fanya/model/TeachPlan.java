package com.chaoxing.mobile.fanya.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TeachPlan implements Parcelable {
    public static final Parcelable.Creator<TeachPlan> CREATOR = new C12299a();
    private String aid;
    private int childFileNum;
    private String createUid;
    private String extraInfo;
    private String logo;
    private int paid;
    private int pptChildActiveNum;
    private String pptObjectId;
    private String pptUpdateTime;
    private int shareType;
    private int sort;
    private String title;
    private String tjTitle;
    private int topsign;
    private int type;
    private String typeTitle;
    private String updateTime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.model.TeachPlan$a */
    public class C12299a implements Parcelable.Creator<TeachPlan> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TeachPlan createFromParcel(Parcel in2) {
            return new TeachPlan(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TeachPlan[] newArray(int size) {
            return new TeachPlan[size];
        }
    }

    public TeachPlan() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TeachPlan(Parcel in2) {
        this.tjTitle = in2.readString();
        this.pptChildActiveNum = in2.readInt();
        this.updateTime = in2.readString();
        this.sort = in2.readInt();
        this.typeTitle = in2.readString();
        this.title = in2.readString();
        this.type = in2.readInt();
        this.shareType = in2.readInt();
        this.topsign = in2.readInt();
        this.pptUpdateTime = in2.readString();
        this.paid = in2.readInt();
        this.logo = in2.readString();
        this.aid = in2.readString();
        this.createUid = in2.readString();
        this.pptObjectId = in2.readString();
        this.extraInfo = in2.readString();
        this.childFileNum = in2.readInt();
    }

    public String getAid() {
        return this.aid;
    }

    public int getChildFileNum() {
        return this.childFileNum;
    }

    public String getCreateUid() {
        return this.createUid;
    }

    public String getExtraInfo() {
        return this.extraInfo;
    }

    public String getLogo() {
        return this.logo;
    }

    public int getPaid() {
        return this.paid;
    }

    public int getPptChildActiveNum() {
        return this.pptChildActiveNum;
    }

    public String getPptObjectId() {
        return this.pptObjectId;
    }

    public String getPptUpdateTime() {
        return this.pptUpdateTime;
    }

    public int getShareType() {
        return this.shareType;
    }

    public int getSort() {
        return this.sort;
    }

    public String getTitle() {
        return this.title;
    }

    public String getTjTitle() {
        return this.tjTitle;
    }

    public int getTopsign() {
        return this.topsign;
    }

    public int getType() {
        return this.type;
    }

    public String getTypeTitle() {
        return this.typeTitle;
    }

    public String getUpdateTime() {
        return this.updateTime;
    }

    public void setAid(String aid) {
        this.aid = aid;
    }

    public void setChildFileNum(int childFileNum) {
        this.childFileNum = childFileNum;
    }

    public void setCreateUid(String createUid) {
        this.createUid = createUid;
    }

    public void setExtraInfo(String extraInfo) {
        this.extraInfo = extraInfo;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public void setPaid(int paid) {
        this.paid = paid;
    }

    public void setPptChildActiveNum(int pptChildActiveNum) {
        this.pptChildActiveNum = pptChildActiveNum;
    }

    public void setPptObjectId(String pptObjectId) {
        this.pptObjectId = pptObjectId;
    }

    public void setPptUpdateTime(String pptUpdateTime) {
        this.pptUpdateTime = pptUpdateTime;
    }

    public void setShareType(int shareType) {
        this.shareType = shareType;
    }

    public void setSort(int sort) {
        this.sort = sort;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setTjTitle(String tjTitle) {
        this.tjTitle = tjTitle;
    }

    public void setTopsign(int topsign) {
        this.topsign = topsign;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setTypeTitle(String typeTitle) {
        this.typeTitle = typeTitle;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.tjTitle);
        dest.writeInt(this.pptChildActiveNum);
        dest.writeString(this.updateTime);
        dest.writeInt(this.sort);
        dest.writeString(this.typeTitle);
        dest.writeString(this.title);
        dest.writeInt(this.type);
        dest.writeInt(this.shareType);
        dest.writeInt(this.topsign);
        dest.writeString(this.pptUpdateTime);
        dest.writeInt(this.paid);
        dest.writeString(this.logo);
        dest.writeString(this.aid);
        dest.writeString(this.createUid);
        dest.writeString(this.pptObjectId);
        dest.writeString(this.extraInfo);
        dest.writeInt(this.childFileNum);
    }
}
