package com.chaoxing.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.activity.C0264s;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.document.BookNote;
import com.chaoxing.reader.document.WordInfo;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.ArrayList;
import p584ft.C33159s;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.dao.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6826a {

    /* renamed from: a */
    public Context f21236a;

    /* renamed from: b */
    public ArrayList<BookNote> f21237b;

    /* renamed from: f */
    public BookNote m24989f(String bookId, int fileId, WordInfo firstWordInfo, WordInfo lastWordInfo) {
        String str = "select * from bookNote where bookId = ? and fileId = ? and ((bcontentID = ? and boffset = ?) or ( econtentID = ? and eoffset = ?))";
        SQLiteDatabase sQLiteDatabaseM134700c = C33159s.m134700c();
        BookNote bookNote = null;
        if (sQLiteDatabaseM134700c != null) {
            String[] strArr = {bookId, fileId + "", firstWordInfo.contentID + "", firstWordInfo.offset + "", lastWordInfo.contentID + "", lastWordInfo.offset + ""};
            Cursor cursorRawQuery = !C0264s.m968a(sQLiteDatabaseM134700c) ? sQLiteDatabaseM134700c.rawQuery(str, strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM134700c, str, strArr);
            if (cursorRawQuery != null && cursorRawQuery.getCount() > 0) {
                while (cursorRawQuery.moveToNext()) {
                    bookNote = new BookNote();
                    String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("bookID"));
                    int i11 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("fileID"));
                    int i12 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("bcontentID"));
                    int i13 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("econtentID"));
                    int i14 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("boffset"));
                    int i15 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("eoffset"));
                    int i16 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("type"));
                    String string2 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("note"));
                    int i17 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("color"));
                    long j11 = cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("date"));
                    long j12 = cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("time"));
                    bookNote.setBookId(string);
                    bookNote.setFileId(i11);
                    bookNote.setbContentId(i12);
                    bookNote.seteContentId(i13);
                    bookNote.setbOffset(i14);
                    bookNote.seteOffset(i15);
                    bookNote.setDate(j11);
                    bookNote.setTime(j12);
                    bookNote.setNote(string2);
                    bookNote.setColor(i17);
                    bookNote.setType(i16);
                }
                cursorRawQuery.close();
            }
        }
        return bookNote;
    }

    /* renamed from: h */
    public long m24991h(BookNote bookNote) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("bookID", bookNote.getBookId());
        contentValues.put("fileID", Integer.valueOf(bookNote.getFileId()));
        contentValues.put("bcontentID", Integer.valueOf(bookNote.getbContentId()));
        contentValues.put("econtentID", Integer.valueOf(bookNote.geteContentId()));
        contentValues.put("boffset", Integer.valueOf(bookNote.getbOffset()));
        contentValues.put("eoffset", Integer.valueOf(bookNote.geteOffset()));
        contentValues.put("type", Integer.valueOf(bookNote.getType()));
        contentValues.put("color", Integer.valueOf(bookNote.getColor()));
        contentValues.put("time", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("date", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("note", bookNote.getNote());
        SQLiteDatabase sQLiteDatabaseM134700c = C33159s.m134700c();
        if (sQLiteDatabaseM134700c == null) {
            return -1L;
        }
        long jInsert = !C0264s.m968a(sQLiteDatabaseM134700c) ? sQLiteDatabaseM134700c.insert("bookNote", null, contentValues) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM134700c, "bookNote", null, contentValues);
        C6335d.m22919d().mo22905d("bookNoteManager", "insert success " + jInsert);
        return jInsert;
    }

    /* renamed from: i */
    public long m24992i(String bookId, int fileId, int bContentId, int eContentId, int bOffset, int eOffset, String note, int type, int color) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("bookID", bookId);
        contentValues.put("fileID", Integer.valueOf(fileId));
        contentValues.put("bcontentID", Integer.valueOf(bContentId));
        contentValues.put("econtentID", Integer.valueOf(eContentId));
        contentValues.put("boffset", Integer.valueOf(bOffset));
        contentValues.put("eoffset", Integer.valueOf(eOffset));
        contentValues.put("type", Integer.valueOf(type));
        contentValues.put("color", Integer.valueOf(color));
        contentValues.put("time", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("date", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("note", note);
        SQLiteDatabase sQLiteDatabaseM134700c = C33159s.m134700c();
        long jInsert = !C0264s.m968a(sQLiteDatabaseM134700c) ? sQLiteDatabaseM134700c.insert("bookNote", null, contentValues) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM134700c, "bookNote", null, contentValues);
        C6335d.m22919d().mo22905d("bookNoteManager", "insert success");
        return jInsert;
    }

    public C6826a(Context context) {
        this.f21236a = context;
    }

    /* renamed from: a */
    public int m24984a(String bookId) {
        SQLiteDatabase sQLiteDatabaseM134700c = C33159s.m134700c();
        if (sQLiteDatabaseM134700c != null) {
            String[] strArr = {bookId};
            if (!C0264s.m968a(sQLiteDatabaseM134700c)) {
                return sQLiteDatabaseM134700c.delete("bookNote", "bookId = ?", strArr);
            }
            return NBSSQLiteInstrumentation.delete(sQLiteDatabaseM134700c, "bookNote", "bookId = ?", strArr);
        }
        return -1;
    }

    /* renamed from: b */
    public int m24985b(BookNote bookNote) {
        SQLiteDatabase sQLiteDatabaseM134700c = C33159s.m134700c();
        if (sQLiteDatabaseM134700c != null) {
            String[] strArr = {bookNote.getBookId(), String.valueOf(bookNote.getFileId()), String.valueOf(bookNote.getbContentId()), String.valueOf(bookNote.geteContentId()), String.valueOf(bookNote.getbOffset()), String.valueOf(bookNote.geteOffset())};
            if (!C0264s.m968a(sQLiteDatabaseM134700c)) {
                return sQLiteDatabaseM134700c.delete("bookNote", "bookId = ? and fileId = ? and bcontentID = ? and econtentID = ? and boffset = ? and eoffset = ?", strArr);
            }
            return NBSSQLiteInstrumentation.delete(sQLiteDatabaseM134700c, "bookNote", "bookId = ? and fileId = ? and bcontentID = ? and econtentID = ? and boffset = ? and eoffset = ?", strArr);
        }
        return 0;
    }

    /* renamed from: c */
    public int m24986c(String bookId, int fileId, int bContentId, int eContentId, int bOffset, int eOffset) {
        SQLiteDatabase sQLiteDatabaseM134700c = C33159s.m134700c();
        if (sQLiteDatabaseM134700c != null) {
            String[] strArr = {bookId, String.valueOf(fileId), String.valueOf(bContentId), String.valueOf(eContentId), String.valueOf(bOffset), String.valueOf(eOffset)};
            if (!C0264s.m968a(sQLiteDatabaseM134700c)) {
                return sQLiteDatabaseM134700c.delete("bookNote", "bookId = ? and fileId = ? and bcontentID = ? and econtentID = ? and boffset = ? and eoffset = ?", strArr);
            }
            return NBSSQLiteInstrumentation.delete(sQLiteDatabaseM134700c, "bookNote", "bookId = ? and fileId = ? and bcontentID = ? and econtentID = ? and boffset = ? and eoffset = ?", strArr);
        }
        return 0;
    }

    /* renamed from: d */
    public int m24987d(String bookId, int fileId, WordInfo firstWordInfo, WordInfo lastWordInfo) {
        int iDelete;
        int iDelete2;
        SQLiteDatabase sQLiteDatabaseM134700c = C33159s.m134700c();
        if (sQLiteDatabaseM134700c != null) {
            String[] strArr = {bookId, String.valueOf(fileId), String.valueOf(firstWordInfo.contentID), String.valueOf(lastWordInfo.contentID), String.valueOf(firstWordInfo.offset), String.valueOf(lastWordInfo.offset)};
            if (!C0264s.m968a(sQLiteDatabaseM134700c)) {
                iDelete = sQLiteDatabaseM134700c.delete("bookNote", "bookId = ? and fileId = ? and bcontentID = ? and econtentID = ? and boffset = ? and eoffset = ?", strArr);
            } else {
                iDelete = NBSSQLiteInstrumentation.delete(sQLiteDatabaseM134700c, "bookNote", "bookId = ? and fileId = ? and bcontentID = ? and econtentID = ? and boffset = ? and eoffset = ?", strArr);
            }
            if (iDelete <= 0) {
                String[] strArr2 = {bookId, String.valueOf(fileId), String.valueOf(firstWordInfo.contentID), String.valueOf(firstWordInfo.offset)};
                if (!C0264s.m968a(sQLiteDatabaseM134700c)) {
                    iDelete2 = sQLiteDatabaseM134700c.delete("bookNote", "bookId = ? and fileId = ? and bcontentID = ?  and boffset = ? ", strArr2);
                } else {
                    iDelete2 = NBSSQLiteInstrumentation.delete(sQLiteDatabaseM134700c, "bookNote", "bookId = ? and fileId = ? and bcontentID = ?  and boffset = ? ", strArr2);
                }
                if (iDelete2 <= 0) {
                    String[] strArr3 = {bookId, String.valueOf(fileId), String.valueOf(lastWordInfo.contentID), String.valueOf(lastWordInfo.offset)};
                    if (!C0264s.m968a(sQLiteDatabaseM134700c)) {
                        return sQLiteDatabaseM134700c.delete("bookNote", "bookId = ? and fileId = ? and econtentID = ?  and eoffset = ? ", strArr3);
                    }
                    return NBSSQLiteInstrumentation.delete(sQLiteDatabaseM134700c, "bookNote", "bookId = ? and fileId = ? and econtentID = ?  and eoffset = ? ", strArr3);
                }
                return iDelete2;
            }
            return iDelete;
        }
        return 0;
    }

    /* renamed from: e */
    public ArrayList<BookNote> m24988e(String bookId) {
        Cursor cursorRawQuery;
        SQLiteDatabase sQLiteDatabaseM134700c = C33159s.m134700c();
        if (sQLiteDatabaseM134700c != null) {
            String[] strArr = {bookId};
            if (!C0264s.m968a(sQLiteDatabaseM134700c)) {
                cursorRawQuery = sQLiteDatabaseM134700c.rawQuery("select * from bookNote where bookID= ? order by fileID asc , date desc", strArr);
            } else {
                cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM134700c, "select * from bookNote where bookID= ? order by fileID asc , date desc", strArr);
            }
            ArrayList<BookNote> arrayList = new ArrayList<>();
            this.f21237b = arrayList;
            arrayList.clear();
            if (cursorRawQuery != null && cursorRawQuery.getCount() > 0) {
                while (cursorRawQuery.moveToNext()) {
                    BookNote bookNote = new BookNote();
                    String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("bookID"));
                    int i11 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("fileID"));
                    int i12 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("bcontentID"));
                    int i13 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("econtentID"));
                    int i14 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("boffset"));
                    int i15 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("eoffset"));
                    int i16 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("type"));
                    String string2 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("note"));
                    int i17 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("color"));
                    long j11 = cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("date"));
                    long j12 = cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("time"));
                    bookNote.setBookId(string);
                    bookNote.setFileId(i11);
                    bookNote.setbContentId(i12);
                    bookNote.seteContentId(i13);
                    bookNote.setbOffset(i14);
                    bookNote.seteOffset(i15);
                    bookNote.setDate(j11);
                    bookNote.setTime(j12);
                    bookNote.setNote(string2);
                    bookNote.setColor(i17);
                    bookNote.setType(i16);
                    this.f21237b.add(bookNote);
                }
                cursorRawQuery.close();
            }
        }
        return this.f21237b;
    }

    /* renamed from: g */
    public ArrayList<BookNote> m24990g(String bookId, int fileId) {
        Cursor cursorRawQuery;
        SQLiteDatabase sQLiteDatabaseM134700c = C33159s.m134700c();
        if (sQLiteDatabaseM134700c != null) {
            String[] strArr = {bookId, fileId + ""};
            if (!C0264s.m968a(sQLiteDatabaseM134700c)) {
                cursorRawQuery = sQLiteDatabaseM134700c.rawQuery("select * from bookNote where bookID= ? and fileID = ?", strArr);
            } else {
                cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM134700c, "select * from bookNote where bookID= ? and fileID = ?", strArr);
            }
            ArrayList<BookNote> arrayList = new ArrayList<>();
            this.f21237b = arrayList;
            arrayList.clear();
            if (cursorRawQuery != null && cursorRawQuery.getCount() > 0) {
                while (cursorRawQuery.moveToNext()) {
                    BookNote bookNote = new BookNote();
                    String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("bookID"));
                    int i11 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("fileID"));
                    int i12 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("bcontentID"));
                    int i13 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("econtentID"));
                    int i14 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("boffset"));
                    int i15 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("eoffset"));
                    int i16 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("type"));
                    String string2 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("note"));
                    int i17 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("color"));
                    long j11 = cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("date"));
                    long j12 = cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("time"));
                    bookNote.setBookId(string);
                    bookNote.setFileId(i11);
                    bookNote.setbContentId(i12);
                    bookNote.seteContentId(i13);
                    bookNote.setbOffset(i14);
                    bookNote.seteOffset(i15);
                    bookNote.setDate(j11);
                    bookNote.setTime(j12);
                    bookNote.setNote(string2);
                    bookNote.setColor(i17);
                    bookNote.setType(i16);
                    this.f21237b.add(bookNote);
                }
                cursorRawQuery.close();
            }
        }
        return this.f21237b;
    }
}
