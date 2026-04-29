package com.chaoxing.mobile.attachment.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttCloudDiskFile implements Parcelable {
    public static final Parcelable.Creator<AttCloudDiskFile> CREATOR = new C8305a();
    private String author;
    private String crc;
    private String downPath;
    private long duration;
    private String extinfo;
    private String fid;
    private String fileId;
    private String fileSize;
    private int forbidDownload;
    private String infoJsonStr;
    private int isMirror;
    private boolean isfile;
    private String mirrorConfig;
    private String modtime;
    private String name;
    private String objectId;
    private String parentPath;
    private String preview;
    private String puid;
    private String resid;
    private String shareUrl;
    private String size;
    private String suffix;
    private String thumbnail;
    private String uid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.model.AttCloudDiskFile$a */
    public class C8305a implements Parcelable.Creator<AttCloudDiskFile> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttCloudDiskFile createFromParcel(Parcel parcel) {
            return new AttCloudDiskFile(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttCloudDiskFile[] newArray(int i11) {
            return new AttCloudDiskFile[i11];
        }
    }

    public AttCloudDiskFile() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AttCloudDiskFile(Parcel parcel) {
        this.fileId = parcel.readString();
        this.name = parcel.readString();
        this.downPath = parcel.readString();
        this.modtime = parcel.readString();
        this.size = parcel.readString();
        this.fileSize = parcel.readString();
        this.isfile = parcel.readByte() != 0;
        this.suffix = parcel.readString();
        this.parentPath = parcel.readString();
        this.author = parcel.readString();
        this.uid = parcel.readString();
        this.infoJsonStr = parcel.readString();
        this.puid = parcel.readString();
        this.resid = parcel.readString();
        this.crc = parcel.readString();
        this.preview = parcel.readString();
        this.extinfo = parcel.readString();
        this.objectId = parcel.readString();
        this.thumbnail = parcel.readString();
        this.duration = parcel.readLong();
        this.fid = parcel.readString();
        this.isMirror = parcel.readInt();
        this.mirrorConfig = parcel.readString();
        this.forbidDownload = parcel.readInt();
        this.shareUrl = parcel.readString();
    }

    public String getAuthor() {
        return this.author;
    }

    public String getCrc() {
        return this.crc;
    }

    public String getDownPath() {
        return this.downPath;
    }

    public long getDuration() {
        return this.duration;
    }

    public String getExtinfo() {
        return this.extinfo;
    }

    public String getFid() {
        return this.fid;
    }

    public String getFileId() {
        return this.fileId;
    }

    public String getFileSize() {
        return this.fileSize;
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

    public String getModtime() {
        return this.modtime;
    }

    public String getName() {
        return this.name;
    }

    public String getObjectId() {
        return this.objectId;
    }

    public String getParentPath() {
        return this.parentPath;
    }

    public String getPreview() {
        return this.preview;
    }

    public String getPuid() {
        return this.puid;
    }

    public String getResid() {
        return this.resid;
    }

    public String getShareUrl() {
        return this.shareUrl;
    }

    public String getSize() {
        return this.size;
    }

    public String getSuffix() {
        return this.suffix;
    }

    public String getThumbnail() {
        return this.thumbnail;
    }

    public String getUid() {
        return this.uid;
    }

    public boolean isfile() {
        return this.isfile;
    }

    public void setAuthor(String str) {
        this.author = str;
    }

    public void setCrc(String str) {
        this.crc = str;
    }

    public void setDownPath(String str) {
        this.downPath = str;
    }

    public void setDuration(long j11) {
        this.duration = j11;
    }

    public void setExtinfo(String str) {
        this.extinfo = str;
    }

    public void setFid(String str) {
        this.fid = str;
    }

    public void setFileId(String str) {
        this.fileId = str;
    }

    public void setFileSize(String str) {
        this.fileSize = str;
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

    public void setIsfile(boolean z11) {
        this.isfile = z11;
    }

    public void setMirrorConfig(String str) {
        this.mirrorConfig = str;
    }

    public void setModtime(String str) {
        this.modtime = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setObjectId(String str) {
        this.objectId = str;
    }

    public void setParentPath(String str) {
        this.parentPath = str;
    }

    public void setPreview(String str) {
        this.preview = str;
    }

    public void setPuid(String str) {
        this.puid = str;
    }

    public void setResid(String str) {
        this.resid = str;
    }

    public void setShareUrl(String str) {
        this.shareUrl = str;
    }

    public void setSize(String str) {
        this.size = str;
    }

    public void setSuffix(String str) {
        this.suffix = str;
    }

    public void setThumbnail(String str) {
        this.thumbnail = str;
    }

    public void setUid(String str) {
        this.uid = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.fileId);
        parcel.writeString(this.name);
        parcel.writeString(this.downPath);
        parcel.writeString(this.modtime);
        parcel.writeString(this.size);
        parcel.writeString(this.fileSize);
        parcel.writeByte(this.isfile ? (byte) 1 : (byte) 0);
        parcel.writeString(this.suffix);
        parcel.writeString(this.parentPath);
        parcel.writeString(this.author);
        parcel.writeString(this.uid);
        parcel.writeString(this.infoJsonStr);
        parcel.writeString(this.puid);
        parcel.writeString(this.resid);
        parcel.writeString(this.crc);
        parcel.writeString(this.preview);
        parcel.writeString(this.extinfo);
        parcel.writeString(this.objectId);
        parcel.writeString(this.thumbnail);
        parcel.writeLong(this.duration);
        parcel.writeString(this.fid);
        parcel.writeInt(this.isMirror);
        parcel.writeString(this.mirrorConfig);
        parcel.writeInt(this.forbidDownload);
        parcel.writeString(this.shareUrl);
    }
}
