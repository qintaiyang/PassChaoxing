package com.chaoxing.core.dao;

import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.core.dao.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6761a {
    /* renamed from: g */
    public static void m24578g(SQLiteDatabase db2, String tableName) throws SQLException {
        String str = String.format("DROP TABLE %s", tableName);
        if (C0264s.m968a(db2)) {
            NBSSQLiteInstrumentation.execSQL(db2, str);
        } else {
            db2.execSQL(str);
        }
    }

    /* renamed from: i */
    public static String[] m24580i(SQLiteDatabase db2, String tableName, String infoColumn) {
        Cursor cursorRawQuery;
        String[] strArr = null;
        try {
            String str = "pragma table_info (" + tableName + ")";
            cursorRawQuery = !C0264s.m968a(db2) ? db2.rawQuery(str, null) : NBSSQLiteInstrumentation.rawQuery(db2, str, null);
        } catch (SQLiteException e11) {
            e11.printStackTrace();
            cursorRawQuery = null;
        }
        if (cursorRawQuery != null) {
            strArr = new String[cursorRawQuery.getCount()];
            int i11 = 0;
            while (cursorRawQuery.moveToNext()) {
                strArr[i11] = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(infoColumn));
                i11++;
            }
            cursorRawQuery.close();
        }
        return strArr;
    }

    /* renamed from: l */
    public static boolean m24583l(String[] oldColumns, String[] oldTypes, String[] newColumns, String[] newTypes) {
        for (int i11 = 0; i11 < oldColumns.length; i11++) {
            String str = oldColumns[i11];
            for (int i12 = 0; i12 < newColumns.length; i12++) {
                if (str.equals(newColumns[i12]) && !oldTypes[i11].trim().equals(newTypes[i12].trim())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: o */
    public static void m24586o(SQLiteDatabase db2, String oldName, String newName) throws SQLException {
        String str = String.format("ALTER TABLE %s RENAME TO %s", oldName, newName);
        if (C0264s.m968a(db2)) {
            NBSSQLiteInstrumentation.execSQL(db2, str);
        } else {
            db2.execSQL(str);
        }
    }

    /* renamed from: a */
    public static boolean m24572a(SQLiteDatabase db2, AbstractC6770j table, String tableName, String[] oldColumns) throws SQLException {
        StringBuffer stringBuffer = new StringBuffer(" ADD ");
        String[] strArrMo4379a = table.mo4379a();
        String[] strArrMo4382d = table.mo4382d();
        String[] strArrMo4380b = table.mo4380b();
        boolean z11 = false;
        for (int i11 = 0; i11 < strArrMo4379a.length; i11++) {
            String str = strArrMo4379a[i11];
            stringBuffer.setLength(5);
            int i12 = 0;
            while (true) {
                if (i12 >= oldColumns.length) {
                    stringBuffer.append(str);
                    stringBuffer.append(strArrMo4382d[i11]);
                    if (strArrMo4380b != null && strArrMo4380b.length > 0) {
                        stringBuffer.append(strArrMo4380b[i11]);
                    }
                    String str2 = "ALTER TABLE " + tableName + stringBuffer.toString();
                    if (C0264s.m968a(db2)) {
                        NBSSQLiteInstrumentation.execSQL(db2, str2);
                    } else {
                        db2.execSQL(str2);
                    }
                    z11 = true;
                } else {
                    if (oldColumns[i12].equals(str)) {
                        break;
                    }
                    i12++;
                }
            }
        }
        return z11;
    }

    /* renamed from: c */
    public static boolean m24574c(SQLiteDatabase db2, AbstractC6770j table, String tableName) {
        if (tableName == null) {
            tableName = table.mo4381c();
        }
        String[] strArrM24581j = m24581j(db2, tableName);
        return m24583l(strArrM24581j, m24582k(db2, tableName), table.mo4379a(), table.mo4382d()) ? m24573b(db2, table, strArrM24581j, table.mo4379a(), tableName) : m24572a(db2, table, tableName, strArrM24581j);
    }

    /* renamed from: d */
    public static void m24575d(SQLiteDatabase db2, AbstractC6770j table) {
        String str = "select name from sqlite_master where type='table' and name like '" + table.mo4381c() + "%';";
        Cursor cursorRawQuery = !C0264s.m968a(db2) ? db2.rawQuery(str, null) : NBSSQLiteInstrumentation.rawQuery(db2, str, null);
        if (cursorRawQuery != null) {
            while (cursorRawQuery.moveToNext()) {
                m24574c(db2, table, String.format("\"%s\"", cursorRawQuery.getString(cursorRawQuery.getColumnIndex("name"))));
            }
        }
    }

    /* renamed from: e */
    public static void m24576e(SQLiteDatabase db2, String table1, String table2, String[] oldColumns, String[] newColums) throws SQLException {
        StringBuilder sb2 = new StringBuilder();
        for (String str : oldColumns) {
            int i11 = 0;
            while (true) {
                if (i11 >= newColums.length) {
                    break;
                }
                if (str.equals(newColums[i11])) {
                    sb2.append(str);
                    sb2.append(",");
                    break;
                }
                i11++;
            }
        }
        if (sb2.length() > 0) {
            sb2.deleteCharAt(sb2.length() - 1);
        }
        String string = sb2.toString();
        String str2 = String.format("INSERT INTO %s (%s) SELECT %s FROM %s", table1, string, string, table2);
        if (C0264s.m968a(db2)) {
            NBSSQLiteInstrumentation.execSQL(db2, str2);
        } else {
            db2.execSQL(str2);
        }
    }

    /* renamed from: f */
    public static void m24577f(SQLiteDatabase db2, AbstractC6770j tbase, String tableName) throws SQLException {
        if (tableName == null) {
            tableName = tbase.mo4381c();
        }
        String str = String.format("CREATE TABLE IF NOT EXISTS '%s' (%s)", tableName, m24579h(tbase));
        if (C0264s.m968a(db2)) {
            NBSSQLiteInstrumentation.execSQL(db2, str);
        } else {
            db2.execSQL(str);
        }
    }

    /* renamed from: h */
    public static String m24579h(AbstractC6770j table) {
        StringBuffer stringBuffer = new StringBuffer();
        String[] strArrMo4379a = table.mo4379a();
        String[] strArrMo4382d = table.mo4382d();
        String[] strArrMo4380b = table.mo4380b();
        if (strArrMo4380b == null || strArrMo4380b.length != strArrMo4382d.length) {
            int length = strArrMo4382d.length;
            String[] strArr = new String[length];
            for (int i11 = 0; i11 < length; i11++) {
                strArr[i11] = " ";
            }
            strArrMo4380b = strArr;
        }
        if (strArrMo4379a != null && strArrMo4382d != null && strArrMo4379a.length > 0 && strArrMo4382d.length > 0) {
            stringBuffer.append(strArrMo4379a[0]);
            stringBuffer.append(strArrMo4382d[0]);
            stringBuffer.append(strArrMo4380b[0]);
            for (int i12 = 1; i12 < strArrMo4379a.length; i12++) {
                stringBuffer.append(",");
                stringBuffer.append(strArrMo4379a[i12]);
                stringBuffer.append(strArrMo4382d[i12]);
                if (strArrMo4380b.length > 0) {
                    stringBuffer.append(strArrMo4380b[i12]);
                }
            }
        }
        return stringBuffer.toString();
    }

    /* renamed from: j */
    public static String[] m24581j(SQLiteDatabase db2, String tableName) {
        return m24580i(db2, tableName, "name");
    }

    /* renamed from: k */
    public static String[] m24582k(SQLiteDatabase db2, String tableName) {
        return m24580i(db2, tableName, "type");
    }

    /* renamed from: n */
    public static boolean m24585n(SQLiteDatabase db2, String tableName) {
        String str = "select name from sqlite_master where type='table' and name like '" + tableName + "%';";
        Cursor cursorRawQuery = !C0264s.m968a(db2) ? db2.rawQuery(str, null) : NBSSQLiteInstrumentation.rawQuery(db2, str, null);
        if (cursorRawQuery != null) {
            z = cursorRawQuery.getCount() > 0;
            cursorRawQuery.close();
        }
        return z;
    }

    /* renamed from: b */
    public static boolean m24573b(SQLiteDatabase db2, AbstractC6770j tbase, String[] oldColumns, String[] newColums, String tableName) {
        if (TextUtils.isEmpty(tableName)) {
            tableName = tbase.mo4381c();
        }
        String str = tableName + "_temp";
        try {
            m24586o(db2, tableName, str);
            m24577f(db2, tbase, tableName);
            m24576e(db2, tableName, str, oldColumns, newColums);
            m24578g(db2, str);
            return true;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: m */
    public static boolean m24584m(SQLiteDatabase db2, String tableName) {
        Cursor cursorRawQuery;
        String[] strArr = {tableName};
        if (!C0264s.m968a(db2)) {
            cursorRawQuery = db2.rawQuery("select name from sqlite_master where type='table' and name = ? ", strArr);
        } else {
            cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(db2, "select name from sqlite_master where type='table' and name = ? ", strArr);
        }
        boolean z11 = false;
        if (cursorRawQuery != null) {
            if (cursorRawQuery.getCount() > 0) {
                z11 = true;
            }
            cursorRawQuery.close();
        }
        return z11;
    }
}
