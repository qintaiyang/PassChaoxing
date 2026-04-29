package com.chaoxing.mobile.group.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class Content implements Parcelable {
    public static final Parcelable.Creator<Content> CREATOR = new C13684a();
    private long cfid;
    private long creatorId;
    private String folderName;

    /* renamed from: id */
    private int f46914id;
    private long inserttime;
    private long norder;
    private long ownerId;
    private int ownerType;
    private String path;
    private int status;
    private int subsCount;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.Content$a */
    public class C13684a implements Parcelable.Creator<Content> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Content createFromParcel(Parcel source) {
            return new Content(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Content[] newArray(int size) {
            return new Content[size];
        }
    }

    public Content() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Content(Parcel in2) {
        this.cfid = in2.readLong();
        this.creatorId = in2.readLong();
        this.folderName = in2.readString();
        this.f46914id = in2.readInt();
        this.norder = in2.readLong();
        this.inserttime = in2.readLong();
        this.ownerId = in2.readLong();
        this.ownerType = in2.readInt();
        this.path = in2.readString();
        this.status = in2.readInt();
        this.subsCount = in2.readInt();
    }

    public long getCfid() {
        return this.cfid;
    }

    public long getCreatorId() {
        return this.creatorId;
    }

    public String getFolderName() {
        return this.folderName;
    }

    public int getId() {
        return this.f46914id;
    }

    public long getInserttime() {
        return this.inserttime;
    }

    public long getNorder() {
        return this.norder;
    }

    public long getOwnerId() {
        return this.ownerId;
    }

    public int getOwnerType() {
        return this.ownerType;
    }

    public String getPath() {
        return this.path;
    }

    public int getStatus() {
        return this.status;
    }

    public int getSubsCount() {
        return this.subsCount;
    }

    public void setCfid(long cfid) {
        this.cfid = cfid;
    }

    public void setCreatorId(long creatorId) {
        this.creatorId = creatorId;
    }

    public void setFolderName(String folderName) {
        this.folderName = folderName;
    }

    public void setId(int id2) {
        this.f46914id = id2;
    }

    public void setInserttime(long inserttime) {
        this.inserttime = inserttime;
    }

    public void setNorder(long norder) {
        this.norder = norder;
    }

    public void setOwnerId(long ownerId) {
        this.ownerId = ownerId;
    }

    public void setOwnerType(int ownerType) {
        this.ownerType = ownerType;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setSubsCount(int subsCount) {
        this.subsCount = subsCount;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.cfid);
        dest.writeLong(this.creatorId);
        dest.writeString(this.folderName);
        dest.writeInt(this.f46914id);
        dest.writeLong(this.norder);
        dest.writeLong(this.inserttime);
        dest.writeLong(this.ownerId);
        dest.writeInt(this.ownerType);
        dest.writeString(this.path);
        dest.writeInt(this.status);
        dest.writeInt(this.subsCount);
    }
}
