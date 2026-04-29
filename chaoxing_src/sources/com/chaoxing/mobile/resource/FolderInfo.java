package com.chaoxing.mobile.resource;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class FolderInfo implements Parcelable {
    public static final Parcelable.Creator<FolderInfo> CREATOR = new C20828a();
    public static final int IS_WEB_FOLDER = 0;
    private long cfid;
    private String clazzNameStr;
    private String cpi;
    private String folderName;
    private int folderType;
    private int hasSubItem;
    private int isEmpty;
    private String isOpen;
    private String logopath;
    private String mergeNameStr;
    private long pid;
    private String resurl;
    private int shareType;
    private int subsCount;
    private String teacherTeamNameStr;
    private String uid;
    private String unitId;
    private int useClientTool;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.FolderInfo$a */
    public class C20828a implements Parcelable.Creator<FolderInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FolderInfo createFromParcel(Parcel source) {
            return new FolderInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FolderInfo[] newArray(int size) {
            return new FolderInfo[size];
        }
    }

    public FolderInfo() {
        this.isOpen = " ";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 != null && getClass() == o11.getClass()) {
            FolderInfo folderInfo = (FolderInfo) o11;
            if (this.cfid != folderInfo.cfid || this.subsCount != folderInfo.subsCount) {
                return false;
            }
            String str = this.folderName;
            String str2 = folderInfo.folderName;
            if (str == null ? str2 == null : str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public long getCfid() {
        return this.cfid;
    }

    public String getClazzNameStr() {
        return this.clazzNameStr;
    }

    public String getCpi() {
        return this.cpi;
    }

    public String getFolderName() {
        return this.folderName;
    }

    public int getFolderType() {
        return this.folderType;
    }

    public int getHasSubItem() {
        return this.hasSubItem;
    }

    public int getIsEmpty() {
        return this.isEmpty;
    }

    public String getIsOpen() {
        return this.isOpen;
    }

    public String getLogopath() {
        return this.logopath;
    }

    public String getMergeNameStr() {
        return this.mergeNameStr;
    }

    public long getPid() {
        return this.pid;
    }

    public String getResurl() {
        return this.resurl;
    }

    public int getShareType() {
        return this.shareType;
    }

    public int getSubsCount() {
        return this.subsCount;
    }

    public String getTeacherTeamNameStr() {
        return this.teacherTeamNameStr;
    }

    public String getUid() {
        return this.uid;
    }

    public String getUnitId() {
        return this.unitId;
    }

    public int getUseClientTool() {
        return this.useClientTool;
    }

    public int hashCode() {
        long j11 = this.cfid;
        int i11 = ((int) (j11 ^ (j11 >>> 32))) * 31;
        String str = this.folderName;
        return ((i11 + (str != null ? str.hashCode() : 0)) * 31) + this.subsCount;
    }

    public void setCfid(long cfid) {
        this.cfid = cfid;
    }

    public void setClazzNameStr(String clazzNameStr) {
        this.clazzNameStr = clazzNameStr;
    }

    public void setCpi(String cpi) {
        this.cpi = cpi;
    }

    public void setFolderName(String folderName) {
        this.folderName = folderName;
    }

    public void setFolderType(int folderType) {
        this.folderType = folderType;
    }

    public void setHasSubItem(int hasSubItem) {
        this.hasSubItem = hasSubItem;
    }

    public void setIsEmpty(int isEmpty) {
        this.isEmpty = isEmpty;
    }

    public void setIsOpen(String isOpen) {
        this.isOpen = isOpen;
    }

    public void setLogopath(String logopath) {
        this.logopath = logopath;
    }

    public void setMergeNameStr(String mergeNameStr) {
        this.mergeNameStr = mergeNameStr;
    }

    public void setPid(long pid) {
        this.pid = pid;
    }

    public void setResurl(String resurl) {
        this.resurl = resurl;
    }

    public void setShareType(int shareType) {
        this.shareType = shareType;
    }

    public void setSubsCount(int subsCount) {
        this.subsCount = subsCount;
    }

    public void setTeacherTeamNameStr(String teacherTeamNameStr) {
        this.teacherTeamNameStr = teacherTeamNameStr;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public void setUnitId(String unitId) {
        this.unitId = unitId;
    }

    public void setUseClientTool(int useClientTool) {
        this.useClientTool = useClientTool;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.cfid);
        dest.writeString(this.isOpen);
        dest.writeLong(this.pid);
        dest.writeString(this.folderName);
        dest.writeInt(this.subsCount);
        dest.writeString(this.uid);
        dest.writeString(this.unitId);
        dest.writeString(this.logopath);
        dest.writeString(this.resurl);
        dest.writeInt(this.useClientTool);
        dest.writeInt(this.hasSubItem);
        dest.writeInt(this.shareType);
        dest.writeInt(this.folderType);
        dest.writeInt(this.isEmpty);
        dest.writeString(this.cpi);
        dest.writeString(this.teacherTeamNameStr);
        dest.writeString(this.clazzNameStr);
        dest.writeString(this.mergeNameStr);
    }

    public FolderInfo(Parcel in2) {
        this.isOpen = " ";
        this.cfid = in2.readLong();
        this.isOpen = in2.readString();
        this.pid = in2.readLong();
        this.folderName = in2.readString();
        this.subsCount = in2.readInt();
        this.uid = in2.readString();
        this.unitId = in2.readString();
        this.logopath = in2.readString();
        this.resurl = in2.readString();
        this.useClientTool = in2.readInt();
        this.hasSubItem = in2.readInt();
        this.shareType = in2.readInt();
        this.folderType = in2.readInt();
        this.isEmpty = in2.readInt();
        this.cpi = in2.readString();
        this.teacherTeamNameStr = in2.readString();
        this.clazzNameStr = in2.readString();
        this.mergeNameStr = in2.readString();
    }
}
