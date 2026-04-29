package com.chaoxing.mobile.player.resource.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.player.web.model.VideoSeriesInfo;
import com.chaoxing.mobile.player.web.model.VideoSeriesItem;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class VideoData implements Parcelable {
    public static final Parcelable.Creator<VideoData> CREATOR = new C20674a();
    private List<VideoSeriesItem> itemList;
    private int result;
    private VideoSeriesInfo video;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.resource.model.VideoData$a */
    public class C20674a implements Parcelable.Creator<VideoData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public VideoData createFromParcel(Parcel in2) {
            return new VideoData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public VideoData[] newArray(int size) {
            return new VideoData[size];
        }
    }

    public VideoData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public VideoData(Parcel in2) {
        this.result = in2.readInt();
        this.video = (VideoSeriesInfo) in2.readParcelable(VideoSeriesInfo.class.getClassLoader());
        this.itemList = in2.createTypedArrayList(VideoSeriesItem.CREATOR);
    }

    public List<VideoSeriesItem> getItemList() {
        return this.itemList;
    }

    public int getResult() {
        return this.result;
    }

    public VideoSeriesInfo getVideo() {
        return this.video;
    }

    public void setItemList(List<VideoSeriesItem> itemList) {
        this.itemList = itemList;
    }

    public void setResult(int result) {
        this.result = result;
    }

    public void setVideo(VideoSeriesInfo video) {
        this.video = video;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.result);
        dest.writeParcelable(this.video, flags);
        dest.writeTypedList(this.itemList);
    }
}
