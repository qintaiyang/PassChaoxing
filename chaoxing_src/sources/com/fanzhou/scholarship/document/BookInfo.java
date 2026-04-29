package com.fanzhou.scholarship.document;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BookInfo implements Parcelable {
    public static final Parcelable.Creator<BookInfo> CREATOR = new C25880a();
    private String author;
    private String dxid;
    private String href;
    private String imgLink;
    private String isbn;
    private String issn;
    private String magid;
    private String npid;
    private String period;
    private String seriesName;
    private String ssnum;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.document.BookInfo$a */
    public class C25880a implements Parcelable.Creator<BookInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BookInfo createFromParcel(Parcel source) {
            return new BookInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BookInfo[] newArray(int size) {
            return new BookInfo[size];
        }
    }

    public BookInfo(Parcel source) {
        this.href = source.readString();
        this.imgLink = source.readString();
        this.title = source.readString();
        this.author = source.readString();
        this.dxid = source.readString();
        this.ssnum = source.readString();
        this.isbn = source.readString();
        this.issn = source.readString();
        this.period = source.readString();
        this.seriesName = source.readString();
        this.npid = source.readString();
        this.magid = source.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAuthor() {
        return this.author;
    }

    public String getDxid() {
        return this.dxid;
    }

    public String getHref() {
        return this.href;
    }

    public String getImgLink() {
        return this.imgLink;
    }

    public String getIsbn() {
        return this.isbn;
    }

    public String getIssn() {
        return this.issn;
    }

    public String getMagid() {
        return this.magid;
    }

    public String getNpid() {
        return this.npid;
    }

    public String getPeriod() {
        return this.period;
    }

    public String getSeriesName() {
        return this.seriesName;
    }

    public String getSsnum() {
        return this.ssnum;
    }

    public String getTitle() {
        return this.title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setDxid(String dxid) {
        this.dxid = dxid;
    }

    public void setHref(String href) {
        this.href = href;
    }

    public void setImgLink(String imgLink) {
        this.imgLink = imgLink;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void setIssn(String issn) {
        this.issn = issn;
    }

    public void setMagid(String magid) {
        this.magid = magid;
    }

    public void setNpid(String npid) {
        this.npid = npid;
    }

    public void setPeriod(String period) {
        this.period = period;
    }

    public void setSeriesName(String seriesName) {
        this.seriesName = seriesName;
    }

    public void setSsnum(String ssnum) {
        this.ssnum = ssnum;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String toString() {
        return "[BookInfo: title=" + this.title + ", ssnum=" + this.ssnum + ", dxid=" + this.dxid + ", npid=" + this.npid + ", seriesName=" + this.seriesName + ", magid=" + this.magid + ", author=" + this.author + ", imgLink=" + this.imgLink + ", issn=" + this.issn + ", period=" + this.period + ", isbn=" + this.isbn + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.href);
        dest.writeString(this.imgLink);
        dest.writeString(this.title);
        dest.writeString(this.author);
        dest.writeString(this.dxid);
        dest.writeString(this.ssnum);
        dest.writeString(this.isbn);
        dest.writeString(this.issn);
        dest.writeString(this.period);
        dest.writeString(this.seriesName);
        dest.writeString(this.npid);
        dest.writeString(this.magid);
    }

    public BookInfo() {
    }
}
