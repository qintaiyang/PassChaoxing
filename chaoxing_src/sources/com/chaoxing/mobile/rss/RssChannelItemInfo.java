package com.chaoxing.mobile.rss;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class RssChannelItemInfo implements Parcelable {
    public static final Parcelable.Creator<RssChannelItemInfo> CREATOR = new C21832a();
    private String adrCover;
    private String article;
    private String author;
    private String cataId;
    private String chnlUuid;
    private String deatilUrl;
    private String description;

    /* renamed from: id */
    private String f80470id;
    private long insertTime;
    private String iphCover;
    private String isbn;
    private String link;
    private String pubDate;
    private String reVersion;
    private int resourceType;
    private String siteName;
    private String source;
    private String sourceUrl;
    private String title;
    private int version;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rss.RssChannelItemInfo$a */
    public class C21832a implements Parcelable.Creator<RssChannelItemInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RssChannelItemInfo createFromParcel(Parcel source) {
            return new RssChannelItemInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RssChannelItemInfo[] newArray(int size) {
            return new RssChannelItemInfo[size];
        }
    }

    public RssChannelItemInfo(Parcel source) {
        this.version = 1;
        this.adrCover = source.readString();
        this.chnlUuid = source.readString();
        this.description = source.readString();
        this.f80470id = source.readString();
        this.insertTime = source.readLong();
        this.iphCover = source.readString();
        this.link = source.readString();
        this.pubDate = source.readString();
        this.title = source.readString();
        this.author = source.readString();
        this.article = source.readString();
        this.resourceType = source.readInt();
        this.isbn = source.readString();
        this.deatilUrl = source.readString();
        this.source = source.readString();
        this.sourceUrl = source.readString();
        this.cataId = source.readString();
        this.version = source.readInt();
        this.reVersion = source.readString();
        this.siteName = source.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAdrCover() {
        return this.adrCover;
    }

    public String getArticle() {
        return this.article;
    }

    public String getAuthor() {
        return this.author;
    }

    public String getCataId() {
        return this.cataId;
    }

    public String getChnlUuid() {
        return this.chnlUuid;
    }

    public String getDeatilUrl() {
        return this.deatilUrl;
    }

    public String getDescription() {
        return this.description;
    }

    public String getId() {
        return this.f80470id;
    }

    public long getInsertTime() {
        return this.insertTime;
    }

    public String getIphCover() {
        return this.iphCover;
    }

    public String getIsbn() {
        return this.isbn;
    }

    public String getLink() {
        return this.link;
    }

    public String getPubDate() {
        return this.pubDate;
    }

    public String getReVersion() {
        return this.reVersion;
    }

    public int getResourceType() {
        return this.resourceType;
    }

    public String getSiteName() {
        return this.siteName;
    }

    public String getSource() {
        return this.source;
    }

    public String getSourceUrl() {
        return this.sourceUrl;
    }

    public String getTitle() {
        return this.title;
    }

    public int getVersion() {
        return this.version;
    }

    public void setAdrCover(String adrCover) {
        this.adrCover = adrCover;
    }

    public void setArticle(String article) {
        this.article = article;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setCataId(String cataId) {
        this.cataId = cataId;
    }

    public void setChnlUuid(String chnlUuid) {
        this.chnlUuid = chnlUuid;
    }

    public void setDeatilUrl(String deatilUrl) {
        this.deatilUrl = deatilUrl;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setId(String id2) {
        this.f80470id = id2;
    }

    public void setInsertTime(long insertTime) {
        this.insertTime = insertTime;
    }

    public void setIphCover(String iphCover) {
        this.iphCover = iphCover;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public void setPubDate(String pubDate) {
        this.pubDate = pubDate;
    }

    public void setReVersion(String reVersion) {
        this.reVersion = reVersion;
    }

    public void setResourceType(int resourceType) {
        this.resourceType = resourceType;
    }

    public void setSiteName(String siteName) {
        this.siteName = siteName;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public void setSourceUrl(String sourceUrl) {
        this.sourceUrl = sourceUrl;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.adrCover);
        dest.writeString(this.chnlUuid);
        dest.writeString(this.description);
        dest.writeString(this.f80470id);
        dest.writeLong(this.insertTime);
        dest.writeString(this.iphCover);
        dest.writeString(this.link);
        dest.writeString(this.pubDate);
        dest.writeString(this.title);
        dest.writeString(this.author);
        dest.writeString(this.article);
        dest.writeInt(this.resourceType);
        dest.writeString(this.isbn);
        dest.writeString(this.deatilUrl);
        dest.writeString(this.source);
        dest.writeString(this.sourceUrl);
        dest.writeString(this.cataId);
        dest.writeInt(this.version);
        dest.writeString(this.reVersion);
        dest.writeString(this.siteName);
    }

    public RssChannelItemInfo() {
        this.version = 1;
    }
}
