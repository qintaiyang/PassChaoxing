package com.chaoxing.dao;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.text.TextUtils;
import com.chaoxing.core.dao.AbstractC6762b;
import com.chaoxing.core.dao.C6768h;
import com.chaoxing.core.dao.InterfaceC6764d;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.dao.C6828c;
import com.chaoxing.document.Book;
import java.util.List;
import p584ft.AbstractC33148h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SqliteShelfDao extends C6768h implements InterfaceC6834g {
    InterfaceC6831d bookDao;
    protected ContentResolver contentResolver;
    public static final String[] BOOK_SIMPLE_INFO_COLS = {"t_shelf._id", "completed", "classify"};
    public static final InterfaceC6764d<Book> BOOK_SIMPLE_INFO_MAPPER = new C6824a();
    public static final String[] BOOK_INFO_COLS = {"t_shelf._id", "title", "author", "bookType", "bookPath", "completed", "classify", "orderBy", "bookProtocol", "cover", "md5", "bookSource", "pageUrl", C6828c.e.f21307l, C6828c.e.f21308m, "startPage", "pageNum", "extras"};
    public static final InterfaceC6764d<Book> BOOK_INFO_MAPPER = new C6825b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.dao.SqliteShelfDao$a */
    public class C6824a extends AbstractC6762b<Book> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Book mo4261a(Cursor cursor) throws SQLiteException {
            Book book = new Book();
            book.ssid = cursor.getString(0);
            book.completed = cursor.getInt(1);
            book.classify = cursor.getString(2);
            book.bookProtocol = cursor.getString(3);
            return book;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.dao.SqliteShelfDao$b */
    public class C6825b extends AbstractC6762b<Book> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Book mo4261a(Cursor cursor) throws SQLiteException {
            Book book = new Book();
            book.ssid = cursor.getString(0);
            book.title = cursor.getString(1);
            book.author = cursor.getString(2);
            book.bookType = cursor.getInt(3);
            book.bookPath = cursor.getString(4);
            book.completed = cursor.getInt(5);
            book.classify = cursor.getString(6);
            int i11 = cursor.getInt(7);
            book.orderBy = i11;
            book.newOrderBy = i11;
            book.bookProtocol = cursor.getString(8);
            book.cover = cursor.getString(9);
            book.md5 = cursor.getString(10);
            book.book_source = cursor.getInt(11);
            book.pageUrl = cursor.getString(12);
            String string = cursor.getString(13);
            if (!TextUtils.isEmpty(string) && TextUtils.isDigitsOnly(string)) {
                book.downloadTime = Long.valueOf(string).longValue();
            }
            book.isImport = cursor.getInt(14);
            book.startPage = cursor.getInt(15);
            book.pageNum = cursor.getInt(16);
            book.extras = cursor.getString(17);
            return book;
        }
    }

    public boolean delete(String ssid) {
        this.bookDao.delete(ssid);
        return this.contentResolver.delete(Uri.withAppendedPath(AbstractC33148h.f127451v, String.valueOf(ssid)), null, null) > 0;
    }

    @Override // com.chaoxing.dao.InterfaceC6834g
    public boolean insert(Book book) {
        this.bookDao.insertIfNotExist(book);
        ContentValues contentValues = new ContentValues();
        contentValues.put("classify", book.classify);
        contentValues.put("_id", book.ssid);
        contentValues.put("completed", Integer.valueOf(book.completed));
        contentValues.put("bookProtocol", book.bookProtocol);
        int i11 = book.orderBy;
        if (i11 == 0) {
            contentValues.put("orderBy", Integer.valueOf(getMaxOrder() + 1));
        } else {
            contentValues.put("orderBy", Integer.valueOf(i11));
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        contentValues.put("insertTime", Long.valueOf(jCurrentTimeMillis));
        contentValues.put("updateTime", Long.valueOf(jCurrentTimeMillis));
        if (book.downloadTime > 0) {
            contentValues.put(C6828c.e.f21307l, book.downloadTime + "");
        }
        contentValues.put(C6828c.e.f21308m, Integer.valueOf(book.isImport));
        try {
            this.contentResolver.insert(AbstractC33148h.f127450u, contentValues);
            return true;
        } catch (IllegalArgumentException e11) {
            e11.printStackTrace();
            return false;
        }
    }

    @Override // com.chaoxing.dao.InterfaceC6834g
    public boolean isExist(String ssid) {
        Cursor cursorQuery = this.contentResolver.query(Uri.withAppendedPath(AbstractC33148h.f127451v, String.valueOf(ssid)), null, null, null, null);
        if (cursorQuery == null) {
            if (cursorQuery != null) {
            }
            return false;
        }
        try {
            return cursorQuery.moveToNext();
        } finally {
            cursorQuery.close();
        }
    }

    @Override // com.chaoxing.dao.InterfaceC6834g
    public void updateCompletedFlag(String ssid) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("completed", (Integer) 1);
        this.contentResolver.update(Uri.withAppendedPath(AbstractC33148h.f127451v, String.valueOf(ssid)), contentValues, null, null);
    }

    private int getMaxOrder() {
        Cursor cursorQuery = this.contentResolver.query(AbstractC33148h.f127450u, new String[]{"max(orderBy)"}, null, null, null);
        if (cursorQuery == null) {
            return 0;
        }
        cursorQuery.moveToFirst();
        int i11 = cursorQuery.getInt(cursorQuery.getColumnIndex("max(orderBy)"));
        cursorQuery.close();
        return i11;
    }

    @Override // com.chaoxing.dao.InterfaceC6834g
    public void changeClassify(String oldClassify, String newClassify) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("classify", newClassify);
        contentValues.put("updateTime", Long.valueOf(System.currentTimeMillis()));
        this.contentResolver.update(AbstractC33148h.f127450u, contentValues, "classify=?", new String[]{oldClassify});
    }

    @Override // com.chaoxing.dao.InterfaceC6834g
    public boolean deleteAllShelfBooks() {
        this.bookDao.deleteAllBooks();
        return this.contentResolver.delete(AbstractC33148h.f127450u, null, null) > 0;
    }

    @Override // com.chaoxing.dao.InterfaceC6834g
    public Book get(String ssid, InterfaceC6764d<Book> mapper) {
        return (Book) get(this.contentResolver.query(Uri.withAppendedPath(mapper == BOOK_SIMPLE_INFO_MAPPER ? AbstractC33148h.f127451v : AbstractC33148h.f127453x, String.valueOf(ssid)), null, null, null, null), mapper);
    }

    @Override // com.chaoxing.dao.InterfaceC6834g
    public List<Book> getAllshelfbooks() {
        return query(this.contentResolver.query(AbstractC33148h.f127452w, null, null, null, null), BOOK_INFO_MAPPER);
    }

    @Override // com.chaoxing.dao.InterfaceC6834g
    public List<Book> getBooksByClassify(String uuid, InterfaceC6764d<Book> mapper) {
        return query(this.contentResolver.query(mapper == BOOK_SIMPLE_INFO_MAPPER ? AbstractC33148h.f127450u : AbstractC33148h.f127452w, null, "classify=?", new String[]{uuid}, "orderBy desc"), mapper);
    }

    @Override // com.chaoxing.dao.InterfaceC6834g
    public List<Book> getBooksInClassifies(String[] uuids, InterfaceC6764d<Book> mapper) {
        Uri uri = mapper == BOOK_SIMPLE_INFO_MAPPER ? AbstractC33148h.f127450u : AbstractC33148h.f127452w;
        return query(this.contentResolver.query(uri, null, "classifyin (" + C6782k.m24744s(uuids, ",") + ")", null, "orderBy desc"), mapper);
    }

    @Override // com.chaoxing.dao.InterfaceC6834g
    public boolean insertShelfAddBook(Book book) {
        this.bookDao.insertIfNotExist(book);
        ContentValues contentValues = new ContentValues();
        contentValues.put("classify", book.classify);
        contentValues.put("_id", book.ssid);
        contentValues.put("completed", Integer.valueOf(book.completed));
        contentValues.put("bookProtocol", book.bookProtocol);
        int i11 = book.orderBy;
        if (i11 == 0) {
            contentValues.put("orderBy", Integer.valueOf(getMaxOrder() + 1));
        } else {
            contentValues.put("orderBy", Integer.valueOf(i11));
        }
        contentValues.put("insertTime", Long.valueOf(book.insertTime));
        contentValues.put("updateTime", Long.valueOf(book.updateTime));
        try {
            this.contentResolver.insert(AbstractC33148h.f127450u, contentValues);
            return true;
        } catch (IllegalArgumentException e11) {
            e11.printStackTrace();
            return false;
        }
    }

    public int update(Context context, String ssid, String bookProtocol, int completed) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("bookProtocol", bookProtocol);
        contentValues.put("completed", Integer.valueOf(completed));
        return this.contentResolver.update(Uri.withAppendedPath(AbstractC33148h.f127451v, ssid), contentValues, null, null);
    }

    @Override // com.chaoxing.dao.InterfaceC6834g
    public boolean updateBookProtocol(String ssid, String bookProtocol) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("bookProtocol", bookProtocol);
        return this.contentResolver.update(Uri.withAppendedPath(AbstractC33148h.f127451v, String.valueOf(ssid)), contentValues, null, null) > 0;
    }

    @Override // com.chaoxing.dao.InterfaceC6834g
    public void updateClassify(String ssid, String uuid) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("classify", uuid);
        contentValues.put("updateTime", Long.valueOf(System.currentTimeMillis()));
        this.contentResolver.update(Uri.withAppendedPath(AbstractC33148h.f127451v, String.valueOf(ssid)), contentValues, null, null);
    }

    @Override // com.chaoxing.dao.InterfaceC6834g
    public void updateLastestTime(String ssid) {
        String str = new String(System.currentTimeMillis() + "");
        ContentValues contentValues = new ContentValues();
        contentValues.put("updateTime", str);
        this.contentResolver.update(Uri.withAppendedPath(AbstractC33148h.f127451v, String.valueOf(ssid)), contentValues, null, null);
    }

    @Override // com.chaoxing.dao.InterfaceC6834g
    public void updateOrder(String ssid, int orderNo) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("orderBy", orderNo + "");
        contentValues.put("updateTime", Long.valueOf(System.currentTimeMillis()));
        this.contentResolver.update(Uri.withAppendedPath(AbstractC33148h.f127451v, String.valueOf(ssid)), contentValues, null, null);
    }

    public SqliteShelfDao(Context context) {
        this.contentResolver = context.getContentResolver();
        this.bookDao = new SqliteBookDao(context);
    }

    public boolean delete(String ssid, Context context) {
        if (this.contentResolver == null) {
            this.contentResolver = context.getContentResolver();
        }
        return this.contentResolver.delete(Uri.withAppendedPath(AbstractC33148h.f127451v, String.valueOf(ssid)), null, null) > 0;
    }

    @Override // com.chaoxing.dao.InterfaceC6834g
    public void updateCompletedFlag(String ssid, long downloadTime) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("completed", (Integer) 1);
        String str = "";
        if (downloadTime > 0) {
            str = downloadTime + "";
        }
        contentValues.put(C6828c.e.f21307l, str);
        this.contentResolver.update(Uri.withAppendedPath(AbstractC33148h.f127451v, String.valueOf(ssid)), contentValues, null, null);
    }

    @Override // com.chaoxing.dao.InterfaceC6834g
    public boolean isExist(String ssid, Context context) {
        Uri uriWithAppendedPath = Uri.withAppendedPath(AbstractC33148h.f127451v, String.valueOf(ssid));
        if (this.contentResolver == null) {
            this.contentResolver = context.getContentResolver();
        }
        Cursor cursorQuery = this.contentResolver.query(uriWithAppendedPath, null, null, null, null);
        if (cursorQuery == null) {
            if (cursorQuery != null) {
            }
            return false;
        }
        try {
            return cursorQuery.moveToNext();
        } finally {
            cursorQuery.close();
        }
    }

    @Override // com.chaoxing.dao.InterfaceC6834g
    public void updateCompletedFlag(String ssid, int flag) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("completed", Integer.valueOf(flag));
        this.contentResolver.update(Uri.withAppendedPath(AbstractC33148h.f127451v, String.valueOf(ssid)), contentValues, null, null);
    }

    @Override // com.chaoxing.dao.InterfaceC6834g
    public boolean insert(Book book, Context context) {
        if (this.bookDao == null) {
            this.bookDao = new SqliteBookDao(context);
        }
        this.bookDao.insertIfNotExist(book, context);
        ContentValues contentValues = new ContentValues();
        contentValues.put("classify", book.classify);
        contentValues.put("_id", book.ssid);
        contentValues.put("completed", Integer.valueOf(book.completed));
        contentValues.put("bookProtocol", book.bookProtocol);
        int i11 = book.orderBy;
        if (i11 == 0) {
            contentValues.put("orderBy", Integer.valueOf(getMaxOrder() + 1));
        } else {
            contentValues.put("orderBy", Integer.valueOf(i11));
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        contentValues.put("insertTime", Long.valueOf(jCurrentTimeMillis));
        contentValues.put("updateTime", Long.valueOf(jCurrentTimeMillis));
        try {
            this.contentResolver.insert(AbstractC33148h.f127450u, contentValues);
            return true;
        } catch (IllegalArgumentException e11) {
            e11.printStackTrace();
            return false;
        }
    }
}
