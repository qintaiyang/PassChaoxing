package com.fanzhou.document;

import android.os.Parcel;
import android.os.Parcelable;
import com.fanzhou.util.C26114t;
import com.fanzhou.util.C26115u;
import com.umeng.analytics.pro.C30836f;
import java.util.HashMap;
import junit.framework.C35212b;
import p1161zl.C41948a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SearchResultInfo implements Parcelable {
    public static final Parcelable.Creator<SearchResultInfo> CREATOR = new C25816a();
    private String author;
    private String content;
    private String coverUrl;

    /* renamed from: d */
    private String f98811d;
    private String detailUrl;
    private String dxid;
    private String firsturl;
    private String from;
    private boolean hasFirst;
    private String imgLink;
    private long insertTime;
    private String introduce;
    private String isbn;
    private String issn;
    private String keyword;
    private String kname;
    private String pagenum;
    private String pages;
    private String pdfUrl;
    private String period;
    private String publisher;
    private String qiHao;
    private String readUrl;
    private String readerUrl;
    private String referenceUrl;
    private String ssnum;
    private String title;
    private String url;
    private String year;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.document.SearchResultInfo$a */
    public class C25816a implements Parcelable.Creator<SearchResultInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SearchResultInfo createFromParcel(Parcel source) {
            return new SearchResultInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SearchResultInfo[] newArray(int size) {
            return new SearchResultInfo[size];
        }
    }

    public SearchResultInfo(Parcel source) {
        this.author = source.readString();
        this.coverUrl = source.readString();
        this.pdfUrl = source.readString();
        this.title = source.readString();
        this.url = source.readString();
        this.year = source.readString();
        this.readUrl = source.readString();
        this.content = source.readString();
        this.pagenum = source.readString();
        this.from = source.readString();
        this.kname = source.readString();
        this.qiHao = source.readString();
        this.isbn = source.readString();
        this.introduce = source.readString();
        this.firsturl = source.readString();
        this.readerUrl = source.readString();
        this.publisher = source.readString();
        this.pages = source.readString();
        this.keyword = source.readString();
        this.period = source.readString();
        this.issn = source.readString();
        this.imgLink = source.readString();
        this.ssnum = source.readString();
        this.dxid = source.readString();
        this.detailUrl = source.readString();
        this.insertTime = source.readLong();
        this.hasFirst = source.readByte() != 0;
        this.f98811d = source.readString();
        this.referenceUrl = source.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private String getShareFieldText(String fieldName, String fieldValue) {
        if (fieldValue == null || fieldValue.trim().equals("")) {
            return "";
        }
        return fieldName + "__" + fieldValue + ", ";
    }

    public String getAuthor() {
        return this.author;
    }

    public String getContent() {
        return this.content;
    }

    public String getCoverUrl() {
        return this.coverUrl;
    }

    public String getD() {
        return this.f98811d;
    }

    public String getDetailUrl() {
        return this.detailUrl;
    }

    public String getDxid() {
        return this.dxid;
    }

    public String getFirsturl() {
        return this.firsturl;
    }

    public String getFrom() {
        return this.from;
    }

    public String getImgLink() {
        return this.imgLink;
    }

    public long getInsertTime() {
        return this.insertTime;
    }

    public String getIntroduce() {
        return this.introduce;
    }

    public String getIsbn() {
        return this.isbn;
    }

    public String getIssn() {
        return this.issn;
    }

    public String getKeyword() {
        return this.keyword;
    }

    public String getKname() {
        return this.kname;
    }

    public String getPagenum() {
        return this.pagenum;
    }

    public String getPages() {
        return this.pages;
    }

    public String getPdfUrl() {
        return this.pdfUrl;
    }

    public String getPeriod() {
        return this.period;
    }

    public String getPublisher() {
        return this.publisher;
    }

    public String getQiHao() {
        return this.qiHao;
    }

    public String getReadUrl() {
        return this.readUrl;
    }

    public String getReaderUrl() {
        return this.readerUrl;
    }

    public String getReferenceUrl() {
        return this.referenceUrl;
    }

    public String getSsnum() {
        return this.ssnum;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUrl() {
        return this.url;
    }

    public String getYear() {
        return this.year;
    }

    public boolean isHasFirst() {
        return this.hasFirst;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setCoverUrl(String coverUrl) {
        this.coverUrl = coverUrl;
    }

    public void setD(String d11) {
        this.f98811d = d11;
    }

    public void setDetailUrl(String detailUrl) {
        this.detailUrl = detailUrl;
    }

    public void setDxid(String dxid) {
        this.dxid = dxid;
    }

    public void setFirsturl(String firsturl) {
        this.firsturl = firsturl;
    }

    public void setFrom(String from) {
        this.from = from;
    }

    public void setHasFirst(boolean hasFirst) {
        this.hasFirst = hasFirst;
    }

    public void setImgLink(String imgLink) {
        this.imgLink = imgLink;
    }

    public void setInsertTime(long insertTime) {
        this.insertTime = insertTime;
    }

    public void setIntroduce(String introduce) {
        this.introduce = introduce;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void setIssn(String issn) {
        this.issn = issn;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    public void setKname(String kname) {
        this.kname = kname;
    }

    public void setPagenum(String pagenum) {
        this.pagenum = pagenum;
    }

    public void setPages(String pages) {
        this.pages = pages;
    }

    public void setPdfUrl(String pdfUrl) {
        this.pdfUrl = pdfUrl;
    }

    public void setPeriod(String period) {
        this.period = period;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public void setQiHao(String qiHao) {
        this.qiHao = qiHao;
    }

    public void setReadUrl(String readUrl) {
        this.readUrl = readUrl;
    }

    public void setReaderUrl(String readerUrl) {
        this.readerUrl = readerUrl;
    }

    public void setReferenceUrl(String referenceUrl) {
        this.referenceUrl = referenceUrl;
    }

    public void setSsnum(String ssnum) {
        this.ssnum = ssnum;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public String toString() {
        return "SearchResultInfo [author__" + this.author + ", coverUrl__" + this.coverUrl + ", pdfUrl__" + this.pdfUrl + ", title__" + this.title + ", url__" + this.url + ", year__" + this.year + ", readUrl__" + this.readUrl + ", content__" + this.content + ", pagenum__" + this.pagenum + ", from__" + this.from + ", kname__" + this.kname + ", qiHao__" + this.qiHao + ", isbn__" + this.isbn + ", introduce__" + this.introduce + ", firsturl__" + this.firsturl + ", readerUrl__" + this.readerUrl + ", publisher__" + this.publisher + ", pages__" + this.pages + ", keyword__" + this.keyword + ", period__" + this.period + ", issn__" + this.issn + ", imgLink__" + this.imgLink + ", ssnum__" + this.ssnum + ", detailurl__" + this.detailUrl + ", dxid__" + this.dxid + "]";
    }

    public String toWeixinShareString() {
        StringBuilder sb2 = new StringBuilder("SearchResultInfo [");
        sb2.append(getShareFieldText("author", this.author));
        sb2.append(getShareFieldText(C41948a.c.f152356j, this.coverUrl));
        sb2.append(getShareFieldText("pdfUrl", this.pdfUrl));
        sb2.append(getShareFieldText("url", this.url));
        sb2.append(getShareFieldText("year", this.year));
        sb2.append(getShareFieldText("readUrl", this.readUrl));
        sb2.append(getShareFieldText("pagenum", this.pagenum));
        sb2.append(getShareFieldText("from", this.from));
        sb2.append(getShareFieldText("kname", this.kname));
        sb2.append(getShareFieldText("qiHao", this.qiHao));
        sb2.append(getShareFieldText("isbn", this.isbn));
        String str = this.introduce;
        if (str != null && str.length() > 50) {
            sb2.append(getShareFieldText("introduce", this.introduce.substring(0, 47) + C35212b.f133044f));
        }
        sb2.append(getShareFieldText("firsturl", this.firsturl));
        sb2.append(getShareFieldText("readerUrl", this.readerUrl));
        sb2.append(getShareFieldText("publisher", this.publisher));
        sb2.append(getShareFieldText(C30836f.f118393t, this.pages));
        sb2.append(getShareFieldText("keyword", this.keyword));
        sb2.append(getShareFieldText("period", this.period));
        sb2.append(getShareFieldText("issn", this.issn));
        sb2.append(getShareFieldText("imgLink", this.imgLink));
        sb2.append(getShareFieldText(C41948a.c.f152351e, this.ssnum));
        sb2.append(getShareFieldText(C41948a.a.f152335q, this.detailUrl));
        sb2.append(getShareFieldText(C41948a.c.f152355i, this.dxid));
        sb2.deleteCharAt(sb2.length() - 1);
        sb2.deleteCharAt(sb2.length() - 1);
        sb2.append("]");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.author);
        parcel.writeString(this.coverUrl);
        parcel.writeString(this.pdfUrl);
        parcel.writeString(this.title);
        parcel.writeString(this.url);
        parcel.writeString(this.year);
        parcel.writeString(this.readUrl);
        parcel.writeString(this.content);
        parcel.writeString(this.pagenum);
        parcel.writeString(this.from);
        parcel.writeString(this.kname);
        parcel.writeString(this.qiHao);
        parcel.writeString(this.isbn);
        parcel.writeString(this.introduce);
        parcel.writeString(this.firsturl);
        parcel.writeString(this.readerUrl);
        parcel.writeString(this.publisher);
        parcel.writeString(this.pages);
        parcel.writeString(this.keyword);
        parcel.writeString(this.period);
        parcel.writeString(this.issn);
        parcel.writeString(this.imgLink);
        parcel.writeString(this.ssnum);
        parcel.writeString(this.dxid);
        parcel.writeString(this.detailUrl);
        parcel.writeLong(this.insertTime);
        parcel.writeByte(this.hasFirst ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f98811d);
        parcel.writeString(this.referenceUrl);
    }

    public static SearchResultInfo getObject(String str) {
        if (!C26115u.m106829l(str)) {
            String strM106800c = C26114t.m106800c(str);
            if (!C26115u.m106829l(strM106800c)) {
                SearchResultInfo searchResultInfo = new SearchResultInfo();
                HashMap mapM106799b = C26114t.m106799b(strM106800c, ", ", "__");
                String str2 = (String) mapM106799b.get("author");
                String str3 = (String) mapM106799b.get(C41948a.c.f152356j);
                String str4 = (String) mapM106799b.get("pdfUrl");
                String str5 = (String) mapM106799b.get("title");
                String str6 = (String) mapM106799b.get("url");
                String str7 = (String) mapM106799b.get("year");
                String str8 = (String) mapM106799b.get("readUrl");
                String str9 = (String) mapM106799b.get("content");
                String str10 = (String) mapM106799b.get("pagenum");
                String str11 = (String) mapM106799b.get("from");
                if (!isEmpty(str8)) {
                    searchResultInfo.setReaderUrl(str8);
                }
                if (!isEmpty(str9)) {
                    searchResultInfo.setContent(str9);
                }
                if (!isEmpty(str10)) {
                    searchResultInfo.setPagenum(str10);
                }
                if (!isEmpty(str11)) {
                    searchResultInfo.setFrom(str11);
                }
                if (!isEmpty(str2)) {
                    searchResultInfo.setAuthor(str2);
                }
                if (!isEmpty(str3)) {
                    searchResultInfo.setCoverUrl(str3);
                }
                if (!isEmpty(str4)) {
                    searchResultInfo.setPdfUrl(str4);
                }
                if (!isEmpty(str5)) {
                    searchResultInfo.setTitle(str5);
                }
                if (!isEmpty(str6)) {
                    searchResultInfo.setUrl(str6);
                }
                if (!isEmpty(str7)) {
                    searchResultInfo.setYear(str7);
                }
                String str12 = (String) mapM106799b.get("kname");
                String str13 = (String) mapM106799b.get("qiHao");
                String str14 = (String) mapM106799b.get("isbn");
                String str15 = (String) mapM106799b.get("introduce");
                String str16 = (String) mapM106799b.get("firsturl");
                String str17 = (String) mapM106799b.get("readerUrl");
                String str18 = (String) mapM106799b.get("publisher");
                if (!isEmpty(str12)) {
                    searchResultInfo.setKname(str12);
                }
                if (!isEmpty(str13)) {
                    searchResultInfo.setQiHao(str13);
                }
                if (!isEmpty(str14)) {
                    searchResultInfo.setIsbn(str14);
                }
                if (!isEmpty(str15)) {
                    searchResultInfo.setIntroduce(str15);
                }
                if (!isEmpty(str16)) {
                    searchResultInfo.setFirsturl(str16);
                }
                if (!isEmpty(str17)) {
                    searchResultInfo.setReaderUrl(str17);
                }
                if (!isEmpty(str18)) {
                    searchResultInfo.setPublisher(str18);
                }
                String str19 = (String) mapM106799b.get(C30836f.f118393t);
                String str20 = (String) mapM106799b.get("keyword");
                String str21 = (String) mapM106799b.get("period");
                String str22 = (String) mapM106799b.get("issn");
                String str23 = (String) mapM106799b.get("imgLink");
                String str24 = (String) mapM106799b.get(C41948a.c.f152351e);
                String str25 = (String) mapM106799b.get("detailurl");
                String str26 = (String) mapM106799b.get(C41948a.c.f152355i);
                if (!isEmpty(str19)) {
                    searchResultInfo.setPages(str19);
                }
                if (!isEmpty(str20)) {
                    searchResultInfo.setKeyword(str20);
                }
                if (!isEmpty(str21)) {
                    searchResultInfo.setPeriod(str21);
                }
                if (!isEmpty(str22)) {
                    searchResultInfo.setFirsturl(str16);
                }
                if (!isEmpty(str23)) {
                    searchResultInfo.setImgLink(str23);
                }
                if (!isEmpty(str24)) {
                    searchResultInfo.setSsnum(str24);
                }
                if (!isEmpty(str25)) {
                    searchResultInfo.setDetailUrl(str25);
                }
                if (!isEmpty(str26)) {
                    searchResultInfo.setDxid(str26);
                }
                return searchResultInfo;
            }
            return null;
        }
        return null;
    }

    private static boolean isEmpty(String str) {
        if (!C26115u.m106829l(str) && !"null".equals(str)) {
            return false;
        }
        return true;
    }

    public SearchResultInfo() {
    }
}
