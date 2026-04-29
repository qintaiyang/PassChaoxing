package com.chaoxing.router.reader.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.File;
import p997ur.C40561b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CBook implements Parcelable {
    public static final Parcelable.Creator<CBook> CREATOR = new C24021a();
    public static final int ID_CALC_FETCH_LENGTH = 4194304;
    private String analysisExt;
    private String author;
    private String bookMark;
    private int bookSource;
    private String classification;
    private String coverPath;
    private String coverUrl;
    private boolean deleteAfterRead;
    private String description;
    private String downloadUrl;
    private String dxid;
    private String extras;
    private BookFormat format;

    /* renamed from: id */
    private String f90549id;
    private String isbn;
    private String pageUrl;
    private String path;
    private String publishDate;
    private String publisher;
    private int readFrom;
    private long size;
    private int source;
    private String ssid;
    private String title;
    private String unzipPath;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.router.reader.bean.CBook$a */
    public class C24021a implements Parcelable.Creator<CBook> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CBook createFromParcel(Parcel parcel) {
            return new CBook(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CBook[] newArray(int i11) {
            return new CBook[i11];
        }
    }

    public CBook() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CBook(Parcel parcel) {
        this.f90549id = parcel.readString();
        this.format = (BookFormat) parcel.readParcelable(BookFormat.class.getClassLoader());
        this.title = parcel.readString();
        this.path = parcel.readString();
        this.unzipPath = parcel.readString();
        this.ssid = parcel.readString();
        this.dxid = parcel.readString();
        this.coverUrl = parcel.readString();
        this.coverPath = parcel.readString();
        this.isbn = parcel.readString();
        this.author = parcel.readString();
        this.publisher = parcel.readString();
        this.publishDate = parcel.readString();
        this.classification = parcel.readString();
        this.description = parcel.readString();
        this.pageUrl = parcel.readString();
        this.downloadUrl = parcel.readString();
        this.size = parcel.readLong();
        this.bookMark = parcel.readString();
        this.deleteAfterRead = parcel.readByte() == 1;
        this.readFrom = parcel.readInt();
        this.source = parcel.readInt();
        this.analysisExt = parcel.readString();
        this.bookSource = parcel.readInt();
        this.extras = parcel.readString();
    }

    public String calcId() {
        return C40561b.m165035d(new File(this.path), 4194304);
    }

    public String getAnalysisExt() {
        return this.analysisExt;
    }

    public String getAuthor() {
        return this.author;
    }

    public String getBookMark() {
        return this.bookMark;
    }

    public int getBookSource() {
        return this.bookSource;
    }

    public String getClassification() {
        return this.classification;
    }

    public String getCoverPath() {
        return this.coverPath;
    }

    public String getCoverUrl() {
        return this.coverUrl;
    }

    public String getDescription() {
        return this.description;
    }

    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    public String getDxid() {
        return this.dxid;
    }

    public String getExtras() {
        return this.extras;
    }

    public BookFormat getFormat() {
        return this.format;
    }

    public String getId() {
        return this.f90549id;
    }

    public String getIsbn() {
        return this.isbn;
    }

    public String getPageUrl() {
        return this.pageUrl;
    }

    public String getPath() {
        return this.path;
    }

    public String getPublishDate() {
        return this.publishDate;
    }

    public String getPublisher() {
        return this.publisher;
    }

    public int getReadFrom() {
        return this.readFrom;
    }

    public long getSize() {
        return this.size;
    }

    public int getSource() {
        return this.source;
    }

    public String getSsid() {
        return this.ssid;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUnzipPath() {
        return this.unzipPath;
    }

    public boolean isDeleteAfterRead() {
        return this.deleteAfterRead;
    }

    public void setAnalysisExt(String str) {
        this.analysisExt = str;
    }

    public void setAuthor(String str) {
        this.author = str;
    }

    public void setBookMark(String str) {
        this.bookMark = str;
    }

    public void setBookSource(int i11) {
        this.bookSource = i11;
    }

    public void setClassification(String str) {
        this.classification = str;
    }

    public void setCoverPath(String str) {
        this.coverPath = str;
    }

    public void setCoverUrl(String str) {
        this.coverUrl = str;
    }

    public void setDeleteAfterRead(boolean z11) {
        this.deleteAfterRead = z11;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setDownloadUrl(String str) {
        this.downloadUrl = str;
    }

    public void setDxid(String str) {
        this.dxid = str;
    }

    public void setExtras(String str) {
        this.extras = str;
    }

    public void setFormat(BookFormat bookFormat) {
        this.format = bookFormat;
    }

    public void setId(String str) {
        this.f90549id = str;
    }

    public void setIsbn(String str) {
        this.isbn = str;
    }

    public void setPageUrl(String str) {
        this.pageUrl = str;
    }

    public void setPath(String str) {
        this.path = str;
    }

    public void setPublishDate(String str) {
        this.publishDate = str;
    }

    public void setPublisher(String str) {
        this.publisher = str;
    }

    public void setReadFrom(int i11) {
        this.readFrom = i11;
    }

    public void setSize(long j11) {
        this.size = j11;
    }

    public void setSource(int i11) {
        this.source = i11;
    }

    public void setSsid(String str) {
        this.ssid = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUnzipPath(String str) {
        this.unzipPath = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f90549id);
        parcel.writeParcelable(this.format, i11);
        parcel.writeString(this.title);
        parcel.writeString(this.path);
        parcel.writeString(this.unzipPath);
        parcel.writeString(this.ssid);
        parcel.writeString(this.dxid);
        parcel.writeString(this.coverUrl);
        parcel.writeString(this.coverPath);
        parcel.writeString(this.isbn);
        parcel.writeString(this.author);
        parcel.writeString(this.publisher);
        parcel.writeString(this.publishDate);
        parcel.writeString(this.classification);
        parcel.writeString(this.description);
        parcel.writeString(this.pageUrl);
        parcel.writeString(this.downloadUrl);
        parcel.writeLong(this.size);
        parcel.writeString(this.bookMark);
        parcel.writeByte(this.deleteAfterRead ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.readFrom);
        parcel.writeInt(this.source);
        parcel.writeString(this.analysisExt);
        parcel.writeInt(this.bookSource);
        parcel.writeString(this.extras);
    }
}
