package com.chaoxing.fanya.common.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class StudentMission implements Parcelable {
    public static final Parcelable.Creator<StudentMission> CREATOR = new C7422a();
    private int activeType;
    private int attendNum;
    private HashMap description;
    private String extraInfo;
    private int groupId;

    /* renamed from: id */
    private String f23570id;
    private int isLook;
    private String nameFour;
    private String nameOne;
    private String nameTwo;
    private String picUrl;
    private int releaseNum;
    private int resourceType;
    private long startTime;
    private int status;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.common.model.StudentMission$a */
    public class C7422a implements Parcelable.Creator<StudentMission> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public StudentMission createFromParcel(Parcel source) {
            return new StudentMission(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public StudentMission[] newArray(int size) {
            return new StudentMission[size];
        }
    }

    public StudentMission() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public StudentMission(Parcel in2) {
        this.attendNum = in2.readInt();
        this.startTime = in2.readLong();
        this.nameFour = in2.readString();
        this.f23570id = in2.readString();
        this.picUrl = in2.readString();
        this.status = in2.readInt();
        this.activeType = in2.readInt();
        this.description = (HashMap) in2.readSerializable();
        this.extraInfo = in2.readString();
        this.releaseNum = in2.readInt();
        this.nameOne = in2.readString();
        this.nameTwo = in2.readString();
        this.url = in2.readString();
        this.groupId = in2.readInt();
        this.isLook = in2.readInt();
        this.resourceType = in2.readInt();
    }

    public int getActiveType() {
        return this.activeType;
    }

    public int getAttendNum() {
        return this.attendNum;
    }

    public HashMap getDescription() {
        return this.description;
    }

    public String getExtraInfo() {
        return this.extraInfo;
    }

    public int getGroupId() {
        return this.groupId;
    }

    public String getId() {
        return this.f23570id;
    }

    public int getIsLook() {
        return this.isLook;
    }

    public String getNameFour() {
        return this.nameFour;
    }

    public String getNameOne() {
        return this.nameOne;
    }

    public String getNameTwo() {
        return this.nameTwo;
    }

    public String getPicUrl() {
        return this.picUrl;
    }

    public int getReleaseNum() {
        return this.releaseNum;
    }

    public int getResourceType() {
        return this.resourceType;
    }

    public Long getStartTime() {
        return Long.valueOf(this.startTime);
    }

    public int getStatus() {
        return this.status;
    }

    public String getUrl() {
        return this.url;
    }

    public void setActiveType(int activeType) {
        this.activeType = activeType;
    }

    public void setAttendNum(int attendNum) {
        this.attendNum = attendNum;
    }

    public void setDescription(HashMap description) {
        this.description = description;
    }

    public void setExtraInfo(String extraInfo) {
        this.extraInfo = extraInfo;
    }

    public void setGroupId(int groupId) {
        this.groupId = groupId;
    }

    public void setId(String id2) {
        this.f23570id = id2;
    }

    public void setIsLook(int isLook) {
        this.isLook = isLook;
    }

    public void setNameFour(String nameFour) {
        this.nameFour = nameFour;
    }

    public void setNameOne(String nameOne) {
        this.nameOne = nameOne;
    }

    public void setNameTwo(String nameTwo) {
        this.nameTwo = nameTwo;
    }

    public void setPicUrl(String picUrl) {
        this.picUrl = picUrl;
    }

    public void setReleaseNum(int releaseNum) {
        this.releaseNum = releaseNum;
    }

    public void setResourceType(int resourceType) {
        this.resourceType = resourceType;
    }

    public void setStartTime(long startTime) {
        this.startTime = startTime;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.attendNum);
        dest.writeLong(this.startTime);
        dest.writeString(this.nameFour);
        dest.writeString(this.f23570id);
        dest.writeString(this.picUrl);
        dest.writeInt(this.status);
        dest.writeInt(this.activeType);
        dest.writeSerializable(this.description);
        dest.writeString(this.extraInfo);
        dest.writeInt(this.releaseNum);
        dest.writeString(this.nameOne);
        dest.writeString(this.nameTwo);
        dest.writeString(this.url);
        dest.writeInt(this.groupId);
        dest.writeInt(this.isLook);
        dest.writeInt(this.resourceType);
    }
}
