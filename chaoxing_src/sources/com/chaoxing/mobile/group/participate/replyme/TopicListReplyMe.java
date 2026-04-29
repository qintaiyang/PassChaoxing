package com.chaoxing.mobile.group.participate.replyme;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicListReplyMe implements Parcelable {
    public static final Parcelable.Creator<TopicListReplyMe> CREATOR = new C14242a();
    private int allCount;
    private int lastPage;
    private long lastValue;
    private List<TopicReplyMe> list;
    private int page;
    private int pageCount;
    private int pageSize;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.participate.replyme.TopicListReplyMe$a */
    public class C14242a implements Parcelable.Creator<TopicListReplyMe> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TopicListReplyMe createFromParcel(Parcel in2) {
            return new TopicListReplyMe(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TopicListReplyMe[] newArray(int size) {
            return new TopicListReplyMe[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getAllCount() {
        return this.allCount;
    }

    public int getLastPage() {
        return this.lastPage;
    }

    public long getLastValue() {
        return this.lastValue;
    }

    public List<TopicReplyMe> getList() {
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

    public void setAllCount(int allCount) {
        this.allCount = allCount;
    }

    public void setLastPage(int lastPage) {
        this.lastPage = lastPage;
    }

    public void setLastValue(long lastValue) {
        this.lastValue = lastValue;
    }

    public void setList(List<TopicReplyMe> list) {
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

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.lastPage);
        dest.writeLong(this.lastValue);
        dest.writeTypedList(this.list);
        dest.writeInt(this.pageSize);
        dest.writeInt(this.allCount);
        dest.writeInt(this.pageCount);
        dest.writeInt(this.page);
    }

    public TopicListReplyMe(Parcel in2) {
        this.lastPage = in2.readInt();
        this.lastValue = in2.readLong();
        this.list = in2.createTypedArrayList(TopicReplyMe.CREATOR);
        this.pageSize = in2.readInt();
        this.allCount = in2.readInt();
        this.pageCount = in2.readInt();
        this.page = in2.readInt();
    }
}
