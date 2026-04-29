package br;

import android.text.TextUtils;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.reader.pdz.bean.Book;
import cr.C32292a;
import gr.C33381a;
import ie.C33960f;
import java.io.File;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import p929rq.C39599g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: br.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C3013a {

    /* renamed from: b */
    public static volatile C3013a f3262b;

    /* renamed from: a */
    public C32292a f3263a = new C32292a(C8104e.m30969l().m30979m());

    /* renamed from: b */
    public static C3013a m4574b() {
        if (f3262b == null) {
            synchronized (C3013a.class) {
                try {
                    if (f3262b == null) {
                        f3262b = new C3013a();
                    }
                } finally {
                }
            }
        }
        return f3262b;
    }

    /* renamed from: a */
    public Book m4575a(String ssid) throws Throwable {
        Map<String, Object> mapM131625a = this.f3263a.m131625a(ssid);
        if (mapM131625a == null) {
            return null;
        }
        Book book = new Book();
        book.setSsId((String) mapM131625a.get("ssid"));
        book.setTitle((String) mapM131625a.get("title"));
        book.setAuthor((String) mapM131625a.get("author"));
        book.setBookType(((Integer) mapM131625a.get("booktype")).intValue());
        if (TextUtils.isEmpty(book.getBookPath())) {
            book.setBookPath((String) mapM131625a.get("bookpath"));
        }
        book.setMd5((String) mapM131625a.get("md5"));
        book.setPageUrl((String) mapM131625a.get("pageurl"));
        return book;
    }

    /* renamed from: d */
    public boolean m4577d(String ssid) {
        return this.f3263a.m131627c(ssid);
    }

    /* renamed from: f */
    public void m4579f(C39599g bookStorage) {
        this.f3263a.m131628d(bookStorage);
    }

    /* renamed from: c */
    public void m4576c(C39599g bookStorage) throws NoSuchAlgorithmException, IOException {
        Book bookM160721c = bookStorage.m160721c();
        File file = new File(bookM160721c.getBookPath());
        String strM135250f = C33381a.m135250f(file);
        if (!TextUtils.isEmpty(strM135250f)) {
            bookM160721c.setSsId(strM135250f);
            bookM160721c.setTitle(file.getName());
            this.f3263a.m131626b(bookStorage);
        }
    }

    /* renamed from: e */
    public void m4578e(Book book, Book dbBook) {
        book.setSsId(dbBook.getSsId());
        book.setTitle(dbBook.getTitle());
        book.setAuthor(dbBook.getAuthor());
        book.setBookType(dbBook.getBookType());
        if (C33960f.m137129e(book.getBookPath())) {
            book.setBookPath(dbBook.getBookPath());
        }
        book.setMd5(dbBook.getMd5());
        book.setPageUrl(dbBook.getPageUrl());
    }
}
