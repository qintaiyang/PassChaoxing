package com.chaoxing.mobile.attachment.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.attachment.utils.JsonStringTypeAdapter;
import p1101xw.InterfaceC41490b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttCloudDiskFolder implements Parcelable {
    public static final Parcelable.Creator<AttCloudDiskFolder> CREATOR = new C8306a();
    private String cfid;
    private String fid;
    private String filetype;
    private int isMirror;
    private Boolean isempty;
    private Boolean isfile;
    private String mirrorConfig;
    private String name;
    private String parentPath;
    private String puid;
    private String resid;
    private String restype;

    @InterfaceC41490b(JsonStringTypeAdapter.class)
    private String shareInfo;
    private String size;
    private Integer sort;
    private String suffix;
    private Integer topsort;
    private String uploadDate;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.model.AttCloudDiskFolder$a */
    public class C8306a implements Parcelable.Creator<AttCloudDiskFolder> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttCloudDiskFolder createFromParcel(Parcel parcel) {
            return new AttCloudDiskFolder(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttCloudDiskFolder[] newArray(int i11) {
            return new AttCloudDiskFolder[i11];
        }
    }

    public AttCloudDiskFolder() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AttCloudDiskFolder(Parcel parcel) {
        Boolean boolValueOf;
        this.filetype = parcel.readString();
        this.shareInfo = parcel.readString();
        this.parentPath = parcel.readString();
        Boolean boolValueOf2 = null;
        if (parcel.readByte() == 0) {
            this.sort = null;
        } else {
            this.sort = Integer.valueOf(parcel.readInt());
        }
        this.suffix = parcel.readString();
        byte b11 = parcel.readByte();
        if (b11 == 0) {
            boolValueOf = null;
        } else {
            boolValueOf = Boolean.valueOf(b11 == 1);
        }
        this.isempty = boolValueOf;
        this.resid = parcel.readString();
        if (parcel.readByte() == 0) {
            this.topsort = null;
        } else {
            this.topsort = Integer.valueOf(parcel.readInt());
        }
        this.cfid = parcel.readString();
        this.restype = parcel.readString();
        this.puid = parcel.readString();
        this.size = parcel.readString();
        this.uploadDate = parcel.readString();
        byte b12 = parcel.readByte();
        if (b12 != 0) {
            boolValueOf2 = Boolean.valueOf(b12 == 1);
        }
        this.isfile = boolValueOf2;
        this.name = parcel.readString();
        this.fid = parcel.readString();
        this.isMirror = parcel.readInt();
        this.mirrorConfig = parcel.readString();
    }

    public String getCfid() {
        return this.cfid;
    }

    public String getFid() {
        return this.fid;
    }

    public String getFiletype() {
        return this.filetype;
    }

    public int getIsMirror() {
        return this.isMirror;
    }

    public Boolean getIsempty() {
        return this.isempty;
    }

    public Boolean getIsfile() {
        return this.isfile;
    }

    public String getMirrorConfig() {
        return this.mirrorConfig;
    }

    public String getName() {
        return this.name;
    }

    public String getParentPath() {
        return this.parentPath;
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

    public String getShareInfo() {
        return this.shareInfo;
    }

    public String getSize() {
        return this.size;
    }

    public Integer getSort() {
        return this.sort;
    }

    public String getSuffix() {
        return this.suffix;
    }

    public Integer getTopsort() {
        return this.topsort;
    }

    public String getUploadDate() {
        return this.uploadDate;
    }

    public void setCfid(String str) {
        this.cfid = str;
    }

    public void setFid(String str) {
        this.fid = str;
    }

    public void setFiletype(String str) {
        this.filetype = str;
    }

    public void setIsMirror(int i11) {
        this.isMirror = i11;
    }

    public void setIsempty(Boolean bool) {
        this.isempty = bool;
    }

    public void setIsfile(Boolean bool) {
        this.isfile = bool;
    }

    public void setMirrorConfig(String str) {
        this.mirrorConfig = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setParentPath(String str) {
        this.parentPath = str;
    }

    public void setPuid(String str) {
        this.puid = str;
    }

    public void setResid(String str) {
        this.resid = str;
    }

    public void setRestype(String str) {
        this.restype = str;
    }

    public void setShareInfo(String str) {
        this.shareInfo = str;
    }

    public void setSize(String str) {
        this.size = str;
    }

    public void setSort(Integer num) {
        this.sort = num;
    }

    public void setSuffix(String str) {
        this.suffix = str;
    }

    public void setTopsort(Integer num) {
        this.topsort = num;
    }

    public void setUploadDate(String str) {
        this.uploadDate = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.filetype);
        parcel.writeString(this.shareInfo);
        parcel.writeString(this.parentPath);
        int i12 = 1;
        if (this.sort == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.sort.intValue());
        }
        parcel.writeString(this.suffix);
        Boolean bool = this.isempty;
        parcel.writeByte((byte) (bool == null ? 0 : bool.booleanValue() ? 1 : 2));
        parcel.writeString(this.resid);
        if (this.topsort == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.topsort.intValue());
        }
        parcel.writeString(this.cfid);
        parcel.writeString(this.restype);
        parcel.writeString(this.puid);
        parcel.writeString(this.size);
        parcel.writeString(this.uploadDate);
        Boolean bool2 = this.isfile;
        if (bool2 == null) {
            i12 = 0;
        } else if (!bool2.booleanValue()) {
            i12 = 2;
        }
        parcel.writeByte((byte) i12);
        parcel.writeString(this.name);
        parcel.writeString(this.fid);
        parcel.writeInt(this.isMirror);
        parcel.writeString(this.mirrorConfig);
    }
}
