package com.chaoxing.reminder.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ReplayUrl implements Parcelable {
    public static final Parcelable.Creator<ReplayUrl> CREATOR = new C23971a();
    private String m3u8Url;
    private String mp4Url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reminder.bean.ReplayUrl$a */
    public class C23971a implements Parcelable.Creator<ReplayUrl> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ReplayUrl createFromParcel(Parcel parcel) {
            return new ReplayUrl(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ReplayUrl[] newArray(int i11) {
            return new ReplayUrl[i11];
        }
    }

    public ReplayUrl() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ReplayUrl(Parcel parcel) {
        this.mp4Url = parcel.readString();
        this.m3u8Url = parcel.readString();
    }

    public String getM3u8Url() {
        return this.m3u8Url;
    }

    public String getMp4Url() {
        return this.mp4Url;
    }

    public void setM3u8Url(String str) {
        this.m3u8Url = str;
    }

    public void setMp4Url(String str) {
        this.mp4Url = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.mp4Url);
        parcel.writeString(this.m3u8Url);
    }
}
