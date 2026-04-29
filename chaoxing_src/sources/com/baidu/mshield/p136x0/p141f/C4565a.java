package com.baidu.mshield.p136x0.p141f;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import androidx.activity.C0069s;
import com.baidu.mshield.p136x0.p138d.C4552a;
import com.baidu.mshield.p136x0.p138d.C4555d;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.baidu.mshield.x0.f.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4565a {

    /* renamed from: a */
    public static C4565a f12687a;

    /* renamed from: d */
    public a f12690d;

    /* renamed from: e */
    public SQLiteDatabase f12691e;

    /* renamed from: b */
    public String f12688b = "msvolcano.db";

    /* renamed from: c */
    public int f12689c = 1;

    /* renamed from: f */
    public String f12692f = "msal";

    /* renamed from: g */
    public String f12693g = "CREATE TABLE IF NOT EXISTS " + this.f12692f + "(a TEXT PRIMARY KEY ON CONFLICT ABORT,b INTEGER,c TEXT)";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.mshield.x0.f.a$a */
    public class a extends SQLiteOpenHelper {
        public a(Context context) {
            super(context, C4565a.this.f12688b, (SQLiteDatabase.CursorFactory) null, C4565a.this.f12689c);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            try {
                String str = C4565a.this.f12693g;
                if (C0069s.m32a(sQLiteDatabase)) {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, str);
                } else {
                    sQLiteDatabase.execSQL(str);
                }
            } catch (Throwable th) {
                C4555d.m12313a(th);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i9, int i10) {
        }
    }

    /* renamed from: a */
    public static synchronized C4565a m12368a(Context context) {
        try {
            if (f12687a == null) {
                f12687a = new C4565a(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f12687a;
    }

    /* renamed from: b */
    public final boolean m12374b(String str) {
        SQLiteDatabase sQLiteDatabase = this.f12691e;
        boolean z9 = false;
        if (sQLiteDatabase == null) {
            return false;
        }
        Cursor cursorQuery = null;
        try {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabase, this.f12692f, (String[]) null, "a=?", new String[]{str}, (String) null, (String) null, (String) null);
            if (cursorQuery != null) {
                if (cursorQuery.getCount() > 0) {
                    z9 = true;
                }
            }
            if (cursorQuery == null || cursorQuery.isClosed()) {
                return z9;
            }
        } catch (Throwable th) {
            try {
                C4555d.m12313a(th);
                if (cursorQuery != null && !cursorQuery.isClosed()) {
                }
            } finally {
            }
        }
        cursorQuery.close();
        return z9;
    }

    public C4565a(Context context) {
        try {
            context.getApplicationContext();
            a aVar = new a(context.getApplicationContext());
            this.f12690d = aVar;
            this.f12691e = aVar.getWritableDatabase();
        } catch (Throwable th) {
            C4555d.m12313a(th);
        }
    }

    /* renamed from: a */
    public int m12371a(C4552a c4552a) {
        if (c4552a != null && this.f12691e != null) {
            try {
                String strM12319b = C4555d.m12319b(c4552a.f12656a);
                if (!TextUtils.isEmpty(strM12319b)) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("a", strM12319b);
                    contentValues.put("b", Integer.valueOf(c4552a.f12657b));
                    contentValues.put("c", Long.valueOf(c4552a.f12658c));
                    if (m12374b(strM12319b)) {
                        SQLiteDatabase sQLiteDatabase = this.f12691e;
                        String str = this.f12692f;
                        String[] strArr = {strM12319b};
                        return !C0069s.m32a(sQLiteDatabase) ? sQLiteDatabase.update(str, contentValues, "a= ?", strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabase, str, contentValues, "a= ?", strArr);
                    }
                    SQLiteDatabase sQLiteDatabase2 = this.f12691e;
                    String str2 = this.f12692f;
                    return (int) (!C0069s.m32a(sQLiteDatabase2) ? sQLiteDatabase2.insert(str2, null, contentValues) : NBSSQLiteInstrumentation.insert(sQLiteDatabase2, str2, (String) null, contentValues));
                }
            } catch (Throwable th) {
                C4555d.m12313a(th);
            }
        }
        return 0;
    }

    /* renamed from: a */
    public C4552a m12372a(String str) {
        Throwable th;
        Cursor cursor;
        Throwable th2;
        C4552a c4552a;
        String strM12319b;
        C4552a c4552a2 = null;
        if (this.f12691e != null) {
            try {
                strM12319b = C4555d.m12319b(str);
            } catch (Throwable th3) {
                th = th3;
                cursor = null;
            }
            if (!TextUtils.isEmpty(strM12319b)) {
                SQLiteDatabase sQLiteDatabase = this.f12691e;
                String str2 = this.f12692f;
                String[] strArr = {strM12319b};
                Cursor cursorQuery = !C0069s.m32a(sQLiteDatabase) ? sQLiteDatabase.query(str2, null, "a=?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, str2, (String[]) null, "a=?", strArr, (String) null, (String) null, (String) null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.getCount() > 0) {
                            while (cursorQuery.moveToNext()) {
                                c4552a = new C4552a();
                                try {
                                    c4552a.f12656a = C4555d.m12301a(cursorQuery.getString(cursorQuery.getColumnIndex("a")));
                                    c4552a.f12657b = cursorQuery.getInt(cursorQuery.getColumnIndex("b"));
                                    c4552a.f12658c = Long.parseLong(cursorQuery.getString(cursorQuery.getColumnIndex("c")));
                                    c4552a2 = c4552a;
                                } catch (Throwable th4) {
                                    th2 = th4;
                                    try {
                                        C4555d.m12313a(th2);
                                        if (cursorQuery == null && !cursorQuery.isClosed()) {
                                            c4552a2 = c4552a;
                                            cursorQuery.close();
                                            return c4552a2;
                                        }
                                    } catch (Throwable th5) {
                                        if (cursorQuery != null && !cursorQuery.isClosed()) {
                                            cursorQuery.close();
                                        }
                                        throw th5;
                                    }
                                }
                            }
                        }
                    } catch (Throwable th6) {
                        cursor = cursorQuery;
                        th = th6;
                        Cursor cursor2 = cursor;
                        th2 = th;
                        cursorQuery = cursor2;
                        c4552a = c4552a2;
                        C4555d.m12313a(th2);
                        return cursorQuery == null ? c4552a : c4552a;
                    }
                }
                if (cursorQuery == null || cursorQuery.isClosed()) {
                    return c4552a2;
                }
                cursorQuery.close();
                return c4552a2;
            }
        }
        return null;
    }

    /* renamed from: a */
    public List<C4552a> m12373a() {
        Cursor cursorQuery = null;
        if (this.f12691e == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            SQLiteDatabase sQLiteDatabase = this.f12691e;
            String str = this.f12692f;
            cursorQuery = !C0069s.m32a(sQLiteDatabase) ? sQLiteDatabase.query(str, null, null, null, null, null, "b DESC") : NBSSQLiteInstrumentation.query(sQLiteDatabase, str, (String[]) null, (String) null, (String[]) null, (String) null, (String) null, "b DESC");
            if (cursorQuery != null && cursorQuery.getCount() > 0) {
                while (cursorQuery.moveToNext()) {
                    C4552a c4552a = new C4552a();
                    c4552a.f12656a = C4555d.m12301a(cursorQuery.getString(cursorQuery.getColumnIndex("a")));
                    c4552a.f12657b = cursorQuery.getInt(cursorQuery.getColumnIndex("b"));
                    c4552a.f12658c = Long.parseLong(cursorQuery.getString(cursorQuery.getColumnIndex("c")));
                    arrayList.add(c4552a);
                }
            }
        } catch (Throwable th) {
            try {
                C4555d.m12313a(th);
            } finally {
                if (cursorQuery != null && !cursorQuery.isClosed()) {
                    cursorQuery.close();
                }
            }
        }
        if (cursorQuery != null && !cursorQuery.isClosed()) {
        }
        return arrayList;
    }
}
