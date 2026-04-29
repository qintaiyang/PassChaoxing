package com.chaoxing.mobile.study.home.config.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RecommendAds implements Parcelable {
    public static final Parcelable.Creator<RecommendAds> CREATOR = new C22124a();
    private String cataid;
    public String cellType;
    public String des;
    public String imgUrl;
    public String name;
    public String nameColor;
    public int openType;
    public int toolbarType;
    public String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.config.bean.RecommendAds$a */
    public class C22124a implements Parcelable.Creator<RecommendAds> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RecommendAds createFromParcel(Parcel in2) {
            return new RecommendAds(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RecommendAds[] newArray(int size) {
            return new RecommendAds[size];
        }
    }

    public RecommendAds() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RecommendAds(Parcel in2) {
        this.cellType = in2.readString();
        this.name = in2.readString();
        this.imgUrl = in2.readString();
        this.url = in2.readString();
        this.des = in2.readString();
        this.toolbarType = in2.readInt();
        this.openType = in2.readInt();
        this.cataid = in2.readString();
    }

    public String getCataid() {
        return this.cataid;
    }

    public void setCataid(String cataid) {
        this.cataid = cataid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.cellType);
        dest.writeString(this.name);
        dest.writeString(this.imgUrl);
        dest.writeString(this.url);
        dest.writeString(this.des);
        dest.writeInt(this.toolbarType);
        dest.writeInt(this.openType);
        dest.writeString(this.cataid);
    }
}
