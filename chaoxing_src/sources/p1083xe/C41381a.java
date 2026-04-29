package p1083xe;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.activity.C0264s;
import com.chaoxing.mobile.bookmark.Bookmark;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: xe.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41381a extends SQLiteOpenHelper {

    /* renamed from: a */
    public static final String f150567a = "resbookmark.db";

    /* renamed from: b */
    public static final String f150568b = "bookmark";

    /* renamed from: c */
    public static final String f150569c = "_id";

    /* renamed from: d */
    public static final String f150570d = "id";

    /* renamed from: e */
    public static final String f150571e = "courseId";

    /* renamed from: f */
    public static final String f150572f = "chapterId";

    /* renamed from: g */
    public static final String f150573g = "courseName";

    /* renamed from: h */
    public static final String f150574h = "chapterName";

    /* renamed from: i */
    public static final String f150575i = "createTime";

    /* renamed from: j */
    public static final String f150576j = "content";

    /* renamed from: k */
    public static final String f150577k = "userPid";

    /* renamed from: l */
    public static final String f150578l = "path";

    /* renamed from: m */
    public static final String f150579m = "type";

    /* renamed from: n */
    public static final String f150580n = "courseUrl";

    /* renamed from: o */
    public static final String f150581o = "jsoninfo";

    /* renamed from: p */
    public static final int f150582p = 4;

    public C41381a(Context context) {
        super(context, f150567a, (SQLiteDatabase.CursorFactory) null, 4);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[SYNTHETIC] */
    /* renamed from: c0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bookmark m167632c0(String id2) throws Throwable {
        Exception exc;
        Cursor cursor;
        Throwable th2;
        Cursor cursorQuery;
        Bookmark bookmark;
        Cursor cursor2 = null;
        try {
            SQLiteDatabase readableDatabase = getReadableDatabase();
            String[] strArr = {id2};
            cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query(f150568b, null, "id=?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, f150568b, null, "id=?", strArr, null, null, null);
            try {
                bookmark = new Bookmark();
            } catch (Exception e11) {
                cursor = cursorQuery;
                exc = e11;
                try {
                    exc.printStackTrace();
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                } catch (Throwable th3) {
                    th2 = th3;
                    cursor2 = cursor;
                    if (cursor2 != null) {
                        throw th2;
                    }
                    cursor2.close();
                    throw th2;
                }
            } catch (Throwable th4) {
                th = th4;
                cursor2 = cursorQuery;
                th2 = th;
                if (cursor2 != null) {
                }
            }
        } catch (Exception e12) {
            exc = e12;
            cursor = null;
        } catch (Throwable th5) {
            th = th5;
        }
        if (!cursorQuery.moveToNext()) {
            cursorQuery.close();
            return null;
        }
        m167631a(cursorQuery, bookmark);
        cursorQuery.close();
        return bookmark;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase db2, int oldVersion, int newVersion) {
        if (oldVersion < 4) {
            m167637i0(db2);
        }
    }

    /* renamed from: a */
    public final void m167631a(Cursor query, Bookmark mark) {
        mark.setId(query.getString(query.getColumnIndex("id")));
        mark.setContent(query.getString(query.getColumnIndex("content")));
        mark.setChapterId(query.getString(query.getColumnIndex("chapterId")));
        mark.setChapterName(query.getString(query.getColumnIndex(f150574h)));
        mark.setInsertTime(query.getLong(query.getColumnIndex(f150575i)));
        mark.setCourseId(query.getString(query.getColumnIndex("courseId")));
        mark.setCourseName(query.getString(query.getColumnIndex("courseName")));
        mark.setPuid(query.getString(query.getColumnIndex(f150577k)));
        mark.setChapterUrl(query.getString(query.getColumnIndex("path")));
        mark.setSpecialUrl(query.getString(query.getColumnIndex(f150580n)));
        mark.setType(query.getInt(query.getColumnIndex("type")));
        mark.setJsonInfo(query.getString(query.getColumnIndex(f150581o)));
    }

    /* renamed from: f0 */
    public List<Bookmark> m167633f0() {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase readableDatabase = getReadableDatabase();
                cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query(f150568b, null, null, null, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, f150568b, null, null, null, null, null, null);
                while (cursorQuery.moveToNext()) {
                    Bookmark bookmark = new Bookmark();
                    m167631a(cursorQuery, bookmark);
                    arrayList.add(bookmark);
                }
                cursorQuery.close();
                return arrayList;
            } catch (Exception e11) {
                e11.printStackTrace();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return arrayList;
            }
        } catch (Throwable th2) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th2;
        }
    }

    /* renamed from: g */
    public final String m167634g() {
        return "create table " + f150568b + "(_id integer primary key autoincrement, id text,courseId text,chapterId text,courseName text," + f150574h + " text," + f150575i + " Long,content text,path text," + f150577k + " text," + f150580n + " text," + f150581o + " text,type integer)";
    }

    /* renamed from: i0 */
    public final void m167637i0(SQLiteDatabase db2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("id");
        sb2.append(",");
        sb2.append("courseId");
        sb2.append(",");
        sb2.append("chapterId");
        sb2.append(",");
        sb2.append("courseName");
        sb2.append(",");
        sb2.append(f150574h);
        sb2.append(",");
        sb2.append(f150575i);
        sb2.append(",");
        sb2.append("content");
        sb2.append(",");
        sb2.append(f150577k);
        sb2.append(",");
        sb2.append("path");
        sb2.append(",");
        sb2.append("type");
        sb2.append(",");
        sb2.append(f150580n);
        String str = "INSERT INTO bookmark(" + sb2.toString() + ") SELECT " + sb2.toString() + " FROM " + f150568b + "_temp";
        db2.beginTransaction();
        try {
            NBSSQLiteInstrumentation.execSQL(db2, "ALTER TABLE bookmark RENAME TO bookmark_temp");
            NBSSQLiteInstrumentation.execSQL(db2, m167634g());
            NBSSQLiteInstrumentation.execSQL(db2, str);
            NBSSQLiteInstrumentation.execSQL(db2, "DROP TABLE bookmark_temp");
            db2.setTransactionSuccessful();
        } catch (SQLException e11) {
            e11.printStackTrace();
        } finally {
            db2.endTransaction();
        }
    }

    /* renamed from: p */
    public final void m167641p(Bookmark mark, ContentValues values) {
        values.put("id", mark.getId());
        values.put("chapterId", mark.getChapterId());
        values.put(f150574h, mark.getChapterName());
        values.put("content", mark.getContent());
        values.put("courseId", mark.getCourseId());
        values.put("courseName", mark.getCourseName());
        values.put(f150575i, Long.valueOf(mark.getInsertTime()));
        values.put(f150577k, mark.getPuid());
        values.put("path", mark.getChapterUrl());
        values.put("type", Integer.valueOf(mark.getType()));
        values.put(f150580n, mark.getSpecialUrl());
        values.put(f150581o, mark.getJsonInfo());
    }

    /* renamed from: D */
    public Cursor m167630D(String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        SQLiteDatabase readableDatabase = getReadableDatabase();
        if (!C0264s.m968a(readableDatabase)) {
            return readableDatabase.query(f150568b, projection, selection, selectionArgs, null, null, null);
        }
        return NBSSQLiteInstrumentation.query(readableDatabase, f150568b, projection, selection, selectionArgs, null, null, null);
    }

    /* renamed from: h */
    public int m167635h(String id2) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        String[] strArr = {id2};
        if (!C0264s.m968a(writableDatabase)) {
            return writableDatabase.delete(f150568b, "id=?", strArr);
        }
        return NBSSQLiteInstrumentation.delete(writableDatabase, f150568b, "id=?", strArr);
    }

    /* renamed from: i */
    public int m167636i(String selection, String[] selectionArgs) {
        SQLiteDatabase readableDatabase = getReadableDatabase();
        if (!C0264s.m968a(readableDatabase)) {
            return readableDatabase.delete(f150568b, selection, selectionArgs);
        }
        return NBSSQLiteInstrumentation.delete(readableDatabase, f150568b, selection, selectionArgs);
    }

    /* renamed from: j */
    public int m167638j(String puid) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        String[] strArr = {puid};
        if (!C0264s.m968a(writableDatabase)) {
            return writableDatabase.delete(f150568b, "userPid=?", strArr);
        }
        return NBSSQLiteInstrumentation.delete(writableDatabase, f150568b, "userPid=?", strArr);
    }

    /* renamed from: l0 */
    public int m167639l0(ContentValues values, String selection, String[] selectionArgs) {
        SQLiteDatabase readableDatabase = getReadableDatabase();
        if (!C0264s.m968a(readableDatabase)) {
            return readableDatabase.update(f150568b, values, selection, selectionArgs);
        }
        return NBSSQLiteInstrumentation.update(readableDatabase, f150568b, values, selection, selectionArgs);
    }

    /* renamed from: m0 */
    public int m167640m0(Bookmark mark) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        m167641p(mark, contentValues);
        String[] strArr = {mark.getId() + ""};
        if (!C0264s.m968a(writableDatabase)) {
            return writableDatabase.update(f150568b, contentValues, "id=?", strArr);
        }
        return NBSSQLiteInstrumentation.update(writableDatabase, f150568b, contentValues, "id=?", strArr);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase db2) throws SQLException {
        String string = m167634g().toString();
        if (!C0264s.m968a(db2)) {
            db2.execSQL(string);
        } else {
            NBSSQLiteInstrumentation.execSQL(db2, string);
        }
    }

    /* renamed from: q */
    public int m167642q(ContentValues values) {
        long jInsert;
        SQLiteDatabase readableDatabase = getReadableDatabase();
        if (!C0264s.m968a(readableDatabase)) {
            jInsert = readableDatabase.insert(f150568b, null, values);
        } else {
            jInsert = NBSSQLiteInstrumentation.insert(readableDatabase, f150568b, null, values);
        }
        return (int) jInsert;
    }

    /* renamed from: v */
    public int m167643v(Bookmark bookmark) {
        long jInsert;
        SQLiteDatabase writableDatabase = getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        m167641p(bookmark, contentValues);
        if (!C0264s.m968a(writableDatabase)) {
            jInsert = writableDatabase.insert(f150568b, null, contentValues);
        } else {
            jInsert = NBSSQLiteInstrumentation.insert(writableDatabase, f150568b, null, contentValues);
        }
        return (int) jInsert;
    }
}
