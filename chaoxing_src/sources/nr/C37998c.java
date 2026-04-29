package nr;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: nr.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C37998c extends SQLiteOpenHelper {
    public C37998c(Context context) {
        super(context, "RemindDB", (SQLiteDatabase.CursorFactory) null, 8);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) throws SQLException {
        if (i11 < 2) {
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "create table RemindTable (remindId  INTEGER PRIMARY KEY AUTOINCREMENT,remindContent  text,createTime  INTEGER,happenTime  INTEGER,remindTime INTEGER)");
            } else {
                sQLiteDatabase.execSQL("create table RemindTable (remindId  INTEGER PRIMARY KEY AUTOINCREMENT,remindContent  text,createTime  INTEGER,happenTime  INTEGER,remindTime INTEGER)");
            }
        }
        if (i11 < 3) {
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "alter table RemindTable add isRead INTEGER  default 1");
            } else {
                sQLiteDatabase.execSQL("alter table RemindTable add isRead INTEGER  default 1");
            }
        }
        if (i11 < 4) {
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "alter table RemindTable add noteJsonString text");
            } else {
                sQLiteDatabase.execSQL("alter table RemindTable add noteJsonString text");
            }
        }
        if (i11 < 5) {
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "alter table RemindTable add redFlag INTEGER  default 0");
            } else {
                sQLiteDatabase.execSQL("alter table RemindTable add redFlag INTEGER  default 0");
            }
        }
        if (i11 < 6) {
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "alter table RemindTable add account text");
            } else {
                sQLiteDatabase.execSQL("alter table RemindTable add account text");
            }
        }
        if (i11 < 7) {
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "alter table RemindTable add needNoti INTEGER  default 0");
            } else {
                sQLiteDatabase.execSQL("alter table RemindTable add needNoti INTEGER  default 0");
            }
        }
        if (i11 < 8) {
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "create table imageAttTable (imageId  INTEGER PRIMARY KEY AUTOINCREMENT,reminderId  INTEGER,position  INTEGER,localUrl  text,romoteUrl  text)");
            } else {
                sQLiteDatabase.execSQL("create table imageAttTable (imageId  INTEGER PRIMARY KEY AUTOINCREMENT,reminderId  INTEGER,position  INTEGER,localUrl  text,romoteUrl  text)");
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
        if (!C0264s.m968a(sQLiteDatabase)) {
            sQLiteDatabase.execSQL("create table RemindTable (remindId  INTEGER PRIMARY KEY AUTOINCREMENT,remindContent  text,createTime  INTEGER,happenTime  INTEGER,remindTime INTEGER)");
        } else {
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "create table RemindTable (remindId  INTEGER PRIMARY KEY AUTOINCREMENT,remindContent  text,createTime  INTEGER,happenTime  INTEGER,remindTime INTEGER)");
        }
        if (!C0264s.m968a(sQLiteDatabase)) {
            sQLiteDatabase.execSQL("alter table RemindTable add isRead INTEGER  default 1");
        } else {
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "alter table RemindTable add isRead INTEGER  default 1");
        }
        if (!C0264s.m968a(sQLiteDatabase)) {
            sQLiteDatabase.execSQL("alter table RemindTable add noteJsonString text");
        } else {
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "alter table RemindTable add noteJsonString text");
        }
        if (!C0264s.m968a(sQLiteDatabase)) {
            sQLiteDatabase.execSQL("alter table RemindTable add redFlag INTEGER  default 0");
        } else {
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "alter table RemindTable add redFlag INTEGER  default 0");
        }
        if (!C0264s.m968a(sQLiteDatabase)) {
            sQLiteDatabase.execSQL("alter table RemindTable add account text");
        } else {
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "alter table RemindTable add account text");
        }
        if (!C0264s.m968a(sQLiteDatabase)) {
            sQLiteDatabase.execSQL("alter table RemindTable add needNoti INTEGER  default 0");
        } else {
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "alter table RemindTable add needNoti INTEGER  default 0");
        }
        if (!C0264s.m968a(sQLiteDatabase)) {
            sQLiteDatabase.execSQL("create table imageAttTable (imageId  INTEGER PRIMARY KEY AUTOINCREMENT,reminderId  INTEGER,position  INTEGER,localUrl  text,romoteUrl  text)");
        } else {
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "create table imageAttTable (imageId  INTEGER PRIMARY KEY AUTOINCREMENT,reminderId  INTEGER,position  INTEGER,localUrl  text,romoteUrl  text)");
        }
    }
}
