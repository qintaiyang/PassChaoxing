package com.chaoxing.libhtmleditor.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class EditorUpdateResponse implements Parcelable {
    public static final Parcelable.Creator<EditorUpdateResponse> CREATOR = new C7669a();
    private String downloadUrl;
    private long fileSize;
    private int version;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.bean.EditorUpdateResponse$a */
    public class C7669a implements Parcelable.Creator<EditorUpdateResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public EditorUpdateResponse createFromParcel(Parcel parcel) {
            return new EditorUpdateResponse(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public EditorUpdateResponse[] newArray(int i11) {
            return new EditorUpdateResponse[i11];
        }
    }

    public EditorUpdateResponse() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public EditorUpdateResponse(Parcel parcel) {
        this.downloadUrl = parcel.readString();
        this.version = parcel.readInt();
        this.fileSize = parcel.readLong();
    }

    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    public long getFileSize() {
        return this.fileSize;
    }

    public int getVersion() {
        return this.version;
    }

    public void setDownloadUrl(String str) {
        this.downloadUrl = str;
    }

    public void setFileSize(long j11) {
        this.fileSize = j11;
    }

    public void setVersion(int i11) {
        this.version = i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.downloadUrl);
        parcel.writeInt(this.version);
        parcel.writeLong(this.fileSize);
    }
}
