package com.chaoxing.mobile.group.dao;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.group.dao.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14135a extends SQLiteOpenHelper {

    /* renamed from: b */
    public static final String f48506b = "a";

    /* renamed from: c */
    public static final String f48507c = "db_group";

    /* renamed from: d */
    public static final int f48508d = 1;

    /* renamed from: a */
    public Context f48509a;

    public C14135a(Context context) {
        super(context, f48507c, (SQLiteDatabase.CursorFactory) null, 1);
        this.f48509a = context;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase db2) throws SQLException {
        String strM54564a = C14156r.m54564a();
        if (!C0264s.m968a(db2)) {
            db2.execSQL(strM54564a);
        } else {
            NBSSQLiteInstrumentation.execSQL(db2, strM54564a);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase db2, int oldVersion, int newVersion) throws SQLException {
        if (!C0264s.m968a(db2)) {
            db2.execSQL("DROP TABLE IF EXISTS tb_topic_reply_order");
        } else {
            NBSSQLiteInstrumentation.execSQL(db2, "DROP TABLE IF EXISTS tb_topic_reply_order");
        }
        onCreate(db2);
    }
}
