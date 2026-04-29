package com.chaoxing.mobile.mobileoa.schedule;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ServerLabelData implements Parcelable {
    public static final Parcelable.Creator<ServerLabelData> CREATOR = new C17247a();
    public String account;
    public int cId;
    public int clientSource;
    public String content;
    public long creatTime;
    public int doType;

    /* renamed from: id */
    public int f61630id;
    public int isDeleted;
    public String labelName;
    public long modifyTime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.ServerLabelData$a */
    public class C17247a implements Parcelable.Creator<ServerLabelData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ServerLabelData createFromParcel(Parcel source) {
            return new ServerLabelData(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ServerLabelData[] newArray(int size) {
            return new ServerLabelData[size];
        }
    }

    public ServerLabelData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ServerLabelData(Parcel in2) {
        this.account = in2.readString();
        this.cId = in2.readInt();
        this.clientSource = in2.readInt();
        this.content = in2.readString();
        this.labelName = in2.readString();
        this.creatTime = in2.readLong();
        this.doType = in2.readInt();
        this.f61630id = in2.readInt();
        this.isDeleted = in2.readInt();
        this.modifyTime = in2.readLong();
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
        return this.f61630id;
    }

    public int getIsDeleted() {
        return this.isDeleted;
    }

    public String getLabelName() {
        return this.labelName;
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
        this.f61630id = id2;
    }

    public void setIsDeleted(int isDeleted) {
        this.isDeleted = isDeleted;
    }

    public void setLabelName(String labelName) {
        this.labelName = labelName;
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
        dest.writeString(this.labelName);
        dest.writeLong(this.creatTime);
        dest.writeInt(this.doType);
        dest.writeInt(this.f61630id);
        dest.writeInt(this.isDeleted);
        dest.writeLong(this.modifyTime);
    }
}
