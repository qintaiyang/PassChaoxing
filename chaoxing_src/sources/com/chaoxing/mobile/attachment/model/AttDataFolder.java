package com.chaoxing.mobile.attachment.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.attachment.bean.AttGroup;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttDataFolder implements Parcelable {
    public static final Parcelable.Creator<AttDataFolder> CREATOR = new C8310a();
    private int folderId;
    private String folderName;
    private int folderType;
    private AttGroup groupInfo;
    private long parentFid;
    private int shareType;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.model.AttDataFolder$a */
    public class C8310a implements Parcelable.Creator<AttDataFolder> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttDataFolder createFromParcel(Parcel parcel) {
            return new AttDataFolder(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttDataFolder[] newArray(int i11) {
            return new AttDataFolder[i11];
        }
    }

    public AttDataFolder() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AttDataFolder(Parcel parcel) {
        this.folderId = parcel.readInt();
        this.folderName = parcel.readString();
        this.folderType = parcel.readInt();
        this.parentFid = parcel.readLong();
        this.shareType = parcel.readInt();
        this.groupInfo = (AttGroup) parcel.readParcelable(AttGroup.class.getClassLoader());
    }

    public int getFolderId() {
        return this.folderId;
    }

    public String getFolderName() {
        return this.folderName;
    }

    public int getFolderType() {
        return this.folderType;
    }

    public AttGroup getGroupInfo() {
        return this.groupInfo;
    }

    public long getParentFid() {
        return this.parentFid;
    }

    public int getShareType() {
        return this.shareType;
    }

    public void setFolderId(int i11) {
        this.folderId = i11;
    }

    public void setFolderName(String str) {
        this.folderName = str;
    }

    public void setFolderType(int i11) {
        this.folderType = i11;
    }

    public void setGroupInfo(AttGroup attGroup) {
        this.groupInfo = attGroup;
    }

    public void setParentFid(long j11) {
        this.parentFid = j11;
    }

    public void setShareType(int i11) {
        this.shareType = i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.folderId);
        parcel.writeString(this.folderName);
        parcel.writeInt(this.folderType);
        parcel.writeLong(this.parentFid);
        parcel.writeInt(this.shareType);
        parcel.writeParcelable(this.groupInfo, i11);
    }
}
