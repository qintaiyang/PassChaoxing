package com.chaoxing.reader.epub.nativeapi;

import android.graphics.Bitmap;
import android.util.Log;
import com.chaoxing.reader.epub.InterfaceC23683t1;
import com.fort.andjni.JniLib;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class EpubDocument {
    public static final int EVENT_CALC_CATALOG_PAGE_COMPLETE = 3;
    public static final int EVENT_CALC_FILE_PAGE_COMPLETE = 2;
    public static final int EVENT_CALC_PAGE_COMPLETE = 1;
    public static final int EVENT_CALC_PAGE_START = 0;
    public static final int EVENT_PROGRESS = 5;
    public static final int EVENT_STOP = 4;
    private static volatile EpubDocument sInstance;
    private InterfaceC23683t1 onEventListener;

    public boolean closeDocument() {
        return JniLib.m107280cZ(EpubDocument.class, this, 121);
    }

    public native void nativeCloseDocument();

    public native int nativeDrawPage(int fileId, int pageNumber, Bitmap bitmap, PageInfo pageInfo);

    public native Bookmark nativeGetBookmark(Catalog catalog);

    public native Bookmark nativeGetBookmarkByLink(String uri);

    public native Catalog[] nativeGetCatalog();

    public native String nativeGetContentByBookmark(Bookmark bookmark, int length);

    public native int nativeGetEpubInfo(String epubPath, EpubInfo epubInfo);

    public native int nativeGetFileCount();

    public native byte[] nativeGetImageByPath(String path);

    public native int nativeGetPageCountByFile(int fileId);

    public native int nativeGetPageNumberByBookmark(Bookmark bookmark);

    public native ParagrahFlagInfo[] nativeGetParagrahByBookmark(Bookmark start, Bookmark end);

    public native String nativeGetTextByBookmark(Bookmark start, Bookmark end);

    public native int nativeLayout(int width, int height, int left, int top2, int right, int bottom, float density);

    public native int[] nativeLocateCatalog(int index);

    public native EpubInfo nativeOpenDocument(String path);

    public native int nativeSetBackgroundColor(int color);

    public native int nativeSetCacheDir(String dir);

    public native int nativeSetFontResource(String[] fontResource);

    public native int nativeSetForegroundColor(int color);

    public native int nativeSetTextLevel(int level);

    static {
        System.loadLibrary("iconv");
        System.loadLibrary("epub");
    }

    public static EpubDocument get() {
        if (sInstance == null) {
            synchronized (EpubDocument.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new EpubDocument();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public void onEvent(int event, String message) {
        if (this.onEventListener != null) {
            Log.d("EpubDocument", "onEvent: event=" + event + ", message=" + message);
            this.onEventListener.onEvent(event, message);
        }
    }

    public void setOnEventListener(InterfaceC23683t1 onEventListener) {
        this.onEventListener = onEventListener;
    }

    private EpubDocument() {
    }
}
