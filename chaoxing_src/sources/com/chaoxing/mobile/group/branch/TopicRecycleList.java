package com.chaoxing.mobile.group.branch;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.group.TopicRecycleInfo;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicRecycleList implements Parcelable {
    public static final Parcelable.Creator<TopicRecycleList> CREATOR = new C13951a();
    private int allCount;
    private int lastPage;
    private String lastValue;
    private List<TopicRecycleInfo> list;
    private int page;
    private int pageCount;
    private int pageSize;
    private long update_time;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRecycleList$a */
    public class C13951a implements Parcelable.Creator<TopicRecycleList> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TopicRecycleList createFromParcel(Parcel source) {
            return new TopicRecycleList(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TopicRecycleList[] newArray(int size) {
            return new TopicRecycleList[size];
        }
    }

    public TopicRecycleList() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TopicRecycleList(Parcel in2) {
        this.list = in2.createTypedArrayList(TopicRecycleInfo.CREATOR);
        this.update_time = in2.readLong();
        this.allCount = in2.readInt();
        this.pageCount = in2.readInt();
        this.page = in2.readInt();
        this.pageSize = in2.readInt();
        this.lastPage = in2.readInt();
        this.lastValue = in2.readString();
    }

    public int getAllCount() {
        return this.allCount;
    }

    public int getLastPage() {
        return this.lastPage;
    }

    public String getLastValue() {
        return this.lastValue;
    }

    public List<TopicRecycleInfo> getList() {
        return this.list;
    }

    public int getPage() {
        return this.page;
    }

    public int getPageCount() {
        return this.pageCount;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public long getUpdate_time() {
        return this.update_time;
    }

    public void setAllCount(int allCount) {
        this.allCount = allCount;
    }

    public void setLastPage(int lastPage) {
        this.lastPage = lastPage;
    }

    public void setLastValue(String lastValue) {
        this.lastValue = lastValue;
    }

    public void setList(List<TopicRecycleInfo> list) {
        this.list = list;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public void setUpdate_time(long update_time) {
        this.update_time = update_time;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.list);
        dest.writeLong(this.update_time);
        dest.writeInt(this.allCount);
        dest.writeInt(this.pageCount);
        dest.writeInt(this.page);
        dest.writeInt(this.pageSize);
        dest.writeInt(this.lastPage);
        dest.writeString(this.lastValue);
    }
}
