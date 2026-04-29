package com.chaoxing.reader.pdz.document;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BookMeta implements Parcelable {
    public static final Parcelable.Creator<BookMeta> CREATOR = new C23825a();
    public String author;
    public String bookPath;
    public int currentPage;
    public long insertTime;
    public int pageNum;
    public String publishdate;
    public String publisher;
    public String ssid;
    public String subject;
    public String title;
    public long updateTime;
    private String uuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.document.BookMeta$a */
    public class C23825a implements Parcelable.Creator<BookMeta> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BookMeta createFromParcel(Parcel in2) {
            return new BookMeta(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BookMeta[] newArray(int size) {
            return new BookMeta[size];
        }
    }

    public BookMeta() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BookMeta(Parcel in2) {
        this.title = in2.readString();
        this.author = in2.readString();
        this.subject = in2.readString();
        this.publisher = in2.readString();
        this.publishdate = in2.readString();
        this.ssid = in2.readString();
        this.bookPath = in2.readString();
        this.pageNum = in2.readInt();
        this.currentPage = in2.readInt();
        this.insertTime = in2.readLong();
        this.updateTime = in2.readLong();
        this.uuid = in2.readString();
    }

    public String getAuthor() {
        return this.author;
    }

    public String getBookPath() {
        return this.bookPath;
    }

    public int getCurrentPage() {
        return this.currentPage;
    }

    public long getInsertTime() {
        return this.insertTime;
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

    public String getSsid() {
        return this.ssid;
    }

    public String getSubject() {
        return this.subject;
    }

    public String getTitle() {
        return this.title;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setBookPath(String bookPath) {
        this.bookPath = bookPath;
    }

    public void setCurrentPage(int currentPage) {
        this.currentPage = currentPage;
    }

    public void setInsertTime(long insertTime) {
        this.insertTime = insertTime;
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

    public void setSsid(String ssid) {
        this.ssid = ssid;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.title);
        dest.writeString(this.author);
        dest.writeString(this.subject);
        dest.writeString(this.publisher);
        dest.writeString(this.publishdate);
        dest.writeString(this.ssid);
        dest.writeString(this.bookPath);
        dest.writeInt(this.pageNum);
        dest.writeInt(this.currentPage);
        dest.writeLong(this.insertTime);
        dest.writeLong(this.updateTime);
        dest.writeString(this.uuid);
    }
}
