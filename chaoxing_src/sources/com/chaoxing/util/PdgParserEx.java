package com.chaoxing.util;

import com.chaoxing.reader.document.BookCertInfo;
import com.fort.andjni.JniLib;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PdgParserEx {
    private int m_nOutputHeight;
    private int m_nOutputWidth;
    private int m_nReadMode;
    private int m_nZoomMode;
    private int m_nZoomType;
    private String m_strBindingInfo;
    private String m_strDid;
    private String m_strOutputPath;
    private String m_strReadBkFile;
    private String m_strSSNum;
    private String m_strUserName;

    public PdgParserEx() {
        JniLib.m107279cV(PdgParserEx.class, this, 162);
    }

    public native int Clear();

    public native String floattest();

    public String getBindingInfo() {
        return this.m_strBindingInfo;
    }

    public native String getBindingInfo(String fileName);

    public native int getBookType(String strPdzFilePath);

    public String getCert(String strPdzFilePath, String strUserAccount, String strDid) {
        Object objM107277cL = JniLib.m107277cL(PdgParserEx.class, this, strPdzFilePath, strUserAccount, strDid, 161);
        if (objM107277cL == null) {
            return null;
        }
        return (String) objM107277cL;
    }

    public native String getCert(String strPdzFilePath, String strUserName, String strUserAccount, String strDid);

    public native BookCertInfo getCertEx(String strPdzFilePath, String strUserName, String strUserId, String strDid, String strKey, String bookCertInfoClass);

    public native String getImgInfo(int pageType, int pageNo);

    public native String getMetaData();

    public native String getMetaDataEx(String strPdzFilePath);

    public native int getOutputFile(String strPdzFilePath, String outputFile, String strBookAuth);

    public native int getOutputFileEx(String strPdzFilePath, String outputFile, String strBookAuth);

    public native int[] getPageInfo();

    public native String getSSAuth(String strUri, int userAccount, int hddKey);

    public native String inttest();

    public native byte[] parsePdg1Buffer(String strPdgFilePath, int pageType, int pageNo, int[] libId, int[] libBindingNum);

    public native byte[] parsePdg1BufferEx(byte[] bData, int pageType, int pageNo, String strSaveFile);

    public native byte[] parsePdzBuffer(String strPdzFilePath, String strBookAuth, int pageType, int pageNo, int newBook, int zoomMode);

    public native byte[] parsePdzImg(String strPdzFilePath, String strBookAuth, int pageType, int pageNo, int newBook, int zoomMode);

    static {
        System.loadLibrary("pdgparser13");
    }

    public String getDid() {
        return this.m_strDid;
    }

    public int getOutputHeight() {
        return this.m_nOutputHeight;
    }

    public String getOutputPath() {
        return this.m_strOutputPath;
    }

    public int getOutputWidth() {
        return this.m_nOutputWidth;
    }

    public String getReadBk() {
        return this.m_strReadBkFile;
    }

    public int getReadMode() {
        return this.m_nReadMode;
    }

    public String getSSNum() {
        return this.m_strSSNum;
    }

    public String getUserName() {
        return this.m_strUserName;
    }

    public int getZoomMode() {
        return this.m_nZoomMode;
    }

    public int getZoomType() {
        return this.m_nZoomType;
    }

    public void setBindingInfo(String strBindingInfo) {
        this.m_strBindingInfo = strBindingInfo;
    }

    public void setDid(String strDid) {
        this.m_strDid = strDid;
    }

    public void setOutputHeight(int nOutputHeight) {
        this.m_nOutputHeight = nOutputHeight;
    }

    public void setOutputPath(String strOutputPath) {
        this.m_strOutputPath = strOutputPath;
    }

    public void setOutputWidth(int nOutputWidth) {
        this.m_nOutputWidth = nOutputWidth;
    }

    public void setReadBk(String strReadBk) {
        this.m_strReadBkFile = strReadBk;
    }

    public void setReadMode(int readMode) {
        this.m_nReadMode = readMode;
    }

    public void setSSNum(String strSSNum) {
        this.m_strSSNum = strSSNum;
    }

    public void setUserName(String strUserName) {
        this.m_strUserName = strUserName;
    }

    public void setZoomMode(int nZoomMode) {
        this.m_nZoomMode = nZoomMode;
    }

    public void setZoomType(int nZoomType) {
        this.m_nZoomType = nZoomType;
    }
}
