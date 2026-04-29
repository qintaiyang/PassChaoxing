package com.chaoxing.mobile.messagecenter;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.activity.C0264s;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.messagecenter.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17165d extends SQLiteOpenHelper {

    /* renamed from: a */
    public static final String f61358a = "d";

    public C17165d(Context context) {
        super(context, C17164c.f61323a, (SQLiteDatabase.CursorFactory) null, 2);
    }

    /* renamed from: h */
    public final void m66571h(SQLiteDatabase db2, int oldVersion) throws SQLException {
        if (oldVersion == 1) {
            String str = "ALTER TABLE tb_message_body RENAME TO tb_message_body_temp";
            if (C0264s.m968a(db2)) {
                NBSSQLiteInstrumentation.execSQL(db2, str);
            } else {
                db2.execSQL(str);
            }
            m66568a(db2);
            String str2 = "INSERT INTO tb_message_body(_id,cate_id,msg_id,type_id,body) SELECT _id,cate_id,msg_id,type_id,body FROM tb_message_body_temp";
            if (C0264s.m968a(db2)) {
                NBSSQLiteInstrumentation.execSQL(db2, str2);
            } else {
                db2.execSQL(str2);
            }
            String str3 = "DROP TABLE tb_message_body_temp";
            if (C0264s.m968a(db2)) {
                NBSSQLiteInstrumentation.execSQL(db2, str3);
            } else {
                db2.execSQL(str3);
            }
        }
    }

    /* renamed from: i */
    public final void m66572i(SQLiteDatabase db2, int oldVersion) throws SQLException {
        if (oldVersion == 1) {
            String str = "ALTER TABLE tb_message_profile RENAME TO tb_message_profile_temp";
            if (C0264s.m968a(db2)) {
                NBSSQLiteInstrumentation.execSQL(db2, str);
            } else {
                db2.execSQL(str);
            }
            m66570g(db2);
            String str2 = "INSERT INTO tb_message_profile(_id,id,uid,cata_id,type_id,type_name,title,sender,sender_name,send_time,end_time,update_time,description,body,logo_img,invalid,unread) SELECT _id,id,uid,cata_id,type_id,type_name,title,sender,sender_name,send_time,end_time,update_time,description,body,logo_img,invalid,unread FROM tb_message_profile_temp";
            if (C0264s.m968a(db2)) {
                NBSSQLiteInstrumentation.execSQL(db2, str2);
            } else {
                db2.execSQL(str2);
            }
            String str3 = "DROP TABLE tb_message_profile_temp";
            if (C0264s.m968a(db2)) {
                NBSSQLiteInstrumentation.execSQL(db2, str3);
            } else {
                db2.execSQL(str3);
            }
        }
    }

    public C17165d(Context context, String name, int version) {
        super(context, name, (SQLiteDatabase.CursorFactory) null, version);
    }

    public C17165d(Context context, String name, SQLiteDatabase.CursorFactory factory, int version) {
        super(context, name, factory, version);
    }

    /* renamed from: a */
    public final void m66568a(SQLiteDatabase db2) throws SQLException {
        if (!C0264s.m968a(db2)) {
            db2.execSQL("CREATE TABLE tb_message_body (_id INTEGER PRIMARY KEY AUTOINCREMENT, cate_id INTEGER, msg_id TEXT, type_id INTEGER, body TEXT);");
        } else {
            NBSSQLiteInstrumentation.execSQL(db2, "CREATE TABLE tb_message_body (_id INTEGER PRIMARY KEY AUTOINCREMENT, cate_id INTEGER, msg_id TEXT, type_id INTEGER, body TEXT);");
        }
    }

    /* renamed from: b */
    public final void m66569b(SQLiteDatabase db2) throws SQLException {
        if (!C0264s.m968a(db2)) {
            db2.execSQL("CREATE TABLE tb_message_category (_id INTEGER PRIMARY KEY AUTOINCREMENT, id INTEGER, name TEXT, need_login INTEGER, unit_id TEXT);");
        } else {
            NBSSQLiteInstrumentation.execSQL(db2, "CREATE TABLE tb_message_category (_id INTEGER PRIMARY KEY AUTOINCREMENT, id INTEGER, name TEXT, need_login INTEGER, unit_id TEXT);");
        }
    }

    /* renamed from: g */
    public final void m66570g(SQLiteDatabase db2) throws SQLException {
        if (!C0264s.m968a(db2)) {
            db2.execSQL("CREATE TABLE tb_message_profile (_id INTEGER PRIMARY KEY AUTOINCREMENT, id TEXT, uid TEXT, cata_id INTEGER, type_id INTEGER, type_name TEXT, title TEXT, sender TEXT, sender_name TEXT, send_time INTEGER, end_time INTEGER, update_time INTEGER, description TEXT,body TEXT, logo_img TEXT, invalid INTEGER, unread INTEGER);");
        } else {
            NBSSQLiteInstrumentation.execSQL(db2, "CREATE TABLE tb_message_profile (_id INTEGER PRIMARY KEY AUTOINCREMENT, id TEXT, uid TEXT, cata_id INTEGER, type_id INTEGER, type_name TEXT, title TEXT, sender TEXT, sender_name TEXT, send_time INTEGER, end_time INTEGER, update_time INTEGER, description TEXT,body TEXT, logo_img TEXT, invalid INTEGER, unread INTEGER);");
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase db2) throws SQLException {
        C6335d.m22919d().mo22905d(f61358a, "inner onCreate called");
        m66569b(db2);
        m66570g(db2);
        m66568a(db2);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase db2, int oldVersion, int newVersion) throws SQLException {
        AbstractC6346o abstractC6346oM22919d = C6335d.m22919d();
        String str = f61358a;
        abstractC6346oM22919d.mo22905d(str, "inner onUpgrade called");
        C6335d.m22919d().mo22911w(str, "Upgrade database from version " + oldVersion + " to " + newVersion + " , which will destroy all old data");
        m66572i(db2, oldVersion);
        m66571h(db2, oldVersion);
    }
}
