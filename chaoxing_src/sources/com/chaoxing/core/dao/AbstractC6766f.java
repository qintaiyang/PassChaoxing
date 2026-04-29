package com.chaoxing.core.dao;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.core.dao.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class AbstractC6766f extends ContentProvider {
    private SQLiteDatabase database;
    protected List<AbstractC6767g> models;

    public abstract void addProviderModel(List<AbstractC6767g> models);

    public abstract SQLiteDatabase createDatabase() throws SQLiteException;

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String selection, String[] selectionArgs) {
        for (AbstractC6767g abstractC6767g : this.models) {
            int iM24598d = abstractC6767g.m24598d(uri);
            if (iM24598d != -1) {
                return abstractC6767g.mo24029e(iM24598d, uri, selection, selectionArgs);
            }
        }
        throw new IllegalArgumentException("Uri IllegalArgument:" + uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues values) {
        for (AbstractC6767g abstractC6767g : this.models) {
            int iM24598d = abstractC6767g.m24598d(uri);
            if (iM24598d != -1) {
                return abstractC6767g.mo24030g(iM24598d, uri, values);
            }
        }
        throw new IllegalArgumentException("Uri IllegalArgument:" + uri);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        for (AbstractC6767g abstractC6767g : this.models) {
            int iM24598d = abstractC6767g.m24598d(uri);
            if (iM24598d != -1) {
                return abstractC6767g.mo24031h(iM24598d, uri, projection, selection, selectionArgs, sortOrder);
            }
        }
        throw new IllegalArgumentException("Uri IllegalArgument:" + uri);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues values, String where, String[] whereArgs) {
        for (AbstractC6767g abstractC6767g : this.models) {
            int iM24598d = abstractC6767g.m24598d(uri);
            if (iM24598d != -1) {
                return abstractC6767g.mo24032i(iM24598d, uri, values, where, whereArgs);
            }
        }
        throw new IllegalArgumentException("Uri IllegalArgument:" + uri);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        this.database = createDatabase();
        ArrayList arrayList = new ArrayList();
        this.models = arrayList;
        addProviderModel(arrayList);
        for (AbstractC6767g abstractC6767g : this.models) {
            abstractC6767g.m24600j(this.database);
            abstractC6767g.mo24028a();
        }
        return true;
    }
}
