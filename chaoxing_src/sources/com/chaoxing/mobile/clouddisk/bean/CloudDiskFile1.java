package com.chaoxing.mobile.clouddisk.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.room.Embedded;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;
import java.util.List;
import p1101xw.InterfaceC41489a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Entity(tableName = "cloud_disk")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudDiskFile1 implements Parcelable {
    public static final Parcelable.Creator<CloudDiskFile1> CREATOR = new C10312a();

    @Ignore
    private boolean audit;

    @InterfaceC41489a(serialize = false)
    private String cfid;

    @InterfaceC41489a(serialize = false)
    private int cloudType;

    @InterfaceC41489a(serialize = false)
    private String cloudUserId;
    private String crc;
    private String creator;
    private String deleteDate;
    private String downUrl;
    private long duration;
    private String expireDate;
    private String extinfo;

    @Ignore
    private String fid;
    private String filepath;
    private String filetype;

    @Embedded(prefix = "unit_folder_")
    private FolderAuthority folderAuthorization;

    @Ignore
    private int forbidDownload;

    @Ignore
    private long height;

    @Ignore
    private int isMirror;
    private boolean isempty;
    private boolean isfile;
    private String local_path;

    @Ignore
    private String mirrorConfig;
    private String name;
    private String objectId;

    @InterfaceC41489a(serialize = false)
    @Ignore
    private transient CloudDiskFile1 parent;

    @Ignore
    private CloudDiskFile1 parentFolder;
    private String parentPath;
    private String preview;

    @Ignore
    private String previewUrl;
    private String puid;

    @NonNull
    @PrimaryKey
    private String resid;
    private String restype;
    private String restypevalue;

    @Embedded(prefix = "folder_share_")
    public FolderShare shareInfo;
    private String size;
    private long sort;

    @InterfaceC41489a(serialize = false)
    @Ignore
    private transient List<CloudDiskFile1> subList;
    private String suffix;
    private String thumbnail;
    private int topsort;
    private String uploadDate;

    @Ignore
    private long width;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum FOLDER_TYPE {
        RES_TYPE_YUNPAN_FOLDER,
        RES_TYPE_YUNPAN_SHARED_RWFOLDER,
        SHARE_FOLDER_RW
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum RES_TYPE {
        SPEED_CLASS,
        COLLECT_CLASS
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1$a */
    public class C10312a implements Parcelable.Creator<CloudDiskFile1> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CloudDiskFile1 createFromParcel(Parcel source) {
            return new CloudDiskFile1(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CloudDiskFile1[] newArray(int size) {
            return new CloudDiskFile1[size];
        }
    }

    public CloudDiskFile1() {
        this.resid = "";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCfid() {
        return this.cfid;
    }

    public int getCloudType() {
        return this.cloudType;
    }

    public String getCloudUserId() {
        return this.cloudUserId;
    }

    public String getCrc() {
        return this.crc;
    }

    public String getCreator() {
        return this.creator;
    }

    public String getDeleteDate() {
        return this.deleteDate;
    }

    public String getDownUrl() {
        return this.downUrl;
    }

    public long getDuration() {
        return this.duration;
    }

    public String getExpireDate() {
        return this.expireDate;
    }

    public String getExtinfo() {
        return this.extinfo;
    }

    public String getFid() {
        return this.fid;
    }

    public String getFilepath() {
        return this.filepath;
    }

    public String getFiletype() {
        return this.filetype;
    }

    public FolderAuthority getFolderAuthorization() {
        return this.folderAuthorization;
    }

    public int getForbidDownload() {
        return this.forbidDownload;
    }

    public long getHeight() {
        return this.height;
    }

    public int getIsMirror() {
        return this.isMirror;
    }

    public String getLocal_path() {
        return this.local_path;
    }

    public String getMirrorConfig() {
        return this.mirrorConfig;
    }

    public String getName() {
        return this.name;
    }

    public String getObjectId() {
        return this.objectId;
    }

    public CloudDiskFile1 getParent() {
        return this.parent;
    }

    public CloudDiskFile1 getParentFolder() {
        return this.parentFolder;
    }

    public String getParentPath() {
        return this.parentPath;
    }

    public String getPreview() {
        return this.preview;
    }

    public String getPreviewUrl() {
        return this.previewUrl;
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

    public long getSort() {
        return this.sort;
    }

    public List<CloudDiskFile1> getSubList() {
        return this.subList;
    }

    public String getSuffix() {
        return this.suffix;
    }

    public String getThumbnail() {
        return this.thumbnail;
    }

    public int getTopsort() {
        return this.topsort;
    }

    public String getUploadDate() {
        return this.uploadDate;
    }

    public long getWidth() {
        return this.width;
    }

    public boolean isAudit() {
        return this.audit;
    }

    public boolean isIsempty() {
        return this.isempty;
    }

    public boolean isIsfile() {
        return this.isfile;
    }

    public void setAudit(boolean audit) {
        this.audit = audit;
    }

    public void setCfid(String cfid) {
        this.cfid = cfid;
    }

    public void setCloudType(int cloudType) {
        this.cloudType = cloudType;
    }

    public void setCloudUserId(String cloudUserId) {
        this.cloudUserId = cloudUserId;
    }

    public void setCrc(String crc) {
        this.crc = crc;
    }

    public void setCreator(String creator) {
        this.creator = creator;
    }

    public void setDeleteDate(String deleteDate) {
        this.deleteDate = deleteDate;
    }

    public void setDownUrl(String downUrl) {
        this.downUrl = downUrl;
    }

    public void setDuration(long duration) {
        this.duration = duration;
    }

    public void setExpireDate(String expireDate) {
        this.expireDate = expireDate;
    }

    public void setExtinfo(String extinfo) {
        this.extinfo = extinfo;
    }

    public void setFid(String fid) {
        this.fid = fid;
    }

    public void setFilepath(String filepath) {
        this.filepath = filepath;
    }

    public void setFiletype(String filetype) {
        this.filetype = filetype;
    }

    public void setFolderAuthorization(FolderAuthority folderAuthorization) {
        this.folderAuthorization = folderAuthorization;
    }

    public void setForbidDownload(int forbidDownload) {
        this.forbidDownload = forbidDownload;
    }

    public void setHeight(long height) {
        this.height = height;
    }

    public void setIsMirror(int isMirror) {
        this.isMirror = isMirror;
    }

    public void setIsempty(boolean isempty) {
        this.isempty = isempty;
    }

    public void setIsfile(boolean isfile) {
        this.isfile = isfile;
    }

    public void setLocal_path(String local_path) {
        this.local_path = local_path;
    }

    public void setMirrorConfig(String mirrorConfig) {
        this.mirrorConfig = mirrorConfig;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setObjectId(String objectId) {
        this.objectId = objectId;
    }

    public void setParent(CloudDiskFile1 parent) {
        this.parent = parent;
    }

    public void setParentFolder(CloudDiskFile1 parentFolder) {
        this.parentFolder = parentFolder;
    }

    public void setParentPath(String parentPath) {
        this.parentPath = parentPath;
    }

    public void setPreview(String preview) {
        this.preview = preview;
    }

    public void setPreviewUrl(String previewUrl) {
        this.previewUrl = previewUrl;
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

    public void setSort(long sort) {
        this.sort = sort;
    }

    public void setSubList(List<CloudDiskFile1> subList) {
        this.subList = subList;
    }

    public void setSuffix(String suffix) {
        this.suffix = suffix;
    }

    public void setThumbnail(String thumbnail) {
        this.thumbnail = thumbnail;
    }

    public void setTopsort(int topsort) {
        this.topsort = topsort;
    }

    public void setUploadDate(String uploadDate) {
        this.uploadDate = uploadDate;
    }

    public void setWidth(long width) {
        this.width = width;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.puid);
        parcel.writeString(this.size);
        parcel.writeString(this.uploadDate);
        parcel.writeString(this.crc);
        parcel.writeByte(this.isfile ? (byte) 1 : (byte) 0);
        parcel.writeString(this.name);
        parcel.writeString(this.resid);
        parcel.writeString(this.objectId);
        parcel.writeString(this.downUrl);
        parcel.writeString(this.parentPath);
        parcel.writeByte(this.isempty ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.audit ? (byte) 1 : (byte) 0);
        parcel.writeString(this.suffix);
        parcel.writeString(this.thumbnail);
        parcel.writeParcelable(this.shareInfo, i11);
        parcel.writeParcelable(this.parentFolder, i11);
        parcel.writeString(this.local_path);
        parcel.writeString(this.preview);
        parcel.writeString(this.restype);
        parcel.writeString(this.filetype);
        parcel.writeString(this.filepath);
        parcel.writeString(this.cfid);
        parcel.writeString(this.cloudUserId);
        parcel.writeInt(this.cloudType);
        parcel.writeLong(this.sort);
        parcel.writeInt(this.topsort);
        parcel.writeString(this.extinfo);
        parcel.writeLong(this.duration);
        parcel.writeString(this.restypevalue);
        parcel.writeString(this.previewUrl);
        parcel.writeString(this.fid);
        parcel.writeInt(this.isMirror);
        parcel.writeString(this.mirrorConfig);
        parcel.writeString(this.creator);
        parcel.writeString(this.deleteDate);
        parcel.writeString(this.expireDate);
        parcel.writeParcelable(this.folderAuthorization, i11);
        parcel.writeLong(this.width);
        parcel.writeLong(this.height);
        parcel.writeInt(this.forbidDownload);
    }

    public CloudDiskFile1(Parcel in2) {
        this.resid = "";
        this.puid = in2.readString();
        this.size = in2.readString();
        this.uploadDate = in2.readString();
        this.crc = in2.readString();
        this.isfile = in2.readByte() != 0;
        this.name = in2.readString();
        this.resid = in2.readString();
        this.objectId = in2.readString();
        this.downUrl = in2.readString();
        this.parentPath = in2.readString();
        this.isempty = in2.readByte() != 0;
        this.audit = in2.readByte() != 0;
        this.suffix = in2.readString();
        this.thumbnail = in2.readString();
        this.shareInfo = (FolderShare) in2.readParcelable(FolderShare.class.getClassLoader());
        this.parentFolder = (CloudDiskFile1) in2.readParcelable(CloudDiskFile1.class.getClassLoader());
        this.local_path = in2.readString();
        this.preview = in2.readString();
        this.restype = in2.readString();
        this.filetype = in2.readString();
        this.filepath = in2.readString();
        this.cfid = in2.readString();
        this.cloudUserId = in2.readString();
        this.cloudType = in2.readInt();
        this.sort = in2.readLong();
        this.topsort = in2.readInt();
        this.extinfo = in2.readString();
        this.duration = in2.readLong();
        this.restypevalue = in2.readString();
        this.previewUrl = in2.readString();
        this.fid = in2.readString();
        this.isMirror = in2.readInt();
        this.mirrorConfig = in2.readString();
        this.creator = in2.readString();
        this.deleteDate = in2.readString();
        this.expireDate = in2.readString();
        this.folderAuthorization = (FolderAuthority) in2.readParcelable(FolderAuthority.class.getClassLoader());
        this.width = in2.readLong();
        this.height = in2.readLong();
        this.forbidDownload = in2.readInt();
    }
}
