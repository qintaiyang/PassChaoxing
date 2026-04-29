package com.chaoxing.reader.epub;

import android.util.Log;
import com.chaoxing.reader.epub.EpubPage;
import com.chaoxing.reader.epub.nativeapi.Bookmark;
import com.chaoxing.reader.epub.nativeapi.Catalog;
import com.chaoxing.reader.p262db.Preference;
import com.chaoxing.router.reader.bean.CBook;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.epub.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23669p {

    /* renamed from: o */
    public static final String f88119o = "EPUB_READER";

    /* renamed from: a */
    public CBook f88120a;

    /* renamed from: b */
    public Preference f88121b;

    /* renamed from: c */
    public C23612a2 f88122c;

    /* renamed from: d */
    public C23672q f88123d;

    /* renamed from: f */
    public boolean f88125f;

    /* renamed from: g */
    public boolean f88126g;

    /* renamed from: h */
    public boolean f88127h;

    /* renamed from: i */
    public boolean f88128i;

    /* renamed from: j */
    public boolean f88129j;

    /* renamed from: k */
    public C23612a2 f88130k;

    /* renamed from: l */
    public Bookmark f88131l;

    /* renamed from: m */
    public boolean f88132m;

    /* renamed from: e */
    public C23638g f88124e = C23638g.m95493e();

    /* renamed from: n */
    public final List<Bookmark> f88133n = new ArrayList();

    /* renamed from: A */
    public void m95555A(C23672q epub) {
        this.f88123d = epub;
    }

    /* renamed from: B */
    public void m95556B(boolean errorOpened) {
        this.f88129j = errorOpened;
    }

    /* renamed from: C */
    public void m95557C(boolean initComplete) {
        this.f88125f = initComplete;
    }

    /* renamed from: D */
    public void m95558D(Bookmark lastBookmark) {
        this.f88131l = lastBookmark;
    }

    /* renamed from: E */
    public void m95559E(C23612a2 newSettings) {
        this.f88130k = newSettings;
    }

    /* renamed from: F */
    public void m95560F(boolean opened) {
        this.f88128i = opened;
    }

    /* renamed from: G */
    public void m95561G(boolean pendingLoadEpubPage) {
        this.f88132m = pendingLoadEpubPage;
    }

    /* renamed from: H */
    public void m95562H(Preference preference) {
        this.f88121b = preference;
    }

    /* renamed from: I */
    public void m95563I(C23612a2 settings) {
        this.f88122c = settings;
    }

    /* renamed from: a */
    public void m95564a(Bookmark bookmark) {
        Iterator<Bookmark> it = this.f88133n.iterator();
        while (it.hasNext()) {
            if (it.next().location(bookmark)) {
                return;
            }
        }
        this.f88133n.add(bookmark);
    }

    /* renamed from: b */
    public void m95565b() {
        this.f88133n.clear();
    }

    /* renamed from: c */
    public Bookmark m95566c(Bookmark bookmark) {
        for (Bookmark bookmark2 : this.f88133n) {
            if (bookmark2.location(bookmark)) {
                return bookmark2;
            }
        }
        return null;
    }

    /* renamed from: d */
    public CBook m95567d() {
        return this.f88120a;
    }

    /* renamed from: e */
    public C23638g m95568e() {
        return this.f88124e;
    }

    /* renamed from: g */
    public Catalog m95570g(Bookmark bookmark) {
        int iM95576m;
        if (bookmark == null || !m95580q() || (iM95576m = m95576m(bookmark)) <= 0) {
            return null;
        }
        ArrayList<Catalog> arrayListM95593d = m95571h().m95593d();
        int i11 = 0;
        while (i11 < arrayListM95593d.size()) {
            Catalog catalog = arrayListM95593d.get(i11);
            int i12 = catalog.startPage;
            int i13 = catalog.endPage;
            if (iM95576m >= i12 && iM95576m <= i13) {
                do {
                    i11++;
                    if (i11 >= arrayListM95593d.size()) {
                        return catalog;
                    }
                    catalog = arrayListM95593d.get(i11);
                } while (catalog.startPage <= iM95576m);
                return arrayListM95593d.get(i11 - 1);
            }
            if (i13 > iM95576m) {
                return null;
            }
            i11++;
        }
        return null;
    }

    /* renamed from: h */
    public C23672q m95571h() {
        if (this.f88123d == null) {
            this.f88123d = new C23672q();
        }
        return this.f88123d;
    }

    /* renamed from: i */
    public Bookmark m95572i() {
        if (this.f88131l == null) {
            this.f88131l = new Bookmark();
        }
        return this.f88131l;
    }

    /* renamed from: j */
    public C23612a2 m95573j() {
        return this.f88130k;
    }

    /* renamed from: n */
    public Preference m95577n() {
        return this.f88121b;
    }

    /* renamed from: o */
    public C23612a2 m95578o() {
        if (this.f88122c == null) {
            this.f88122c = new C23612a2();
        }
        return this.f88122c;
    }

    /* renamed from: p */
    public boolean m95579p() {
        return this.f88127h;
    }

    /* renamed from: q */
    public boolean m95580q() {
        return this.f88126g;
    }

    /* renamed from: r */
    public boolean m95581r() {
        return this.f88129j;
    }

    /* renamed from: s */
    public boolean m95582s() {
        return this.f88125f;
    }

    /* renamed from: t */
    public boolean m95583t() {
        return this.f88128i;
    }

    /* renamed from: u */
    public boolean m95584u() {
        return this.f88132m;
    }

    /* renamed from: v */
    public boolean m95585v() {
        return this.f88130k != null;
    }

    /* renamed from: w */
    public void m95586w(CBook cBook) {
        this.f88120a = cBook;
    }

    /* renamed from: x */
    public void m95587x(boolean calcCatalogComplete) {
        this.f88127h = calcCatalogComplete;
    }

    /* renamed from: y */
    public void m95588y(C23638g calcEvent) {
        this.f88124e = calcEvent;
    }

    /* renamed from: z */
    public void m95589z(boolean calcPageCountComplete) {
        this.f88126g = calcPageCountComplete;
    }

    /* renamed from: f */
    public Catalog m95569f(EpubPage page) {
        Catalog catalog;
        int iM95575l;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (page != null && page.m95185e() == EpubPage.PageType.PAGE && m95580q() && (iM95575l = m95575l(page)) > 0) {
            ArrayList<Catalog> arrayListM95593d = m95571h().m95593d();
            int i11 = 0;
            while (i11 < arrayListM95593d.size()) {
                catalog = arrayListM95593d.get(i11);
                int i12 = catalog.startPage;
                int i13 = catalog.endPage;
                if (iM95575l >= i12 && iM95575l <= i13) {
                    while (true) {
                        i11++;
                        if (i11 >= arrayListM95593d.size()) {
                            break;
                        }
                        catalog = arrayListM95593d.get(i11);
                        if (catalog.startPage > iM95575l) {
                            catalog = arrayListM95593d.get(i11 - 1);
                            break;
                        }
                    }
                } else {
                    if (i13 > iM95575l) {
                        break;
                    }
                    i11++;
                }
            }
            catalog = null;
        } else {
            catalog = null;
        }
        Log.i("EPUB_READER", "get catalog time : " + (System.currentTimeMillis() - jCurrentTimeMillis));
        return catalog;
    }

    /* renamed from: k */
    public int m95574k() {
        int size = 0;
        if (m95580q()) {
            Iterator<C23682t0> it = m95571h().m95597h().iterator();
            while (it.hasNext()) {
                size += it.next().m95609c().size();
            }
        }
        return size;
    }

    /* renamed from: l */
    public int m95575l(EpubPage page) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iM95184d = 0;
        if (page != null && page.m95185e() == EpubPage.PageType.PAGE && m95580q()) {
            int size = 0;
            while (iM95184d < page.m95182b().m95607a()) {
                size += m95571h().m95597h().get(iM95184d).m95609c().size();
                iM95184d++;
            }
            iM95184d = size + page.m95184d();
        }
        Log.i("EPUB_READER", "get page number time : " + (System.currentTimeMillis() - jCurrentTimeMillis));
        return iM95184d;
    }

    /* renamed from: m */
    public int m95576m(Bookmark bookmark) {
        if (!m95580q() || bookmark == null || bookmark.pageNumber <= 0) {
            return 0;
        }
        int size = 0;
        for (int i11 = 0; i11 < bookmark.fileId; i11++) {
            size += m95571h().m95597h().get(i11).m95609c().size();
        }
        return size + bookmark.pageNumber;
    }
}
