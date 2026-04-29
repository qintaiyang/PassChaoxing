package mq;

import android.text.TextUtils;
import com.chaoxing.bookshelf.RenameBookActivity;
import com.chaoxing.reader.epub.mark.BookMarks;
import com.chaoxing.reader.epub.mark.LabelVersions;
import com.chaoxing.reader.epub.mark.PageMark;
import java.util.Locale;
import okhttp3.FormBody;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: mq.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C37802a {

    /* renamed from: a */
    public static final String f139528a = "https://bookyd.chaoxing.com/apis/label/uploadLabel";

    /* renamed from: b */
    public static final String f139529b = "https://bookyd.chaoxing.com/apis/label/getLabelsVersion?";

    /* renamed from: c */
    public static final String f139530c = "https://bookyd.chaoxing.com/apis/label/getLabelList";

    /* renamed from: d */
    public static final String f139531d = "https://bookyd.chaoxing.com/apis/bookmark/getBookmarksVersion?";

    /* renamed from: e */
    public static final String f139532e = "https://bookyd.chaoxing.com/apis/bookmark/uploadBookmark";

    /* renamed from: f */
    public static final String f139533f = "https://bookyd.chaoxing.com/apis/bookmark/getBookmarkList";

    /* renamed from: g */
    public static final String f139534g = "https://bookyd.chaoxing.com/apis/font/getBookFont?";

    /* renamed from: h */
    public static final String f139535h = "https://bookyd.chaoxing.com/apis/label/getLabelNotes?";

    /* renamed from: a */
    public static String m155464a(String puid, int page, int pageSize) {
        return String.format(Locale.US, "https://bookyd.chaoxing.com/apis/font/getBookFont?puid=%s&page=%d&pageSize=%d", puid, Integer.valueOf(page), Integer.valueOf(pageSize));
    }

    /* renamed from: b */
    public static String m155465b(String puid, String bookId, String modifyTime, int pageSize) {
        return String.format(Locale.US, "https://bookyd.chaoxing.com/apis/label/getLabelNotes?puid=%s&bookId=%s&modifyTime=%s&pageSize=%d", puid, bookId, modifyTime, Integer.valueOf(pageSize));
    }

    /* renamed from: c */
    public static FormBody m155466c(String puid, String ids, String uuids) {
        return new FormBody.Builder().add("puid", puid).add("ids", ids).add("uuids", uuids).build();
    }

    /* renamed from: d */
    public static String m155467d(String puid, String modifyTime, String deleted, int pageSize, int needCount) {
        return String.format(Locale.US, "https://bookyd.chaoxing.com/apis/label/getLabelsVersion?puid=%s&modifyTime=%s&deleted=%s&pageSize=%d&needCount=%d", puid, modifyTime, deleted, Integer.valueOf(pageSize), Integer.valueOf(needCount));
    }

    /* renamed from: e */
    public static FormBody m155468e(String puid, String ids, String uuids) {
        return new FormBody.Builder().add("puid", puid).add("ids", ids).add("uuids", uuids).build();
    }

    /* renamed from: f */
    public static String m155469f(String puid, String modifyTime, String deleted, int pageSize, int needCount) {
        return String.format(Locale.US, "https://bookyd.chaoxing.com/apis/bookmark/getBookmarksVersion?puid=%s&modifyTime=%s&deleted=%s&pageSize=%d&needCount=%d", puid, modifyTime, deleted, Integer.valueOf(pageSize), Integer.valueOf(needCount));
    }

    /* renamed from: g */
    public static FormBody m155470g(BookMarks bookMarks, String puid) {
        int i11;
        if (bookMarks.getOperation() == PageMark.OPERATION.DELETE.ordinal()) {
            i11 = 1;
        } else {
            i11 = 0;
        }
        return new FormBody.Builder().add("id", bookMarks.getUuid()).add("uuid", bookMarks.getUuid()).add("puid", puid).add(RenameBookActivity.f20441j, bookMarks.getBookId()).add("fileId", String.valueOf(bookMarks.getFileId())).add("offset", String.valueOf(bookMarks.getOffset())).add("contentId", String.valueOf(bookMarks.getContentId())).add(LabelVersions.DELETED, String.valueOf(i11)).build();
    }

    /* renamed from: h */
    public static FormBody m155471h(PageMark pageMark, String puid) {
        int i11;
        String mark;
        String noteCid;
        if (pageMark.getOperation() == PageMark.OPERATION.DELETE.ordinal()) {
            i11 = 1;
        } else {
            i11 = 0;
        }
        FormBody.Builder builderAdd = new FormBody.Builder().add("id", pageMark.getUuid()).add("uuid", pageMark.getUuid()).add("puid", puid).add(RenameBookActivity.f20441j, pageMark.getBookId()).add("fileId", String.valueOf(pageMark.getFileId())).add("contentId", String.valueOf(pageMark.getContentId())).add("fileId2", String.valueOf(pageMark.getFileId2())).add("contentId2", String.valueOf(pageMark.getContentId2())).add("offset", String.valueOf(pageMark.getOffset())).add("offset2", String.valueOf(pageMark.getOffset2())).add("type", String.valueOf(pageMark.getType()));
        if (TextUtils.isEmpty(pageMark.getMark())) {
            mark = "";
        } else {
            mark = pageMark.getMark();
        }
        FormBody.Builder builderAdd2 = builderAdd.add("mark", mark);
        if (TextUtils.isEmpty(pageMark.getNoteCid())) {
            noteCid = " ";
        } else {
            noteCid = pageMark.getNoteCid();
        }
        return builderAdd2.add("noteCid", noteCid).add(LabelVersions.DELETED, String.valueOf(i11)).build();
    }
}
