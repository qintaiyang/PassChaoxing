package com.chaoxing.video.database;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SSVideoPlayListBean implements Serializable {
    public static final int TYPE_EXTERNAL = 2;
    public static final int TYPE_LOCAL = 0;
    public static final int TYPE_ONLINE = 1;
    private static final long serialVersionUID = 1;
    private int lastPlay;
    private int lastProgress;
    private int moduleId;
    private String strAbstract;
    private String strCateId;
    private String strCateName;
    private String strCoverName;
    private String strDate;
    private String strM3u8Url;
    private String strPlayTimes;
    private String strRemoteCoverUrl;
    private String strScore;
    private String strScoreCount;
    private String strSeriesId;
    private String strSpeaker;
    private String strVideoFileName;
    private String strVideoId;
    private String strVideoLocalPath;
    private String strVideoName;
    private String strVideoRemoteUrl;
    private int totalCount;
    private Integer nCurrentPlayTime = 0;
    private Integer nVideoType = 0;
    private Integer nCurrentPlay = 0;

    public SSVideoPlayListBean() {
    }

    public int getLastPlay() {
        return this.lastPlay;
    }

    public int getLastProgress() {
        return this.lastProgress;
    }

    public int getModuleId() {
        return this.moduleId;
    }

    public String getStrAbstract() {
        return this.strAbstract;
    }

    public String getStrCateId() {
        return this.strCateId;
    }

    public String getStrCateName() {
        return this.strCateName;
    }

    public String getStrCoverName() {
        return this.strCoverName;
    }

    public String getStrDate() {
        return this.strDate;
    }

    public String getStrM3u8Url() {
        return this.strM3u8Url;
    }

    public String getStrPlayTimes() {
        return this.strPlayTimes;
    }

    public String getStrRemoteCoverUrl() {
        return this.strRemoteCoverUrl;
    }

    public String getStrScore() {
        return this.strScore;
    }

    public String getStrScoreCount() {
        return this.strScoreCount;
    }

    public String getStrSeriesId() {
        return this.strSeriesId;
    }

    public String getStrSpeaker() {
        return this.strSpeaker;
    }

    public String getStrVideoFileName() {
        return this.strVideoFileName;
    }

    public String getStrVideoId() {
        return this.strVideoId;
    }

    public String getStrVideoLocalPath() {
        return this.strVideoLocalPath;
    }

    public String getStrVideoName() {
        return this.strVideoName;
    }

    public String getStrVideoRemoteUrl() {
        return this.strVideoRemoteUrl;
    }

    public int getTotalCount() {
        return this.totalCount;
    }

    public Integer getnCurrentPlay() {
        return this.nCurrentPlay;
    }

    public Integer getnCurrentPlayTime() {
        return this.nCurrentPlayTime;
    }

    public Integer getnVideoType() {
        return this.nVideoType;
    }

    public void setLastPlay(int lastPlay) {
        this.lastPlay = lastPlay;
    }

    public void setLastProgress(int lastProgress) {
        this.lastProgress = lastProgress;
    }

    public void setModuleId(int moduleId) {
        this.moduleId = moduleId;
    }

    public void setStrAbstract(String strAbstract) {
        this.strAbstract = strAbstract;
    }

    public void setStrCateId(String strCateId) {
        this.strCateId = strCateId;
    }

    public void setStrCateName(String strCateName) {
        this.strCateName = strCateName;
    }

    public void setStrCoverName(String strCoverName) {
        this.strCoverName = strCoverName;
    }

    public void setStrDate(String strDate) {
        this.strDate = strDate;
    }

    public void setStrM3u8Url(String strM3u8Url) {
        this.strM3u8Url = strM3u8Url;
    }

    public void setStrPlayTimes(String strPlayTimes) {
        this.strPlayTimes = strPlayTimes;
    }

    public void setStrRemoteCoverUrl(String strRemoteCoverUrl) {
        this.strRemoteCoverUrl = strRemoteCoverUrl;
    }

    public void setStrScore(String strScore) {
        this.strScore = strScore;
    }

    public void setStrScoreCount(String strScoreCount) {
        this.strScoreCount = strScoreCount;
    }

    public void setStrSeriesId(String strSeriesId) {
        this.strSeriesId = strSeriesId;
    }

    public void setStrSpeaker(String strSpeaker) {
        this.strSpeaker = strSpeaker;
    }

    public void setStrVideoFileName(String strVideoFileName) {
        this.strVideoFileName = strVideoFileName;
    }

    public void setStrVideoId(String strVideoId) {
        this.strVideoId = strVideoId;
    }

    public void setStrVideoLocalPath(String strVideoLocalPath) {
        this.strVideoLocalPath = strVideoLocalPath;
    }

    public void setStrVideoName(String strVideoName) {
        this.strVideoName = strVideoName;
    }

    public void setStrVideoRemoteUrl(String strVideoRemoteUrl) {
        this.strVideoRemoteUrl = strVideoRemoteUrl;
    }

    public void setTotalCount(int totalCount) {
        this.totalCount = totalCount;
    }

    public void setnCurrentPlay(int nCurrentPlay) {
        this.nCurrentPlay = Integer.valueOf(nCurrentPlay);
    }

    public void setnCurrentPlayTime(int nCurrentPlayTime) {
        this.nCurrentPlayTime = Integer.valueOf(nCurrentPlayTime);
    }

    public void setnVideoType(int nVideoType) {
        this.nVideoType = Integer.valueOf(nVideoType);
    }

    public SSVideoPlayListBean(SSVideoLocalVideoBean localVideoBean) {
        if (localVideoBean.getVideoId() != null) {
            this.strVideoId = localVideoBean.getVideoId();
        }
        if (localVideoBean.getVideoName() != null) {
            this.strVideoName = localVideoBean.getVideoName();
        }
        if (localVideoBean.getSpeaker() != null) {
            this.strSpeaker = localVideoBean.getSpeaker();
        }
        if (localVideoBean.getCoverName() != null) {
            this.strCoverName = localVideoBean.getCoverName();
        }
        if (localVideoBean.getCateId() != null) {
            this.strCateId = localVideoBean.getCateId();
        }
        if (localVideoBean.getCateName() != null) {
            this.strCateName = localVideoBean.getCateName();
        }
        if (localVideoBean.getFileName() != null) {
            this.strVideoFileName = localVideoBean.getFileName();
        }
        this.strVideoLocalPath = localVideoBean.getLocalPath();
        this.strVideoRemoteUrl = localVideoBean.getRemoteFileUrl();
        this.strRemoteCoverUrl = localVideoBean.getRemoteCoverUrl();
        this.strAbstract = localVideoBean.getAbstracts();
        this.moduleId = localVideoBean.getModuleId();
    }
}
