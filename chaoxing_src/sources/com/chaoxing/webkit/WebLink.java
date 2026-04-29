package com.chaoxing.webkit;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import cu.C32300a;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class WebLink implements Parcelable {
    public static final Parcelable.Creator<WebLink> CREATOR = new C25045a();
    public static final String URL_ABOUT_BLANK = "about:blank";
    private HashMap<String, String> postFields;
    private String title;
    private int toolbarType;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.webkit.WebLink$a */
    public class C25045a implements Parcelable.Creator<WebLink> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WebLink createFromParcel(Parcel parcel) {
            return new WebLink(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public WebLink[] newArray(int i11) {
            return new WebLink[i11];
        }
    }

    public WebLink() {
        this.url = URL_ABOUT_BLANK;
        this.toolbarType = 2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static WebLink aboutBlank() {
        return new WebLink().setUrl(URL_ABOUT_BLANK);
    }

    public HashMap<String, String> getPostFields() {
        return this.postFields;
    }

    public String getTitle() {
        return this.title;
    }

    public int getToolbarType() {
        return this.toolbarType;
    }

    public String getUrl() {
        return this.url;
    }

    public void setPostFields(HashMap<String, String> map) {
        this.postFields = map;
    }

    public WebLink setTitle(String str) {
        this.title = str;
        return this;
    }

    public WebLink setToolbarType(int i11) {
        this.toolbarType = i11;
        return this;
    }

    public WebLink setUrl(String str) {
        this.url = str;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.url);
        parcel.writeMap(this.postFields);
        parcel.writeString(this.title);
        parcel.writeInt(this.toolbarType);
    }

    public String open(Context context) {
        return C32300a.m131644a().m131646b().mo4595a(context, this);
    }

    public WebLink(Parcel parcel) {
        this.url = URL_ABOUT_BLANK;
        this.toolbarType = 2;
        this.url = parcel.readString();
        this.postFields = parcel.readHashMap(HashMap.class.getClassLoader());
        this.title = parcel.readString();
        this.toolbarType = parcel.readInt();
    }
}
