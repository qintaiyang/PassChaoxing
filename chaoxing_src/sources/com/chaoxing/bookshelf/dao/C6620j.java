package com.chaoxing.bookshelf.dao;

import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.text.TextUtils;
import androidx.activity.C0264s;
import com.chaoxing.core.dao.AbstractC6767g;
import com.chaoxing.dao.SqliteShelfDao;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import io.agora.rtc2.internal.CommonUtility;
import p010a9.C0112b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.bookshelf.dao.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6620j extends AbstractC6767g {

    /* renamed from: c */
    public static final int f20505c = 1;

    /* renamed from: d */
    public static final int f20506d = 2;

    /* renamed from: e */
    public static final int f20507e = 3;

    /* renamed from: f */
    public static final int f20508f = 4;

    @Override // com.chaoxing.core.dao.AbstractC6767g
    /* renamed from: e */
    public int mo24029e(int code, Uri uri, String selection, String[] selectionArgs) {
        if (code == 1) {
            SQLiteDatabase sQLiteDatabaseM24596b = m24596b();
            return !C0264s.m968a(sQLiteDatabaseM24596b) ? sQLiteDatabaseM24596b.delete("t_shelf", selection, selectionArgs) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM24596b, "t_shelf", selection, selectionArgs);
        }
        if (code == 2) {
            SQLiteDatabase sQLiteDatabaseM24596b2 = m24596b();
            String[] strArr = {uri.getLastPathSegment()};
            return !C0264s.m968a(sQLiteDatabaseM24596b2) ? sQLiteDatabaseM24596b2.delete("t_shelf", "_id=?", strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM24596b2, "t_shelf", "_id=?", strArr);
        }
        throw new IllegalArgumentException("Uri IllegalArgument:" + uri);
    }

    @Override // com.chaoxing.core.dao.AbstractC6767g
    /* renamed from: g */
    public Uri mo24030g(int code, Uri uri, ContentValues values) {
        if (code != 1) {
            throw new IllegalArgumentException("Uri IllegalArgument:" + uri);
        }
        SQLiteDatabase sQLiteDatabaseM24596b = m24596b();
        long jInsertOrThrow = !C0264s.m968a(sQLiteDatabaseM24596b) ? sQLiteDatabaseM24596b.insertOrThrow("t_shelf", "_id", values) : NBSSQLiteInstrumentation.insertOrThrow(sQLiteDatabaseM24596b, "t_shelf", "_id", values);
        return Uri.withAppendedPath(m24047m(), "/" + jInsertOrThrow);
    }

    @Override // com.chaoxing.core.dao.AbstractC6767g
    /* renamed from: h */
    public Cursor mo24031h(int code, Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        if (code == 3) {
            String str = "t_shelf._id=t_books._id";
            if (selection != null) {
                str = "t_shelf._id=t_books._id and " + selection;
            }
            String str2 = str;
            SQLiteDatabase sQLiteDatabaseM24596b = m24596b();
            String[] strArr = SqliteShelfDao.BOOK_INFO_COLS;
            String str3 = sortOrder == null ? "orderBy desc" : sortOrder;
            return !C0264s.m968a(sQLiteDatabaseM24596b) ? sQLiteDatabaseM24596b.query("t_shelf,t_books", strArr, str2, selectionArgs, null, null, str3) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM24596b, "t_shelf,t_books", strArr, str2, selectionArgs, null, null, str3);
        }
        if (code == 4) {
            String str4 = "t_shelf._id=t_books._id and t_shelf._id='" + uri.getLastPathSegment() + "'";
            if (selection != null) {
                str4 = str4 + " and " + selection;
            }
            String str5 = str4;
            SQLiteDatabase sQLiteDatabaseM24596b2 = m24596b();
            String[] strArr2 = SqliteShelfDao.BOOK_INFO_COLS;
            return !C0264s.m968a(sQLiteDatabaseM24596b2) ? sQLiteDatabaseM24596b2.query("t_shelf,t_books", strArr2, str5, selectionArgs, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM24596b2, "t_shelf,t_books", strArr2, str5, selectionArgs, null, null, null);
        }
        if (code == 1) {
            SQLiteDatabase sQLiteDatabaseM24596b3 = m24596b();
            String str6 = sortOrder == null ? "orderBy desc" : sortOrder;
            return !C0264s.m968a(sQLiteDatabaseM24596b3) ? sQLiteDatabaseM24596b3.query("t_shelf", projection, selection, selectionArgs, null, null, str6) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM24596b3, "t_shelf", projection, selection, selectionArgs, null, null, str6);
        }
        if (code != 2) {
            throw new IllegalArgumentException("Uri IllegalArgument:" + uri);
        }
        String str7 = String.format("%s = '%s'", "_id", uri.getLastPathSegment());
        if (!TextUtils.isEmpty(selection)) {
            str7 = str7 + " and " + selection;
        }
        String str8 = str7;
        SQLiteDatabase sQLiteDatabaseM24596b4 = m24596b();
        return !C0264s.m968a(sQLiteDatabaseM24596b4) ? sQLiteDatabaseM24596b4.query("t_shelf", projection, str8, selectionArgs, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM24596b4, "t_shelf", projection, str8, selectionArgs, null, null, null);
    }

    @Override // com.chaoxing.core.dao.AbstractC6767g
    /* renamed from: i */
    public int mo24032i(int code, Uri uri, ContentValues values, String where, String[] whereArgs) {
        if (code == 1) {
            SQLiteDatabase sQLiteDatabaseM24596b = m24596b();
            return !C0264s.m968a(sQLiteDatabaseM24596b) ? sQLiteDatabaseM24596b.update("t_shelf", values, where, whereArgs) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM24596b, "t_shelf", values, where, whereArgs);
        }
        if (code != 2) {
            throw new IllegalArgumentException("Uri IllegalArgument:" + uri);
        }
        String str = "_id='" + uri.getLastPathSegment() + "'";
        if (where != null) {
            str = where + " and " + str;
        }
        SQLiteDatabase sQLiteDatabaseM24596b2 = m24596b();
        return !C0264s.m968a(sQLiteDatabaseM24596b2) ? sQLiteDatabaseM24596b2.update("t_shelf", values, str, whereArgs) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM24596b2, "t_shelf", values, str, whereArgs);
    }

    /* renamed from: k */
    public static Uri m24045k() {
        return Uri.parse(CommonUtility.PREFIX_URI + m24046l() + "/shelf/books");
    }

    /* renamed from: l */
    public static String m24046l() {
        return C0112b.m560a() + ".dao";
    }

    /* renamed from: m */
    public static Uri m24047m() {
        return Uri.parse(CommonUtility.PREFIX_URI + m24046l() + "/shelf/simple/book/");
    }

    @Override // com.chaoxing.core.dao.AbstractC6767g
    /* renamed from: a */
    public void mo24028a() {
        UriMatcher uriMatcherM24597c = m24597c();
        uriMatcherM24597c.addURI(m24046l(), "shelf/simple/books", 1);
        uriMatcherM24597c.addURI(m24046l(), "shelf/simple/book/*", 2);
        uriMatcherM24597c.addURI(m24046l(), "shelf/books", 3);
        uriMatcherM24597c.addURI(m24046l(), "shelf/book/*", 4);
    }
}
