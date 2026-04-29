package com.chaoxing.study.settings.cache.book;

import android.content.Context;
import at.InterfaceC2800a;
import com.chaoxing.bookshelf.C6606a;
import com.chaoxing.bookshelf.C6660m;
import com.chaoxing.bookshelf.dao.BookSync;
import com.chaoxing.document.Book;
import com.chaoxing.study.settings.cache.CacheFile;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.settings.cache.book.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24861c {
    /* renamed from: a */
    public static BookSync m101646a(Context context, Book book) {
        BookSync bookSync = new BookSync();
        bookSync.setUid(C6660m.m24253m().m24277p(context));
        bookSync.setKey(book.getSsid());
        bookSync.setOperate(0);
        bookSync.setSource(book.getBook_source());
        return bookSync;
    }

    /* renamed from: b */
    public static CacheFile m101647b(Context context, Book book) {
        return m101648c(context, book, new C24860b(context));
    }

    /* renamed from: c */
    public static CacheFile m101648c(Context context, Book book, InterfaceC2800a deletedCallback) {
        CacheFile cacheFile = new CacheFile();
        cacheFile.setName(book.getTitle());
        String bookPath = book.getBookPath();
        if (C33960f.m137127c(bookPath)) {
            bookPath = C6606a.m24017b(context, book.getSsid()).getDirectory().getAbsolutePath();
        }
        cacheFile.setPath(bookPath);
        C24859a c24859a = new C24859a(context, book);
        c24859a.m101644d(deletedCallback);
        cacheFile.setClearExecutor(c24859a);
        return cacheFile;
    }
}
