package com.alibaba.sdk.android.httpdns.p060b;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.activity.C0069s;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.alibaba.sdk.android.httpdns.utils.CommonUtil;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p180d2.C5694c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.alibaba.sdk.android.httpdns.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3786b extends SQLiteOpenHelper {

    /* renamed from: a */
    private SQLiteDatabase f7325a;

    /* renamed from: a */
    private final Object f7326a;

    /* renamed from: a */
    private final String f7327a;

    /* renamed from: a */
    private SQLiteDatabase m8070a() {
        if (this.f7325a == null) {
            try {
                this.f7325a = getWritableDatabase();
            } catch (Exception unused) {
            }
        }
        return this.f7325a;
    }

    public C3786b(Context context, String str) {
        super(context, "aliclound_httpdns_" + str + ".db", (SQLiteDatabase.CursorFactory) null, 2);
        this.f7326a = new Object();
        this.f7327a = str;
    }

    /* renamed from: a */
    public List<C3785a> m8071a(String str) {
        ArrayList arrayList;
        synchronized (this.f7326a) {
            arrayList = new ArrayList();
            Cursor cursorQuery = null;
            try {
                try {
                    SQLiteDatabase sQLiteDatabaseM8070a = m8070a();
                    String[] strArr = {str};
                    cursorQuery = !C0069s.m32a(sQLiteDatabaseM8070a) ? sQLiteDatabaseM8070a.query(C5694c.f17705f, null, "region = ?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM8070a, C5694c.f17705f, (String[]) null, "region = ?", strArr, (String) null, (String) null, (String) null);
                    if (cursorQuery != null && cursorQuery.getCount() > 0) {
                        cursorQuery.moveToFirst();
                        do {
                            C3785a c3785a = new C3785a();
                            c3785a.m8051a(cursorQuery.getLong(cursorQuery.getColumnIndex("id")));
                            c3785a.m8067d(cursorQuery.getString(cursorQuery.getColumnIndex("region")));
                            c3785a.m8065c(cursorQuery.getString(cursorQuery.getColumnIndex(C5694c.f17705f)));
                            c3785a.m8054a(CommonUtil.parseStringArray(cursorQuery.getString(cursorQuery.getColumnIndex("ips"))));
                            c3785a.m8060b(cursorQuery.getInt(cursorQuery.getColumnIndex("type")));
                            c3785a.m8050a(cursorQuery.getInt(cursorQuery.getColumnIndex("ttl")));
                            c3785a.m8061b(cursorQuery.getLong(cursorQuery.getColumnIndex("time")));
                            c3785a.m8062b(cursorQuery.getString(cursorQuery.getColumnIndex("extra")));
                            c3785a.m8052a(cursorQuery.getString(cursorQuery.getColumnIndex("cache_key")));
                            c3785a.m8053a(true);
                            arrayList.add(c3785a);
                        } while (cursorQuery.moveToNext());
                    }
                } catch (Exception e10) {
                    HttpDnsLog.m8386b("read from db fail " + this.f7327a, e10);
                    if (cursorQuery != null) {
                    }
                }
                if (cursorQuery != null) {
                    try {
                        cursorQuery.close();
                    } catch (Exception unused) {
                    }
                }
            } finally {
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public void m8073b(List<C3785a> list) {
        SQLiteDatabase sQLiteDatabaseM8070a;
        synchronized (this.f7326a) {
            SQLiteDatabase sQLiteDatabase = null;
            try {
                try {
                    try {
                        sQLiteDatabaseM8070a = m8070a();
                    } catch (Exception e10) {
                        e = e10;
                    }
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception unused) {
            }
            try {
                sQLiteDatabaseM8070a.beginTransaction();
                for (C3785a c3785a : list) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("region", c3785a.m8066d());
                    contentValues.put(C5694c.f17705f, c3785a.m8064c());
                    contentValues.put("ips", CommonUtil.translateStringArray(c3785a.m8056a()));
                    contentValues.put("cache_key", c3785a.m8049a());
                    contentValues.put("extra", c3785a.m8059b());
                    contentValues.put("time", Long.valueOf(c3785a.m8058b()));
                    contentValues.put("type", Integer.valueOf(c3785a.m8057b()));
                    contentValues.put("ttl", Integer.valueOf(c3785a.m8047a()));
                    if (c3785a.m8048a() != -1) {
                        NBSSQLiteInstrumentation.update(sQLiteDatabaseM8070a, C5694c.f17705f, contentValues, "id = ?", new String[]{String.valueOf(c3785a.m8048a())});
                    } else {
                        c3785a.m8051a(NBSSQLiteInstrumentation.insert(sQLiteDatabaseM8070a, C5694c.f17705f, (String) null, contentValues));
                    }
                }
                sQLiteDatabaseM8070a.setTransactionSuccessful();
                sQLiteDatabaseM8070a.endTransaction();
            } catch (Exception e11) {
                e = e11;
                sQLiteDatabase = sQLiteDatabaseM8070a;
                HttpDnsLog.m8386b("insertOrUpdate record fail " + this.f7327a, e);
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.endTransaction();
                }
            } catch (Throwable th2) {
                th = th2;
                sQLiteDatabase = sQLiteDatabaseM8070a;
                if (sQLiteDatabase != null) {
                    try {
                        sQLiteDatabase.endTransaction();
                    } catch (Exception unused2) {
                    }
                }
                throw th;
            }
        }
    }

    public void finalize() throws Throwable {
        SQLiteDatabase sQLiteDatabase = this.f7325a;
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.close();
            } catch (Exception unused) {
            }
        }
        super.finalize();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
        try {
            if (C0069s.m32a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE host (id INTEGER PRIMARY KEY,region TEXT,host TEXT,ips TEXT,type INTEGER,time INTEGER,ttl INTEGER,extra TEXT,cache_key TEXT,sp TEXT);");
            } else {
                sQLiteDatabase.execSQL("CREATE TABLE host (id INTEGER PRIMARY KEY,region TEXT,host TEXT,ips TEXT,type INTEGER,time INTEGER,ttl INTEGER,extra TEXT,cache_key TEXT,sp TEXT);");
            }
        } catch (Exception e10) {
            HttpDnsLog.m8386b("create db fail " + this.f7327a, e10);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i9, int i10) {
        if (i9 != i10) {
            try {
                sQLiteDatabase.beginTransaction();
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS host;");
                sQLiteDatabase.setTransactionSuccessful();
                sQLiteDatabase.endTransaction();
                onCreate(sQLiteDatabase);
            } catch (Exception e10) {
                HttpDnsLog.m8386b("upgrade db fail " + this.f7327a, e10);
            }
        }
    }

    /* renamed from: a */
    public void m8072a(List<C3785a> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        synchronized (this.f7326a) {
            SQLiteDatabase sQLiteDatabaseM8070a = null;
            try {
                try {
                    sQLiteDatabaseM8070a = m8070a();
                    sQLiteDatabaseM8070a.beginTransaction();
                    Iterator<C3785a> it = list.iterator();
                    while (it.hasNext()) {
                        NBSSQLiteInstrumentation.delete(sQLiteDatabaseM8070a, C5694c.f17705f, "id = ? ", new String[]{String.valueOf(it.next().m8048a())});
                    }
                    sQLiteDatabaseM8070a.setTransactionSuccessful();
                } catch (Exception e10) {
                    HttpDnsLog.m8386b("delete record fail " + this.f7327a, e10);
                    if (sQLiteDatabaseM8070a != null) {
                    }
                }
                try {
                    sQLiteDatabaseM8070a.endTransaction();
                } catch (Exception unused) {
                }
            } catch (Throwable th) {
                if (sQLiteDatabaseM8070a != null) {
                    try {
                        sQLiteDatabaseM8070a.endTransaction();
                    } catch (Exception unused2) {
                    }
                }
                throw th;
            }
        }
    }
}
