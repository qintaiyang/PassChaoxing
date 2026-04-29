package com.chaoxing.bookshelf;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.bookshelf.BookAdapter2;
import com.chaoxing.dao.InterfaceC6831d;
import com.chaoxing.dao.InterfaceC6834g;
import com.chaoxing.dao.SqliteBookDao;
import com.chaoxing.dao.SqliteShelfDao;
import com.chaoxing.document.Book;
import com.chaoxing.download.InterfaceC6842a;
import com.chaoxing.download.entity.DownloadFileInfo;
import com.chaoxing.reader.epub.C23710x0;
import com.chaoxing.reader.epub.nativeapi.EpubInfo;
import com.chaoxing.router.reader.bean.BookFormat;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.util.Objects;
import p571fa.HandlerC33023b;
import p584ft.C33161u;
import p878q9.C39260c;
import sa.C40036a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class BookDownloadListener implements InterfaceC6842a {

    /* renamed from: j */
    public static final String f20154j = "BookDownloadListener";

    /* renamed from: k */
    public static final int f20155k = 0;

    /* renamed from: l */
    public static final int f20156l = 1;

    /* renamed from: m */
    public static final int f20157m = 2;

    /* renamed from: n */
    public static final int f20158n = 3;

    /* renamed from: a */
    public Context f20159a;

    /* renamed from: b */
    public InterfaceC6834g f20160b;

    /* renamed from: c */
    public InterfaceC6831d f20161c;

    /* renamed from: d */
    public Book f20162d;

    /* renamed from: e */
    public DownloadFileInfo f20163e;

    /* renamed from: f */
    public BookAdapter2.C6538c f20164f;

    /* renamed from: g */
    public int f20165g = 0;

    /* renamed from: h */
    public Throwable f20166h;

    /* renamed from: i */
    public Handler f20167i;

    /* renamed from: p */
    public static /* synthetic */ void m23732p(BookDownloadListener bookDownloadListener, long j11, long j12) {
        DownloadFileInfo downloadFileInfo = bookDownloadListener.f20163e;
        if (downloadFileInfo != null) {
            downloadFileInfo.setExistLen(j11);
            bookDownloadListener.f20163e.setTotalLen(j12);
            bookDownloadListener.m23735A();
        }
    }

    /* renamed from: B */
    public final boolean m23736B(Context context, Book book, File bookFile) {
        byte[] bArr;
        EpubInfo epubInfoM95803a = C23710x0.m95803a(context, bookFile, book.getSsid());
        boolean z11 = false;
        if (epubInfoM95803a == null || (epubInfoM95803a.title == null && ((bArr = epubInfoM95803a.coverData) == null || bArr.length == 0))) {
            return false;
        }
        C6335d.m22919d().m22986L().mo22952m("epubInfo: \n" + epubInfoM95803a.toString());
        try {
            if (!new File(C33161u.m134735p(context, book), "Cover.jpg").exists()) {
                byte[] bArr2 = epubInfoM95803a.coverData;
                Bitmap bitmapDecodeByteArray = (bArr2 == null || bArr2.length == 0) ? null : NBSBitmapFactoryInstrumentation.decodeByteArray(bArr2, 0, bArr2.length);
                if (bitmapDecodeByteArray != null) {
                    C40036a.m162737c(C33161u.m134735p(context, book), "Cover.jpg", bitmapDecodeByteArray);
                    bitmapDecodeByteArray.recycle();
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        Book book2 = this.f20161c.getBook(book.getSsid());
        if (book2 != null) {
            if (book2.getAuthor() == null) {
                book2.setAuthor(epubInfoM95803a.creator);
                book.setAuthor(epubInfoM95803a.creator);
                z11 = true;
            }
            if (book2.getPublisher() == null) {
                book2.setPublisher(epubInfoM95803a.publisher);
                book.setPublisher(epubInfoM95803a.publisher);
                z11 = true;
            }
            if (z11) {
                this.f20161c.update(book2);
            }
        }
        return true;
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: b */
    public void mo23738b(final String id2) {
        this.f20167i.post(new Runnable() { // from class: com.chaoxing.bookshelf.b
            @Override // java.lang.Runnable
            public final void run() {
                BookDownloadListener.m23726c(this.f20461a, id2);
            }
        });
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: e */
    public void mo23740e(final String id2) {
        this.f20167i.post(new Runnable() { // from class: com.chaoxing.bookshelf.e
            @Override // java.lang.Runnable
            public final void run() {
                BookDownloadListener.m23727k(this.f20517a, id2);
            }
        });
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: f */
    public void mo23741f(final String id2) {
        this.f20167i.post(new Runnable() { // from class: com.chaoxing.bookshelf.c
            @Override // java.lang.Runnable
            public final void run() {
                BookDownloadListener.m23725a(this.f20463a, id2);
            }
        });
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: g */
    public void mo23742g(String id2, final long existLength, final long totalLength, long speed) {
        this.f20167i.post(new Runnable() { // from class: com.chaoxing.bookshelf.j
            @Override // java.lang.Runnable
            public final void run() {
                BookDownloadListener.m23732p(this.f20691a, existLength, totalLength);
            }
        });
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: i */
    public boolean mo23744i(final String id2, Context context, final long existLength, final long totalLength) {
        this.f20167i.post(new Runnable() { // from class: com.chaoxing.bookshelf.d
            @Override // java.lang.Runnable
            public final void run() {
                BookDownloadListener.m23731o(this.f20465a, id2, totalLength, existLength);
            }
        });
        return false;
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: j */
    public void mo23745j(final String id2, final Throwable error) {
        this.f20167i.post(new Runnable() { // from class: com.chaoxing.bookshelf.g
            @Override // java.lang.Runnable
            public final void run() {
                BookDownloadListener.m23733q(this.f20520a, id2, error);
            }
        });
    }

    /* renamed from: s */
    public Book m23746s() {
        return this.f20162d;
    }

    @Nullable
    /* renamed from: t */
    public BookAdapter2.C6538c m23747t() {
        BookAdapter2.C6538c c6538c = this.f20164f;
        if (c6538c == null || !Objects.equals(c6538c.f20144b.getSsid(), this.f20162d.getSsid())) {
            return null;
        }
        return this.f20164f;
    }

    /* renamed from: u */
    public DownloadFileInfo m23748u() {
        return this.f20163e;
    }

    /* renamed from: v */
    public Throwable m23749v() {
        return this.f20166h;
    }

    /* renamed from: w */
    public int m23750w() {
        return this.f20165g;
    }

    /* renamed from: x */
    public void m23751x(Book book) {
        this.f20162d = book;
    }

    /* renamed from: y */
    public void m23752y(BookAdapter2.C6538c bookViewHolder) {
        this.f20164f = bookViewHolder;
    }

    /* renamed from: z */
    public void m23753z(DownloadFileInfo downloadFileInfo) {
        this.f20163e = downloadFileInfo;
    }

    public BookDownloadListener(Context context, LifecycleOwner lifecycleOwner) {
        this.f20159a = context.getApplicationContext();
        this.f20160b = new SqliteShelfDao(context.getApplicationContext());
        this.f20161c = new SqliteBookDao(context.getApplicationContext());
        lifecycleOwner.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.chaoxing.bookshelf.BookDownloadListener.1
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    source.getLifecycle().removeObserver(this);
                    BookDownloadListener.this.f20164f = null;
                }
            }
        });
        this.f20167i = new HandlerC33023b(lifecycleOwner);
    }

    /* renamed from: a */
    public static /* synthetic */ void m23725a(BookDownloadListener bookDownloadListener, String str) {
        bookDownloadListener.getClass();
        C6335d.m22919d().mo22905d(f20154j, "onPending id: " + str);
        bookDownloadListener.f20165g = 2;
        bookDownloadListener.m23735A();
    }

    /* renamed from: c */
    public static /* synthetic */ void m23726c(BookDownloadListener bookDownloadListener, String str) {
        bookDownloadListener.getClass();
        C6335d.m22919d().mo22905d(f20154j, "onCancel id: " + str);
        bookDownloadListener.f20165g = 0;
        bookDownloadListener.m23735A();
    }

    /* renamed from: k */
    public static /* synthetic */ void m23727k(BookDownloadListener bookDownloadListener, String str) {
        bookDownloadListener.getClass();
        C6335d.m22919d().mo22905d(f20154j, "onStart id: " + str);
        bookDownloadListener.f20165g = 1;
        bookDownloadListener.f20166h = null;
        bookDownloadListener.m23735A();
    }

    /* renamed from: l */
    public static /* synthetic */ void m23728l(BookDownloadListener bookDownloadListener) {
        BookAdapter2.C6538c c6538cM23747t = bookDownloadListener.m23747t();
        if (c6538cM23747t != null) {
            c6538cM23747t.f20144b.setCompleted(1);
        }
        bookDownloadListener.m23735A();
    }

    /* renamed from: m */
    public static /* synthetic */ void m23729m(final BookDownloadListener bookDownloadListener, File file) {
        bookDownloadListener.getClass();
        synchronized (BookDownloadListener.class) {
            try {
                if (bookDownloadListener.m23736B(bookDownloadListener.f20159a, bookDownloadListener.f20162d, file)) {
                    bookDownloadListener.f20167i.post(new Runnable() { // from class: com.chaoxing.bookshelf.f
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f20519a.m23737C();
                        }
                    });
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: o */
    public static /* synthetic */ void m23731o(BookDownloadListener bookDownloadListener, String str, long j11, long j12) {
        bookDownloadListener.getClass();
        C6335d.m22919d().mo22905d(f20154j, "onTotalLength id: " + str + " totalLength: " + j11 + " existLength: " + j12);
        DownloadFileInfo downloadFileInfo = bookDownloadListener.f20163e;
        if (downloadFileInfo != null) {
            downloadFileInfo.setExistLen(j12);
            bookDownloadListener.f20163e.setTotalLen(j11);
            bookDownloadListener.m23735A();
        }
    }

    /* renamed from: q */
    public static /* synthetic */ void m23733q(BookDownloadListener bookDownloadListener, String str, Throwable th2) {
        String message;
        bookDownloadListener.getClass();
        AbstractC6346o abstractC6346oM22919d = C6335d.m22919d();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("onError id: ");
        sb2.append(str);
        sb2.append(" error: ");
        if (th2 != null) {
            message = th2.getMessage();
        } else {
            message = "";
        }
        sb2.append(message);
        abstractC6346oM22919d.mo22905d(f20154j, sb2.toString());
        bookDownloadListener.f20165g = 3;
        bookDownloadListener.f20166h = th2;
        bookDownloadListener.m23735A();
    }

    /* renamed from: A */
    public final void m23735A() {
        BookAdapter2.C6538c c6538cM23747t = m23747t();
        if (c6538cM23747t != null) {
            c6538cM23747t.m23722j();
        }
    }

    /* renamed from: C */
    public final void m23737C() {
        BookAdapter2 bookAdapter2;
        BookAdapter2.C6538c c6538cM23747t = m23747t();
        if (c6538cM23747t != null && (bookAdapter2 = c6538cM23747t.f20143a) != null) {
            bookAdapter2.notifyItemChanged(c6538cM23747t.getAdapterPosition());
        }
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: d */
    public void mo23739d(String id2) {
        BookFormat bookFormat;
        C6335d.m22919d().mo22905d(f20154j, "onCompleted id: " + id2);
        this.f20165g = 0;
        this.f20162d.setCompleted(1);
        Book book = this.f20162d;
        long j11 = book.downloadTime;
        if (j11 > 0) {
            this.f20160b.updateCompletedFlag(book.ssid, j11);
        } else {
            this.f20160b.updateCompletedFlag(book.ssid);
        }
        if (this.f20162d.getBook_source() == 14) {
            final File fileM134740u = C33161u.m134740u(C6606a.m24016a(this.f20159a).getDirectory(), this.f20162d);
            if (fileM134740u != null && fileM134740u.exists()) {
                bookFormat = BookFormat.get(C39260c.m159709b(fileM134740u));
            } else {
                bookFormat = null;
            }
            if (bookFormat != null && bookFormat.isEpub()) {
                new Thread(new Runnable() { // from class: com.chaoxing.bookshelf.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        BookDownloadListener.m23729m(this.f20523a, fileM134740u);
                    }
                }).start();
            }
        }
        this.f20167i.post(new Runnable() { // from class: com.chaoxing.bookshelf.i
            @Override // java.lang.Runnable
            public final void run() {
                BookDownloadListener.m23728l(this.f20525a);
            }
        });
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: h */
    public void mo23743h() {
    }
}
