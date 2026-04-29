package com.fanzhou.scholarship.document;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class NPCatalogInfo implements Parcelable {
    public static final Parcelable.Creator<NPCatalogInfo> CREATOR = new C25889a();
    private String date;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.document.NPCatalogInfo$a */
    public class C25889a implements Parcelable.Creator<NPCatalogInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NPCatalogInfo createFromParcel(Parcel source) {
            return new NPCatalogInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NPCatalogInfo[] newArray(int size) {
            return new NPCatalogInfo[size];
        }
    }

    public NPCatalogInfo(Parcel source) {
        this.date = "";
        this.url = "";
        this.date = source.readString();
        this.url = source.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getDate() {
        return this.date;
    }

    public String getUrl() {
        return this.url;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String toString() {
        return "[NPCatalogInfo: date=" + this.date + ", url=" + this.url + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.date);
        dest.writeString(this.url);
    }

    public NPCatalogInfo() {
        this.date = "";
        this.url = "";
    }
}
