package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DailyUnPunchedPersonListBean implements Parcelable {
    public static final Parcelable.Creator<DailyUnPunchedPersonListBean> CREATOR = new C19943a();
    private int cpage;
    private int pageSize;
    private int total;
    private List<ClockUser> unpunchList;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.DailyUnPunchedPersonListBean$a */
    public class C19943a implements Parcelable.Creator<DailyUnPunchedPersonListBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DailyUnPunchedPersonListBean createFromParcel(Parcel in2) {
            return new DailyUnPunchedPersonListBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DailyUnPunchedPersonListBean[] newArray(int size) {
            return new DailyUnPunchedPersonListBean[size];
        }
    }

    public DailyUnPunchedPersonListBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DailyUnPunchedPersonListBean(Parcel in2) {
        this.total = in2.readInt();
        this.cpage = in2.readInt();
        this.pageSize = in2.readInt();
        this.unpunchList = in2.createTypedArrayList(ClockUser.CREATOR);
    }

    public int getCpage() {
        return this.cpage;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public int getTotal() {
        return this.total;
    }

    public List<ClockUser> getUnpunchList() {
        return this.unpunchList;
    }

    public void setCpage(int cpage) {
        this.cpage = cpage;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public void setUnpunchList(List<ClockUser> unpunchList) {
        this.unpunchList = unpunchList;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.total);
        dest.writeInt(this.cpage);
        dest.writeInt(this.pageSize);
        dest.writeTypedList(this.unpunchList);
    }
}
