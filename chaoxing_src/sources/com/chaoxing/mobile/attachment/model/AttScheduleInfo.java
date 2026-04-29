package com.chaoxing.mobile.attachment.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttScheduleInfo implements Parcelable {
    public static final Parcelable.Creator<AttScheduleInfo> CREATOR = new C8325a();
    public String account;
    public String attContent;
    public int cid;
    public String content;
    public long creattime;
    public int doType;
    public int donestate;
    public int flag;
    public long happentime;
    public String lable;
    public int lableId;
    public int orderposition;
    public int priority;
    public String priorityname;
    public int prioritynew;
    public int readstate;
    public int remindState;
    public long remindtime;
    public long remindtype;
    public int repeattype;
    public int sid;
    public String title;
    public int typefrom;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.model.AttScheduleInfo$a */
    public class C8325a implements Parcelable.Creator<AttScheduleInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttScheduleInfo createFromParcel(Parcel parcel) {
            return new AttScheduleInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttScheduleInfo[] newArray(int i11) {
            return new AttScheduleInfo[i11];
        }
    }

    public AttScheduleInfo() {
        this.readstate = 0;
        this.orderposition = 0;
        this.flag = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAccount() {
        return this.account;
    }

    public String getAttContent() {
        return this.attContent;
    }

    public int getCid() {
        return this.cid;
    }

    public String getContent() {
        return this.content;
    }

    public long getCreattime() {
        return this.creattime;
    }

    public int getDoType() {
        return this.doType;
    }

    public int getDonestate() {
        return this.donestate;
    }

    public int getFlag() {
        return this.flag;
    }

    public long getHappentime() {
        return this.happentime;
    }

    public String getLable() {
        return this.lable;
    }

    public int getLableId() {
        return this.lableId;
    }

    public int getOrderposition() {
        return this.orderposition;
    }

    public int getPriority() {
        return this.priority;
    }

    public String getPriorityname() {
        return this.priorityname;
    }

    public int getPrioritynew() {
        return this.prioritynew;
    }

    public int getReadstate() {
        return this.readstate;
    }

    public int getRemindState() {
        return this.remindState;
    }

    public long getRemindtime() {
        return this.remindtime;
    }

    public long getRemindtype() {
        return this.remindtype;
    }

    public int getRepeattype() {
        return this.repeattype;
    }

    public int getSid() {
        return this.sid;
    }

    public String getTitle() {
        return this.title;
    }

    public int getTypefrom() {
        return this.typefrom;
    }

    public void setAccount(String str) {
        this.account = str;
    }

    public void setAttContent(String str) {
        this.attContent = str;
    }

    public void setCid(int i11) {
        this.cid = i11;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setCreattime(long j11) {
        this.creattime = j11;
    }

    public void setDoType(int i11) {
        this.doType = i11;
    }

    public void setDonestate(int i11) {
        this.donestate = i11;
    }

    public void setFlag(int i11) {
        this.flag = i11;
    }

    public void setHappentime(long j11) {
        this.happentime = j11;
    }

    public void setLable(String str) {
        this.lable = str;
    }

    public void setLableId(int i11) {
        this.lableId = i11;
    }

    public void setOrderposition(int i11) {
        this.orderposition = i11;
    }

    public void setPriority(int i11) {
        this.priority = i11;
    }

    public void setPriorityname(String str) {
        this.priorityname = str;
    }

    public void setPrioritynew(int i11) {
        this.prioritynew = i11;
    }

    public void setReadstate(int i11) {
        this.readstate = i11;
    }

    public void setRemindState(int i11) {
        this.remindState = i11;
    }

    public void setRemindtime(long j11) {
        this.remindtime = j11;
    }

    public void setRemindtype(long j11) {
        this.remindtype = j11;
    }

    public void setRepeattype(int i11) {
        this.repeattype = i11;
    }

    public void setSid(int i11) {
        this.sid = i11;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setTypefrom(int i11) {
        this.typefrom = i11;
    }

    public String toString() {
        return "ScheduleInfo{cid=" + this.cid + ", sid=" + this.sid + ", remindState=" + this.remindState + ", creattime=" + this.creattime + ", happentime=" + this.happentime + ", remindtime=" + this.remindtime + ", title='" + this.title + "', content='" + this.content + "', lable='" + this.lable + "', priority=" + this.priority + ", prioritynew=" + this.prioritynew + ", priorityname='" + this.priorityname + "', remindtype=" + this.remindtype + ", repeattype=" + this.repeattype + ", donestate=" + this.donestate + ", readstate=" + this.readstate + ", orderposition=" + this.orderposition + ", account='" + this.account + "', lableId=" + this.lableId + ", typefrom=" + this.typefrom + ", attContent='" + this.attContent + "', doType=" + this.doType + ", flag=" + this.flag + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.cid);
        parcel.writeInt(this.sid);
        parcel.writeInt(this.remindState);
        parcel.writeLong(this.creattime);
        parcel.writeLong(this.happentime);
        parcel.writeLong(this.remindtime);
        parcel.writeString(this.title);
        parcel.writeString(this.content);
        parcel.writeString(this.lable);
        parcel.writeInt(this.priority);
        parcel.writeInt(this.prioritynew);
        parcel.writeString(this.priorityname);
        parcel.writeLong(this.remindtype);
        parcel.writeInt(this.repeattype);
        parcel.writeInt(this.donestate);
        parcel.writeInt(this.readstate);
        parcel.writeInt(this.orderposition);
        parcel.writeString(this.account);
        parcel.writeInt(this.lableId);
        parcel.writeInt(this.typefrom);
        parcel.writeString(this.attContent);
        parcel.writeInt(this.doType);
        parcel.writeInt(this.flag);
    }

    public AttScheduleInfo(Parcel parcel) {
        this.readstate = 0;
        this.orderposition = 0;
        this.flag = 0;
        this.cid = parcel.readInt();
        this.sid = parcel.readInt();
        this.remindState = parcel.readInt();
        this.creattime = parcel.readLong();
        this.happentime = parcel.readLong();
        this.remindtime = parcel.readLong();
        this.title = parcel.readString();
        this.content = parcel.readString();
        this.lable = parcel.readString();
        this.priority = parcel.readInt();
        this.prioritynew = parcel.readInt();
        this.priorityname = parcel.readString();
        this.remindtype = parcel.readLong();
        this.repeattype = parcel.readInt();
        this.donestate = parcel.readInt();
        this.readstate = parcel.readInt();
        this.orderposition = parcel.readInt();
        this.account = parcel.readString();
        this.lableId = parcel.readInt();
        this.typefrom = parcel.readInt();
        this.attContent = parcel.readString();
        this.doType = parcel.readInt();
        this.flag = parcel.readInt();
    }
}
