package com.fanzhou.bookstore.document;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class OpdsLibraryInfo implements Parcelable {
    public static final Parcelable.Creator<OpdsLibraryInfo> CREATOR = new C25729a();
    private String mainUrl;
    private int order;
    private String searchUrl;
    private String summary;
    private String title;
    private String uuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.document.OpdsLibraryInfo$a */
    public class C25729a implements Parcelable.Creator<OpdsLibraryInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public OpdsLibraryInfo createFromParcel(Parcel source) {
            return new OpdsLibraryInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public OpdsLibraryInfo[] newArray(int size) {
            return new OpdsLibraryInfo[size];
        }
    }

    public OpdsLibraryInfo(Parcel source) {
        this.order = 1;
        this.uuid = source.readString();
        this.title = source.readString();
        this.summary = source.readString();
        this.mainUrl = source.readString();
        this.searchUrl = source.readString();
        this.order = source.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getMainUrl() {
        return this.mainUrl;
    }

    public int getOrder() {
        return this.order;
    }

    public String getSearchUrl() {
        return this.searchUrl;
    }

    public String getSummary() {
        return this.summary;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setMainUrl(String mainUrl) {
        this.mainUrl = mainUrl;
    }

    public void setOrder(int order) {
        this.order = order;
    }

    public void setSearchUrl(String searchUrl) {
        this.searchUrl = searchUrl;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.uuid);
        dest.writeString(this.title);
        dest.writeString(this.summary);
        dest.writeString(this.mainUrl);
        dest.writeString(this.searchUrl);
        dest.writeInt(this.order);
    }

    public OpdsLibraryInfo() {
        this.order = 1;
    }

    public OpdsLibraryInfo(String title, String summary, String mainUrl, String uuid, String searchUrl) {
        this.order = 1;
        this.title = title;
        this.summary = summary;
        this.mainUrl = mainUrl;
        this.uuid = uuid;
        this.searchUrl = searchUrl;
    }

    public OpdsLibraryInfo(String title, String summary, String mainUrl, String uuid, String searchUrl, int order) {
        this(title, summary, mainUrl, uuid, searchUrl);
        setOrder(order);
    }
}
