package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AbsentParams extends BaseStatisticsDataParams {
    public static final Parcelable.Creator<AbsentParams> CREATOR = new C19931a();
    private List<BaseStatisticsBean> noAttendList;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.AbsentParams$a */
    public class C19931a implements Parcelable.Creator<AbsentParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbsentParams createFromParcel(Parcel source) {
            return new AbsentParams(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AbsentParams[] newArray(int size) {
            return new AbsentParams[size];
        }
    }

    public AbsentParams() {
    }

    public AbsentParams(Parcel in2) {
        super(in2);
        in2.readList(this.noAttendList, Thread.currentThread().getContextClassLoader());
    }

    public List<BaseStatisticsBean> getNoAttendList() {
        return this.noAttendList;
    }

    public void setNoAttendList(List<BaseStatisticsBean> noAttendList) {
        this.noAttendList = noAttendList;
    }

    @Override // com.chaoxing.mobile.office.bean.BaseStatisticsDataParams, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
        dest.writeList(this.noAttendList);
    }
}
