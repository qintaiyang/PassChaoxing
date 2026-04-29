package com.chaoxing.dao;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import com.chaoxing.core.dao.AbstractC6762b;
import com.chaoxing.core.dao.C6768h;
import com.chaoxing.core.dao.InterfaceC6764d;
import com.chaoxing.document.Book;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.List;
import p584ft.AbstractC33148h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SqliteBookDao extends C6768h implements InterfaceC6831d {
    protected ContentResolver contentResolver;
    public static final InterfaceC6764d<Book> BOOK_SIMPLE_INFO_MAPPER = new C6822a();
    public static final InterfaceC6764d<Book> BOOK_INFO_MAPPER = new C6823b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.dao.SqliteBookDao$a */
    public class C6822a extends AbstractC6762b<Book> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Book mo4261a(Cursor cursor) throws SQLiteException {
            Book book = new Book();
            book.ssid = m24593h(cursor, "_id");
            book.title = m24593h(cursor, "title");
            book.author = m24593h(cursor, "author");
            book.author = m24593h(cursor, "author");
            book.bookType = m24590e(cursor, "bookType");
            book.bookPath = m24593h(cursor, "bookPath");
            book.md5 = m24593h(cursor, "md5");
            book.pageUrl = m24593h(cursor, "pageUrl");
            book.extras = m24593h(cursor, "extras");
            return book;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.dao.SqliteBookDao$b */
    public class C6823b extends AbstractC6762b<Book> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Book mo4261a(Cursor cursor) throws SQLiteException {
            Book book = new Book();
            book.ssid = m24593h(cursor, "_id");
            book.title = m24593h(cursor, "title");
            book.author = m24593h(cursor, "author");
            book.publisher = m24593h(cursor, "publisher");
            book.publishdate = m24593h(cursor, "publishdate");
            book.subject = m24593h(cursor, "subject");
            book.pageNum = m24590e(cursor, "pageNum");
            book.startPage = m24590e(cursor, "startPage");
            book.bookType = m24590e(cursor, "bookType");
            book.bookPath = m24593h(cursor, "bookPath");
            book.book_source = m24590e(cursor, "bookSource");
            book.cover = m24593h(cursor, "cover");
            book.md5 = m24593h(cursor, "md5");
            book.pageUrl = m24593h(cursor, "pageUrl");
            book.extras = m24593h(cursor, "extras");
            return book;
        }
    }

    @Override // com.chaoxing.dao.InterfaceC6831d
    public boolean insertIfNotExist(Book book) {
        if (!isExist(book.ssid)) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("title", book.title);
            contentValues.put("author", book.author);
            contentValues.put("subject", book.subject);
            contentValues.put("publisher", book.publisher);
            contentValues.put("publishdate", book.publishdate);
            contentValues.put("_id", book.ssid);
            contentValues.put("pageNum", Integer.valueOf(book.pageNum));
            contentValues.put("startPage", Integer.valueOf(book.startPage));
            contentValues.put("bookType", Integer.valueOf(book.bookType));
            contentValues.put("bookPath", book.bookPath);
            contentValues.put("bookSource", Integer.valueOf(book.book_source));
            String str = book.cover;
            if (str != null) {
                contentValues.put("cover", str);
            }
            contentValues.put("md5", book.md5);
            contentValues.put("pageUrl", book.pageUrl);
            contentValues.put("extras", book.extras);
            try {
                this.contentResolver.insert(AbstractC33148h.f127449t, contentValues);
                return true;
            } catch (IllegalArgumentException e11) {
                e11.printStackTrace();
            }
        }
        return false;
    }

    public boolean isExist(String ssid) {
        Cursor cursorQuery = this.contentResolver.query(Uri.withAppendedPath(AbstractC33148h.f127446q, ssid), null, null, null, null);
        if (cursorQuery == null) {
            return cursorQuery != null ? false : false;
        }
        try {
            return cursorQuery.moveToNext();
        } finally {
            cursorQuery.close();
        }
    }

    @Override // com.chaoxing.dao.InterfaceC6831d
    public boolean delete(String ssid) {
        return this.contentResolver.delete(Uri.withAppendedPath(AbstractC33148h.f127446q, String.valueOf(ssid)), null, null) > 0;
    }

    @Override // com.chaoxing.dao.InterfaceC6831d
    public boolean deleteAllBooks() {
        return this.contentResolver.delete(AbstractC33148h.f127449t, null, null) > 0;
    }

    @Override // com.chaoxing.dao.InterfaceC6831d
    public boolean exist(String ssid) {
        Cursor cursorQuery = this.contentResolver.query(Uri.withAppendedPath(AbstractC33148h.f127446q, String.valueOf(ssid)), null, null, null, null);
        if (cursorQuery != null) {
            return exist(cursorQuery);
        }
        return false;
    }

    @Override // com.chaoxing.dao.InterfaceC6831d
    public boolean existMd5(String md5) {
        return exist(this.contentResolver.query(Uri.withAppendedPath(AbstractC33148h.f127448s, md5), null, null, null, null));
    }

    @Override // com.chaoxing.dao.InterfaceC6831d
    public boolean existPath(String path) throws UnsupportedEncodingException {
        try {
            path = URLEncoder.encode(path, "utf-8");
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
        }
        Cursor cursorQuery = this.contentResolver.query(Uri.withAppendedPath(AbstractC33148h.f127447r, path), null, null, null, null);
        if (cursorQuery == null) {
            return false;
        }
        return exist(cursorQuery);
    }

    @Override // com.chaoxing.dao.InterfaceC6831d
    public Book get(String ssid, InterfaceC6764d<Book> mapper) {
        Cursor cursorQuery = this.contentResolver.query(Uri.withAppendedPath(AbstractC33148h.f127446q, String.valueOf(ssid)), null, null, null, null);
        if (cursorQuery != null) {
            return (Book) get(cursorQuery, mapper);
        }
        return null;
    }

    @Override // com.chaoxing.dao.InterfaceC6831d
    public Book getBook(String ssid) {
        return get(ssid, BOOK_SIMPLE_INFO_MAPPER);
    }

    @Override // com.chaoxing.dao.InterfaceC6831d
    public List<Book> getByMd5(String md5) {
        return query(this.contentResolver.query(Uri.withAppendedPath(AbstractC33148h.f127448s, md5), null, null, null, null), BOOK_SIMPLE_INFO_MAPPER);
    }

    @Override // com.chaoxing.dao.InterfaceC6831d
    public boolean update(Book book) {
        if (isExist(book.ssid)) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("title", book.title);
            contentValues.put("author", book.author);
            contentValues.put("subject", book.subject);
            contentValues.put("publisher", book.publisher);
            contentValues.put("publishdate", book.publishdate);
            contentValues.put("_id", book.ssid);
            contentValues.put("pageNum", Integer.valueOf(book.pageNum));
            contentValues.put("startPage", Integer.valueOf(book.startPage));
            contentValues.put("bookType", Integer.valueOf(book.bookType));
            contentValues.put("bookPath", book.bookPath);
            contentValues.put("bookSource", Integer.valueOf(book.book_source));
            String str = book.cover;
            if (str != null) {
                contentValues.put("cover", str);
            }
            contentValues.put("md5", book.md5);
            contentValues.put("pageUrl", book.pageUrl);
            contentValues.put("extras", book.extras);
            try {
                this.contentResolver.update(Uri.withAppendedPath(AbstractC33148h.f127446q, String.valueOf(book.ssid)), contentValues, null, null);
                return true;
            } catch (IllegalArgumentException e11) {
                e11.printStackTrace();
            }
        }
        return false;
    }

    @Override // com.chaoxing.dao.InterfaceC6831d
    public boolean updateBookName(String ssid, String bookName) {
        int iUpdate;
        ContentValues contentValues = new ContentValues();
        contentValues.put("title", bookName);
        try {
            iUpdate = this.contentResolver.update(Uri.withAppendedPath(AbstractC33148h.f127446q, String.valueOf(ssid)), contentValues, null, null);
        } catch (Exception e11) {
            e11.printStackTrace();
            iUpdate = 0;
        }
        return iUpdate > 0;
    }

    public SqliteBookDao(Context context) {
        this.contentResolver = context.getApplicationContext().getContentResolver();
    }

    @Override // com.chaoxing.dao.InterfaceC6831d
    public boolean updateMd5(String ssid, String md5) {
        if (isExist(ssid)) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("md5", md5);
            try {
                this.contentResolver.update(Uri.withAppendedPath(AbstractC33148h.f127446q, ssid), contentValues, null, null);
                return true;
            } catch (IllegalArgumentException e11) {
                e11.printStackTrace();
            }
        }
        return false;
    }

    public boolean isExist(String ssid, Context context) {
        Uri uriWithAppendedPath = Uri.withAppendedPath(AbstractC33148h.f127446q, String.valueOf(ssid));
        if (this.contentResolver == null) {
            this.contentResolver = context.getContentResolver();
        }
        return exist(this.contentResolver.query(uriWithAppendedPath, null, null, null, null));
    }

    @Override // com.chaoxing.dao.InterfaceC6831d
    public boolean insertIfNotExist(Book book, Context context) {
        if (!isExist(book.ssid, context)) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("title", book.title);
            contentValues.put("author", book.author);
            contentValues.put("subject", book.subject);
            contentValues.put("publisher", book.publisher);
            contentValues.put("publishdate", book.publishdate);
            contentValues.put("_id", book.ssid);
            contentValues.put("pageNum", Integer.valueOf(book.pageNum));
            contentValues.put("startPage", Integer.valueOf(book.startPage));
            contentValues.put("bookType", Integer.valueOf(book.bookType));
            contentValues.put("bookPath", book.bookPath);
            contentValues.put("bookSource", Integer.valueOf(book.book_source));
            String str = book.cover;
            if (str != null) {
                contentValues.put("cover", str);
            }
            contentValues.put("md5", book.md5);
            contentValues.put("pageUrl", book.pageUrl);
            contentValues.put("extras", book.extras);
            try {
                if (this.contentResolver == null) {
                    this.contentResolver = context.getContentResolver();
                }
                this.contentResolver.insert(AbstractC33148h.f127449t, contentValues);
                return true;
            } catch (IllegalArgumentException e11) {
                e11.printStackTrace();
            }
        }
        return false;
    }
}
