package com.fanzhou.document;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RssFavoriteInfo implements Parcelable {
    public static final Parcelable.Creator<RssFavoriteInfo> CREATOR = new C25815a();
    private String abstracts;
    private String article;
    private String author;
    private String cataId;
    private String chnlUuid;
    private String cover;
    private String detailUrl;
    private long insertTime;
    private String isbn;
    private String newsId;
    private String owner;
    private String pubDate;
    private int resourceType;
    private String source;
    private String sourceUrl;
    private String title;
    private int version;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.document.RssFavoriteInfo$a */
    public class C25815a implements Parcelable.Creator<RssFavoriteInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RssFavoriteInfo createFromParcel(Parcel source) {
            return new RssFavoriteInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RssFavoriteInfo[] newArray(int size) {
            return new RssFavoriteInfo[size];
        }
    }

    public RssFavoriteInfo(Parcel source) {
        this.newsId = source.readString();
        this.title = source.readString();
        this.cover = source.readString();
        this.pubDate = source.readString();
        this.article = source.readString();
        this.abstracts = source.readString();
        this.insertTime = source.readLong();
        this.owner = source.readString();
        this.author = source.readString();
        this.isbn = source.readString();
        this.detailUrl = source.readString();
        this.resourceType = source.readInt();
        this.source = source.readString();
        this.sourceUrl = source.readString();
        this.chnlUuid = source.readString();
        this.cataId = source.readString();
        this.version = source.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void deleteOneOwner(String username) {
        String str = this.owner;
        if (str == null || str.equals("") || username == null || username.equals("")) {
            return;
        }
        String[] strArrSplit = this.owner.split(",");
        this.owner = "";
        for (String str2 : strArrSplit) {
            if (!str2.equals(username)) {
                if (this.owner.equals("")) {
                    this.owner = str2;
                } else {
                    this.owner += "," + str2;
                }
            }
        }
    }

    public String getAbstracts() {
        return this.abstracts;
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

    public String getCover() {
        return this.cover;
    }

    public String getDetailUrl() {
        return this.detailUrl;
    }

    public long getInsertTime() {
        return this.insertTime;
    }

    public String getIsbn() {
        return this.isbn;
    }

    public String getNewsId() {
        return this.newsId;
    }

    public String getOwner() {
        return this.owner;
    }

    public String getPubData() {
        return this.pubDate;
    }

    public int getResourceType() {
        return this.resourceType;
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

    public boolean isOneOwner(String username) {
        String str = this.owner;
        if (str != null && !str.equals("") && username != null && !username.equals("")) {
            for (String str2 : this.owner.split(",")) {
                if (str2.equals(username)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void setAbstracts(String abstracts) {
        this.abstracts = abstracts;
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

    public void setCover(String cover) {
        this.cover = cover;
    }

    public void setDetailUrl(String detailUrl) {
        this.detailUrl = detailUrl;
    }

    public void setInsertTime(long insertTime) {
        this.insertTime = insertTime;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void setNewsId(String newsId) {
        this.newsId = newsId;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public void setPubData(String pubDate) {
        this.pubDate = pubDate;
    }

    public void setResourceType(int resourceType) {
        this.resourceType = resourceType;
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
        dest.writeString(this.newsId);
        dest.writeString(this.title);
        dest.writeString(this.cover);
        dest.writeString(this.pubDate);
        dest.writeString(this.article);
        dest.writeString(this.abstracts);
        dest.writeLong(this.insertTime);
        dest.writeString(this.owner);
        dest.writeString(this.author);
        dest.writeString(this.isbn);
        dest.writeString(this.detailUrl);
        dest.writeInt(this.resourceType);
        dest.writeString(this.source);
        dest.writeString(this.sourceUrl);
        dest.writeString(this.chnlUuid);
        dest.writeString(this.cataId);
        dest.writeInt(this.version);
    }

    public RssFavoriteInfo() {
    }
}
