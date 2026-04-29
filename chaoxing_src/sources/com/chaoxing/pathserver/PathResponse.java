package com.chaoxing.pathserver;

import java.io.Serializable;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PathResponse implements Serializable {
    public static final String HTTP_HREAD_BOOKAUTH = "BookAuth";
    public static final String HTTP_HREAD_HDDINFO = "HDDINFO";
    public static final String HTTP_HREAD_SERVERAUTH = "ServerAuth";
    public static final String HTTP_HREAD_SSAUTH = "SSAuth";
    public static final String HTTP_HREAD_SSCT = "SSCT";
    public static final String HTTP_HREAD_SSRANDOM = "SSRANDOM";
    private static final long serialVersionUID = -1402638379746023516L;
    private String author;
    private String bookAuth;
    private String bookName;
    private String bookUrl;
    private String certFilePath;
    private int errorCode;
    private String errorMsg;
    private String errorUrl;
    private String mediaType;
    private int pages;
    private String pdzUrl;
    private String publishDate;
    private String publisher;
    private String serverAuth;
    private String ssId;
    private String ssRand;
    private String ssct;
    private int startPage;
    private int userAccount;
    public HashMap<Integer, Integer> pageType = new HashMap<>();
    public HashMap<Integer, Integer> pageInfo = new HashMap<>();

    public String getAuthor() {
        return this.author;
    }

    public String getBookAuth() {
        return this.bookAuth;
    }

    public String getBookName() {
        return this.bookName;
    }

    public String getBookUrl() {
        return this.bookUrl;
    }

    public String getCertFilePath() {
        return this.certFilePath;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public String getErrorUrl() {
        return this.errorUrl;
    }

    public String getMediaType() {
        return this.mediaType;
    }

    public int getPages() {
        return this.pages;
    }

    public String getPdzUrl() {
        return this.pdzUrl;
    }

    public String getPublishDate() {
        return this.publishDate;
    }

    public String getPublisher() {
        return this.publisher;
    }

    public String getSSCT() {
        return this.ssct;
    }

    public String getSSId() {
        return this.ssId;
    }

    public String getSSRand() {
        return this.ssRand;
    }

    public String getServerAuth() {
        return this.serverAuth;
    }

    public int getStartPage() {
        return this.startPage;
    }

    public int getUserAccount() {
        return this.userAccount;
    }

    public void setAuthor(String strAuthor) {
        this.author = strAuthor;
    }

    public void setBookAuth(String strBookAuth) {
        this.bookAuth = strBookAuth;
    }

    public void setBookName(String strBookName) {
        this.bookName = strBookName;
    }

    public void setBookUrl(String strBookUrl) {
        this.bookUrl = strBookUrl;
    }

    public void setCertFilePath(String strCertFilePath) {
        this.certFilePath = strCertFilePath;
    }

    public void setErrorCode(int nErrorCode) {
        this.errorCode = nErrorCode;
    }

    public void setErrorMsg(String strErrorMsg) {
        this.errorMsg = strErrorMsg;
    }

    public void setErrorUrl(String strErrorUrl) {
        this.errorUrl = strErrorUrl;
    }

    public void setMediaType(String strMediaType) {
        this.mediaType = strMediaType;
    }

    public void setPages(int nPages) {
        this.pages = nPages;
    }

    public void setPdzUrl(String strPdzUrl) {
        this.pdzUrl = strPdzUrl;
    }

    public void setPublishDate(String strPublishDate) {
        this.publishDate = strPublishDate;
    }

    public void setPublisher(String strPublisher) {
        this.publisher = strPublisher;
    }

    public void setSSCT(String strSSCT) {
        this.ssct = strSSCT;
    }

    public void setSSId(String strSSId) {
        this.ssId = strSSId;
    }

    public void setSSRand(String strSSRand) {
        this.ssRand = strSSRand;
    }

    public void setServerAuth(String strServerAuth) {
        this.serverAuth = strServerAuth;
    }

    public void setStartPage(int startPage) {
        this.startPage = startPage;
    }

    public void setUserAccount(int nUserAccount) {
        this.userAccount = nUserAccount;
    }
}
