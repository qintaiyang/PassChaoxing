package com.chaoxing.mobile.course.curriculum.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ChaoXingClass implements Parcelable {
    public static final Parcelable.Creator<ChaoXingClass> CREATOR = new C11555a();
    private String courseId;
    private String createrName;
    private long endTime;
    private String fid;

    /* renamed from: id */
    private int f39532id;
    private long insertTime;
    private int isPublic;
    private int puid;
    private String qrcode;
    private long startTime;
    private int status;
    private String title;
    private int type;
    private long updateTime;
    private String uuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.curriculum.bean.ChaoXingClass$a */
    public class C11555a implements Parcelable.Creator<ChaoXingClass> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChaoXingClass createFromParcel(Parcel in2) {
            return new ChaoXingClass(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ChaoXingClass[] newArray(int size) {
            return new ChaoXingClass[size];
        }
    }

    public ChaoXingClass() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ChaoXingClass(Parcel in2) {
        this.fid = in2.readString();
        this.qrcode = in2.readString();
        this.updateTime = in2.readLong();
        this.title = in2.readString();
        this.type = in2.readInt();
        this.uuid = in2.readString();
        this.createrName = in2.readString();
        this.insertTime = in2.readLong();
        this.puid = in2.readInt();
        this.isPublic = in2.readInt();
        this.startTime = in2.readLong();
        this.endTime = in2.readLong();
        this.f39532id = in2.readInt();
        this.courseId = in2.readString();
        this.status = in2.readInt();
    }

    public String getCourseId() {
        return this.courseId;
    }

    public String getCreaterName() {
        return this.createrName;
    }

    public long getEndTime() {
        return this.endTime;
    }

    public String getFid() {
        return this.fid;
    }

    public int getId() {
        return this.f39532id;
    }

    public long getInsertTime() {
        return this.insertTime;
    }

    public int getIsPublic() {
        return this.isPublic;
    }

    public int getPuid() {
        return this.puid;
    }

    public String getQrcode() {
        return this.qrcode;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public int getStatus() {
        return this.status;
    }

    public String getTitle() {
        return this.title;
    }

    public int getType() {
        return this.type;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public void setCreaterName(String createrName) {
        this.createrName = createrName;
    }

    public void setEndTime(long endTime) {
        this.endTime = endTime;
    }

    public void setFid(String fid) {
        this.fid = fid;
    }

    public void setId(int id2) {
        this.f39532id = id2;
    }

    public void setInsertTime(long insertTime) {
        this.insertTime = insertTime;
    }

    public void setIsPublic(int isPublic) {
        this.isPublic = isPublic;
    }

    public void setPuid(int puid) {
        this.puid = puid;
    }

    public void setQrcode(String qrcode) {
        this.qrcode = qrcode;
    }

    public void setStartTime(long startTime) {
        this.startTime = startTime;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.fid);
        dest.writeString(this.qrcode);
        dest.writeLong(this.updateTime);
        dest.writeString(this.title);
        dest.writeInt(this.type);
        dest.writeString(this.uuid);
        dest.writeString(this.createrName);
        dest.writeLong(this.insertTime);
        dest.writeInt(this.puid);
        dest.writeInt(this.isPublic);
        dest.writeLong(this.startTime);
        dest.writeLong(this.endTime);
        dest.writeInt(this.f39532id);
        dest.writeString(this.courseId);
        dest.writeInt(this.status);
    }
}
