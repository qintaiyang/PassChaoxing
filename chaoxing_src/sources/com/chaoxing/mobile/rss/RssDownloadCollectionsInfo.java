package com.chaoxing.mobile.rss;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class RssDownloadCollectionsInfo extends RssCollectionsInfo {
    public static final Parcelable.Creator<RssDownloadCollectionsInfo> CREATOR = new C21839a();
    public static final int DOWNLOAD_CANCELED = -3;
    public static final int DOWNLOAD_FAILED = -2;
    public static final int DOWNLOAD_WAITING = -1;
    private int percent;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rss.RssDownloadCollectionsInfo$a */
    public class C21839a implements Parcelable.Creator<RssDownloadCollectionsInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RssDownloadCollectionsInfo createFromParcel(Parcel source) {
            return new RssDownloadCollectionsInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RssDownloadCollectionsInfo[] newArray(int size) {
            return new RssDownloadCollectionsInfo[size];
        }
    }

    public RssDownloadCollectionsInfo(Parcel source) {
        super(source);
        this.percent = -1;
        this.percent = source.readInt();
    }

    @Override // com.chaoxing.mobile.rss.RssCollectionsInfo, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getPercent() {
        return this.percent;
    }

    public void setPercent(int percent) {
        this.percent = percent;
    }

    @Override // com.chaoxing.mobile.rss.RssCollectionsInfo, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.percent);
    }

    public RssDownloadCollectionsInfo(RssCollectionsInfo collectionInfo) {
        this.percent = -1;
        setAbstracts(collectionInfo.getAbstracts());
        setCover(collectionInfo.getCover());
        setLastUpdate(collectionInfo.getLastUpdate());
        setOrder(collectionInfo.getOrder());
        setOwner(collectionInfo.getOwner());
        setReadOffline(collectionInfo.getReadOffline());
        setSiteId(collectionInfo.getSiteId());
        setSiteName(collectionInfo.getSiteName());
        setResourceType(collectionInfo.getResourceType());
    }
}
