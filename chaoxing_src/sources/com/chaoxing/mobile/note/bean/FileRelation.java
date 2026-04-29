package com.chaoxing.mobile.note.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class FileRelation implements Parcelable {
    public static final Parcelable.Creator<FileRelation> CREATOR = new C17308a();
    private String crc;

    @Deprecated
    public String localPath;
    private String localUri;
    private String objectid;
    private String suffix;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.bean.FileRelation$a */
    public class C17308a implements Parcelable.Creator<FileRelation> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FileRelation createFromParcel(Parcel source) {
            return new FileRelation(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FileRelation[] newArray(int size) {
            return new FileRelation[size];
        }
    }

    public FileRelation() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public FileRelation(Parcel in2) {
        this.url = in2.readString();
        this.localUri = in2.readString();
        this.crc = in2.readString();
        this.suffix = in2.readString();
        this.objectid = in2.readString();
    }

    public String getCrc() {
        return this.crc;
    }

    public String getLocalUri() {
        return this.localUri;
    }

    public String getObjectid() {
        return this.objectid;
    }

    public String getSuffix() {
        return this.suffix;
    }

    public String getUrl() {
        return this.url;
    }

    public void setCrc(String crc) {
        this.crc = crc;
    }

    public void setLocalUri(String localUri) {
        this.localUri = localUri;
    }

    public void setObjectid(String objectid) {
        this.objectid = objectid;
    }

    public void setSuffix(String suffix) {
        this.suffix = suffix;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.url);
        dest.writeString(this.localUri);
        dest.writeString(this.crc);
        dest.writeString(this.suffix);
        dest.writeString(this.objectid);
    }
}
