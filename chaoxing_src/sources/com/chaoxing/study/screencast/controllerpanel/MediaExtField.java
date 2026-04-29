package com.chaoxing.study.screencast.controllerpanel;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MediaExtField implements Parcelable {
    public static final Parcelable.Creator<MediaExtField> CREATOR = new C24750a();
    private long duration;
    private String durationStr;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.controllerpanel.MediaExtField$a */
    public class C24750a implements Parcelable.Creator<MediaExtField> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MediaExtField createFromParcel(Parcel parcel) {
            return new MediaExtField(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MediaExtField[] newArray(int i11) {
            return new MediaExtField[i11];
        }
    }

    public MediaExtField() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MediaExtField(Parcel parcel) {
        this.url = parcel.readString();
        this.duration = parcel.readLong();
        this.durationStr = parcel.readString();
    }

    public long getDuration() {
        return this.duration;
    }

    public String getDurationStr() {
        return this.durationStr;
    }

    public String getUrl() {
        return this.url;
    }

    public void setDuration(long j11) {
        this.duration = j11;
    }

    public void setDurationStr(String str) {
        this.durationStr = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.url);
        parcel.writeLong(this.duration);
        parcel.writeString(this.durationStr);
    }
}
