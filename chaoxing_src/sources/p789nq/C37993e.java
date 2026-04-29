package p789nq;

import android.content.Context;
import com.chaoxing.reader.CReader;
import com.chaoxing.reader.epub.BookFont;
import com.chaoxing.reader.epub.mark.BookMarks;
import com.chaoxing.reader.epub.mark.PageMark;
import com.chaoxing.reader.epub.p263db.EpubDatabase;
import com.chaoxing.reader.util.C23893r;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: nq.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C37993e {

    /* renamed from: b */
    public static C37993e f140395b;

    /* renamed from: a */
    public final EpubDatabase f140396a;

    /* renamed from: g */
    public static C37993e m156477g(Context context) {
        if (f140395b == null) {
            synchronized (C37993e.class) {
                try {
                    if (f140395b == null) {
                        f140395b = new C37993e(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f140395b;
    }

    /* renamed from: a */
    public long m156478a(BookMarks bookMarks) {
        return this.f140396a.mo95486h().mo156463c(bookMarks);
    }

    /* renamed from: b */
    public long m156479b(String bookId, String uuid) {
        return this.f140396a.mo95486h().mo156462b(bookId, uuid);
    }

    /* renamed from: c */
    public long m156480c(PageMark pageMark) {
        return this.f140396a.mo95487k().mo156504h(pageMark);
    }

    /* renamed from: d */
    public long m156481d(String bookId, String uuid) {
        return this.f140396a.mo95487k().mo156498b(bookId, uuid);
    }

    /* renamed from: e */
    public BookFont m156482e(String objectId) {
        return this.f140396a.mo95485g().mo156454g(objectId);
    }

    /* renamed from: f */
    public List<BookMarks> m156483f(String bookId) {
        return this.f140396a.mo95486h().mo156468h(bookId, CReader.get().getUserPuid(), BookMarks.OPERATION.DELETE.ordinal());
    }

    /* renamed from: h */
    public List<BookMarks> m156484h(String bookId) {
        return this.f140396a.mo95486h().mo156467g(bookId, CReader.get().getUserPuid());
    }

    /* renamed from: i */
    public List<PageMark> m156485i(String bookId) {
        return this.f140396a.mo95487k().mo156506j(bookId, CReader.get().getUserPuid());
    }

    /* renamed from: j */
    public List<PageMark> m156486j(String bookId) {
        return this.f140396a.mo95487k().mo156505i(bookId, CReader.get().getUserPuid(), PageMark.OPERATION.DELETE.ordinal());
    }

    /* renamed from: k */
    public List<PageMark> m156487k(String bookId, int fileId) {
        return this.f140396a.mo95487k().mo156507k(bookId, fileId, PageMark.OPERATION.DELETE.ordinal());
    }

    /* renamed from: l */
    public long m156488l(BookFont bookFont) {
        return this.f140396a.mo95485g().mo156456i(bookFont);
    }

    /* renamed from: m */
    public long m156489m(BookMarks bookMarks) {
        return this.f140396a.mo95486h().mo156465e(bookMarks);
    }

    /* renamed from: n */
    public long m156490n(BookMarks bookMarks) {
        return this.f140396a.mo95486h().mo156470j(bookMarks);
    }

    /* renamed from: o */
    public long m156491o(PageMark pageMark) {
        return this.f140396a.mo95487k().mo156502f(pageMark);
    }

    /* renamed from: p */
    public long m156492p(PageMark pageMark) {
        return this.f140396a.mo95487k().mo156499c(pageMark);
    }

    /* renamed from: q */
    public long m156493q(BookMarks bookMarks) {
        return this.f140396a.mo95486h().mo156466f(bookMarks);
    }

    /* renamed from: r */
    public long m156494r(PageMark pageMark) {
        return this.f140396a.mo95487k().mo156500d(pageMark);
    }

    /* renamed from: s */
    public List<BookMarks> m156495s(String bookId) {
        List<BookMarks> listMo156464d = this.f140396a.mo95486h().mo156464d(bookId);
        if (!C23893r.m97227e(listMo156464d)) {
            for (int i11 = 0; i11 < listMo156464d.size(); i11++) {
                listMo156464d.get(i11).setOperation(BookMarks.OPERATION.MODIFY.ordinal());
                listMo156464d.get(i11).setUserId(CReader.get().getUserPuid());
            }
            this.f140396a.mo95486h().mo156461a(listMo156464d);
        }
        return m156483f(bookId);
    }

    /* renamed from: t */
    public List<PageMark> m156496t(String bookId) {
        List<PageMark> listMo156503g = this.f140396a.mo95487k().mo156503g(bookId);
        if (!C23893r.m97227e(listMo156503g)) {
            for (int i11 = 0; i11 < listMo156503g.size(); i11++) {
                listMo156503g.get(i11).setOperation(PageMark.OPERATION.MODIFY.ordinal());
                listMo156503g.get(i11).setPuid(CReader.get().getUserPuid());
            }
            this.f140396a.mo95487k().mo156497a(listMo156503g);
        }
        return m156486j(bookId);
    }

    public C37993e(Context context) {
        this.f140396a = EpubDatabase.m95484j(context.getApplicationContext());
    }
}
