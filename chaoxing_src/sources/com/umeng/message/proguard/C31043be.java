package com.umeng.message.proguard;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import com.umeng.message.common.UPLog;
import com.umeng.message.component.UmengMessageProvider;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.be */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31043be extends SQLiteOpenHelper {
    public C31043be(Context context) {
        super(context, "MsgLogStore.db", (SQLiteDatabase.CursorFactory) null, 8);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
        if (i11 <= 5) {
            try {
                if (UmengMessageProvider.m126630a(sQLiteDatabase, "MsgLogStore")) {
                    if (C0264s.m968a(sQLiteDatabase)) {
                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "ALTER TABLE MsgLogStore ADD COLUMN pa varchar");
                    } else {
                        sQLiteDatabase.execSQL("ALTER TABLE MsgLogStore ADD COLUMN pa varchar");
                    }
                }
            } catch (Throwable th2) {
                UPLog.m126625e("MessageProvider", th2);
                return;
            }
        }
        if (i11 <= 6 && UmengMessageProvider.m126630a(sQLiteDatabase, "InAppLogStore")) {
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "ALTER TABLE InAppLogStore ADD COLUMN NumCustom Integer");
            } else {
                sQLiteDatabase.execSQL("ALTER TABLE InAppLogStore ADD COLUMN NumCustom Integer");
            }
        }
        if (i11 <= 7) {
            if (UmengMessageProvider.m126630a(sQLiteDatabase, "MsgLogStoreForAgoo")) {
                if (C0264s.m968a(sQLiteDatabase)) {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "drop table MsgLogStoreForAgoo");
                } else {
                    sQLiteDatabase.execSQL("drop table MsgLogStoreForAgoo");
                }
            }
            if (UmengMessageProvider.m126630a(sQLiteDatabase, "MsgLogIdTypeStore")) {
                if (C0264s.m968a(sQLiteDatabase)) {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "drop table MsgLogIdTypeStore");
                } else {
                    sQLiteDatabase.execSQL("drop table MsgLogIdTypeStore");
                }
            }
            if (UmengMessageProvider.m126630a(sQLiteDatabase, "MsgLogIdTypeStoreForAgoo")) {
                if (C0264s.m968a(sQLiteDatabase)) {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "drop table MsgLogIdTypeStoreForAgoo");
                } else {
                    sQLiteDatabase.execSQL("drop table MsgLogIdTypeStoreForAgoo");
                }
            }
            if (UmengMessageProvider.m126630a(sQLiteDatabase, "MsgConfigInfo")) {
                if (C0264s.m968a(sQLiteDatabase)) {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "drop table MsgConfigInfo");
                } else {
                    sQLiteDatabase.execSQL("drop table MsgConfigInfo");
                }
            }
        }
        onCreate(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "create table if not exists MsgLogStore (MsgId varchar, ActionType Integer, Time long, pa varchar, PRIMARY KEY(MsgId, ActionType))");
            } else {
                sQLiteDatabase.execSQL("create table if not exists MsgLogStore (MsgId varchar, ActionType Integer, Time long, pa varchar, PRIMARY KEY(MsgId, ActionType))");
            }
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "create table if not exists InAppLogStore (Time long, MsgId varchar, MsgType Integer, NumDisplay Integer, NumOpenFull Integer, NumOpenTop Integer, NumOpenBottom Integer, NumClose Integer, NumDuration Integer, NumCustom Integer, PRIMARY KEY(Time))");
            } else {
                sQLiteDatabase.execSQL("create table if not exists InAppLogStore (Time long, MsgId varchar, MsgType Integer, NumDisplay Integer, NumOpenFull Integer, NumOpenTop Integer, NumOpenBottom Integer, NumClose Integer, NumDuration Integer, NumCustom Integer, PRIMARY KEY(Time))");
            }
        } catch (Throwable th2) {
            UPLog.m126625e("MessageProvider", th2);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
        try {
            if (UmengMessageProvider.m126630a(sQLiteDatabase, "MsgLogStore")) {
                if (C0264s.m968a(sQLiteDatabase)) {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "drop table MsgLogStore");
                } else {
                    sQLiteDatabase.execSQL("drop table MsgLogStore");
                }
            }
            if (UmengMessageProvider.m126630a(sQLiteDatabase, "InAppLogStore")) {
                if (C0264s.m968a(sQLiteDatabase)) {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "drop table InAppLogStore");
                } else {
                    sQLiteDatabase.execSQL("drop table InAppLogStore");
                }
            }
            onCreate(sQLiteDatabase);
        } catch (Throwable th2) {
            UPLog.m126625e("MessageProvider", th2);
        }
    }
}
