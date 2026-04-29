package com.chaoxing.bookshelf.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.bookshelf.dao.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6612b {

    /* renamed from: a */
    public C6611a f20473a;

    /* renamed from: a */
    public int m24020a(BookSync book) {
        SQLiteDatabase readableDatabase = this.f20473a.getReadableDatabase();
        try {
            try {
                String[] strArr = {book.getUid(), book.getSource() + "", book.getKey()};
                int iDelete = !C0264s.m968a(readableDatabase) ? readableDatabase.delete("tb_book_sync", "uid = ? AND source = ? AND key = ? ", strArr) : NBSSQLiteInstrumentation.delete(readableDatabase, "tb_book_sync", "uid = ? AND source = ? AND key = ? ", strArr);
                readableDatabase.close();
                return iDelete;
            } catch (Exception e11) {
                e11.printStackTrace();
                readableDatabase.close();
                return 0;
            }
        } catch (Throwable th2) {
            readableDatabase.close();
            throw th2;
        }
    }

    /* renamed from: b */
    public int m24021b(String uId) {
        SQLiteDatabase readableDatabase = this.f20473a.getReadableDatabase();
        try {
            try {
                String[] strArr = {uId};
                int iDelete = !C0264s.m968a(readableDatabase) ? readableDatabase.delete("tb_book_sync", "uid = ? ", strArr) : NBSSQLiteInstrumentation.delete(readableDatabase, "tb_book_sync", "uid = ? ", strArr);
                readableDatabase.close();
                return iDelete;
            } catch (Exception e11) {
                e11.printStackTrace();
                readableDatabase.close();
                return 0;
            }
        } catch (Throwable th2) {
            readableDatabase.close();
            throw th2;
        }
    }

    /* renamed from: c */
    public List<BookSync> m24022c() {
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase readableDatabase = this.f20473a.getReadableDatabase();
        Cursor cursorQuery = null;
        try {
            try {
                String[] strArr = C6622l.f20515g;
                cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("tb_book_sync", strArr, null, null, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, "tb_book_sync", strArr, null, null, null, null, null);
                while (cursorQuery.moveToNext()) {
                    BookSync bookSync = new BookSync();
                    bookSync.setUid(cursorQuery.getString(cursorQuery.getColumnIndex("uid")));
                    bookSync.setSource(cursorQuery.getInt(cursorQuery.getColumnIndex("source")));
                    bookSync.setOperate(cursorQuery.getInt(cursorQuery.getColumnIndex("operate")));
                    bookSync.setKey(cursorQuery.getString(cursorQuery.getColumnIndex("key")));
                    bookSync.setContent(cursorQuery.getString(cursorQuery.getColumnIndex("content")));
                    arrayList.add(bookSync);
                }
                cursorQuery.close();
                readableDatabase.close();
                return arrayList;
            } catch (Exception e11) {
                e11.printStackTrace();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                readableDatabase.close();
                return arrayList;
            }
        } catch (Throwable th2) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            readableDatabase.close();
            throw th2;
        }
    }

    /* renamed from: d */
    public List<BookSync> m24023d(String uId) {
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase readableDatabase = this.f20473a.getReadableDatabase();
        Cursor cursorQuery = null;
        try {
            try {
                String[] strArr = C6622l.f20515g;
                String[] strArr2 = {uId};
                cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("tb_book_sync", strArr, "uid = ? ", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, "tb_book_sync", strArr, "uid = ? ", strArr2, null, null, null);
                while (cursorQuery.moveToNext()) {
                    BookSync bookSync = new BookSync();
                    bookSync.setUid(cursorQuery.getString(cursorQuery.getColumnIndex("uid")));
                    bookSync.setSource(cursorQuery.getInt(cursorQuery.getColumnIndex("source")));
                    bookSync.setOperate(cursorQuery.getInt(cursorQuery.getColumnIndex("operate")));
                    bookSync.setKey(cursorQuery.getString(cursorQuery.getColumnIndex("key")));
                    bookSync.setContent(cursorQuery.getString(cursorQuery.getColumnIndex("content")));
                    arrayList.add(bookSync);
                }
                cursorQuery.close();
                readableDatabase.close();
                return arrayList;
            } catch (Exception e11) {
                e11.printStackTrace();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                readableDatabase.close();
                return arrayList;
            }
        } catch (Throwable th2) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            readableDatabase.close();
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b9  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public BookSync m24024e(String uId, int source, String key) throws Throwable {
        Throwable th2;
        Exception exc;
        Cursor cursor;
        Cursor cursorQuery;
        SQLiteDatabase readableDatabase = this.f20473a.getReadableDatabase();
        Cursor cursor2 = null;
        try {
            String[] strArr = C6622l.f20515g;
            String[] strArr2 = {uId, source + "", key};
            cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("tb_book_sync", strArr, "uid = ? AND source = ? AND key = ? ", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, "tb_book_sync", strArr, "uid = ? AND source = ? AND key = ? ", strArr2, null, null, null);
            try {
            } catch (Exception e11) {
                cursor = cursorQuery;
                exc = e11;
                try {
                    exc.printStackTrace();
                    if (cursor != null) {
                        cursor.close();
                    }
                    readableDatabase.close();
                    return null;
                } catch (Throwable th3) {
                    th2 = th3;
                    cursor2 = cursor;
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    readableDatabase.close();
                    throw th2;
                }
            } catch (Throwable th4) {
                cursor2 = cursorQuery;
                th2 = th4;
                if (cursor2 != null) {
                }
                readableDatabase.close();
                throw th2;
            }
        } catch (Exception e12) {
            exc = e12;
            cursor = null;
        } catch (Throwable th5) {
            th2 = th5;
        }
        if (!cursorQuery.moveToNext()) {
            cursorQuery.close();
            readableDatabase.close();
            return null;
        }
        BookSync bookSync = new BookSync();
        bookSync.setUid(cursorQuery.getString(cursorQuery.getColumnIndex("uid")));
        bookSync.setSource(cursorQuery.getInt(cursorQuery.getColumnIndex("source")));
        bookSync.setOperate(cursorQuery.getInt(cursorQuery.getColumnIndex("operate")));
        bookSync.setKey(cursorQuery.getString(cursorQuery.getColumnIndex("key")));
        bookSync.setContent(cursorQuery.getString(cursorQuery.getColumnIndex("content")));
        cursorQuery.close();
        readableDatabase.close();
        return bookSync;
    }

    /* renamed from: f */
    public long m24025f(BookSync book) {
        if (book == null) {
            return 0L;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("uid", book.getUid());
        contentValues.put("source", Integer.valueOf(book.getSource()));
        contentValues.put("operate", Integer.valueOf(book.getOperate()));
        contentValues.put("key", book.getKey());
        contentValues.put("content", book.getContent());
        SQLiteDatabase writableDatabase = this.f20473a.getWritableDatabase();
        try {
            try {
                long jInsert = !C0264s.m968a(writableDatabase) ? writableDatabase.insert("tb_book_sync", "uid", contentValues) : NBSSQLiteInstrumentation.insert(writableDatabase, "tb_book_sync", "uid", contentValues);
                writableDatabase.close();
                return jInsert;
            } catch (Exception e11) {
                e11.printStackTrace();
                writableDatabase.close();
                return 0L;
            }
        } catch (Throwable th2) {
            writableDatabase.close();
            throw th2;
        }
    }

    /* renamed from: g */
    public long m24026g(BookSync book) {
        if (book == null) {
            return 0L;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("uid", book.getUid());
        contentValues.put("source", Integer.valueOf(book.getSource()));
        contentValues.put("operate", Integer.valueOf(book.getOperate()));
        contentValues.put("key", book.getKey());
        contentValues.put("content", book.getContent());
        SQLiteDatabase writableDatabase = this.f20473a.getWritableDatabase();
        try {
            try {
                String[] strArr = {book.getUid(), book.getSource() + "", book.getKey()};
                long jUpdate = !C0264s.m968a(writableDatabase) ? writableDatabase.update("tb_book_sync", contentValues, "uid = ? AND source = ? AND key = ? ", strArr) : NBSSQLiteInstrumentation.update(writableDatabase, "tb_book_sync", contentValues, "uid = ? AND source = ? AND key = ? ", strArr);
                writableDatabase.close();
                return jUpdate;
            } catch (Exception e11) {
                e11.printStackTrace();
                writableDatabase.close();
                return 0L;
            }
        } catch (Throwable th2) {
            writableDatabase.close();
            throw th2;
        }
    }

    public C6612b(Context context) {
        this.f20473a = new C6611a(context);
    }
}
