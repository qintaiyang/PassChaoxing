package com.chaoxing.bookshelf.dao;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.activity.C0264s;
import com.chaoxing.core.dao.C6761a;
import com.chaoxing.dao.C6828c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.bookshelf.dao.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6615e extends SQLiteOpenHelper {
    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase db2) throws SQLException {
        C6761a.m24577f(db2, new C6828c.b(), null);
        C6761a.m24577f(db2, new C6828c.e(), null);
        C6761a.m24577f(db2, new C6828c.c(), null);
        C6761a.m24577f(db2, new C6828c.d(), null);
        if (C0264s.m968a(db2)) {
            NBSSQLiteInstrumentation.execSQL(db2, "CREATE UNIQUE INDEX t_classifys_name_unique ON t_classifys(name)");
        } else {
            db2.execSQL("CREATE UNIQUE INDEX t_classifys_name_unique ON t_classifys(name)");
        }
        C6761a.m24577f(db2, new C6828c.a(), null);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase db2, int oldVersion, int newVersion) {
        C6761a.m24574c(db2, new C6828c.e(), null);
        C6761a.m24574c(db2, new C6828c.b(), null);
        C6761a.m24574c(db2, new C6828c.c(), null);
        C6761a.m24574c(db2, new C6828c.d(), null);
        C6761a.m24574c(db2, new C6828c.a(), null);
    }

    public C6615e(Context context, String name, SQLiteDatabase.CursorFactory factory, int version) {
        super(context, name, factory, version);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase db2, int oldVersion, int newVersion) {
    }
}
