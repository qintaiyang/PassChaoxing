package com.chaoxing.mobile.mobileoa.schedule;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ServerScheduleData implements Parcelable {
    public static final Parcelable.Creator<ServerScheduleData> CREATOR = new C17248a();
    public String account;
    public int cId;
    public int clientSource;
    public String content;
    public long creatTime;
    public int doType;

    /* renamed from: id */
    public int f61631id;
    public int isDeleted;
    public int isFinished;
    public long modifyTime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.ServerScheduleData$a */
    public class C17248a implements Parcelable.Creator<ServerScheduleData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ServerScheduleData createFromParcel(Parcel source) {
            return new ServerScheduleData(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ServerScheduleData[] newArray(int size) {
            return new ServerScheduleData[size];
        }
    }

    public ServerScheduleData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ServerScheduleData(Parcel in2) {
        this.account = in2.readString();
        this.cId = in2.readInt();
        this.clientSource = in2.readInt();
        this.content = in2.readString();
        this.creatTime = in2.readLong();
        this.doType = in2.readInt();
        this.f61631id = in2.readInt();
        this.isDeleted = in2.readInt();
        this.modifyTime = in2.readLong();
        this.isFinished = in2.readInt();
    }

    public String getAccount() {
        return this.account;
    }

    public int getClientSource() {
        return this.clientSource;
    }

    public String getContent() {
        return this.content;
    }

    public long getCreatTime() {
        return this.creatTime;
    }

    public int getDoType() {
        return this.doType;
    }

    public int getId() {
        return this.f61631id;
    }

    public int getIsDeleted() {
        return this.isDeleted;
    }

    public int getIsFinished() {
        return this.isFinished;
    }

    public long getModifyTime() {
        return this.modifyTime;
    }

    public int getcId() {
        return this.cId;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public void setClientSource(int clientSource) {
        this.clientSource = clientSource;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setCreatTime(long creatTime) {
        this.creatTime = creatTime;
    }

    public void setDoType(int doType) {
        this.doType = doType;
    }

    public void setId(int id2) {
        this.f61631id = id2;
    }

    public void setIsDeleted(int isDeleted) {
        this.isDeleted = isDeleted;
    }

    public void setIsFinished(int isFinished) {
        this.isFinished = isFinished;
    }

    public void setModifyTime(long modifyTime) {
        this.modifyTime = modifyTime;
    }

    public void setcId(int cId) {
        this.cId = cId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.account);
        dest.writeInt(this.cId);
        dest.writeInt(this.clientSource);
        dest.writeString(this.content);
        dest.writeLong(this.creatTime);
        dest.writeInt(this.doType);
        dest.writeInt(this.f61631id);
        dest.writeInt(this.isDeleted);
        dest.writeLong(this.modifyTime);
        dest.writeInt(this.isFinished);
    }
}
