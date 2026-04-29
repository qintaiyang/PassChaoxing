package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class OutParams extends BaseStatisticsDataParams {
    public static final Parcelable.Creator<OutParams> CREATOR = new C19962a();
    private List<OutSsBean> goOutList;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.OutParams$a */
    public class C19962a implements Parcelable.Creator<OutParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public OutParams createFromParcel(Parcel source) {
            return new OutParams(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public OutParams[] newArray(int size) {
            return new OutParams[size];
        }
    }

    public OutParams() {
    }

    public OutParams(Parcel in2) {
        super(in2);
        in2.readList(this.goOutList, Thread.currentThread().getContextClassLoader());
    }

    public List<OutSsBean> getGoOutList() {
        return this.goOutList;
    }

    @Override // com.chaoxing.mobile.office.bean.BaseStatisticsDataParams, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
        dest.writeList(this.goOutList);
    }
}
