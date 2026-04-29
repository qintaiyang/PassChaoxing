package com.chaoxing.mobile.study.home.mainpage2.video.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class VideoListData implements Parcelable {
    public static final Parcelable.Creator<VideoListData> CREATOR = new C22505a();
    private int lastPage;
    private long lastValue;
    private List<VideoItem> list;
    private int pageSize;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.video.bean.VideoListData$a */
    public class C22505a implements Parcelable.Creator<VideoListData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public VideoListData createFromParcel(Parcel in2) {
            return new VideoListData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public VideoListData[] newArray(int size) {
            return new VideoListData[size];
        }
    }

    public VideoListData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public VideoListData(Parcel in2) {
        this.lastPage = in2.readInt();
        this.pageSize = in2.readInt();
        this.lastValue = in2.readLong();
        this.list = in2.createTypedArrayList(VideoItem.CREATOR);
    }

    public int getLastPage() {
        return this.lastPage;
    }

    public long getLastValue() {
        return this.lastValue;
    }

    public List<VideoItem> getList() {
        return this.list;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public void setLastPage(int lastPage) {
        this.lastPage = lastPage;
    }

    public void setLastValue(long lastValue) {
        this.lastValue = lastValue;
    }

    public void setList(List<VideoItem> list) {
        this.list = list;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.lastPage);
        dest.writeInt(this.pageSize);
        dest.writeLong(this.lastValue);
        dest.writeTypedList(this.list);
    }
}
