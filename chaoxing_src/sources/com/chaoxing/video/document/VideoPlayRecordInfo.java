package com.chaoxing.video.document;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class VideoPlayRecordInfo implements Serializable {
    private static final long serialVersionUID = 1;
    private String name;
    private int playLength;
    private String seriesId;
    private int totlaLength;
    private String videoCover;
    private int videoEpisode;
    private String videoName;

    public String getName() {
        return this.name;
    }

    public int getPlayLength() {
        return this.playLength;
    }

    public String getSeriesId() {
        return this.seriesId;
    }

    public int getTotlaLength() {
        return this.totlaLength;
    }

    public String getVideoCover() {
        return this.videoCover;
    }

    public int getVideoEpisode() {
        return this.videoEpisode;
    }

    public String getVideoName() {
        return this.videoName;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPlayLength(int playLength) {
        this.playLength = playLength;
    }

    public void setSeriesId(String videoId) {
        this.seriesId = videoId;
    }

    public void setTotlaLength(int totlaLength) {
        this.totlaLength = totlaLength;
    }

    public void setVideoCover(String videoCover) {
        this.videoCover = videoCover;
    }

    public void setVideoEpisode(int videoEpisode) {
        this.videoEpisode = videoEpisode;
    }

    public void setVideoName(String videoName) {
        this.videoName = videoName;
    }

    public String toString() {
        return "VideoPlayRecordInfo [seriesId=" + this.seriesId + ", name=" + this.name + ", videoName=" + this.videoName + ", videoEpisode=" + this.videoEpisode + ", playLength=" + this.playLength + ", totlaLength=" + this.totlaLength + ", videoCover=" + this.videoCover + "]";
    }
}
