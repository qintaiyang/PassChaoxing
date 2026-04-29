package com.chaoxing.mobile.rss;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class RssCloudSubscriptionInfo implements Parcelable {
    public static final Parcelable.Creator<RssCloudSubscriptionInfo> CREATOR = new C21837a();
    private String cataId;
    private String cover;
    private String dxid;

    /* renamed from: id */
    private String f80490id;
    private long insertTime;
    private int itemCount;
    private String linkUrl;
    private String name;
    private String pubDate;
    private int scribeType;
    private int unread;
    private String userId;
    private String uuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rss.RssCloudSubscriptionInfo$a */
    public class C21837a implements Parcelable.Creator<RssCloudSubscriptionInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RssCloudSubscriptionInfo createFromParcel(Parcel source) {
            return new RssCloudSubscriptionInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RssCloudSubscriptionInfo[] newArray(int size) {
            return new RssCloudSubscriptionInfo[size];
        }
    }

    public RssCloudSubscriptionInfo(Parcel source) {
        this.cataId = source.readString();
        this.cover = source.readString();
        this.f80490id = source.readString();
        this.insertTime = source.readLong();
        this.name = source.readString();
        this.pubDate = source.readString();
        this.scribeType = source.readInt();
        this.unread = source.readInt();
        this.userId = source.readString();
        this.uuid = source.readString();
        this.dxid = source.readString();
        this.itemCount = source.readInt();
        this.linkUrl = source.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCataId() {
        return this.cataId;
    }

    public String getCover() {
        return this.cover;
    }

    public String getDxid() {
        return this.dxid;
    }

    public String getId() {
        return this.f80490id;
    }

    public long getInsertTime() {
        return this.insertTime;
    }

    public int getItemCount() {
        return this.itemCount;
    }

    public String getLinkUrl() {
        return this.linkUrl;
    }

    public String getName() {
        return this.name;
    }

    public String getPubDate() {
        return this.pubDate;
    }

    public int getScribeType() {
        return this.scribeType;
    }

    public int getUnread() {
        return this.unread;
    }

    public String getUserId() {
        return this.userId;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setCataId(String cataId) {
        this.cataId = cataId;
    }

    public void setCover(String cover) {
        this.cover = cover;
    }

    public void setDxid(String dxid) {
        this.dxid = dxid;
    }

    public void setId(String id2) {
        this.f80490id = id2;
    }

    public void setInsertTime(long insertTime) {
        this.insertTime = insertTime;
    }

    public void setItemCount(int itemCount) {
        this.itemCount = itemCount;
    }

    public void setLinkUrl(String linkUrl) {
        this.linkUrl = linkUrl;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPubDate(String pubDate) {
        this.pubDate = pubDate;
    }

    public void setScribeType(int scribeType) {
        this.scribeType = scribeType;
    }

    public void setUnread(int unread) {
        this.unread = unread;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.cataId);
        dest.writeString(this.cover);
        dest.writeString(this.f80490id);
        dest.writeLong(this.insertTime);
        dest.writeString(this.name);
        dest.writeString(this.pubDate);
        dest.writeInt(this.scribeType);
        dest.writeInt(this.unread);
        dest.writeString(this.userId);
        dest.writeString(this.uuid);
        dest.writeString(this.dxid);
        dest.writeInt(this.itemCount);
        dest.writeString(this.linkUrl);
    }

    public RssCloudSubscriptionInfo() {
    }
}
