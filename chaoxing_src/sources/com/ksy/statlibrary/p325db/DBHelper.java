package com.ksy.statlibrary.p325db;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class DBHelper extends SQLiteOpenHelper {
    private static final String SQL_CREATE_LOG = "CREATE TABLE IF NOT EXISTS log (id INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT, content TEXT DEFAULT \"\" ,uniqname TEXT DEFAULT \"\")";
    private static final String SQL_DROP_TABLE = "DROP TABLE IF EXISTS log";

    public DBHelper(Context context) {
        super(context, DBConstant.DB_NAME, (SQLiteDatabase.CursorFactory) null, 3);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
        if (!C0264s.m968a(sQLiteDatabase)) {
            sQLiteDatabase.execSQL(SQL_CREATE_LOG);
        } else {
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, SQL_CREATE_LOG);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) throws SQLException {
        if (!C0264s.m968a(sQLiteDatabase)) {
            sQLiteDatabase.execSQL(SQL_DROP_TABLE);
        } else {
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, SQL_DROP_TABLE);
        }
        onCreate(sQLiteDatabase);
    }
}
