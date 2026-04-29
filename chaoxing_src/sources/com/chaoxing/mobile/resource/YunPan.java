package com.chaoxing.mobile.resource;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.clouddisk.bean.FolderShare;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class YunPan implements Parcelable {
    public static final Parcelable.Creator<YunPan> CREATOR = new C21079a();
    private String author;
    private String authorUID;
    private String crc;
    private String downPath;
    private long duration;
    private String extinfo;
    private String fid;
    private int fileNum;
    private String filepath;
    private String filetype;
    private int forbidDownload;

    /* renamed from: id */
    private String f77332id;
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
    private String restype;
    private String restypevalue;
    private FolderShare shareInfo;
    private String size;
    private String suffix;
    private String thumbnail;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.YunPan$a */
    public class C21079a implements Parcelable.Creator<YunPan> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public YunPan createFromParcel(Parcel source) {
            return new YunPan(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public YunPan[] newArray(int size) {
            return new YunPan[size];
        }
    }

    public YunPan() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public YunPan(Parcel in2) {
        this.suffix = in2.readString();
        this.fileNum = in2.readInt();
        this.downPath = in2.readString();
        this.modtime = in2.readString();
        this.isfile = in2.readByte() != 0;
        this.size = in2.readString();
        this.f77332id = in2.readString();
        this.authorUID = in2.readString();
        this.author = in2.readString();
        this.name = in2.readString();
        this.parentPath = in2.readString();
        this.puid = in2.readString();
        this.resid = in2.readString();
        this.objectId = in2.readString();
        this.crc = in2.readString();
        this.thumbnail = in2.readString();
        this.preview = in2.readString();
        this.filepath = in2.readString();
        this.filetype = in2.readString();
        this.extinfo = in2.readString();
        this.duration = in2.readLong();
        this.fid = in2.readString();
        this.isMirror = in2.readInt();
        this.mirrorConfig = in2.readString();
        this.shareInfo = (FolderShare) in2.readParcelable(FolderShare.class.getClassLoader());
        this.restype = in2.readString();
        this.restypevalue = in2.readString();
        this.forbidDownload = in2.readInt();
    }

    public String getAuthor() {
        return this.author;
    }

    public String getAuthorUID() {
        return this.authorUID;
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

    public int getFileNum() {
        return this.fileNum;
    }

    public String getFilepath() {
        return this.filepath;
    }

    public String getFiletype() {
        return this.filetype;
    }

    public int getForbidDownload() {
        return this.forbidDownload;
    }

    public String getId() {
        return this.f77332id;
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

    public String getRestype() {
        return this.restype;
    }

    public String getRestypevalue() {
        return this.restypevalue;
    }

    public FolderShare getShareInfo() {
        return this.shareInfo;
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

    public boolean isfile() {
        return this.isfile;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setAuthorUID(String authorUID) {
        this.authorUID = authorUID;
    }

    public void setCrc(String crc) {
        this.crc = crc;
    }

    public void setDownPath(String downPath) {
        this.downPath = downPath;
    }

    public void setDuration(long duration) {
        this.duration = duration;
    }

    public void setExtinfo(String extinfo) {
        this.extinfo = extinfo;
    }

    public void setFid(String fid) {
        this.fid = fid;
    }

    public void setFileNum(int fileNum) {
        this.fileNum = fileNum;
    }

    public void setFilepath(String filepath) {
        this.filepath = filepath;
    }

    public void setFiletype(String filetype) {
        this.filetype = filetype;
    }

    public void setForbidDownload(int forbidDownload) {
        this.forbidDownload = forbidDownload;
    }

    public void setId(String id2) {
        this.f77332id = id2;
    }

    public void setIsMirror(int isMirror) {
        this.isMirror = isMirror;
    }

    public void setIsfile(boolean isfile) {
        this.isfile = isfile;
    }

    public void setMirrorConfig(String mirrorConfig) {
        this.mirrorConfig = mirrorConfig;
    }

    public void setModtime(String modeTime) {
        this.modtime = modeTime;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setObjectId(String objectId) {
        this.objectId = objectId;
    }

    public void setParentPath(String parentPath) {
        this.parentPath = parentPath;
    }

    public void setPreview(String preview) {
        this.preview = preview;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setResid(String resid) {
        this.resid = resid;
    }

    public void setRestype(String restype) {
        this.restype = restype;
    }

    public void setRestypevalue(String restypevalue) {
        this.restypevalue = restypevalue;
    }

    public void setShareInfo(FolderShare shareInfo) {
        this.shareInfo = shareInfo;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public void setSuffix(String suffix) {
        this.suffix = suffix;
    }

    public void setThumbnail(String thumbnail) {
        this.thumbnail = thumbnail;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.suffix);
        parcel.writeInt(this.fileNum);
        parcel.writeString(this.downPath);
        parcel.writeString(this.modtime);
        parcel.writeByte(this.isfile ? (byte) 1 : (byte) 0);
        parcel.writeString(this.size);
        parcel.writeString(this.f77332id);
        parcel.writeString(this.authorUID);
        parcel.writeString(this.author);
        parcel.writeString(this.name);
        parcel.writeString(this.parentPath);
        parcel.writeString(this.puid);
        parcel.writeString(this.resid);
        parcel.writeString(this.objectId);
        parcel.writeString(this.crc);
        parcel.writeString(this.thumbnail);
        parcel.writeString(this.preview);
        parcel.writeString(this.filepath);
        parcel.writeString(this.filetype);
        parcel.writeString(this.extinfo);
        parcel.writeLong(this.duration);
        parcel.writeString(this.fid);
        parcel.writeInt(this.isMirror);
        parcel.writeString(this.mirrorConfig);
        parcel.writeParcelable(this.shareInfo, i11);
        parcel.writeString(this.restype);
        parcel.writeString(this.restypevalue);
        parcel.writeInt(this.forbidDownload);
    }
}
