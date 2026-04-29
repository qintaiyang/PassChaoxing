package com.chaoxing.bookshelf.dao;

import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.text.TextUtils;
import androidx.activity.C0264s;
import com.chaoxing.core.dao.AbstractC6767g;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import io.agora.rtc2.internal.CommonUtility;
import p010a9.C0112b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.bookshelf.dao.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6614d extends AbstractC6767g {

    /* renamed from: c */
    public static final int f20478c = 1;

    /* renamed from: d */
    public static final int f20479d = 2;

    /* renamed from: e */
    public static final int f20480e = 3;

    /* renamed from: f */
    public static final Uri f20481f = Uri.parse(CommonUtility.PREFIX_URI + m24033k() + "/classifys");

    /* renamed from: g */
    public static final Uri f20482g = Uri.parse(CommonUtility.PREFIX_URI + m24033k() + "/classify/");

    /* renamed from: h */
    public static final Uri f20483h = Uri.parse(CommonUtility.PREFIX_URI + m24033k() + "/classify/queryID");

    @Override // com.chaoxing.core.dao.AbstractC6767g
    /* renamed from: e */
    public int mo24029e(int code, Uri uri, String selection, String[] selectionArgs) {
        if (code == 1) {
            SQLiteDatabase sQLiteDatabaseM24596b = m24596b();
            return !C0264s.m968a(sQLiteDatabaseM24596b) ? sQLiteDatabaseM24596b.delete("t_classifys", selection, selectionArgs) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM24596b, "t_classifys", selection, selectionArgs);
        }
        if (code == 2) {
            SQLiteDatabase sQLiteDatabaseM24596b2 = m24596b();
            String[] strArr = {uri.getLastPathSegment()};
            return !C0264s.m968a(sQLiteDatabaseM24596b2) ? sQLiteDatabaseM24596b2.delete("t_classifys", "uuid=?", strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM24596b2, "t_classifys", "uuid=?", strArr);
        }
        throw new IllegalArgumentException("Uri IllegalArgument:" + uri);
    }

    @Override // com.chaoxing.core.dao.AbstractC6767g
    /* renamed from: g */
    public Uri mo24030g(int code, Uri uri, ContentValues values) throws SQLException {
        if (code != 1) {
            throw new IllegalArgumentException("Uri IllegalArgument:" + uri);
        }
        values.put("_id", "0");
        values.put("orderBy", "0");
        SQLiteDatabase sQLiteDatabaseM24596b = m24596b();
        if (C0264s.m968a(sQLiteDatabaseM24596b)) {
            NBSSQLiteInstrumentation.insertOrThrow(sQLiteDatabaseM24596b, "t_classifys", "uuid", values);
        } else {
            sQLiteDatabaseM24596b.insertOrThrow("t_classifys", "uuid", values);
        }
        return Uri.withAppendedPath(f20482g, "/" + values.get("uuid"));
    }

    @Override // com.chaoxing.core.dao.AbstractC6767g
    /* renamed from: h */
    public Cursor mo24031h(int code, Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        if (code == 1) {
            SQLiteDatabase sQLiteDatabaseM24596b = m24596b();
            if (sortOrder == null) {
                sortOrder = "insertTime";
            }
            String str = sortOrder;
            return !C0264s.m968a(sQLiteDatabaseM24596b) ? sQLiteDatabaseM24596b.query("t_classifys", projection, selection, selectionArgs, null, null, str) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM24596b, "t_classifys", projection, selection, selectionArgs, null, null, str);
        }
        if (code != 2) {
            if (code == 3) {
                SQLiteDatabase sQLiteDatabaseM24596b2 = m24596b();
                return !C0264s.m968a(sQLiteDatabaseM24596b2) ? sQLiteDatabaseM24596b2.rawQuery("select uuid from t_classifys where name=?", selectionArgs) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM24596b2, "select uuid from t_classifys where name=?", selectionArgs);
            }
            throw new IllegalArgumentException("Uri IllegalArgument:" + uri);
        }
        String str2 = "uuid=" + uri.getLastPathSegment();
        if (!TextUtils.isEmpty(selection)) {
            str2 = str2 + " and " + selection;
        }
        String str3 = str2;
        SQLiteDatabase sQLiteDatabaseM24596b3 = m24596b();
        return !C0264s.m968a(sQLiteDatabaseM24596b3) ? sQLiteDatabaseM24596b3.query("t_classifys", projection, str3, selectionArgs, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM24596b3, "t_classifys", projection, str3, selectionArgs, null, null, null);
    }

    @Override // com.chaoxing.core.dao.AbstractC6767g
    /* renamed from: i */
    public int mo24032i(int code, Uri uri, ContentValues values, String where, String[] whereArgs) {
        if (code == 1) {
            SQLiteDatabase sQLiteDatabaseM24596b = m24596b();
            return !C0264s.m968a(sQLiteDatabaseM24596b) ? sQLiteDatabaseM24596b.update("t_classifys", values, where, whereArgs) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM24596b, "t_classifys", values, where, whereArgs);
        }
        throw new IllegalArgumentException("Uri IllegalArgument:" + uri);
    }

    /* renamed from: k */
    public static String m24033k() {
        return C0112b.m560a() + ".dao";
    }

    @Override // com.chaoxing.core.dao.AbstractC6767g
    /* renamed from: a */
    public void mo24028a() {
        UriMatcher uriMatcherM24597c = m24597c();
        uriMatcherM24597c.addURI(m24033k(), "classifys", 1);
        uriMatcherM24597c.addURI(m24033k(), "classify/queryID", 3);
        uriMatcherM24597c.addURI(m24033k(), "classify/*", 2);
    }
}
