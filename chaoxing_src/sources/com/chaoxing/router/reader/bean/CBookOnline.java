package com.chaoxing.router.reader.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CBookOnline implements Parcelable {
    public static final Parcelable.Creator<CBookOnline> CREATOR = new C24022a();
    private String analysisExt;
    private String author;
    private String bookAuth;
    private String bookName;
    private String bookUrl;
    private String certFilePath;
    private boolean courseChapterBook;
    private boolean deleteAfterRead;
    private String extraCloudSvr;
    private int extraPageNo;
    private int extraPageType;
    private String extraUserName;
    private long flippingTime;
    private String mediaType;
    private int pages;
    private String pdzUrl;
    private String publishDate;
    private String publisher;
    private boolean readChapter;
    private int readFrom;
    private String serverAuth;
    private int source;
    private String ssId;
    private String ssRand;
    private String ssct;
    private int startPage;
    private int userAccount;
    private HashMap<Integer, Integer> pageType = new HashMap<>();
    private HashMap<Integer, Integer> pageInfo = new HashMap<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.router.reader.bean.CBookOnline$a */
    public class C24022a implements Parcelable.Creator<CBookOnline> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CBookOnline createFromParcel(Parcel parcel) {
            return new CBookOnline(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CBookOnline[] newArray(int i11) {
            return new CBookOnline[i11];
        }
    }

    public CBookOnline() {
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

    public String getBookAuth() {
        String str = this.bookAuth;
        return str == null ? "" : str;
    }

    public String getBookName() {
        return this.bookName;
    }

    public String getBookUrl() {
        String str = this.bookUrl;
        return str == null ? "" : str;
    }

    public String getCertFilePath() {
        return this.certFilePath;
    }

    public String getExtraCloudSvr() {
        return this.extraCloudSvr;
    }

    public int getExtraPageNo() {
        return this.extraPageNo;
    }

    public int getExtraPageType() {
        return this.extraPageType;
    }

    public String getExtraUserName() {
        return this.extraUserName;
    }

    public long getFlippingTime() {
        return this.flippingTime;
    }

    public String getMediaType() {
        return this.mediaType;
    }

    public HashMap<Integer, Integer> getPageInfo() {
        return this.pageInfo;
    }

    public HashMap<Integer, Integer> getPageType() {
        return this.pageType;
    }

    public int getPages() {
        return this.pages;
    }

    public String getPdzUrl() {
        String str = this.pdzUrl;
        return str == null ? "" : str;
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

    public String getServerAuth() {
        String str = this.serverAuth;
        return str == null ? "" : str;
    }

    public int getSource() {
        return this.source;
    }

    public String getSsId() {
        return this.ssId;
    }

    public String getSsRand() {
        String str = this.ssRand;
        return str == null ? "" : str;
    }

    public String getSsct() {
        String str = this.ssct;
        return str == null ? "" : str;
    }

    public int getStartPage() {
        return this.startPage;
    }

    public int getUserAccount() {
        return this.userAccount;
    }

    public boolean isCourseChapterBook() {
        return this.courseChapterBook;
    }

    public boolean isDeleteAfterRead() {
        return this.deleteAfterRead;
    }

    public boolean isReadChapter() {
        return this.readChapter;
    }

    public void setAnalysisExt(String str) {
        this.analysisExt = str;
    }

    public void setAuthor(String str) {
        this.author = str;
    }

    public void setBookAuth(String str) {
        this.bookAuth = str;
    }

    public void setBookName(String str) {
        this.bookName = str;
    }

    public void setBookUrl(String str) {
        this.bookUrl = str;
    }

    public void setCertFilePath(String str) {
        this.certFilePath = str;
    }

    public void setCourseChapterBook(boolean z11) {
        this.courseChapterBook = z11;
    }

    public void setDeleteAfterRead(boolean z11) {
        this.deleteAfterRead = z11;
    }

    public void setExtraCloudSvr(String str) {
        this.extraCloudSvr = str;
    }

    public void setExtraPageNo(int i11) {
        this.extraPageNo = i11;
    }

    public void setExtraPageType(int i11) {
        this.extraPageType = i11;
    }

    public void setExtraUserName(String str) {
        this.extraUserName = str;
    }

    public void setFlippingTime(long j11) {
        this.flippingTime = j11;
    }

    public void setMediaType(String str) {
        this.mediaType = str;
    }

    public void setPageInfo(HashMap<Integer, Integer> map) {
        this.pageInfo = map;
    }

    public void setPageType(HashMap<Integer, Integer> map) {
        this.pageType = map;
    }

    public void setPages(int i11) {
        this.pages = i11;
    }

    public void setPdzUrl(String str) {
        this.pdzUrl = str;
    }

    public void setPublishDate(String str) {
        this.publishDate = str;
    }

    public void setPublisher(String str) {
        this.publisher = str;
    }

    public void setReadChapter(boolean z11) {
        this.readChapter = z11;
    }

    public void setReadFrom(int i11) {
        this.readFrom = i11;
    }

    public void setServerAuth(String str) {
        this.serverAuth = str;
    }

    public void setSource(int i11) {
        this.source = i11;
    }

    public void setSsId(String str) {
        this.ssId = str;
    }

    public void setSsRand(String str) {
        this.ssRand = str;
    }

    public void setSsct(String str) {
        this.ssct = str;
    }

    public void setStartPage(int i11) {
        this.startPage = i11;
    }

    public void setUserAccount(int i11) {
        this.userAccount = i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.bookName);
        parcel.writeString(this.author);
        parcel.writeString(this.ssId);
        parcel.writeString(this.publisher);
        parcel.writeString(this.publishDate);
        parcel.writeInt(this.startPage);
        parcel.writeInt(this.pages);
        parcel.writeString(this.mediaType);
        parcel.writeString(this.bookAuth);
        parcel.writeString(this.bookUrl);
        parcel.writeString(this.pdzUrl);
        parcel.writeString(this.serverAuth);
        parcel.writeString(this.ssRand);
        parcel.writeInt(this.userAccount);
        parcel.writeString(this.ssct);
        parcel.writeString(this.certFilePath);
        int size = this.pageType.size();
        parcel.writeInt(size);
        if (size > 0) {
            for (Map.Entry<Integer, Integer> entry : this.pageType.entrySet()) {
                parcel.writeInt(entry.getKey().intValue());
                parcel.writeInt(entry.getValue().intValue());
            }
        }
        int size2 = this.pageInfo.size();
        parcel.writeInt(size2);
        if (size2 > 0) {
            for (Map.Entry<Integer, Integer> entry2 : this.pageInfo.entrySet()) {
                parcel.writeInt(entry2.getKey().intValue());
                parcel.writeInt(entry2.getValue().intValue());
            }
        }
        parcel.writeString(this.extraUserName);
        parcel.writeString(this.extraCloudSvr);
        parcel.writeInt(this.extraPageType);
        parcel.writeInt(this.extraPageNo);
        parcel.writeByte(this.courseChapterBook ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.readChapter ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.deleteAfterRead ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.readFrom);
        parcel.writeInt(this.source);
        parcel.writeString(this.analysisExt);
        parcel.writeLong(this.flippingTime);
    }

    public CBookOnline(Parcel parcel) {
        this.bookName = parcel.readString();
        this.author = parcel.readString();
        this.ssId = parcel.readString();
        this.publisher = parcel.readString();
        this.publishDate = parcel.readString();
        this.startPage = parcel.readInt();
        this.pages = parcel.readInt();
        this.mediaType = parcel.readString();
        this.bookAuth = parcel.readString();
        this.bookUrl = parcel.readString();
        this.pdzUrl = parcel.readString();
        this.serverAuth = parcel.readString();
        this.ssRand = parcel.readString();
        this.userAccount = parcel.readInt();
        this.ssct = parcel.readString();
        this.certFilePath = parcel.readString();
        int i11 = parcel.readInt();
        for (int i12 = 0; i12 < i11; i12++) {
            this.pageType.put(Integer.valueOf(parcel.readInt()), Integer.valueOf(parcel.readInt()));
        }
        int i13 = parcel.readInt();
        for (int i14 = 0; i14 < i13; i14++) {
            this.pageInfo.put(Integer.valueOf(parcel.readInt()), Integer.valueOf(parcel.readInt()));
        }
        this.extraUserName = parcel.readString();
        this.extraCloudSvr = parcel.readString();
        this.extraPageType = parcel.readInt();
        this.extraPageNo = parcel.readInt();
        this.courseChapterBook = parcel.readByte() == 1;
        this.readChapter = parcel.readByte() == 1;
        this.deleteAfterRead = parcel.readByte() == 1;
        this.readFrom = parcel.readInt();
        this.source = parcel.readInt();
        this.analysisExt = parcel.readString();
        this.flippingTime = parcel.readLong();
    }
}
