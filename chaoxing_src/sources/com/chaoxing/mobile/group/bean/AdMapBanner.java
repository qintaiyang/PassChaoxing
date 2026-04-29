package com.chaoxing.mobile.group.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class AdMapBanner implements Parcelable {
    public static final Parcelable.Creator<AdMapBanner> CREATOR = new C13676a();
    private String AppUrl;
    private String coverUrl;
    private int height;
    private int width;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.AdMapBanner$a */
    public class C13676a implements Parcelable.Creator<AdMapBanner> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AdMapBanner createFromParcel(Parcel in2) {
            return new AdMapBanner(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AdMapBanner[] newArray(int size) {
            return new AdMapBanner[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAppUrl() {
        return this.AppUrl;
    }

    public String getCoverUrl() {
        return this.coverUrl;
    }

    public int getHeight() {
        return this.height;
    }

    public int getWidth() {
        return this.width;
    }

    public void setAppUrl(String appUrl) {
        this.AppUrl = appUrl;
    }

    public void setCoverUrl(String coverUrl) {
        this.coverUrl = coverUrl;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.coverUrl);
        dest.writeString(this.AppUrl);
        dest.writeInt(this.height);
        dest.writeInt(this.width);
    }

    public AdMapBanner(Parcel in2) {
        this.coverUrl = in2.readString();
        this.AppUrl = in2.readString();
        this.height = in2.readInt();
        this.width = in2.readInt();
    }
}
