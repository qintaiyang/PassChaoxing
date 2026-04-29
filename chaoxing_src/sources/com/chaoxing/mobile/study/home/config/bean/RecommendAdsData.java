package com.chaoxing.mobile.study.home.config.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RecommendAdsData implements Parcelable {
    public static final Parcelable.Creator<RecommendAdsData> CREATOR = new C22125a();
    public List<RecommendAds> adsList;
    public List<BannerBean> bannerListV2;
    public int isSearch;
    public String searchUrl;
    public String sourceUrl;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.config.bean.RecommendAdsData$a */
    public class C22125a implements Parcelable.Creator<RecommendAdsData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RecommendAdsData createFromParcel(Parcel in2) {
            return new RecommendAdsData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RecommendAdsData[] newArray(int size) {
            return new RecommendAdsData[size];
        }
    }

    public RecommendAdsData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RecommendAdsData(Parcel in2) {
        this.isSearch = in2.readInt();
        this.searchUrl = in2.readString();
        this.sourceUrl = in2.readString();
        this.adsList = in2.createTypedArrayList(RecommendAds.CREATOR);
        this.bannerListV2 = in2.createTypedArrayList(BannerBean.CREATOR);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.isSearch);
        dest.writeString(this.searchUrl);
        dest.writeString(this.sourceUrl);
        dest.writeTypedList(this.adsList);
        dest.writeTypedList(this.bannerListV2);
    }
}
