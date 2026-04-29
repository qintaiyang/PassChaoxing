package com.chaoxing.study.screencast.controllerpanel;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MediaData implements Parcelable {
    public static final Parcelable.Creator<MediaData> CREATOR = new C24749a();
    private long duration;
    private String mediaInfoPath;
    private String mediaPath;
    private String objectId;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.controllerpanel.MediaData$a */
    public class C24749a implements Parcelable.Creator<MediaData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MediaData createFromParcel(Parcel parcel) {
            return new MediaData(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MediaData[] newArray(int i11) {
            return new MediaData[i11];
        }
    }

    public MediaData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MediaData(String str, String str2) {
        this.mediaPath = str;
        this.title = str2;
    }

    public long getDuration() {
        return this.duration;
    }

    public String getMediaInfoPath() {
        return this.mediaInfoPath;
    }

    public String getMediaPath() {
        return this.mediaPath;
    }

    public String getObjectId() {
        return this.objectId;
    }

    public String getTitle() {
        return this.title;
    }

    public void setDuration(long j11) {
        this.duration = j11;
    }

    public void setMediaInfoPath(String str) {
        this.mediaInfoPath = str;
    }

    public void setMediaPath(String str) {
        this.mediaPath = str;
    }

    public void setObjectId(String str) {
        this.objectId = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.mediaPath);
        parcel.writeString(this.mediaInfoPath);
        parcel.writeString(this.title);
        parcel.writeLong(this.duration);
        parcel.writeString(this.objectId);
    }

    public MediaData(String str, String str2, String str3) {
        this.mediaPath = str;
        this.mediaInfoPath = str2;
        this.title = str3;
    }

    public MediaData(String str, String str2, String str3, long j11, String str4) {
        this.mediaPath = str;
        this.mediaInfoPath = str2;
        this.title = str3;
        this.duration = j11;
        this.objectId = str4;
    }

    public MediaData(Parcel parcel) {
        this.mediaPath = parcel.readString();
        this.mediaInfoPath = parcel.readString();
        this.title = parcel.readString();
        this.duration = parcel.readLong();
        this.objectId = parcel.readString();
    }
}
