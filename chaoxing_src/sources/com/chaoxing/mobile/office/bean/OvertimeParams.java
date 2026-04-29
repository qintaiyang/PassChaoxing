package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class OvertimeParams extends BaseStatisticsDataParams {
    public static final Parcelable.Creator<OvertimeParams> CREATOR = new C19963a();
    private List<OvertimeSsBean> overtimeList;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.OvertimeParams$a */
    public class C19963a implements Parcelable.Creator<OvertimeParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public OvertimeParams createFromParcel(Parcel source) {
            return new OvertimeParams(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public OvertimeParams[] newArray(int size) {
            return new OvertimeParams[size];
        }
    }

    public OvertimeParams() {
    }

    public OvertimeParams(Parcel in2) {
        super(in2);
        in2.readList(this.overtimeList, Thread.currentThread().getContextClassLoader());
    }

    public List<OvertimeSsBean> getOvertimeList() {
        return this.overtimeList;
    }

    @Override // com.chaoxing.mobile.office.bean.BaseStatisticsDataParams, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
        dest.writeList(this.overtimeList);
    }
}
