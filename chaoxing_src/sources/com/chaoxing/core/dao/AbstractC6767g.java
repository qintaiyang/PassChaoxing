package com.chaoxing.core.dao;

import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.core.dao.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class AbstractC6767g {

    /* renamed from: a */
    public UriMatcher f20933a = new UriMatcher(-1);

    /* renamed from: b */
    public SQLiteDatabase f20934b;

    /* renamed from: a */
    public abstract void mo24028a();

    /* renamed from: e */
    public abstract int mo24029e(int code, Uri uri, String selection, String[] selectionArgs);

    /* renamed from: f */
    public String m24599f(int code, Uri uri) {
        return null;
    }

    /* renamed from: g */
    public abstract Uri mo24030g(int code, Uri uri, ContentValues values);

    /* renamed from: h */
    public abstract Cursor mo24031h(int code, Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder);

    /* renamed from: i */
    public abstract int mo24032i(int code, Uri uri, ContentValues values, String where, String[] whereArgs);

    /* renamed from: b */
    public SQLiteDatabase m24596b() {
        return this.f20934b;
    }

    /* renamed from: c */
    public UriMatcher m24597c() {
        return this.f20933a;
    }

    /* renamed from: j */
    public void m24600j(SQLiteDatabase database) {
        this.f20934b = database;
    }

    /* renamed from: d */
    public int m24598d(Uri uri) {
        return m24597c().match(uri);
    }
}
