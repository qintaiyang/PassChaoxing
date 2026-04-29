package com.chaoxing.document;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SsLibraryBook implements Parcelable {
    public static final Parcelable.Creator<SsLibraryBook> CREATOR = new Parcelable.Creator<SsLibraryBook>() { // from class: com.chaoxing.document.SsLibraryBook.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SsLibraryBook createFromParcel(Parcel in2) {
            return new SsLibraryBook(in2);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SsLibraryBook[] newArray(int size) {
            return new SsLibraryBook[size];
        }
    };
    private String author;
    private String bookname;
    private String cover;
    private String ext;
    private String path;
    private String ssid;
    private String type;

    public SsLibraryBook() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SsLibraryBook(Parcel in2) {
        this.ext = in2.readString();
        this.author = in2.readString();
        this.path = in2.readString();
        this.bookname = in2.readString();
        this.ssid = in2.readString();
        this.cover = in2.readString();
        this.type = in2.readString();
    }

    public String getAuthor() {
        return this.author;
    }

    public String getBookname() {
        return this.bookname;
    }

    public String getCover() {
        return this.cover;
    }

    public String getExt() {
        return this.ext;
    }

    public String getPath() {
        return this.path;
    }

    public String getSsid() {
        return this.ssid;
    }

    public String getType() {
        return this.type;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setBookname(String bookname) {
        this.bookname = bookname;
    }

    public void setCover(String cover) {
        this.cover = cover;
    }

    public void setExt(String ext) {
        this.ext = ext;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public void setSsid(String ssid) {
        this.ssid = ssid;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.ext);
        dest.writeString(this.author);
        dest.writeString(this.path);
        dest.writeString(this.bookname);
        dest.writeString(this.ssid);
        dest.writeString(this.cover);
        dest.writeString(this.type);
    }
}
