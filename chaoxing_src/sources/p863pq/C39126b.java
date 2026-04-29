package p863pq;

import com.chaoxing.reader.epub.EpubPage;
import com.chaoxing.reader.epub.EpubViewModel;
import com.chaoxing.reader.epub.mark.BookMarks;
import com.chaoxing.reader.epub.nativeapi.Bookmark;
import com.chaoxing.reader.epub.nativeapi.PageTextInfo;
import com.chaoxing.reader.epub.nativeapi.TextLineInfo;
import com.chaoxing.reader.epub.nativeapi.WordInfo;
import com.chaoxing.reader.util.C23893r;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pq.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C39126b {

    /* renamed from: a */
    public static C39126b f142257a = null;

    /* renamed from: b */
    public static final int f142258b = 30;

    /* renamed from: b */
    public static C39126b m159289b() {
        if (f142257a == null) {
            f142257a = new C39126b();
        }
        return f142257a;
    }

    /* renamed from: a */
    public BookMarks m159290a(EpubPage epubPage, List<BookMarks> marks) {
        Bookmark bookmark;
        BookMarks bookMarks = null;
        if (epubPage != null && epubPage.m95183c() != null && !C23893r.m97227e(marks)) {
            PageTextInfo pageTextInfo = epubPage.m95183c().textInfo;
            if (pageTextInfo != null) {
                TextLineInfo[] textLineInfoArr = pageTextInfo.lineArr;
                if (textLineInfoArr != null && textLineInfoArr.length > 0) {
                    for (int i11 = 0; i11 < marks.size(); i11++) {
                        BookMarks bookMarks2 = marks.get(i11);
                        for (TextLineInfo textLineInfo : textLineInfoArr) {
                            WordInfo[] wordInfoArr = textLineInfo.wordArr;
                            int length = wordInfoArr.length;
                            int i12 = 0;
                            while (true) {
                                if (i12 >= length) {
                                    break;
                                }
                                WordInfo wordInfo = wordInfoArr[i12];
                                if (wordInfo != null && bookMarks2 != null) {
                                    boolean z11 = bookMarks2.getContentId() == wordInfo.contentId && bookMarks2.getOffset() == wordInfo.offset;
                                    if (bookMarks2.getFileId() == epubPage.m95183c().bookmark.fileId && z11) {
                                        bookMarks = new BookMarks();
                                        bookMarks.setOffset(wordInfo.offset);
                                        bookMarks.setContentId(wordInfo.contentId);
                                        bookMarks.setFileId(epubPage.m95183c().bookmark.fileId);
                                        bookMarks.setOperation(bookMarks2.getOperation());
                                        bookMarks.setUuid(bookMarks2.getUuid());
                                        bookMarks.setBookId(bookMarks2.getBookId());
                                        bookMarks.setUserId(bookMarks2.getUserId());
                                        bookMarks.setContent(bookMarks2.getContent());
                                        bookMarks.setVersion(bookMarks2.getVersion());
                                        break;
                                    }
                                }
                                i12++;
                            }
                        }
                    }
                    return bookMarks;
                }
            } else if (!C23893r.m97227e(marks) && (bookmark = epubPage.m95183c().bookmark) != null) {
                for (int i13 = 0; i13 < marks.size(); i13++) {
                    BookMarks bookMarks3 = marks.get(i13);
                    if (bookMarks3 != null && bookMarks3.getOffset() == bookmark.offset && bookMarks3.getContentId() == bookmark.contentId && bookMarks3.getFileId() == bookmark.fileId) {
                        BookMarks bookMarks4 = new BookMarks();
                        bookMarks4.setFileId(bookMarks3.getFileId());
                        bookMarks4.setContentId(bookMarks3.getContentId());
                        bookMarks4.setOffset(bookMarks3.getOffset());
                        bookMarks4.setOperation(bookMarks3.getOperation());
                        bookMarks4.setUuid(bookMarks3.getUuid());
                        bookMarks4.setBookId(bookMarks3.getBookId());
                        bookMarks4.setUserId(bookMarks3.getUserId());
                        bookMarks4.setContent(bookMarks3.getContent());
                        bookMarks4.setVersion(bookMarks3.getVersion());
                        return bookMarks4;
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: d */
    public String m159292d(EpubPage epubPage) {
        PageTextInfo pageTextInfo;
        TextLineInfo[] textLineInfoArr;
        StringBuilder sb2 = new StringBuilder();
        if (epubPage != null && (pageTextInfo = epubPage.m95183c().textInfo) != null && (textLineInfoArr = pageTextInfo.lineArr) != null && textLineInfoArr.length > 0) {
            int i11 = 1;
            for (TextLineInfo textLineInfo : textLineInfoArr) {
                WordInfo[] wordInfoArr = textLineInfo.wordArr;
                for (int i12 = 0; i12 < wordInfoArr.length && i11 <= 30; i12++) {
                    sb2.append(wordInfoArr[i12].toWord());
                    i11++;
                }
            }
        }
        return sb2.toString();
    }

    /* renamed from: c */
    public Bookmark m159291c(EpubViewModel viewModel) {
        if (!C23893r.m97225c(viewModel.m95276u().m95567d().getBookMark())) {
            Bookmark bookmark = new Bookmark();
            String bookMark = viewModel.m95276u().m95567d().getBookMark();
            if (bookMark.contains(Constants.ACCEPT_TIME_SEPARATOR_SERVER)) {
                String[] strArrSplit = bookMark.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                if (!C23893r.m97225c(strArrSplit[0]) && strArrSplit[0].contains(",")) {
                    String[] strArrSplit2 = strArrSplit[0].split(",");
                    bookmark.fileId = Integer.parseInt(strArrSplit2[0]);
                    bookmark.contentId = Integer.parseInt(strArrSplit2[1]);
                    bookmark.offset = Integer.parseInt(strArrSplit2[2]);
                }
            }
            return bookmark;
        }
        return null;
    }
}
