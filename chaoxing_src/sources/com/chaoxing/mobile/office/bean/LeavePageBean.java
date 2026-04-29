package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LeavePageBean extends BaseStatisticsDataParams {
    public static final Parcelable.Creator<LeavePageBean> CREATOR = new C19955a();
    private List<LeaveBean> userList;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.LeavePageBean$a */
    public class C19955a implements Parcelable.Creator<LeavePageBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LeavePageBean createFromParcel(Parcel in2) {
            return new LeavePageBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LeavePageBean[] newArray(int size) {
            return new LeavePageBean[size];
        }
    }

    public LeavePageBean() {
    }

    public LeavePageBean(Parcel in2) {
        super(in2);
        this.userList = in2.createTypedArrayList(LeaveBean.CREATOR);
    }

    public List<LeaveBean> getUserList() {
        return this.userList;
    }

    @Override // com.chaoxing.mobile.office.bean.BaseStatisticsDataParams, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
        dest.writeTypedList(this.userList);
    }
}
