package com.chaoxing.document;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class BookWeb implements Parcelable {
    public static final Parcelable.Creator<BookWeb> CREATOR = new Parcelable.Creator<BookWeb>() { // from class: com.chaoxing.document.BookWeb.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BookWeb createFromParcel(Parcel in2) {
            return new BookWeb(in2);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BookWeb[] newArray(int size) {
            return new BookWeb[size];
        }
    };
    private String author;
    private String bookName;
    private String coverUrl;
    private String message;
    private int pageNum;
    private String publishdate;
    private String publisher;
    private String referenceUrl;
    private String remoteUrl;
    private int specifyPage;
    private String type;
    private String uniqueID;

    public BookWeb() {
        this.specifyPage = -1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAuthor() {
        return this.author;
    }

    public String getBookName() {
        return this.bookName;
    }

    public String getCoverUrl() {
        return this.coverUrl;
    }

    public String getMessage() {
        return this.message;
    }

    public int getPageNum() {
        return this.pageNum;
    }

    public String getPublishdate() {
        return this.publishdate;
    }

    public String getPublisher() {
        return this.publisher;
    }

    public String getReferenceUrl() {
        return this.referenceUrl;
    }

    public String getRemoteUrl() {
        return this.remoteUrl;
    }

    public int getSpecifyPage() {
        return this.specifyPage;
    }

    public String getType() {
        return this.type;
    }

    public String getUniqueID() {
        return this.uniqueID;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public void setCoverUrl(String coverUrl) {
        this.coverUrl = coverUrl;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setPageNum(int pageNum) {
        this.pageNum = pageNum;
    }

    public void setPublishdate(String publishdate) {
        this.publishdate = publishdate;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public void setReferenceUrl(String referenceUrl) {
        this.referenceUrl = referenceUrl;
    }

    public void setRemoteUrl(String remoteUrl) {
        this.remoteUrl = remoteUrl;
    }

    public void setSpecifyPage(int specifyPage) {
        this.specifyPage = specifyPage;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setUniqueID(String uniqueID) {
        this.uniqueID = uniqueID;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.bookName);
        dest.writeString(this.author);
        dest.writeString(this.publisher);
        dest.writeString(this.publishdate);
        dest.writeInt(this.pageNum);
        dest.writeInt(this.specifyPage);
        dest.writeString(this.remoteUrl);
        dest.writeString(this.coverUrl);
        dest.writeString(this.type);
        dest.writeString(this.uniqueID);
        dest.writeString(this.message);
        dest.writeString(this.referenceUrl);
    }

    public BookWeb(Parcel in2) {
        this.specifyPage = -1;
        this.bookName = in2.readString();
        this.author = in2.readString();
        this.publisher = in2.readString();
        this.publishdate = in2.readString();
        this.pageNum = in2.readInt();
        this.specifyPage = in2.readInt();
        this.remoteUrl = in2.readString();
        this.coverUrl = in2.readString();
        this.type = in2.readString();
        this.uniqueID = in2.readString();
        this.message = in2.readString();
        this.referenceUrl = in2.readString();
    }
}
