package com.chaoxing.mobile.group.participate.ireply;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicListReply implements Parcelable {
    public static final Parcelable.Creator<TopicListReply> CREATOR = new C14230a();
    private int allCount;
    private int lastPage;
    private String lastValue;
    private List<TopicIReply> list;
    private int page;
    private int pageCount;
    private int pageSize;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.participate.ireply.TopicListReply$a */
    public class C14230a implements Parcelable.Creator<TopicListReply> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TopicListReply createFromParcel(Parcel in2) {
            return new TopicListReply(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TopicListReply[] newArray(int size) {
            return new TopicListReply[size];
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

    public String getLastValue() {
        return this.lastValue;
    }

    public List<TopicIReply> getList() {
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

    public void setLastValue(String lastValue) {
        this.lastValue = lastValue;
    }

    public void setList(List<TopicIReply> list) {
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
        dest.writeString(this.lastValue);
        dest.writeTypedList(this.list);
        dest.writeInt(this.pageSize);
        dest.writeInt(this.allCount);
        dest.writeInt(this.pageCount);
        dest.writeInt(this.page);
    }

    public TopicListReply(Parcel in2) {
        this.lastPage = in2.readInt();
        this.lastValue = in2.readString();
        this.list = in2.createTypedArrayList(TopicIReply.CREATOR);
        this.pageSize = in2.readInt();
        this.allCount = in2.readInt();
        this.pageCount = in2.readInt();
        this.page = in2.readInt();
    }
}
