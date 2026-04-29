package com.chaoxing.mobile.clouddisk.bean;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AlbumItem implements Parcelable {
    public static final Parcelable.Creator<AlbumItem> CREATOR = new C10299a();
    private Bitmap bitmap;
    private PreviewConfig config;
    private long duration;
    private String fileTitle;
    private int height;

    /* renamed from: id */
    private String f34960id;
    private boolean isFromServer;
    private boolean isSelected;
    private boolean isUploadOriginal;
    private String mediaPath;
    private int mediaType;
    private String mediaUrl;
    private String otherTag;
    private int progress;
    private PreviewResult result;
    private int selectType;
    private long size;
    private String suffix;
    private String thumbPath;
    private long tokenTime;
    private int uploadStatus;
    private int width;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum MEDIATYPE {
        TYPE_CAMERA,
        TYPE_PICTURE,
        TYPE_VIDEO
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum SELECT_TYPE {
        SELECT_TYPE_IMAGE,
        SELECT_TYPE_ADD,
        SELECT_TYPE_GALLERY,
        SELECT_TYPE_TAKE_PHOTO,
        SELECT_TYPE_VOICE_INPUT,
        SELECT_TYPE_VOICE
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.bean.AlbumItem$a */
    public class C10299a implements Parcelable.Creator<AlbumItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AlbumItem createFromParcel(Parcel in2) {
            return new AlbumItem(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AlbumItem[] newArray(int size) {
            return new AlbumItem[size];
        }
    }

    public AlbumItem() {
        this.mediaType = MEDIATYPE.TYPE_PICTURE.ordinal();
        this.isSelected = false;
        this.isFromServer = false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Bitmap getBitmap() {
        return this.bitmap;
    }

    public PreviewConfig getConfig() {
        return this.config;
    }

    public long getDuration() {
        return this.duration;
    }

    public String getFileTitle() {
        return this.fileTitle;
    }

    public int getHeight() {
        return this.height;
    }

    public String getId() {
        return this.f34960id;
    }

    public String getMediaPath() {
        return this.mediaPath;
    }

    public int getMediaType() {
        return this.mediaType;
    }

    public String getMediaUrl() {
        return this.mediaUrl;
    }

    public String getOtherTag() {
        return this.otherTag;
    }

    public int getProgress() {
        return this.progress;
    }

    public PreviewResult getResult() {
        return this.result;
    }

    public int getSelectType() {
        return this.selectType;
    }

    public long getSize() {
        return this.size;
    }

    public String getSuffix() {
        return this.suffix;
    }

    public String getThumbPath() {
        return this.thumbPath;
    }

    public long getTokenTime() {
        return this.tokenTime;
    }

    public int getUploadStatus() {
        return this.uploadStatus;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean isFromServer() {
        return this.isFromServer;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public boolean isUploadOriginal() {
        return this.isUploadOriginal;
    }

    public void setBitmap(Bitmap bitmap) {
        this.bitmap = bitmap;
    }

    public void setConfig(PreviewConfig config) {
        this.config = config;
    }

    public void setDuration(long duration) {
        this.duration = duration;
    }

    public void setFileTitle(String fileTitle) {
        this.fileTitle = fileTitle;
    }

    public void setFromServer(boolean fromServer) {
        this.isFromServer = fromServer;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setId(String id2) {
        this.f34960id = id2;
    }

    public void setMediaPath(String mediaPath) {
        this.mediaPath = mediaPath;
    }

    public void setMediaType(int mediaType) {
        this.mediaType = mediaType;
    }

    public void setMediaUrl(String mediaUrl) {
        this.mediaUrl = mediaUrl;
    }

    public void setOtherTag(String otherTag) {
        this.otherTag = otherTag;
    }

    public void setProgress(int progress) {
        this.progress = progress;
    }

    public void setResult(PreviewResult result) {
        this.result = result;
    }

    public void setSelectType(int selectType) {
        this.selectType = selectType;
    }

    public void setSelected(boolean selected) {
        this.isSelected = selected;
    }

    public void setSize(long size) {
        this.size = size;
    }

    public void setSuffix(String suffix) {
        this.suffix = suffix;
    }

    public void setThumbPath(String thumbPath) {
        this.thumbPath = thumbPath;
    }

    public void setTokenTime(long tokenTime) {
        this.tokenTime = tokenTime;
    }

    public void setUploadOriginal(boolean uploadOriginal) {
        this.isUploadOriginal = uploadOriginal;
    }

    public void setUploadStatus(int uploadStatus) {
        this.uploadStatus = uploadStatus;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public String toString() {
        return "AlbumItem{selectType=" + this.selectType + ", imageId='" + this.f34960id + "', thumbnailPath='" + this.thumbPath + "', imagePath='" + this.mediaPath + "', imgUrl='" + this.mediaUrl + "', tokenTime=" + this.tokenTime + ", bitmap=" + this.bitmap + ", isSelected=" + this.isSelected + ", isFromServer=" + this.isFromServer + ", isUploadOriginal=" + this.isUploadOriginal + ", config=" + this.config + ", result=" + this.result + ", size=" + this.size + ", width=" + this.width + ", height=" + this.height + ", otherTag='" + this.otherTag + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.selectType);
        parcel.writeInt(this.mediaType);
        parcel.writeString(this.f34960id);
        parcel.writeString(this.thumbPath);
        parcel.writeString(this.mediaPath);
        parcel.writeString(this.mediaUrl);
        parcel.writeLong(this.tokenTime);
        parcel.writeParcelable(this.bitmap, i11);
        parcel.writeByte(this.isSelected ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isFromServer ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isUploadOriginal ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.config, i11);
        parcel.writeParcelable(this.result, i11);
        parcel.writeLong(this.size);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeString(this.otherTag);
        parcel.writeLong(this.duration);
        parcel.writeString(this.suffix);
        parcel.writeString(this.fileTitle);
        parcel.writeInt(this.uploadStatus);
        parcel.writeInt(this.progress);
    }

    public AlbumItem(int selectType) {
        this.mediaType = MEDIATYPE.TYPE_PICTURE.ordinal();
        this.isSelected = false;
        this.isFromServer = false;
        this.selectType = selectType;
    }

    public AlbumItem(Parcel in2) {
        this.mediaType = MEDIATYPE.TYPE_PICTURE.ordinal();
        this.isSelected = false;
        this.isFromServer = false;
        this.selectType = in2.readInt();
        this.mediaType = in2.readInt();
        this.f34960id = in2.readString();
        this.thumbPath = in2.readString();
        this.mediaPath = in2.readString();
        this.mediaUrl = in2.readString();
        this.tokenTime = in2.readLong();
        this.bitmap = (Bitmap) in2.readParcelable(Bitmap.class.getClassLoader());
        this.isSelected = in2.readByte() != 0;
        this.isFromServer = in2.readByte() != 0;
        this.isUploadOriginal = in2.readByte() != 0;
        this.config = (PreviewConfig) in2.readParcelable(PreviewConfig.class.getClassLoader());
        this.result = (PreviewResult) in2.readParcelable(PreviewResult.class.getClassLoader());
        this.size = in2.readLong();
        this.width = in2.readInt();
        this.height = in2.readInt();
        this.otherTag = in2.readString();
        this.duration = in2.readLong();
        this.suffix = in2.readString();
        this.fileTitle = in2.readString();
        this.uploadStatus = in2.readInt();
        this.progress = in2.readInt();
    }
}
