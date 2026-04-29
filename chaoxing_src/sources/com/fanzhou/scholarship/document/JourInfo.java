package com.fanzhou.scholarship.document;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class JourInfo implements Parcelable {
    public static final Parcelable.Creator<JourInfo> CREATOR = new C25886a();
    private String classfiy;
    private String imgurl;
    private String issn;
    private String language;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.document.JourInfo$a */
    public class C25886a implements Parcelable.Creator<JourInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public JourInfo createFromParcel(Parcel source) {
            return new JourInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public JourInfo[] newArray(int size) {
            return new JourInfo[size];
        }
    }

    public JourInfo(Parcel source) {
        this.title = source.readString();
        this.language = source.readString();
        this.issn = source.readString();
        this.classfiy = source.readString();
        this.imgurl = source.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getClassfiy() {
        return this.classfiy;
    }

    public String getImgurl() {
        return this.imgurl;
    }

    public String getIssn() {
        return this.issn;
    }

    public String getLanguage() {
        return this.language;
    }

    public String getTitle() {
        return this.title;
    }

    public void setClassfiy(String classfiy) {
        this.classfiy = classfiy;
    }

    public void setImgurl(String imgurl) {
        this.imgurl = imgurl;
    }

    public void setIssn(String issn) {
        this.issn = issn;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.title);
        dest.writeString(this.language);
        dest.writeString(this.issn);
        dest.writeString(this.classfiy);
        dest.writeString(this.imgurl);
    }

    public JourInfo() {
    }
}
