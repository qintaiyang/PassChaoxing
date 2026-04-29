package com.chaoxing.aicore.data;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class DeepSeekRef implements Parcelable {
    public static final Parcelable.Creator<DeepSeekRef> CREATOR = new C5749a();
    private DeepSeekRefExtra extra;
    private String logoUrl;
    private String publishTime;
    private String siteName;
    private String summary;
    private String title;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.data.DeepSeekRef$a */
    public class C5749a implements Parcelable.Creator<DeepSeekRef> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DeepSeekRef createFromParcel(Parcel in2) {
            return new DeepSeekRef(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DeepSeekRef[] newArray(int size) {
            return new DeepSeekRef[size];
        }
    }

    public DeepSeekRef() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DeepSeekRef(Parcel in2) {
        this.logoUrl = in2.readString();
        this.publishTime = in2.readString();
        this.siteName = in2.readString();
        this.summary = in2.readString();
        this.title = in2.readString();
        this.url = in2.readString();
        this.extra = (DeepSeekRefExtra) in2.readParcelable(DeepSeekRefExtra.class.getClassLoader());
    }

    public DeepSeekRefExtra getExtra() {
        return this.extra;
    }

    public String getLogoUrl() {
        return this.logoUrl;
    }

    public String getPublishTime() {
        return this.publishTime;
    }

    public String getSiteName() {
        return this.siteName;
    }

    public String getSummary() {
        return this.summary;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUrl() {
        return this.url;
    }

    public void setExtra(DeepSeekRefExtra extra) {
        this.extra = extra;
    }

    public void setLogoUrl(String logoUrl) {
        this.logoUrl = logoUrl;
    }

    public void setPublishTime(String publishTime) {
        this.publishTime = publishTime;
    }

    public void setSiteName(String siteName) {
        this.siteName = siteName;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.logoUrl);
        dest.writeString(this.publishTime);
        dest.writeString(this.siteName);
        dest.writeString(this.summary);
        dest.writeString(this.title);
        dest.writeString(this.url);
        dest.writeParcelable(this.extra, flags);
    }
}
