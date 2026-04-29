package com.chaoxing.mobile.attachment.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttBook implements Parcelable {
    public static final Parcelable.Creator<AttBook> CREATOR = new C8299a();
    private String bookAuthor;
    private String bookChapter;
    private String bookContent;
    private String bookCoverUrl;
    private String bookDXId;
    private String bookDetailUrl;
    private String bookDownUrl;
    private String bookExtract;
    private String bookISBN;
    private String bookIntroduce;
    private String bookMark;
    private String bookPublishDate;
    private String bookPublisher;
    private String bookSSId;
    private float bookSize;
    private String bookSubject;
    private String bookTitle;
    private int bookType;
    private String bookUrl;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.model.AttBook$a */
    public class C8299a implements Parcelable.Creator<AttBook> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttBook createFromParcel(Parcel parcel) {
            return new AttBook(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttBook[] newArray(int i11) {
            return new AttBook[i11];
        }
    }

    public AttBook() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AttBook(Parcel parcel) {
        this.bookCoverUrl = parcel.readString();
        this.bookTitle = parcel.readString();
        this.bookContent = parcel.readString();
        this.bookUrl = parcel.readString();
        this.bookSSId = parcel.readString();
        this.bookDXId = parcel.readString();
        this.bookType = parcel.readInt();
        this.bookSize = parcel.readFloat();
        this.bookISBN = parcel.readString();
        this.bookAuthor = parcel.readString();
        this.bookPublisher = parcel.readString();
        this.bookPublishDate = parcel.readString();
        this.bookSubject = parcel.readString();
        this.bookDownUrl = parcel.readString();
        this.bookDetailUrl = parcel.readString();
        this.bookIntroduce = parcel.readString();
        this.bookExtract = parcel.readString();
        this.bookChapter = parcel.readString();
        this.bookMark = parcel.readString();
    }

    public String getBookAuthor() {
        return this.bookAuthor;
    }

    public String getBookChapter() {
        return this.bookChapter;
    }

    public String getBookContent() {
        return this.bookContent;
    }

    public String getBookCoverUrl() {
        return this.bookCoverUrl;
    }

    public String getBookDXId() {
        return this.bookDXId;
    }

    public String getBookDetailUrl() {
        return this.bookDetailUrl;
    }

    public String getBookDownUrl() {
        return this.bookDownUrl;
    }

    public String getBookExtract() {
        return this.bookExtract;
    }

    public String getBookISBN() {
        return this.bookISBN;
    }

    public String getBookIntroduce() {
        return this.bookIntroduce;
    }

    public String getBookMark() {
        return this.bookMark;
    }

    public String getBookPublishDate() {
        return this.bookPublishDate;
    }

    public String getBookPublisher() {
        return this.bookPublisher;
    }

    public String getBookSSId() {
        return this.bookSSId;
    }

    public float getBookSize() {
        return this.bookSize;
    }

    public String getBookSubject() {
        return this.bookSubject;
    }

    public String getBookTitle() {
        return this.bookTitle;
    }

    public int getBookType() {
        return this.bookType;
    }

    public String getBookUrl() {
        return this.bookUrl;
    }

    public void setBookAuthor(String str) {
        this.bookAuthor = str;
    }

    public void setBookChapter(String str) {
        this.bookChapter = str;
    }

    public void setBookContent(String str) {
        this.bookContent = str;
    }

    public void setBookCoverUrl(String str) {
        this.bookCoverUrl = str;
    }

    public void setBookDXId(String str) {
        this.bookDXId = str;
    }

    public void setBookDetailUrl(String str) {
        this.bookDetailUrl = str;
    }

    public void setBookDownUrl(String str) {
        this.bookDownUrl = str;
    }

    public void setBookExtract(String str) {
        this.bookExtract = str;
    }

    public void setBookISBN(String str) {
        this.bookISBN = str;
    }

    public void setBookIntroduce(String str) {
        this.bookIntroduce = str;
    }

    public void setBookMark(String str) {
        this.bookMark = str;
    }

    public void setBookPublishDate(String str) {
        this.bookPublishDate = str;
    }

    public void setBookPublisher(String str) {
        this.bookPublisher = str;
    }

    public void setBookSSId(String str) {
        this.bookSSId = str;
    }

    public void setBookSize(float f11) {
        this.bookSize = f11;
    }

    public void setBookSubject(String str) {
        this.bookSubject = str;
    }

    public void setBookTitle(String str) {
        this.bookTitle = str;
    }

    public void setBookType(int i11) {
        this.bookType = i11;
    }

    public void setBookUrl(String str) {
        this.bookUrl = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.bookCoverUrl);
        parcel.writeString(this.bookTitle);
        parcel.writeString(this.bookContent);
        parcel.writeString(this.bookUrl);
        parcel.writeString(this.bookSSId);
        parcel.writeString(this.bookDXId);
        parcel.writeInt(this.bookType);
        parcel.writeFloat(this.bookSize);
        parcel.writeString(this.bookISBN);
        parcel.writeString(this.bookAuthor);
        parcel.writeString(this.bookPublisher);
        parcel.writeString(this.bookPublishDate);
        parcel.writeString(this.bookSubject);
        parcel.writeString(this.bookDownUrl);
        parcel.writeString(this.bookDetailUrl);
        parcel.writeString(this.bookIntroduce);
        parcel.writeString(this.bookExtract);
        parcel.writeString(this.bookChapter);
        parcel.writeString(this.bookMark);
    }
}
