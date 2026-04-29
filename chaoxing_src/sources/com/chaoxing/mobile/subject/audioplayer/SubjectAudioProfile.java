package com.chaoxing.mobile.subject.audioplayer;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SubjectAudioProfile implements Parcelable {
    public static final Parcelable.Creator<SubjectAudioProfile> CREATOR = new C22692a();
    private String duration;
    private String mediaId;
    private String mediaInfoUrl;
    private String mediaLocalPath;
    private String mediaLogoURL;
    private String mediaPath;
    private String mediaTitle;
    private String sourceUrl;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.subject.audioplayer.SubjectAudioProfile$a */
    public class C22692a implements Parcelable.Creator<SubjectAudioProfile> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SubjectAudioProfile createFromParcel(Parcel in2) {
            return new SubjectAudioProfile(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SubjectAudioProfile[] newArray(int size) {
            return new SubjectAudioProfile[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getDuration() {
        return this.duration;
    }

    public String getMediaId() {
        return this.mediaId;
    }

    public String getMediaInfoUrl() {
        return this.mediaInfoUrl;
    }

    public String getMediaLocalPath() {
        return this.mediaLocalPath;
    }

    public String getMediaLogoURL() {
        return this.mediaLogoURL;
    }

    public String getMediaPath() {
        return this.mediaPath;
    }

    public String getMediaTitle() {
        return this.mediaTitle;
    }

    public String getSourceUrl() {
        return this.sourceUrl;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public void setMediaId(String mediaId) {
        this.mediaId = mediaId;
    }

    public void setMediaInfoUrl(String mediaInfoUrl) {
        this.mediaInfoUrl = mediaInfoUrl;
    }

    public void setMediaLocalPath(String mediaLocalPath) {
        this.mediaLocalPath = mediaLocalPath;
    }

    public void setMediaLogoURL(String mediaLogoURL) {
        this.mediaLogoURL = mediaLogoURL;
    }

    public void setMediaPath(String mediaPath) {
        this.mediaPath = mediaPath;
    }

    public void setMediaTitle(String mediaTitle) {
        this.mediaTitle = mediaTitle;
    }

    public void setSourceUrl(String sourceUrl) {
        this.sourceUrl = sourceUrl;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.mediaId);
        dest.writeString(this.mediaTitle);
        dest.writeString(this.mediaLogoURL);
        dest.writeString(this.mediaLocalPath);
        dest.writeString(this.mediaPath);
        dest.writeString(this.mediaInfoUrl);
        dest.writeString(this.duration);
        dest.writeString(this.sourceUrl);
    }

    public SubjectAudioProfile(Parcel in2) {
        this.mediaId = in2.readString();
        this.mediaTitle = in2.readString();
        this.mediaLogoURL = in2.readString();
        this.mediaLocalPath = in2.readString();
        this.mediaPath = in2.readString();
        this.mediaInfoUrl = in2.readString();
        this.duration = in2.readString();
        this.sourceUrl = in2.readString();
    }
}
