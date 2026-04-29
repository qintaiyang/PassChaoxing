package com.chaoxing.mobile.player.course.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.webkit.WebView;
import com.chaoxing.fanya.aphone.p212ui.video.VideoLineBean;
import com.chaoxing.mobile.attachment.Attachment;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CourseVideo implements Parcelable {
    public static final Parcelable.Creator<CourseVideo> CREATOR = new C20564a();
    public static String SP_KEY_OFFSET_VERSION = "offset_version";
    public static String SP_NAME_COURSE_VIDEO = "course_video";
    private int aiVideoInterpretation;
    private String aid;
    private String belongschoolid;
    private String captureConfig;
    private String cardId;
    private String chapterVideoTranslate;
    private String clazzId;
    private String courseId;
    private String cpi;
    private int danmu;
    private String doubleSpeed;
    private int duration;
    private String faceRecConfig;
    private boolean fastforward;
    private int headOffset;
    private int headOffsetVersion;
    private String initDataUrl;
    private String jobid;
    private String jsonStr;
    private String knowledgeId;
    private MarkData markData;
    private String mid;
    private String objectid;
    private String otherInfo;
    private int playTime;
    private int reportTimeInterval;
    private String reportUrl;

    /* renamed from: rt */
    private double f75640rt;
    private String screenshot;
    private int showAiAssistant;
    private int showVideoWaterMark;
    private String title;
    private String url;
    private int vbegin;
    private int vend;
    private int videoAutoPlay;
    private List<VideoLineBean> videoLines;
    private Attachment videoNoteAttachment;
    private transient WebView webView;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.model.CourseVideo$a */
    public class C20564a implements Parcelable.Creator<CourseVideo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CourseVideo createFromParcel(Parcel in2) {
            return new CourseVideo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CourseVideo[] newArray(int size) {
            return new CourseVideo[size];
        }
    }

    public CourseVideo() {
        this.headOffsetVersion = 0;
        this.showVideoWaterMark = 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getAiVideoInterpretation() {
        return this.aiVideoInterpretation;
    }

    public String getAid() {
        return this.aid;
    }

    public String getBelongschoolid() {
        return this.belongschoolid;
    }

    public String getCaptureConfig() {
        return this.captureConfig;
    }

    public String getCardId() {
        return this.cardId;
    }

    public String getChapterVideoTranslate() {
        return this.chapterVideoTranslate;
    }

    public String getClazzId() {
        return this.clazzId;
    }

    public String getCourseId() {
        return this.courseId;
    }

    public String getCpi() {
        return this.cpi;
    }

    public int getDanmu() {
        return this.danmu;
    }

    public String getDoubleSpeed() {
        return this.doubleSpeed;
    }

    public int getDuration() {
        return this.duration;
    }

    public String getFaceRecConfig() {
        return this.faceRecConfig;
    }

    public int getHeadOffset() {
        return this.headOffset;
    }

    public int getHeadOffsetVersion() {
        return this.headOffsetVersion;
    }

    public String getInitDataUrl() {
        return this.initDataUrl;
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

    public MarkData getMarkData() {
        return this.markData;
    }

    public String getMid() {
        return this.mid;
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

    public double getRt() {
        return this.f75640rt;
    }

    public String getScreenshot() {
        return this.screenshot;
    }

    public int getShowAiAssistant() {
        return this.showAiAssistant;
    }

    public int getShowVideoWaterMark() {
        return this.showVideoWaterMark;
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

    public int getVideoAutoPlay() {
        return this.videoAutoPlay;
    }

    public List<VideoLineBean> getVideoLines() {
        return this.videoLines;
    }

    public Attachment getVideoNoteAttachment() {
        return this.videoNoteAttachment;
    }

    public WebView getWebView() {
        return this.webView;
    }

    public boolean isFastforward() {
        return this.fastforward;
    }

    public void setAiVideoInterpretation(int aiVideoInterpretation) {
        this.aiVideoInterpretation = aiVideoInterpretation;
    }

    public void setAid(String aid) {
        this.aid = aid;
    }

    public void setBelongschoolid(String belongschoolid) {
        this.belongschoolid = belongschoolid;
    }

    public void setCaptureConfig(String captureConfig) {
        this.captureConfig = captureConfig;
    }

    public void setCardId(String cardId) {
        this.cardId = cardId;
    }

    public void setChapterVideoTranslate(String chapterVideoTranslate) {
        this.chapterVideoTranslate = chapterVideoTranslate;
    }

    public void setClazzId(String clazzId) {
        this.clazzId = clazzId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public void setCpi(String cpi) {
        this.cpi = cpi;
    }

    public void setDanmu(int danmu) {
        this.danmu = danmu;
    }

    public void setDoubleSpeed(String doubleSpeed) {
        this.doubleSpeed = doubleSpeed;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public void setFaceRecConfig(String faceRecConfig) {
        this.faceRecConfig = faceRecConfig;
    }

    public void setFastforward(boolean fastforward) {
        this.fastforward = fastforward;
    }

    public void setHeadOffset(int headOffset) {
        this.headOffset = headOffset;
    }

    public void setHeadOffsetVersion(int headOffsetVersion) {
        this.headOffsetVersion = headOffsetVersion;
    }

    public void setInitDataUrl(String initDataUrl) {
        this.initDataUrl = initDataUrl;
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

    public void setMarkData(MarkData markData) {
        this.markData = markData;
    }

    public void setMid(String mid) {
        this.mid = mid;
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

    public void setRt(double rt2) {
        this.f75640rt = rt2;
    }

    public void setScreenshot(String screenshot) {
        this.screenshot = screenshot;
    }

    public void setShowAiAssistant(int showAiAssistant) {
        this.showAiAssistant = showAiAssistant;
    }

    public void setShowVideoWaterMark(int showVideoWaterMark) {
        this.showVideoWaterMark = showVideoWaterMark;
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

    public void setVideoAutoPlay(int videoAutoPlay) {
        this.videoAutoPlay = videoAutoPlay;
    }

    public void setVideoLines(List<VideoLineBean> videoLines) {
        this.videoLines = videoLines;
    }

    public void setVideoNoteAttachment(Attachment videoNoteAttachment) {
        this.videoNoteAttachment = videoNoteAttachment;
    }

    public void setWebView(WebView webView) {
        this.webView = webView;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.url);
        parcel.writeString(this.screenshot);
        parcel.writeInt(this.duration);
        parcel.writeInt(this.vbegin);
        parcel.writeInt(this.vend);
        parcel.writeByte(this.fastforward ? (byte) 1 : (byte) 0);
        parcel.writeString(this.objectid);
        parcel.writeString(this.jobid);
        parcel.writeInt(this.reportTimeInterval);
        parcel.writeString(this.reportUrl);
        parcel.writeInt(this.playTime);
        parcel.writeInt(this.headOffset);
        parcel.writeInt(this.headOffsetVersion);
        parcel.writeString(this.courseId);
        parcel.writeString(this.clazzId);
        parcel.writeString(this.knowledgeId);
        parcel.writeString(this.title);
        parcel.writeString(this.jsonStr);
        parcel.writeString(this.otherInfo);
        parcel.writeString(this.mid);
        parcel.writeString(this.initDataUrl);
        parcel.writeDouble(this.f75640rt);
        parcel.writeString(this.doubleSpeed);
        parcel.writeString(this.captureConfig);
        parcel.writeString(this.faceRecConfig);
        parcel.writeString(this.chapterVideoTranslate);
        parcel.writeString(this.cardId);
        parcel.writeString(this.cpi);
        parcel.writeString(this.aid);
        parcel.writeInt(this.videoAutoPlay);
        parcel.writeParcelable(this.markData, i11);
        parcel.writeInt(this.showVideoWaterMark);
        parcel.writeParcelable(this.videoNoteAttachment, i11);
        parcel.writeInt(this.danmu);
        parcel.writeInt(this.showAiAssistant);
        parcel.writeInt(this.aiVideoInterpretation);
        parcel.writeString(this.belongschoolid);
    }

    public CourseVideo(Parcel in2) {
        this.headOffsetVersion = 0;
        this.showVideoWaterMark = 1;
        this.url = in2.readString();
        this.screenshot = in2.readString();
        this.duration = in2.readInt();
        this.vbegin = in2.readInt();
        this.vend = in2.readInt();
        this.fastforward = in2.readByte() != 0;
        this.objectid = in2.readString();
        this.jobid = in2.readString();
        this.reportTimeInterval = in2.readInt();
        this.reportUrl = in2.readString();
        this.playTime = in2.readInt();
        this.headOffset = in2.readInt();
        this.headOffsetVersion = in2.readInt();
        this.courseId = in2.readString();
        this.clazzId = in2.readString();
        this.knowledgeId = in2.readString();
        this.title = in2.readString();
        this.jsonStr = in2.readString();
        this.otherInfo = in2.readString();
        this.mid = in2.readString();
        this.initDataUrl = in2.readString();
        this.f75640rt = in2.readDouble();
        this.doubleSpeed = in2.readString();
        this.captureConfig = in2.readString();
        this.faceRecConfig = in2.readString();
        this.chapterVideoTranslate = in2.readString();
        this.cardId = in2.readString();
        this.cpi = in2.readString();
        this.aid = in2.readString();
        this.videoAutoPlay = in2.readInt();
        this.markData = (MarkData) in2.readParcelable(MarkData.class.getClassLoader());
        this.showVideoWaterMark = in2.readInt();
        this.videoNoteAttachment = (Attachment) in2.readParcelable(Attachment.class.getClassLoader());
        this.danmu = in2.readInt();
        this.showAiAssistant = in2.readInt();
        this.aiVideoInterpretation = in2.readInt();
        this.belongschoolid = in2.readString();
    }
}
