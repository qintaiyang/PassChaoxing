package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LeaveTypeParams extends BaseStatisticsDataParams {
    public static final Parcelable.Creator<LeaveTypeParams> CREATOR = new C19959a();
    private List<LeaveTypeBean> leaveTypeList;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.LeaveTypeParams$a */
    public class C19959a implements Parcelable.Creator<LeaveTypeParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LeaveTypeParams createFromParcel(Parcel source) {
            return new LeaveTypeParams(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LeaveTypeParams[] newArray(int size) {
            return new LeaveTypeParams[size];
        }
    }

    public LeaveTypeParams() {
    }

    public LeaveTypeParams(Parcel in2) {
        super(in2);
        in2.readList(this.leaveTypeList, Thread.currentThread().getContextClassLoader());
    }

    public List<LeaveTypeBean> getLeaveTypeList() {
        return this.leaveTypeList;
    }

    public List<String> getLeaveTypes() {
        List<LeaveTypeBean> list = this.leaveTypeList;
        if (list == null || list.size() == 0) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(this.leaveTypeList.size());
        Iterator<LeaveTypeBean> it = this.leaveTypeList.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getTname());
        }
        return Collections.unmodifiableList(arrayList);
    }

    @Override // com.chaoxing.mobile.office.bean.BaseStatisticsDataParams, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
        dest.writeList(this.leaveTypeList);
    }
}
