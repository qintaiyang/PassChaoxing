package br;

import android.database.sqlite.SQLiteDatabase;
import android.provider.BaseColumns;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: br.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public abstract class AbstractC3014b implements BaseColumns {

    /* renamed from: a */
    public static final String f3264a = " text";

    /* renamed from: b */
    public static final String f3265b = " integer";

    /* renamed from: c */
    public static final String f3266c = " blob";

    /* renamed from: a */
    public abstract String[] mo4580a();

    /* renamed from: b */
    public abstract String[] mo4581b();

    /* renamed from: c */
    public abstract String mo4582c();

    /* renamed from: d */
    public abstract String[] mo4583d();

    /* renamed from: e */
    public boolean m4584e(SQLiteDatabase db2, int oldVersion, int newVersion) {
        return false;
    }
}
