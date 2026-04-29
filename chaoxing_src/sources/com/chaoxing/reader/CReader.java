package com.chaoxing.reader;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.reader.epub.EpubActivity;
import com.chaoxing.reader.epub.InterfaceC23677r1;
import com.chaoxing.reader.epub.mark.PageMark;
import com.chaoxing.reader.pdz.PdzActivity;
import com.chaoxing.router.reader.bean.CBook;
import java.util.ArrayList;
import java.util.List;
import p894qq.InterfaceC39310a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CReader {
    public static final String ARGS_CBOOK = "cBook";
    public static final String ARGS_CBOOK_ONLINE = "cBookonline";
    public static final String ARGS_NOTE_ID = "noteId";
    public static final String ARGS_PAGE_MARK = "pageMark";
    public static boolean DEVELOP = false;
    public static final int EDIT_NOTE_CODE = 3;
    public static final int OPEN_NOTE_CODE = 2;
    public static final int SHARE_REQUEST_CODE = 1;
    public static final int TAKE_NOTE_REQUEST_CODE = 0;
    private static CReader sInstance;
    private InterfaceC39310a cookieHandler;
    private String userAgent;
    private CReaderCallback callback = new C23902v();
    private final List<CReadEventListener> readEventListenerList = new ArrayList();

    public void share(Activity activity, CBook cBook) {
        CReaderCallback cReaderCallback = this.callback;
        if (cReaderCallback != null) {
            cReaderCallback.share(activity, cBook);
        }
    }

    public static CReader get() {
        if (sInstance == null) {
            synchronized (CReader.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new CReader();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public void addReadEventListener(CReadEventListener listener) {
        if (this.readEventListenerList.contains(listener)) {
            return;
        }
        this.readEventListenerList.add(listener);
    }

    public void deleteNote(Activity activity, CBook cBook, PageMark pageMark) {
        CReaderCallback cReaderCallback = this.callback;
        if (cReaderCallback != null) {
            cReaderCallback.deleteNote(activity, cBook, pageMark, null);
        }
    }

    public void editNote(Activity activity, CBook cBook, PageMark pageMark, int requestCode) {
        CReaderCallback cReaderCallback = this.callback;
        if (cReaderCallback != null) {
            cReaderCallback.editNote(activity, cBook, pageMark, requestCode);
        }
    }

    public CReaderCallback getCallback() {
        return this.callback;
    }

    public InterfaceC39310a getCookieHandler() {
        return this.cookieHandler;
    }

    public String getUserAgent() {
        return this.userAgent;
    }

    public String getUserPuid() {
        CReaderCallback cReaderCallback = this.callback;
        if (cReaderCallback != null) {
            return cReaderCallback.getUserId();
        }
        return null;
    }

    public void init(@NonNull CReaderCallback callback) {
        this.callback = callback;
    }

    public void initHTTP(String userAgent, InterfaceC39310a cookieHandler) {
        this.userAgent = userAgent;
        this.cookieHandler = cookieHandler;
    }

    public boolean isShowNote() {
        CReaderCallback cReaderCallback = this.callback;
        if (cReaderCallback != null) {
            return cReaderCallback.isShowNote();
        }
        return true;
    }

    public void loadNote(Activity activity, CBook cBook, PageMark pageMark, InterfaceC23677r1 noteLoaderCallback) {
        CReaderCallback cReaderCallback = this.callback;
        if (cReaderCallback != null) {
            cReaderCallback.loadNote(activity, cBook, pageMark, noteLoaderCallback);
        }
    }

    public void loadNotes(Activity activity, CBook cBook, List<PageMark> pageMarks, InterfaceC23677r1 noteLoaderCallback) {
        CReaderCallback cReaderCallback = this.callback;
        if (cReaderCallback != null) {
            cReaderCallback.loadNotes(activity, cBook, pageMarks, noteLoaderCallback);
        }
    }

    public void openNote(Activity activity, CBook cBook, PageMark pageMark, int requestCode) {
        CReaderCallback cReaderCallback = this.callback;
        if (cReaderCallback != null) {
            cReaderCallback.openNote(activity, cBook, pageMark, requestCode);
        }
    }

    public void removeReadEventListener(CReadEventListener listener) {
        this.readEventListenerList.remove(listener);
    }

    public void sendFlipPageEvent(CBook book, int pageNumber, int pageCount) {
        for (CReadEventListener cReadEventListener : this.readEventListenerList) {
            if (cReadEventListener != null) {
                cReadEventListener.onFlipPage(book, pageNumber, pageCount);
            }
        }
    }

    public void takeNotes(Activity activity, CBook cBook, PageMark pageMark, int requestCode) {
        CReaderCallback cReaderCallback = this.callback;
        if (cReaderCallback != null) {
            cReaderCallback.takeNotes(activity, cBook, pageMark, requestCode);
        }
    }

    private CReader() {
    }

    public static Intent getOpenBookIntent(Context context, CBook cBook) {
        if (!cBook.getFormat().isEpub() && !cBook.getFormat().isTxt() && !cBook.getFormat().isPdzx()) {
            if (!cBook.getFormat().isPdz() && !cBook.getFormat().isPdg() && !cBook.getFormat().isPdf()) {
                return null;
            }
            Intent intent = new Intent(context, (Class<?>) PdzActivity.class);
            intent.putExtra(ARGS_CBOOK, cBook);
            return intent;
        }
        Intent intent2 = new Intent(context, (Class<?>) EpubActivity.class);
        intent2.putExtra(ARGS_CBOOK, cBook);
        return intent2;
    }

    public static void openBook(Context context, CBook cBook) {
        Intent openBookIntent = getOpenBookIntent(context, cBook);
        if (openBookIntent != null) {
            context.startActivity(openBookIntent);
        } else {
            C6518a.m23606k(context, "该格式暂不支持").m23623s();
        }
    }

    public void share(Activity activity, CBook cBook, String content, int requestCode) {
        CReaderCallback cReaderCallback = this.callback;
        if (cReaderCallback != null) {
            cReaderCallback.share(activity, cBook, content, requestCode);
        }
    }
}
