package com.baidu.mshield.p129rp.p131c;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Base64;
import androidx.activity.C0069s;
import cn.bingoogolapple.swipebacklayout.C2706d;
import com.baidu.mshield.p121ac.C4500F;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.mshield.p129rp.p132d.C4531a;
import com.baidu.mshield.p129rp.p135f.C4534a;
import com.baidu.mshield.sharedpreferences.C4535a;
import com.baidu.mshield.utility.C4538a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.baidu.mshield.rp.c.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4530a {

    /* renamed from: a */
    public static C4530a f12578a;

    /* renamed from: b */
    public a f12579b;

    /* renamed from: c */
    public SQLiteDatabase f12580c;

    /* renamed from: d */
    public Context f12581d;

    /* renamed from: a */
    public static synchronized C4530a m12093a(Context context) {
        try {
            if (f12578a == null) {
                f12578a = new C4530a(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f12578a;
    }

    /* renamed from: b */
    public boolean m12102b(String str) {
        boolean z9 = true;
        Cursor cursorQuery = null;
        try {
            try {
                String[] strArr = {str};
                SQLiteDatabase sQLiteDatabase = this.f12580c;
                cursorQuery = !C0069s.m32a(sQLiteDatabase) ? sQLiteDatabase.query("c", null, "b=?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, "c", (String[]) null, "b=?", strArr, (String) null, (String) null, (String) null);
                if (cursorQuery != null) {
                    if (cursorQuery.getCount() > 0) {
                        z9 = false;
                    }
                }
                if (cursorQuery == null) {
                    return z9;
                }
                cursorQuery.close();
                return z9;
            } catch (Throwable th) {
                C4538a.m12229a(th);
                return true;
            }
        } catch (Throwable th2) {
            try {
                C4538a.m12229a(th2);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return true;
            } finally {
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.mshield.rp.c.a$a */
    public class a extends SQLiteOpenHelper {
        public a(C4530a c4530a, Context context) {
            super(context, "msre.db", (SQLiteDatabase.CursorFactory) null, 1);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
            if (!C0069s.m32a(sQLiteDatabase)) {
                sQLiteDatabase.execSQL("create table if not exists r(a integer primary key autoincrement, b text, c integer, e integer,f integer,h text, g integer, i integer, j text, d long);");
            } else {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "create table if not exists r(a integer primary key autoincrement, b text, c integer, e integer,f integer,h text, g integer, i integer, j text, d long);");
            }
            if (!C0069s.m32a(sQLiteDatabase)) {
                sQLiteDatabase.execSQL("create table if not exists c(a integer primary key autoincrement, b text); ");
            } else {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "create table if not exists c(a integer primary key autoincrement, b text); ");
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i9, int i10) {
        }
    }

    /* renamed from: c */
    public List<C4531a> m12103c() {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = this.f12580c;
                cursorQuery = !C0069s.m32a(sQLiteDatabase) ? sQLiteDatabase.query("r", null, "i=5", null, null, null, "d desc", "100") : NBSSQLiteInstrumentation.query(sQLiteDatabase, "r", (String[]) null, "i=5", (String[]) null, (String) null, (String) null, "d desc", "100");
                if (cursorQuery != null) {
                    while (cursorQuery.moveToNext()) {
                        C4531a c4531a = new C4531a();
                        c4531a.f12582a = cursorQuery.getInt(cursorQuery.getColumnIndex("a"));
                        c4531a.f12583b = cursorQuery.getString(cursorQuery.getColumnIndex("b"));
                        c4531a.f12584c = cursorQuery.getInt(cursorQuery.getColumnIndex("c"));
                        c4531a.f12586e = cursorQuery.getLong(cursorQuery.getColumnIndex(C2706d.f2295l));
                        c4531a.f12587f = cursorQuery.getInt(cursorQuery.getColumnIndex("g"));
                        c4531a.f12588g = cursorQuery.getInt(cursorQuery.getColumnIndex("e"));
                        c4531a.f12589h = cursorQuery.getInt(cursorQuery.getColumnIndex("f"));
                        c4531a.f12590i = cursorQuery.getInt(cursorQuery.getColumnIndex("i"));
                        c4531a.f12591j = cursorQuery.getString(cursorQuery.getColumnIndex("j"));
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex("h"));
                        try {
                            string = new String(C4500F.getInstance().mo11969ad(Base64.decode(string, 0), "xVOTuxgN3lkRN2v4".getBytes("utf-8")));
                        } catch (Exception e10) {
                            C4538a.m12229a(e10);
                        }
                        c4531a.f12585d = string;
                        arrayList.add(c4531a);
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Throwable th) {
                try {
                    C4538a.m12229a(th);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                } finally {
                }
            }
        } catch (Throwable th2) {
            C4538a.m12229a(th2);
        }
        return arrayList;
    }

    /* renamed from: d */
    public final void m12104d() {
        try {
            this.f12580c = this.f12579b.getWritableDatabase();
        } catch (Throwable th) {
            C4538a.m12229a(th);
        }
    }

    public C4530a(Context context) {
        this.f12581d = context;
        this.f12579b = new a(this, context);
        C4535a.m12132a(context);
        m12104d();
    }

    /* renamed from: a */
    public long m12097a(C4531a c4531a) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("b", c4531a.f12583b);
            contentValues.put("c", Integer.valueOf(c4531a.f12584c));
            contentValues.put(C2706d.f2295l, Long.valueOf(c4531a.f12586e));
            contentValues.put("e", Integer.valueOf(c4531a.f12588g));
            contentValues.put("g", Integer.valueOf(c4531a.f12587f));
            contentValues.put("f", Integer.valueOf(c4531a.f12589h));
            contentValues.put("i", Integer.valueOf(c4531a.f12590i));
            contentValues.put("j", c4531a.f12591j);
            String strEncodeToString = c4531a.f12585d;
            try {
                strEncodeToString = Base64.encodeToString(C4500F.getInstance().mo11970ae(strEncodeToString.getBytes(), "xVOTuxgN3lkRN2v4".getBytes("utf-8")), 0);
            } catch (Exception e10) {
                C4538a.m12229a(e10);
            }
            contentValues.put("h", strEncodeToString);
            try {
                SQLiteDatabase sQLiteDatabase = this.f12580c;
                return !C0069s.m32a(sQLiteDatabase) ? sQLiteDatabase.insert("r", null, contentValues) : NBSSQLiteInstrumentation.insert(sQLiteDatabase, "r", (String) null, contentValues);
            } catch (Throwable th) {
                C4538a.m12229a(th);
                return -1L;
            }
        } catch (Throwable th2) {
            C4538a.m12229a(th2);
            return -1L;
        }
    }

    /* renamed from: b */
    public List<C4531a> m12101b(int i9) {
        String str;
        Cursor cursor;
        Cursor cursorQuery;
        ArrayList arrayList = new ArrayList();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C4535a c4535aM12132a = C4535a.m12132a(this.f12581d);
            int iM12138F = c4535aM12132a.m12138F() * 3600000;
            if (i9 == 2) {
                str = "(d <= (" + jCurrentTimeMillis + "-e*3600000) or e=0 )";
            } else {
                str = "(d <= (" + jCurrentTimeMillis + "-e*3600000) or e=0 ) and (g!=2 or " + C2706d.f2295l + "<=" + (jCurrentTimeMillis - iM12138F) + ")";
            }
            String str2 = str;
            try {
                try {
                    if (i9 == 2) {
                        SQLiteDatabase sQLiteDatabase = this.f12580c;
                        String string = Integer.toString(100);
                        cursorQuery = !C0069s.m32a(sQLiteDatabase) ? sQLiteDatabase.query("r", null, str2, null, null, null, "d desc", string) : NBSSQLiteInstrumentation.query(sQLiteDatabase, "r", (String[]) null, str2, (String[]) null, (String) null, (String) null, "d desc", string);
                    } else {
                        int iM12177h = c4535aM12132a.m12177h();
                        SQLiteDatabase sQLiteDatabase2 = this.f12580c;
                        String string2 = Integer.toString(iM12177h);
                        cursorQuery = !C0069s.m32a(sQLiteDatabase2) ? sQLiteDatabase2.query("r", null, str2, null, null, null, "d desc", string2) : NBSSQLiteInstrumentation.query(sQLiteDatabase2, "r", (String[]) null, str2, (String[]) null, (String) null, (String) null, "d desc", string2);
                    }
                    cursor = cursorQuery;
                    if (cursor != null) {
                        while (cursor.moveToNext()) {
                            try {
                                C4531a c4531a = new C4531a();
                                c4531a.f12582a = cursor.getInt(cursor.getColumnIndex("a"));
                                c4531a.f12583b = cursor.getString(cursor.getColumnIndex("b"));
                                c4531a.f12584c = cursor.getInt(cursor.getColumnIndex("c"));
                                c4531a.f12586e = cursor.getLong(cursor.getColumnIndex(C2706d.f2295l));
                                c4531a.f12587f = cursor.getInt(cursor.getColumnIndex("g"));
                                c4531a.f12588g = cursor.getInt(cursor.getColumnIndex("e"));
                                c4531a.f12589h = cursor.getInt(cursor.getColumnIndex("f"));
                                c4531a.f12590i = cursor.getInt(cursor.getColumnIndex("i"));
                                c4531a.f12591j = cursor.getString(cursor.getColumnIndex("j"));
                                String string3 = cursor.getString(cursor.getColumnIndex("h"));
                                try {
                                    string3 = new String(C4500F.getInstance().mo11969ad(Base64.decode(string3, 0), "xVOTuxgN3lkRN2v4".getBytes("utf-8")));
                                } catch (Exception e10) {
                                    C4538a.m12229a(e10);
                                }
                                c4531a.f12585d = string3;
                                arrayList.add(c4531a);
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    C4538a.m12229a(th);
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    return arrayList;
                                } finally {
                                }
                            }
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor = null;
                }
                if (cursor != null) {
                    cursor.close();
                }
            } catch (Throwable th3) {
                C4538a.m12229a(th3);
            }
        } catch (Throwable th4) {
            C4538a.m12229a(th4);
        }
        return arrayList;
    }

    /* renamed from: a */
    public long m12098a(String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("b", str);
        try {
            SQLiteDatabase sQLiteDatabase = this.f12580c;
            return !C0069s.m32a(sQLiteDatabase) ? sQLiteDatabase.insert("c", null, contentValues) : NBSSQLiteInstrumentation.insert(sQLiteDatabase, "c", (String) null, contentValues);
        } catch (Throwable th) {
            C4538a.m12229a(th);
            return -1L;
        }
    }

    /* renamed from: a */
    public int m12095a(int i9) {
        try {
            SQLiteDatabase sQLiteDatabase = this.f12580c;
            String[] strArr = {i9 + ""};
            return !C0069s.m32a(sQLiteDatabase) ? sQLiteDatabase.delete("r", "a=?", strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabase, "r", "a=?", strArr);
        } catch (Throwable th) {
            C4538a.m12229a(th);
            return -1;
        }
    }

    /* renamed from: a */
    public int m12096a(List<Integer> list) {
        int iM12095a = -1;
        try {
            this.f12580c.beginTransaction();
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                iM12095a = m12095a(it.next().intValue());
                if (iM12095a <= 0) {
                    C4534a.f12596a = System.currentTimeMillis();
                }
            }
            this.f12580c.setTransactionSuccessful();
            try {
                this.f12580c.endTransaction();
            } catch (Throwable th) {
                C4538a.m12229a(th);
                C4534a.f12596a = System.currentTimeMillis();
            }
        } catch (Throwable th2) {
            try {
                C4538a.m12229a(th2);
                C4534a.f12596a = System.currentTimeMillis();
            } finally {
                try {
                    this.f12580c.endTransaction();
                } catch (Throwable th3) {
                    C4538a.m12229a(th3);
                    C4534a.f12596a = System.currentTimeMillis();
                }
            }
        }
        return iM12095a;
    }

    /* renamed from: a */
    public List<C4531a> m12099a(boolean z9, int i9) {
        String str;
        Cursor cursor;
        Cursor cursorQuery;
        ArrayList arrayList = new ArrayList();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (z9) {
                str = "(d < (" + jCurrentTimeMillis + "-f*3600000) and f!= 0)";
            } else {
                str = "d<=" + (jCurrentTimeMillis - 259200000);
            }
            String str2 = str;
            try {
                try {
                    if (i9 == 2) {
                        SQLiteDatabase sQLiteDatabase = this.f12580c;
                        cursorQuery = !C0069s.m32a(sQLiteDatabase) ? sQLiteDatabase.query("r", null, str2, null, null, null, "d desc", "100") : NBSSQLiteInstrumentation.query(sQLiteDatabase, "r", (String[]) null, str2, (String[]) null, (String) null, (String) null, "d desc", "100");
                    } else {
                        int iM12177h = C4535a.m12132a(this.f12581d).m12177h();
                        C4510a.m12010b("sj-trigger report 3g limit" + Integer.toString(iM12177h));
                        SQLiteDatabase sQLiteDatabase2 = this.f12580c;
                        String string = Integer.toString(iM12177h);
                        cursorQuery = !C0069s.m32a(sQLiteDatabase2) ? sQLiteDatabase2.query("r", null, str2, null, null, null, "d desc", string) : NBSSQLiteInstrumentation.query(sQLiteDatabase2, "r", (String[]) null, str2, (String[]) null, (String) null, (String) null, "d desc", string);
                    }
                    cursor = cursorQuery;
                    if (cursor != null) {
                        while (cursor.moveToNext()) {
                            try {
                                C4531a c4531a = new C4531a();
                                c4531a.f12582a = cursor.getInt(cursor.getColumnIndex("a"));
                                c4531a.f12583b = cursor.getString(cursor.getColumnIndex("b"));
                                c4531a.f12584c = cursor.getInt(cursor.getColumnIndex("c"));
                                c4531a.f12586e = cursor.getLong(cursor.getColumnIndex(C2706d.f2295l));
                                c4531a.f12587f = cursor.getInt(cursor.getColumnIndex("g"));
                                c4531a.f12588g = cursor.getInt(cursor.getColumnIndex("e"));
                                c4531a.f12589h = cursor.getInt(cursor.getColumnIndex("f"));
                                c4531a.f12590i = cursor.getInt(cursor.getColumnIndex("i"));
                                c4531a.f12591j = cursor.getString(cursor.getColumnIndex("j"));
                                String string2 = cursor.getString(cursor.getColumnIndex("h"));
                                try {
                                    string2 = new String(C4500F.getInstance().mo11969ad(Base64.decode(string2, 0), "xVOTuxgN3lkRN2v4".getBytes("utf-8")));
                                } catch (Exception e10) {
                                    C4538a.m12229a(e10);
                                }
                                c4531a.f12585d = string2;
                                arrayList.add(c4531a);
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    C4538a.m12229a(th);
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    return arrayList;
                                } finally {
                                }
                            }
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor = null;
                }
                if (cursor != null) {
                    cursor.close();
                }
            } catch (Throwable th3) {
                C4538a.m12229a(th3);
            }
        } catch (Throwable th4) {
            C4538a.m12229a(th4);
        }
        return arrayList;
    }

    /* renamed from: b */
    public int m12100b() {
        Cursor cursorQuery = null;
        int count = 0;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = this.f12580c;
                cursorQuery = !C0069s.m32a(sQLiteDatabase) ? sQLiteDatabase.query("r", null, null, null, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, "r", (String[]) null, (String) null, (String[]) null, (String) null, (String) null, (String) null, (String) null);
                if (cursorQuery != null) {
                    count = cursorQuery.getCount();
                }
                if (cursorQuery == null) {
                    return count;
                }
                cursorQuery.close();
                return count;
            } catch (Throwable th) {
                try {
                    C4538a.m12229a(th);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return count;
                } finally {
                }
            }
        } catch (Throwable th2) {
            C4538a.m12229a(th2);
            return count;
        }
    }

    /* renamed from: a */
    public int m12094a() {
        C4535a c4535aM12132a = C4535a.m12132a(this.f12581d);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            String str = "(d <= ? or (d < (" + jCurrentTimeMillis + "-f*3600000) and f!= 0)) and b != '1001001'and i != 5 ";
            String[] strArr = {String.valueOf(jCurrentTimeMillis - (c4535aM12132a.m12141I() * 86400000))};
            SQLiteDatabase sQLiteDatabase = this.f12580c;
            return !C0069s.m32a(sQLiteDatabase) ? sQLiteDatabase.delete("r", str, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabase, "r", str, strArr);
        } catch (Throwable th) {
            C4538a.m12229a(th);
            return -1;
        }
    }
}
