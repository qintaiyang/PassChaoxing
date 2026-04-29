package com.chaoxing.reader.epub;

import com.chaoxing.reader.epub.EpubPage;
import com.chaoxing.reader.epub.nativeapi.Bookmark;
import com.chaoxing.reader.epub.nativeapi.Catalog;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.epub.v1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23689v1 {

    /* renamed from: a */
    public final EpubViewModel f88187a;

    /* renamed from: b */
    public Bookmark f88188b;

    /* renamed from: b */
    public Object[] m95648b(EpubPagerAdapter pagerAdapter) {
        Bookmark bookmarkM95572i;
        EpubPage epubPageM95812b;
        int size;
        boolean z11;
        try {
            ArrayList arrayList = new ArrayList();
            C23669p c23669pM95276u = this.f88187a.m95276u();
            C23672q c23672qM95571h = c23669pM95276u.m95571h();
            Bookmark bookmark = this.f88188b;
            if (bookmark == null || bookmark.pageNumber <= 0 || c23672qM95571h.m95597h().get(this.f88188b.fileId).m95609c().get(0).m95185e() != EpubPage.PageType.PAGE || this.f88188b.pageNumber > c23672qM95571h.m95597h().get(this.f88188b.fileId).m95609c().size()) {
                bookmarkM95572i = null;
            } else {
                bookmarkM95572i = this.f88188b;
                m95649c();
            }
            if (bookmarkM95572i == null) {
                bookmarkM95572i = c23669pM95276u.m95572i();
            }
            int i11 = 0;
            while (true) {
                if (i11 >= pagerAdapter.getItemCount()) {
                    i11 = -1;
                    epubPageM95812b = null;
                    break;
                }
                epubPageM95812b = pagerAdapter.m95201p(i11).m95812b();
                if (epubPageM95812b != null && epubPageM95812b.m95182b().m95607a() == bookmarkM95572i.fileId && epubPageM95812b.m95185e() == EpubPage.PageType.PAGE && epubPageM95812b.m95184d() == bookmarkM95572i.pageNumber) {
                    break;
                }
                i11++;
            }
            if (!c23672qM95571h.m95597h().isEmpty()) {
                if (epubPageM95812b == null) {
                    epubPageM95812b = c23669pM95276u.m95571h().m95597h().get(bookmarkM95572i.fileId).m95609c().get(bookmarkM95572i.pageNumber - 1);
                } else {
                    ArrayList<EpubPage> arrayListM95609c = c23672qM95571h.m95597h().get(epubPageM95812b.m95182b().m95607a()).m95609c();
                    EpubPage.PageType pageTypeM95185e = epubPageM95812b.m95185e();
                    EpubPage.PageType pageType = EpubPage.PageType.FILE;
                    if (pageTypeM95185e == pageType) {
                        int i12 = i11 + 1;
                        EpubPage epubPageM95812b2 = i12 < pagerAdapter.getItemCount() ? pagerAdapter.m95201p(i12).m95812b() : null;
                        epubPageM95812b = (epubPageM95812b2 == null || epubPageM95812b2.m95185e() != EpubPage.PageType.PAGE) ? arrayListM95609c.get(0) : arrayListM95609c.get(arrayListM95609c.size() - 1);
                    } else if (arrayListM95609c.get(0).m95185e() == pageType) {
                        epubPageM95812b = arrayListM95609c.get(0);
                    } else {
                        Iterator<EpubPage> it = arrayListM95609c.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z11 = false;
                                break;
                            }
                            EpubPage next = it.next();
                            if (next.m95184d() == epubPageM95812b.m95184d()) {
                                epubPageM95812b = next;
                                z11 = true;
                                break;
                            }
                        }
                        if (!z11) {
                            epubPageM95812b = arrayListM95609c.get(0);
                        }
                    }
                }
            }
            if (epubPageM95812b != null) {
                ArrayList arrayList2 = new ArrayList();
                if (epubPageM95812b.m95185e() == EpubPage.PageType.FILE) {
                    EpubPage epubPage = epubPageM95812b;
                    while (epubPage != null && epubPage.m95185e() != EpubPage.PageType.FILE) {
                        arrayList2.clear();
                        if (epubPage.m95182b().m95607a() - 1 >= 0) {
                            ArrayList<EpubPage> arrayListM95609c2 = c23672qM95571h.m95597h().get(epubPage.m95182b().m95607a() - 1).m95609c();
                            Iterator<EpubPage> it2 = arrayListM95609c2.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add(C23717z1.m95809e(it2.next()));
                            }
                            arrayList.addAll(0, arrayList2);
                            epubPage = arrayListM95609c2.get(arrayListM95609c2.size() - 1);
                        } else {
                            epubPage = null;
                        }
                    }
                } else {
                    EpubPage epubPage2 = epubPageM95812b;
                    do {
                        if (epubPage2.m95182b().m95607a() - 1 >= 0) {
                            arrayList2.clear();
                            ArrayList<EpubPage> arrayListM95609c3 = c23672qM95571h.m95597h().get(epubPage2.m95182b().m95607a() - 1).m95609c();
                            Iterator<EpubPage> it3 = arrayListM95609c3.iterator();
                            while (it3.hasNext()) {
                                arrayList2.add(C23717z1.m95809e(it3.next()));
                            }
                            arrayList.addAll(0, arrayList2);
                            epubPage2 = arrayListM95609c3.get(arrayListM95609c3.size() - 1);
                        } else {
                            epubPage2 = null;
                        }
                        if (epubPage2 == null || arrayList.isEmpty()) {
                            break;
                        }
                    } while (((EpubPage) ((C23717z1) arrayList.get(0)).m95812b()).m95185e() != EpubPage.PageType.FILE);
                }
                Iterator<EpubPage> it4 = epubPageM95812b.m95182b().m95609c().iterator();
                while (it4.hasNext()) {
                    arrayList.add(C23717z1.m95809e(it4.next()));
                }
                if (arrayList.size() <= 1) {
                    size = 0;
                } else {
                    size = (epubPageM95812b.m95185e() == EpubPage.PageType.FILE ? arrayList.size() : arrayList.size() - (epubPageM95812b.m95182b().m95608b() - epubPageM95812b.m95184d())) - 1;
                }
                if (epubPageM95812b.m95185e() == EpubPage.PageType.FILE) {
                    while (epubPageM95812b != null && epubPageM95812b.m95185e() != EpubPage.PageType.FILE) {
                        if (epubPageM95812b.m95182b().m95607a() + 1 < c23672qM95571h.m95597h().size()) {
                            ArrayList<EpubPage> arrayListM95609c4 = c23672qM95571h.m95597h().get(epubPageM95812b.m95182b().m95607a() + 1).m95609c();
                            Iterator<EpubPage> it5 = arrayListM95609c4.iterator();
                            while (it5.hasNext()) {
                                arrayList.add(C23717z1.m95809e(it5.next()));
                            }
                            epubPageM95812b = arrayListM95609c4.get(arrayListM95609c4.size() - 1);
                        } else {
                            epubPageM95812b = null;
                        }
                    }
                } else {
                    do {
                        if (epubPageM95812b.m95182b().m95607a() + 1 < c23672qM95571h.m95597h().size()) {
                            ArrayList<EpubPage> arrayListM95609c5 = c23672qM95571h.m95597h().get(epubPageM95812b.m95182b().m95607a() + 1).m95609c();
                            Iterator<EpubPage> it6 = arrayListM95609c5.iterator();
                            while (it6.hasNext()) {
                                arrayList.add(C23717z1.m95809e(it6.next()));
                            }
                            epubPageM95812b = arrayListM95609c5.get(arrayListM95609c5.size() - 1);
                        } else {
                            epubPageM95812b = null;
                        }
                        if (epubPageM95812b == null || arrayList.isEmpty()) {
                            break;
                        }
                    } while (((EpubPage) ((C23717z1) arrayList.get(arrayList.size() - 1)).m95812b()).m95185e() != EpubPage.PageType.FILE);
                }
            } else {
                size = 0;
            }
            return new Object[]{arrayList, Integer.valueOf(size)};
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: c */
    public final void m95649c() {
        this.f88188b = null;
    }

    /* renamed from: a */
    public Object[] m95647a() {
        Bookmark bookmarkM95572i;
        ArrayList arrayList = new ArrayList();
        C23669p c23669pM95276u = this.f88187a.m95276u();
        C23672q c23672qM95571h = c23669pM95276u.m95571h();
        Bookmark bookmark = this.f88188b;
        EpubPage epubPage = null;
        if (bookmark == null || bookmark.pageNumber <= 0 || c23672qM95571h.m95597h().get(this.f88188b.fileId).m95609c().get(0).m95185e() != EpubPage.PageType.PAGE || this.f88188b.pageNumber > c23672qM95571h.m95597h().get(this.f88188b.fileId).m95609c().size()) {
            bookmarkM95572i = null;
        } else {
            bookmarkM95572i = this.f88188b;
            m95649c();
        }
        if (bookmarkM95572i == null) {
            bookmarkM95572i = c23669pM95276u.m95572i();
        }
        ArrayList<EpubPage> arrayListM95609c = c23672qM95571h.m95597h().get(bookmarkM95572i.fileId).m95609c();
        int size = arrayListM95609c.size();
        int i11 = bookmarkM95572i.pageNumber;
        if (size > i11 - 1) {
            epubPage = arrayListM95609c.get(i11 - 1);
        } else if (!arrayListM95609c.isEmpty()) {
            epubPage = arrayListM95609c.get(arrayListM95609c.size() - 1);
        }
        Iterator<C23682t0> it = c23672qM95571h.m95597h().iterator();
        int i12 = 0;
        boolean z11 = false;
        while (it.hasNext()) {
            C23682t0 next = it.next();
            Iterator<EpubPage> it2 = next.m95609c().iterator();
            while (it2.hasNext()) {
                EpubPage next2 = it2.next();
                arrayList.add(C23717z1.m95809e(next2));
                if (!z11) {
                    if (epubPage != null && next.m95607a() == epubPage.m95182b().m95607a() && next2.m95184d() == epubPage.m95184d()) {
                        z11 = true;
                    } else if (!z11) {
                        i12++;
                    }
                }
            }
        }
        return new Object[]{arrayList, Integer.valueOf(i12)};
    }

    /* renamed from: d */
    public void m95650d(Bookmark bookmark, Catalog catalog) {
        this.f88188b = bookmark;
    }

    public C23689v1(EpubViewModel model) {
        this.f88187a = model;
    }
}
