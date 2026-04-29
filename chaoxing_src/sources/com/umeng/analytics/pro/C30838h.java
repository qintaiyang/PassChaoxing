package com.umeng.analytics.pro;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import com.umeng.analytics.pro.C30837g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.analytics.pro.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C30838h extends SQLiteOpenHelper {

    /* renamed from: b */
    private static Context f118467b;

    /* renamed from: a */
    private String f118468a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.pro.h$a */
    public static class a {

        /* renamed from: a */
        private static final C30838h f118469a = new C30838h(C30838h.f118467b, C30840j.m125642b(C30838h.f118467b), C30837g.f118401b, null, 2);

        private a() {
        }
    }

    /* renamed from: a */
    public static C30838h m125621a(Context context) {
        if (f118467b == null) {
            f118467b = context.getApplicationContext();
        }
        return a.f118469a;
    }

    private C30838h(Context context, String str, String str2, SQLiteDatabase.CursorFactory cursorFactory, int i11) {
        this(new C30835e(context, str), str2, cursorFactory, i11);
    }

    /* renamed from: b */
    private void m125625b(SQLiteDatabase sQLiteDatabase) throws SQLException {
        try {
            this.f118468a = "create table if not exists __et(id INTEGER primary key autoincrement, __i TEXT, __e TEXT, __s TEXT, __t INTEGER, __av TEXT, __vc TEXT)";
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "create table if not exists __et(id INTEGER primary key autoincrement, __i TEXT, __e TEXT, __s TEXT, __t INTEGER, __av TEXT, __vc TEXT)");
            } else {
                sQLiteDatabase.execSQL("create table if not exists __et(id INTEGER primary key autoincrement, __i TEXT, __e TEXT, __s TEXT, __t INTEGER, __av TEXT, __vc TEXT)");
            }
        } catch (SQLException unused) {
        }
    }

    /* renamed from: c */
    private void m125626c(SQLiteDatabase sQLiteDatabase) throws SQLException {
        try {
            this.f118468a = "create table if not exists __sd(id INTEGER primary key autoincrement, __ii TEXT unique, __a TEXT, __b TEXT, __c TEXT, __d TEXT, __e TEXT, __f TEXT, __g TEXT, __sp TEXT, __pp TEXT, __av TEXT, __vc TEXT)";
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "create table if not exists __sd(id INTEGER primary key autoincrement, __ii TEXT unique, __a TEXT, __b TEXT, __c TEXT, __d TEXT, __e TEXT, __f TEXT, __g TEXT, __sp TEXT, __pp TEXT, __av TEXT, __vc TEXT)");
            } else {
                sQLiteDatabase.execSQL("create table if not exists __sd(id INTEGER primary key autoincrement, __ii TEXT unique, __a TEXT, __b TEXT, __c TEXT, __d TEXT, __e TEXT, __f TEXT, __g TEXT, __sp TEXT, __pp TEXT, __av TEXT, __vc TEXT)");
            }
        } catch (SQLException unused) {
        }
    }

    /* renamed from: d */
    private void m125627d(SQLiteDatabase sQLiteDatabase) throws SQLException {
        try {
            this.f118468a = "create table if not exists __is(id INTEGER primary key autoincrement, __ii TEXT unique, __e TEXT, __sp TEXT, __pp TEXT, __av TEXT, __vc TEXT)";
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "create table if not exists __is(id INTEGER primary key autoincrement, __ii TEXT unique, __e TEXT, __sp TEXT, __pp TEXT, __av TEXT, __vc TEXT)");
            } else {
                sQLiteDatabase.execSQL("create table if not exists __is(id INTEGER primary key autoincrement, __ii TEXT unique, __e TEXT, __sp TEXT, __pp TEXT, __av TEXT, __vc TEXT)");
            }
        } catch (SQLException unused) {
        }
    }

    /* renamed from: e */
    private void m125628e(SQLiteDatabase sQLiteDatabase) throws SQLException {
        if (!C30840j.m125640a(sQLiteDatabase, C30837g.d.f118442a, "__av")) {
            C30840j.m125639a(sQLiteDatabase, C30837g.d.f118442a, "__sp", "TEXT");
            C30840j.m125639a(sQLiteDatabase, C30837g.d.f118442a, "__pp", "TEXT");
            C30840j.m125639a(sQLiteDatabase, C30837g.d.f118442a, "__av", "TEXT");
            C30840j.m125639a(sQLiteDatabase, C30837g.d.f118442a, "__vc", "TEXT");
        }
        if (!C30840j.m125640a(sQLiteDatabase, C30837g.b.f118416a, "__av")) {
            C30840j.m125639a(sQLiteDatabase, C30837g.b.f118416a, "__av", "TEXT");
            C30840j.m125639a(sQLiteDatabase, C30837g.b.f118416a, "__vc", "TEXT");
        }
        if (C30840j.m125640a(sQLiteDatabase, C30837g.a.f118405a, "__av")) {
            return;
        }
        C30840j.m125639a(sQLiteDatabase, C30837g.a.f118405a, "__av", "TEXT");
        C30840j.m125639a(sQLiteDatabase, C30837g.a.f118405a, "__vc", "TEXT");
    }

    /* renamed from: f */
    private void m125629f(SQLiteDatabase sQLiteDatabase) throws SQLException {
        m125623a(sQLiteDatabase, C30837g.d.f118442a);
        m125623a(sQLiteDatabase, C30837g.b.f118416a);
        m125623a(sQLiteDatabase, C30837g.a.f118405a);
        m125630a();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) throws SQLException {
        if (i12 <= i11 || i11 != 1) {
            return;
        }
        try {
            try {
                m125628e(sQLiteDatabase);
            } catch (Exception unused) {
                m125629f(sQLiteDatabase);
            }
        } catch (Exception unused2) {
            m125628e(sQLiteDatabase);
        }
    }

    private C30838h(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i11) {
        super(context, TextUtils.isEmpty(str) ? C30837g.f118401b : str, cursorFactory, i11);
        this.f118468a = null;
        m125630a();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            try {
                try {
                    sQLiteDatabase.beginTransaction();
                    m125626c(sQLiteDatabase);
                    m125627d(sQLiteDatabase);
                    m125625b(sQLiteDatabase);
                    m125622a(sQLiteDatabase);
                    sQLiteDatabase.setTransactionSuccessful();
                    sQLiteDatabase.endTransaction();
                } catch (Throwable unused) {
                }
            } catch (Throwable th2) {
                if (sQLiteDatabase != null) {
                    try {
                        sQLiteDatabase.endTransaction();
                    } catch (Throwable unused2) {
                    }
                }
                throw th2;
            }
        } catch (SQLiteDatabaseCorruptException unused3) {
            C30840j.m125638a(f118467b);
            if (sQLiteDatabase == null) {
                return;
            }
            sQLiteDatabase.endTransaction();
        } catch (Throwable unused4) {
            if (sQLiteDatabase == null) {
                return;
            }
            sQLiteDatabase.endTransaction();
        }
    }

    /* renamed from: a */
    public void m125630a() {
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (!C30840j.m125641a(C30837g.d.f118442a, writableDatabase)) {
                m125626c(writableDatabase);
            }
            if (!C30840j.m125641a(C30837g.c.f118429a, writableDatabase)) {
                m125627d(writableDatabase);
            }
            if (!C30840j.m125641a(C30837g.b.f118416a, writableDatabase)) {
                m125625b(writableDatabase);
            }
            if (C30840j.m125641a(C30837g.a.f118405a, writableDatabase)) {
                return;
            }
            m125622a(writableDatabase);
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    private void m125622a(SQLiteDatabase sQLiteDatabase) throws SQLException {
        try {
            this.f118468a = "create table if not exists __er(id INTEGER primary key autoincrement, __i TEXT, __a TEXT, __t INTEGER, __av TEXT, __vc TEXT)";
            if (!C0264s.m968a(sQLiteDatabase)) {
                sQLiteDatabase.execSQL("create table if not exists __er(id INTEGER primary key autoincrement, __i TEXT, __a TEXT, __t INTEGER, __av TEXT, __vc TEXT)");
            } else {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "create table if not exists __er(id INTEGER primary key autoincrement, __i TEXT, __a TEXT, __t INTEGER, __av TEXT, __vc TEXT)");
            }
        } catch (SQLException unused) {
        }
    }

    /* renamed from: a */
    private void m125623a(SQLiteDatabase sQLiteDatabase, String str) throws SQLException {
        try {
            String str2 = "DROP TABLE IF EXISTS " + str;
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, str2);
            } else {
                sQLiteDatabase.execSQL(str2);
            }
        } catch (SQLException unused) {
        }
    }
}
