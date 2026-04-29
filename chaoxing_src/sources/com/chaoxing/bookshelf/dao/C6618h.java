package com.chaoxing.bookshelf.dao;

import android.content.ContentUris;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import androidx.activity.C0264s;
import com.chaoxing.core.dao.AbstractC6767g;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import io.agora.rtc2.internal.CommonUtility;
import p010a9.C0112b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.bookshelf.dao.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6618h extends AbstractC6767g {

    /* renamed from: c */
    public static final int f20497c = 1;

    /* renamed from: d */
    public static final int f20498d = 2;

    /* renamed from: e */
    public static final int f20499e = 3;

    /* renamed from: f */
    public static final Uri f20500f = Uri.parse(CommonUtility.PREFIX_URI + m24042k() + "/recents");

    /* renamed from: g */
    public static final Uri f20501g = Uri.parse(CommonUtility.PREFIX_URI + m24042k() + "/recents/top");

    /* renamed from: h */
    public static final String f20502h = "select t_books.bookType,t_books.bookPath,t_books._id,t_books.title,t_books.author,t_books.pageNum,t_recent.pageNo,t_recent.fromType,t_recent.extInfo from t_books,t_recent,t_shelf where t_recent.ssid=t_books._id and t_recent.ssid=t_shelf._id";

    @Override // com.chaoxing.core.dao.AbstractC6767g
    /* renamed from: e */
    public int mo24029e(int code, Uri uri, String selection, String[] selectionArgs) {
        if (code == 1) {
            SQLiteDatabase sQLiteDatabaseM24596b = m24596b();
            return !C0264s.m968a(sQLiteDatabaseM24596b) ? sQLiteDatabaseM24596b.delete("t_recent", selection, selectionArgs) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM24596b, "t_recent", selection, selectionArgs);
        }
        if (code == 2) {
            SQLiteDatabase sQLiteDatabaseM24596b2 = m24596b();
            return !C0264s.m968a(sQLiteDatabaseM24596b2) ? sQLiteDatabaseM24596b2.delete("t_recent", selection, selectionArgs) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM24596b2, "t_recent", selection, selectionArgs);
        }
        throw new IllegalArgumentException("Uri IllegalArgument:" + uri);
    }

    @Override // com.chaoxing.core.dao.AbstractC6767g
    /* renamed from: g */
    public Uri mo24030g(int code, Uri uri, ContentValues values) throws SQLException {
        if (code != 1) {
            throw new IllegalArgumentException("Uri IllegalArgument:" + uri);
        }
        SQLiteDatabase sQLiteDatabaseM24596b = m24596b();
        if (C0264s.m968a(sQLiteDatabaseM24596b)) {
            NBSSQLiteInstrumentation.insertOrThrow(sQLiteDatabaseM24596b, "t_recent", "title", values);
        } else {
            sQLiteDatabaseM24596b.insertOrThrow("t_recent", "title", values);
        }
        return Uri.withAppendedPath(f20500f, "/" + values.get("ssid"));
    }

    @Override // com.chaoxing.core.dao.AbstractC6767g
    /* renamed from: h */
    public Cursor mo24031h(int code, Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        if (code == 1) {
            SQLiteDatabase sQLiteDatabaseM24596b = m24596b();
            return !C0264s.m968a(sQLiteDatabaseM24596b) ? sQLiteDatabaseM24596b.rawQuery("select t_books.bookType,t_books.bookPath,t_books._id,t_books.title,t_books.author,t_books.pageNum,t_recent.pageNo,t_recent.fromType,t_recent.extInfo from t_books,t_recent,t_shelf where t_recent.ssid=t_books._id and t_recent.ssid=t_shelf._id order by t_recent.updateTime desc ", null) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM24596b, "select t_books.bookType,t_books.bookPath,t_books._id,t_books.title,t_books.author,t_books.pageNum,t_recent.pageNo,t_recent.fromType,t_recent.extInfo from t_books,t_recent,t_shelf where t_recent.ssid=t_books._id and t_recent.ssid=t_shelf._id order by t_recent.updateTime desc ", null);
        }
        if (code == 2) {
            SQLiteDatabase sQLiteDatabaseM24596b2 = m24596b();
            String str = "select t_books.bookType,t_books.bookPath,t_books._id,t_books.title,t_books.author,t_books.pageNum,t_recent.pageNo,t_recent.fromType,t_recent.extInfo from t_books,t_recent,t_shelf where t_recent.ssid=t_books._id and t_recent.ssid=t_shelf._id and t_recent.ssid='" + uri.getLastPathSegment() + "'";
            return !C0264s.m968a(sQLiteDatabaseM24596b2) ? sQLiteDatabaseM24596b2.rawQuery(str, null) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM24596b2, str, null);
        }
        if (code != 3) {
            throw new IllegalArgumentException("Uri IllegalArgument:" + uri);
        }
        SQLiteDatabase sQLiteDatabaseM24596b3 = m24596b();
        String str2 = "select t_books.bookType,t_books.bookPath,t_books._id,t_books.title,t_books.author,t_books.pageNum,t_recent.pageNo,t_recent.fromType,t_recent.extInfo from t_books,t_recent,t_shelf where t_recent.ssid=t_books._id and t_recent.ssid=t_shelf._id order by t_recent.updateTime desc limit " + ContentUris.parseId(uri);
        return !C0264s.m968a(sQLiteDatabaseM24596b3) ? sQLiteDatabaseM24596b3.rawQuery(str2, null) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM24596b3, str2, null);
    }

    @Override // com.chaoxing.core.dao.AbstractC6767g
    /* renamed from: i */
    public int mo24032i(int code, Uri uri, ContentValues values, String where, String[] whereArgs) {
        if (code == 1) {
            SQLiteDatabase sQLiteDatabaseM24596b = m24596b();
            return !C0264s.m968a(sQLiteDatabaseM24596b) ? sQLiteDatabaseM24596b.update("t_recent", values, where, whereArgs) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM24596b, "t_recent", values, where, whereArgs);
        }
        throw new IllegalArgumentException("Uri IllegalArgument:" + uri);
    }

    /* renamed from: k */
    public static String m24042k() {
        return C0112b.m560a() + ".dao";
    }

    @Override // com.chaoxing.core.dao.AbstractC6767g
    /* renamed from: a */
    public void mo24028a() {
        UriMatcher uriMatcherM24597c = m24597c();
        uriMatcherM24597c.addURI(m24042k(), "recents", 1);
        uriMatcherM24597c.addURI(m24042k(), "recents/top/*", 3);
        uriMatcherM24597c.addURI(m24042k(), "recents/*", 2);
    }
}
