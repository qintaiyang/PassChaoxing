package com.chaoxing.mobile.resource;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class Folder implements Parcelable {
    public static final Parcelable.Creator<Folder> CREATOR = new C20816a();
    private FolderInfo folderInfo;
    private int messageCount;
    private Resource resource;
    private int resourceCount;
    private List<Folder> subList;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.Folder$a */
    public class C20816a implements Parcelable.Creator<Folder> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Folder createFromParcel(Parcel in2) {
            return new Folder(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Folder[] newArray(int size) {
            return new Folder[size];
        }
    }

    public Folder() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Folder(Parcel in2) {
        this.resource = (Resource) in2.readParcelable(Resource.class.getClassLoader());
        this.folderInfo = (FolderInfo) in2.readParcelable(FolderInfo.class.getClassLoader());
        this.subList = in2.createTypedArrayList(CREATOR);
        this.messageCount = in2.readInt();
        this.resourceCount = in2.readInt();
    }

    public FolderInfo getFolderInfo() {
        return this.folderInfo;
    }

    public int getMessageCount() {
        return this.messageCount;
    }

    public Resource getResource() {
        return this.resource;
    }

    public int getResourceCount() {
        return this.resourceCount;
    }

    public List<Folder> getSubList() {
        return this.subList;
    }

    public void setFolderInfo(FolderInfo folderInfo) {
        this.folderInfo = folderInfo;
    }

    public void setMessageCount(int messageCount) {
        this.messageCount = messageCount;
    }

    public void setResource(Resource resource) {
        this.resource = resource;
    }

    public void setResourceCount(int resourceCount) {
        this.resourceCount = resourceCount;
    }

    public void setSubList(List<Folder> subList) {
        this.subList = subList;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.resource, flags);
        dest.writeParcelable(this.folderInfo, flags);
        dest.writeTypedList(this.subList);
        dest.writeInt(this.messageCount);
        dest.writeInt(this.resourceCount);
    }
}
