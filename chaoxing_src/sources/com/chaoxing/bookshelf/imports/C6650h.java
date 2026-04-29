package com.chaoxing.bookshelf.imports;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.artifex.mupdf.MuPDFCore;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.bookshelf.C6606a;
import com.chaoxing.dao.InterfaceC6831d;
import com.chaoxing.dao.InterfaceC6834g;
import com.chaoxing.document.Book;
import com.chaoxing.reader.epub.C23710x0;
import com.chaoxing.reader.epub.nativeapi.EpubInfo;
import com.chaoxing.router.reader.bean.BookFormat;
import com.chaoxing.util.EpubParser;
import com.chaoxing.util.PdgParserEx;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.fanzhou.util.C26104j;
import com.fanzhou.util.C26111q;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.Collection;
import p584ft.C33161u;
import p584ft.C33162v;
import p878q9.C39258a;
import p878q9.C39261d;
import sa.C40036a;
import sa.C40037b;
import sa.C40040e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.bookshelf.imports.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6650h extends MyAsyncTask<Void, ImportFileInfo, Void> {

    /* renamed from: h */
    public Context f20646h;

    /* renamed from: i */
    public EpubParser f20647i;

    /* renamed from: j */
    public InterfaceC6834g f20648j;

    /* renamed from: k */
    public InterfaceC6831d f20649k;

    /* renamed from: l */
    public MuPDFCore f20650l;

    /* renamed from: m */
    public Collection<ImportFileInfo> f20651m;

    /* renamed from: n */
    public InterfaceC26057a f20652n;

    /* renamed from: o */
    public String f20653o;

    /* renamed from: p */
    public PdgParserEx f20654p = new PdgParserEx();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.imports.h$a */
    public class a implements FileFilter {
        public a() {
        }

        @Override // java.io.FileFilter
        public boolean accept(File pathname) {
            if (pathname.isFile() && pathname.getAbsolutePath().toLowerCase().endsWith(BookFormat.FORMAT_PDG)) {
                return true;
            }
            return false;
        }
    }

    /* renamed from: v */
    public Book m24164v(File file, int i11) throws NoSuchAlgorithmException {
        byte[] bArr;
        Book bookM24148E = null;
        bitmapDecodeByteArray = null;
        Bitmap bitmapDecodeByteArray = null;
        if (i11 == 0) {
            Book bookM24147D = m24147D(file);
            if (bookM24147D == null) {
                return null;
            }
            bookM24148E = bookM24147D;
        } else {
            if (i11 == 1) {
                String strM162760n = C40040e.m162760n(file);
                if (strM162760n != null && strM162760n.length() != 0) {
                    Book book = new Book();
                    book.setSsid(strM162760n);
                    EpubInfo epubInfoM95803a = C23710x0.m95803a(this.f20646h, file, book.getSsid());
                    if (epubInfoM95803a != null && (epubInfoM95803a.title != null || ((bArr = epubInfoM95803a.coverData) != null && bArr.length != 0))) {
                        m24158O(book, epubInfoM95803a, file);
                        try {
                            byte[] bArr2 = epubInfoM95803a.coverData;
                            if (bArr2 != null && bArr2.length != 0) {
                                bitmapDecodeByteArray = NBSBitmapFactoryInstrumentation.decodeByteArray(bArr2, 0, bArr2.length);
                            }
                            if (bitmapDecodeByteArray != null) {
                                C40036a.m162737c(C33161u.m134735p(this.f20646h, book), "Cover.jpg", bitmapDecodeByteArray);
                                bitmapDecodeByteArray.recycle();
                            }
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                        bookM24148E = book;
                    }
                }
                return null;
            }
            if (i11 == 3) {
                bookM24148E = m24145B(file);
            } else if (i11 == 2) {
                bookM24148E = m24144A(file);
                C40040e.m162762p(file, bookM24148E.ssid, this.f20646h);
            } else if (i11 == 4) {
                bookM24148E = m24149F(file);
            } else if (i11 == 5) {
                bookM24148E = m24148E(file);
            }
        }
        if (bookM24148E != null) {
            try {
                bookM24148E.setMd5(C26111q.m106704k(file));
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
        return bookM24148E;
    }

    /* renamed from: A */
    public final Book m24144A(File pdfFile) {
        Book book = new Book();
        String name = pdfFile.getName();
        book.setSsid(C26104j.m106657c(pdfFile.getAbsolutePath()));
        book.setBookPath(pdfFile.getAbsolutePath());
        book.setBookType(2);
        book.setTitle(name);
        book.setCompleted(1);
        return book;
    }

    /* renamed from: B */
    public final Book m24145B(File bookFile) throws NoSuchAlgorithmException {
        Book book;
        Book book2;
        Book book3 = null;
        if (!bookFile.exists() || !bookFile.isDirectory()) {
            return null;
        }
        File file = new File(bookFile.getAbsolutePath() + File.separator + "bookinfo.dat");
        if (!file.exists()) {
            String name = bookFile.getName();
            int iIndexOf = name.indexOf(95);
            if (iIndexOf == -1) {
                book2 = new Book();
                book2.setBookPath(bookFile.getAbsolutePath());
                book2.setBookType(3);
                book2.setTitle(name);
                book2.setSsid(C26104j.m106657c(bookFile.getAbsolutePath()));
                book2.setCompleted(1);
            } else {
                String strSubstring = name.substring(0, iIndexOf - 1);
                String strSubstring2 = name.substring(iIndexOf + 1);
                if (strSubstring2 == null || strSubstring2.length() < 4) {
                    strSubstring2 = C26104j.m106657c(bookFile.getAbsolutePath());
                }
                if (TextUtils.isEmpty(strSubstring2)) {
                    return null;
                }
                book2 = new Book();
                book2.setSsid(strSubstring2);
                book2.setTitle(strSubstring);
                book2.setBookPath(bookFile.getAbsolutePath());
                book2.setBookType(3);
                book2.setCompleted(1);
            }
            book2.setPageNum(m24146C(bookFile));
            return book2;
        }
        try {
            book = new Book();
        } catch (IOException e11) {
            e = e11;
        }
        try {
            C40037b c40037b = new C40037b(file.getAbsolutePath());
            String strM162746c = c40037b.m162746c("General Information", "书名");
            String strM162746c2 = c40037b.m162746c("General Information", "作者");
            String strM162746c3 = c40037b.m162746c("General Information", "页数");
            String strM162746c4 = c40037b.m162746c("General Information", "SS号");
            String strM162746c5 = c40037b.m162746c("General Information", "出版日期");
            if (strM162746c4 == null || strM162746c4.trim().length() < 4) {
                book.setSsid(C26104j.m106657c(bookFile.getAbsolutePath()));
            } else {
                book.setSsid(strM162746c4);
            }
            book.setTitle(strM162746c);
            book.setAuthor(strM162746c2);
            book.setPublishdate(strM162746c5);
            if (strM162746c3 != null && !strM162746c3.trim().equals("")) {
                book.setPageNum(Integer.parseInt(strM162746c3));
            }
            book.setBookPath(bookFile.getAbsolutePath());
            book.setBookType(3);
            book.setCompleted(1);
            return book;
        } catch (IOException e12) {
            e = e12;
            book3 = book;
            e.printStackTrace();
            return book3;
        }
    }

    /* renamed from: C */
    public final int m24146C(File dir) {
        File[] fileArrListFiles = dir.listFiles(new a());
        if (fileArrListFiles == null) {
            return 0;
        }
        return fileArrListFiles.length;
    }

    /* renamed from: D */
    public final Book m24147D(File bookFile) {
        Book bookM24185b = new C6653k().m24185b(bookFile.getAbsolutePath());
        if (bookM24185b != null) {
            bookM24185b.setBookType(0);
            bookM24185b.setBookPath(bookFile.getAbsolutePath());
            bookM24185b.setCompleted(1);
        }
        return bookM24185b;
    }

    @SuppressLint({"DefaultLocale"})
    /* renamed from: E */
    public final Book m24148E(File pdzxFile) {
        Book bookM24185b = new C6653k().m24185b(pdzxFile.getAbsolutePath());
        if (bookM24185b != null) {
            bookM24185b.setBookType(5);
            bookM24185b.setBookPath(pdzxFile.getAbsolutePath());
            bookM24185b.setCompleted(1);
            String name = pdzxFile.getName();
            String strSubstring = name.substring(0, name.toLowerCase().lastIndexOf(BookFormat.FORMAT_PDZX));
            if (pdzxFile.getParentFile().equals(C33161u.m134736q(this.f20646h, strSubstring))) {
                if (strSubstring.equals(bookM24185b.ssid)) {
                    bookM24185b.book_source = 2;
                }
                bookM24185b.setSsid(strSubstring);
            }
            if (!C33161u.m134744y(this.f20646h, bookM24185b).exists()) {
                C40040e.m162761o(this.f20646h, C40040e.m162763q(this.f20646h, this.f20654p, pdzxFile.getAbsolutePath(), this.f20653o), this.f20647i, bookM24185b.ssid);
            }
        }
        return bookM24185b;
    }

    /* renamed from: F */
    public final Book m24149F(File txtFile) {
        Book book = new Book();
        String name = txtFile.getName();
        book.setSsid(C40040e.m162760n(txtFile));
        book.setSsid(book.getSsid());
        book.setBookPath(txtFile.getAbsolutePath());
        book.setBookType(4);
        book.setTitle(name);
        book.setCompleted(1);
        return book;
    }

    /* renamed from: K */
    public Book m24154K(File bookFile, int bookType) throws NoSuchAlgorithmException, IOException {
        File file = new File(C6606a.m24016a(this.f20646h).getDirectory(), bookFile.getName());
        try {
            C39261d.m159727d(bookFile, file);
            Book bookM24164v = m24164v(file, bookType);
            if (bookM24164v != null && !this.f20648j.isExist(bookM24164v.getSsid())) {
                bookM24164v.downloadTime = System.currentTimeMillis();
                bookM24164v.isImport = 1;
                this.f20648j.insert(bookM24164v);
            } else {
                if (bookM24164v == null) {
                    return null;
                }
                this.f20649k.update(bookM24164v);
            }
            File file2 = new File(C39258a.m159705g(this.f20646h, C39258a.f142641e, new String[0]).getDirectory(), C26104j.m106657c(bookM24164v.getBookPath()));
            C6335d.m22919d().mo22907e("folder test", "tmpBookFolder" + file2);
            File file3 = new File(C6606a.m24016a(this.f20646h).getDirectory(), bookM24164v.getSsid());
            if (!file3.exists() && file2.exists()) {
                file2.renameTo(file3);
            }
            if (bookType == 0) {
                File file4 = new File(bookFile.getParentFile(), "Cover.jpg");
                if (file4.exists()) {
                    File fileM134753s = C33162v.m134753s(this.f20646h, bookM24164v.ssid);
                    if (!fileM134753s.getParentFile().exists()) {
                        fileM134753s.getParentFile().mkdir();
                    }
                    if (!fileM134753s.exists()) {
                        new C6649g().m24132d(file4, fileM134753s.getParentFile(), fileM134753s.getName());
                    }
                }
            }
            return bookM24164v;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: L */
    public void m24155L(InterfaceC6831d bookDao) {
        this.f20649k = bookDao;
    }

    /* renamed from: M */
    public final void m24156M(Book book, Book epubBook) {
        book.setTitle(epubBook.title);
        book.setAuthor(epubBook.author);
        book.setSubject(epubBook.subject);
        book.setPublisher(epubBook.publisher);
        book.setPublishdate(epubBook.publishdate);
    }

    /* renamed from: N */
    public final void m24157N(Book book, EpubInfo epubInfo) {
        book.setTitle(epubInfo.title);
        book.setAuthor(epubInfo.creator);
        book.setSubject(epubInfo.subject);
        book.setPublisher(epubInfo.publisher);
    }

    /* renamed from: P */
    public void m24159P(InterfaceC26057a listener) {
        this.f20652n = listener;
    }

    /* renamed from: Q */
    public void m24160Q(Collection<ImportFileInfo> selectedFiles) {
        this.f20651m = selectedFiles;
    }

    /* renamed from: R */
    public void m24161R(InterfaceC6834g shelfDao) {
        this.f20648j = shelfDao;
    }

    /* renamed from: S */
    public void m24162S(String uniqueId) {
        this.f20653o = uniqueId;
    }

    /* renamed from: x */
    public final Book m24166x(Book epubBook, File epubFile) {
        Book book = new Book();
        m24156M(book, epubBook);
        book.setSsid(C40040e.m162760n(epubFile));
        book.setSsid(book.getSsid());
        book.setBookType(1);
        book.setBookPath(epubFile.getAbsolutePath());
        book.setCompleted(1);
        return book;
    }

    /* renamed from: y */
    public final Book m24167y(EpubInfo epubInfo, File epubFile) {
        Book book = new Book();
        m24157N(book, epubInfo);
        book.setSsid(C40040e.m162760n(epubFile));
        book.setBookType(1);
        book.setBookPath(epubFile.getAbsolutePath());
        book.setCompleted(1);
        return book;
    }

    /* renamed from: z */
    public InterfaceC26057a m24168z() {
        return this.f20652n;
    }

    public C6650h(Context context) {
        this.f20646h = context;
        this.f20647i = EpubParser.getInstance(context);
    }

    /* renamed from: G */
    public final void m24150G(Collection<ImportFileInfo> selectedFiles) {
        for (ImportFileInfo importFileInfo : selectedFiles) {
            int iM24165w = m24165w(importFileInfo);
            if (iM24165w > -1) {
                if (m24154K(importFileInfo, iM24165w) != null) {
                    importFileInfo.setImported(true);
                    m106464s(importFileInfo);
                } else {
                    m106464s(importFileInfo);
                }
            }
        }
    }

    /* renamed from: H */
    public boolean m24151H(File file) {
        if (m24146C(file) > 0) {
            return true;
        }
        return false;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public void mo887o(Void result) {
        super.mo887o(result);
        InterfaceC26057a interfaceC26057a = this.f20652n;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(result);
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public void mo889q(ImportFileInfo... values) {
        InterfaceC26057a interfaceC26057a;
        super.mo889q(values);
        if (values != null && values.length > 0 && (interfaceC26057a = this.f20652n) != null) {
            interfaceC26057a.onUpdateProgress(values[0]);
        }
    }

    /* renamed from: O */
    public final void m24158O(Book book, EpubInfo epubInfo, File epubFile) {
        m24157N(book, epubInfo);
        book.setBookType(1);
        book.setBookPath(epubFile.getAbsolutePath());
        book.setCompleted(1);
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ Void mo886e(Void[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Void voidM24163u = m24163u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return voidM24163u;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        super.mo888p();
        InterfaceC26057a interfaceC26057a = this.f20652n;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
    }

    /* renamed from: u */
    public Void m24163u(Void... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m24150G(this.f20651m);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return null;
    }

    /* renamed from: w */
    public final int m24165w(File file) {
        if (file.isFile()) {
            String name = file.getName();
            int iLastIndexOf = name.lastIndexOf(46);
            if (iLastIndexOf > -1) {
                return Book.getBookType(name.substring(iLastIndexOf));
            }
        } else if (m24151H(file)) {
            return 3;
        }
        return -1;
    }
}
