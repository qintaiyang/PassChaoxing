package com.chaoxing.mobile.attachment.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttNoticeFolder implements Parcelable {
    public static final Parcelable.Creator<AttNoticeFolder> CREATOR = new C8321a();
    private int fileId;
    private String name;
    private int sendFolder;
    private String uuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.model.AttNoticeFolder$a */
    public class C8321a implements Parcelable.Creator<AttNoticeFolder> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttNoticeFolder createFromParcel(Parcel parcel) {
            return new AttNoticeFolder(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttNoticeFolder[] newArray(int i11) {
            return new AttNoticeFolder[i11];
        }
    }

    public AttNoticeFolder() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AttNoticeFolder(Parcel parcel) {
        this.fileId = parcel.readInt();
        this.sendFolder = parcel.readInt();
        this.uuid = parcel.readString();
        this.name = parcel.readString();
    }

    public int getFileId() {
        return this.fileId;
    }

    public String getName() {
        return this.name;
    }

    public int getSendFolder() {
        return this.sendFolder;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setFileId(int i11) {
        this.fileId = i11;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setSendFolder(int i11) {
        this.sendFolder = i11;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.fileId);
        parcel.writeInt(this.sendFolder);
        parcel.writeString(this.uuid);
        parcel.writeString(this.name);
    }
}
