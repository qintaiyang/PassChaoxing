package com.chaoxing.document;

import com.chaoxing.core.util.C6782k;
import com.chaoxing.router.reader.bean.BookFormat;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class Book implements Serializable {
    public static final int BOOK_AUTO_STOPPED = 0;
    public static final int BOOK_FINISHED = 1;
    public static final int BOOK_SOURCE_CLOUD_DISK = 14;
    public static final int BOOK_SOURCE_SSLIBRARY = 15;
    public static final int BOOK_SOURCE_SUBJECT = 12;
    public static final int BOOK_SOURCE_SUBJECT_CHAPTER = 13;
    public static final int BOOK_SOURCE_WEB = 11;
    public static final int BOOK_USER_PAUSED = 2;
    public static final int Book_Source_Chaoxing = 2;
    public static final int Book_Source_Gede = 3;
    public static final int Book_Source_Import = 0;
    public static final int Book_Source_Opds = 1;
    public static final int Book_Source_ShuCheng = 10;
    public static final int Book_Source_ShuKu = 7;
    public static final int Book_Source_ShuShiJie = 6;
    public static final int Book_Source_ShuYuan = 8;
    public static final int Book_Source_Webapp = 4;
    public static final int Book_Source_YunPan = 5;
    public static final int Book_Type_Doc = 6;
    public static final int Book_Type_Doc_Pdf = 12;
    public static final int Book_Type_Doc_Txt = 13;
    public static final int Book_Type_Docx = 9;
    public static final int Book_Type_Epub = 1;
    public static final int Book_Type_Pdf = 2;
    public static final int Book_Type_Pdg = 3;
    public static final int Book_Type_Pdz = 0;
    public static final int Book_Type_Pdzx = 5;
    public static final int Book_Type_Ppt = 8;
    public static final int Book_Type_Pptx = 11;
    public static final int Book_Type_Txt = 4;
    public static final int Book_Type_Wps = 14;
    public static final int Book_Type_Xls = 7;
    public static final int Book_Type_Xlsx = 10;
    public static final int FROM_TYPE_LOCAL = 2;
    public static final int FROM_TYPE_ONLINE = 1;
    public static final int FROM_TYPE_PIC = 3;
    public static final int FROM_TYPE_SHELF = 0;
    public static final int VIDEO_TYPE_MP4 = 15;
    public static final String[] exts = {BookFormat.FORMAT_PDZ, BookFormat.FORMAT_EPUB, BookFormat.FORMAT_PDF, BookFormat.FORMAT_PDG, BookFormat.FORMAT_TXT, BookFormat.FORMAT_PDZX, ".doc", ".xls", ".ppt", ".docx", ".xlsx", ".pptx", BookFormat.FORMAT_PDF, BookFormat.FORMAT_TXT, ".wps", ".mp4"};
    public static final String[] exts2 = {"pdz", "epub", "pdf", "pdg", "txt", "pdzx", "doc", "xls", "ppt", "docx", "xlsx", "pptx", "pdf", "txt", "wps", "mp4"};
    public static final String[] mimeType = {"application/pdz", "text/*", "application/pdf", "application/pdg", "text/plain", "application/pdzx", "application/msword", "application/vnd.ms-excel", "application/vnd.ms-powerpoint", "application/vnd.openxmlformats-officedocument.wordprocessingml.document", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", "application/vnd.openxmlformats-officedocument.presentationml.presentation", "application/vnd.ms-works", "video/mp4"};
    private static final String[] resName = {"图书", "论文", "文档", "视频"};
    private static final long serialVersionUID = -4819480154392137451L;
    public String author;
    public String bookMark;
    public String bookPath;
    public String bookProtocol;
    public String bookProtocol2;
    public String certUrl;
    public String classify;
    public int completed;
    public String courseId;
    public String cover;
    public byte[] coverData;
    public int currentPage;
    public String description;
    public long downloadTime;
    public String extInfo;
    public String extras;
    public int fromType;
    public long insertTime;
    public int isImport;
    public String language;
    public String md5;
    public int orderBy;
    public int pageNo;
    public int pageNum;
    public int pageType;
    public String pageUrl;
    public String pdzUrl;
    public String publishdate;
    public String publisher;
    private String shuchengId;
    public String ssid;
    public int startPage;
    public String statisticExt;
    public int statisticFrom;
    public String studentId;
    public String subject;
    public String title;
    public long updateTime;
    private String uuid;
    public int bookType = -1;
    public int book_source = 0;
    public int newOrderBy = -1;
    private boolean checked = false;
    public int userType = 0;
    public int totals = 0;
    public int resourcetype = 0;

    public Book() {
    }

    public static String getBookExt(int bookType) {
        String[] strArr = exts;
        return (bookType < 0 || bookType >= strArr.length) ? strArr[0] : strArr[bookType];
    }

    public static int getExpandedNameIdx(String name) {
        int i11 = 0;
        while (true) {
            String[] strArr = exts;
            if (i11 >= strArr.length) {
                return -1;
            }
            if (strArr[i11].equalsIgnoreCase(name)) {
                return i11;
            }
            i11++;
        }
    }

    public static boolean isFromShuCheng(int source) {
        return source == 1 || source == 6 || source == 7 || source == 8 || source == 10;
    }

    public int getBookType() {
        return this.bookType;
    }

    public static int getBookType(String ext) {
        int i11 = 0;
        if (ext != null) {
            int i12 = 0;
            while (true) {
                String[] strArr = exts;
                if (i12 >= strArr.length) {
                    break;
                }
                if (ext.toLowerCase().equals(strArr[i12])) {
                    return i12;
                }
                i12++;
            }
        }
        if (ext == null) {
            return -1;
        }
        while (true) {
            String[] strArr2 = exts2;
            if (i11 >= strArr2.length) {
                return -1;
            }
            if (ext.toLowerCase().equals(strArr2[i11])) {
                return i11;
            }
            i11++;
        }
    }

    public boolean equals(Object o11) {
        if (o11 != null && (o11 instanceof Book)) {
            Book book = (Book) o11;
            String str = this.ssid;
            if (str != null && book.ssid.equals(str)) {
                return true;
            }
        }
        return super.equals(o11);
    }

    public String getAuthor() {
        return this.author;
    }

    public String getBookMark() {
        return this.bookMark;
    }

    public String getBookPath() {
        return this.bookPath;
    }

    public String getBookProtocol() {
        return this.bookProtocol;
    }

    public String getBookProtocol2() {
        return this.bookProtocol2;
    }

    public String getBookTypeName() {
        int i11 = this.bookType;
        if (i11 < 0) {
            return "*/*";
        }
        String[] strArr = exts;
        return i11 < strArr.length ? strArr[i11].substring(1) : "*/*";
    }

    public int getBook_source() {
        return this.book_source;
    }

    public String getCertUrl() {
        return this.certUrl;
    }

    public String getClassify() {
        return this.classify;
    }

    public int getCompleted() {
        return this.completed;
    }

    public String getCourseId() {
        return this.courseId;
    }

    public String getCover() {
        return this.cover;
    }

    public byte[] getCoverData() {
        return this.coverData;
    }

    public int getCurrentPage() {
        return this.currentPage;
    }

    public String getDescription() {
        return this.description;
    }

    public String getExtras() {
        return this.extras;
    }

    public long getInsertTime() {
        return this.insertTime;
    }

    public String getLanguage() {
        return this.language;
    }

    public String getMd5() {
        return this.md5;
    }

    public String getMimeType(int bookType) {
        if (bookType < 0) {
            return "*/*";
        }
        String[] strArr = mimeType;
        return bookType < strArr.length ? strArr[bookType] : "*/*";
    }

    public int getNewOrderBy() {
        return this.newOrderBy;
    }

    public int getOrderBy() {
        return this.orderBy;
    }

    public int getPageNum() {
        return this.pageNum;
    }

    public String getPageUrl() {
        return this.pageUrl;
    }

    public String getPdzUrl() {
        return this.pdzUrl;
    }

    public String getPublishdate() {
        return this.publishdate;
    }

    public String getPublisher() {
        return this.publisher;
    }

    public String getResourceTypeName() {
        String[] strArr = resName;
        String str = strArr[0];
        int i11 = this.resourcetype;
        return (i11 <= 0 || i11 > strArr.length) ? str : strArr[i11 - 1];
    }

    public int getResourcetype() {
        return this.resourcetype;
    }

    public String getShuchengId() {
        return this.shuchengId;
    }

    public String getSsid() {
        return this.ssid;
    }

    public int getStartPage() {
        return this.startPage;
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

    public int getUserType() {
        return this.userType;
    }

    public String getUuid() {
        return this.uuid;
    }

    public boolean hasCertUrl() {
        String str = this.certUrl;
        return (str == null || str.trim().equals("") || !this.certUrl.trim().toLowerCase(Locale.getDefault()).startsWith("http")) ? false : true;
    }

    public int hashCode() {
        return this.ssid.hashCode() ^ 8005886;
    }

    public boolean isChecked() {
        return this.checked;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setBookMark(String bookMark) {
        this.bookMark = bookMark;
    }

    public void setBookPath(String bookPath) {
        this.bookPath = bookPath;
    }

    public void setBookProtocol(String bookProtocol) {
        this.bookProtocol = bookProtocol == null ? "" : bookProtocol.trim();
    }

    public void setBookProtocol2(String bookProtocol2) {
        this.bookProtocol2 = bookProtocol2 == null ? "" : bookProtocol2.trim();
    }

    public void setBookType(int bookType) {
        this.bookType = bookType;
    }

    public void setBook_source(int book_source) {
        this.book_source = book_source;
    }

    public void setCertUrl(String url) {
        this.certUrl = url;
    }

    public void setChecked(boolean checked) {
        this.checked = checked;
    }

    public void setClassify(String classify) {
        this.classify = classify;
    }

    public void setCompleted(int completed) {
        this.completed = completed;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public void setCover(String cover) {
        this.cover = cover == null ? "" : cover.trim();
    }

    public void setCurrentPage(int currentPage) {
        this.currentPage = currentPage;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setExtras(String extras) {
        this.extras = extras;
    }

    public void setInsertTime(long insertTime) {
        this.insertTime = insertTime;
    }

    public void setMd5(String md5) {
        this.md5 = md5;
    }

    public void setNewOrderBy(int newOrderBy) {
        this.newOrderBy = newOrderBy;
    }

    public void setOrderBy(int orderBy) {
        this.orderBy = orderBy;
    }

    public void setPageNum(int pageNum) {
        this.pageNum = pageNum;
    }

    public void setPageUrl(String pageUrl) {
        this.pageUrl = pageUrl;
    }

    public void setPdzUrl(String pdzUrl) {
        this.pdzUrl = pdzUrl;
    }

    public void setPublishdate(String publishdate) {
        this.publishdate = publishdate;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public void setResourcetype(int resourcetype) {
        this.resourcetype = resourcetype;
    }

    public void setShuchengId(String shuchengId) {
        this.shuchengId = shuchengId;
    }

    public void setSsid(String ssid) {
        this.ssid = ssid;
    }

    public void setStartPage(int startPage) {
        this.startPage = startPage;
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

    public void setUserType(int type) {
        this.userType = type;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public Map<String, String> toNameValuePairs() {
        HashMap map = new HashMap();
        map.put("ssid", "" + this.ssid);
        map.put("title", this.title);
        map.put("author", this.author);
        map.put("introduce", this.subject);
        map.put("publisher", this.publisher);
        map.put("publishdate", this.publishdate);
        map.put("bookSource", "" + this.book_source);
        map.put("cover", this.cover);
        map.put("totalPage", "" + this.pageNo);
        map.put("extras", this.extras);
        return map;
    }

    public String getTitleWithoutExt() {
        int iLastIndexOf;
        String bookExt = getBookExt();
        if (!C6782k.m24737l(bookExt) && C6782k.m24737l(bookExt) && (iLastIndexOf = this.title.lastIndexOf(bookExt)) > -1) {
            return this.title.substring(0, iLastIndexOf);
        }
        return this.title;
    }

    public boolean isBook() {
        int bookType = getBookType();
        if (bookType >= 0 && bookType <= 5) {
            return true;
        }
        return false;
    }

    public boolean isDocument() {
        int bookType = getBookType();
        if (bookType >= 6 && bookType <= 14) {
            return true;
        }
        return false;
    }

    public boolean isEpub() {
        if (getBookType() == 1) {
            return true;
        }
        return false;
    }

    public boolean isMsExcel() {
        int bookType = getBookType();
        if (bookType != 7 && bookType != 10) {
            return false;
        }
        return true;
    }

    public boolean isMsOffice() {
        if (isMsWord() && isMsExcel() && isMsPpt()) {
            return true;
        }
        return false;
    }

    public boolean isMsPpt() {
        int bookType = getBookType();
        if (bookType != 8 && bookType != 11) {
            return false;
        }
        return true;
    }

    public boolean isMsWord() {
        int bookType = getBookType();
        if (bookType != 6 && bookType != 9) {
            return false;
        }
        return true;
    }

    public boolean isVideo() {
        return isVideoMp4();
    }

    public boolean isVideoMp4() {
        if (getBookType() == 15) {
            return true;
        }
        return false;
    }

    public boolean isWps() {
        if (getBookType() == 14) {
            return true;
        }
        return false;
    }

    public String getBookExt() {
        String[] strArr = exts;
        String str = strArr[0];
        int i11 = this.bookType;
        return (i11 < 0 || i11 >= strArr.length) ? str : strArr[i11];
    }

    public Book(String ssid) {
        this.ssid = ssid;
    }

    public Book(String ssid, String title) {
        this.ssid = ssid;
        this.title = title;
    }
}
