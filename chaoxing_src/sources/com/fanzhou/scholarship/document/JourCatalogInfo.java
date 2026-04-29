package com.fanzhou.scholarship.document;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class JourCatalogInfo implements Parcelable {
    public static final Parcelable.Creator<JourCatalogInfo> CREATOR = new C25883a();
    private String name;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.document.JourCatalogInfo$a */
    public class C25883a implements Parcelable.Creator<JourCatalogInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public JourCatalogInfo createFromParcel(Parcel source) {
            return new JourCatalogInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public JourCatalogInfo[] newArray(int size) {
            return new JourCatalogInfo[size];
        }
    }

    public JourCatalogInfo(Parcel source) {
        this.url = "";
        this.name = "";
        this.url = source.readString();
        this.name = source.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getName() {
        return this.name;
    }

    public String getUrl() {
        return this.url;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String toString() {
        return "[JourCatalogInfo: name=" + this.name + ", url=" + this.url + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.url);
        dest.writeString(this.name);
    }

    public JourCatalogInfo() {
        this.url = "";
        this.name = "";
    }
}
