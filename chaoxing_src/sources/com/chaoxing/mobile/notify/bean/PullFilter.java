package com.chaoxing.mobile.notify.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PullFilter implements Parcelable {
    public static final Parcelable.Creator<PullFilter> CREATOR = new C19050a();
    private int lastPage;
    private int lastValue;
    private List<NoticeFilter> list;
    private int pageSize;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.bean.PullFilter$a */
    public class C19050a implements Parcelable.Creator<PullFilter> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PullFilter createFromParcel(Parcel source) {
            return new PullFilter(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PullFilter[] newArray(int size) {
            return new PullFilter[size];
        }
    }

    public PullFilter() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PullFilter(Parcel in2) {
        this.lastPage = in2.readInt();
        this.pageSize = in2.readInt();
        this.list = in2.createTypedArrayList(NoticeFilter.CREATOR);
        this.lastValue = in2.readInt();
    }

    public int getLastPage() {
        return this.lastPage;
    }

    public int getLastValue() {
        return this.lastValue;
    }

    public List<NoticeFilter> getList() {
        return this.list;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public void setLastPage(int lastPage) {
        this.lastPage = lastPage;
    }

    public void setLastValue(int lastValue) {
        this.lastValue = lastValue;
    }

    public void setList(List<NoticeFilter> list) {
        this.list = list;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.lastPage);
        dest.writeInt(this.pageSize);
        dest.writeTypedList(this.list);
        dest.writeInt(this.lastValue);
    }
}
