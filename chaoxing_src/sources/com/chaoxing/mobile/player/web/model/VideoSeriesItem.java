package com.chaoxing.mobile.player.web.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.videoplayer.model.ClarityItem;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class VideoSeriesItem implements Parcelable {
    public static final Parcelable.Creator<VideoSeriesItem> CREATOR = new C20705a();
    private String abstractInfo;
    private List<ClarityItem> clarityList;
    private String coverUrl;
    private int currentPlay;
    private String m3u8Url;
    private int moduleId;
    private int position;
    private String series;
    private String seriesId;
    private String speaker;
    private String subtitleUrl;
    private String videoId;
    private String videoName;
    private String videoUrl;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.web.model.VideoSeriesItem$a */
    public class C20705a implements Parcelable.Creator<VideoSeriesItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public VideoSeriesItem createFromParcel(Parcel in2) {
            return new VideoSeriesItem(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public VideoSeriesItem[] newArray(int size) {
            return new VideoSeriesItem[size];
        }
    }

    public VideoSeriesItem() {
        this.currentPlay = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAbstractInfo() {
        return this.abstractInfo;
    }

    public List<ClarityItem> getClarityList() {
        return this.clarityList;
    }

    public String getCoverUrl() {
        return this.coverUrl;
    }

    public int getCurrentPlay() {
        return this.currentPlay;
    }

    public String getM3u8Url() {
        return this.m3u8Url;
    }

    public int getModuleId() {
        return this.moduleId;
    }

    public String getSeries() {
        return this.series;
    }

    public String getSeriesId() {
        return this.seriesId;
    }

    public String getSpeaker() {
        return this.speaker;
    }

    public String getSubtitleUrl() {
        return this.subtitleUrl;
    }

    public String getVideoId() {
        return this.videoId;
    }

    public String getVideoName() {
        return this.videoName;
    }

    public String getVideoUrl() {
        return this.videoUrl;
    }

    public void setAbstractInfo(String abstractInfo) {
        this.abstractInfo = abstractInfo;
    }

    public void setClarityList(List<ClarityItem> clarityList) {
        this.clarityList = clarityList;
    }

    public void setCoverUrl(String coverUrl) {
        this.coverUrl = coverUrl;
    }

    public void setCurrentPlay(int currentPlay) {
        this.currentPlay = currentPlay;
    }

    public void setM3u8Url(String m3u8Url) {
        this.m3u8Url = m3u8Url;
    }

    public void setModuleId(int moduleId) {
        this.moduleId = moduleId;
    }

    public void setSeries(String series) {
        this.series = series;
    }

    public void setSeriesId(String seriesId) {
        this.seriesId = seriesId;
    }

    public void setSpeaker(String speaker) {
        this.speaker = speaker;
    }

    public void setSubtitleUrl(String subtitleUrl) {
        this.subtitleUrl = subtitleUrl;
    }

    public void setVideoId(String videoId) {
        this.videoId = videoId;
    }

    public void setVideoName(String videoName) {
        this.videoName = videoName;
    }

    public void setVideoUrl(String videoUrl) {
        this.videoUrl = videoUrl;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.videoId);
        dest.writeString(this.videoName);
        dest.writeString(this.speaker);
        dest.writeString(this.videoUrl);
        dest.writeTypedList(this.clarityList);
        dest.writeString(this.coverUrl);
        dest.writeString(this.m3u8Url);
        dest.writeString(this.seriesId);
        dest.writeString(this.series);
        dest.writeInt(this.currentPlay);
        dest.writeString(this.abstractInfo);
        dest.writeString(this.subtitleUrl);
        dest.writeInt(this.moduleId);
    }

    public VideoSeriesItem(Parcel in2) {
        this.currentPlay = 0;
        this.videoId = in2.readString();
        this.videoName = in2.readString();
        this.speaker = in2.readString();
        this.videoUrl = in2.readString();
        this.clarityList = in2.createTypedArrayList(ClarityItem.CREATOR);
        this.coverUrl = in2.readString();
        this.m3u8Url = in2.readString();
        this.seriesId = in2.readString();
        this.series = in2.readString();
        this.currentPlay = in2.readInt();
        this.abstractInfo = in2.readString();
        this.subtitleUrl = in2.readString();
        this.moduleId = in2.readInt();
    }
}
