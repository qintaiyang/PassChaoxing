package com.chaoxing.reader.pdz.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class Book implements Parcelable {
    public static final Parcelable.Creator<Book> CREATOR = new C23801a();
    private String analysisExt;
    private String author;
    private String bookKey;
    private String bookPath;
    private int bookType;
    private int book_source;
    private String cover;
    private boolean deleteAfterRead;
    private String md5;
    private String pageUrl;
    private String publishdate;
    private String publisher;
    private int readFrom;
    private int source;
    private String ssId;
    private String subject;
    private String title;
    private String uniqueId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.bean.Book$a */
    public class C23801a implements Parcelable.Creator<Book> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Book createFromParcel(Parcel in2) {
            return new Book(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Book[] newArray(int size) {
            return new Book[size];
        }
    }

    public Book() {
        this.book_source = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAnalysisExt() {
        return this.analysisExt;
    }

    public String getAuthor() {
        return this.author;
    }

    public String getBookKey() {
        return this.bookKey;
    }

    public String getBookPath() {
        return this.bookPath;
    }

    public int getBookType() {
        return this.bookType;
    }

    public int getBook_source() {
        return this.book_source;
    }

    public String getCover() {
        return this.cover;
    }

    public String getMd5() {
        return this.md5;
    }

    public String getPageUrl() {
        return this.pageUrl;
    }

    public String getPublishdate() {
        return this.publishdate;
    }

    public String getPublisher() {
        return this.publisher;
    }

    public int getReadFrom() {
        return this.readFrom;
    }

    public int getSource() {
        return this.source;
    }

    public String getSsId() {
        return this.ssId;
    }

    public String getSubject() {
        return this.subject;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUniqueId() {
        return this.uniqueId;
    }

    public boolean isDeleteAfterRead() {
        return this.deleteAfterRead;
    }

    public void setAnalysisExt(String analysisExt) {
        this.analysisExt = analysisExt;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setBookKey(String bookKey) {
        this.bookKey = bookKey;
    }

    public void setBookPath(String bookPath) {
        this.bookPath = bookPath;
    }

    public void setBookType(int bookType) {
        this.bookType = bookType;
    }

    public void setBook_source(int book_source) {
        this.book_source = book_source;
    }

    public void setCover(String cover) {
        this.cover = cover;
    }

    public void setDeleteAfterRead(boolean deleteAfterRead) {
        this.deleteAfterRead = deleteAfterRead;
    }

    public void setMd5(String md5) {
        this.md5 = md5;
    }

    public void setPageUrl(String pageUrl) {
        this.pageUrl = pageUrl;
    }

    public void setPublishdate(String publishdate) {
        this.publishdate = publishdate;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public void setReadFrom(int readFrom) {
        this.readFrom = readFrom;
    }

    public void setSource(int source) {
        this.source = source;
    }

    public void setSsId(String ssId) {
        this.ssId = ssId;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public void setTitle(String title) {
        if (TextUtils.isEmpty(this.title)) {
            this.title = title;
        }
    }

    public void setUniqueId(String uniqueId) {
        this.uniqueId = uniqueId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.ssId);
        parcel.writeString(this.bookPath);
        parcel.writeString(this.bookKey);
        parcel.writeString(this.uniqueId);
        parcel.writeInt(this.bookType);
        parcel.writeString(this.title);
        parcel.writeString(this.author);
        parcel.writeString(this.subject);
        parcel.writeString(this.publisher);
        parcel.writeString(this.publishdate);
        parcel.writeInt(this.book_source);
        parcel.writeString(this.cover);
        parcel.writeString(this.md5);
        parcel.writeString(this.pageUrl);
        parcel.writeByte(this.deleteAfterRead ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.readFrom);
        parcel.writeInt(this.source);
        parcel.writeString(this.analysisExt);
    }

    public Book(Parcel in2) {
        this.book_source = 0;
        this.ssId = in2.readString();
        this.bookPath = in2.readString();
        this.bookKey = in2.readString();
        this.uniqueId = in2.readString();
        this.bookType = in2.readInt();
        this.title = in2.readString();
        this.author = in2.readString();
        this.subject = in2.readString();
        this.publisher = in2.readString();
        this.publishdate = in2.readString();
        this.book_source = in2.readInt();
        this.cover = in2.readString();
        this.md5 = in2.readString();
        this.pageUrl = in2.readString();
        this.deleteAfterRead = in2.readByte() != 0;
        this.readFrom = in2.readInt();
        this.source = in2.readInt();
        this.analysisExt = in2.readString();
    }
}
