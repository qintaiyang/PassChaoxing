package com.chaoxing.mobile.rss;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class RssFavoriteActionHistory implements Parcelable {
    public static final int ACTION_ADD = 1;
    public static final int ACTION_DEL = 2;
    public static final Parcelable.Creator<RssFavoriteActionHistory> CREATOR = new C21843a();
    private int action;
    private String cataId;
    private String channel;
    private String contentID;
    private String cover;
    private String dxid;

    /* renamed from: id */
    private long f80518id;
    private int inserttime;
    private String linkurl;
    private String owner;
    private int resourceType;
    private String ssnum;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rss.RssFavoriteActionHistory$a */
    public class C21843a implements Parcelable.Creator<RssFavoriteActionHistory> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RssFavoriteActionHistory createFromParcel(Parcel source) {
            return new RssFavoriteActionHistory(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RssFavoriteActionHistory[] newArray(int size) {
            return new RssFavoriteActionHistory[size];
        }
    }

    public RssFavoriteActionHistory(Parcel source) {
        this.f80518id = source.readLong();
        this.dxid = source.readString();
        this.contentID = source.readString();
        this.resourceType = source.readInt();
        this.cover = source.readString();
        this.cataId = source.readString();
        this.channel = source.readString();
        this.inserttime = source.readInt();
        this.linkurl = source.readString();
        this.title = source.readString();
        this.ssnum = source.readString();
        this.action = source.readInt();
        this.owner = source.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getAction() {
        return this.action;
    }

    public String getCataId() {
        return this.cataId;
    }

    public String getChannel() {
        return this.channel;
    }

    public String getContentID() {
        return this.contentID;
    }

    public String getCover() {
        return this.cover;
    }

    public String getDxid() {
        return this.dxid;
    }

    public long getId() {
        return this.f80518id;
    }

    public int getInserttime() {
        return this.inserttime;
    }

    public String getLinkurl() {
        return this.linkurl;
    }

    public String getOwner() {
        return this.owner;
    }

    public int getResourceType() {
        return this.resourceType;
    }

    public String getSsnum() {
        return this.ssnum;
    }

    public String getTitle() {
        return this.title;
    }

    public void setAction(int action) {
        this.action = action;
    }

    public void setCataId(String cataId) {
        this.cataId = cataId;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public void setContentID(String contentID) {
        this.contentID = contentID;
    }

    public void setCover(String cover) {
        this.cover = cover;
    }

    public void setDxid(String dxid) {
        this.dxid = dxid;
    }

    public void setId(long id2) {
        this.f80518id = id2;
    }

    public void setInserttime(int inserttime) {
        this.inserttime = inserttime;
    }

    public void setLinkurl(String linkurl) {
        this.linkurl = linkurl;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public void setResourceType(int resourceType) {
        this.resourceType = resourceType;
    }

    public void setSsnum(String ssnum) {
        this.ssnum = ssnum;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.f80518id);
        dest.writeString(this.dxid);
        dest.writeString(this.contentID);
        dest.writeInt(this.resourceType);
        dest.writeString(this.cover);
        dest.writeString(this.cataId);
        dest.writeString(this.channel);
        dest.writeInt(this.inserttime);
        dest.writeString(this.linkurl);
        dest.writeString(this.title);
        dest.writeString(this.ssnum);
        dest.writeInt(this.action);
        dest.writeString(this.owner);
    }

    public RssFavoriteActionHistory() {
    }
}
