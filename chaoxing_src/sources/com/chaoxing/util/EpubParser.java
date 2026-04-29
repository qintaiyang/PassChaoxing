package com.chaoxing.util;

import android.content.Context;
import com.chaoxing.document.Book;
import com.chaoxing.reader.C23534e;
import com.chaoxing.reader.document.BitmapInfoBak;
import com.chaoxing.reader.document.BookPagesInfo;
import com.chaoxing.reader.document.CurBookNotes;
import com.chaoxing.reader.document.CurPageNotes;
import com.chaoxing.reader.document.NoteInfo;
import com.chaoxing.reader.document.PageOutDataInfo;
import com.chaoxing.reader.document.PageWordInfo;
import com.chaoxing.reader.document.bookCatelog;
import com.fort.andjni.JniLib;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class EpubParser {
    public static final int EPUB_CANDRAW_CURRENT = 2;
    public static final int EPUB_CATEGORY_COMPUTE = 3;
    public static final int EPUB_ERROR_OCCURRED = 3;
    public static final int EPUB_OPEN_SUCCESS = 0;
    public static final int EPUB_PARSE_COMPUTE = 1;
    public static final int EPUB_REACH_FIRSTPAGE = 1;
    public static final int EPUB_REACH_LASTPAGE = 2;
    private static EpubParser epubParser;
    private int lastStatus;
    private Context mContext;
    private float m_Density;
    private float m_floatParagraphSpace;
    private float m_floatVertSpace;
    private int m_nFontSize;
    private int[] m_nFontSizeMap;
    private int m_nMarginBottom;
    private int m_nMarginLeft;
    private int m_nMarginRight;
    private int m_nMarginTop;
    private int m_nOutputHeight;
    private int m_nOutputWidth;
    private int m_nTabSize;
    private int m_nWordSpace;
    private int m_nZoomMode;
    private int m_nZoomType;
    private String m_strBindingInfo;
    private String m_strDid;
    private String m_strFontFilePath;
    private String m_strFontFilePathEng;
    private String m_strFontTitle;
    private String m_strFontTitleEng;
    private String m_strOutputPath;
    private String m_strReadBkFile;
    private String m_strSSNum;
    private String m_strUserName;
    private InterfaceC24882a onParseStatusChangedListener;
    private JniParm pageOutDataInfoType;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.util.EpubParser$a */
    public interface InterfaceC24882a {
        /* renamed from: a */
        void m101709a(int oldStatus, int status);
    }

    public EpubParser() {
        JniLib.m107279cV(EpubParser.class, this, Integer.valueOf(InterfaceC32369r.f125151J0));
    }

    public static EpubParser getInstance(Context ctx) {
        Object objM107277cL = JniLib.m107277cL(EpubParser.class, ctx, 157);
        if (objM107277cL == null) {
            return null;
        }
        return (EpubParser) objM107277cL;
    }

    private void initMember() {
        JniLib.m107279cV(EpubParser.class, this, Integer.valueOf(InterfaceC32369r.f125155L0));
    }

    public native int closeBook();

    public native byte[] deleteCurPageNoteById(int id2);

    public native byte[] drawCurPageHighLight(NoteInfo note, String noteInfoClassFilePath);

    public native BitmapInfoBak drawCurPageHighLightObj(NoteInfo note, String noteInfoClassFilePath, String bitmapInfoClassFilePath);

    public native int getAllPageNum();

    public Book getBookInfo(String epubFilePath, String bookClassFilePath) {
        return getBookInfo(epubFilePath, bookClassFilePath, C23534e.f87558a, C23534e.f87559b);
    }

    public native Book getBookInfo(String epubFilePath, String bookClassFilePath, int coverWidth, int coverHeight);

    public native CurBookNotes getBookNotes(String curBookNotesClassFilePath, String noteInfoClassFilePath);

    public native bookCatelog[] getCatalog(String catelogClassFilePath);

    public native bookCatelog getChapterInfoByPageNumber(int pageNo, int level, String catelogClassFilePath);

    public native bookCatelog getChapterInfoByRecordAndChapterLevel(BookPagesInfo bpi, int level, String catelogClassFilePath, String bookPagesInfoClassFilePath);

    public native String getContentByRecordAndLength(BookPagesInfo bpi, int length, String bookPagesInfoClassFilePath);

    public native CurPageNotes getCurPageNotes(String curPageNotesClassFilePath, String noteInfoClassFilePath);

    public native PageOutDataInfo getCurrentPage();

    public native int getCurrentPageNum();

    public native BookPagesInfo getCurrentRecord(String bookPagesInfoClassFilePath);

    public native BookPagesInfo[] getEbookPagesInfo(String bookPagesInfoClassFilePath);

    public native int getFlipStaus();

    public native int getJniMarginBottom();

    public native int getJniMarginLeft();

    public native int getJniMarginRight();

    public native int getJniMarginTop();

    public native int getLastError();

    public native byte[] getMultiFileData(String filePath, int type);

    public native PageOutDataInfo getNextPage(boolean isCache);

    public native PageOutDataInfo getPageByRecord(BookPagesInfo bpi, String bookPagesInfoClassFilePath);

    public native BookPagesInfo getPageEndRecord(String bookPagesInfoClassFilePath);

    public native String getPageInfoFileName();

    public native int getPageNumberByRecord(BookPagesInfo bpi, String bookPagesInfoClassFilePath);

    public JniParm getPageOutDataInfoTpye() {
        Object objM107277cL = JniLib.m107277cL(EpubParser.class, this, 152);
        if (objM107277cL == null) {
            return null;
        }
        return (JniParm) objM107277cL;
    }

    public native PageOutDataInfo getPrevPage(boolean isCache);

    public native int getStatus();

    public native int getTabSize();

    public native int getVertSpace();

    public native int getWordSpace();

    public native int getZoomRatio();

    public native int gotoCatalog(int index);

    public native PageOutDataInfo gotoInterPage(String url);

    public native PageOutDataInfo gotoPage(int pageNo);

    public native int initJavaClass();

    public native byte[] modifyCurPageNoteById(NoteInfo note, String NoteInfoClassFilePath);

    public native int movePageToRecord(BookPagesInfo bpi, String bookPagesInfoClassFilePath);

    public void onParseStatusChanged(int status) {
        JniLib.m107279cV(EpubParser.class, this, Integer.valueOf(status), 153);
    }

    public native int openBook(String epubFilePath);

    public native int openBookNew(String epubFilePath);

    public native int outputSizeChaged(int width, int height);

    public native int popRecordBuffer();

    public native int pushRecordIntoBuffer(BookPagesInfo bpi, String bookPagesInfoClassFilePath);

    public native int setBackgroundColor(int bule, int green, int red);

    public native int setBookNotes(CurBookNotes cbn, String curBookNotesClassFilePath, String NoteInfoClassFilePath);

    public native int setCurPageWordInfo(PageWordInfo pwi, String pageWordInfoClassFilePath, String lineInfoClassFilePath, String wordInfoClassFilePath);

    public native int setCurrentBookRecordPath(String filePath);

    public native int setCurrentPageNum(int pageNo);

    public native void setCurrentPageNumber(int pageNo);

    public native int setCurrentRecord(BookPagesInfo bpi, String bookPagesInfoClassFilePath);

    public native int setEbookPagesInfo(BookPagesInfo[] bpi, String bookPagesInfoClassFilePath);

    public native int setForegroundColor(int bule, int green, int red);

    public native int setHighLightColorTypeAutoChange(int type);

    public native void setJniMargin(int left, int top2, int right, int bottom);

    public native void setJniMarginBottom(int bottom);

    public native void setJniMarginLeft(int left);

    public native void setJniMarginRight(int right);

    public native void setJniMarginTop(int top2);

    public void setMargin(int left, int top2, int right, int bottom) {
        JniLib.m107279cV(EpubParser.class, this, Integer.valueOf(left), Integer.valueOf(top2), Integer.valueOf(right), Integer.valueOf(bottom), Integer.valueOf(InterfaceC32369r.f125147H0));
    }

    public void setOnParseStatusChangedListener(InterfaceC24882a onParseStatusChangedListener) {
        JniLib.m107279cV(EpubParser.class, this, onParseStatusChangedListener, Integer.valueOf(InterfaceC32369r.f125149I0));
    }

    public native int setPageEndRecord(BookPagesInfo bpi, String bookPagesInfoClassFilePath);

    public native void setVertSpace(float size);

    public native int setZoomRatio(int ratio);

    public native int zoomDefault();

    public native int zoomIn();

    public native int zoomOut();

    static {
        System.loadLibrary("EpubReader9");
    }

    public String getBindingInfo() {
        return this.m_strBindingInfo;
    }

    public float getDensity() {
        return this.m_Density;
    }

    public String getDid() {
        return this.m_strDid;
    }

    public String getFontFilePath() {
        return this.m_strFontFilePath;
    }

    public String getFontFilePathEng() {
        return this.m_strFontFilePathEng;
    }

    public int getFontSize() {
        return this.m_nFontSize;
    }

    public int[] getFontSizeMap() {
        return this.m_nFontSizeMap;
    }

    public String getFontTitle() {
        return this.m_strFontTitle;
    }

    public String getFontTitleEng() {
        return this.m_strFontTitleEng;
    }

    public float getLineSpaceEpub() {
        return this.m_floatVertSpace;
    }

    public int getMarginBottom() {
        return this.m_nMarginBottom;
    }

    public int getMarginLeft() {
        return this.m_nMarginLeft;
    }

    public int getMarginRight() {
        return this.m_nMarginRight;
    }

    public int getMarginTop() {
        return this.m_nMarginTop;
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

    public float getParagraphSpaceEpub() {
        return this.m_floatParagraphSpace;
    }

    public String getReadBk() {
        return this.m_strReadBkFile;
    }

    public String getSSNum() {
        return this.m_strSSNum;
    }

    public int getTabSizeEpub() {
        return this.m_nTabSize;
    }

    public String getUserName() {
        return this.m_strUserName;
    }

    public int getWordSpaceEpub() {
        return this.m_nWordSpace;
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

    public void setDensity(float size) {
        this.m_Density = size;
    }

    public void setDid(String strDid) {
        this.m_strDid = strDid;
    }

    public void setFontFilePath(String fname) {
        this.m_strFontFilePath = fname;
    }

    public void setFontFilePathEng(String fname) {
        this.m_strFontFilePathEng = fname;
    }

    public void setFontSize(int size) {
        this.m_nFontSize = size;
    }

    public void setFontTitle(String title) {
        this.m_strFontTitle = title;
    }

    public void setFontTitleEng(String title) {
        this.m_strFontTitleEng = title;
    }

    public void setLineSpace(float size) {
        this.m_floatVertSpace = size;
    }

    public void setMarginBottom(int margin) {
        this.m_nMarginBottom = margin;
    }

    public void setMarginLeft(int margin) {
        this.m_nMarginLeft = margin;
    }

    public void setMarginRight(int margin) {
        this.m_nMarginRight = margin;
    }

    public void setMarginTop(int margin) {
        this.m_nMarginTop = margin;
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

    public void setParagraphSpace(float paragraphSpace) {
        this.m_floatParagraphSpace = paragraphSpace;
    }

    public void setReadBk(String strReadBk) {
        this.m_strReadBkFile = strReadBk;
    }

    public void setSSNum(String strSSNum) {
        this.m_strSSNum = strSSNum;
    }

    public void setTabSize(int size) {
        this.m_nTabSize = size;
    }

    public void setUserName(String strUserName) {
        this.m_strUserName = strUserName;
    }

    public void setWordSpace(int size) {
        this.m_nWordSpace = size;
    }

    public void setZoomMode(int nZoomMode) {
        this.m_nZoomMode = nZoomMode;
    }

    public void setZoomType(int nZoomType) {
        this.m_nZoomType = nZoomType;
    }
}
