package com.umeng.analytics.pro;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import com.umeng.commonsdk.debug.UMRTLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.analytics.pro.bv */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30779bv extends SQLiteOpenHelper {

    /* renamed from: b */
    private static final Object f118097b = new Object();

    /* renamed from: c */
    private static C30779bv f118098c = null;

    /* renamed from: d */
    private static final String f118099d = "CREATE TABLE IF NOT EXISTS stf(_id INTEGER PRIMARY KEY AUTOINCREMENT, _tp TEXT, _hd TEXT, _bd TEXT, _ts TEXT, _uuid TEXT, _re1 TEXT, _re2 TEXT)";

    /* renamed from: e */
    private static final String f118100e = "DROP TABLE IF EXISTS stf";

    /* renamed from: f */
    private static final String f118101f = "DELETE FROM stf WHERE _id IN( SELECT _id FROM stf ORDER BY _id LIMIT 1)";

    /* renamed from: a */
    private final Context f118102a;

    /* renamed from: a */
    public static final int m125368a() {
        return 1;
    }

    /* renamed from: b */
    private void m125371b(SQLiteDatabase sQLiteDatabase) throws SQLException {
        try {
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, f118099d);
            } else {
                sQLiteDatabase.execSQL(f118099d);
            }
        } catch (SQLiteDatabaseCorruptException unused) {
            m125370a(sQLiteDatabase);
        } catch (Throwable th2) {
            UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> [有状态]创建二级缓存数据库失败: " + th2.getMessage());
        }
    }

    /* renamed from: a */
    public static C30779bv m125369a(Context context) {
        C30779bv c30779bv;
        synchronized (f118097b) {
            try {
                if (f118098c == null) {
                    f118098c = new C30779bv(context, C30781bx.f118110b, null, 1);
                }
                c30779bv = f118098c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c30779bv;
    }

    private C30779bv(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i11) {
        super(context, str, cursorFactory, i11);
        this.f118102a = context;
    }

    /* renamed from: d */
    private void m125372d() {
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (writableDatabase != null && writableDatabase.isOpen()) {
                try {
                    NBSSQLiteInstrumentation.execSQL(writableDatabase, f118101f);
                } catch (Throwable unused) {
                }
                writableDatabase.close();
            }
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: c */
    public boolean m125380c() {
        if (!m125379b(C30781bx.f118111c)) {
            return true;
        }
        return false;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
        m125371b(sQLiteDatabase);
    }

    /* renamed from: b */
    public void m125378b() {
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (writableDatabase == null || !writableDatabase.isOpen()) {
                return;
            }
            writableDatabase.close();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private void m125370a(SQLiteDatabase sQLiteDatabase) throws SQLException {
        try {
            if (!C0264s.m968a(sQLiteDatabase)) {
                sQLiteDatabase.execSQL(f118100e);
            } else {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, f118100e);
            }
            if (!C0264s.m968a(sQLiteDatabase)) {
                sQLiteDatabase.execSQL(f118099d);
            } else {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, f118099d);
            }
        } catch (SQLException unused) {
        }
    }

    /* renamed from: b */
    public boolean m125379b(String str) {
        SQLiteDatabase writableDatabase;
        Cursor cursorQuery = null;
        try {
            writableDatabase = getWritableDatabase();
            if (writableDatabase != null) {
                try {
                    if (writableDatabase.isOpen()) {
                        cursorQuery = NBSSQLiteInstrumentation.query(writableDatabase, str, null, null, null, null, null, null, null);
                    }
                } catch (Throwable unused) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    if (writableDatabase == null) {
                        return false;
                    }
                    writableDatabase.close();
                    return false;
                }
            }
            if (cursorQuery != null) {
                if (cursorQuery.getCount() > 0) {
                    cursorQuery.close();
                    if (writableDatabase != null) {
                        writableDatabase.close();
                    }
                    return true;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            if (writableDatabase == null) {
                return false;
            }
        } catch (Throwable unused2) {
            writableDatabase = null;
        }
        writableDatabase.close();
        return false;
    }

    /* renamed from: a */
    public void m125375a(String str, ContentValues contentValues) {
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (writableDatabase == null || !writableDatabase.isOpen()) {
                return;
            }
            try {
                writableDatabase.beginTransaction();
                NBSSQLiteInstrumentation.insert(writableDatabase, str, null, contentValues);
                writableDatabase.setTransactionSuccessful();
                UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> [有状态]插入二级缓存数据记录 成功。");
            } catch (Throwable unused) {
            }
            writableDatabase.endTransaction();
            writableDatabase.close();
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: a */
    public void m125377a(String str, String str2, String[] strArr) {
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (writableDatabase == null || !writableDatabase.isOpen()) {
                return;
            }
            try {
                writableDatabase.beginTransaction();
                NBSSQLiteInstrumentation.delete(writableDatabase, str, str2, strArr);
                writableDatabase.setTransactionSuccessful();
            } catch (Throwable unused) {
            }
            writableDatabase.endTransaction();
            writableDatabase.close();
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: a */
    public C30780bw m125374a(String str) {
        Cursor cursorM125373a;
        C30780bw c30780bw = null;
        try {
            cursorM125373a = m125373a(str, new String[]{C30781bx.f118117i, C30781bx.f118113e, C30781bx.f118114f, C30781bx.f118115g, C30781bx.f118118j, C30781bx.f118119k}, null, null, null, null, null, "1");
            if (cursorM125373a != null) {
                try {
                    if (cursorM125373a.moveToFirst()) {
                        C30780bw c30780bw2 = new C30780bw();
                        try {
                            c30780bw2.f118103a = cursorM125373a.getString(0);
                            c30780bw2.f118104b = cursorM125373a.getString(1);
                            String string = cursorM125373a.getString(2);
                            String string2 = cursorM125373a.getString(3);
                            c30780bw2.f118105c = C30841k.m125646a(this.f118102a).m125672d(string);
                            c30780bw2.f118106d = C30841k.m125646a(this.f118102a).m125672d(string2);
                            c30780bw2.f118107e = cursorM125373a.getString(4);
                            c30780bw2.f118108f = cursorM125373a.getString(5);
                            c30780bw = c30780bw2;
                        } catch (Throwable unused) {
                            c30780bw = c30780bw2;
                            try {
                                m125372d();
                                if (cursorM125373a != null) {
                                    cursorM125373a.close();
                                }
                                return c30780bw;
                            } finally {
                                if (cursorM125373a != null) {
                                    cursorM125373a.close();
                                }
                            }
                        }
                    }
                } catch (Throwable unused2) {
                }
            }
            return c30780bw;
        } catch (Throwable unused3) {
            cursorM125373a = null;
        }
    }

    /* renamed from: a */
    public void m125376a(String str, String str2) {
        m125377a(str, "_uuid=?", new String[]{str2});
    }

    /* renamed from: a */
    public Cursor m125373a(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6) {
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (writableDatabase == null || !writableDatabase.isOpen()) {
                return null;
            }
            return NBSSQLiteInstrumentation.query(writableDatabase, str, strArr, str2, strArr2, str3, str4, str5, str6);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
    }
}
