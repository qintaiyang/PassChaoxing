package com.chaoxing.mobile.study.home.mainpage.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RecommendVideo implements Parcelable {
    public static final Parcelable.Creator<RecommendVideo> CREATOR = new C22249a();
    private String duration;
    private String imageUrl;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.bean.RecommendVideo$a */
    public class C22249a implements Parcelable.Creator<RecommendVideo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RecommendVideo createFromParcel(Parcel in2) {
            return new RecommendVideo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RecommendVideo[] newArray(int size) {
            return new RecommendVideo[size];
        }
    }

    public RecommendVideo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RecommendVideo(Parcel in2) {
        this.imageUrl = in2.readString();
        this.duration = in2.readString();
    }

    public String getDuration() {
        return this.duration;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.imageUrl);
        dest.writeString(this.duration);
    }
}
