package com.fanzhou.scholarship.document;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class JourCategoryInfo implements Parcelable {
    public static final Parcelable.Creator<JourCategoryInfo> CREATOR = new C25884a();
    private String imgLink;
    private String issn;
    private String kunit;
    private String language;
    private String magid;
    private String magname;
    private String period;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.document.JourCategoryInfo$a */
    public class C25884a implements Parcelable.Creator<JourCategoryInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public JourCategoryInfo createFromParcel(Parcel source) {
            return new JourCategoryInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public JourCategoryInfo[] newArray(int size) {
            return new JourCategoryInfo[size];
        }
    }

    public JourCategoryInfo(Parcel source) {
        this.magid = "";
        this.magname = "";
        this.kunit = "";
        this.language = "";
        this.period = "";
        this.issn = "";
        this.imgLink = "";
        this.magid = source.readString();
        this.magname = source.readString();
        this.kunit = source.readString();
        this.language = source.readString();
        this.period = source.readString();
        this.issn = source.readString();
        this.imgLink = source.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getImgLink() {
        return this.imgLink;
    }

    public String getIssn() {
        return this.issn;
    }

    public String getKunit() {
        return this.kunit;
    }

    public String getLanguage() {
        return this.language;
    }

    public String getMagid() {
        return this.magid;
    }

    public String getMagname() {
        return this.magname;
    }

    public String getPeriod() {
        return this.period;
    }

    public void setImgLink(String imgLink) {
        this.imgLink = imgLink;
    }

    public void setIssn(String issn) {
        this.issn = issn;
    }

    public void setKunit(String kunit) {
        this.kunit = kunit;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public void setMagid(String magid) {
        this.magid = magid;
    }

    public void setMagname(String magname) {
        this.magname = magname;
    }

    public void setPeriod(String period) {
        this.period = period;
    }

    public String toString() {
        return "[JourCategoryInfo: magid=" + this.magid + ",magname=" + this.magname + ", kunit=" + this.kunit + ", language=" + this.language + ", period=" + this.period + ", issn=" + this.issn + ", imgLink=" + this.imgLink + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.magid);
        dest.writeString(this.magname);
        dest.writeString(this.kunit);
        dest.writeString(this.language);
        dest.writeString(this.period);
        dest.writeString(this.issn);
        dest.writeString(this.imgLink);
    }

    public JourCategoryInfo() {
        this.magid = "";
        this.magname = "";
        this.kunit = "";
        this.language = "";
        this.period = "";
        this.issn = "";
        this.imgLink = "";
    }
}
