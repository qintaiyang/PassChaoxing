package com.rongkecloud.chat.p437db;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import com.rongkecloud.chat.p437db.table.ChatRequests;
import com.rongkecloud.chat.p437db.table.ChatTableChatUsers;
import com.rongkecloud.chat.p437db.table.ChatTableChats;
import com.rongkecloud.chat.p437db.table.ChatTableChatsProperty;
import com.rongkecloud.chat.p437db.table.ChatTableDrafts;
import com.rongkecloud.chat.p437db.table.ChatTableMsgs;
import com.rongkecloud.sdkbase.RKCloudLog;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class DBHelper extends SQLiteOpenHelper {
    private static final int DATABASE_VERSION = 3;
    private static final String TAG = "DBHelper";
    private File dbFile;

    public DBHelper(Context context, String str) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, 3);
        this.dbFile = context.getDatabasePath(str);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public SQLiteDatabase getWritableDatabase() throws SQLException {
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

    /* JADX WARN: Removed duplicated region for block: B:51:0x00bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.database.sqlite.SQLiteOpenHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) throws SQLException {
        boolean z11;
        if (i11 != 1) {
            z11 = false;
            if (i11 == 2) {
            }
            sQLiteDatabase.beginTransaction();
            if (z11) {
                try {
                    try {
                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, String.format("ALTER TABLE %s ADD %s TEXT;", ChatTableChatUsers.TABLE_NAME, ChatTableChatUsers.USER_NICKNAME));
                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, String.format("ALTER TABLE %s ADD %s TEXT;", ChatTableChatUsers.TABLE_NAME, "excol_1"));
                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, String.format("ALTER TABLE %s ADD %s TEXT;", ChatTableChatUsers.TABLE_NAME, "excol_2"));
                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, String.format("ALTER TABLE %s ADD %s TEXT;", ChatTableChatUsers.TABLE_NAME, "excol_3"));
                    } catch (Exception e11) {
                        RKCloudLog.m121570w(TAG, String.format("onUpgrade--from %d to %d error, info=%s", Integer.valueOf(i11), Integer.valueOf(i12), e11.getMessage()));
                        e11.getStackTrace();
                        sQLiteDatabase.endTransaction();
                        return;
                    }
                } catch (Throwable th2) {
                    sQLiteDatabase.endTransaction();
                    throw th2;
                }
            }
            sQLiteDatabase.setVersion(i12);
            sQLiteDatabase.setTransactionSuccessful();
            sQLiteDatabase.endTransaction();
        }
        z11 = true;
        String str = ChatRequests.TABLE_CREATE;
        if (C0264s.m968a(sQLiteDatabase)) {
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, str);
        } else {
            sQLiteDatabase.execSQL(str);
        }
        String str2 = ChatTableChatsProperty.TABLE_CREATE;
        if (C0264s.m968a(sQLiteDatabase)) {
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, str2);
        } else {
            sQLiteDatabase.execSQL(str2);
        }
        String str3 = String.format("ALTER TABLE %s ADD %s TEXT;", ChatTableMsgs.TABLE_NAME, ChatTableMsgs.CUSTOM_RECEIPT);
        if (C0264s.m968a(sQLiteDatabase)) {
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, str3);
        } else {
            sQLiteDatabase.execSQL(str3);
        }
        String str4 = String.format("ALTER TABLE %s ADD %s TEXT;", ChatTableMsgs.TABLE_NAME, ChatTableMsgs.AT_USER);
        if (C0264s.m968a(sQLiteDatabase)) {
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, str4);
        } else {
            sQLiteDatabase.execSQL(str4);
        }
        String str5 = String.format("ALTER TABLE %s ADD %s INTEGER DEFAULT 0;", ChatTableMsgs.TABLE_NAME, ChatTableMsgs.SYN_SL);
        if (C0264s.m968a(sQLiteDatabase)) {
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, str5);
        } else {
            sQLiteDatabase.execSQL(str5);
        }
        String str6 = String.format("ALTER TABLE %s ADD %s INTEGER DEFAULT 0;", ChatTableMsgs.TABLE_NAME, ChatTableMsgs.DELETE);
        if (C0264s.m968a(sQLiteDatabase)) {
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, str6);
        } else {
            sQLiteDatabase.execSQL(str6);
        }
        String str7 = String.format("ALTER TABLE %s ADD %s INTEGER DEFAULT 0;", ChatTableMsgs.TABLE_NAME, ChatTableMsgs.IS_HISTORY);
        if (C0264s.m968a(sQLiteDatabase)) {
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, str7);
        } else {
            sQLiteDatabase.execSQL(str7);
        }
        sQLiteDatabase.beginTransaction();
        if (z11) {
        }
        sQLiteDatabase.setVersion(i12);
        sQLiteDatabase.setTransactionSuccessful();
        sQLiteDatabase.endTransaction();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        try {
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, ChatTableChats.TABLE_CREATE);
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, ChatTableChatUsers.TABLE_CREATE);
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, ChatTableMsgs.TABLE_CREATE);
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, ChatTableDrafts.TABLE_CREATE);
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, ChatRequests.TABLE_CREATE);
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, ChatTableChatsProperty.TABLE_CREATE);
            sQLiteDatabase.setVersion(3);
            sQLiteDatabase.setTransactionSuccessful();
            RKCloudLog.m121568i(TAG, "onCreate--create table success.");
        } catch (Exception e11) {
            RKCloudLog.m121570w(TAG, "onCreate--create table error, info=" + e11.getMessage());
            e11.getStackTrace();
        } finally {
            sQLiteDatabase.endTransaction();
        }
    }
}
