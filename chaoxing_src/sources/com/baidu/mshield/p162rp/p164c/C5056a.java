package com.baidu.mshield.p162rp.p164c;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Base64;
import androidx.activity.C0264s;
import com.baidu.mshield.p154ac.C5026F;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.mshield.p162rp.p165d.C5057a;
import com.baidu.mshield.p162rp.p168f.C5060a;
import com.baidu.mshield.sharedpreferences.C5061a;
import com.baidu.mshield.utility.C5064a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.android.agoo.message.MessageService;
import org.joda.time.DateTimeConstants;
import p929rq.C39598f;
import p996uq.C40559g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.baidu.mshield.rp.c.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5056a {

    /* renamed from: a */
    public static C5056a f14305a;

    /* renamed from: b */
    public a f14306b;

    /* renamed from: c */
    public SQLiteDatabase f14307c;

    /* renamed from: d */
    public Context f14308d;

    /* renamed from: a */
    public static synchronized C5056a m15374a(Context context) {
        try {
            if (f14305a == null) {
                f14305a = new C5056a(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f14305a;
    }

    /* renamed from: b */
    public boolean m15383b(String str) {
        boolean z11 = true;
        Cursor cursorQuery = null;
        try {
            try {
                String[] strArr = {str};
                SQLiteDatabase sQLiteDatabase = this.f14307c;
                cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query("c", null, "b=?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, "c", null, "b=?", strArr, null, null, null);
                if (cursorQuery != null) {
                    if (cursorQuery.getCount() > 0) {
                        z11 = false;
                    }
                }
                if (cursorQuery == null) {
                    return z11;
                }
                cursorQuery.close();
                return z11;
            } catch (Throwable th2) {
                C5064a.m15510a(th2);
                return true;
            }
        } catch (Throwable th3) {
            try {
                C5064a.m15510a(th3);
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
        public a(C5056a c5056a, Context context) {
            super(context, "msre.db", (SQLiteDatabase.CursorFactory) null, 1);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
            if (!C0264s.m968a(sQLiteDatabase)) {
                sQLiteDatabase.execSQL("create table if not exists r(a integer primary key autoincrement, b text, c integer, e integer,f integer,h text, g integer, i integer, j text, d long);");
            } else {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "create table if not exists r(a integer primary key autoincrement, b text, c integer, e integer,f integer,h text, g integer, i integer, j text, d long);");
            }
            if (!C0264s.m968a(sQLiteDatabase)) {
                sQLiteDatabase.execSQL("create table if not exists c(a integer primary key autoincrement, b text); ");
            } else {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "create table if not exists c(a integer primary key autoincrement, b text); ");
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
        }
    }

    /* renamed from: c */
    public List<C5057a> m15384c() {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = this.f14307c;
                cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query("r", null, "i=5", null, null, null, "d desc", MessageService.MSG_DB_COMPLETE) : NBSSQLiteInstrumentation.query(sQLiteDatabase, "r", null, "i=5", null, null, null, "d desc", MessageService.MSG_DB_COMPLETE);
                if (cursorQuery != null) {
                    while (cursorQuery.moveToNext()) {
                        C5057a c5057a = new C5057a();
                        c5057a.f14309a = cursorQuery.getInt(cursorQuery.getColumnIndex("a"));
                        c5057a.f14310b = cursorQuery.getString(cursorQuery.getColumnIndex("b"));
                        c5057a.f14311c = cursorQuery.getInt(cursorQuery.getColumnIndex("c"));
                        c5057a.f14313e = cursorQuery.getLong(cursorQuery.getColumnIndex("d"));
                        c5057a.f14314f = cursorQuery.getInt(cursorQuery.getColumnIndex(C40559g.f147957g));
                        c5057a.f14315g = cursorQuery.getInt(cursorQuery.getColumnIndex("e"));
                        c5057a.f14316h = cursorQuery.getInt(cursorQuery.getColumnIndex(C39598f.f143720f));
                        c5057a.f14317i = cursorQuery.getInt(cursorQuery.getColumnIndex("i"));
                        c5057a.f14318j = cursorQuery.getString(cursorQuery.getColumnIndex("j"));
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex("h"));
                        try {
                            string = new String(C5026F.getInstance().mo15250ad(Base64.decode(string, 0), "xVOTuxgN3lkRN2v4".getBytes("utf-8")));
                        } catch (Exception e11) {
                            C5064a.m15510a(e11);
                        }
                        c5057a.f14312d = string;
                        arrayList.add(c5057a);
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Throwable th2) {
                try {
                    C5064a.m15510a(th2);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                } finally {
                }
            }
        } catch (Throwable th3) {
            C5064a.m15510a(th3);
        }
        return arrayList;
    }

    /* renamed from: d */
    public final void m15385d() {
        try {
            this.f14307c = this.f14306b.getWritableDatabase();
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
        }
    }

    public C5056a(Context context) {
        this.f14308d = context;
        this.f14306b = new a(this, context);
        C5061a.m15413a(context);
        m15385d();
    }

    /* renamed from: a */
    public long m15378a(C5057a c5057a) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("b", c5057a.f14310b);
            contentValues.put("c", Integer.valueOf(c5057a.f14311c));
            contentValues.put("d", Long.valueOf(c5057a.f14313e));
            contentValues.put("e", Integer.valueOf(c5057a.f14315g));
            contentValues.put(C40559g.f147957g, Integer.valueOf(c5057a.f14314f));
            contentValues.put(C39598f.f143720f, Integer.valueOf(c5057a.f14316h));
            contentValues.put("i", Integer.valueOf(c5057a.f14317i));
            contentValues.put("j", c5057a.f14318j);
            String strEncodeToString = c5057a.f14312d;
            try {
                strEncodeToString = Base64.encodeToString(C5026F.getInstance().mo15251ae(strEncodeToString.getBytes(), "xVOTuxgN3lkRN2v4".getBytes("utf-8")), 0);
            } catch (Exception e11) {
                C5064a.m15510a(e11);
            }
            contentValues.put("h", strEncodeToString);
            try {
                SQLiteDatabase sQLiteDatabase = this.f14307c;
                return !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.insert("r", null, contentValues) : NBSSQLiteInstrumentation.insert(sQLiteDatabase, "r", null, contentValues);
            } catch (Throwable th2) {
                C5064a.m15510a(th2);
                return -1L;
            }
        } catch (Throwable th3) {
            C5064a.m15510a(th3);
            return -1L;
        }
    }

    /* renamed from: b */
    public List<C5057a> m15382b(int i11) {
        String str;
        Cursor cursor;
        Cursor cursorQuery;
        ArrayList arrayList = new ArrayList();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C5061a c5061aM15413a = C5061a.m15413a(this.f14308d);
            int iM15419F = c5061aM15413a.m15419F() * DateTimeConstants.MILLIS_PER_HOUR;
            if (i11 == 2) {
                str = "(d <= (" + jCurrentTimeMillis + Constants.ACCEPT_TIME_SEPARATOR_SERVER + "e*" + DateTimeConstants.MILLIS_PER_HOUR + ") or e=0 )";
            } else {
                str = "(d <= (" + jCurrentTimeMillis + Constants.ACCEPT_TIME_SEPARATOR_SERVER + "e*" + DateTimeConstants.MILLIS_PER_HOUR + ") or e=0 ) and (" + C40559g.f147957g + "!=2 or d<=" + (jCurrentTimeMillis - iM15419F) + ")";
            }
            String str2 = str;
            try {
                try {
                    if (i11 == 2) {
                        SQLiteDatabase sQLiteDatabase = this.f14307c;
                        String string = Integer.toString(100);
                        cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query("r", null, str2, null, null, null, "d desc", string) : NBSSQLiteInstrumentation.query(sQLiteDatabase, "r", null, str2, null, null, null, "d desc", string);
                    } else {
                        int iM15458h = c5061aM15413a.m15458h();
                        SQLiteDatabase sQLiteDatabase2 = this.f14307c;
                        String string2 = Integer.toString(iM15458h);
                        cursorQuery = !C0264s.m968a(sQLiteDatabase2) ? sQLiteDatabase2.query("r", null, str2, null, null, null, "d desc", string2) : NBSSQLiteInstrumentation.query(sQLiteDatabase2, "r", null, str2, null, null, null, "d desc", string2);
                    }
                    cursor = cursorQuery;
                    if (cursor != null) {
                        while (cursor.moveToNext()) {
                            try {
                                C5057a c5057a = new C5057a();
                                c5057a.f14309a = cursor.getInt(cursor.getColumnIndex("a"));
                                c5057a.f14310b = cursor.getString(cursor.getColumnIndex("b"));
                                c5057a.f14311c = cursor.getInt(cursor.getColumnIndex("c"));
                                c5057a.f14313e = cursor.getLong(cursor.getColumnIndex("d"));
                                c5057a.f14314f = cursor.getInt(cursor.getColumnIndex(C40559g.f147957g));
                                c5057a.f14315g = cursor.getInt(cursor.getColumnIndex("e"));
                                c5057a.f14316h = cursor.getInt(cursor.getColumnIndex(C39598f.f143720f));
                                c5057a.f14317i = cursor.getInt(cursor.getColumnIndex("i"));
                                c5057a.f14318j = cursor.getString(cursor.getColumnIndex("j"));
                                String string3 = cursor.getString(cursor.getColumnIndex("h"));
                                try {
                                    string3 = new String(C5026F.getInstance().mo15250ad(Base64.decode(string3, 0), "xVOTuxgN3lkRN2v4".getBytes("utf-8")));
                                } catch (Exception e11) {
                                    C5064a.m15510a(e11);
                                }
                                c5057a.f14312d = string3;
                                arrayList.add(c5057a);
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    C5064a.m15510a(th);
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    return arrayList;
                                } finally {
                                }
                            }
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    cursor = null;
                }
                if (cursor != null) {
                    cursor.close();
                }
            } catch (Throwable th4) {
                C5064a.m15510a(th4);
            }
        } catch (Throwable th5) {
            C5064a.m15510a(th5);
        }
        return arrayList;
    }

    /* renamed from: a */
    public long m15379a(String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("b", str);
        try {
            SQLiteDatabase sQLiteDatabase = this.f14307c;
            return !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.insert("c", null, contentValues) : NBSSQLiteInstrumentation.insert(sQLiteDatabase, "c", null, contentValues);
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
            return -1L;
        }
    }

    /* renamed from: a */
    public int m15376a(int i11) {
        try {
            SQLiteDatabase sQLiteDatabase = this.f14307c;
            String[] strArr = {i11 + ""};
            return !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.delete("r", "a=?", strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabase, "r", "a=?", strArr);
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
            return -1;
        }
    }

    /* renamed from: a */
    public int m15377a(List<Integer> list) {
        int iM15376a = -1;
        try {
            this.f14307c.beginTransaction();
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                iM15376a = m15376a(it.next().intValue());
                if (iM15376a <= 0) {
                    C5060a.f14323a = System.currentTimeMillis();
                }
            }
            this.f14307c.setTransactionSuccessful();
            try {
                this.f14307c.endTransaction();
            } catch (Throwable th2) {
                C5064a.m15510a(th2);
                C5060a.f14323a = System.currentTimeMillis();
            }
        } catch (Throwable th3) {
            try {
                C5064a.m15510a(th3);
                C5060a.f14323a = System.currentTimeMillis();
            } finally {
                try {
                    this.f14307c.endTransaction();
                } catch (Throwable th4) {
                    C5064a.m15510a(th4);
                    C5060a.f14323a = System.currentTimeMillis();
                }
            }
        }
        return iM15376a;
    }

    /* renamed from: a */
    public List<C5057a> m15380a(boolean z11, int i11) {
        String str;
        Cursor cursor;
        Cursor cursorQuery;
        ArrayList arrayList = new ArrayList();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (z11) {
                str = "(d < (" + jCurrentTimeMillis + Constants.ACCEPT_TIME_SEPARATOR_SERVER + C39598f.f143720f + "*" + DateTimeConstants.MILLIS_PER_HOUR + ") and " + C39598f.f143720f + "!= 0)";
            } else {
                str = "d<=" + (jCurrentTimeMillis - 259200000);
            }
            String str2 = str;
            try {
                try {
                    if (i11 == 2) {
                        SQLiteDatabase sQLiteDatabase = this.f14307c;
                        cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query("r", null, str2, null, null, null, "d desc", MessageService.MSG_DB_COMPLETE) : NBSSQLiteInstrumentation.query(sQLiteDatabase, "r", null, str2, null, null, null, "d desc", MessageService.MSG_DB_COMPLETE);
                    } else {
                        int iM15458h = C5061a.m15413a(this.f14308d).m15458h();
                        C5036a.m15291b("sj-trigger report 3g limit" + Integer.toString(iM15458h));
                        SQLiteDatabase sQLiteDatabase2 = this.f14307c;
                        String string = Integer.toString(iM15458h);
                        cursorQuery = !C0264s.m968a(sQLiteDatabase2) ? sQLiteDatabase2.query("r", null, str2, null, null, null, "d desc", string) : NBSSQLiteInstrumentation.query(sQLiteDatabase2, "r", null, str2, null, null, null, "d desc", string);
                    }
                    cursor = cursorQuery;
                    if (cursor != null) {
                        while (cursor.moveToNext()) {
                            try {
                                C5057a c5057a = new C5057a();
                                c5057a.f14309a = cursor.getInt(cursor.getColumnIndex("a"));
                                c5057a.f14310b = cursor.getString(cursor.getColumnIndex("b"));
                                c5057a.f14311c = cursor.getInt(cursor.getColumnIndex("c"));
                                c5057a.f14313e = cursor.getLong(cursor.getColumnIndex("d"));
                                c5057a.f14314f = cursor.getInt(cursor.getColumnIndex(C40559g.f147957g));
                                c5057a.f14315g = cursor.getInt(cursor.getColumnIndex("e"));
                                c5057a.f14316h = cursor.getInt(cursor.getColumnIndex(C39598f.f143720f));
                                c5057a.f14317i = cursor.getInt(cursor.getColumnIndex("i"));
                                c5057a.f14318j = cursor.getString(cursor.getColumnIndex("j"));
                                String string2 = cursor.getString(cursor.getColumnIndex("h"));
                                try {
                                    string2 = new String(C5026F.getInstance().mo15250ad(Base64.decode(string2, 0), "xVOTuxgN3lkRN2v4".getBytes("utf-8")));
                                } catch (Exception e11) {
                                    C5064a.m15510a(e11);
                                }
                                c5057a.f14312d = string2;
                                arrayList.add(c5057a);
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    C5064a.m15510a(th);
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    return arrayList;
                                } finally {
                                }
                            }
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    cursor = null;
                }
                if (cursor != null) {
                    cursor.close();
                }
            } catch (Throwable th4) {
                C5064a.m15510a(th4);
            }
        } catch (Throwable th5) {
            C5064a.m15510a(th5);
        }
        return arrayList;
    }

    /* renamed from: b */
    public int m15381b() {
        Cursor cursorQuery = null;
        int count = 0;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = this.f14307c;
                cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query("r", null, null, null, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, "r", null, null, null, null, null, null, null);
                if (cursorQuery != null) {
                    count = cursorQuery.getCount();
                }
                if (cursorQuery == null) {
                    return count;
                }
                cursorQuery.close();
                return count;
            } catch (Throwable th2) {
                try {
                    C5064a.m15510a(th2);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return count;
                } finally {
                }
            }
        } catch (Throwable th3) {
            C5064a.m15510a(th3);
            return count;
        }
    }

    /* renamed from: a */
    public int m15375a() {
        C5061a c5061aM15413a = C5061a.m15413a(this.f14308d);
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iM15422I = c5061aM15413a.m15422I() * DateTimeConstants.MILLIS_PER_DAY;
        try {
            String str = "(d <= ? or (d < (" + jCurrentTimeMillis + Constants.ACCEPT_TIME_SEPARATOR_SERVER + C39598f.f143720f + "*" + DateTimeConstants.MILLIS_PER_HOUR + ") and " + C39598f.f143720f + "!= 0)) and b != '1001001'and i != 5 ";
            String[] strArr = {String.valueOf(jCurrentTimeMillis - iM15422I)};
            SQLiteDatabase sQLiteDatabase = this.f14307c;
            return !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.delete("r", str, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabase, "r", str, strArr);
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
            return -1;
        }
    }
}
