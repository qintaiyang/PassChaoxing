package p584ft;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.activity.C0264s;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.dao.C6761a;
import com.chaoxing.dao.C6835h;
import com.chaoxing.reader.util.C23875a0;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.io.File;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: ft.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33159s {

    /* renamed from: a */
    public static final String f127484a = "user_data.db";

    /* renamed from: b */
    public static final int f127485b = 3;

    /* renamed from: c */
    public static final String f127486c = "cloud_settings";

    /* renamed from: d */
    public static final String f127487d = "note_cloud_log";

    /* renamed from: e */
    public static final String f127488e = "book_mark_cloud_log";

    /* renamed from: f */
    public static final String f127489f = "share_records";

    /* renamed from: g */
    public static final String f127490g = "read_settings";

    /* renamed from: h */
    public static final String f127491h = "db_version";

    /* renamed from: i */
    public static final String f127492i = "bookNote";

    /* renamed from: j */
    public static SQLiteDatabase f127493j;

    public C33159s(Context context) {
        f127493j = null;
    }

    /* renamed from: b */
    public static int m134699b(SQLiteDatabase db2) {
        int i11 = 0;
        try {
            Cursor cursorQuery = !C0264s.m968a(db2) ? db2.query("db_version", null, null, null, null, null, null) : NBSSQLiteInstrumentation.query(db2, "db_version", null, null, null, null, null, null);
            if (cursorQuery.getCount() > 0) {
                cursorQuery.moveToFirst();
                i11 = cursorQuery.getInt(cursorQuery.getColumnIndex("version"));
            }
            cursorQuery.close();
        } catch (Exception unused) {
        }
        return i11;
    }

    /* renamed from: a */
    public static synchronized void m134698a() {
        try {
            SQLiteDatabase sQLiteDatabase = f127493j;
            if (sQLiteDatabase == null) {
                return;
            }
            if (sQLiteDatabase.isOpen()) {
                f127493j.close();
            }
            f127493j = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: c */
    public static synchronized SQLiteDatabase m134700c() {
        boolean z11;
        try {
            if (f127493j == null) {
                File file = new File((AbstractC33148h.f127429M ? C23875a0.m96867j() : C23875a0.m96866i()) + "/" + f127484a);
                if (file.exists()) {
                    z11 = false;
                } else {
                    try {
                        file.createNewFile();
                    } catch (IOException e11) {
                        e11.printStackTrace();
                    }
                    z11 = true;
                }
                try {
                    SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(file, (SQLiteDatabase.CursorFactory) null);
                    f127493j = sQLiteDatabaseOpenOrCreateDatabase;
                    if (z11) {
                        m134701d();
                    } else if (m134699b(sQLiteDatabaseOpenOrCreateDatabase) < 3) {
                        m134705h();
                        m134704g(3);
                    }
                } catch (Exception e12) {
                    e12.printStackTrace();
                    return null;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f127493j;
    }

    /* renamed from: d */
    public static void m134701d() throws SQLException {
        if (f127493j == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C6761a.m24577f(f127493j, new C6835h.e(), null);
        C6761a.m24577f(f127493j, new C6835h.h(), null);
        C6761a.m24577f(f127493j, new C6835h.c(), null);
        C6761a.m24577f(f127493j, new C6835h.j(), null);
        C6761a.m24577f(f127493j, new C6835h.i(), null);
        C6761a.m24577f(f127493j, new C6835h.f(), null);
        C6761a.m24577f(f127493j, new C6835h.b(), null);
        C6761a.m24577f(f127493j, new C6835h.g(), null);
        C6761a.m24577f(f127493j, new C6835h.d(), null);
        m134702e(3, jCurrentTimeMillis);
        m134703f(jCurrentTimeMillis);
    }

    /* renamed from: g */
    public static void m134704g(int newVer) throws SQLException {
        if (f127493j == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            SQLiteDatabase sQLiteDatabase = f127493j;
            String str = "UPDATE db_version SET version=" + newVer + ", update_time=" + jCurrentTimeMillis + ";";
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, str);
            } else {
                sQLiteDatabase.execSQL(str);
            }
        } catch (SQLException unused) {
            C6335d.m22919d().mo22907e("UsersDbHelper", "update database version failed. newVer =" + newVer);
        }
    }

    /* renamed from: h */
    public static void m134705h() throws SQLException {
        if (C6761a.m24584m(f127493j, "cloud_settings")) {
            C6761a.m24574c(f127493j, new C6835h.e(), null);
        } else {
            C6761a.m24577f(f127493j, new C6835h.e(), null);
        }
        if (C6761a.m24584m(f127493j, "note_cloud_log")) {
            C6761a.m24574c(f127493j, new C6835h.h(), null);
        } else {
            C6761a.m24577f(f127493j, new C6835h.h(), null);
        }
        if (C6761a.m24584m(f127493j, "book_mark_cloud_log")) {
            C6761a.m24574c(f127493j, new C6835h.c(), null);
        } else {
            C6761a.m24577f(f127493j, new C6835h.c(), null);
        }
        if (C6761a.m24584m(f127493j, "share_records")) {
            C6761a.m24574c(f127493j, new C6835h.j(), null);
        } else {
            C6761a.m24577f(f127493j, new C6835h.j(), null);
        }
        if (C6761a.m24584m(f127493j, "read_settings")) {
            C6761a.m24574c(f127493j, new C6835h.i(), null);
        } else {
            C6761a.m24577f(f127493j, new C6835h.i(), null);
        }
        if (C6761a.m24584m(f127493j, "db_version")) {
            C6761a.m24574c(f127493j, new C6835h.f(), null);
        } else {
            C6761a.m24577f(f127493j, new C6835h.f(), null);
        }
        if (C6761a.m24584m(f127493j, "bookMark")) {
            C6761a.m24574c(f127493j, new C6835h.b(), null);
        } else {
            C6761a.m24577f(f127493j, new C6835h.b(), null);
        }
        if (C6761a.m24584m(f127493j, "bookFont")) {
            C6761a.m24574c(f127493j, new C6835h.g(), null);
        } else {
            C6761a.m24577f(f127493j, new C6835h.g(), null);
        }
        if (C6761a.m24584m(f127493j, "bookNote")) {
            C6761a.m24574c(f127493j, new C6835h.d(), null);
        } else {
            C6761a.m24577f(f127493j, new C6835h.d(), null);
        }
    }

    public C33159s() {
        f127493j = null;
    }

    /* renamed from: e */
    public static void m134702e(int version, long currentTime) throws SQLException {
        String str = String.format("INSERT INTO %s (version, remark, update_time) VALUES (%d, '', %d);", "db_version", Integer.valueOf(version), Long.valueOf(currentTime));
        SQLiteDatabase sQLiteDatabase = f127493j;
        if (!C0264s.m968a(sQLiteDatabase)) {
            sQLiteDatabase.execSQL(str);
        } else {
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, str);
        }
    }

    /* renamed from: f */
    public static void m134703f(long currentTime) throws SQLException {
        String str = String.format("INSERT INTO %s (fontTitle, fontName, fontDefault, insertTime, updateTime) VALUES ('黑体', 'simhei.ttf', 1, %d, %d);", "bookFont", Long.valueOf(currentTime), Long.valueOf(currentTime));
        SQLiteDatabase sQLiteDatabase = f127493j;
        if (!C0264s.m968a(sQLiteDatabase)) {
            sQLiteDatabase.execSQL(str);
        } else {
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, str);
        }
    }
}
