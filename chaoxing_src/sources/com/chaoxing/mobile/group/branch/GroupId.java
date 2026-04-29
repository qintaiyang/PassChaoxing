package com.chaoxing.mobile.group.branch;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupId implements Parcelable {
    public static final Parcelable.Creator<GroupId> CREATOR = new C13734a();
    private String bbsId;
    private long folderId;

    /* renamed from: id */
    private String f47003id;
    private int isFolder;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupId$a */
    public class C13734a implements Parcelable.Creator<GroupId> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public GroupId createFromParcel(Parcel in2) {
            return new GroupId(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public GroupId[] newArray(int size) {
            return new GroupId[size];
        }
    }

    public GroupId() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public GroupId(Parcel in2) {
        this.f47003id = in2.readString();
        this.bbsId = in2.readString();
        this.isFolder = in2.readInt();
        this.folderId = in2.readLong();
    }

    public String getBbsId() {
        return this.bbsId;
    }

    public long getFolderId() {
        return this.folderId;
    }

    public String getId() {
        return this.f47003id;
    }

    public int getIsFolder() {
        return this.isFolder;
    }

    public void setBbsId(String bbsId) {
        this.bbsId = bbsId;
    }

    public void setFolderId(long folderId) {
        this.folderId = folderId;
    }

    public void setId(String id2) {
        this.f47003id = id2;
    }

    public void setIsFolder(int isFolder) {
        this.isFolder = isFolder;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f47003id);
        dest.writeString(this.bbsId);
        dest.writeInt(this.isFolder);
        dest.writeLong(this.folderId);
    }
}
