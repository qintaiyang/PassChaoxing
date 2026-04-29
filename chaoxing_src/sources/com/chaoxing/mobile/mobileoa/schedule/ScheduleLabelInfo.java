package com.chaoxing.mobile.mobileoa.schedule;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ScheduleLabelInfo implements Parcelable {
    public static final Parcelable.Creator<ScheduleLabelInfo> CREATOR = new C17237a();
    public String account;
    public int cid;
    public long creattime;
    public int doType;
    public String labelname;
    public int sid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.ScheduleLabelInfo$a */
    public class C17237a implements Parcelable.Creator<ScheduleLabelInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ScheduleLabelInfo createFromParcel(Parcel source) {
            return new ScheduleLabelInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ScheduleLabelInfo[] newArray(int size) {
            return new ScheduleLabelInfo[size];
        }
    }

    public ScheduleLabelInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ScheduleLabelInfo(String labelName) {
        this.labelname = labelName;
    }

    public String getAccount() {
        return this.account;
    }

    public int getCid() {
        return this.cid;
    }

    public long getCreattime() {
        return this.creattime;
    }

    public int getDoType() {
        return this.doType;
    }

    public String getLabelname() {
        return this.labelname;
    }

    public int getSid() {
        return this.sid;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public void setCid(int cid) {
        this.cid = cid;
    }

    public void setCreattime(long creattime) {
        this.creattime = creattime;
    }

    public void setDoType(int doType) {
        this.doType = doType;
    }

    public void setLabelname(String labelname) {
        this.labelname = labelname;
    }

    public void setSid(int sid) {
        this.sid = sid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.cid);
        dest.writeInt(this.sid);
        dest.writeString(this.labelname);
        dest.writeLong(this.creattime);
        dest.writeString(this.account);
        dest.writeInt(this.doType);
    }

    public ScheduleLabelInfo(int cid, String labelName, long creattime, String account) {
        this.cid = cid;
        this.labelname = labelName;
        this.creattime = creattime;
        this.account = account;
    }

    public ScheduleLabelInfo(Parcel in2) {
        this.cid = in2.readInt();
        this.sid = in2.readInt();
        this.labelname = in2.readString();
        this.creattime = in2.readLong();
        this.account = in2.readString();
        this.doType = in2.readInt();
    }
}
