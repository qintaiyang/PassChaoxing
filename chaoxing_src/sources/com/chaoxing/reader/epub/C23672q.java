package com.chaoxing.reader.epub;

import android.graphics.Bitmap;
import androidx.annotation.MainThread;
import com.chaoxing.reader.epub.EpubPage;
import com.chaoxing.reader.epub.nativeapi.Catalog;
import com.chaoxing.reader.epub.nativeapi.EpubInfo;
import com.chaoxing.reader.util.C23893r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.epub.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23672q {

    /* renamed from: a */
    public EpubInfo f88137a;

    /* renamed from: b */
    public int f88138b;

    /* renamed from: c */
    public ArrayList<C23682t0> f88139c = new ArrayList<>();

    /* renamed from: d */
    public ArrayList<Catalog> f88140d = new ArrayList<>();

    /* renamed from: e */
    public ArrayList<C23650k> f88141e = new ArrayList<>();

    /* renamed from: a */
    public void m95590a() {
        Iterator<C23682t0> it = this.f88139c.iterator();
        while (it.hasNext()) {
            C23682t0 next = it.next();
            Iterator<EpubPage> it2 = next.m95609c().iterator();
            while (it2.hasNext()) {
                EpubPage next2 = it2.next();
                next2.m95191k(null);
                Bitmap bitmapM95181a = next2.m95181a();
                next2.m95189i(null);
                if (bitmapM95181a != null && !bitmapM95181a.isRecycled()) {
                    bitmapM95181a.recycle();
                }
            }
            next.m95609c().clear();
            EpubPage epubPage = new EpubPage();
            epubPage.m95190j(next);
            epubPage.m95193m(EpubPage.PageType.FILE);
            next.m95609c().add(epubPage);
        }
        this.f88140d.clear();
    }

    /* renamed from: b */
    public Catalog m95591b(Catalog oldCatalog) {
        Iterator<Catalog> it = this.f88140d.iterator();
        while (it.hasNext()) {
            Catalog next = it.next();
            if (next.index == oldCatalog.index && next.level == oldCatalog.level) {
                return next;
            }
        }
        return null;
    }

    /* renamed from: c */
    public final EpubPage m95592c(int fileId, int pageNumber) {
        if (fileId < 0 || fileId >= m95597h().size()) {
            return null;
        }
        C23682t0 c23682t0 = m95597h().get(fileId);
        int i11 = pageNumber - 1;
        if (i11 < 0 || i11 >= c23682t0.m95609c().size()) {
            return null;
        }
        return c23682t0.m95609c().get(i11);
    }

    /* renamed from: d */
    public ArrayList<Catalog> m95593d() {
        return this.f88140d;
    }

    /* renamed from: e */
    public ArrayList<C23650k> m95594e() {
        if (this.f88141e == null) {
            this.f88141e = new ArrayList<>();
        }
        return this.f88141e;
    }

    /* renamed from: f */
    public EpubInfo m95595f() {
        return this.f88137a;
    }

    /* renamed from: g */
    public int m95596g() {
        return this.f88138b;
    }

    /* renamed from: h */
    public ArrayList<C23682t0> m95597h() {
        return this.f88139c;
    }

    /* renamed from: i */
    public void m95598i(Catalog newCatalog) {
        Iterator<Catalog> it = this.f88140d.iterator();
        while (it.hasNext()) {
            Catalog next = it.next();
            int i11 = next.index;
            int i12 = newCatalog.index;
            if (i11 == i12 && next.level == i12) {
                if (next.bookmark == null) {
                    next.bookmark = newCatalog.bookmark;
                    return;
                }
                return;
            }
        }
    }

    /* renamed from: j */
    public void m95599j(ArrayList<Catalog> catalogList) {
        this.f88140d = catalogList;
    }

    /* renamed from: k */
    public void m95600k(ArrayList<C23650k> dashList) {
        this.f88141e = dashList;
    }

    /* renamed from: l */
    public void m95601l(EpubInfo epubInfo) {
        this.f88137a = epubInfo;
    }

    /* renamed from: m */
    public void m95602m(int fileCount) {
        this.f88138b = fileCount;
    }

    /* renamed from: n */
    public void m95603n(ArrayList<C23682t0> fileList) {
        this.f88139c = fileList;
    }

    @MainThread
    /* renamed from: p */
    public void m95605p(int fileId, int pageCount) {
        C23682t0 c23682t0 = this.f88139c.get(fileId);
        c23682t0.m95611e(pageCount);
        ArrayList<EpubPage> arrayListM95609c = c23682t0.m95609c();
        if (arrayListM95609c == null) {
            arrayListM95609c = new ArrayList<>();
        }
        Iterator<EpubPage> it = arrayListM95609c.iterator();
        while (it.hasNext()) {
            EpubPage next = it.next();
            Bitmap bitmapM95181a = next.m95181a();
            next.m95189i(null);
            if (bitmapM95181a != null && !bitmapM95181a.isRecycled()) {
                bitmapM95181a.recycle();
            }
        }
        arrayListM95609c.clear();
        int i11 = 0;
        while (i11 < pageCount) {
            EpubPage epubPage = new EpubPage();
            epubPage.m95190j(c23682t0);
            i11++;
            epubPage.m95192l(i11);
            epubPage.m95193m(EpubPage.PageType.PAGE);
            arrayListM95609c.add(epubPage);
        }
        c23682t0.m95612f(arrayListM95609c);
    }

    @MainThread
    /* renamed from: o */
    public void m95604o(List<C23682t0> newFileList) {
        if (C23893r.m97227e(newFileList)) {
            return;
        }
        Iterator<C23682t0> it = newFileList.iterator();
        while (it.hasNext()) {
            for (EpubPage epubPage : it.next().m95609c()) {
                EpubPage epubPageM95592c = m95592c(epubPage.m95182b().m95607a(), epubPage.m95184d());
                if (epubPageM95592c != null) {
                    epubPage.m95189i(epubPageM95592c.m95181a());
                    epubPage.m95191k(epubPageM95592c.m95183c());
                    epubPageM95592c.m95189i(null);
                }
            }
        }
        Iterator<C23682t0> it2 = m95597h().iterator();
        while (it2.hasNext()) {
            for (EpubPage epubPage2 : it2.next().m95609c()) {
                Bitmap bitmapM95181a = epubPage2.m95181a();
                epubPage2.m95189i(null);
                if (bitmapM95181a != null && !bitmapM95181a.isRecycled()) {
                    bitmapM95181a.recycle();
                }
            }
        }
        m95602m(newFileList.size());
        m95597h().clear();
        m95597h().addAll(newFileList);
        newFileList.clear();
    }
}
