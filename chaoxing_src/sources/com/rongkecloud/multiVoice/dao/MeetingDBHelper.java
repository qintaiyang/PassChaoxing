package com.rongkecloud.multiVoice.dao;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import com.rongkecloud.sdkbase.RKCloudLog;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class MeetingDBHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "rkcloud_mutlimeeting_users";
    private static final int DATABASE_VERSION = 3;
    private static final String TAG = "MeetingDBHelper";
    private File dbFile;

    public MeetingDBHelper(Context context) {
        super(context, DATABASE_NAME, (SQLiteDatabase.CursorFactory) null, 3);
        this.dbFile = context.getDatabasePath(DATABASE_NAME);
        RKCloudLog.m121568i(TAG, "MeetingDBHelper()--db path  " + this.dbFile.getPath() + "---" + this.dbFile.toString());
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public SQLiteDatabase getWritableDatabase() {
        if (!this.dbFile.exists()) {
            return super.getWritableDatabase();
        }
        SQLiteDatabase sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(this.dbFile.toString(), null, 16);
        int version = sQLiteDatabaseOpenDatabase.getVersion();
        if (version == 3) {
            return sQLiteDatabaseOpenDatabase;
        }
        RKCloudLog.m121568i(TAG, String.format("getWritableDatabase() -- oldVersion: %d, newVersion: %d", Integer.valueOf(version), 3));
        if (version == 0) {
            onCreate(sQLiteDatabaseOpenDatabase);
        } else if (version <= 3) {
            onUpgrade(sQLiteDatabaseOpenDatabase, version, 3);
        }
        sQLiteDatabaseOpenDatabase.enableWriteAheadLogging();
        return sQLiteDatabaseOpenDatabase;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        try {
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, MeetingUserColumns.SQL_TABLE_CREATE);
            sQLiteDatabase.setVersion(3);
            RKCloudLog.m121568i(TAG, "onCreate()--create table success.");
            sQLiteDatabase.setTransactionSuccessful();
        } catch (Exception e11) {
            RKCloudLog.m121570w(TAG, "onCreate()--create table error, info=" + e11.getMessage());
        } finally {
            sQLiteDatabase.endTransaction();
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
        sQLiteDatabase.beginTransaction();
        try {
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, MeetingUserColumns.SQL_TABLE_DROP);
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, MeetingUserColumns.SQL_TABLE_CREATE);
            sQLiteDatabase.setVersion(3);
            RKCloudLog.m121568i(TAG, "updateDB()-- success.");
            sQLiteDatabase.setTransactionSuccessful();
        } catch (Exception e11) {
            RKCloudLog.m121570w(TAG, "updateDB()-- table error, info=" + e11.getMessage());
        } finally {
            sQLiteDatabase.endTransaction();
        }
    }
}
