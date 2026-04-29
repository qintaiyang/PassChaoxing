package cn.fly.mcl.p083c;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import cn.fly.commons.p076a.C3313l;

/* renamed from: cn.fly.mcl.c.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3407a extends SQLiteOpenHelper {

    /* renamed from: a */
    public static final String f5252a;

    /* renamed from: b */
    private static final String f5253b;

    public C3407a(Context context) {
        super(context, "elp_msg.db", (SQLiteDatabase.CursorFactory) null, 1);
    }

    static {
        String strM6341a = C3313l.m6341a("003 eggjfk");
        f5252a = strM6341a;
        f5253b = "CREATE TABLE " + strM6341a + " (workId TEXT PRIMARY KEY,expireTime INTEGER )";
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            SQLiteDatabase.class.getMethod(C3313l.m6341a("007gEfjXgdBfmkkgf"), String.class).invoke(sQLiteDatabase, f5253b);
        } catch (Throwable th2) {
            C3408b.m7063a().m7066a(th2);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
    }
}
