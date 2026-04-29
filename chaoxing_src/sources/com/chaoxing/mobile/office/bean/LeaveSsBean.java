package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LeaveSsBean extends BaseStatisticsBean {
    public static final Parcelable.Creator<LeaveSsBean> CREATOR = new C19957a();

    /* renamed from: am */
    private int f73499am;
    private String leaveType;
    private int leaveTypeId;

    /* renamed from: pm */
    private int f73500pm;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.LeaveSsBean$a */
    public class C19957a implements Parcelable.Creator<LeaveSsBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LeaveSsBean createFromParcel(Parcel source) {
            return new LeaveSsBean(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LeaveSsBean[] newArray(int size) {
            return new LeaveSsBean[size];
        }
    }

    public LeaveSsBean() {
    }

    public LeaveSsBean(Parcel in2) {
        super(in2);
        this.leaveType = in2.readString();
        this.leaveTypeId = in2.readInt();
        this.f73499am = in2.readInt();
        this.f73500pm = in2.readInt();
    }

    public int getAm() {
        return this.f73499am;
    }

    public String getLeaveType() {
        return this.leaveType;
    }

    public int getLeaveTypeId() {
        return this.leaveTypeId;
    }

    public int getPm() {
        return this.f73500pm;
    }

    @Override // com.chaoxing.mobile.office.bean.BaseStatisticsBean, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
        dest.writeString(this.leaveType);
        dest.writeInt(this.leaveTypeId);
        dest.writeInt(this.f73499am);
        dest.writeInt(this.f73500pm);
    }
}
