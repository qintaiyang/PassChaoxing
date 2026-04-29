package com.rongkecloud.p435av.p436db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import com.rongkecloud.p435av.p436db.table.AVBlacklistColumns;
import com.rongkecloud.p435av.p436db.table.AVCallLogColumns;
import com.rongkecloud.sdkbase.RKCloudLog;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class AVDBHelper extends SQLiteOpenHelper {
    private static final int DATABASE_VERSION = 1;
    private static final String TAG = "AVDBHelper";
    private File dbFile;

    public AVDBHelper(Context context, String str) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, 1);
        this.dbFile = context.getDatabasePath(str);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public SQLiteDatabase getWritableDatabase() {
        if (!this.dbFile.exists()) {
            return super.getWritableDatabase();
        }
        SQLiteDatabase sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(this.dbFile.toString(), null, 16);
        int version = sQLiteDatabaseOpenDatabase.getVersion();
        if (version == 1) {
            return sQLiteDatabaseOpenDatabase;
        }
        RKCloudLog.m121568i(TAG, String.format("getWritableDatabase() -- oldVersion: %d, newVersion: %d", Integer.valueOf(version), 1));
        if (version == 0) {
            onCreate(sQLiteDatabaseOpenDatabase);
        } else if (version <= 1) {
            onUpgrade(sQLiteDatabaseOpenDatabase, version, 1);
        }
        sQLiteDatabaseOpenDatabase.enableWriteAheadLogging();
        return sQLiteDatabaseOpenDatabase;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        try {
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, AVBlacklistColumns.SQL_TABLE_CREATE);
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, AVCallLogColumns.SQL_TABLE_CREATE);
            sQLiteDatabase.setVersion(1);
            sQLiteDatabase.setTransactionSuccessful();
            RKCloudLog.m121568i(TAG, "onCreate()--create table success.");
        } catch (Exception e11) {
            RKCloudLog.m121570w(TAG, "onCreate()--create table error, info=" + e11.getMessage());
        } finally {
            sQLiteDatabase.endTransaction();
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
    }
}
