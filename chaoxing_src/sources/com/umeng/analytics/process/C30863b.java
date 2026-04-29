package com.umeng.analytics.process;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import com.umeng.analytics.pro.C30840j;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.analytics.process.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C30863b extends SQLiteOpenHelper {
    /* renamed from: a */
    public static C30863b m125832a(Context context, String str) {
        String strM125835b = m125835b(context, str);
        InterfaceC30862a.f118727h.equals(str);
        return new C30863b(context, strM125835b, null, 1);
    }

    public C30863b(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i11) {
        super(context, str, cursorFactory, i11);
    }

    /* renamed from: b */
    public static String m125835b(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            str = InterfaceC30862a.f118727h;
        }
        String strM125642b = C30840j.m125642b(context) + InterfaceC30862a.f118720a;
        if (InterfaceC30862a.f118727h.equals(str)) {
            strM125642b = C30840j.m125642b(context);
        }
        File file = new File(strM125642b);
        if (!file.exists()) {
            file.mkdirs();
        }
        return String.format(strM125642b + InterfaceC30862a.f118724e, str);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
        m125834a(sQLiteDatabase);
    }

    /* renamed from: a */
    private void m125834a(SQLiteDatabase sQLiteDatabase) throws SQLException {
        try {
            if (!C0264s.m968a(sQLiteDatabase)) {
                sQLiteDatabase.execSQL("create table if not exists __et_p(id INTEGER primary key autoincrement, __i TEXT, __e TEXT, __s TEXT, __t INTEGER, __pn TEXT, __av TEXT, __vc TEXT)");
            } else {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "create table if not exists __et_p(id INTEGER primary key autoincrement, __i TEXT, __e TEXT, __s TEXT, __t INTEGER, __pn TEXT, __av TEXT, __vc TEXT)");
            }
        } catch (SQLException unused) {
        }
    }

    /* renamed from: a */
    public static String m125833a(Context context) {
        return C30840j.m125642b(context) + InterfaceC30862a.f118720a;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
    }
}
