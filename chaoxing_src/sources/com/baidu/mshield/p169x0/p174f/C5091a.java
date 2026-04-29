package com.baidu.mshield.p169x0.p174f;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import androidx.activity.C0264s;
import com.baidu.mshield.p169x0.p171d.C5078a;
import com.baidu.mshield.p169x0.p171d.C5081d;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.baidu.mshield.x0.f.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5091a {

    /* renamed from: a */
    public static C5091a f14414a;

    /* renamed from: d */
    public a f14417d;

    /* renamed from: e */
    public SQLiteDatabase f14418e;

    /* renamed from: b */
    public String f14415b = "msvolcano.db";

    /* renamed from: c */
    public int f14416c = 1;

    /* renamed from: f */
    public String f14419f = "msal";

    /* renamed from: g */
    public String f14420g = "CREATE TABLE IF NOT EXISTS " + this.f14419f + "(a TEXT PRIMARY KEY ON CONFLICT ABORT,b INTEGER,c TEXT)";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.mshield.x0.f.a$a */
    public class a extends SQLiteOpenHelper {
        public a(Context context) {
            super(context, C5091a.this.f14415b, (SQLiteDatabase.CursorFactory) null, C5091a.this.f14416c);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            try {
                String str = C5091a.this.f14420g;
                if (C0264s.m968a(sQLiteDatabase)) {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, str);
                } else {
                    sQLiteDatabase.execSQL(str);
                }
            } catch (Throwable th2) {
                C5081d.m15594a(th2);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
        }
    }

    /* renamed from: a */
    public static synchronized C5091a m15649a(Context context) {
        try {
            if (f14414a == null) {
                f14414a = new C5091a(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f14414a;
    }

    /* renamed from: b */
    public final boolean m15655b(String str) {
        SQLiteDatabase sQLiteDatabase = this.f14418e;
        boolean z11 = false;
        if (sQLiteDatabase == null) {
            return false;
        }
        Cursor cursorQuery = null;
        try {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabase, this.f14419f, null, "a=?", new String[]{str}, null, null, null);
            if (cursorQuery != null) {
                if (cursorQuery.getCount() > 0) {
                    z11 = true;
                }
            }
            if (cursorQuery == null || cursorQuery.isClosed()) {
                return z11;
            }
        } catch (Throwable th2) {
            try {
                C5081d.m15594a(th2);
                if (cursorQuery != null && !cursorQuery.isClosed()) {
                }
            } finally {
            }
        }
        cursorQuery.close();
        return z11;
    }

    public C5091a(Context context) {
        try {
            context.getApplicationContext();
            a aVar = new a(context.getApplicationContext());
            this.f14417d = aVar;
            this.f14418e = aVar.getWritableDatabase();
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
        }
    }

    /* renamed from: a */
    public int m15652a(C5078a c5078a) {
        if (c5078a != null && this.f14418e != null) {
            try {
                String strM15600b = C5081d.m15600b(c5078a.f14383a);
                if (!TextUtils.isEmpty(strM15600b)) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("a", strM15600b);
                    contentValues.put("b", Integer.valueOf(c5078a.f14384b));
                    contentValues.put("c", Long.valueOf(c5078a.f14385c));
                    if (m15655b(strM15600b)) {
                        SQLiteDatabase sQLiteDatabase = this.f14418e;
                        String str = this.f14419f;
                        String[] strArr = {strM15600b};
                        return !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.update(str, contentValues, "a= ?", strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabase, str, contentValues, "a= ?", strArr);
                    }
                    SQLiteDatabase sQLiteDatabase2 = this.f14418e;
                    String str2 = this.f14419f;
                    return (int) (!C0264s.m968a(sQLiteDatabase2) ? sQLiteDatabase2.insert(str2, null, contentValues) : NBSSQLiteInstrumentation.insert(sQLiteDatabase2, str2, null, contentValues));
                }
            } catch (Throwable th2) {
                C5081d.m15594a(th2);
            }
        }
        return 0;
    }

    /* renamed from: a */
    public C5078a m15653a(String str) {
        Throwable th2;
        Cursor cursor;
        Throwable th3;
        C5078a c5078a;
        String strM15600b;
        C5078a c5078a2 = null;
        if (this.f14418e != null) {
            try {
                strM15600b = C5081d.m15600b(str);
            } catch (Throwable th4) {
                th2 = th4;
                cursor = null;
            }
            if (!TextUtils.isEmpty(strM15600b)) {
                SQLiteDatabase sQLiteDatabase = this.f14418e;
                String str2 = this.f14419f;
                String[] strArr = {strM15600b};
                Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(str2, null, "a=?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, str2, null, "a=?", strArr, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.getCount() > 0) {
                            while (cursorQuery.moveToNext()) {
                                c5078a = new C5078a();
                                try {
                                    c5078a.f14383a = C5081d.m15582a(cursorQuery.getString(cursorQuery.getColumnIndex("a")));
                                    c5078a.f14384b = cursorQuery.getInt(cursorQuery.getColumnIndex("b"));
                                    c5078a.f14385c = Long.parseLong(cursorQuery.getString(cursorQuery.getColumnIndex("c")));
                                    c5078a2 = c5078a;
                                } catch (Throwable th5) {
                                    th3 = th5;
                                    try {
                                        C5081d.m15594a(th3);
                                        if (cursorQuery == null && !cursorQuery.isClosed()) {
                                            c5078a2 = c5078a;
                                            cursorQuery.close();
                                            return c5078a2;
                                        }
                                    } catch (Throwable th6) {
                                        if (cursorQuery != null && !cursorQuery.isClosed()) {
                                            cursorQuery.close();
                                        }
                                        throw th6;
                                    }
                                }
                            }
                        }
                    } catch (Throwable th7) {
                        cursor = cursorQuery;
                        th2 = th7;
                        Cursor cursor2 = cursor;
                        th3 = th2;
                        cursorQuery = cursor2;
                        c5078a = c5078a2;
                        C5081d.m15594a(th3);
                        return cursorQuery == null ? c5078a : c5078a;
                    }
                }
                if (cursorQuery == null || cursorQuery.isClosed()) {
                    return c5078a2;
                }
                cursorQuery.close();
                return c5078a2;
            }
        }
        return null;
    }

    /* renamed from: a */
    public List<C5078a> m15654a() {
        Cursor cursorQuery = null;
        if (this.f14418e == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            SQLiteDatabase sQLiteDatabase = this.f14418e;
            String str = this.f14419f;
            cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(str, null, null, null, null, null, "b DESC") : NBSSQLiteInstrumentation.query(sQLiteDatabase, str, null, null, null, null, null, "b DESC");
            if (cursorQuery != null && cursorQuery.getCount() > 0) {
                while (cursorQuery.moveToNext()) {
                    C5078a c5078a = new C5078a();
                    c5078a.f14383a = C5081d.m15582a(cursorQuery.getString(cursorQuery.getColumnIndex("a")));
                    c5078a.f14384b = cursorQuery.getInt(cursorQuery.getColumnIndex("b"));
                    c5078a.f14385c = Long.parseLong(cursorQuery.getString(cursorQuery.getColumnIndex("c")));
                    arrayList.add(c5078a);
                }
            }
        } catch (Throwable th2) {
            try {
                C5081d.m15594a(th2);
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
