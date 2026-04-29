package com.chaoxing.mobile.rss;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class RssSiteInfo implements Parcelable {
    public static final Parcelable.Creator<RssSiteInfo> CREATOR = new C21845a();
    private String abstracts;
    private String alreadyReadedUsers;
    private String article;
    private String articleLink;
    private String cover;

    /* renamed from: id */
    private String f80519id;
    private long insertTime;
    private String pubData;
    private int resourceType;
    private String reversion;
    private String source;
    private String sourceUrl;
    private String title;
    private int version;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rss.RssSiteInfo$a */
    public class C21845a implements Parcelable.Creator<RssSiteInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RssSiteInfo createFromParcel(Parcel source) {
            return new RssSiteInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RssSiteInfo[] newArray(int size) {
            return new RssSiteInfo[size];
        }
    }

    public RssSiteInfo(Parcel source) {
        this.f80519id = source.readString();
        this.title = source.readString();
        this.cover = source.readString();
        this.pubData = source.readString();
        this.article = source.readString();
        this.abstracts = source.readString();
        this.articleLink = source.readString();
        this.resourceType = source.readInt();
        this.insertTime = source.readInt();
        this.alreadyReadedUsers = source.readString();
        this.source = source.readString();
        this.sourceUrl = source.readString();
        this.version = source.readInt();
        this.reversion = source.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAbstracts() {
        return this.abstracts;
    }

    public String getAlreadyReadedUsers() {
        return this.alreadyReadedUsers;
    }

    public String getArticle() {
        return this.article;
    }

    public String getArticleLink() {
        return this.articleLink;
    }

    public String getCover() {
        return this.cover;
    }

    public String getId() {
        return this.f80519id;
    }

    public long getInsertTime() {
        return this.insertTime;
    }

    public String getPubData() {
        return this.pubData;
    }

    public int getResourceType() {
        return this.resourceType;
    }

    public String getReversion() {
        return this.reversion;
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

    public void setAbstracts(String abstracts) {
        this.abstracts = abstracts;
    }

    public void setAlreadyReadedUsers(String alreadyReadedUsers) {
        this.alreadyReadedUsers = alreadyReadedUsers;
    }

    public void setArticle(String article) {
        this.article = article;
    }

    public void setArticleLink(String articleLink) {
        this.articleLink = articleLink;
    }

    public void setCover(String cover) {
        this.cover = cover;
    }

    public void setId(String id2) {
        this.f80519id = id2;
    }

    public void setInsertTime(long insertTime) {
        this.insertTime = insertTime;
    }

    public void setPubData(String pubData) {
        this.pubData = pubData;
    }

    public void setResourceType(int resourceType) {
        this.resourceType = resourceType;
    }

    public void setReversion(String reversion) {
        this.reversion = reversion;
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

    public String toString() {
        return "RssSiteInfo [id=" + this.f80519id + ", title=" + this.title + ", cover=" + this.cover + ", pubData=" + this.pubData + ", article=" + this.article + ", abstracts=" + this.abstracts + ", articleLink=" + this.articleLink + ", resourceType=" + this.resourceType + ", insertTime=" + this.insertTime + ", alreadyReadedUsers=" + this.alreadyReadedUsers + ", source=" + this.source + ", sourceUrl=" + this.sourceUrl + ", version=" + this.version + ", reversion=" + this.reversion + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f80519id);
        dest.writeString(this.title);
        dest.writeString(this.cover);
        dest.writeString(this.pubData);
        dest.writeString(this.article);
        dest.writeString(this.abstracts);
        dest.writeString(this.articleLink);
        dest.writeInt(this.resourceType);
        dest.writeLong(this.insertTime);
        dest.writeString(this.alreadyReadedUsers);
        dest.writeString(this.source);
        dest.writeString(this.sourceUrl);
        dest.writeInt(this.version);
        dest.writeString(this.reversion);
    }

    public RssSiteInfo() {
    }
}
