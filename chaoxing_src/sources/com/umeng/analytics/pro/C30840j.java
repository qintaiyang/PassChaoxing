package com.umeng.analytics.pro;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.analytics.pro.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30840j {
    /* renamed from: a */
    public static boolean m125641a(String str, SQLiteDatabase sQLiteDatabase) {
        boolean z11 = false;
        if (str == null) {
            return false;
        }
        Cursor cursorQuery = null;
        try {
            String[] strArr = {"count(*)"};
            String[] strArr2 = {"table", str.trim()};
            cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query("sqlite_master", strArr, "type=? and name=?", strArr2, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, "sqlite_master", strArr, "type=? and name=?", strArr2, null, null, null, null);
            if (cursorQuery.moveToNext()) {
                if (cursorQuery.getInt(0) > 0) {
                    z11 = true;
                }
            }
            cursorQuery.close();
            return z11;
        } catch (Exception unused) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return false;
        } catch (Throwable th2) {
            if (cursorQuery == null) {
                throw th2;
            }
            cursorQuery.close();
            throw th2;
        }
    }

    /* renamed from: b */
    public static String m125642b(Context context) {
        return context.getDatabasePath(C30837g.f118401b).getParent() + File.separator;
    }

    /* renamed from: c */
    public static String m125644c(Context context) {
        return m125642b(context) + C30837g.f118400a;
    }

    /* renamed from: b */
    public static List<String> m125643b(List<String> list) {
        ArrayList arrayList = new ArrayList();
        try {
            for (String str : list) {
                if (Collections.frequency(arrayList, str) < 1) {
                    arrayList.add(str);
                }
            }
            return arrayList;
        } catch (Exception e11) {
            e11.printStackTrace();
            return arrayList;
        }
    }

    /* renamed from: a */
    public static void m125638a(Context context) {
        if (context == null) {
            return;
        }
        try {
            File databasePath = context.getDatabasePath(C30837g.f118401b);
            if (databasePath != null && databasePath.exists()) {
                databasePath.delete();
            }
            C30838h.m125621a(context).m125630a();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static String m125636a(List<String> list) {
        return TextUtils.join("!", list);
    }

    /* renamed from: a */
    public static List<String> m125637a(String str) {
        return new ArrayList(Arrays.asList(str.split("!")));
    }

    /* renamed from: a */
    public static boolean m125640a(SQLiteDatabase sQLiteDatabase, String str, String str2) {
        boolean z11 = false;
        Cursor cursorQuery = null;
        try {
            cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(str, null, null, null, null, null, "LIMIT 0") : NBSSQLiteInstrumentation.query(sQLiteDatabase, str, null, null, null, null, null, "LIMIT 0");
            if (cursorQuery != null) {
                if (cursorQuery.getColumnIndex(str2) != -1) {
                    z11 = true;
                }
            }
            if (cursorQuery != null && !cursorQuery.isClosed()) {
                cursorQuery.close();
            }
            return z11;
        } catch (Exception unused) {
            if (cursorQuery != null && !cursorQuery.isClosed()) {
                cursorQuery.close();
            }
            return false;
        } catch (Throwable th2) {
            if (cursorQuery != null && !cursorQuery.isClosed()) {
                cursorQuery.close();
                throw th2;
            }
            throw th2;
        }
    }

    /* renamed from: a */
    public static void m125639a(SQLiteDatabase sQLiteDatabase, String str, String str2, String str3) throws SQLException {
        String str4 = "alter table " + str + " add " + str2 + " " + str3;
        if (C0264s.m968a(sQLiteDatabase)) {
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, str4);
        } else {
            sQLiteDatabase.execSQL(str4);
        }
    }
}
