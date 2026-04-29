package com.chaoxing.mobile.attachment.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttVideo implements Parcelable {
    public static final Parcelable.Creator<AttVideo> CREATOR = new C8331a();
    private String compressPath;
    private String coverUrl;
    private long createTime;
    private String fid;
    private long fileLength;
    private String fileTitle;
    private String file_path;
    private int forbidDownload;
    private String infoJsonStr;
    private int isMirror;
    private String mirrorConfig;
    private String objectId;
    private String objectId2;
    private String resid;
    private int status;
    private String thumbnails_url;
    private int titleEdited;
    private String type;
    private String url;
    private int videoHeight;
    private long videoLength;
    private String videoUri;
    private int videoWidth;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.model.AttVideo$a */
    public class C8331a implements Parcelable.Creator<AttVideo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttVideo createFromParcel(Parcel parcel) {
            return new AttVideo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttVideo[] newArray(int i11) {
            return new AttVideo[i11];
        }
    }

    public AttVideo() {
        this.thumbnails_url = "";
        this.coverUrl = "";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCompressPath() {
        return this.compressPath;
    }

    public String getCoverUrl() {
        return TextUtils.isEmpty(this.coverUrl) ? this.thumbnails_url : this.coverUrl;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public String getFid() {
        return this.fid;
    }

    public long getFileLength() {
        return this.fileLength;
    }

    public String getFileTitle() {
        return this.fileTitle;
    }

    public String getFile_path() {
        return this.file_path;
    }

    public int getForbidDownload() {
        return this.forbidDownload;
    }

    public String getInfoJsonStr() {
        return this.infoJsonStr;
    }

    public int getIsMirror() {
        return this.isMirror;
    }

    public String getMirrorConfig() {
        return this.mirrorConfig;
    }

    public String getObjectId() {
        return this.objectId;
    }

    public String getObjectId2() {
        return this.objectId2;
    }

    public String getResid() {
        return this.resid;
    }

    public int getStatus() {
        return this.status;
    }

    public int getTitleEdited() {
        return this.titleEdited;
    }

    public String getType() {
        return this.type;
    }

    public String getUrl() {
        return this.url;
    }

    public int getVideoHeight() {
        return this.videoHeight;
    }

    public long getVideoLength() {
        return this.videoLength;
    }

    public String getVideoUri() {
        return this.videoUri;
    }

    public int getVideoWidth() {
        return this.videoWidth;
    }

    public void setCompressPath(String str) {
        this.compressPath = str;
    }

    public void setCoverUrl(String str) {
        this.coverUrl = str;
    }

    public void setCreateTime(long j11) {
        this.createTime = j11;
    }

    public void setFid(String str) {
        this.fid = str;
    }

    public void setFileLength(long j11) {
        this.fileLength = j11;
    }

    public void setFileTitle(String str) {
        this.fileTitle = str;
    }

    public void setFile_path(String str) {
        this.file_path = str;
    }

    public void setForbidDownload(int i11) {
        this.forbidDownload = i11;
    }

    public void setInfoJsonStr(String str) {
        this.infoJsonStr = str;
    }

    public void setIsMirror(int i11) {
        this.isMirror = i11;
    }

    public void setMirrorConfig(String str) {
        this.mirrorConfig = str;
    }

    public void setObjectId(String str) {
        this.objectId = str;
    }

    public void setObjectId2(String str) {
        this.objectId2 = str;
    }

    public void setResid(String str) {
        this.resid = str;
    }

    public void setStatus(int i11) {
        this.status = i11;
    }

    public void setTitleEdited(int i11) {
        this.titleEdited = i11;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setVideoHeight(int i11) {
        this.videoHeight = i11;
    }

    public void setVideoLength(long j11) {
        this.videoLength = j11;
    }

    public void setVideoUri(String str) {
        this.videoUri = str;
    }

    public void setVideoWidth(int i11) {
        this.videoWidth = i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.fileTitle);
        parcel.writeString(this.url);
        parcel.writeLong(this.videoLength);
        parcel.writeLong(this.fileLength);
        parcel.writeLong(this.createTime);
        parcel.writeString(this.infoJsonStr);
        parcel.writeString(this.objectId);
        parcel.writeString(this.objectId2);
        parcel.writeString(this.type);
        parcel.writeString(this.thumbnails_url);
        parcel.writeString(this.coverUrl);
        parcel.writeInt(this.videoWidth);
        parcel.writeInt(this.videoHeight);
        parcel.writeString(this.file_path);
        parcel.writeString(this.videoUri);
        parcel.writeString(this.resid);
        parcel.writeInt(this.titleEdited);
        parcel.writeInt(this.status);
        parcel.writeString(this.fid);
        parcel.writeInt(this.isMirror);
        parcel.writeString(this.mirrorConfig);
        parcel.writeInt(this.forbidDownload);
    }

    public AttVideo(Parcel parcel) {
        this.thumbnails_url = "";
        this.coverUrl = "";
        this.fileTitle = parcel.readString();
        this.url = parcel.readString();
        this.videoLength = parcel.readLong();
        this.fileLength = parcel.readLong();
        this.createTime = parcel.readLong();
        this.infoJsonStr = parcel.readString();
        this.objectId = parcel.readString();
        this.objectId2 = parcel.readString();
        this.type = parcel.readString();
        this.thumbnails_url = parcel.readString();
        this.coverUrl = parcel.readString();
        this.videoWidth = parcel.readInt();
        this.videoHeight = parcel.readInt();
        this.file_path = parcel.readString();
        this.videoUri = parcel.readString();
        this.resid = parcel.readString();
        this.titleEdited = parcel.readInt();
        this.status = parcel.readInt();
        this.fid = parcel.readString();
        this.isMirror = parcel.readInt();
        this.mirrorConfig = parcel.readString();
        this.forbidDownload = parcel.readInt();
    }
}
