package com.chaoxing.bookshelf.dao;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.bookshelf.dao.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6611a extends SQLiteOpenHelper {

    /* renamed from: b */
    public static final String f20469b = "a";

    /* renamed from: c */
    public static final String f20470c = "db_book_shelf";

    /* renamed from: d */
    public static final int f20471d = 1;

    /* renamed from: a */
    public Context f20472a;

    public C6611a(Context context) {
        super(context.getApplicationContext(), f20470c, (SQLiteDatabase.CursorFactory) null, 1);
        this.f20472a = context.getApplicationContext();
    }

    public C6611a(Context context, String name, int version) {
        super(context, name, (SQLiteDatabase.CursorFactory) null, version);
        this.f20472a = context;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase db2) throws SQLException {
        C6622l.m24049a(db2);
    }

    public C6611a(Context context, String name, SQLiteDatabase.CursorFactory factory, int version) {
        super(context, name, factory, version);
        this.f20472a = context;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase db2, int oldVersion, int newVersion) {
    }
}
