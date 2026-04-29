package com.chaoxing.widget;

import android.content.Context;
import com.chaoxing.dao.C6826a;
import com.chaoxing.document.BookNote;
import com.chaoxing.reader.bookreader.C23512e;
import com.chaoxing.reader.document.LineInfo;
import com.chaoxing.reader.document.PageWordInfo;
import com.chaoxing.reader.document.WordInfo;
import com.chaoxing.reader.view.BookView;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class DrawLineController {
    private C6826a bookNoteDBManager;
    private C23512e mBookReaderInfo;
    private BookView mBookView;
    private Context mContext;

    private WordInfo getWordInfo(PageWordInfo pageWordInfo, long offset, long contentId) {
        WordInfo wordInfo = null;
        if (pageWordInfo == null) {
            return null;
        }
        for (int i11 = 0; i11 < pageWordInfo.getLines().length; i11++) {
            LineInfo lineInfo = pageWordInfo.lines[i11];
            int i12 = 0;
            while (true) {
                WordInfo[] wordInfoArr = lineInfo.words;
                if (i12 >= wordInfoArr.length) {
                    break;
                }
                WordInfo wordInfo2 = wordInfoArr[i12];
                if (wordInfo2 != null && wordInfo2.offset == offset && wordInfo2.contentID == contentId) {
                    wordInfo = wordInfo2;
                    break;
                }
                i12++;
            }
        }
        return wordInfo;
    }

    public int deleteLine(WordInfo mFirstWordInfo, WordInfo mLastWordInfo) {
        C6826a c6826a = this.bookNoteDBManager;
        C23512e c23512e = this.mBookReaderInfo;
        return c6826a.m24987d(c23512e.f87412j, c23512e.f87428z.getBookPageInfo().m94586a().getPageWordsInfo().fileID, mFirstWordInfo, mLastWordInfo);
    }

    public int deleteLineByBookNote(BookNote bookNote) {
        return this.bookNoteDBManager.m24985b(bookNote);
    }

    public void drawLineOperation() {
        PageWordInfo pageWordInfo;
        this.mBookView.m97333j0();
        PageWordInfo pageWordsInfo = this.mBookReaderInfo.f87428z.getBookPageInfo().m94586a().getPageWordsInfo();
        int i11 = 0;
        if (pageWordsInfo == null || pageWordsInfo.getLines().length <= 0) {
            this.mBookView.m97327g0(false);
            return;
        }
        this.mBookView.setBookReaderInfo(this.mBookReaderInfo);
        ArrayList<BookNote> arrayListM24990g = this.bookNoteDBManager.m24990g(this.mBookReaderInfo.f87412j, pageWordsInfo.fileID);
        if (arrayListM24990g == null || arrayListM24990g.isEmpty()) {
            this.mBookView.m97327g0(false);
            return;
        }
        int color = -1;
        while (i11 < arrayListM24990g.size()) {
            BookNote bookNote = arrayListM24990g.get(i11);
            if (bookNote != null) {
                WordInfo wordInfo = getWordInfo(pageWordsInfo, bookNote.getbOffset(), bookNote.getbContentId());
                WordInfo wordInfo2 = getWordInfo(pageWordsInfo, bookNote.geteOffset(), bookNote.geteContentId());
                pageWordInfo = pageWordsInfo;
                this.mBookView.setBookNotes(arrayListM24990g);
                color = bookNote.getColor();
                this.mBookView.m97343o0(wordInfo, wordInfo2);
            } else {
                pageWordInfo = pageWordsInfo;
            }
            i11++;
            pageWordsInfo = pageWordInfo;
        }
        this.mBookView.m97305N(color);
        this.mBookView.m97327g0(true);
    }

    public BookNote getBookNoteByWordInfo(WordInfo mFirstWordInfo, WordInfo mLastWordInfo) {
        C6826a c6826a = this.bookNoteDBManager;
        C23512e c23512e = this.mBookReaderInfo;
        return c6826a.m24989f(c23512e.f87412j, c23512e.f87428z.getBookPageInfo().m94586a().getPageWordsInfo().fileID, mFirstWordInfo, mLastWordInfo);
    }

    public int getMode() {
        return this.mBookView.getCurrentMode();
    }

    public String getSelectTextLines() {
        return this.mBookView.getSelectTextMoreLines();
    }

    public String getSelectTextToString() {
        return this.mBookView.getSelectText();
    }

    public void insertLine(BookNote bookNote) {
        this.bookNoteDBManager.m24991h(bookNote);
    }

    public void reLoadCurrentPage() {
        this.mBookView.m97329h0();
    }

    public void refreshCurrentPageExistsLines(C23512e mBookReaderInfo, PageWordInfo pageWordInfo, C6826a bookNoteDBManager) {
        PageWordInfo pageWordInfo2;
        this.mBookView.m97333j0();
        ArrayList<BookNote> arrayListM24990g = bookNoteDBManager.m24990g(mBookReaderInfo.f87412j, pageWordInfo.fileID);
        if (arrayListM24990g != null && !arrayListM24990g.isEmpty()) {
            int i11 = 0;
            while (i11 < arrayListM24990g.size()) {
                if (arrayListM24990g.get(i11) != null) {
                    PageWordInfo pageWordInfo3 = pageWordInfo;
                    WordInfo wordInfo = getWordInfo(pageWordInfo3, r0.getbOffset(), r0.getbContentId());
                    pageWordInfo2 = pageWordInfo3;
                    WordInfo wordInfo2 = getWordInfo(pageWordInfo2, r0.geteOffset(), r0.geteContentId());
                    this.mBookView.setBookNotes(arrayListM24990g);
                    this.mBookView.m97343o0(wordInfo, wordInfo2);
                    this.mBookView.m97327g0(true);
                } else {
                    pageWordInfo2 = pageWordInfo;
                }
                i11++;
                pageWordInfo = pageWordInfo2;
            }
        }
    }

    public void setBookReaderInfo(C23512e bookReaderInfo) {
        this.mBookReaderInfo = bookReaderInfo;
    }

    public void setBookView(BookView bookView) {
        this.mBookView = bookView;
    }

    public DrawLineController(Context context) {
        this.mContext = context;
        this.bookNoteDBManager = new C6826a(context);
    }
}
