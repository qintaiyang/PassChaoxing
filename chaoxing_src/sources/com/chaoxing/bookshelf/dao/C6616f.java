package com.chaoxing.bookshelf.dao;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.dao.AbstractC6762b;
import com.chaoxing.core.dao.C6768h;
import com.chaoxing.core.dao.InterfaceC6764d;
import com.chaoxing.dao.InterfaceC6831d;
import com.chaoxing.dao.InterfaceC6833f;
import com.chaoxing.dao.SqliteBookDao;
import com.chaoxing.document.Book;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.bookshelf.dao.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6616f extends C6768h implements InterfaceC6833f {

    /* renamed from: c */
    public static final InterfaceC6764d<Book> f20484c = new a();

    /* renamed from: d */
    public static final String f20485d = C6616f.class.getSimpleName();

    /* renamed from: a */
    public ContentResolver f20486a;

    /* renamed from: b */
    public InterfaceC6831d f20487b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.dao.f$a */
    public class a extends AbstractC6762b<Book> {

        /* renamed from: a */
        public int f20488a = Integer.MAX_VALUE;

        /* renamed from: b */
        public int f20489b;

        /* renamed from: c */
        public int f20490c;

        /* renamed from: d */
        public int f20491d;

        /* renamed from: e */
        public int f20492e;

        /* renamed from: f */
        public int f20493f;

        /* renamed from: g */
        public int f20494g;

        /* renamed from: h */
        public int f20495h;

        /* renamed from: i */
        public int f20496i;

        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Book mo4261a(Cursor cursor) throws SQLiteException {
            if (this.f20488a == Integer.MAX_VALUE) {
                this.f20488a = cursor.getColumnIndex("_id");
                this.f20489b = cursor.getColumnIndex("bookType");
                this.f20490c = cursor.getColumnIndex("bookPath");
                this.f20491d = cursor.getColumnIndex("title");
                this.f20492e = cursor.getColumnIndex("author");
                this.f20493f = cursor.getColumnIndex("pageNum");
                this.f20494g = cursor.getColumnIndex("pageNo");
                this.f20495h = cursor.getColumnIndex("fromType");
                this.f20496i = cursor.getColumnIndex("extInfo");
            }
            Book book = new Book();
            book.ssid = cursor.getString(this.f20488a);
            book.bookType = cursor.getInt(this.f20489b);
            book.bookPath = cursor.getString(this.f20490c);
            book.title = cursor.getString(this.f20491d);
            book.author = cursor.getString(this.f20492e);
            book.pageNum = cursor.getInt(this.f20493f);
            book.pageNo = cursor.getInt(this.f20494g);
            book.fromType = cursor.getInt(this.f20495h);
            book.extInfo = cursor.getString(this.f20496i);
            return book;
        }
    }

    @Override // com.chaoxing.dao.InterfaceC6833f
    /* renamed from: d */
    public boolean mo24037d(String arg0, int arg1) {
        return false;
    }

    @Override // com.chaoxing.dao.InterfaceC6833f
    /* renamed from: a */
    public List<Book> mo24034a(int top2, InterfaceC6764d<Book> mapper) {
        Cursor cursorQuery = this.f20486a.query(Uri.withAppendedPath(C6618h.f20501g, top2 + ""), null, null, null, null);
        return (cursorQuery == null || mapper == null) ? new ArrayList() : query(cursorQuery, mapper);
    }

    @Override // com.chaoxing.dao.InterfaceC6833f
    /* renamed from: c */
    public List<Book> mo24036c(InterfaceC6764d<Book> mapper) {
        Cursor cursorQuery = this.f20486a.query(C6618h.f20500f, null, null, null, null);
        return cursorQuery != null ? query(cursorQuery, mapper) : new ArrayList();
    }

    @Override // com.chaoxing.dao.InterfaceC6833f
    public boolean delete(String ssid) {
        try {
            this.f20486a.delete(Uri.withAppendedPath(C6618h.f20500f, ssid + ""), "ssid=?", new String[]{ssid + ""});
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.chaoxing.dao.InterfaceC6833f
    /* renamed from: f */
    public boolean mo24039f() {
        try {
            this.f20486a.delete(C6618h.f20500f, null, null);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: g */
    public final ContentValues m24040g(Book book) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("ssid", book.getSsid());
        contentValues.put("pageType", Integer.valueOf(book.pageType));
        contentValues.put("pageNo", Integer.valueOf(book.pageNo));
        contentValues.put("fromType", Integer.valueOf(book.fromType));
        contentValues.put("extInfo", book.extInfo);
        contentValues.put("insertTime", Long.valueOf(book.insertTime));
        contentValues.put("updateTime", Long.valueOf(book.updateTime));
        return contentValues;
    }

    @Override // com.chaoxing.dao.InterfaceC6833f
    public Book get(String ssid, InterfaceC6764d<Book> mapper) {
        try {
            return (Book) get(this.f20486a.query(Uri.withAppendedPath(C6618h.f20500f, ssid + ""), null, "ssid=?", new String[]{ssid + ""}, null), mapper);
        } catch (Exception unused) {
            return null;
        }
    }

    public C6616f(Context context) {
        this.f20486a = context.getApplicationContext().getContentResolver();
        this.f20487b = new SqliteBookDao(context);
    }

    @Override // com.chaoxing.dao.InterfaceC6833f
    /* renamed from: b */
    public List<Book> mo24035b(InterfaceC6764d<Book> mapper) {
        List<Book> listMo24036c = mo24036c(mapper);
        if (listMo24036c.size() != 0) {
            for (int i11 = 0; i11 < listMo24036c.size(); i11++) {
                if (listMo24036c.get(i11).fromType == 1) {
                    listMo24036c.remove(listMo24036c.get(i11));
                }
            }
            if (listMo24036c.size() > 8) {
                return listMo24036c.subList(0, 8);
            }
            return listMo24036c;
        }
        return listMo24036c;
    }

    @Override // com.chaoxing.dao.InterfaceC6833f
    /* renamed from: e */
    public boolean mo24038e(Book book) {
        AbstractC6346o abstractC6346oM22919d = C6335d.m22919d();
        String str = f20485d;
        abstractC6346oM22919d.mo22910v(str, "----insertOrUpdate----");
        if (this.f20487b.exist(book.ssid)) {
            try {
                C6335d.m22919d().mo22910v(str, "-----BOOK_SIMPLE_INFO_MAPPER---");
                if (get(book.getSsid(), f20484c) == null) {
                    C6335d.m22919d().mo22910v(str, "-----*当增加一本新书的时候,将updateTime设置成InsertTime的值*--");
                    book.setInsertTime(System.currentTimeMillis());
                    book.setUpdateTime(book.getInsertTime());
                    this.f20486a.insert(C6618h.f20500f, m24040g(book));
                    return true;
                }
                C6335d.m22919d().mo22910v(str, "----(selectBook!!=null)---");
                book.setUpdateTime(System.currentTimeMillis());
                this.f20486a.update(C6618h.f20500f, m24040g(book), "ssid=?", new String[]{book.ssid + ""});
                return true;
            } catch (Exception unused) {
                return false;
            }
        }
        C6335d.m22919d().mo22910v(str, "------!bookDao.exist(book--");
        throw new IllegalArgumentException("No such book! (ssid=" + book.ssid + ")");
    }
}
