package com.chaoxing.bookshelf.dao;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.provider.BaseColumns;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.bookshelf.dao.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6622l implements BaseColumns {

    /* renamed from: a */
    public static final String f20509a = "tb_book_sync";

    /* renamed from: b */
    public static final String f20510b = "uid";

    /* renamed from: c */
    public static final String f20511c = "source";

    /* renamed from: d */
    public static final String f20512d = "operate";

    /* renamed from: e */
    public static final String f20513e = "key";

    /* renamed from: f */
    public static final String f20514f = "content";

    /* renamed from: g */
    public static final String[] f20515g = {"_id", "uid", "source", "operate", "key", "content"};

    /* renamed from: h */
    public static final String[] f20516h = {" INTEGER PRIMARY KEY,", " TEXT,", " INTEGER,", " INTEGER,", " TEXT,", " TEXT"};

    /* renamed from: a */
    public static final void m24049a(SQLiteDatabase db2) throws SQLException {
        String str = "CREATE TABLE tb_book_sync (";
        int i11 = 0;
        while (true) {
            String[] strArr = f20515g;
            if (i11 >= strArr.length) {
                break;
            }
            str = str + strArr[i11] + f20516h[i11];
            i11++;
        }
        String str2 = str + ");";
        if (C0264s.m968a(db2)) {
            NBSSQLiteInstrumentation.execSQL(db2, str2);
        } else {
            db2.execSQL(str2);
        }
    }
}
