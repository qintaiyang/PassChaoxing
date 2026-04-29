package com.chaoxing.mobile.player.web.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class VideoSeriesExtendInfo extends VideoSeriesInfo {
    public static final Parcelable.Creator<VideoSeriesExtendInfo> CREATOR = new C20703a();
    private String chapterId;
    private String from;
    private int type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.web.model.VideoSeriesExtendInfo$a */
    public class C20703a implements Parcelable.Creator<VideoSeriesExtendInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public VideoSeriesExtendInfo createFromParcel(Parcel in2) {
            return new VideoSeriesExtendInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public VideoSeriesExtendInfo[] newArray(int size) {
            return new VideoSeriesExtendInfo[size];
        }
    }

    public VideoSeriesExtendInfo() {
    }

    @Override // com.chaoxing.mobile.player.web.model.VideoSeriesInfo, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public VideoSeriesExtendInfo(Parcel in2) {
        this.type = in2.readInt();
        this.chapterId = in2.readString();
        this.from = in2.readString();
    }

    public String getChapterId() {
        return this.chapterId;
    }

    public String getFrom() {
        return this.from;
    }

    public int getType() {
        return this.type;
    }

    public void setChapterId(String chapterId) {
        this.chapterId = chapterId;
    }

    public void setFrom(String from) {
        this.from = from;
    }

    public void setType(int type) {
        this.type = type;
    }

    @Override // com.chaoxing.mobile.player.web.model.VideoSeriesInfo, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.type);
        dest.writeString(this.chapterId);
        dest.writeString(this.from);
    }
}
