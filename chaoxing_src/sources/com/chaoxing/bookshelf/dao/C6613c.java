package com.chaoxing.bookshelf.dao;

import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.text.TextUtils;
import androidx.activity.C0264s;
import com.chaoxing.core.dao.AbstractC6767g;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import p010a9.C0112b;
import p584ft.AbstractC33148h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.bookshelf.dao.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6613c extends AbstractC6767g {

    /* renamed from: c */
    public static final int f20474c = 1;

    /* renamed from: d */
    public static final int f20475d = 2;

    /* renamed from: e */
    public static final int f20476e = 3;

    /* renamed from: f */
    public static final int f20477f = 4;

    @Override // com.chaoxing.core.dao.AbstractC6767g
    /* renamed from: e */
    public int mo24029e(int code, Uri uri, String selection, String[] selectionArgs) {
        if (code == 1) {
            SQLiteDatabase sQLiteDatabaseM24596b = m24596b();
            return !C0264s.m968a(sQLiteDatabaseM24596b) ? sQLiteDatabaseM24596b.delete("t_books", selection, selectionArgs) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM24596b, "t_books", selection, selectionArgs);
        }
        if (code == 2) {
            SQLiteDatabase sQLiteDatabaseM24596b2 = m24596b();
            String[] strArr = {uri.getLastPathSegment()};
            return !C0264s.m968a(sQLiteDatabaseM24596b2) ? sQLiteDatabaseM24596b2.delete("t_books", "_id=?", strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM24596b2, "t_books", "_id=?", strArr);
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
        long jInsertOrThrow = !C0264s.m968a(sQLiteDatabaseM24596b) ? sQLiteDatabaseM24596b.insertOrThrow("t_books", "_id", values) : NBSSQLiteInstrumentation.insertOrThrow(sQLiteDatabaseM24596b, "t_books", "_id", values);
        return Uri.withAppendedPath(AbstractC33148h.f127446q, "/" + jInsertOrThrow);
    }

    @Override // com.chaoxing.core.dao.AbstractC6767g
    /* renamed from: h */
    public Cursor mo24031h(int code, Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        try {
            if (code == 1) {
                SQLiteDatabase sQLiteDatabaseM24596b = m24596b();
                return !C0264s.m968a(sQLiteDatabaseM24596b) ? sQLiteDatabaseM24596b.query("t_books", projection, selection, selectionArgs, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM24596b, "t_books", projection, selection, selectionArgs, null, null, null);
            }
            if (code == 2) {
                String str = "_id='" + uri.getLastPathSegment() + "'";
                if (!TextUtils.isEmpty(selection)) {
                    str = str + " and " + selection;
                }
                String str2 = str;
                SQLiteDatabase sQLiteDatabaseM24596b2 = m24596b();
                return !C0264s.m968a(sQLiteDatabaseM24596b2) ? sQLiteDatabaseM24596b2.query("t_books", projection, str2, selectionArgs, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM24596b2, "t_books", projection, str2, selectionArgs, null, null, null);
            }
            if (code == 3) {
                String str3 = "bookPath= '" + uri.getLastPathSegment() + "'";
                if (!TextUtils.isEmpty(selection)) {
                    str3 = str3 + " and " + selection;
                }
                String str4 = str3;
                SQLiteDatabase sQLiteDatabaseM24596b3 = m24596b();
                return !C0264s.m968a(sQLiteDatabaseM24596b3) ? sQLiteDatabaseM24596b3.query("t_books", projection, str4, selectionArgs, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM24596b3, "t_books", projection, str4, selectionArgs, null, null, null);
            }
            if (code != 4) {
                throw new IllegalArgumentException("Uri IllegalArgument:" + uri);
            }
            String str5 = "md5= '" + uri.getLastPathSegment() + "'";
            if (!TextUtils.isEmpty(selection)) {
                str5 = str5 + " and " + selection;
            }
            String str6 = str5;
            SQLiteDatabase sQLiteDatabaseM24596b4 = m24596b();
            return !C0264s.m968a(sQLiteDatabaseM24596b4) ? sQLiteDatabaseM24596b4.query("t_books", projection, str6, selectionArgs, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM24596b4, "t_books", projection, str6, selectionArgs, null, null, null);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    @Override // com.chaoxing.core.dao.AbstractC6767g
    /* renamed from: i */
    public int mo24032i(int code, Uri uri, ContentValues values, String where, String[] whereArgs) {
        if (code == 1) {
            SQLiteDatabase sQLiteDatabaseM24596b = m24596b();
            return !C0264s.m968a(sQLiteDatabaseM24596b) ? sQLiteDatabaseM24596b.update("t_books", values, where, whereArgs) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM24596b, "t_books", values, where, whereArgs);
        }
        if (code != 2) {
            throw new IllegalArgumentException("Uri IllegalArgument:" + uri);
        }
        String str = "_id='" + uri.getLastPathSegment() + "'";
        if (where != null) {
            str = where + " and " + str;
        }
        SQLiteDatabase sQLiteDatabaseM24596b2 = m24596b();
        return !C0264s.m968a(sQLiteDatabaseM24596b2) ? sQLiteDatabaseM24596b2.update("t_books", values, str, whereArgs) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM24596b2, "t_books", values, str, whereArgs);
    }

    /* renamed from: k */
    public static String m24027k() {
        return C0112b.m560a() + ".dao";
    }

    @Override // com.chaoxing.core.dao.AbstractC6767g
    /* renamed from: a */
    public void mo24028a() {
        UriMatcher uriMatcherM24597c = m24597c();
        uriMatcherM24597c.addURI(m24027k(), "books", 1);
        uriMatcherM24597c.addURI(m24027k(), "book/md5/*", 4);
        uriMatcherM24597c.addURI(m24027k(), "book/*", 2);
        uriMatcherM24597c.addURI(m24027k(), "bookpath/*", 3);
    }
}
