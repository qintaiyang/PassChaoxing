package com.chaoxing.widget;

import android.app.Activity;
import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.document.MuluElement;
import com.chaoxing.reader.C23502R;
import com.chaoxing.reader.bookreader.C23512e;
import com.chaoxing.reader.bookreader.InterfaceC23517j;
import com.chaoxing.reader.document.PageInfo;
import com.chaoxing.reader.document.bookCatelog;
import com.fanzhou.C25727R;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p584ft.C33150j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BookCatalogManager {
    private BookmarkAdapterEx bookmarkAdapter;
    private File catFile;
    private ReadCatalogManager catalogManager;
    private EpubDrawLineAdapterEx drawLineAdapterEx;
    private EpubReadCatalogPopupWindow epubReadCatalogPopupWindow;
    protected InterfaceC23517j mActionListener;
    private Activity mActivity;
    private C23512e mBookReaderInfo;
    private ArrayList<MuluElement> mPdfOutlines;
    private ArrayList<MuluElement> mPdfOutlinesCount;
    private ReadNoteManager mReadNoteManager;
    private ReadCatalogPopupWindow readCatalogPopupWindow;
    private SparseIntArray validPageType = new SparseIntArray();

    private void changeDrawLineMode() throws Resources.NotFoundException {
        int color = this.mActivity.getResources().getColor(C25727R.color.epub_black_content_text_color);
        int color2 = this.mActivity.getResources().getColor(C25727R.color.color_666666);
        if (this.mActivity.getResources().getColor(C25727R.color.epub_black_bg_color) == this.mBookReaderInfo.f87402S.m94677d()) {
            this.drawLineAdapterEx.setNormalModeTextColor(color);
            this.drawLineAdapterEx.setReadMode(1);
        } else {
            this.drawLineAdapterEx.setNightModeTextColor(color2);
            this.drawLineAdapterEx.setReadMode(0);
        }
    }

    private void changeMarkMode() throws Resources.NotFoundException {
        int color = this.mActivity.getResources().getColor(C25727R.color.epub_black_content_text_color);
        int color2 = this.mActivity.getResources().getColor(C25727R.color.color_666666);
        if (this.mActivity.getResources().getColor(C25727R.color.epub_black_bg_color) == this.mBookReaderInfo.f87402S.m94677d()) {
            this.bookmarkAdapter.setNormalModeTextColor(color);
            this.bookmarkAdapter.setReadMode(1);
        } else {
            this.bookmarkAdapter.setNightModeTextColor(color2);
            this.bookmarkAdapter.setReadMode(0);
        }
    }

    private void getCatalog(ArrayList<MuluElement> mPdfOutlinesCount, ArrayList<MuluElement> mPdfOutlines) throws XmlPullParserException, Resources.NotFoundException, IOException {
        XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
        xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        XmlPullParser xmlPullParserNewPullParser = xmlPullParserFactoryNewInstance.newPullParser();
        Boolean bool = Boolean.FALSE;
        if (this.catFile == null) {
            return;
        }
        xmlPullParserNewPullParser.setInput(new FileInputStream(this.catFile), "UTF-8");
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (xmlPullParserNewPullParser.getEventType() != 1) {
            try {
                if (xmlPullParserNewPullParser.getEventType() == 2) {
                    String name = xmlPullParserNewPullParser.getName();
                    if (name.equals("tree")) {
                        MuluElement muluElement = new MuluElement(String.valueOf(i11), xmlPullParserNewPullParser.getAttributeValue(1), false, false, "00", 0, Integer.valueOf(xmlPullParserNewPullParser.getAttributeValue(2)).intValue(), Integer.valueOf(xmlPullParserNewPullParser.getAttributeValue(4)).intValue(), false);
                        mPdfOutlinesCount.add(muluElement);
                        mPdfOutlines.add(muluElement);
                        bool = Boolean.TRUE;
                        i13 = i11;
                    } else if (name.equals("node")) {
                        String attributeValue = xmlPullParserNewPullParser.getAttributeValue(1);
                        int iIntValue = Integer.valueOf(xmlPullParserNewPullParser.getAttributeValue(2)).intValue();
                        int iIntValue2 = Integer.valueOf(xmlPullParserNewPullParser.getAttributeValue(4)).intValue();
                        if (bool.booleanValue()) {
                            mPdfOutlines.add(new MuluElement(String.valueOf(i11), attributeValue, true, false, String.valueOf(i13), 1, iIntValue, iIntValue2, false));
                        } else {
                            MuluElement muluElement2 = new MuluElement(String.valueOf(i11), attributeValue, false, false, "00", 0, iIntValue, iIntValue2, false);
                            mPdfOutlinesCount.add(muluElement2);
                            mPdfOutlines.add(muluElement2);
                        }
                        i12++;
                    }
                } else if (xmlPullParserNewPullParser.getEventType() == 3 && xmlPullParserNewPullParser.getName().equals("tree") && i12 > 0) {
                    mPdfOutlinesCount.get(mPdfOutlinesCount.size() - 1).setMhasChild(true);
                    i12 = 0;
                }
                xmlPullParserNewPullParser.next();
                i11++;
            } catch (IOException e11) {
                e11.printStackTrace();
            } catch (XmlPullParserException e12) {
                e12.printStackTrace();
            }
        }
        String[] pageType = getPageType();
        if (pageType != null) {
            int i14 = 0;
            for (String str : pageType) {
                MuluElement muluElement3 = new MuluElement("-1", str, false, false, "00", 0, 1, this.validPageType.get(i14), false);
                if (i11 <= 0 || !pageType[i14].equalsIgnoreCase(this.mActivity.getString(C25727R.string.txt_page))) {
                    if (pageType[i14].equalsIgnoreCase(this.mActivity.getString(C25727R.string.att_page))) {
                        mPdfOutlinesCount.add(mPdfOutlinesCount.size(), muluElement3);
                        mPdfOutlines.add(mPdfOutlines.size(), muluElement3);
                    } else {
                        mPdfOutlinesCount.add(i14, muluElement3);
                        mPdfOutlines.add(i14, muluElement3);
                    }
                }
                i14++;
            }
        }
    }

    private void getCatalogEpub(ArrayList<MuluElement> mPdfOutlinesCount, ArrayList<MuluElement> mPdfOutlines) {
        bookCatelog[] bookcatelogArrM96901F = this.mBookReaderInfo.f87416n.m96901F();
        if (bookcatelogArrM96901F == null || bookcatelogArrM96901F.length == 0) {
            return;
        }
        int length = bookcatelogArrM96901F.length;
        int[] iArr = new int[10];
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            bookCatelog bookcatelog = bookcatelogArrM96901F[i12];
            if (bookcatelog.level == 1) {
                MuluElement muluElement = new MuluElement(String.valueOf(i12), bookcatelog.title, false, false, "00", 0, bookcatelog.f87557id, 6, false);
                muluElement.setCatelogIndex(bookcatelog.index);
                muluElement.setPageNo(bookcatelog.startPage);
                if (i12 < length - 1) {
                    if (bookcatelog.level < bookcatelogArrM96901F[i12 + 1].level) {
                        muluElement.setMhasChild(true);
                    }
                }
                mPdfOutlinesCount.add(muluElement);
                mPdfOutlines.add(muluElement);
                iArr[bookcatelog.level - 1] = i12;
                i11 = i12;
            } else {
                MuluElement muluElement2 = new MuluElement(String.valueOf(i12), bookcatelog.title, true, false, String.valueOf(i11), 1, bookcatelog.f87557id, 6, false);
                muluElement2.setCatelogIndex(bookcatelog.index);
                muluElement2.setPageNo(bookcatelog.startPage);
                if (i12 < length - 1) {
                    int i13 = bookcatelogArrM96901F[i12 + 1].level;
                    int i14 = bookcatelog.level;
                    if (i14 < i13) {
                        iArr[i14 - 1] = i12;
                    }
                }
                mPdfOutlines.add(muluElement2);
            }
        }
    }

    private View getEpubBookmarksView() throws Resources.NotFoundException {
        Activity activity = this.mActivity;
        int i11 = C23502R.layout.lib_reader_epub_bookmark_list_item;
        C23512e c23512e = this.mBookReaderInfo;
        this.bookmarkAdapter = new EpubBookmarkAdapterEx(activity, i11, c23512e.f87412j, c23512e.f87397N);
        changeMarkMode();
        EpubBookmarkManager epubBookmarkManager = new EpubBookmarkManager(this.mActivity, C25727R.layout.epub_bookmark_list_popup, (EpubBookmarkAdapterEx) this.bookmarkAdapter);
        epubBookmarkManager.setBookCatalogManager(this);
        epubBookmarkManager.setReaderListener(this.mActionListener);
        return epubBookmarkManager.getRootView();
    }

    private View getEpubDrawLineView() throws Resources.NotFoundException {
        if (this.drawLineAdapterEx == null) {
            this.drawLineAdapterEx = new EpubDrawLineAdapterEx(this.mActivity, C25727R.layout.epub_drawline_list_item, this.mBookReaderInfo.f87412j);
        }
        changeMarkMode();
        EpubDrawLineManager epubDrawLineManager = new EpubDrawLineManager(this.mActivity, C25727R.layout.epub_drawline_list, this.drawLineAdapterEx);
        epubDrawLineManager.setReaderListener(this.mActionListener);
        return epubDrawLineManager.getRootView();
    }

    private String[] getPageType() throws Resources.NotFoundException {
        int size;
        String[] stringArray = this.mActivity.getResources().getStringArray(C25727R.array.page_type);
        C23512e c23512e = this.mBookReaderInfo;
        int i11 = c23512e.f87409g;
        int i12 = 0;
        if (i11 != 0) {
            if (i11 != 1 || (size = c23512e.f87423u.pageType.size()) <= 0) {
                return null;
            }
            String[] strArr = new String[size];
            while (i12 < size) {
                int iIntValue = this.mBookReaderInfo.f87423u.pageType.get(Integer.valueOf(i12)).intValue();
                this.validPageType.put(i12, iIntValue);
                strArr[i12] = stringArray[iIntValue];
                i12++;
            }
            return strArr;
        }
        int i13 = 0;
        for (int i14 = 1; i14 <= 6; i14++) {
            if (this.mBookReaderInfo.f87413k.get(Integer.valueOf(i14)).intValue() > 0) {
                i13++;
            }
        }
        if (i13 <= 0) {
            return null;
        }
        String[] strArr2 = new String[i13];
        for (int i15 = 1; i15 <= 6; i15++) {
            if (this.mBookReaderInfo.f87413k.get(Integer.valueOf(i15)).intValue() > 0) {
                strArr2[i12] = stringArray[i15];
                this.validPageType.put(i12, i15);
                i12++;
            }
        }
        return strArr2;
    }

    private View getPdfBookmarksView() {
        Activity activity = this.mActivity;
        int i11 = C25727R.layout.pdg_bookmark_list_item;
        C23512e c23512e = this.mBookReaderInfo;
        PdgBookmarkAdapterEx pdgBookmarkAdapterEx = new PdgBookmarkAdapterEx(activity, i11, c23512e.f87412j, c23512e.f87397N);
        this.bookmarkAdapter = pdgBookmarkAdapterEx;
        pdgBookmarkAdapterEx.setReadMode(0);
        this.bookmarkAdapter.setNormalModeTextColor(this.mActivity.getResources().getColor(C25727R.color.read_pdg_catalog_text_normal));
        PdgBookmarkManager pdgBookmarkManager = new PdgBookmarkManager(this.mActivity, C25727R.layout.pdg_bookmark_list_popup, (PdgBookmarkAdapterEx) this.bookmarkAdapter);
        pdgBookmarkManager.setBookCatalogManager(this);
        pdgBookmarkManager.setReaderListener(this.mActionListener);
        return pdgBookmarkManager.getRootView();
    }

    public void dismissEpubCatalogPopView() {
        EpubReadCatalogPopupWindow epubReadCatalogPopupWindow = this.epubReadCatalogPopupWindow;
        if (epubReadCatalogPopupWindow == null || !epubReadCatalogPopupWindow.isShowing()) {
            return;
        }
        this.epubReadCatalogPopupWindow.dismiss();
    }

    public void dismissPopupWindow() throws Resources.NotFoundException {
        ReadCatalogPopupWindow readCatalogPopupWindow = this.readCatalogPopupWindow;
        if (readCatalogPopupWindow != null && readCatalogPopupWindow.isShowing()) {
            this.readCatalogPopupWindow.dismissInAnimation();
        }
        EpubReadCatalogPopupWindow epubReadCatalogPopupWindow = this.epubReadCatalogPopupWindow;
        if (epubReadCatalogPopupWindow == null || !epubReadCatalogPopupWindow.isShowing()) {
            return;
        }
        this.epubReadCatalogPopupWindow.dismiss();
    }

    public void downloadCat() {
        new Thread() { // from class: com.chaoxing.widget.BookCatalogManager.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() throws IOException {
                try {
                    File file = new File(BookCatalogManager.this.mBookReaderInfo.f87417o, BookCatalogManager.this.mBookReaderInfo.f87412j);
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    String str = BookCatalogManager.this.mBookReaderInfo.f87412j + "_cat.xml";
                    if (BookCatalogManager.this.mBookReaderInfo.f87415m == null || BookCatalogManager.this.mBookReaderInfo.f87415m.length() <= 0) {
                        BookCatalogManager.this.catFile = new File(file, str);
                    } else {
                        BookCatalogManager.this.catFile = new File(BookCatalogManager.this.mBookReaderInfo.f87415m, str);
                    }
                    if (!BookCatalogManager.this.catFile.exists()) {
                        BookCatalogManager.this.catFile.createNewFile();
                        if (BookCatalogManager.this.mBookReaderInfo.f87410h == 100 && C23512e.f87383X.creatCatxml(BookCatalogManager.this.catFile.getAbsolutePath())) {
                            C23512e.f87383X.addCatxml(BookCatalogManager.this.catFile.getAbsolutePath());
                        }
                    } else if (BookCatalogManager.this.catFile.length() > 0) {
                        return;
                    }
                    new C33150j().m134624a(BookCatalogManager.this.mBookReaderInfo.m94724g(), C33150j.m134623f(BookCatalogManager.this.mBookReaderInfo.f87412j), BookCatalogManager.this.catFile);
                } catch (IOException | Exception unused) {
                }
            }
        }.start();
    }

    public View getCatalogView() throws Resources.NotFoundException {
        if (this.mPdfOutlines == null) {
            initMuluData();
        }
        new MuluAdapter(this.mActivity, C25727R.layout.catalog_listitem, this.mPdfOutlinesCount, this.mPdfOutlines).setReadMode(this.mBookReaderInfo.f87402S.m94681h());
        PageInfo pageInfo = this.mBookReaderInfo.f87428z;
        int i11 = pageInfo.pageType;
        int i12 = pageInfo.pageNo;
        if (this.catalogManager == null) {
            this.catalogManager = new ReadCatalogManager(this.mActivity, C25727R.layout.read_catalog_list);
        }
        this.catalogManager.setPdfOutlines(this.mPdfOutlines);
        this.catalogManager.setPdfOutlinesCount(this.mPdfOutlinesCount);
        this.catalogManager.setReaderListener(this.mActionListener);
        this.catalogManager.setCurrentPage(i11, i12);
        return this.catalogManager.getRootView();
    }

    public View getEpubCatalogView() throws Resources.NotFoundException {
        if (this.mPdfOutlines == null) {
            initMuluData();
        }
        new MuluAdapter(this.mActivity, C25727R.layout.epub_catalog_listitem, this.mPdfOutlinesCount, this.mPdfOutlines).setReadMode(this.mBookReaderInfo.f87402S.m94676c());
        PageInfo pageInfo = this.mBookReaderInfo.f87428z;
        int i11 = pageInfo.pageType;
        int i12 = pageInfo.pageNo;
        if (this.catalogManager == null) {
            this.catalogManager = new ReadCatalogManager(this.mActivity, C25727R.layout.epub_read_catalog_list);
        }
        this.catalogManager.setPdfOutlines(this.mPdfOutlines);
        this.catalogManager.setPdfOutlinesCount(this.mPdfOutlinesCount);
        this.catalogManager.setReaderListener(this.mActionListener);
        this.catalogManager.setCurrentPage(i11, i12);
        return this.catalogManager.getRootView();
    }

    public void hiddenBtnBack() {
        ReadCatalogPopupWindow readCatalogPopupWindow = this.readCatalogPopupWindow;
        if (readCatalogPopupWindow != null) {
            readCatalogPopupWindow.hiddenBtnBack();
        }
        EpubReadCatalogPopupWindow epubReadCatalogPopupWindow = this.epubReadCatalogPopupWindow;
        if (epubReadCatalogPopupWindow != null) {
            epubReadCatalogPopupWindow.hiddenBtnBack();
        }
    }

    public void initMuluData() {
        this.mPdfOutlinesCount = new ArrayList<>();
        this.mPdfOutlines = new ArrayList<>();
        try {
            if (this.mBookReaderInfo.m94702B()) {
                getCatalogEpub(this.mPdfOutlinesCount, this.mPdfOutlines);
            } else {
                getCatalog(this.mPdfOutlinesCount, this.mPdfOutlines);
            }
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e("BookCatalogManager", (String) null, e11);
        }
    }

    public void setReadNoteManager(ReadNoteManager mReadNoteManager) {
        this.mReadNoteManager = mReadNoteManager;
    }

    public void showBtnBack() {
        ReadCatalogPopupWindow readCatalogPopupWindow = this.readCatalogPopupWindow;
        if (readCatalogPopupWindow != null) {
            readCatalogPopupWindow.showBtnBack();
        }
        EpubReadCatalogPopupWindow epubReadCatalogPopupWindow = this.epubReadCatalogPopupWindow;
        if (epubReadCatalogPopupWindow != null) {
            epubReadCatalogPopupWindow.showBtnBack();
        }
    }

    public void showCatalogView() throws Resources.NotFoundException, NumberFormatException {
        if (this.readCatalogPopupWindow == null) {
            ReadCatalogPopupWindow readCatalogPopupWindow = new ReadCatalogPopupWindow(this.mActivity, C25727R.layout.read_pdg_catalog);
            this.readCatalogPopupWindow = readCatalogPopupWindow;
            readCatalogPopupWindow.addCatalogView(getCatalogView(), null);
            this.readCatalogPopupWindow.addCatalogView(this.mReadNoteManager.getReadNoteListView(), null);
            this.mReadNoteManager.mReadNoteListManager.setBookCatalogManager(this);
            this.readCatalogPopupWindow.addCatalogView(getPdfBookmarksView(), null);
        }
        PageInfo pageInfo = this.mBookReaderInfo.f87428z;
        this.catalogManager.setCurrentPage(pageInfo.pageType, pageInfo.pageNo);
        this.mReadNoteManager.mReadNoteListManager.refreshNoteList();
        this.bookmarkAdapter.refresh();
        this.readCatalogPopupWindow.startInAnimation();
        this.readCatalogPopupWindow.showAtLocation(this.mActivity.getWindow().getDecorView(), 3, 0, 0);
        C6778g.m24682d().m24684b(this.readCatalogPopupWindow);
    }

    public void showEpubCatalogPopView() throws Resources.NotFoundException {
        if (this.epubReadCatalogPopupWindow == null) {
            EpubReadCatalogPopupWindow epubReadCatalogPopupWindow = new EpubReadCatalogPopupWindow(this.mActivity, C25727R.layout.epub_read_pdg_catalog);
            this.epubReadCatalogPopupWindow = epubReadCatalogPopupWindow;
            epubReadCatalogPopupWindow.addCatalogView(getEpubCatalogView(), null);
            this.epubReadCatalogPopupWindow.addCatalogView(getEpubBookmarksView(), null);
        }
        C23512e c23512e = this.mBookReaderInfo;
        PageInfo pageInfo = c23512e.f87428z;
        int i11 = pageInfo.pageType;
        int i12 = pageInfo.pageNo;
        bookCatelog bookcatelogM96910I = c23512e.f87416n.m96910I(i12);
        if (bookcatelogM96910I != null) {
            i12 = bookcatelogM96910I.index;
        }
        this.catalogManager.setCurrentPage(i11, i12);
        markUpdate();
        this.epubReadCatalogPopupWindow.setAnimationStyle(C25727R.style.AnimationLeftFade);
        this.epubReadCatalogPopupWindow.showAtLocation(this.mActivity.getWindow().getDecorView(), 0, 0, 0);
        this.epubReadCatalogPopupWindow.changeStyle();
        C6778g.m24682d().m24684b(this.epubReadCatalogPopupWindow);
    }

    public void showEpubCatalogView(View v11) throws Resources.NotFoundException {
        View viewInflate = ((LayoutInflater) this.mActivity.getSystemService("layout_inflater")).inflate(C25727R.layout.popup_cacatalog_window, (ViewGroup) null);
        MuluAdapter muluAdapter = new MuluAdapter(this.mActivity, C25727R.layout.catalog_listitem, this.mPdfOutlinesCount, this.mPdfOutlines);
        muluAdapter.setReadMode(this.mBookReaderInfo.f87402S.m94676c());
        C23512e c23512e = this.mBookReaderInfo;
        PageInfo pageInfo = c23512e.f87428z;
        int i11 = pageInfo.pageType;
        int i12 = pageInfo.pageNo;
        bookCatelog bookcatelogM96910I = c23512e.f87416n.m96910I(i12);
        if (bookcatelogM96910I != null) {
            i12 = bookcatelogM96910I.index;
        }
        CategoryPopupWindow categoryPopupWindow = new CategoryPopupWindow(this.mActivity, v11, viewInflate);
        muluAdapter.setCurPage(i11, i12);
        categoryPopupWindow.setReaderListener(this.mActionListener);
        categoryPopupWindow.changeBackground(this.mBookReaderInfo.f87402S.m94681h());
        categoryPopupWindow.setReadMode(this.mBookReaderInfo.f87402S.m94681h());
        categoryPopupWindow.setMuluAdapter(muluAdapter);
        categoryPopupWindow.initViews();
        categoryPopupWindow.setAnimStyle(1);
        categoryPopupWindow.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BookCatalogManager(Activity mActivity, C23512e mBookReaderInfo) {
        this.mActivity = mActivity;
        this.mBookReaderInfo = mBookReaderInfo;
        this.mActionListener = (InterfaceC23517j) mActivity;
    }

    private void lineUpdate() throws Resources.NotFoundException {
        changeDrawLineMode();
        this.drawLineAdapterEx.setBitmapManager(this.mBookReaderInfo.f87416n);
        this.drawLineAdapterEx.refresh();
    }

    private void markUpdate() throws Resources.NotFoundException {
        changeMarkMode();
        this.bookmarkAdapter.setBitmapManager(this.mBookReaderInfo.f87416n);
        this.bookmarkAdapter.refresh();
    }
}
