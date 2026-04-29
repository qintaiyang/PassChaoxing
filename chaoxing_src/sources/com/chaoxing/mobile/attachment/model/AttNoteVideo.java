package com.chaoxing.mobile.attachment.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttNoteVideo implements Parcelable {
    public static final Parcelable.Creator<AttNoteVideo> CREATOR = new C8319a();
    private String coverUrl;
    private long createTime;
    private long fileLength;
    private String fileTitle;
    private String file_path;
    private String objectId;
    private String objectId2;
    private String resid;
    private String subObjectJsonString;
    private String thumbnails_url;
    private String type;
    private String url;
    private int videoHeight;
    private long videoLength;
    private int videoWidth;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.model.AttNoteVideo$a */
    public class C8319a implements Parcelable.Creator<AttNoteVideo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttNoteVideo createFromParcel(Parcel parcel) {
            return new AttNoteVideo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttNoteVideo[] newArray(int i11) {
            return new AttNoteVideo[i11];
        }
    }

    public AttNoteVideo() {
        this.thumbnails_url = "";
        this.coverUrl = "";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCoverUrl() {
        return TextUtils.isEmpty(this.coverUrl) ? this.thumbnails_url : this.coverUrl;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public long getFileLength() {
        return this.fileLength;
    }

    public String getFileTitle() {
        return this.fileTitle;
    }

    public String getFile_path() {
        return this.file_path;
    }

    public String getObjectId() {
        return this.objectId;
    }

    public String getObjectId2() {
        return this.objectId2;
    }

    public String getResid() {
        return this.resid;
    }

    public String getSubObjectJsonString() {
        return this.subObjectJsonString;
    }

    public String getType() {
        return this.type;
    }

    public String getUrl() {
        return this.url;
    }

    public int getVideoHeight() {
        return this.videoHeight;
    }

    public long getVideoLength() {
        return this.videoLength;
    }

    public int getVideoWidth() {
        return this.videoWidth;
    }

    public void setCoverUrl(String str) {
        this.coverUrl = str;
    }

    public void setCreateTime(long j11) {
        this.createTime = j11;
    }

    public void setFileLength(long j11) {
        this.fileLength = j11;
    }

    public void setFileTitle(String str) {
        this.fileTitle = str;
    }

    public void setFile_path(String str) {
        this.file_path = str;
    }

    public void setObjectId(String str) {
        this.objectId = str;
    }

    public void setObjectId2(String str) {
        this.objectId2 = str;
    }

    public void setResid(String str) {
        this.resid = str;
    }

    public void setSubObjectJsonString(String str) {
        this.subObjectJsonString = str;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setVideoHeight(int i11) {
        this.videoHeight = i11;
    }

    public void setVideoLength(long j11) {
        this.videoLength = j11;
    }

    public void setVideoWidth(int i11) {
        this.videoWidth = i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.fileTitle);
        parcel.writeString(this.url);
        parcel.writeLong(this.videoLength);
        parcel.writeLong(this.fileLength);
        parcel.writeLong(this.createTime);
        parcel.writeString(this.objectId);
        parcel.writeString(this.objectId2);
        parcel.writeString(this.type);
        parcel.writeString(this.thumbnails_url);
        parcel.writeString(this.coverUrl);
        parcel.writeInt(this.videoWidth);
        parcel.writeInt(this.videoHeight);
        parcel.writeString(this.file_path);
        parcel.writeString(this.resid);
        parcel.writeString(this.subObjectJsonString);
    }

    public AttNoteVideo(Parcel parcel) {
        this.thumbnails_url = "";
        this.coverUrl = "";
        this.fileTitle = parcel.readString();
        this.url = parcel.readString();
        this.videoLength = parcel.readLong();
        this.fileLength = parcel.readLong();
        this.createTime = parcel.readLong();
        this.objectId = parcel.readString();
        this.objectId2 = parcel.readString();
        this.type = parcel.readString();
        this.thumbnails_url = parcel.readString();
        this.coverUrl = parcel.readString();
        this.videoWidth = parcel.readInt();
        this.videoHeight = parcel.readInt();
        this.file_path = parcel.readString();
        this.resid = parcel.readString();
        this.subObjectJsonString = parcel.readString();
    }
}
