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
/* renamed from: com.umeng.message.proguard.bd */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31042bd extends SQLiteOpenHelper {
    public C31042bd(Context context) {
        super(context, "MessageStore.db", (SQLiteDatabase.CursorFactory) null, 5);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
        if (i11 <= 3) {
            try {
                if (UmengMessageProvider.m126630a(sQLiteDatabase, "MsgTemp")) {
                    if (C0264s.m968a(sQLiteDatabase)) {
                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "drop table MsgTemp");
                    } else {
                        sQLiteDatabase.execSQL("drop table MsgTemp");
                    }
                }
                if (UmengMessageProvider.m126630a(sQLiteDatabase, "MessageStore")) {
                    if (C0264s.m968a(sQLiteDatabase)) {
                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "drop table MessageStore");
                    } else {
                        sQLiteDatabase.execSQL("drop table MessageStore");
                    }
                }
            } catch (Throwable th2) {
                UPLog.m126625e("MessageProvider", th2);
                return;
            }
        }
        if (i11 <= 4 && UmengMessageProvider.m126630a(sQLiteDatabase, "MsgAlias")) {
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "drop table MsgAlias");
            } else {
                sQLiteDatabase.execSQL("drop table MsgAlias");
            }
        }
        onCreate(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "create table if not exists MsgAlias (time long, type varchar default NULL, alias varchar default NULL, exclusive int, ttl long, PRIMARY KEY(time))");
            } else {
                sQLiteDatabase.execSQL("create table if not exists MsgAlias (time long, type varchar default NULL, alias varchar default NULL, exclusive int, ttl long, PRIMARY KEY(time))");
            }
        } catch (Throwable th2) {
            UPLog.m126625e("MessageProvider", th2);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
        try {
            if (UmengMessageProvider.m126630a(sQLiteDatabase, "MsgAlias")) {
                if (C0264s.m968a(sQLiteDatabase)) {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "drop table MsgAlias");
                } else {
                    sQLiteDatabase.execSQL("drop table MsgAlias");
                }
            }
            onCreate(sQLiteDatabase);
        } catch (Throwable th2) {
            UPLog.m126625e("MessageProvider", th2);
        }
    }
}
