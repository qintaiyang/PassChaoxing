package com.chaoxing.mobile.group.dao;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.activity.C0264s;
import com.chaoxing.mobile.group.dao.C14141d;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.group.dao.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14137b extends SQLiteOpenHelper {

    /* renamed from: a */
    public static final String f48516a = "b";

    public C14137b(Context context) {
        super(context, C14141d.f48548a, (SQLiteDatabase.CursorFactory) null, 3);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase db2, int oldVersion, int newVersion) throws SQLException {
        if (oldVersion < 2) {
            String str = "ALTER TABLE tb_forward_history ADD top_sign INTEGER DEFAULT 0";
            if (C0264s.m968a(db2)) {
                NBSSQLiteInstrumentation.execSQL(db2, str);
            } else {
                db2.execSQL(str);
            }
            String str2 = "ALTER TABLE tb_forward_history ADD order_number INTEGER DEFAULT 0";
            if (C0264s.m968a(db2)) {
                NBSSQLiteInstrumentation.execSQL(db2, str2);
            } else {
                db2.execSQL(str2);
            }
        }
        if (oldVersion < 3) {
            m54354b(db2);
            String str3 = "insert into tb_note_topic_history(_id,user_id," + C14141d.a.f48555d + ",id,json,update_time,top_sign,order_number) select _id,user_id," + C14141d.a.f48555d + ",id,json,update_time,top_sign,order_number from tb_forward_history where " + C14141d.a.f48555d + "=? or " + C14141d.a.f48555d + "=?;";
            String[] strArr = {"1", "2"};
            if (C0264s.m968a(db2)) {
                NBSSQLiteInstrumentation.execSQL(db2, str3, strArr);
            } else {
                db2.execSQL(str3, strArr);
            }
        }
    }

    public C14137b(Context context, String name, int version) {
        super(context, name, (SQLiteDatabase.CursorFactory) null, version);
    }

    public C14137b(Context context, String name, SQLiteDatabase.CursorFactory factory, int version) {
        super(context, name, factory, version);
    }

    /* renamed from: a */
    public final void m54353a(SQLiteDatabase db2) throws SQLException {
        if (!C0264s.m968a(db2)) {
            db2.execSQL("CREATE TABLE tb_forward_history (_id INTEGER PRIMARY KEY AUTOINCREMENT, user_id TEXT DEFAULT 0, target_type INTEGER DEFAULT 0, id TEXT, json TEXT, update_time INTEGER DEFAULT 0, top_sign INTEGER DEFAULT 0, order_number INTEGER DEFAULT 0);");
        } else {
            NBSSQLiteInstrumentation.execSQL(db2, "CREATE TABLE tb_forward_history (_id INTEGER PRIMARY KEY AUTOINCREMENT, user_id TEXT DEFAULT 0, target_type INTEGER DEFAULT 0, id TEXT, json TEXT, update_time INTEGER DEFAULT 0, top_sign INTEGER DEFAULT 0, order_number INTEGER DEFAULT 0);");
        }
    }

    /* renamed from: b */
    public final void m54354b(SQLiteDatabase db2) throws SQLException {
        if (!C0264s.m968a(db2)) {
            db2.execSQL("CREATE TABLE tb_note_topic_history (_id INTEGER PRIMARY KEY AUTOINCREMENT, user_id TEXT DEFAULT 0, target_type INTEGER DEFAULT 0, id TEXT, json TEXT, update_time INTEGER DEFAULT 0, top_sign INTEGER DEFAULT 0, order_number INTEGER DEFAULT 0);");
        } else {
            NBSSQLiteInstrumentation.execSQL(db2, "CREATE TABLE tb_note_topic_history (_id INTEGER PRIMARY KEY AUTOINCREMENT, user_id TEXT DEFAULT 0, target_type INTEGER DEFAULT 0, id TEXT, json TEXT, update_time INTEGER DEFAULT 0, top_sign INTEGER DEFAULT 0, order_number INTEGER DEFAULT 0);");
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase db2) throws SQLException {
        m54353a(db2);
        m54354b(db2);
    }
}
