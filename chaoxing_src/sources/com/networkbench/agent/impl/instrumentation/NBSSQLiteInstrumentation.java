package com.networkbench.agent.impl.instrumentation;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.os.CancellationSignal;
import com.networkbench.agent.impl.harvest.type.MetricCategory;
import com.networkbench.agent.impl.util.C29682ag;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSSQLiteInstrumentation {
    private static final ArrayList<String> categoryParams = new ArrayList<>(Arrays.asList("category", MetricCategory.class.getName(), "DATABASE"));

    @NBSReplaceCallSite
    public static void execSQL(SQLiteDatabase sQLiteDatabase, String str) throws SQLException {
        NBSTraceEngine.enterMethod(C29682ag.m119615b() + "SQLiteDatabase#execSQL", categoryParams);
        sQLiteDatabase.execSQL(str);
        NBSTraceEngine.exitMethod();
    }

    @NBSReplaceCallSite
    public static Cursor query(SQLiteDatabase sQLiteDatabase, boolean z11, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6) {
        NBSTraceEngine.enterMethod(C29682ag.m119615b() + "SQLiteDatabase#query", categoryParams);
        Cursor cursorQuery = sQLiteDatabase.query(z11, str, strArr, str2, strArr2, str3, str4, str5, str6);
        NBSTraceEngine.exitMethod();
        return cursorQuery;
    }

    @NBSReplaceCallSite
    public static Cursor queryWithFactory(SQLiteDatabase sQLiteDatabase, SQLiteDatabase.CursorFactory cursorFactory, boolean z11, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6) {
        NBSTraceEngine.enterMethod(C29682ag.m119615b() + "SQLiteDatabase#queryWithFactory", categoryParams);
        Cursor cursorQueryWithFactory = sQLiteDatabase.queryWithFactory(cursorFactory, z11, str, strArr, str2, strArr2, str3, str4, str5, str6);
        NBSTraceEngine.exitMethod();
        return cursorQueryWithFactory;
    }

    @NBSReplaceCallSite
    public static Cursor rawQuery(SQLiteDatabase sQLiteDatabase, String str, String[] strArr) {
        NBSTraceEngine.enterMethod(C29682ag.m119615b() + "SQLiteDatabase#rawQuery", categoryParams);
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery(str, strArr);
        NBSTraceEngine.exitMethod();
        return cursorRawQuery;
    }

    @NBSReplaceCallSite
    public static Cursor rawQueryWithFactory(SQLiteDatabase sQLiteDatabase, SQLiteDatabase.CursorFactory cursorFactory, String str, String[] strArr, String str2) {
        NBSTraceEngine.enterMethod(C29682ag.m119615b() + "SQLiteDatabase#rawQueryWithFactory", categoryParams);
        Cursor cursorRawQueryWithFactory = sQLiteDatabase.rawQueryWithFactory(cursorFactory, str, strArr, str2);
        NBSTraceEngine.exitMethod();
        return cursorRawQueryWithFactory;
    }

    @NBSReplaceCallSite
    public static int delete(SQLiteDatabase sQLiteDatabase, String str, String str2, String[] strArr) {
        NBSTraceEngine.enterMethod(C29682ag.m119615b() + "SQLiteDatabase#delete", categoryParams);
        int iDelete = sQLiteDatabase.delete(str, str2, strArr);
        NBSTraceEngine.exitMethod();
        return iDelete;
    }

    @NBSReplaceCallSite
    public static long insert(SQLiteDatabase sQLiteDatabase, String str, String str2, ContentValues contentValues) {
        NBSTraceEngine.enterMethod(C29682ag.m119615b() + "SQLiteDatabase#insert", categoryParams);
        long jInsert = sQLiteDatabase.insert(str, str2, contentValues);
        NBSTraceEngine.exitMethod();
        return jInsert;
    }

    @NBSReplaceCallSite
    public static long insertOrThrow(SQLiteDatabase sQLiteDatabase, String str, String str2, ContentValues contentValues) throws SQLException {
        NBSTraceEngine.enterMethod(C29682ag.m119615b() + "SQLiteDatabase#insertOrThrow", categoryParams);
        long jInsertOrThrow = sQLiteDatabase.insertOrThrow(str, str2, contentValues);
        NBSTraceEngine.exitMethod();
        return jInsertOrThrow;
    }

    @NBSReplaceCallSite
    public static long insertWithOnConflict(SQLiteDatabase sQLiteDatabase, String str, String str2, ContentValues contentValues, int i11) {
        NBSTraceEngine.enterMethod(C29682ag.m119615b() + "SQLiteDatabase#insertWithOnConflict", categoryParams);
        long jInsertWithOnConflict = sQLiteDatabase.insertWithOnConflict(str, str2, contentValues, i11);
        NBSTraceEngine.exitMethod();
        return jInsertWithOnConflict;
    }

    @NBSReplaceCallSite
    public static long replace(SQLiteDatabase sQLiteDatabase, String str, String str2, ContentValues contentValues) {
        NBSTraceEngine.enterMethod(C29682ag.m119615b() + "SQLiteDatabase#replace", categoryParams);
        long jReplace = sQLiteDatabase.replace(str, str2, contentValues);
        NBSTraceEngine.exitMethod();
        return jReplace;
    }

    @NBSReplaceCallSite
    public static long replaceOrThrow(SQLiteDatabase sQLiteDatabase, String str, String str2, ContentValues contentValues) throws SQLException {
        NBSTraceEngine.enterMethod(C29682ag.m119615b() + "SQLiteDatabase#replaceOrThrow", categoryParams);
        long jReplaceOrThrow = sQLiteDatabase.replaceOrThrow(str, str2, contentValues);
        NBSTraceEngine.exitMethod();
        return jReplaceOrThrow;
    }

    @NBSReplaceCallSite
    public static int update(SQLiteDatabase sQLiteDatabase, String str, ContentValues contentValues, String str2, String[] strArr) {
        NBSTraceEngine.enterMethod(C29682ag.m119615b() + "SQLiteDatabase#update", categoryParams);
        int iUpdate = sQLiteDatabase.update(str, contentValues, str2, strArr);
        NBSTraceEngine.exitMethod();
        return iUpdate;
    }

    @NBSReplaceCallSite
    public static int updateWithOnConflict(SQLiteDatabase sQLiteDatabase, String str, ContentValues contentValues, String str2, String[] strArr, int i11) {
        NBSTraceEngine.enterMethod(C29682ag.m119615b() + "SQLiteDatabase#updateWithOnConflict", categoryParams);
        int iUpdateWithOnConflict = sQLiteDatabase.updateWithOnConflict(str, contentValues, str2, strArr, i11);
        NBSTraceEngine.exitMethod();
        return iUpdateWithOnConflict;
    }

    @NBSReplaceCallSite
    public static void execSQL(SQLiteDatabase sQLiteDatabase, String str, Object[] objArr) throws SQLException {
        NBSTraceEngine.enterMethod(C29682ag.m119615b() + "SQLiteDatabase#execSQL", categoryParams);
        sQLiteDatabase.execSQL(str, objArr);
        NBSTraceEngine.exitMethod();
    }

    @NBSReplaceCallSite
    public static Cursor query(SQLiteDatabase sQLiteDatabase, boolean z11, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6, CancellationSignal cancellationSignal) {
        NBSTraceEngine.enterMethod(C29682ag.m119615b() + "SQLiteDatabase#query", categoryParams);
        Cursor cursorQuery = sQLiteDatabase.query(z11, str, strArr, str2, strArr2, str3, str4, str5, str6, cancellationSignal);
        NBSTraceEngine.exitMethod();
        return cursorQuery;
    }

    @NBSReplaceCallSite
    public static Cursor queryWithFactory(SQLiteDatabase sQLiteDatabase, SQLiteDatabase.CursorFactory cursorFactory, boolean z11, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6, CancellationSignal cancellationSignal) {
        NBSTraceEngine.enterMethod(C29682ag.m119615b() + "SQLiteDatabase#queryWithFactory", categoryParams);
        Cursor cursorQueryWithFactory = sQLiteDatabase.queryWithFactory(cursorFactory, z11, str, strArr, str2, strArr2, str3, str4, str5, str6, cancellationSignal);
        NBSTraceEngine.exitMethod();
        return cursorQueryWithFactory;
    }

    @NBSReplaceCallSite
    public static Cursor rawQuery(SQLiteDatabase sQLiteDatabase, String str, String[] strArr, CancellationSignal cancellationSignal) {
        NBSTraceEngine.enterMethod(C29682ag.m119615b() + "SQLiteDatabase#rawQuery", categoryParams);
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery(str, strArr, cancellationSignal);
        NBSTraceEngine.exitMethod();
        return cursorRawQuery;
    }

    @NBSReplaceCallSite
    public static Cursor rawQueryWithFactory(SQLiteDatabase sQLiteDatabase, SQLiteDatabase.CursorFactory cursorFactory, String str, String[] strArr, String str2, CancellationSignal cancellationSignal) {
        NBSTraceEngine.enterMethod(C29682ag.m119615b() + "SQLiteDatabase#rawQueryWithFactory", categoryParams);
        Cursor cursorRawQueryWithFactory = sQLiteDatabase.rawQueryWithFactory(cursorFactory, str, strArr, str2, cancellationSignal);
        NBSTraceEngine.exitMethod();
        return cursorRawQueryWithFactory;
    }

    @NBSReplaceCallSite
    public static Cursor query(SQLiteDatabase sQLiteDatabase, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
        NBSTraceEngine.enterMethod(C29682ag.m119615b() + "SQLiteDatabase#query", categoryParams);
        Cursor cursorQuery = sQLiteDatabase.query(str, strArr, str2, strArr2, str3, str4, str5);
        NBSTraceEngine.exitMethod();
        return cursorQuery;
    }

    @NBSReplaceCallSite
    public static Cursor query(SQLiteDatabase sQLiteDatabase, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6) {
        NBSTraceEngine.enterMethod(C29682ag.m119615b() + "SQLiteDatabase#query", categoryParams);
        Cursor cursorQuery = sQLiteDatabase.query(str, strArr, str2, strArr2, str3, str4, str5, str6);
        NBSTraceEngine.exitMethod();
        return cursorQuery;
    }

    @Deprecated
    /* renamed from: a */
    public void m118547a() {
    }
}
