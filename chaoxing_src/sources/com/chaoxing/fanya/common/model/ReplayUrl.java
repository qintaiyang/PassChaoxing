package com.chaoxing.fanya.common.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ReplayUrl implements Parcelable {
    public static final Parcelable.Creator<ReplayUrl> CREATOR = new C7418a();
    private String m3u8Url;
    private String mp4Url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.common.model.ReplayUrl$a */
    public class C7418a implements Parcelable.Creator<ReplayUrl> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ReplayUrl createFromParcel(Parcel in2) {
            return new ReplayUrl(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ReplayUrl[] newArray(int size) {
            return new ReplayUrl[size];
        }
    }

    public ReplayUrl() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ReplayUrl(Parcel in2) {
        this.mp4Url = in2.readString();
        this.m3u8Url = in2.readString();
    }

    public String getM3u8Url() {
        return this.m3u8Url;
    }

    public String getMp4Url() {
        return this.mp4Url;
    }

    public void setM3u8Url(String m3u8Url) {
        this.m3u8Url = m3u8Url;
    }

    public void setMp4Url(String mp4Url) {
        this.mp4Url = mp4Url;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.mp4Url);
        dest.writeString(this.m3u8Url);
    }
}
