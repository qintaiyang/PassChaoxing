package com.chaoxing.mobile.rss;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class NPSiteInfo extends RssSiteInfo {
    public static final Parcelable.Creator<NPSiteInfo> CREATOR = new C21828a();
    private String articleLink;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rss.NPSiteInfo$a */
    public class C21828a implements Parcelable.Creator<NPSiteInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NPSiteInfo createFromParcel(Parcel source) {
            return new NPSiteInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NPSiteInfo[] newArray(int size) {
            return new NPSiteInfo[size];
        }
    }

    public NPSiteInfo(Parcel source) {
        super(source);
        this.articleLink = source.readString();
    }

    @Override // com.chaoxing.mobile.rss.RssSiteInfo, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.chaoxing.mobile.rss.RssSiteInfo
    public String getArticleLink() {
        return this.articleLink;
    }

    @Override // com.chaoxing.mobile.rss.RssSiteInfo
    public void setArticleLink(String articleLink) {
        this.articleLink = articleLink;
    }

    public NPSiteInfo() {
    }

    @Override // com.chaoxing.mobile.rss.RssSiteInfo, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
        dest.writeString(this.articleLink);
    }
}
