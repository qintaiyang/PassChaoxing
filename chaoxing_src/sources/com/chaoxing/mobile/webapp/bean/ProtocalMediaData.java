package com.chaoxing.mobile.webapp.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ProtocalMediaData implements Parcelable {
    public static final Parcelable.Creator<ProtocalMediaData> CREATOR = new C22884a();
    private int duration;
    private String mediaId;
    private String mediaInfoUrl;
    private String mediaPath;
    private String mediaTitle;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.bean.ProtocalMediaData$a */
    public class C22884a implements Parcelable.Creator<ProtocalMediaData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ProtocalMediaData createFromParcel(Parcel in2) {
            return new ProtocalMediaData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ProtocalMediaData[] newArray(int size) {
            return new ProtocalMediaData[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getDuration() {
        return this.duration;
    }

    public String getMediaId() {
        return this.mediaId;
    }

    public String getMediaInfoUrl() {
        return this.mediaInfoUrl;
    }

    public String getMediaPath() {
        return this.mediaPath;
    }

    public String getMediaTitle() {
        return this.mediaTitle;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public void setMediaId(String mediaId) {
        this.mediaId = mediaId;
    }

    public void setMediaInfoUrl(String mediaInfoUrl) {
        this.mediaInfoUrl = mediaInfoUrl;
    }

    public void setMediaPath(String mediaPath) {
        this.mediaPath = mediaPath;
    }

    public void setMediaTitle(String mediaTitle) {
        this.mediaTitle = mediaTitle;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.mediaId);
        dest.writeString(this.mediaPath);
        dest.writeString(this.mediaInfoUrl);
        dest.writeString(this.mediaTitle);
        dest.writeInt(this.duration);
    }

    public ProtocalMediaData(Parcel in2) {
        this.mediaId = in2.readString();
        this.mediaPath = in2.readString();
        this.mediaInfoUrl = in2.readString();
        this.mediaTitle = in2.readString();
        this.duration = in2.readInt();
    }
}
