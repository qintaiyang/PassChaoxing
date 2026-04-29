package com.chaoxing.mobile.rss;

import android.os.Parcel;
import android.os.Parcelable;
import com.fanzhou.util.C26117w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class RssCollectionsInfo implements Parcelable {
    public static final Parcelable.Creator<RssCollectionsInfo> CREATOR = new C21838a();
    private String abstracts;
    private int audioEpisode;
    private String cateId;
    private String cateName;
    private String cover;
    private long lastUpdate;
    private String logoUrl;
    private String msg;
    private int order;
    private String owner;
    private int readOffline;
    private int resourceType;
    private String siteId;
    private String siteName;
    private String unitId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rss.RssCollectionsInfo$a */
    public class C21838a implements Parcelable.Creator<RssCollectionsInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RssCollectionsInfo createFromParcel(Parcel source) {
            return new RssCollectionsInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RssCollectionsInfo[] newArray(int size) {
            return new RssCollectionsInfo[size];
        }
    }

    public RssCollectionsInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o11) {
        if (o11 == null) {
            return false;
        }
        RssCollectionsInfo rssCollectionsInfo = (RssCollectionsInfo) o11;
        return C26117w.m106852d(this.siteId, rssCollectionsInfo.siteId) && C26117w.m106852d(this.siteName, rssCollectionsInfo.siteName) && C26117w.m106852d(this.cateId, rssCollectionsInfo.cateId) && C26117w.m106852d(this.cover, rssCollectionsInfo.cover) && this.audioEpisode == rssCollectionsInfo.audioEpisode;
    }

    public RssCollectionsInfo(Parcel in2) {
        this.siteId = in2.readString();
        this.siteName = in2.readString();
        this.cateId = in2.readString();
        this.cateName = in2.readString();
        this.logoUrl = in2.readString();
        this.cover = in2.readString();
        this.abstracts = in2.readString();
        this.readOffline = in2.readInt();
        this.owner = in2.readString();
        this.lastUpdate = in2.readLong();
        this.resourceType = in2.readInt();
        this.audioEpisode = in2.readInt();
        this.order = in2.readInt();
        this.unitId = in2.readString();
        this.msg = in2.readString();
    }

    public String getAbstracts() {
        return this.abstracts;
    }

    public int getAudioEpisode() {
        return this.audioEpisode;
    }

    public String getCateId() {
        return this.cateId;
    }

    public String getCateName() {
        return this.cateName;
    }

    public String getCover() {
        return this.cover;
    }

    public long getLastUpdate() {
        return this.lastUpdate;
    }

    public String getLogoUrl() {
        return this.logoUrl;
    }

    public String getMsg() {
        return this.msg;
    }

    public int getOrder() {
        return this.order;
    }

    public String getOwner() {
        return this.owner;
    }

    public int getReadOffline() {
        return this.readOffline;
    }

    public int getResourceType() {
        return this.resourceType;
    }

    public String getSiteId() {
        return this.siteId;
    }

    public String getSiteName() {
        return this.siteName;
    }

    public String getUnitId() {
        return this.unitId;
    }

    public boolean isOneOwner(String username) {
        String str = this.owner;
        if (str != null && !str.equals("")) {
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

    public void setAudioEpisode(int audioEpisode) {
        this.audioEpisode = audioEpisode;
    }

    public void setCateId(String cateId) {
        this.cateId = cateId;
    }

    public void setCateName(String cateName) {
        this.cateName = cateName;
    }

    public void setCover(String cover) {
        this.cover = cover;
    }

    public void setLastUpdate(long lastUpdate) {
        this.lastUpdate = lastUpdate;
    }

    public void setLogoUrl(String logoUrl) {
        this.logoUrl = logoUrl;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setOrder(int order) {
        this.order = order;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public void setReadOffline(int readOffline) {
        this.readOffline = readOffline;
    }

    public void setResourceType(int resourceType) {
        this.resourceType = resourceType;
    }

    public void setSiteId(String siteId) {
        this.siteId = siteId;
    }

    public void setSiteName(String siteName) {
        this.siteName = siteName;
    }

    public void setUnitId(String unitId) {
        this.unitId = unitId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.siteId);
        dest.writeString(this.siteName);
        dest.writeString(this.cateId);
        dest.writeString(this.cateName);
        dest.writeString(this.logoUrl);
        dest.writeString(this.cover);
        dest.writeString(this.abstracts);
        dest.writeInt(this.readOffline);
        dest.writeString(this.owner);
        dest.writeLong(this.lastUpdate);
        dest.writeInt(this.resourceType);
        dest.writeInt(this.audioEpisode);
        dest.writeInt(this.order);
        dest.writeString(this.unitId);
        dest.writeString(this.msg);
    }
}
