package com.chaoxing.core.dao;

import android.database.sqlite.SQLiteDatabase;
import android.provider.BaseColumns;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.core.dao.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class AbstractC6770j implements BaseColumns {

    /* renamed from: a */
    public static final String f20976a = " text";

    /* renamed from: b */
    public static final String f20977b = " integer";

    /* renamed from: c */
    public static final String f20978c = " blob";

    /* renamed from: a */
    public abstract String[] mo4379a();

    /* renamed from: b */
    public abstract String[] mo4380b();

    /* renamed from: c */
    public abstract String mo4381c();

    /* renamed from: d */
    public abstract String[] mo4382d();

    /* renamed from: e */
    public boolean mo4383e(SQLiteDatabase db2, int oldVersion, int newVersion) {
        return false;
    }
}
