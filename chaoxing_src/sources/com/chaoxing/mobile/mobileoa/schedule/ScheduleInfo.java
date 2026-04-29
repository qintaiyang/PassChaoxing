package com.chaoxing.mobile.mobileoa.schedule;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ScheduleInfo implements Parcelable {
    public static final Parcelable.Creator<ScheduleInfo> CREATOR = new C17236a();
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
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.ScheduleInfo$a */
    public class C17236a implements Parcelable.Creator<ScheduleInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ScheduleInfo createFromParcel(Parcel source) {
            return new ScheduleInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ScheduleInfo[] newArray(int size) {
            return new ScheduleInfo[size];
        }
    }

    public ScheduleInfo() {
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

    public void setAccount(String account) {
        this.account = account;
    }

    public void setAttContent(String attContent) {
        this.attContent = attContent;
    }

    public void setCid(int cid) {
        this.cid = cid;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setCreattime(long creattime) {
        this.creattime = creattime;
    }

    public void setDoType(int doType) {
        this.doType = doType;
    }

    public void setDonestate(int donestate) {
        this.donestate = donestate;
    }

    public void setFlag(int flag) {
        this.flag = flag;
    }

    public void setHappentime(long happentime) {
        this.happentime = happentime;
    }

    public void setLable(String lable) {
        this.lable = lable;
    }

    public void setLableId(int lableId) {
        this.lableId = lableId;
    }

    public void setOrderposition(int orderposition) {
        this.orderposition = orderposition;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public void setPriorityname(String priorityname) {
        this.priorityname = priorityname;
    }

    public void setPrioritynew(int prioritynew) {
        this.prioritynew = prioritynew;
    }

    public void setReadstate(int readstate) {
        this.readstate = readstate;
    }

    public void setRemindState(int remindState) {
        this.remindState = remindState;
    }

    public void setRemindtime(long remindtime) {
        this.remindtime = remindtime;
    }

    public void setRemindtype(long remindtype) {
        this.remindtype = remindtype;
    }

    public void setRepeattype(int repeattype) {
        this.repeattype = repeattype;
    }

    public void setSid(int sid) {
        this.sid = sid;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setTypefrom(int typefrom) {
        this.typefrom = typefrom;
    }

    public String toString() {
        return "ScheduleInfo{cid=" + this.cid + ", sid=" + this.sid + ", remindState=" + this.remindState + ", creattime=" + this.creattime + ", happentime=" + this.happentime + ", remindtime=" + this.remindtime + ", title='" + this.title + "', content='" + this.content + "', lable='" + this.lable + "', priority=" + this.priority + ", prioritynew=" + this.prioritynew + ", priorityname='" + this.priorityname + "', remindtype=" + this.remindtype + ", repeattype=" + this.repeattype + ", donestate=" + this.donestate + ", readstate=" + this.readstate + ", orderposition=" + this.orderposition + ", account='" + this.account + "', lableId=" + this.lableId + ", typefrom=" + this.typefrom + ", attContent='" + this.attContent + "', doType=" + this.doType + ", flag=" + this.flag + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.cid);
        dest.writeInt(this.sid);
        dest.writeInt(this.remindState);
        dest.writeLong(this.creattime);
        dest.writeLong(this.happentime);
        dest.writeLong(this.remindtime);
        dest.writeString(this.title);
        dest.writeString(this.content);
        dest.writeString(this.lable);
        dest.writeInt(this.priority);
        dest.writeInt(this.prioritynew);
        dest.writeString(this.priorityname);
        dest.writeLong(this.remindtype);
        dest.writeInt(this.repeattype);
        dest.writeInt(this.donestate);
        dest.writeInt(this.readstate);
        dest.writeInt(this.orderposition);
        dest.writeString(this.account);
        dest.writeInt(this.lableId);
        dest.writeInt(this.typefrom);
        dest.writeString(this.attContent);
        dest.writeInt(this.doType);
        dest.writeInt(this.flag);
    }

    public ScheduleInfo(Parcel in2) {
        this.readstate = 0;
        this.orderposition = 0;
        this.flag = 0;
        this.cid = in2.readInt();
        this.sid = in2.readInt();
        this.remindState = in2.readInt();
        this.creattime = in2.readLong();
        this.happentime = in2.readLong();
        this.remindtime = in2.readLong();
        this.title = in2.readString();
        this.content = in2.readString();
        this.lable = in2.readString();
        this.priority = in2.readInt();
        this.prioritynew = in2.readInt();
        this.priorityname = in2.readString();
        this.remindtype = in2.readLong();
        this.repeattype = in2.readInt();
        this.donestate = in2.readInt();
        this.readstate = in2.readInt();
        this.orderposition = in2.readInt();
        this.account = in2.readString();
        this.lableId = in2.readInt();
        this.typefrom = in2.readInt();
        this.attContent = in2.readString();
        this.doType = in2.readInt();
        this.flag = in2.readInt();
    }
}
