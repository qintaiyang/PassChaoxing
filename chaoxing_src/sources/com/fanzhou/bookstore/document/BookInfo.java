package com.fanzhou.bookstore.document;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import junit.framework.C35212b;
import org.json.JSONException;
import org.json.JSONObject;
import p1161zl.C41948a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"ParcelCreator"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BookInfo extends AbstractC25732a implements Parcelable {
    public static final int BOOK_STATE_NOMAL = 0;
    public static final int BOOK_STTATE_WAIT_DOWNLOAD = 1;
    public static final Parcelable.Creator<BookInfo> CREATOR = new C25728a();
    private String author;
    private String bookCls;
    private String bookPath;
    private int bookType;
    private String category;
    private String dxid;
    private String fileType;
    private String isbn;
    private String issued;
    private String json;
    private int pageNum;
    private String publisher;
    private String ssnum;
    private int state;
    private String summary;
    private String uploadAutor;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.document.BookInfo$a */
    public class C25728a implements Parcelable.Creator<BookInfo> {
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

    public BookInfo() {
        this.bookType = -1;
    }

    public static BookInfo getObjectByJson(String jsonStr) {
        if (jsonStr == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(jsonStr);
            BookInfo bookInfo = new BookInfo();
            bookInfo.setTitle(jSONObject.optString("bookName"));
            bookInfo.setAuthor(jSONObject.optString("author"));
            bookInfo.setPageNum(jSONObject.optInt("pageNumber"));
            bookInfo.setBookPath(jSONObject.optString("downloadUrl"));
            bookInfo.setIsbn(jSONObject.optString("isbn"));
            bookInfo.setIssued(jSONObject.optString("publishDate"));
            bookInfo.setBookCover(jSONObject.optString(C41948a.c.f152356j));
            bookInfo.setSummary(jSONObject.optString("summary"));
            bookInfo.setBookCls(jSONObject.optString("bookType"));
            bookInfo.setFileType(jSONObject.optString("fileType"));
            bookInfo.setJson(jSONObject.toString());
            return bookInfo;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAuthor() {
        return this.author;
    }

    public String getBookCls() {
        return this.bookCls;
    }

    public String getBookPath() {
        return this.bookPath;
    }

    public int getBookType() {
        return this.bookType;
    }

    public String getCategory() {
        return this.category;
    }

    public String getDxid() {
        return this.dxid;
    }

    public String getFileType() {
        return this.fileType;
    }

    public String getIsbn() {
        return this.isbn;
    }

    public String getIssued() {
        return this.issued;
    }

    public String getJson() {
        return this.json;
    }

    public int getPageNum() {
        return this.pageNum;
    }

    public String getPublisher() {
        return this.publisher;
    }

    public String getSsnum() {
        return this.ssnum;
    }

    public int getState() {
        return this.state;
    }

    public String getSummary() {
        return this.summary;
    }

    public String getUploadAutor() {
        return this.uploadAutor;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setBookCls(String bookCls) {
        this.bookCls = bookCls;
    }

    public void setBookPath(String bookPath) {
        this.bookPath = bookPath;
    }

    public void setBookType(int bookType) {
        this.bookType = bookType;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setDxid(String dxid) {
        this.dxid = dxid;
    }

    public void setFileType(String fileType) {
        this.fileType = fileType;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void setIssued(String issued) {
        this.issued = issued;
    }

    public void setJson(String json) {
        this.json = json;
    }

    public void setPageNum(int pageNum) {
        this.pageNum = pageNum;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public void setSsnum(String ssnum) {
        this.ssnum = ssnum;
    }

    public void setState(int state) {
        this.state = state;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public void setUploadAutor(String uploadAutor) {
        this.uploadAutor = uploadAutor;
    }

    public String toJson(boolean weixin) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ssid", "" + this.ssnum);
            jSONObject.put("bookName", this.title);
            jSONObject.put("bookPath", this.bookPath);
            jSONObject.put("pageNumber", this.pageNum);
            jSONObject.put("author", this.author);
            jSONObject.put("publishDate", this.issued);
            jSONObject.put("isbn", this.isbn);
            jSONObject.put("needGetDownloadUrl", true);
            jSONObject.put(C41948a.c.f152356j, this.bookCover);
            jSONObject.put("bookType", this.bookCls);
            jSONObject.put("fileType", this.fileType);
            if (weixin) {
                String str = this.summary;
                if (str != null && str.length() > 50) {
                    jSONObject.put("summary", this.summary.substring(0, 47) + C35212b.f133044f);
                }
            } else {
                String str2 = this.summary;
                if (str2 != null) {
                    jSONObject.put("summary", str2);
                }
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    public String toString() {
        return "BookInfo [author__" + this.author + ", bookCover__" + this.bookCover + ", bookPath__" + this.bookPath + ", title__" + this.title + ", summary__" + this.summary + ", ssnum__" + this.ssnum + ", category__" + this.category + ", issued__" + this.issued + ", pageNum__" + this.pageNum + ", isbn__" + this.isbn + ", uploadAutor__" + this.uploadAutor + ",  bookType__" + this.bookType + ", dxid__" + this.dxid + ", publisher__" + this.publisher + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.author);
        dest.writeString(this.bookCover);
        dest.writeString(this.bookPath);
        dest.writeString(this.title);
        dest.writeString(this.ssnum);
        dest.writeString(this.summary);
        dest.writeInt(this.pageNum);
        dest.writeString(this.isbn);
        dest.writeString(this.publisher);
        dest.writeString(this.issued);
        dest.writeString(this.uploadAutor);
        dest.writeString(this.dxid);
        dest.writeInt(this.type);
        dest.writeInt(this.bookType);
        dest.writeString(this.category);
        dest.writeInt(this.state);
        dest.writeString(this.bookCls);
        dest.writeString(this.json);
        dest.writeString(this.fileType);
    }

    public BookInfo(Parcel source) {
        this.bookType = -1;
        this.author = source.readString();
        this.bookCover = source.readString();
        this.bookPath = source.readString();
        this.title = source.readString();
        this.ssnum = source.readString();
        this.summary = source.readString();
        this.pageNum = source.readInt();
        this.isbn = source.readString();
        this.publisher = source.readString();
        this.issued = source.readString();
        this.uploadAutor = source.readString();
        this.dxid = source.readString();
        this.type = source.readInt();
        this.bookType = source.readInt();
        this.category = source.readString();
        this.state = source.readInt();
        this.bookCls = source.readString();
        this.json = source.readString();
        this.fileType = source.readString();
    }
}
