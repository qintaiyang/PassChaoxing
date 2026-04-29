package com.chaoxing.reader.epub;

import android.app.Application;
import android.graphics.Rect;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import com.chaoxing.reader.C23522d;
import com.chaoxing.reader.CReader;
import com.chaoxing.reader.epub.EpubPage;
import com.chaoxing.reader.epub.nativeapi.Bookmark;
import com.chaoxing.reader.epub.nativeapi.Catalog;
import com.chaoxing.reader.epub.nativeapi.EpubDocument;
import com.chaoxing.reader.epub.nativeapi.EpubInfo;
import com.chaoxing.reader.util.C23886k;
import com.chaoxing.reader.util.C23893r;
import com.chaoxing.reader.util.FontUtil;
import com.chaoxing.router.reader.bean.BookFormat;
import com.chaoxing.router.reader.bean.CBook;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.epub.v0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23688v0 extends C23609a {

    /* renamed from: c */
    public static final String f88177c = "EPUB_READER";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.v0$a */
    public class a extends AbstractC23652k1<Object[], Boolean> {
        @Override // com.chaoxing.reader.epub.AbstractC23652k1
        @NonNull
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public C23717z1<Boolean> mo94836d(Object[] args) {
            Application application = (Application) args[0];
            boolean zRenameTo = true;
            C23669p c23669p = (C23669p) args[1];
            try {
                CBook cBookM95567d = c23669p.m95567d();
                File file = new File(cBookM95567d.getPath());
                if (!file.exists() || !file.isFile()) {
                    return C23717z1.m95808a("图书不存在", Boolean.FALSE);
                }
                c23669p.m95567d().setId(C23886k.m97104d(file, 4194304));
                if (!cBookM95567d.getFormat().isPdzx()) {
                    return C23717z1.m95811k(Boolean.TRUE);
                }
                File fileM94844e = C23522d.m94844e(application);
                if (!fileM94844e.exists()) {
                    fileM94844e.mkdirs();
                }
                File file2 = new File(fileM94844e, cBookM95567d.getId() + BookFormat.FORMAT_EPUB);
                if (!file2.exists()) {
                    File file3 = new File(fileM94844e, cBookM95567d.getId() + ".tmp");
                    if (file3.exists()) {
                        file3.delete();
                    }
                    boolean zUnzipPdzx = CReader.get().getCallback().unzipPdzx(application, file, file3);
                    zRenameTo = zUnzipPdzx ? file3.renameTo(file2) : zUnzipPdzx;
                }
                if (!zRenameTo) {
                    return C23717z1.m95808a("图书打开失败", Boolean.FALSE);
                }
                cBookM95567d.setUnzipPath(file2.getAbsolutePath());
                return C23717z1.m95811k(Boolean.TRUE);
            } catch (Throwable th2) {
                th2.printStackTrace();
                return C23717z1.m95808a(th2.getMessage(), Boolean.FALSE);
            }
        }

        public a() {
        }

        @Override // com.chaoxing.reader.epub.AbstractC23652k1
        /* renamed from: f */
        public void mo95504f() {
            C23688v0.this.m95341e(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.v0$b */
    public class b extends AbstractC23652k1<Object[], Object[]> {
        @Override // com.chaoxing.reader.epub.AbstractC23652k1
        @NonNull
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public C23717z1<Object[]> mo94836d(Object[] params) {
            EpubInfo epubInfoNativeOpenDocument;
            String str;
            Bookmark bookmarkCopy;
            Application application = (Application) params[0];
            C23669p c23669p = (C23669p) params[1];
            try {
                CBook cBookM95567d = c23669p.m95567d();
                C23672q c23672q = new C23672q();
                File fileM94842c = C23522d.m94842c(application, cBookM95567d.getId());
                if (!fileM94842c.exists()) {
                    fileM94842c.mkdirs();
                }
                EpubDocument.get().nativeSetCacheDir(fileM94842c.getAbsolutePath());
                C23612a2 c23612a2M95578o = c23669p.m95578o();
                String strM96840e = FontUtil.m96840e(application, c23612a2M95578o.m95355h());
                String strM96840e2 = FontUtil.m96840e(application, c23612a2M95578o.m95354g());
                if (C23893r.m97225c(strM96840e) || !new File(strM96840e).exists()) {
                    strM96840e = FontUtil.m96839d(application, FontUtil.Language.ZH);
                }
                if (C23893r.m97225c(strM96840e2) || !new File(strM96840e2).exists()) {
                    strM96840e2 = FontUtil.m96839d(application, FontUtil.Language.EN);
                }
                if (strM96840e2 == null) {
                    strM96840e2 = strM96840e;
                }
                String str2 = "字体设置失败";
                if (strM96840e != null && EpubDocument.get().nativeSetFontResource(new String[]{strM96840e, strM96840e2}) == 0) {
                    Rect rectM95351d = c23612a2M95578o.m95351d();
                    if (EpubDocument.get().nativeLayout(c23612a2M95578o.m95361o(), c23612a2M95578o.m95357k(), rectM95351d.left, rectM95351d.top, rectM95351d.right, rectM95351d.bottom, c23612a2M95578o.m95353f()) != 0) {
                        str2 = "页面绘制区域设置失败";
                    } else {
                        int iNativeSetBackgroundColor = EpubDocument.get().nativeSetBackgroundColor(c23612a2M95578o.m95350b());
                        if (c23612a2M95578o.m95356i() != 0) {
                            EpubDocument.get().nativeSetForegroundColor(c23612a2M95578o.m95356i());
                        }
                        if (iNativeSetBackgroundColor != 0) {
                            str2 = "背景颜色设置失败";
                        } else if (EpubDocument.get().nativeSetTextLevel(c23612a2M95578o.m95360n()) != 0) {
                            str2 = "字体级别设置失败";
                        } else {
                            epubInfoNativeOpenDocument = cBookM95567d.getFormat().isPdzx() ? EpubDocument.get().nativeOpenDocument(cBookM95567d.getUnzipPath()) : EpubDocument.get().nativeOpenDocument(cBookM95567d.getPath());
                            str = null;
                        }
                    }
                    str = str2;
                    epubInfoNativeOpenDocument = null;
                } else {
                    str = str2;
                    epubInfoNativeOpenDocument = null;
                }
                if (epubInfoNativeOpenDocument != null) {
                    c23672q.m95601l(epubInfoNativeOpenDocument);
                    int iNativeGetFileCount = EpubDocument.get().nativeGetFileCount();
                    c23672q.m95602m(iNativeGetFileCount);
                    if (c23672q.m95596g() <= 0) {
                        str = "获取图书内容失败";
                        bookmarkCopy = null;
                    } else {
                        ArrayList<C23682t0> arrayList = new ArrayList<>();
                        for (int i11 = 0; i11 < iNativeGetFileCount; i11++) {
                            C23682t0 c23682t0 = new C23682t0();
                            c23682t0.m95610d(i11);
                            ArrayList<EpubPage> arrayList2 = new ArrayList<>();
                            EpubPage epubPage = new EpubPage();
                            epubPage.m95190j(c23682t0);
                            epubPage.m95193m(EpubPage.PageType.FILE);
                            arrayList2.add(epubPage);
                            c23682t0.m95612f(arrayList2);
                            arrayList.add(c23682t0);
                        }
                        c23672q.m95603n(arrayList);
                        Bookmark bookmarkM95572i = c23669p.m95572i();
                        if (bookmarkM95572i == null) {
                            bookmarkM95572i = new Bookmark();
                        }
                        int i12 = bookmarkM95572i.fileId;
                        if (i12 < 0 || i12 >= arrayList.size()) {
                            bookmarkM95572i.reset();
                        }
                        int iNativeGetPageCountByFile = EpubDocument.get().nativeGetPageCountByFile(bookmarkM95572i.fileId);
                        if (iNativeGetPageCountByFile <= 0) {
                            iNativeGetPageCountByFile = 1;
                        }
                        C23682t0 c23682t02 = c23672q.m95597h().get(bookmarkM95572i.fileId);
                        c23682t02.m95609c().clear();
                        c23682t02.m95611e(iNativeGetPageCountByFile);
                        int i13 = 0;
                        while (i13 < iNativeGetPageCountByFile) {
                            EpubPage epubPage2 = new EpubPage();
                            epubPage2.m95190j(c23682t02);
                            epubPage2.m95193m(EpubPage.PageType.PAGE);
                            i13++;
                            epubPage2.m95192l(i13);
                            c23682t02.m95609c().add(epubPage2);
                        }
                        int iNativeGetPageNumberByBookmark = EpubDocument.get().nativeGetPageNumberByBookmark(bookmarkM95572i);
                        if (iNativeGetPageNumberByBookmark <= 0) {
                            iNativeGetPageNumberByBookmark = 1;
                        }
                        bookmarkCopy = bookmarkM95572i.copy();
                        bookmarkCopy.pageNumber = iNativeGetPageNumberByBookmark;
                    }
                } else {
                    bookmarkCopy = null;
                }
                if (bookmarkCopy == null) {
                    return C23717z1.m95808a(str, null);
                }
                Catalog[] catalogArrNativeGetCatalog = EpubDocument.get().nativeGetCatalog();
                ArrayList<Catalog> arrayList3 = new ArrayList<>();
                if (catalogArrNativeGetCatalog != null) {
                    Collections.addAll(arrayList3, catalogArrNativeGetCatalog);
                }
                c23672q.m95599j(arrayList3);
                return C23717z1.m95811k(new Object[]{c23672q, bookmarkCopy});
            } catch (Throwable th2) {
                th2.printStackTrace();
                return C23717z1.m95808a(th2.getMessage(), null);
            }
        }

        public b() {
        }

        @Override // com.chaoxing.reader.epub.AbstractC23652k1
        /* renamed from: f */
        public void mo95504f() {
            C23688v0.this.m95341e(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.v0$c */
    public class c extends AbstractC23652k1<C23682t0, C23682t0> {
        public c() {
        }

        @Override // com.chaoxing.reader.epub.AbstractC23652k1
        /* renamed from: f */
        public void mo95504f() {
            C23688v0.this.m95341e(this);
        }

        @Override // com.chaoxing.reader.epub.AbstractC23652k1
        @NonNull
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public C23717z1<C23682t0> mo94836d(C23682t0 file) {
            try {
                int iNativeGetPageCountByFile = EpubDocument.get().nativeGetPageCountByFile(file.m95607a());
                if (iNativeGetPageCountByFile > 0) {
                    file.m95611e(iNativeGetPageCountByFile);
                    ArrayList<EpubPage> arrayList = new ArrayList<>();
                    int i11 = 0;
                    while (i11 < iNativeGetPageCountByFile) {
                        EpubPage epubPage = new EpubPage();
                        epubPage.m95190j(file);
                        i11++;
                        epubPage.m95192l(i11);
                        epubPage.m95193m(EpubPage.PageType.PAGE);
                        arrayList.add(epubPage);
                    }
                    file.m95612f(arrayList);
                    return C23717z1.m95811k(file);
                }
                file.m95611e(1);
                ArrayList<EpubPage> arrayList2 = new ArrayList<>();
                EpubPage epubPage2 = new EpubPage();
                epubPage2.m95194n(-1);
                epubPage2.m95190j(file);
                epubPage2.m95192l(1);
                epubPage2.m95193m(EpubPage.PageType.PAGE);
                arrayList2.add(epubPage2);
                file.m95612f(arrayList2);
                return C23717z1.m95811k(file);
            } catch (Throwable th2) {
                th2.printStackTrace();
                return C23717z1.m95808a(th2.getMessage(), file);
            }
        }

        @Override // com.chaoxing.reader.epub.AbstractC23652k1
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo95503e(C23682t0 file) {
            m95505g(C23717z1.m95810j(file));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.v0$d */
    public class d extends AbstractC23652k1<Catalog, Object[]> {
        @Override // com.chaoxing.reader.epub.AbstractC23652k1
        @NonNull
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public C23717z1<Object[]> mo94836d(Catalog catalog) {
            try {
                Bookmark bookmarkNativeGetBookmark = EpubDocument.get().nativeGetBookmark(catalog);
                return bookmarkNativeGetBookmark != null ? C23717z1.m95811k(new Object[]{catalog, bookmarkNativeGetBookmark}) : C23717z1.m95808a("获取书签失败", new Object[]{catalog, null});
            } catch (Throwable th2) {
                th2.printStackTrace();
                return C23717z1.m95808a(th2.getMessage(), new Object[]{catalog, null});
            }
        }

        public d() {
        }

        @Override // com.chaoxing.reader.epub.AbstractC23652k1
        /* renamed from: f */
        public void mo95504f() {
            C23688v0.this.m95341e(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.v0$e */
    public class e extends AbstractC23652k1<C23672q, C23672q> {
        public e() {
        }

        @Override // com.chaoxing.reader.epub.AbstractC23652k1
        /* renamed from: f */
        public void mo95504f() {
            C23688v0.this.m95341e(this);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x005b A[Catch: all -> 0x007b, TryCatch #1 {all -> 0x007b, blocks: (B:3:0x0003, B:5:0x0010, B:15:0x0054, B:17:0x005b, B:18:0x005f, B:20:0x0065, B:24:0x0097, B:23:0x007d, B:14:0x003f, B:25:0x00a1, B:27:0x00b3, B:29:0x00b6, B:31:0x00c2, B:33:0x00c6, B:35:0x00d0, B:37:0x00da, B:38:0x00e1, B:39:0x00e4), top: B:45:0x0003 }] */
        /* JADX WARN: Removed duplicated region for block: B:23:0x007d A[Catch: all -> 0x007b, TryCatch #1 {all -> 0x007b, blocks: (B:3:0x0003, B:5:0x0010, B:15:0x0054, B:17:0x005b, B:18:0x005f, B:20:0x0065, B:24:0x0097, B:23:0x007d, B:14:0x003f, B:25:0x00a1, B:27:0x00b3, B:29:0x00b6, B:31:0x00c2, B:33:0x00c6, B:35:0x00d0, B:37:0x00da, B:38:0x00e1, B:39:0x00e4), top: B:45:0x0003 }] */
        @Override // com.chaoxing.reader.epub.AbstractC23652k1
        @NonNull
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public C23717z1<C23672q> mo94836d(C23672q epub) {
            int i11;
            int iNativeGetPageNumberByBookmark;
            int iNativeGetPageCountByFile;
            try {
                int iM95596g = epub.m95596g();
                ArrayList<C23682t0> arrayList = new ArrayList<>();
                for (int i12 = 0; i12 < iM95596g; i12++) {
                    C23682t0 c23682t0 = new C23682t0();
                    c23682t0.m95610d(i12);
                    try {
                        iNativeGetPageCountByFile = EpubDocument.get().nativeGetPageCountByFile(i12);
                        try {
                            Log.i("EPUB_READER", String.format("load epub, file id : %d page count : %d", Integer.valueOf(i12), Integer.valueOf(iNativeGetPageCountByFile)));
                        } catch (Throwable th2) {
                            th = th2;
                            th.printStackTrace();
                            Log.e("EPUB_READER", String.format("load epub file id : %d load page count failed", Integer.valueOf(i12)));
                            ArrayList<EpubPage> arrayList2 = new ArrayList<>();
                            if (iNativeGetPageCountByFile <= 0) {
                            }
                            c23682t0.m95612f(arrayList2);
                            arrayList.add(c23682t0);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        iNativeGetPageCountByFile = 0;
                    }
                    ArrayList<EpubPage> arrayList22 = new ArrayList<>();
                    if (iNativeGetPageCountByFile <= 0) {
                        c23682t0.m95611e(iNativeGetPageCountByFile);
                        int i13 = 0;
                        while (i13 < c23682t0.m95608b()) {
                            EpubPage epubPage = new EpubPage();
                            epubPage.m95190j(c23682t0);
                            i13++;
                            epubPage.m95192l(i13);
                            epubPage.m95193m(EpubPage.PageType.PAGE);
                            arrayList22.add(epubPage);
                        }
                    } else {
                        c23682t0.m95611e(1);
                        EpubPage epubPage2 = new EpubPage();
                        epubPage2.m95194n(-1);
                        epubPage2.m95190j(c23682t0);
                        epubPage2.m95192l(1);
                        epubPage2.m95193m(EpubPage.PageType.PAGE);
                        arrayList22.add(epubPage2);
                    }
                    c23682t0.m95612f(arrayList22);
                    arrayList.add(c23682t0);
                }
                epub.m95603n(arrayList);
                ArrayList<Catalog> arrayList3 = new ArrayList<>();
                Catalog[] catalogArrNativeGetCatalog = EpubDocument.get().nativeGetCatalog();
                if (catalogArrNativeGetCatalog != null) {
                    for (Catalog catalog : catalogArrNativeGetCatalog) {
                        Bookmark bookmarkNativeGetBookmark = EpubDocument.get().nativeGetBookmark(catalog);
                        if (bookmarkNativeGetBookmark != null && (i11 = bookmarkNativeGetBookmark.fileId) >= 0 && i11 < epub.m95597h().size() && (iNativeGetPageNumberByBookmark = EpubDocument.get().nativeGetPageNumberByBookmark(bookmarkNativeGetBookmark)) > 0) {
                            bookmarkNativeGetBookmark.pageNumber = iNativeGetPageNumberByBookmark;
                            catalog.bookmark = bookmarkNativeGetBookmark;
                            arrayList3.add(catalog);
                        }
                    }
                }
                epub.m95599j(arrayList3);
                return C23717z1.m95811k(epub);
            } catch (Throwable th4) {
                th4.printStackTrace();
                return C23717z1.m95808a(th4.getMessage(), null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.v0$f */
    public class f extends AbstractC23652k1<C23672q, C23672q> {
        public f() {
        }

        @Override // com.chaoxing.reader.epub.AbstractC23652k1
        /* renamed from: f */
        public void mo95504f() {
            C23688v0.this.m95341e(this);
        }

        @Override // com.chaoxing.reader.epub.AbstractC23652k1
        @NonNull
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public C23717z1<C23672q> mo94836d(C23672q epub) {
            try {
                Catalog[] catalogArrNativeGetCatalog = EpubDocument.get().nativeGetCatalog();
                if (catalogArrNativeGetCatalog != null) {
                    ArrayList<Catalog> arrayList = new ArrayList<>();
                    Collections.addAll(arrayList, catalogArrNativeGetCatalog);
                    epub.m95599j(arrayList);
                    return C23717z1.m95811k(epub);
                }
                return C23717z1.m95808a("目录加载失败", epub);
            } catch (Throwable th2) {
                th2.printStackTrace();
                return C23717z1.m95808a(th2.getMessage(), epub);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.v0$g */
    public class g extends AbstractC23652k1<Bookmark, Object[]> {
        @Override // com.chaoxing.reader.epub.AbstractC23652k1
        @NonNull
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public C23717z1<Object[]> mo94836d(Bookmark bookmark) {
            try {
                int iNativeGetPageNumberByBookmark = EpubDocument.get().nativeGetPageNumberByBookmark(bookmark);
                return iNativeGetPageNumberByBookmark > 0 ? C23717z1.m95811k(new Object[]{bookmark, Integer.valueOf(iNativeGetPageNumberByBookmark)}) : C23717z1.m95808a("获取页码失败", new Object[]{bookmark, Integer.valueOf(iNativeGetPageNumberByBookmark)});
            } catch (Throwable th2) {
                th2.printStackTrace();
                return C23717z1.m95808a(th2.getMessage(), new Object[]{bookmark, 0});
            }
        }

        public g() {
        }

        @Override // com.chaoxing.reader.epub.AbstractC23652k1
        /* renamed from: f */
        public void mo95504f() {
            C23688v0.this.m95341e(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.v0$h */
    public class h extends AbstractC23652k1<List<Bookmark>, Map<Bookmark, Integer>> {
        public h() {
        }

        @Override // com.chaoxing.reader.epub.AbstractC23652k1
        /* renamed from: f */
        public void mo95504f() {
            C23688v0.this.m95341e(this);
        }

        @Override // com.chaoxing.reader.epub.AbstractC23652k1
        @NonNull
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public C23717z1<Map<Bookmark, Integer>> mo94836d(List<Bookmark> bookmarkList) {
            HashMap map = new HashMap();
            Iterator<Bookmark> it = bookmarkList.iterator();
            while (it.hasNext()) {
                map.put(it.next(), 0);
            }
            try {
                for (Bookmark bookmark : bookmarkList) {
                    map.put(bookmark, Integer.valueOf(EpubDocument.get().nativeGetPageNumberByBookmark(bookmark)));
                }
                return null;
            } catch (Throwable th2) {
                th2.printStackTrace();
                return C23717z1.m95808a(th2.getMessage(), map);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.v0$i */
    public class i extends AbstractC23652k1<Object[], Object[]> {
        public i() {
        }

        @Override // com.chaoxing.reader.epub.AbstractC23652k1
        /* renamed from: f */
        public void mo95504f() {
            C23688v0.this.m95341e(this);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:62:0x0129  */
        /* JADX WARN: Removed duplicated region for block: B:90:0x0230  */
        @Override // com.chaoxing.reader.epub.AbstractC23652k1
        @NonNull
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public C23717z1<Object[]> mo94836d(Object[] objArr) {
            boolean z11;
            String strM96839d;
            String strM96839d2;
            Bookmark bookmarkCopy;
            Bookmark bookmarkM95572i;
            Log.i("EPUB_READER", "update settings");
            Application application = (Application) objArr[0];
            C23669p c23669p = (C23669p) objArr[1];
            C23612a2 c23612a2 = (C23612a2) objArr[2];
            C23612a2 c23612a22 = (C23612a2) objArr[3];
            if (c23612a2.m95350b() != c23612a22.m95350b()) {
                EpubDocument.get().nativeSetBackgroundColor(c23612a22.m95350b());
            }
            if (c23612a2.m95356i() != c23612a22.m95356i()) {
                EpubDocument.get().nativeSetForegroundColor(c23612a22.m95356i());
            }
            if (c23612a2.m95360n() != c23612a22.m95360n()) {
                EpubDocument.get().nativeSetTextLevel(c23612a22.m95360n());
                z11 = true;
            } else {
                z11 = false;
            }
            String str = null;
            if (!C23893r.m97223a(c23612a2.m95355h(), c23612a22.m95355h()) || !C23893r.m97223a(c23612a2.m95354g(), c23612a22.m95354g())) {
                try {
                    strM96839d = FontUtil.m96840e(application, c23612a22.m95355h());
                    try {
                        strM96839d2 = FontUtil.m96840e(application, c23612a22.m95354g());
                        try {
                            if (C23893r.m97225c(strM96839d) || !new File(strM96839d).exists()) {
                                strM96839d = FontUtil.m96839d(application, FontUtil.Language.ZH);
                            }
                            if (C23893r.m97225c(strM96839d2) || !new File(strM96839d2).exists()) {
                                strM96839d2 = FontUtil.m96839d(application, FontUtil.Language.EN);
                            }
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        try {
                            th.printStackTrace();
                            try {
                                if (C23893r.m97225c(strM96839d) || !new File(strM96839d).exists()) {
                                    strM96839d = FontUtil.m96839d(application, FontUtil.Language.ZH);
                                }
                            } catch (Throwable th4) {
                                th4.printStackTrace();
                            }
                            strM96839d2 = (C23893r.m97225c(null) || !new File((String) null).exists()) ? FontUtil.m96839d(application, FontUtil.Language.EN) : null;
                            if (strM96839d != null) {
                                EpubDocument.get().nativeSetFontResource(new String[]{strM96839d, strM96839d2});
                            }
                            z11 = true;
                            if (c23612a2.m95361o() == c23612a22.m95361o()) {
                                Rect rectM95351d = c23612a22.m95351d();
                                EpubDocument.get().nativeLayout(c23612a22.m95361o(), c23612a22.m95357k(), rectM95351d.left, rectM95351d.top, rectM95351d.right, rectM95351d.bottom, c23612a22.m95353f());
                                z11 = true;
                            }
                            if (z11) {
                                bookmarkCopy = null;
                            }
                            return C23717z1.m95811k(new Object[]{c23612a2, c23612a22, str, bookmarkCopy});
                        } finally {
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    strM96839d = null;
                }
                if (strM96839d != null && strM96839d2 != null) {
                    EpubDocument.get().nativeSetFontResource(new String[]{strM96839d, strM96839d2});
                }
                z11 = true;
            }
            if (c23612a2.m95361o() == c23612a22.m95361o() || c23612a2.m95357k() != c23612a22.m95357k()) {
                Rect rectM95351d2 = c23612a22.m95351d();
                EpubDocument.get().nativeLayout(c23612a22.m95361o(), c23612a22.m95357k(), rectM95351d2.left, rectM95351d2.top, rectM95351d2.right, rectM95351d2.bottom, c23612a22.m95353f());
                z11 = true;
            }
            if (z11 || (bookmarkM95572i = c23669p.m95572i()) == null) {
                bookmarkCopy = null;
            } else {
                ArrayList<C23682t0> arrayListM95597h = c23669p.m95571h() != null ? c23669p.m95571h().m95597h() : null;
                if (bookmarkM95572i.fileId < 0 || (arrayListM95597h != null && arrayListM95597h.size() > 0 && bookmarkM95572i.fileId >= arrayListM95597h.size())) {
                    bookmarkM95572i.reset();
                }
                C23682t0 c23682t0 = new C23682t0();
                c23682t0.m95610d(bookmarkM95572i.fileId);
                int iNativeGetPageCountByFile = EpubDocument.get().nativeGetPageCountByFile(bookmarkM95572i.fileId);
                Log.i("EPUB_READER", "updateSettings new page count : " + iNativeGetPageCountByFile);
                ArrayList arrayList = new ArrayList();
                if (iNativeGetPageCountByFile > 0) {
                    int i11 = 0;
                    while (i11 < iNativeGetPageCountByFile) {
                        EpubPage epubPage = new EpubPage();
                        epubPage.m95190j(c23682t0);
                        epubPage.m95193m(EpubPage.PageType.PAGE);
                        i11++;
                        epubPage.m95192l(i11);
                        arrayList.add(epubPage);
                    }
                } else {
                    EpubPage epubPage2 = new EpubPage();
                    epubPage2.m95194n(-1);
                    epubPage2.m95190j(c23682t0);
                    epubPage2.m95193m(EpubPage.PageType.PAGE);
                    epubPage2.m95192l(1);
                    arrayList.add(epubPage2);
                    iNativeGetPageCountByFile = 1;
                }
                c23682t0.m95612f(arrayList);
                c23682t0.m95611e(iNativeGetPageCountByFile);
                int iNativeGetPageNumberByBookmark = EpubDocument.get().nativeGetPageNumberByBookmark(bookmarkM95572i);
                Log.i("EPUB_READER", "updateSettings new page number : " + iNativeGetPageNumberByBookmark);
                if (iNativeGetPageNumberByBookmark < 1) {
                    iNativeGetPageNumberByBookmark = 1;
                }
                if (iNativeGetPageNumberByBookmark > arrayList.size()) {
                    iNativeGetPageNumberByBookmark = arrayList.size();
                }
                bookmarkCopy = bookmarkM95572i.copy();
                bookmarkCopy.pageNumber = iNativeGetPageNumberByBookmark;
                Log.i("EPUB_READER", String.format("updateSettings new last page : %d/%d", Integer.valueOf(bookmarkCopy.fileId), Integer.valueOf(bookmarkCopy.pageNumber)));
                str = c23682t0;
            }
            return C23717z1.m95811k(new Object[]{c23612a2, c23612a22, str, bookmarkCopy});
        }
    }

    /* renamed from: g */
    public LiveData<C23717z1<Boolean>> m95628g(Application application, C23669p documentBinding) {
        a aVar = new a();
        m95337a(aVar);
        return aVar.m95501b(new Object[]{application, documentBinding});
    }

    /* renamed from: h */
    public LiveData<C23717z1<Object[]>> m95629h(Catalog catalog) {
        d dVar = new d();
        m95337a(dVar);
        return dVar.m95501b(catalog);
    }

    /* renamed from: i */
    public LiveData<C23717z1<C23672q>> m95630i(C23672q newEpub) {
        f fVar = new f();
        m95337a(fVar);
        return fVar.m95501b(newEpub);
    }

    /* renamed from: j */
    public LiveData<C23717z1<C23672q>> m95631j(C23672q newEpub) {
        e eVar = new e();
        m95337a(eVar);
        return eVar.m95501b(newEpub);
    }

    /* renamed from: k */
    public LiveData<C23717z1<C23682t0>> m95632k(C23682t0 epubFile) {
        c cVar = new c();
        m95337a(cVar);
        return cVar.m95501b(epubFile);
    }

    /* renamed from: l */
    public LiveData<C23717z1<Object[]>> m95633l(Bookmark bookmark) {
        g gVar = new g();
        m95337a(gVar);
        return gVar.m95501b(bookmark);
    }

    /* renamed from: m */
    public LiveData<C23717z1<Map<Bookmark, Integer>>> m95634m(List<Bookmark> bookmarkList) {
        h hVar = new h();
        m95337a(hVar);
        return hVar.m95501b(bookmarkList);
    }

    /* renamed from: n */
    public LiveData<C23717z1<Object[]>> m95635n(Application application, C23669p documentBinding) {
        b bVar = new b();
        m95337a(bVar);
        return bVar.m95501b(new Object[]{application, documentBinding});
    }

    /* renamed from: o */
    public LiveData<C23717z1<Object[]>> m95636o(Application application, C23669p documentBinding, C23612a2 oldSettings, C23612a2 newSettings) {
        i iVar = new i();
        m95337a(iVar);
        return iVar.m95501b(new Object[]{application, documentBinding, oldSettings, newSettings});
    }
}
