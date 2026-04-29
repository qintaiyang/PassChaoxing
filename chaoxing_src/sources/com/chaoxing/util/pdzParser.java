package com.chaoxing.util;

import com.fort.andjni.JniLib;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class pdzParser {
    private int m_nOutputHeight;
    private int m_nOutputWidth;
    private int m_nZoomType;
    private String m_strBindingInfo;
    private String m_strDid;
    private String m_strUserName;

    public pdzParser() {
        JniLib.m107279cV(pdzParser.class, this, Integer.valueOf(InterfaceC32369r.f125167R0));
    }

    public native void EndPdf();

    public native String GetSpecifiedPage(int pageNum, int dataLen);

    public native byte[] SaveAsBmp(int pageNum, int pageType, String szBmpName);

    public native void SetBookAuth(String szBookAuth);

    public native void StartPdf(String pdfName, String userPassword, String ownerPassword, int[] libId, int[] libBindingNum, String pdfCacheFile);

    public native String getCert(String strPdzFilePath, String strUsername, String strUserAccount, String strDid);

    public native String getInFileName(int pageType, int pageNum);

    public native String getMetaData();

    public native int getNumberInFile(int pageType, int pageNum);

    public native int[] getPageInfo();

    public native int getPdfPageNum();

    public native String getPdgFileName(String strInfoFile, int pageType, int pageNum);

    public native int[] getPdgPageInfo(String strInfoFile);

    public native String getSSAuth(String strUri, int userAccount, int hddKey);

    public native int preparePage(int pageType, int pageNum);

    static {
        System.loadLibrary("pdfparser10");
    }

    public String getBindingInfo() {
        return this.m_strBindingInfo;
    }

    public String getDid() {
        return this.m_strDid;
    }

    public int getOutputHeight() {
        return this.m_nOutputHeight;
    }

    public int getOutputWidth() {
        return this.m_nOutputWidth;
    }

    public String getUserName() {
        return this.m_strUserName;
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

    public void setOutputWidth(int nOutputWidth) {
        this.m_nOutputWidth = nOutputWidth;
    }

    public void setUserName(String strUserName) {
        this.m_strUserName = strUserName;
    }

    public void setZoomType(int nZoomType) {
        this.m_nZoomType = nZoomType;
    }
}
