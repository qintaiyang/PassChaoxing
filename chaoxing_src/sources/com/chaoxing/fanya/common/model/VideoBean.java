package com.chaoxing.fanya.common.model;

import android.webkit.WebView;
import com.chaoxing.fanya.aphone.p212ui.video.VideoLineBean;
import java.io.Serializable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class VideoBean implements Serializable {
    private static final long serialVersionUID = 8614652275162450429L;
    private int duration;
    private boolean fastforward;
    private int headOffset;
    private String jobid;
    private String jsonStr;
    private String knowledgeId;
    private String objectid;
    private String otherInfo;
    private int playTime;
    private int reportTimeInterval;
    private String reportUrl;
    private String screenshot;
    private String title;
    private String url;
    private int vbegin;
    private int vend;
    private List<VideoLineBean> videoLines;
    private WebView webView;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        VideoBean videoBean = (VideoBean) obj;
        String str = this.knowledgeId;
        if (str == null) {
            if (videoBean.knowledgeId != null) {
                return false;
            }
        } else if (!str.equals(videoBean.knowledgeId)) {
            return false;
        }
        String str2 = this.objectid;
        if (str2 == null) {
            if (videoBean.objectid != null) {
                return false;
            }
        } else if (!str2.equals(videoBean.objectid)) {
            return false;
        }
        return true;
    }

    public int getDuration() {
        return this.duration;
    }

    public int getHeadOffset() {
        return this.headOffset;
    }

    public String getJobid() {
        return this.jobid;
    }

    public String getJsonStr() {
        return this.jsonStr;
    }

    public String getKnowledgeId() {
        return this.knowledgeId;
    }

    public String getObjectid() {
        return this.objectid;
    }

    public String getOtherInfo() {
        return this.otherInfo;
    }

    public int getPlayTime() {
        return this.playTime;
    }

    public int getReportTimeInterval() {
        return this.reportTimeInterval;
    }

    public String getReportUrl() {
        return this.reportUrl;
    }

    public String getScreenshot() {
        return this.screenshot;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUrl() {
        return this.url;
    }

    public int getVbegin() {
        return this.vbegin;
    }

    public int getVend() {
        return this.vend;
    }

    public List<VideoLineBean> getVideoLines() {
        return this.videoLines;
    }

    public WebView getWebView() {
        return this.webView;
    }

    public int hashCode() {
        String str = this.knowledgeId;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        String str2 = this.objectid;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public boolean isFastforward() {
        return this.fastforward;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public void setFastforward(boolean fastforward) {
        this.fastforward = fastforward;
    }

    public void setHeadOffset(int headOffset) {
        this.headOffset = headOffset;
    }

    public void setJobid(String jobid) {
        this.jobid = jobid;
    }

    public void setJsonStr(String jsonStr) {
        this.jsonStr = jsonStr;
    }

    public void setKnowledgeId(String knowledgeId) {
        this.knowledgeId = knowledgeId;
    }

    public void setObjectid(String objectid) {
        this.objectid = objectid;
    }

    public void setOtherInfo(String otherInfo) {
        this.otherInfo = otherInfo;
    }

    public void setPlayTime(int playTime) {
        this.playTime = playTime;
    }

    public void setReportTimeInterval(int reportTimeInterval) {
        this.reportTimeInterval = reportTimeInterval;
    }

    public void setReportUrl(String reportUrl) {
        this.reportUrl = reportUrl;
    }

    public void setScreenshot(String screenshot) {
        this.screenshot = screenshot;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public void setVbegin(int vbegin) {
        this.vbegin = vbegin;
    }

    public void setVend(int vend) {
        this.vend = vend;
    }

    public void setVideoLines(List<VideoLineBean> videoLines) {
        this.videoLines = videoLines;
    }

    public void setWebView(WebView webView) {
        this.webView = webView;
    }
}
