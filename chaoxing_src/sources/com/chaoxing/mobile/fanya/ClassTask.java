package com.chaoxing.mobile.fanya;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ClassTask implements Parcelable {
    public static final Parcelable.Creator<ClassTask> CREATOR = new C12229a();
    private int activeType;
    private int activityTranMode;
    private String aid;
    private String createtime;
    private String extraInfo;
    private int ifReview;
    private String logo;
    private long planId;
    private String qrCodeTransfer;
    private int resourceType;
    private long sort;
    private String startends;
    private int status;
    private String title;
    private String tjTitle;
    private String typeTitle;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ClassTask$a */
    public class C12229a implements Parcelable.Creator<ClassTask> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ClassTask createFromParcel(Parcel source) {
            return new ClassTask(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ClassTask[] newArray(int size) {
            return new ClassTask[size];
        }
    }

    public ClassTask() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ClassTask(Parcel in2) {
        this.activeType = in2.readInt();
        this.tjTitle = in2.readString();
        this.logo = in2.readString();
        this.typeTitle = in2.readString();
        this.title = in2.readString();
        this.createtime = in2.readString();
        this.aid = in2.readString();
        this.status = in2.readInt();
        this.ifReview = in2.readInt();
        this.startends = in2.readString();
        this.extraInfo = in2.readString();
        this.planId = in2.readLong();
        this.sort = in2.readLong();
        this.activityTranMode = in2.readInt();
        this.qrCodeTransfer = in2.readString();
        this.resourceType = in2.readInt();
    }

    public int getActiveType() {
        return this.activeType;
    }

    public int getActivityTranMode() {
        return this.activityTranMode;
    }

    public String getAid() {
        return this.aid;
    }

    public String getCreatetime() {
        return this.createtime;
    }

    public String getExtraInfo() {
        return this.extraInfo;
    }

    public int getIfReview() {
        return this.ifReview;
    }

    public String getLogo() {
        return this.logo;
    }

    public long getPlanId() {
        return this.planId;
    }

    public String getQrCodeTransfer() {
        return this.qrCodeTransfer;
    }

    public int getResourceType() {
        return this.resourceType;
    }

    public long getSort() {
        return this.sort;
    }

    public String getStartends() {
        return this.startends;
    }

    public int getStatus() {
        return this.status;
    }

    public String getTitle() {
        return this.title;
    }

    public String getTjTitle() {
        return this.tjTitle;
    }

    public String getTypeTitle() {
        return this.typeTitle;
    }

    public void setActiveType(int activeType) {
        this.activeType = activeType;
    }

    public void setActivityTranMode(int activityTranMode) {
        this.activityTranMode = activityTranMode;
    }

    public void setAid(String aid) {
        this.aid = aid;
    }

    public void setCreatetime(String createtime) {
        this.createtime = createtime;
    }

    public void setExtraInfo(String extraInfo) {
        this.extraInfo = extraInfo;
    }

    public void setIfReview(int ifReview) {
        this.ifReview = ifReview;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public void setPlanId(long planId) {
        this.planId = planId;
    }

    public void setQrCodeTransfer(String qrCodeTransfer) {
        this.qrCodeTransfer = qrCodeTransfer;
    }

    public void setResourceType(int resourceType) {
        this.resourceType = resourceType;
    }

    public void setSort(long sort) {
        this.sort = sort;
    }

    public void setStartends(String startends) {
        this.startends = startends;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setTjTitle(String tjTitle) {
        this.tjTitle = tjTitle;
    }

    public void setTypeTitle(String typeTitle) {
        this.typeTitle = typeTitle;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.activeType);
        dest.writeString(this.tjTitle);
        dest.writeString(this.logo);
        dest.writeString(this.typeTitle);
        dest.writeString(this.title);
        dest.writeString(this.createtime);
        dest.writeString(this.aid);
        dest.writeInt(this.status);
        dest.writeInt(this.ifReview);
        dest.writeString(this.startends);
        dest.writeString(this.extraInfo);
        dest.writeLong(this.planId);
        dest.writeLong(this.sort);
        dest.writeInt(this.activityTranMode);
        dest.writeString(this.qrCodeTransfer);
        dest.writeInt(this.resourceType);
    }
}
