package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LeaveParams extends BaseStatisticsDataParams {
    public static final Parcelable.Creator<LeaveParams> CREATOR = new C19956a();
    private List<LeaveSsBean> leaveList;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.LeaveParams$a */
    public class C19956a implements Parcelable.Creator<LeaveParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LeaveParams createFromParcel(Parcel source) {
            return new LeaveParams(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LeaveParams[] newArray(int size) {
            return new LeaveParams[size];
        }
    }

    public LeaveParams() {
    }

    public LeaveParams(Parcel in2) {
        super(in2);
        in2.readList(this.leaveList, Thread.currentThread().getContextClassLoader());
    }

    public List<LeaveSsBean> getLeaveList() {
        return this.leaveList;
    }

    @Override // com.chaoxing.mobile.office.bean.BaseStatisticsDataParams, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
        dest.writeList(this.leaveList);
    }
}
