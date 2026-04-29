package com.fanzhou.scholarship.document;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class JourContent implements Parcelable {
    public static final Parcelable.Creator<JourContent> CREATOR = new C25885a();
    private String author;
    private String coverUrl;
    private String from;

    /* renamed from: id */
    private String f99004id;
    private String kname;
    private String pdfUrl;
    private String qihao;
    private String title;
    private String url;
    private String year;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.document.JourContent$a */
    public class C25885a implements Parcelable.Creator<JourContent> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public JourContent createFromParcel(Parcel source) {
            return new JourContent(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public JourContent[] newArray(int size) {
            return new JourContent[size];
        }
    }

    public JourContent(Parcel source) {
        this.author = source.readString();
        this.coverUrl = source.readString();
        this.pdfUrl = source.readString();
        this.title = source.readString();
        this.url = source.readString();
        this.year = source.readString();
        this.kname = source.readString();
        this.qihao = source.readString();
        this.f99004id = source.readString();
        this.from = source.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAuthor() {
        return this.author;
    }

    public String getCoverUrl() {
        return this.coverUrl;
    }

    public String getFrom() {
        return this.from;
    }

    public String getId() {
        return this.f99004id;
    }

    public String getKname() {
        return this.kname;
    }

    public String getPdfUrl() {
        return this.pdfUrl;
    }

    public String getQihao() {
        return this.qihao;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUrl() {
        return this.url;
    }

    public String getYear() {
        return this.year;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setCoverUrl(String coverUrl) {
        this.coverUrl = coverUrl;
    }

    public void setFrom(String from) {
        this.from = from;
    }

    public void setId(String id2) {
        this.f99004id = id2;
    }

    public void setKname(String kname) {
        this.kname = kname;
    }

    public void setPdfUrl(String pdfUrl) {
        this.pdfUrl = pdfUrl;
    }

    public void setQihao(String qihao) {
        this.qihao = qihao;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public void setYear(String year) {
        this.year = year;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.author);
        dest.writeString(this.coverUrl);
        dest.writeString(this.pdfUrl);
        dest.writeString(this.title);
        dest.writeString(this.url);
        dest.writeString(this.year);
        dest.writeString(this.kname);
        dest.writeString(this.qihao);
        dest.writeString(this.f99004id);
        dest.writeString(this.from);
    }

    public JourContent() {
    }
}
