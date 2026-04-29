package com.umeng.socialize.net.dplus.p464db;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import com.umeng.socialize.utils.SLog;
import com.umeng.socialize.utils.UmengText;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class StandardDBHelper extends SQLiteOpenHelper {

    /* renamed from: a */
    private static Context f120831a;

    /* renamed from: b */
    private String f120832b;

    public StandardDBHelper(Context context) {
        super(context, DBConfig.DB_NAME, (SQLiteDatabase.CursorFactory) null, 1);
        this.f120832b = null;
    }

    /* renamed from: a */
    private void m127165a(SQLiteDatabase sQLiteDatabase) throws SQLException {
        try {
            this.f120832b = "create table if not exists stats (Id integer primary key,_json TEXT)";
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "create table if not exists stats (Id integer primary key,_json TEXT)");
            } else {
                sQLiteDatabase.execSQL("create table if not exists stats (Id integer primary key,_json TEXT)");
            }
        } catch (SQLException e11) {
            SLog.error(UmengText.CACHE.CACHEFILE, e11);
        }
    }

    /* renamed from: b */
    private void m127166b(SQLiteDatabase sQLiteDatabase) throws SQLException {
        try {
            this.f120832b = "create table if not exists s_e (Id integer primary key,_json TEXT)";
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "create table if not exists s_e (Id integer primary key,_json TEXT)");
            } else {
                sQLiteDatabase.execSQL("create table if not exists s_e (Id integer primary key,_json TEXT)");
            }
        } catch (SQLException e11) {
            SLog.error(UmengText.CACHE.CACHEFILE, e11);
        }
    }

    /* renamed from: c */
    private void m127167c(SQLiteDatabase sQLiteDatabase) throws SQLException {
        try {
            this.f120832b = "create table if not exists auth (Id integer primary key,_json TEXT)";
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "create table if not exists auth (Id integer primary key,_json TEXT)");
            } else {
                sQLiteDatabase.execSQL("create table if not exists auth (Id integer primary key,_json TEXT)");
            }
        } catch (SQLException e11) {
            SLog.error(UmengText.CACHE.CACHEFILE, e11);
        }
    }

    /* renamed from: d */
    private void m127168d(SQLiteDatabase sQLiteDatabase) throws SQLException {
        try {
            this.f120832b = "create table if not exists userinfo (Id integer primary key,_json TEXT)";
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "create table if not exists userinfo (Id integer primary key,_json TEXT)");
            } else {
                sQLiteDatabase.execSQL("create table if not exists userinfo (Id integer primary key,_json TEXT)");
            }
        } catch (SQLException e11) {
            SLog.error(UmengText.CACHE.CACHEFILE, e11);
        }
    }

    /* renamed from: e */
    private void m127169e(SQLiteDatabase sQLiteDatabase) throws SQLException {
        try {
            this.f120832b = "create table if not exists dau (Id integer primary key,_json TEXT)";
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "create table if not exists dau (Id integer primary key,_json TEXT)");
            } else {
                sQLiteDatabase.execSQL("create table if not exists dau (Id integer primary key,_json TEXT)");
            }
        } catch (SQLException e11) {
            SLog.error(UmengText.CACHE.CACHEFILE, e11);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
        m127165a(sQLiteDatabase);
        m127166b(sQLiteDatabase);
        m127167c(sQLiteDatabase);
        m127168d(sQLiteDatabase);
        m127169e(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
    }
}
