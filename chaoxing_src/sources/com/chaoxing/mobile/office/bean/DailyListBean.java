package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DailyListBean implements Parcelable {
    public static final Parcelable.Creator<DailyListBean> CREATOR = new C19942a();
    private int cpage;
    private int pageSize;
    private List<PunchRecord> punchList;
    private int total;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.DailyListBean$a */
    public class C19942a implements Parcelable.Creator<DailyListBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DailyListBean createFromParcel(Parcel in2) {
            return new DailyListBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DailyListBean[] newArray(int size) {
            return new DailyListBean[size];
        }
    }

    public DailyListBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DailyListBean(Parcel in2) {
        this.total = in2.readInt();
        this.cpage = in2.readInt();
        this.pageSize = in2.readInt();
        this.punchList = in2.createTypedArrayList(PunchRecord.CREATOR);
    }

    public int getCpage() {
        return this.cpage;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public List<PunchRecord> getPunchList() {
        return this.punchList;
    }

    public int getTotal() {
        return this.total;
    }

    public void setCpage(int cpage) {
        this.cpage = cpage;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public void setPunchList(List<PunchRecord> punchList) {
        this.punchList = punchList;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.total);
        dest.writeInt(this.cpage);
        dest.writeInt(this.pageSize);
        dest.writeTypedList(this.punchList);
    }
}
