package cn.fly.mcl.p035c;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import cn.fly.commons.p028a.C2714l;

/* renamed from: cn.fly.mcl.c.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2808a extends SQLiteOpenHelper {

    /* renamed from: a */
    public static final String f3303a;

    /* renamed from: b */
    private static final String f3304b;

    public C2808a(Context context) {
        super(context, "elp_msg.db", (SQLiteDatabase.CursorFactory) null, 1);
    }

    static {
        String strM2750a = C2714l.m2750a("003 eggjfk");
        f3303a = strM2750a;
        f3304b = "CREATE TABLE " + strM2750a + " (workId TEXT PRIMARY KEY,expireTime INTEGER )";
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            SQLiteDatabase.class.getMethod(C2714l.m2750a("007gEfjXgdBfmkkgf"), String.class).invoke(sQLiteDatabase, f3304b);
        } catch (Throwable th) {
            C2809b.m3533a().m3536a(th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
    }
}
