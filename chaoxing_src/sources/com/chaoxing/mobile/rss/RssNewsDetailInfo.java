package com.chaoxing.mobile.rss;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class RssNewsDetailInfo extends RssChannelItemInfo {
    public static final Parcelable.Creator<RssNewsDetailInfo> CREATOR = new C21844a();
    public static final int NEW_VERSON = 1;
    public static final int OLD_VERSON = 0;
    private String article;
    private boolean isFavorite;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rss.RssNewsDetailInfo$a */
    public class C21844a implements Parcelable.Creator<RssNewsDetailInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RssNewsDetailInfo createFromParcel(Parcel source) {
            return new RssNewsDetailInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RssNewsDetailInfo[] newArray(int size) {
            return new RssNewsDetailInfo[size];
        }
    }

    public RssNewsDetailInfo(Parcel source) {
        super(source);
        this.article = source.readString();
        boolean[] zArr = new boolean[1];
        source.readBooleanArray(zArr);
        this.isFavorite = zArr[0];
    }

    @Override // com.chaoxing.mobile.rss.RssChannelItemInfo, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.chaoxing.mobile.rss.RssChannelItemInfo
    public String getArticle() {
        return this.article;
    }

    public boolean isFavorite() {
        return this.isFavorite;
    }

    @Override // com.chaoxing.mobile.rss.RssChannelItemInfo
    public void setArticle(String article) {
        this.article = article;
    }

    public void setFavorite(boolean isFavorite) {
        this.isFavorite = isFavorite;
    }

    @Override // com.chaoxing.mobile.rss.RssChannelItemInfo, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
        dest.writeString(this.article);
        dest.writeBooleanArray(new boolean[]{this.isFavorite});
    }

    public RssNewsDetailInfo() {
    }
}
