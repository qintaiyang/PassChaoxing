package com.chaoxing.mobile.clouddisk.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class UnitPerson implements Parcelable {
    public static final Parcelable.Creator<UnitPerson> CREATOR = new C10346a();
    private int audit;
    private int create;
    private String createTime;
    private String creatorId;
    private int delete;
    private int download;
    private int edit;
    private String fid;
    private String folderId;
    private int forward;

    /* renamed from: id */
    private String f34964id;
    private int isRootFolder;
    private String memberPuid;
    private int move;
    private String name;
    private int open;
    private int parentOpenState;
    private String profilePic;
    private String remark;
    private int rename;
    private int role;
    private int save;
    private String sharePanPuid;
    private String updateTime;
    private int upload;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum RoleType {
        DEFAULT_ROLE,
        WFW_MANAGER,
        UNIT_MEMBER,
        DEPARTMENT,
        PERSONAL,
        CREATOR
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.bean.UnitPerson$a */
    public class C10346a implements Parcelable.Creator<UnitPerson> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UnitPerson createFromParcel(Parcel in2) {
            return new UnitPerson(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UnitPerson[] newArray(int size) {
            return new UnitPerson[size];
        }
    }

    public UnitPerson() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UnitPerson(Parcel in2) {
        this.create = in2.readInt();
        this.audit = in2.readInt();
        this.createTime = in2.readString();
        this.creatorId = in2.readString();
        this.delete = in2.readInt();
        this.download = in2.readInt();
        this.edit = in2.readInt();
        this.fid = in2.readString();
        this.folderId = in2.readString();
        this.forward = in2.readInt();
        this.f34964id = in2.readString();
        this.isRootFolder = in2.readInt();
        this.memberPuid = in2.readString();
        this.move = in2.readInt();
        this.open = in2.readInt();
        this.remark = in2.readString();
        this.rename = in2.readInt();
        this.role = in2.readInt();
        this.save = in2.readInt();
        this.sharePanPuid = in2.readString();
        this.updateTime = in2.readString();
        this.upload = in2.readInt();
        this.parentOpenState = in2.readInt();
        this.name = in2.readString();
        this.profilePic = in2.readString();
    }

    public int getAudit() {
        return this.audit;
    }

    public int getCreate() {
        return this.create;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public String getCreatorId() {
        return this.creatorId;
    }

    public int getDelete() {
        return this.delete;
    }

    public int getDownload() {
        return this.download;
    }

    public int getEdit() {
        return this.edit;
    }

    public String getFid() {
        return this.fid;
    }

    public String getFolderId() {
        return this.folderId;
    }

    public int getForward() {
        return this.forward;
    }

    public String getId() {
        return this.f34964id;
    }

    public int getIsRootFolder() {
        return this.isRootFolder;
    }

    public String getMemberPuid() {
        return this.memberPuid;
    }

    public int getMove() {
        return this.move;
    }

    public String getName() {
        return this.name;
    }

    public int getOpen() {
        return this.open;
    }

    public int getParentOpenState() {
        return this.parentOpenState;
    }

    public String getProfilePic() {
        return this.profilePic;
    }

    public String getRemark() {
        return this.remark;
    }

    public int getRename() {
        return this.rename;
    }

    public int getRole() {
        return this.role;
    }

    public int getSave() {
        return this.save;
    }

    public String getSharePanPuid() {
        return this.sharePanPuid;
    }

    public String getUpdateTime() {
        return this.updateTime;
    }

    public int getUpload() {
        return this.upload;
    }

    public void setAudit(int audit) {
        this.audit = audit;
    }

    public void setCreate(int create) {
        this.create = create;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public void setCreatorId(String creatorId) {
        this.creatorId = creatorId;
    }

    public void setDelete(int delete) {
        this.delete = delete;
    }

    public void setDownload(int download) {
        this.download = download;
    }

    public void setEdit(int edit) {
        this.edit = edit;
    }

    public void setFid(String fid) {
        this.fid = fid;
    }

    public void setFolderId(String folderId) {
        this.folderId = folderId;
    }

    public void setForward(int forward) {
        this.forward = forward;
    }

    public void setId(String id2) {
        this.f34964id = id2;
    }

    public void setIsRootFolder(int isRootFolder) {
        this.isRootFolder = isRootFolder;
    }

    public void setMemberPuid(String memberPuid) {
        this.memberPuid = memberPuid;
    }

    public void setMove(int move) {
        this.move = move;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setOpen(int open) {
        this.open = open;
    }

    public void setParentOpenState(int parentOpenState) {
        this.parentOpenState = parentOpenState;
    }

    public void setProfilePic(String profilePic) {
        this.profilePic = profilePic;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public void setRename(int rename) {
        this.rename = rename;
    }

    public void setRole(int role) {
        this.role = role;
    }

    public void setSave(int save) {
        this.save = save;
    }

    public void setSharePanPuid(String sharePanPuid) {
        this.sharePanPuid = sharePanPuid;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
    }

    public void setUpload(int upload) {
        this.upload = upload;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.create);
        dest.writeInt(this.audit);
        dest.writeString(this.createTime);
        dest.writeString(this.creatorId);
        dest.writeInt(this.delete);
        dest.writeInt(this.download);
        dest.writeInt(this.edit);
        dest.writeString(this.fid);
        dest.writeString(this.folderId);
        dest.writeInt(this.forward);
        dest.writeString(this.f34964id);
        dest.writeInt(this.isRootFolder);
        dest.writeString(this.memberPuid);
        dest.writeInt(this.move);
        dest.writeInt(this.open);
        dest.writeString(this.remark);
        dest.writeInt(this.rename);
        dest.writeInt(this.role);
        dest.writeInt(this.save);
        dest.writeString(this.sharePanPuid);
        dest.writeString(this.updateTime);
        dest.writeInt(this.upload);
        dest.writeInt(this.parentOpenState);
        dest.writeString(this.name);
        dest.writeString(this.profilePic);
    }
}
