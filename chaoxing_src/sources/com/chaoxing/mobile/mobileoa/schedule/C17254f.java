package com.chaoxing.mobile.mobileoa.schedule;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.mobileoa.schedule.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17254f extends SQLiteOpenHelper {

    /* renamed from: a */
    public static C17254f f61641a;

    public C17254f(Context context) {
        super(context, "Schedule_DB", (SQLiteDatabase.CursorFactory) null, 5);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase db2, int oldVersion, int newVersion) throws SQLException {
        if (oldVersion < 2) {
            if (C0264s.m968a(db2)) {
                NBSSQLiteInstrumentation.execSQL(db2, "alter table ScheduleTable add remindtime INTEGER");
            } else {
                db2.execSQL("alter table ScheduleTable add remindtime INTEGER");
            }
        }
        if (oldVersion < 3) {
            if (C0264s.m968a(db2)) {
                NBSSQLiteInstrumentation.execSQL(db2, "create table LabelTable (id  INTEGER PRIMARY KEY AUTOINCREMENT,labelname  TEXT,creattime INTEGER,account TEXT)");
            } else {
                db2.execSQL("create table LabelTable (id  INTEGER PRIMARY KEY AUTOINCREMENT,labelname  TEXT,creattime INTEGER,account TEXT)");
            }
            if (C0264s.m968a(db2)) {
                NBSSQLiteInstrumentation.execSQL(db2, "alter table ScheduleTable add lableId INTEGER DEFAULT 0");
            } else {
                db2.execSQL("alter table ScheduleTable add lableId INTEGER DEFAULT 0");
            }
            if (C0264s.m968a(db2)) {
                NBSSQLiteInstrumentation.execSQL(db2, "alter table ScheduleTable add typefrom INTEGER DEFAULT 0");
            } else {
                db2.execSQL("alter table ScheduleTable add typefrom INTEGER DEFAULT 0");
            }
            if (C0264s.m968a(db2)) {
                NBSSQLiteInstrumentation.execSQL(db2, "alter table ScheduleTable add attContent TEXT");
            } else {
                db2.execSQL("alter table ScheduleTable add attContent TEXT");
            }
        }
        if (oldVersion < 4) {
            if (C0264s.m968a(db2)) {
                NBSSQLiteInstrumentation.execSQL(db2, "alter table ScheduleTable add priorityname TEXT");
            } else {
                db2.execSQL("alter table ScheduleTable add priorityname TEXT");
            }
        }
        if (oldVersion < 5) {
            if (C0264s.m968a(db2)) {
                NBSSQLiteInstrumentation.execSQL(db2, "alter table ScheduleTable add prioritynew INTEGER DEFAULT 0");
            } else {
                db2.execSQL("alter table ScheduleTable add prioritynew INTEGER DEFAULT 0");
            }
            if (C0264s.m968a(db2)) {
                NBSSQLiteInstrumentation.execSQL(db2, "alter table ScheduleTable add sid INTEGER DEFAULT 0");
            } else {
                db2.execSQL("alter table ScheduleTable add sid INTEGER DEFAULT 0");
            }
            if (C0264s.m968a(db2)) {
                NBSSQLiteInstrumentation.execSQL(db2, "alter table LabelTable add sid INTEGER DEFAULT 0");
            } else {
                db2.execSQL("alter table LabelTable add sid INTEGER DEFAULT 0");
            }
            if (C0264s.m968a(db2)) {
                NBSSQLiteInstrumentation.execSQL(db2, "alter table LabelTable add doType INTEGER DEFAULT 1");
            } else {
                db2.execSQL("alter table LabelTable add doType INTEGER DEFAULT 1");
            }
            if (C0264s.m968a(db2)) {
                NBSSQLiteInstrumentation.execSQL(db2, "alter table ScheduleTable add doType INTEGER DEFAULT 1");
            } else {
                db2.execSQL("alter table ScheduleTable add doType INTEGER DEFAULT 1");
            }
        }
    }

    /* renamed from: a */
    public static C17254f m66789a(Context context) {
        if (f61641a == null) {
            synchronized (C17254f.class) {
                try {
                    if (f61641a == null) {
                        f61641a = new C17254f(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f61641a;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase db2) throws SQLException {
        if (!C0264s.m968a(db2)) {
            db2.execSQL("create table ScheduleTable (id  INTEGER PRIMARY KEY AUTOINCREMENT,remindState  INTEGER DEFAULT 0,creattime  INTEGER,happentime  INTEGER,remindtime  INTEGER,title  TEXT,content  TEXT,lable  TEXT,priority  INTEGER,donestate  INTEGER DEFAULT 0,readstate  INTEGER,repeattype  INTEGER,remindtype  INTEGER,orderposition  INTEGER,account TEXT)");
        } else {
            NBSSQLiteInstrumentation.execSQL(db2, "create table ScheduleTable (id  INTEGER PRIMARY KEY AUTOINCREMENT,remindState  INTEGER DEFAULT 0,creattime  INTEGER,happentime  INTEGER,remindtime  INTEGER,title  TEXT,content  TEXT,lable  TEXT,priority  INTEGER,donestate  INTEGER DEFAULT 0,readstate  INTEGER,repeattype  INTEGER,remindtype  INTEGER,orderposition  INTEGER,account TEXT)");
        }
        if (!C0264s.m968a(db2)) {
            db2.execSQL("create table RepeatTable (id  INTEGER PRIMARY KEY AUTOINCREMENT,type  INTEGER,time INTEGER)");
        } else {
            NBSSQLiteInstrumentation.execSQL(db2, "create table RepeatTable (id  INTEGER PRIMARY KEY AUTOINCREMENT,type  INTEGER,time INTEGER)");
        }
        if (!C0264s.m968a(db2)) {
            db2.execSQL("create table LabelTable (id  INTEGER PRIMARY KEY AUTOINCREMENT,labelname  TEXT,creattime INTEGER,account TEXT)");
        } else {
            NBSSQLiteInstrumentation.execSQL(db2, "create table LabelTable (id  INTEGER PRIMARY KEY AUTOINCREMENT,labelname  TEXT,creattime INTEGER,account TEXT)");
        }
        if (!C0264s.m968a(db2)) {
            db2.execSQL("alter table ScheduleTable add lableId INTEGER DEFAULT 0");
        } else {
            NBSSQLiteInstrumentation.execSQL(db2, "alter table ScheduleTable add lableId INTEGER DEFAULT 0");
        }
        if (!C0264s.m968a(db2)) {
            db2.execSQL("alter table ScheduleTable add typefrom INTEGER DEFAULT 0");
        } else {
            NBSSQLiteInstrumentation.execSQL(db2, "alter table ScheduleTable add typefrom INTEGER DEFAULT 0");
        }
        if (!C0264s.m968a(db2)) {
            db2.execSQL("alter table ScheduleTable add attContent TEXT");
        } else {
            NBSSQLiteInstrumentation.execSQL(db2, "alter table ScheduleTable add attContent TEXT");
        }
        if (!C0264s.m968a(db2)) {
            db2.execSQL("alter table ScheduleTable add priorityname TEXT");
        } else {
            NBSSQLiteInstrumentation.execSQL(db2, "alter table ScheduleTable add priorityname TEXT");
        }
        if (!C0264s.m968a(db2)) {
            db2.execSQL("alter table ScheduleTable add prioritynew INTEGER DEFAULT 0");
        } else {
            NBSSQLiteInstrumentation.execSQL(db2, "alter table ScheduleTable add prioritynew INTEGER DEFAULT 0");
        }
        if (!C0264s.m968a(db2)) {
            db2.execSQL("alter table ScheduleTable add sid INTEGER DEFAULT 0");
        } else {
            NBSSQLiteInstrumentation.execSQL(db2, "alter table ScheduleTable add sid INTEGER DEFAULT 0");
        }
        if (!C0264s.m968a(db2)) {
            db2.execSQL("alter table LabelTable add sid INTEGER DEFAULT 0");
        } else {
            NBSSQLiteInstrumentation.execSQL(db2, "alter table LabelTable add sid INTEGER DEFAULT 0");
        }
        if (!C0264s.m968a(db2)) {
            db2.execSQL("alter table LabelTable add doType INTEGER DEFAULT 1");
        } else {
            NBSSQLiteInstrumentation.execSQL(db2, "alter table LabelTable add doType INTEGER DEFAULT 1");
        }
        if (!C0264s.m968a(db2)) {
            db2.execSQL("alter table ScheduleTable add doType INTEGER DEFAULT 1");
        } else {
            NBSSQLiteInstrumentation.execSQL(db2, "alter table ScheduleTable add doType INTEGER DEFAULT 1");
        }
    }
}
