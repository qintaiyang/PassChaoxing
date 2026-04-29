package com.chaoxing.mobile.office.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.chaoxing.bookshelf.C6606a;
import com.chaoxing.document.Book;
import com.chaoxing.mobile.attachment.model.AttBook;
import com.chaoxing.reader.CReader;
import com.chaoxing.router.reader.bean.BookFormat;
import com.chaoxing.router.reader.bean.CBook;
import com.fanzhou.util.C26117w;
import java.io.File;
import p584ft.C33161u;
import p997ur.C40560a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.office.utils.f1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20092f1 {
    /* renamed from: a */
    public static Book m79315a(AttBook attBook) {
        Book book = new Book();
        book.setSsid(attBook.getBookSSId());
        book.setAuthor(attBook.getBookAuthor());
        book.setBookType(attBook.getBookType());
        book.setTitle(attBook.getBookTitle());
        book.setPageUrl(attBook.getBookDetailUrl());
        book.setCover(attBook.getBookCoverUrl());
        book.setPublishdate(attBook.getBookPublishDate());
        book.setPublisher(attBook.getBookPublisher());
        book.setDescription(attBook.getBookIntroduce());
        book.setBookMark(attBook.getBookMark());
        return book;
    }

    /* renamed from: b */
    public static String m79316b(Book book) {
        BookFormat bookFormatM165031b = C40560a.m165031b(book.getBookType());
        if (bookFormatM165031b.isEpub()) {
            return BookFormat.FORMAT_EPUB;
        }
        if (bookFormatM165031b.isPdf()) {
            return BookFormat.FORMAT_PDF;
        }
        if (bookFormatM165031b.isPdg()) {
            return BookFormat.FORMAT_PDG;
        }
        if (bookFormatM165031b.isPdz()) {
            return BookFormat.FORMAT_PDZ;
        }
        if (bookFormatM165031b.isPdzx()) {
            return BookFormat.FORMAT_PDZX;
        }
        if (!bookFormatM165031b.isTxt()) {
            return BookFormat.FORMAT_EPUB;
        }
        return BookFormat.FORMAT_TXT;
    }

    /* renamed from: c */
    public static boolean m79317c(Context context, AttBook attBook) {
        Book bookM79315a = m79315a(attBook);
        if (!C26117w.m106865q(attBook.getBookSSId())) {
            return C33161u.m134742w(C6606a.m24016a(context).getDirectory(), bookM79315a.getSsid(), m79316b(bookM79315a)).exists();
        }
        return false;
    }

    /* renamed from: d */
    public static void m79318d(Context context, AttBook attBook) {
        CBook cBookM134733n;
        Book bookM79315a = m79315a(attBook);
        File fileM134742w = C33161u.m134742w(C6606a.m24016a(context).getDirectory(), bookM79315a.getSsid(), m79316b(bookM79315a));
        if (fileM134742w.exists() && (cBookM134733n = C33161u.m134733n(context, bookM79315a, fileM134742w)) != null) {
            Intent openBookIntent = CReader.getOpenBookIntent(context, cBookM134733n);
            if (!Activity.class.isInstance(context)) {
                openBookIntent.addFlags(268435456);
            }
            context.startActivity(openBookIntent);
        }
    }
}
