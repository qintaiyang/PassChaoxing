package com.chaoxing.mobile.webapp;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ToolInfo implements Parcelable {
    public static final Parcelable.Creator<ToolInfo> CREATOR = new C22872a();
    private int albumShowType;
    private int audioType;
    private int camera;
    private int cameraQuality;
    private int canSelectFile;
    private int captureType;
    private List<String> cataInfoList;
    private String clazzId;
    private String clazzName;
    private int clickRecord;
    private double compressQuality;
    private String courseId;
    private String courseName;
    private String enLogo;
    private String enTitle;
    private int folderEnable;
    private int from;
    public int isMirror;
    private int isSelectRes;
    private int isSelectSuke;
    private String logo;
    private int maxImageCount;
    private int maxSelectLimitCount;
    private int maxSize;
    private int maxVideoDuration;
    private String option;
    private int optionType;
    private long pptFolderId;
    private int saveGallery;
    private int show;
    private int showType;
    private List<String> supports;
    private String title;
    private int titleClick;
    private int toolbarType;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.ToolInfo$a */
    public class C22872a implements Parcelable.Creator<ToolInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ToolInfo createFromParcel(Parcel in2) {
            return new ToolInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ToolInfo[] newArray(int size) {
            return new ToolInfo[size];
        }
    }

    public ToolInfo() {
        this.from = 0;
        this.folderEnable = 1;
        this.titleClick = 0;
        this.maxSize = 10;
        this.supports = new ArrayList();
        this.isSelectSuke = -1;
        this.isSelectRes = -1;
        this.cataInfoList = new ArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getAlbumShowType() {
        return this.albumShowType;
    }

    public int getAudioType() {
        return this.audioType;
    }

    public int getCamera() {
        return this.camera;
    }

    public int getCameraQuality() {
        return this.cameraQuality;
    }

    public int getCanSelectFile() {
        return this.canSelectFile;
    }

    public int getCaptureType() {
        return this.captureType;
    }

    public List<String> getCataInfoList() {
        return this.cataInfoList;
    }

    public String getClazzId() {
        return this.clazzId;
    }

    public String getClazzName() {
        return this.clazzName;
    }

    public int getClickRecord() {
        return this.clickRecord;
    }

    public double getCompressQuality() {
        return this.compressQuality;
    }

    public String getCourseId() {
        return this.courseId;
    }

    public String getCourseName() {
        return this.courseName;
    }

    public String getEnLogo() {
        return this.enLogo;
    }

    public String getEnTitle() {
        return this.enTitle;
    }

    public int getFolderEnable() {
        return this.folderEnable;
    }

    public int getFrom() {
        return this.from;
    }

    public int getIsMirror() {
        return this.isMirror;
    }

    public int getIsSelectRes() {
        return this.isSelectRes;
    }

    public int getIsSelectSuke() {
        return this.isSelectSuke;
    }

    public String getLogo() {
        return this.logo;
    }

    public int getMaxImageCount() {
        return this.maxImageCount;
    }

    public int getMaxSelectLimitCount() {
        return this.maxSelectLimitCount;
    }

    public int getMaxSize() {
        return this.maxSize;
    }

    public int getMaxVideoDuration() {
        return this.maxVideoDuration;
    }

    public String getOption() {
        return this.option;
    }

    public int getOptionType() {
        return this.optionType;
    }

    public long getPptFolderId() {
        return this.pptFolderId;
    }

    public int getSaveGallery() {
        return this.saveGallery;
    }

    public int getShow() {
        return this.show;
    }

    public int getShowType() {
        return this.showType;
    }

    public List<String> getSupports() {
        return this.supports;
    }

    public String getTitle() {
        return this.title;
    }

    public int getTitleClick() {
        return this.titleClick;
    }

    public int getToolbarType() {
        return this.toolbarType;
    }

    public String getUrl() {
        return this.url;
    }

    public void setAlbumShowType(int albumShowType) {
        this.albumShowType = albumShowType;
    }

    public void setAudioType(int audioType) {
        this.audioType = audioType;
    }

    public void setCamera(int camera) {
        this.camera = camera;
    }

    public void setCameraQuality(int cameraQuality) {
        this.cameraQuality = cameraQuality;
    }

    public void setCanSelectFile(int canSelectFile) {
        this.canSelectFile = canSelectFile;
    }

    public void setCaptureType(int captureType) {
        this.captureType = captureType;
    }

    public void setCataInfoList(List<String> cataInfoList) {
        this.cataInfoList = cataInfoList;
    }

    public void setClazzId(String clazzId) {
        this.clazzId = clazzId;
    }

    public void setClazzName(String clazzName) {
        this.clazzName = clazzName;
    }

    public void setClickRecord(int clickRecord) {
        this.clickRecord = clickRecord;
    }

    public void setCompressQuality(double compressQuality) {
        this.compressQuality = compressQuality;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void setEnLogo(String enLogo) {
        this.enLogo = enLogo;
    }

    public void setEnTitle(String enTitle) {
        this.enTitle = enTitle;
    }

    public void setFolderEnable(int folderEnable) {
        this.folderEnable = folderEnable;
    }

    public void setFrom(int from) {
        this.from = from;
    }

    public void setIsMirror(int isMirror) {
        this.isMirror = isMirror;
    }

    public void setIsSelectRes(int isSelectRes) {
        this.isSelectRes = isSelectRes;
    }

    public void setIsSelectSuke(int isSelectSuke) {
        this.isSelectSuke = isSelectSuke;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public void setMaxImageCount(int maxImageCount) {
        this.maxImageCount = maxImageCount;
    }

    public void setMaxSelectLimitCount(int maxSelectLimitCount) {
        this.maxSelectLimitCount = maxSelectLimitCount;
    }

    public void setMaxSize(int maxSize) {
        this.maxSize = maxSize;
    }

    public void setMaxVideoDuration(int maxVideoDuration) {
        this.maxVideoDuration = maxVideoDuration;
    }

    public void setOption(String option) {
        this.option = option;
    }

    public void setOptionType(int optionType) {
        this.optionType = optionType;
    }

    public void setPptFolderId(long pptFolderId) {
        this.pptFolderId = pptFolderId;
    }

    public void setSaveGallery(int saveGallery) {
        this.saveGallery = saveGallery;
    }

    public void setShow(int show) {
        this.show = show;
    }

    public void setShowType(int showType) {
        this.showType = showType;
    }

    public void setSupports(List<String> supports) {
        this.supports = supports;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setTitleClick(int titleClick) {
        this.titleClick = titleClick;
    }

    public void setToolbarType(int toolbarType) {
        this.toolbarType = toolbarType;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.camera);
        dest.writeInt(this.clickRecord);
        dest.writeInt(this.captureType);
        dest.writeInt(this.maxVideoDuration);
        dest.writeInt(this.albumShowType);
        dest.writeInt(this.maxSelectLimitCount);
        dest.writeInt(this.maxImageCount);
        dest.writeInt(this.cameraQuality);
        dest.writeInt(this.saveGallery);
        dest.writeDouble(this.compressQuality);
        dest.writeInt(this.from);
        dest.writeString(this.title);
        dest.writeString(this.enTitle);
        dest.writeString(this.logo);
        dest.writeString(this.enLogo);
        dest.writeString(this.url);
        dest.writeString(this.option);
        dest.writeInt(this.toolbarType);
        dest.writeInt(this.folderEnable);
        dest.writeInt(this.titleClick);
        dest.writeInt(this.maxSize);
        dest.writeInt(this.showType);
        dest.writeStringList(this.supports);
        dest.writeInt(this.show);
        dest.writeString(this.courseName);
        dest.writeString(this.courseId);
        dest.writeString(this.clazzName);
        dest.writeString(this.clazzId);
        dest.writeInt(this.isSelectSuke);
        dest.writeInt(this.isSelectRes);
        dest.writeStringList(this.cataInfoList);
        dest.writeInt(this.optionType);
        dest.writeInt(this.canSelectFile);
        dest.writeInt(this.audioType);
        dest.writeInt(this.isMirror);
        dest.writeLong(this.pptFolderId);
    }

    public ToolInfo(Parcel in2) {
        this.from = 0;
        this.folderEnable = 1;
        this.titleClick = 0;
        this.maxSize = 10;
        this.supports = new ArrayList();
        this.isSelectSuke = -1;
        this.isSelectRes = -1;
        this.cataInfoList = new ArrayList();
        this.camera = in2.readInt();
        this.clickRecord = in2.readInt();
        this.captureType = in2.readInt();
        this.maxVideoDuration = in2.readInt();
        this.albumShowType = in2.readInt();
        this.maxSelectLimitCount = in2.readInt();
        this.maxImageCount = in2.readInt();
        this.cameraQuality = in2.readInt();
        this.saveGallery = in2.readInt();
        this.compressQuality = in2.readDouble();
        this.from = in2.readInt();
        this.title = in2.readString();
        this.enTitle = in2.readString();
        this.logo = in2.readString();
        this.enLogo = in2.readString();
        this.url = in2.readString();
        this.option = in2.readString();
        this.toolbarType = in2.readInt();
        this.folderEnable = in2.readInt();
        this.titleClick = in2.readInt();
        this.maxSize = in2.readInt();
        this.showType = in2.readInt();
        this.supports = in2.createStringArrayList();
        this.show = in2.readInt();
        this.courseName = in2.readString();
        this.courseId = in2.readString();
        this.clazzName = in2.readString();
        this.clazzId = in2.readString();
        this.isSelectSuke = in2.readInt();
        this.isSelectRes = in2.readInt();
        this.cataInfoList = in2.createStringArrayList();
        this.optionType = in2.readInt();
        this.canSelectFile = in2.readInt();
        this.audioType = in2.readInt();
        this.isMirror = in2.readInt();
        this.pptFolderId = in2.readLong();
    }
}
