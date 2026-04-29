package com.chaoxing.videoplayer.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class VideoItem implements Parcelable {
    public static final Parcelable.Creator<VideoItem> CREATOR = new C24987a();
    private VideoAddress address;
    private String author;
    private int duration;
    private String fileName;

    /* renamed from: id */
    private String f95266id;
    private String introduction;
    private String name;
    private String objectId;
    private String puid;
    private String screenShotUrl;
    private int size;
    private String subtitleUrl;
    private String thumbnailUrl;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.model.VideoItem$a */
    public class C24987a implements Parcelable.Creator<VideoItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public VideoItem createFromParcel(Parcel in2) {
            return new VideoItem(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public VideoItem[] newArray(int size) {
            return new VideoItem[size];
        }
    }

    public VideoItem(String objectId) {
        this.objectId = objectId;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public VideoAddress getAddress() {
        return this.address;
    }

    public String getAuthor() {
        return this.author;
    }

    public int getDuration() {
        return this.duration;
    }

    public String getFileName() {
        return this.fileName;
    }

    public String getId() {
        return this.f95266id;
    }

    public String getIntroduction() {
        return this.introduction;
    }

    public String getName() {
        return this.name;
    }

    public String getObjectId() {
        return this.objectId;
    }

    public String getPuid() {
        return this.puid;
    }

    public String getScreenShotUrl() {
        return this.screenShotUrl;
    }

    public int getSize() {
        return this.size;
    }

    public String getSubtitleUrl() {
        return this.subtitleUrl;
    }

    public String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public void setAddress(VideoAddress address) {
        this.address = address;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public void setId(String id2) {
        this.f95266id = id2;
    }

    public void setIntroduction(String introduction) {
        this.introduction = introduction;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setObjectId(String objectId) {
        this.objectId = objectId;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setScreenShotUrl(String screenShotUrl) {
        this.screenShotUrl = screenShotUrl;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public void setSubtitleUrl(String subtitleUrl) {
        this.subtitleUrl = subtitleUrl;
    }

    public void setThumbnailUrl(String thumbnailUrl) {
        this.thumbnailUrl = thumbnailUrl;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f95266id);
        dest.writeString(this.objectId);
        dest.writeString(this.name);
        dest.writeString(this.thumbnailUrl);
        dest.writeString(this.screenShotUrl);
        dest.writeString(this.author);
        dest.writeString(this.fileName);
        dest.writeString(this.introduction);
        dest.writeParcelable(this.address, flags);
        dest.writeInt(this.size);
        dest.writeInt(this.duration);
        dest.writeString(this.subtitleUrl);
        dest.writeString(this.puid);
    }

    public VideoItem(Parcel in2) {
        this.f95266id = in2.readString();
        this.objectId = in2.readString();
        this.name = in2.readString();
        this.thumbnailUrl = in2.readString();
        this.screenShotUrl = in2.readString();
        this.author = in2.readString();
        this.fileName = in2.readString();
        this.introduction = in2.readString();
        this.address = (VideoAddress) in2.readParcelable(VideoAddress.class.getClassLoader());
        this.size = in2.readInt();
        this.duration = in2.readInt();
        this.subtitleUrl = in2.readString();
        this.puid = in2.readString();
    }
}
