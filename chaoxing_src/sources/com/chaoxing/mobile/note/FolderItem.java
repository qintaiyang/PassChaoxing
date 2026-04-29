package com.chaoxing.mobile.note;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class FolderItem implements Parcelable {
    public static final Parcelable.Creator<FolderItem> CREATOR = new C17277a();
    private String cid;
    private String folderName;
    private int openedState;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.FolderItem$a */
    public class C17277a implements Parcelable.Creator<FolderItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FolderItem createFromParcel(Parcel source) {
            return new FolderItem(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FolderItem[] newArray(int size) {
            return new FolderItem[size];
        }
    }

    public FolderItem() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public FolderItem(Parcel in2) {
        this.cid = in2.readString();
        this.folderName = in2.readString();
        this.openedState = in2.readInt();
    }

    public String getCid() {
        return this.cid;
    }

    public String getFolderName() {
        return this.folderName;
    }

    public int getOpenedState() {
        return this.openedState;
    }

    public void setCid(String cid) {
        this.cid = cid;
    }

    public void setFolderName(String folderName) {
        this.folderName = folderName;
    }

    public void setOpenedState(int openedState) {
        this.openedState = openedState;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.cid);
        dest.writeString(this.folderName);
        dest.writeInt(this.openedState);
    }
}
