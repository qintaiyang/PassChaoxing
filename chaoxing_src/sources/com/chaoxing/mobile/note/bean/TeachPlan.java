package com.chaoxing.mobile.note.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class TeachPlan implements Parcelable {
    public static final Parcelable.Creator<TeachPlan> CREATOR = new C17321a();
    private String content;
    private String courseId;
    private String createrName;
    private long insertTime;
    private String puid;
    private int status;
    private String title;
    private int type;
    private long updateTime;
    private String uuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.bean.TeachPlan$a */
    public class C17321a implements Parcelable.Creator<TeachPlan> {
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

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getContent() {
        return this.content;
    }

    public String getCourseId() {
        return this.courseId;
    }

    public String getCreateName() {
        return this.createrName;
    }

    public long getInsertTime() {
        return this.insertTime;
    }

    public String getPuid() {
        return this.puid;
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

    public void setContent(String content) {
        this.content = content;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public void setCreateName(String createrName) {
        this.createrName = createrName;
    }

    public void setInsertTime(long insertTime) {
        this.insertTime = insertTime;
    }

    public void setPuid(String puid) {
        this.puid = puid;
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
        dest.writeString(this.content);
        dest.writeString(this.title);
        dest.writeString(this.courseId);
        dest.writeString(this.puid);
        dest.writeLong(this.insertTime);
        dest.writeInt(this.status);
        dest.writeInt(this.type);
        dest.writeLong(this.updateTime);
        dest.writeString(this.uuid);
        dest.writeString(this.createrName);
    }

    public TeachPlan(Parcel in2) {
        this.content = in2.readString();
        this.title = in2.readString();
        this.courseId = in2.readString();
        this.puid = in2.readString();
        this.insertTime = in2.readLong();
        this.status = in2.readInt();
        this.type = in2.readInt();
        this.updateTime = in2.readLong();
        this.uuid = in2.readString();
        this.createrName = in2.readString();
    }
}
