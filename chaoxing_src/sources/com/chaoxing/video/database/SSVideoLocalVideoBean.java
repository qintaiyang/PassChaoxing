package com.chaoxing.video.database;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SSVideoLocalVideoBean implements Serializable {
    public static final int DOWNLOAD_STATUS_COMPLETE = 0;
    public static final int DOWNLOAD_STATUS_DOWNLOADING = 1;
    public static final int DOWNLOAD_STATUS_NULL = -1;
    public static final int DOWNLOAD_STATUS_PAUSED = 2;
    public static final int DOWNLOAD_STATUS_WAITING = 3;
    private static final long serialVersionUID = 1;
    private String abstracts;
    private String cateId;
    private String cateName;
    private String coverName;
    private Integer downloadProgress;
    private Integer downloadStatus = -1;
    private String fileName;
    private int moduleId;
    private String remoteCoverUrl;
    private String remoteFileUrl;
    private String seriesId;
    private String speaker;
    private Integer videoFileLength;
    private String videoId;
    private String videoLocalPath;
    private String videoName;

    public SSVideoLocalVideoBean() {
    }

    public boolean equals(Object o11) {
        if (o11 instanceof SSVideoLocalVideoBean) {
            return this.videoId.equals(((SSVideoLocalVideoBean) o11).getVideoId());
        }
        return false;
    }

    public String getAbstracts() {
        return this.abstracts;
    }

    public String getCateId() {
        return this.cateId;
    }

    public String getCateName() {
        return this.cateName;
    }

    public String getCoverName() {
        return this.coverName;
    }

    public Integer getDownloadProgress() {
        return this.downloadProgress;
    }

    public Integer getDownloadStatus() {
        return this.downloadStatus;
    }

    public Integer getFileLength() {
        return this.videoFileLength;
    }

    public String getFileName() {
        return this.fileName;
    }

    public String getLocalPath() {
        return this.videoLocalPath;
    }

    public int getModuleId() {
        return this.moduleId;
    }

    public String getRemoteCoverUrl() {
        return this.remoteCoverUrl;
    }

    public String getRemoteFileUrl() {
        return this.remoteFileUrl;
    }

    public String getSeriesId() {
        return this.seriesId;
    }

    public String getSpeaker() {
        return this.speaker;
    }

    public String getVideoId() {
        return this.videoId;
    }

    public String getVideoName() {
        return this.videoName;
    }

    public int hashCode() {
        return this.videoId.hashCode();
    }

    public void setAbstracts(String abstracts) {
        this.abstracts = abstracts;
    }

    public void setCateId(String cateId) {
        this.cateId = cateId;
    }

    public void setCateName(String cateName) {
        this.cateName = cateName;
    }

    public void setCoverName(String coverName) {
        this.coverName = coverName;
    }

    public void setFileName(String videoFileName) {
        this.fileName = videoFileName;
    }

    public void setLocalPath(String videoLocalPath) {
        this.videoLocalPath = videoLocalPath;
    }

    public void setModuleId(int moduleId) {
        this.moduleId = moduleId;
    }

    public void setRemoteCoverUrl(String videoDownloadRemoteCoverUrl) {
        this.remoteCoverUrl = videoDownloadRemoteCoverUrl;
    }

    public void setRemoteFileUrl(String videoDownloadRemoteFileUrl) {
        this.remoteFileUrl = videoDownloadRemoteFileUrl;
    }

    public void setSeriesId(String seriesId) {
        this.seriesId = seriesId;
    }

    public void setSpeaker(String speaker) {
        this.speaker = speaker;
    }

    public void setVideoId(String videoId) {
        this.videoId = videoId;
    }

    public void setVideoName(String videoName) {
        this.videoName = videoName;
    }

    public SSVideoLocalVideoBean(SSVideoPlayListBean playListBean) {
        if (playListBean.getStrVideoId() != null) {
            this.videoId = playListBean.getStrVideoId();
        }
        if (playListBean.getStrVideoName() != null) {
            this.videoName = playListBean.getStrVideoName();
        }
        if (playListBean.getStrSpeaker() != null) {
            this.speaker = playListBean.getStrSpeaker();
        }
        if (playListBean.getStrCateId() != null) {
            this.cateId = playListBean.getStrCateId();
        }
        if (playListBean.getStrCateName() != null) {
            this.cateName = playListBean.getStrCateName();
        }
        if (playListBean.getStrCoverName() != null) {
            this.coverName = playListBean.getStrCoverName();
        }
        if (playListBean.getStrVideoFileName() != null) {
            this.fileName = playListBean.getStrVideoFileName();
        }
        if (playListBean.getStrVideoLocalPath() != null) {
            this.videoLocalPath = playListBean.getStrVideoLocalPath();
        }
        if (playListBean.getStrRemoteCoverUrl() != null) {
            this.remoteCoverUrl = playListBean.getStrRemoteCoverUrl();
        }
        if (playListBean.getStrVideoRemoteUrl() != null) {
            this.remoteFileUrl = playListBean.getStrVideoRemoteUrl();
        }
        if (playListBean.getStrAbstract() != null) {
            this.abstracts = playListBean.getStrAbstract();
        }
        this.seriesId = playListBean.getStrSeriesId();
    }

    public void setDownloadProgress(int videoDownloadProgress) {
        this.downloadProgress = Integer.valueOf(videoDownloadProgress);
    }

    public void setDownloadStatus(int videoDownloadStatus) {
        this.downloadStatus = Integer.valueOf(videoDownloadStatus);
    }

    public void setFileLength(int videoFileLength) {
        this.videoFileLength = Integer.valueOf(videoFileLength);
    }
}
