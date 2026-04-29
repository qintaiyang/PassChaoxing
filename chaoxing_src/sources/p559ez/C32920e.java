package p559ez;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.SparseArray;
import androidx.activity.C0264s;
import androidx.annotation.NonNull;
import com.liulishuo.okdownload.core.exception.SQLiteException;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: ez.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C32920e extends SQLiteOpenHelper {

    /* renamed from: a */
    public static final String f126845a = "okdownload-breakpoint.db";

    /* renamed from: b */
    public static final int f126846b = 3;

    /* renamed from: c */
    public static final String f126847c = "okdownloadResponseFilename";

    /* renamed from: d */
    public static final String f126848d = "breakpoint";

    /* renamed from: e */
    public static final String f126849e = "block";

    /* renamed from: f */
    public static final String f126850f = "taskFileDirty";

    public C32920e(Context context) {
        super(context, f126845a, (SQLiteDatabase.CursorFactory) null, 3);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) throws SQLException {
        if (i11 == 1 && i12 == 2) {
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS okdownloadResponseFilename( url VARCHAR NOT NULL PRIMARY KEY, filename VARCHAR NOT NULL)");
            } else {
                sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS okdownloadResponseFilename( url VARCHAR NOT NULL PRIMARY KEY, filename VARCHAR NOT NULL)");
            }
        }
        if (i11 <= 2) {
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS taskFileDirty( id INTEGER PRIMARY KEY)");
            } else {
                sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS taskFileDirty( id INTEGER PRIMARY KEY)");
            }
        }
    }

    /* renamed from: D */
    public static ContentValues m133903D(int i11, int i12, @NonNull C32916a c32916a) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(InterfaceC32921f.f126858h, Integer.valueOf(i11));
        contentValues.put(InterfaceC32921f.f126859i, Integer.valueOf(i12));
        contentValues.put(InterfaceC32921f.f126860j, Long.valueOf(c32916a.m133863f()));
        contentValues.put(InterfaceC32921f.f126861k, Long.valueOf(c32916a.m133859b()));
        contentValues.put(InterfaceC32921f.f126862l, Long.valueOf(c32916a.m133860c()));
        return contentValues;
    }

    /* renamed from: c0 */
    public static ContentValues m133904c0(@NonNull C32918c c32918c) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(c32918c.f126829a));
        contentValues.put("url", c32918c.m133884n());
        contentValues.put(InterfaceC32921f.f126853c, c32918c.m133877g());
        contentValues.put(InterfaceC32921f.f126854d, c32918c.f126832d.getAbsolutePath());
        contentValues.put("filename", c32918c.m133879i());
        contentValues.put(InterfaceC32921f.f126856f, Integer.valueOf(c32918c.m133889s() ? 1 : 0));
        contentValues.put("chunked", Integer.valueOf(c32918c.m133885o() ? 1 : 0));
        return contentValues;
    }

    /* renamed from: f0 */
    public void m133906f0(@NonNull C32918c c32918c, int i11, long j11) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(InterfaceC32921f.f126862l, Long.valueOf(j11));
        SQLiteDatabase writableDatabase = getWritableDatabase();
        String[] strArr = {Integer.toString(c32918c.f126829a), Integer.toString(i11)};
        if (C0264s.m968a(writableDatabase)) {
            NBSSQLiteInstrumentation.update(writableDatabase, f126849e, contentValues, "breakpoint_id = ? AND block_index = ?", strArr);
        } else {
            writableDatabase.update(f126849e, contentValues, "breakpoint_id = ? AND block_index = ?", strArr);
        }
    }

    /* renamed from: g */
    public List<Integer> m133907g() {
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = null;
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            cursorRawQuery = !C0264s.m968a(writableDatabase) ? writableDatabase.rawQuery("SELECT * FROM taskFileDirty", null) : NBSSQLiteInstrumentation.rawQuery(writableDatabase, "SELECT * FROM taskFileDirty", null);
            while (cursorRawQuery.moveToNext()) {
                arrayList.add(Integer.valueOf(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("id"))));
            }
            cursorRawQuery.close();
            return arrayList;
        } catch (Throwable th2) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th2;
        }
    }

    /* renamed from: a */
    public void m133905a(@NonNull C32918c c32918c) throws IOException {
        long jInsert;
        long jInsert2;
        int iM133876f = c32918c.m133876f();
        SQLiteDatabase writableDatabase = getWritableDatabase();
        for (int i11 = 0; i11 < iM133876f; i11++) {
            C32916a c32916aM133875e = c32918c.m133875e(i11);
            ContentValues contentValuesM133903D = m133903D(c32918c.f126829a, i11, c32916aM133875e);
            if (!C0264s.m968a(writableDatabase)) {
                jInsert2 = writableDatabase.insert(f126849e, null, contentValuesM133903D);
            } else {
                jInsert2 = NBSSQLiteInstrumentation.insert(writableDatabase, f126849e, null, contentValuesM133903D);
            }
            if (jInsert2 == -1) {
                throw new SQLiteException("insert block " + c32916aM133875e + " failed!");
            }
        }
        ContentValues contentValuesM133904c0 = m133904c0(c32918c);
        if (!C0264s.m968a(writableDatabase)) {
            jInsert = writableDatabase.insert(f126848d, null, contentValuesM133904c0);
        } else {
            jInsert = NBSSQLiteInstrumentation.insert(writableDatabase, f126848d, null, contentValuesM133904c0);
        }
        if (jInsert != -1) {
            return;
        }
        throw new SQLiteException("insert info " + c32918c + " failed!");
    }

    /* renamed from: h */
    public HashMap<String, String> m133908h() {
        Cursor cursorRawQuery;
        SQLiteDatabase writableDatabase = getWritableDatabase();
        HashMap<String, String> map = new HashMap<>();
        Cursor cursor = null;
        try {
            if (!C0264s.m968a(writableDatabase)) {
                cursorRawQuery = writableDatabase.rawQuery("SELECT * FROM okdownloadResponseFilename", null);
            } else {
                cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(writableDatabase, "SELECT * FROM okdownloadResponseFilename", null);
            }
            cursor = cursorRawQuery;
            while (cursor.moveToNext()) {
                map.put(cursor.getString(cursor.getColumnIndex("url")), cursor.getString(cursor.getColumnIndex("filename")));
            }
            cursor.close();
            return map;
        } catch (Throwable th2) {
            if (cursor != null) {
                cursor.close();
            }
            throw th2;
        }
    }

    /* renamed from: i */
    public SparseArray<C32918c> m133909i() throws Throwable {
        Cursor cursor;
        Cursor cursorRawQuery;
        Cursor cursorRawQuery2;
        SQLiteDatabase writableDatabase = getWritableDatabase();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Cursor cursor2 = null;
        try {
            if (!C0264s.m968a(writableDatabase)) {
                cursorRawQuery = writableDatabase.rawQuery("SELECT * FROM breakpoint", null);
            } else {
                cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(writableDatabase, "SELECT * FROM breakpoint", null);
            }
            while (cursorRawQuery.moveToNext()) {
                try {
                    arrayList.add(new C32919d(cursorRawQuery));
                } catch (Throwable th2) {
                    th = th2;
                    cursor = cursor2;
                    cursor2 = cursorRawQuery;
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (!C0264s.m968a(writableDatabase)) {
                cursorRawQuery2 = writableDatabase.rawQuery("SELECT * FROM block", null);
            } else {
                cursorRawQuery2 = NBSSQLiteInstrumentation.rawQuery(writableDatabase, "SELECT * FROM block", null);
            }
            cursor2 = cursorRawQuery2;
            while (cursor2.moveToNext()) {
                arrayList2.add(new C32917b(cursor2));
            }
            cursorRawQuery.close();
            cursor2.close();
            SparseArray<C32918c> sparseArray = new SparseArray<>();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C32918c c32918cM133902h = ((C32919d) it.next()).m133902h();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    C32917b c32917b = (C32917b) it2.next();
                    if (c32917b.m133866a() == c32918cM133902h.f126829a) {
                        c32918cM133902h.m133871a(c32917b.m133870e());
                        it2.remove();
                    }
                }
                sparseArray.put(c32918cM133902h.f126829a, c32918cM133902h);
            }
            return sparseArray;
        } catch (Throwable th3) {
            th = th3;
            cursor = null;
        }
    }

    /* renamed from: i0 */
    public void m133910i0(@NonNull String str, @NonNull String str2) {
        Cursor cursorRawQuery;
        SQLiteDatabase writableDatabase = getWritableDatabase();
        ContentValues contentValues = new ContentValues(2);
        contentValues.put("url", str);
        contentValues.put("filename", str2);
        synchronized (str.intern()) {
            Cursor cursor = null;
            try {
                try {
                    String[] strArr = {str};
                    if (!C0264s.m968a(writableDatabase)) {
                        cursorRawQuery = writableDatabase.rawQuery("SELECT filename FROM okdownloadResponseFilename WHERE url = ?", strArr);
                    } else {
                        cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(writableDatabase, "SELECT filename FROM okdownloadResponseFilename WHERE url = ?", strArr);
                    }
                    try {
                        if (cursorRawQuery.moveToFirst()) {
                            if (!str2.equals(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("filename")))) {
                                if (!C0264s.m968a(writableDatabase)) {
                                    writableDatabase.replace(f126847c, null, contentValues);
                                } else {
                                    NBSSQLiteInstrumentation.replace(writableDatabase, f126847c, null, contentValues);
                                }
                            }
                        } else if (!C0264s.m968a(writableDatabase)) {
                            writableDatabase.insert(f126847c, null, contentValues);
                        } else {
                            NBSSQLiteInstrumentation.insert(writableDatabase, f126847c, null, contentValues);
                        }
                        cursorRawQuery.close();
                    } catch (Throwable th2) {
                        cursor = cursorRawQuery;
                        th = th2;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                } finally {
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    /* renamed from: j */
    public void m133911j(int i11) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        String[] strArr = {String.valueOf(i11)};
        if (!C0264s.m968a(writableDatabase)) {
            writableDatabase.delete(f126850f, "id = ?", strArr);
        } else {
            NBSSQLiteInstrumentation.delete(writableDatabase, f126850f, "id = ?", strArr);
        }
    }

    /* renamed from: l0 */
    public void m133912l0(@NonNull C32918c c32918c) throws IOException {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.beginTransaction();
        Cursor cursorRawQuery = null;
        try {
            SQLiteDatabase writableDatabase2 = getWritableDatabase();
            String str = "SELECT id FROM breakpoint WHERE id =" + c32918c.f126829a + " LIMIT 1";
            if (!C0264s.m968a(writableDatabase2)) {
                cursorRawQuery = writableDatabase2.rawQuery(str, null);
            } else {
                cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(writableDatabase2, str, null);
            }
            if (cursorRawQuery.moveToNext()) {
                m133915v(c32918c.f126829a);
                m133905a(c32918c);
                writableDatabase.setTransactionSuccessful();
            }
            cursorRawQuery.close();
            writableDatabase.endTransaction();
        } catch (Throwable th2) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            writableDatabase.endTransaction();
            throw th2;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
        if (!C0264s.m968a(sQLiteDatabase)) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS breakpoint( id INTEGER PRIMARY KEY, url VARCHAR NOT NULL, etag VARCHAR, parent_path VARCHAR NOT NULL, filename VARCHAR, task_only_parent_path TINYINT(1) DEFAULT 0, chunked TINYINT(1) DEFAULT 0)");
        } else {
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS breakpoint( id INTEGER PRIMARY KEY, url VARCHAR NOT NULL, etag VARCHAR, parent_path VARCHAR NOT NULL, filename VARCHAR, task_only_parent_path TINYINT(1) DEFAULT 0, chunked TINYINT(1) DEFAULT 0)");
        }
        if (!C0264s.m968a(sQLiteDatabase)) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS block( id INTEGER PRIMARY KEY AUTOINCREMENT, breakpoint_id INTEGER, block_index INTEGER, start_offset INTEGER, content_length INTEGER, current_offset INTEGER)");
        } else {
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS block( id INTEGER PRIMARY KEY AUTOINCREMENT, breakpoint_id INTEGER, block_index INTEGER, start_offset INTEGER, content_length INTEGER, current_offset INTEGER)");
        }
        if (!C0264s.m968a(sQLiteDatabase)) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS okdownloadResponseFilename( url VARCHAR NOT NULL PRIMARY KEY, filename VARCHAR NOT NULL)");
        } else {
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS okdownloadResponseFilename( url VARCHAR NOT NULL PRIMARY KEY, filename VARCHAR NOT NULL)");
        }
        if (!C0264s.m968a(sQLiteDatabase)) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS taskFileDirty( id INTEGER PRIMARY KEY)");
        } else {
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS taskFileDirty( id INTEGER PRIMARY KEY)");
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        super.onOpen(sQLiteDatabase);
        setWriteAheadLoggingEnabled(true);
    }

    /* renamed from: p */
    public void m133913p(int i11) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        ContentValues contentValues = new ContentValues(1);
        contentValues.put("id", Integer.valueOf(i11));
        if (!C0264s.m968a(writableDatabase)) {
            writableDatabase.insert(f126850f, null, contentValues);
        } else {
            NBSSQLiteInstrumentation.insert(writableDatabase, f126850f, null, contentValues);
        }
    }

    /* renamed from: q */
    public void m133914q(int i11) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        String[] strArr = {String.valueOf(i11)};
        if (!C0264s.m968a(writableDatabase)) {
            writableDatabase.delete(f126849e, "breakpoint_id = ?", strArr);
        } else {
            NBSSQLiteInstrumentation.delete(writableDatabase, f126849e, "breakpoint_id = ?", strArr);
        }
    }

    /* renamed from: v */
    public void m133915v(int i11) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        String[] strArr = {String.valueOf(i11)};
        if (!C0264s.m968a(writableDatabase)) {
            writableDatabase.delete(f126848d, "id = ?", strArr);
        } else {
            NBSSQLiteInstrumentation.delete(writableDatabase, f126848d, "id = ?", strArr);
        }
        m133914q(i11);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
    }
}
