package com.chaoxing.mobile.rss;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class NPChannelInfo implements Parcelable {
    public static final Parcelable.Creator<NPChannelInfo> CREATOR = new C21826a();
    public static final String NEWPAPER = "报纸";
    private String cover;
    private String dxid;
    private String insertTime;
    private String jsonStr;
    private String mark;
    private String npName;
    private String pubDate;
    private int sorder;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rss.NPChannelInfo$a */
    public class C21826a implements Parcelable.Creator<NPChannelInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NPChannelInfo createFromParcel(Parcel source) {
            return new NPChannelInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NPChannelInfo[] newArray(int size) {
            return new NPChannelInfo[size];
        }
    }

    public NPChannelInfo(Parcel source) {
        this.cover = source.readString();
        this.dxid = source.readString();
        this.insertTime = source.readString();
        this.mark = source.readString();
        this.npName = source.readString();
        this.pubDate = source.readString();
        this.sorder = source.readInt();
        this.url = source.readString();
        this.jsonStr = source.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCover() {
        return this.cover;
    }

    public String getDxid() {
        return this.dxid;
    }

    public String getInsertTime() {
        return this.insertTime;
    }

    public String getJsonStr() {
        return this.jsonStr;
    }

    public String getMark() {
        return this.mark;
    }

    public String getNpName() {
        return this.npName;
    }

    public String getPubDate() {
        return this.pubDate;
    }

    public int getSorder() {
        return this.sorder;
    }

    public String getUrl() {
        return this.url;
    }

    public void setCover(String cover) {
        this.cover = cover;
    }

    public void setDxid(String dxid) {
        this.dxid = dxid;
    }

    public void setInsertTime(String insertTime) {
        this.insertTime = insertTime;
    }

    public void setJsonStr(String jsonStr) {
        this.jsonStr = jsonStr;
    }

    public void setMark(String mark) {
        this.mark = mark;
    }

    public void setNpName(String npName) {
        this.npName = npName;
    }

    public void setPubDate(String pubDate) {
        this.pubDate = pubDate;
    }

    public void setSorder(int sorder) {
        this.sorder = sorder;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.cover);
        dest.writeString(this.dxid);
        dest.writeString(this.insertTime);
        dest.writeString(this.mark);
        dest.writeString(this.npName);
        dest.writeString(this.pubDate);
        dest.writeInt(this.sorder);
        dest.writeString(this.url);
        dest.writeString(this.jsonStr);
    }

    public NPChannelInfo() {
    }
}
