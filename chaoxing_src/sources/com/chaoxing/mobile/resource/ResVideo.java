package com.chaoxing.mobile.resource;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ResVideo implements Parcelable {
    public static final Parcelable.Creator<ResVideo> CREATOR = new C20916a();
    private int candownload;
    private String creator;
    private String imgUrl;
    private String seriesid;
    private String title;
    private String videoItemUrl;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResVideo$a */
    public class C20916a implements Parcelable.Creator<ResVideo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResVideo createFromParcel(Parcel source) {
            return new ResVideo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ResVideo[] newArray(int size) {
            return new ResVideo[size];
        }
    }

    public ResVideo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ResVideo(Parcel in2) {
        this.title = in2.readString();
        this.seriesid = in2.readString();
        this.candownload = in2.readInt();
        this.imgUrl = in2.readString();
        this.creator = in2.readString();
        this.videoItemUrl = in2.readString();
    }

    public int getCandownload() {
        return this.candownload;
    }

    public String getCreator() {
        return this.creator;
    }

    public String getImgUrl() {
        return this.imgUrl;
    }

    public String getSeriesid() {
        return this.seriesid;
    }

    public String getTitle() {
        return this.title;
    }

    public String getVideoItemUrl() {
        return this.videoItemUrl;
    }

    public void setCandownload(int candownload) {
        this.candownload = candownload;
    }

    public void setCreator(String creator) {
        this.creator = creator;
    }

    public void setImgUrl(String imgUrl) {
        this.imgUrl = imgUrl;
    }

    public void setSeriesid(String seriesid) {
        this.seriesid = seriesid;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setVideoItemUrl(String videoItemUrl) {
        this.videoItemUrl = videoItemUrl;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.title);
        dest.writeString(this.seriesid);
        dest.writeInt(this.candownload);
        dest.writeString(this.imgUrl);
        dest.writeString(this.creator);
        dest.writeString(this.videoItemUrl);
    }
}
