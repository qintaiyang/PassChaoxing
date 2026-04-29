package com.chaoxing.mobile.study.home.mainpage2.video.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class VideoLabelData implements Parcelable {
    public static final Parcelable.Creator<VideoLabelData> CREATOR = new C22504a();
    private List<VideoLabel> list;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.video.bean.VideoLabelData$a */
    public class C22504a implements Parcelable.Creator<VideoLabelData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public VideoLabelData createFromParcel(Parcel in2) {
            return new VideoLabelData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public VideoLabelData[] newArray(int size) {
            return new VideoLabelData[size];
        }
    }

    public VideoLabelData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public VideoLabelData(Parcel in2) {
        this.list = in2.createTypedArrayList(VideoLabel.CREATOR);
    }

    public List<VideoLabel> getList() {
        return this.list;
    }

    public void setList(List<VideoLabel> list) {
        this.list = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.list);
    }
}
