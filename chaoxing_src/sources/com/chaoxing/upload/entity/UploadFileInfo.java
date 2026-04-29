package com.chaoxing.upload.entity;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class UploadFileInfo implements Parcelable {
    public static final Parcelable.Creator<UploadFileInfo> CREATOR = new C24880a();
    public static final int STATUS_FINISHED = 1;
    public static final int STATUS_PAUSED = 2;
    public static final int STATUS_UPLOADING = 0;
    public static int audioType = 2;
    public static int bookType = 1;
    private String abstracts;
    private String autor;
    private String booksource;
    private int completed;
    private int fileLength;
    private int fileType;
    private String localPath;
    private String md5;
    private String owner;
    private String title;
    private String upid;
    private long uploadTime;
    private String uploadUrl;
    private int uploadedLength;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.upload.entity.UploadFileInfo$a */
    public class C24880a implements Parcelable.Creator<UploadFileInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UploadFileInfo createFromParcel(Parcel source) {
            return new UploadFileInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UploadFileInfo[] newArray(int size) {
            return new UploadFileInfo[size];
        }
    }

    public UploadFileInfo(Parcel source) {
        this.upid = source.readString();
        this.title = source.readString();
        this.autor = source.readString();
        this.localPath = source.readString();
        this.abstracts = source.readString();
        this.booksource = source.readString();
        this.uploadTime = source.readLong();
        this.completed = source.readInt();
        this.fileType = source.readInt();
        this.uploadUrl = source.readString();
        this.owner = source.readString();
        this.md5 = source.readString();
        this.fileLength = source.readInt();
        this.uploadedLength = source.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o11) {
        return o11 != null && this.upid.equals(((UploadFileInfo) o11).upid);
    }

    public String getAbstracts() {
        return this.abstracts;
    }

    public String getAutor() {
        return this.autor;
    }

    public String getBooksource() {
        return this.booksource;
    }

    public int getCompleted() {
        return this.completed;
    }

    public int getFileLength() {
        return this.fileLength;
    }

    public int getFileType() {
        return this.fileType;
    }

    public String getLocalPath() {
        return this.localPath;
    }

    public String getMd5() {
        return this.md5;
    }

    public String getOwner() {
        return this.owner;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUpid() {
        return this.upid;
    }

    public long getUploadTime() {
        return this.uploadTime;
    }

    public String getUploadUrl() {
        return this.uploadUrl;
    }

    public int getUploadedLength() {
        return this.uploadedLength;
    }

    public void setAbstracts(String abstracts) {
        this.abstracts = abstracts;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setBooksource(String booksource) {
        this.booksource = booksource;
    }

    public void setCompleted(int completed) {
        this.completed = completed;
    }

    public void setFileLength(int fileLength) {
        this.fileLength = fileLength;
    }

    public void setFileType(int fileType) {
        this.fileType = fileType;
    }

    public void setLocalPath(String localPath) {
        this.localPath = localPath;
    }

    public void setMd5(String md5) {
        this.md5 = md5;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setUpid(String upid) {
        this.upid = upid;
    }

    public void setUploadTime(long uploadTime) {
        this.uploadTime = uploadTime;
    }

    public void setUploadUrl(String uploadUrl) {
        this.uploadUrl = uploadUrl;
    }

    public void setUploadedLength(int uploadedLength) {
        this.uploadedLength = uploadedLength;
    }

    public String toString() {
        return "BestLibsInfo [upid=" + this.upid + ", title=" + this.title + ", autor=" + this.autor + ", localPath=" + this.localPath + ", abstracts=" + this.abstracts + ", uploadTime=" + this.uploadTime + ", completed=" + this.completed + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.upid);
        dest.writeString(this.title);
        dest.writeString(this.autor);
        dest.writeString(this.localPath);
        dest.writeString(this.abstracts);
        dest.writeString(this.booksource);
        dest.writeLong(this.uploadTime);
        dest.writeInt(this.completed);
        dest.writeInt(this.fileType);
        dest.writeString(this.uploadUrl);
        dest.writeString(this.owner);
        dest.writeString(this.md5);
        dest.writeInt(this.fileLength);
        dest.writeInt(this.uploadedLength);
    }

    public UploadFileInfo() {
    }
}
