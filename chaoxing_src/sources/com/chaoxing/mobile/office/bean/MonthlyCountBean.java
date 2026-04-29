package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MonthlyCountBean implements Parcelable {
    public static final Parcelable.Creator<MonthlyCountBean> CREATOR = new C19961a();
    private int attendCount;
    private List<CountDateBean> dailyCounts;
    private int earlyCount;
    private int goOutCount;
    private int goOutTotalCount;
    private int lateCount;
    private int leaveCount;
    private int overtimeCount;
    private int overtimeTotalCount;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.MonthlyCountBean$a */
    public class C19961a implements Parcelable.Creator<MonthlyCountBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MonthlyCountBean createFromParcel(Parcel in2) {
            return new MonthlyCountBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MonthlyCountBean[] newArray(int size) {
            return new MonthlyCountBean[size];
        }
    }

    public MonthlyCountBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MonthlyCountBean(Parcel in2) {
        this.leaveCount = in2.readInt();
        this.attendCount = in2.readInt();
        this.goOutCount = in2.readInt();
        this.overtimeCount = in2.readInt();
        this.dailyCounts = in2.createTypedArrayList(CountDateBean.CREATOR);
        this.goOutTotalCount = in2.readInt();
        this.overtimeTotalCount = in2.readInt();
        this.lateCount = in2.readInt();
        this.earlyCount = in2.readInt();
    }

    public int getAttendCount() {
        return this.attendCount;
    }

    public List<CountDateBean> getDailyCounts() {
        return this.dailyCounts;
    }

    public int getEarlyCount() {
        return this.earlyCount;
    }

    public int getGoOutCount() {
        return this.goOutCount;
    }

    public int getGoOutTotalCount() {
        return this.goOutTotalCount;
    }

    public int getLateCount() {
        return this.lateCount;
    }

    public int getLeaveCount() {
        return this.leaveCount;
    }

    public int getOvertimeCount() {
        return this.overtimeCount;
    }

    public int getOvertimeTotalCount() {
        return this.overtimeTotalCount;
    }

    public void setEarlyCount(int earlyCount) {
        this.earlyCount = earlyCount;
    }

    public void setLateCount(int lateCount) {
        this.lateCount = lateCount;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.leaveCount);
        dest.writeInt(this.attendCount);
        dest.writeInt(this.goOutCount);
        dest.writeInt(this.overtimeCount);
        dest.writeTypedList(this.dailyCounts);
        dest.writeInt(this.goOutTotalCount);
        dest.writeInt(this.overtimeTotalCount);
        dest.writeInt(this.lateCount);
        dest.writeInt(this.earlyCount);
    }
}
