package cn.fly.mcl.p050c;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import cn.fly.commons.p043a.C2797l;

/* renamed from: cn.fly.mcl.c.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2891a extends SQLiteOpenHelper {

    /* renamed from: a */
    public static final String f3545a;

    /* renamed from: b */
    private static final String f3546b;

    public C2891a(Context context) {
        super(context, "elp_msg.db", (SQLiteDatabase.CursorFactory) null, 1);
    }

    static {
        String strM3050a = C2797l.m3050a("003 eggjfk");
        f3545a = strM3050a;
        f3546b = "CREATE TABLE " + strM3050a + " (workId TEXT PRIMARY KEY,expireTime INTEGER )";
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            SQLiteDatabase.class.getMethod(C2797l.m3050a("007gEfjXgdBfmkkgf"), String.class).invoke(sQLiteDatabase, f3546b);
        } catch (Throwable th) {
            C2892b.m3772a().m3775a(th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i9, int i10) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i9, int i10) {
    }
}
