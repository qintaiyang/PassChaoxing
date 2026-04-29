package com.chaoxing.videoplayer.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ClarityItem implements Parcelable {

    /* renamed from: CD */
    public static final String f95262CD = "CD";
    public static final Parcelable.Creator<ClarityItem> CREATOR = new C24982a();

    /* renamed from: HD */
    public static final String f95263HD = "HD";

    /* renamed from: MD */
    public static final String f95264MD = "MD";

    /* renamed from: SD */
    public static final String f95265SD = "SD";
    private String clarityString;
    private String type;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.model.ClarityItem$a */
    public class C24982a implements Parcelable.Creator<ClarityItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ClarityItem createFromParcel(Parcel in2) {
            return new ClarityItem(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ClarityItem[] newArray(int size) {
            return new ClarityItem[size];
        }
    }

    public ClarityItem() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ClarityItem(String clarityString, String url, String type) {
        this.clarityString = clarityString;
        this.url = url;
        this.type = type;
    }

    public String getClarityString() {
        return this.clarityString;
    }

    public String getType() {
        return this.type;
    }

    public String getUrl() {
        return this.url;
    }

    public void setClarityString(String clarityString) {
        this.clarityString = clarityString;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.clarityString);
        dest.writeString(this.url);
        dest.writeString(this.type);
    }

    public ClarityItem(Parcel in2) {
        this.clarityString = in2.readString();
        this.url = in2.readString();
        this.type = in2.readString();
    }
}
