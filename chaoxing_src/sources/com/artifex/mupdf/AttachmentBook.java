package com.artifex.mupdf;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AttachmentBook implements Parcelable {
    public static final Parcelable.Creator<AttachmentBook> CREATOR = new Parcelable.Creator<AttachmentBook>() { // from class: com.artifex.mupdf.AttachmentBook.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AttachmentBook createFromParcel(Parcel in2) {
            return new AttachmentBook(in2);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AttachmentBook[] newArray(int size) {
            return new AttachmentBook[size];
        }
    };
    private String bookAuthor;
    private String bookContent;
    private String bookCoverUrl;
    private String bookDXId;
    private String bookISBN;
    private String bookPublisher;
    private String bookPublisherDate;
    private String bookSSId;
    private long bookSize;
    private String bookTitle;
    private int bookType;
    private String bookUrl;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.bookSSId);
        dest.writeString(this.bookDXId);
        dest.writeString(this.bookCoverUrl);
        dest.writeString(this.bookUrl);
        dest.writeString(this.bookTitle);
        dest.writeString(this.bookContent);
        dest.writeInt(this.bookType);
        dest.writeLong(this.bookSize);
        dest.writeString(this.bookISBN);
        dest.writeString(this.bookAuthor);
        dest.writeString(this.bookPublisher);
        dest.writeString(this.bookPublisherDate);
    }

    public AttachmentBook(Parcel in2) {
        this.bookSSId = in2.readString();
        this.bookDXId = in2.readString();
        this.bookCoverUrl = in2.readString();
        this.bookUrl = in2.readString();
        this.bookTitle = in2.readString();
        this.bookContent = in2.readString();
        this.bookType = in2.readInt();
        this.bookSize = in2.readLong();
        this.bookISBN = in2.readString();
        this.bookAuthor = in2.readString();
        this.bookPublisher = in2.readString();
        this.bookPublisherDate = in2.readString();
    }
}
