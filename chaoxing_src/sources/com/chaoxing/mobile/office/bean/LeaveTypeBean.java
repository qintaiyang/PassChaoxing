package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LeaveTypeBean implements Parcelable {
    public static final Parcelable.Creator<LeaveTypeBean> CREATOR = new C19958a();
    private int calculateType;
    private int deptId;
    private int duration;

    /* renamed from: id */
    private int f73501id;
    private long inserttime;
    private int number;
    private int sorder;
    private int timeType;
    private String tname;
    private long updatetime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.LeaveTypeBean$a */
    public class C19958a implements Parcelable.Creator<LeaveTypeBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LeaveTypeBean createFromParcel(Parcel source) {
            return new LeaveTypeBean(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LeaveTypeBean[] newArray(int size) {
            return new LeaveTypeBean[size];
        }
    }

    public LeaveTypeBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LeaveTypeBean(Parcel in2) {
        this.calculateType = in2.readInt();
        this.deptId = in2.readInt();
        this.f73501id = in2.readInt();
        this.inserttime = in2.readLong();
        this.number = in2.readInt();
        this.duration = in2.readInt();
        this.sorder = in2.readInt();
        this.timeType = in2.readInt();
        this.tname = in2.readString();
        this.updatetime = in2.readLong();
    }

    public int getCalculateType() {
        return this.calculateType;
    }

    public int getDeptId() {
        return this.deptId;
    }

    public int getDuration() {
        return this.duration;
    }

    public int getId() {
        return this.f73501id;
    }

    public long getInserttime() {
        return this.inserttime;
    }

    public int getNumber() {
        return this.number;
    }

    public int getSorder() {
        return this.sorder;
    }

    public int getTimeType() {
        return this.timeType;
    }

    public String getTname() {
        return this.tname;
    }

    public long getUpdatetime() {
        return this.updatetime;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.calculateType);
        dest.writeInt(this.deptId);
        dest.writeInt(this.f73501id);
        dest.writeLong(this.inserttime);
        dest.writeInt(this.number);
        dest.writeInt(this.duration);
        dest.writeInt(this.sorder);
        dest.writeInt(this.timeType);
        dest.writeString(this.tname);
        dest.writeLong(this.updatetime);
    }
}
