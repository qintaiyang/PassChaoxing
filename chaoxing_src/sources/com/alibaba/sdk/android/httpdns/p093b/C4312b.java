package com.alibaba.sdk.android.httpdns.p093b;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.activity.C0264s;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.alibaba.sdk.android.httpdns.utils.CommonUtil;
import com.huawei.hms.mlsdk.common.AgConnectInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import com.umeng.analytics.process.InterfaceC30862a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.alibaba.sdk.android.httpdns.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4312b extends SQLiteOpenHelper {

    /* renamed from: a */
    private SQLiteDatabase f9052a;

    /* renamed from: a */
    private final Object f9053a;

    /* renamed from: a */
    private final String f9054a;

    /* renamed from: a */
    private SQLiteDatabase m11352a() {
        if (this.f9052a == null) {
            try {
                this.f9052a = getWritableDatabase();
            } catch (Exception unused) {
            }
        }
        return this.f9052a;
    }

    public C4312b(Context context, String str) {
        super(context, "aliclound_httpdns_" + str + InterfaceC30862a.f118723d, (SQLiteDatabase.CursorFactory) null, 2);
        this.f9053a = new Object();
        this.f9054a = str;
    }

    /* renamed from: a */
    public List<C4311a> m11353a(String str) {
        ArrayList arrayList;
        synchronized (this.f9053a) {
            arrayList = new ArrayList();
            Cursor cursorQuery = null;
            try {
                try {
                    SQLiteDatabase sQLiteDatabaseM11352a = m11352a();
                    String[] strArr = {str};
                    cursorQuery = !C0264s.m968a(sQLiteDatabaseM11352a) ? sQLiteDatabaseM11352a.query("host", null, "region = ?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM11352a, "host", null, "region = ?", strArr, null, null, null);
                    if (cursorQuery != null && cursorQuery.getCount() > 0) {
                        cursorQuery.moveToFirst();
                        do {
                            C4311a c4311a = new C4311a();
                            c4311a.m11333a(cursorQuery.getLong(cursorQuery.getColumnIndex("id")));
                            c4311a.m11349d(cursorQuery.getString(cursorQuery.getColumnIndex(AgConnectInfo.AgConnectKey.REGION)));
                            c4311a.m11347c(cursorQuery.getString(cursorQuery.getColumnIndex("host")));
                            c4311a.m11336a(CommonUtil.parseStringArray(cursorQuery.getString(cursorQuery.getColumnIndex("ips"))));
                            c4311a.m11342b(cursorQuery.getInt(cursorQuery.getColumnIndex("type")));
                            c4311a.m11332a(cursorQuery.getInt(cursorQuery.getColumnIndex(RemoteMessageConst.TTL)));
                            c4311a.m11343b(cursorQuery.getLong(cursorQuery.getColumnIndex("time")));
                            c4311a.m11344b(cursorQuery.getString(cursorQuery.getColumnIndex(PushConstants.EXTRA)));
                            c4311a.m11334a(cursorQuery.getString(cursorQuery.getColumnIndex("cache_key")));
                            c4311a.m11335a(true);
                            arrayList.add(c4311a);
                        } while (cursorQuery.moveToNext());
                    }
                } catch (Exception e11) {
                    HttpDnsLog.m11668b("read from db fail " + this.f9054a, e11);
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
    public void m11355b(List<C4311a> list) {
        SQLiteDatabase sQLiteDatabaseM11352a;
        synchronized (this.f9053a) {
            SQLiteDatabase sQLiteDatabase = null;
            try {
                try {
                    try {
                        sQLiteDatabaseM11352a = m11352a();
                    } catch (Exception e11) {
                        e = e11;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception unused) {
            }
            try {
                sQLiteDatabaseM11352a.beginTransaction();
                for (C4311a c4311a : list) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(AgConnectInfo.AgConnectKey.REGION, c4311a.m11348d());
                    contentValues.put("host", c4311a.m11346c());
                    contentValues.put("ips", CommonUtil.translateStringArray(c4311a.m11338a()));
                    contentValues.put("cache_key", c4311a.m11331a());
                    contentValues.put(PushConstants.EXTRA, c4311a.m11341b());
                    contentValues.put("time", Long.valueOf(c4311a.m11340b()));
                    contentValues.put("type", Integer.valueOf(c4311a.m11339b()));
                    contentValues.put(RemoteMessageConst.TTL, Integer.valueOf(c4311a.m11329a()));
                    if (c4311a.m11330a() != -1) {
                        NBSSQLiteInstrumentation.update(sQLiteDatabaseM11352a, "host", contentValues, "id = ?", new String[]{String.valueOf(c4311a.m11330a())});
                    } else {
                        c4311a.m11333a(NBSSQLiteInstrumentation.insert(sQLiteDatabaseM11352a, "host", null, contentValues));
                    }
                }
                sQLiteDatabaseM11352a.setTransactionSuccessful();
                sQLiteDatabaseM11352a.endTransaction();
            } catch (Exception e12) {
                e = e12;
                sQLiteDatabase = sQLiteDatabaseM11352a;
                HttpDnsLog.m11668b("insertOrUpdate record fail " + this.f9054a, e);
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.endTransaction();
                }
            } catch (Throwable th3) {
                th = th3;
                sQLiteDatabase = sQLiteDatabaseM11352a;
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
        SQLiteDatabase sQLiteDatabase = this.f9052a;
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
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE host (id INTEGER PRIMARY KEY,region TEXT,host TEXT,ips TEXT,type INTEGER,time INTEGER,ttl INTEGER,extra TEXT,cache_key TEXT,sp TEXT);");
            } else {
                sQLiteDatabase.execSQL("CREATE TABLE host (id INTEGER PRIMARY KEY,region TEXT,host TEXT,ips TEXT,type INTEGER,time INTEGER,ttl INTEGER,extra TEXT,cache_key TEXT,sp TEXT);");
            }
        } catch (Exception e11) {
            HttpDnsLog.m11668b("create db fail " + this.f9054a, e11);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
        if (i11 != i12) {
            try {
                sQLiteDatabase.beginTransaction();
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS host;");
                sQLiteDatabase.setTransactionSuccessful();
                sQLiteDatabase.endTransaction();
                onCreate(sQLiteDatabase);
            } catch (Exception e11) {
                HttpDnsLog.m11668b("upgrade db fail " + this.f9054a, e11);
            }
        }
    }

    /* renamed from: a */
    public void m11354a(List<C4311a> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        synchronized (this.f9053a) {
            SQLiteDatabase sQLiteDatabaseM11352a = null;
            try {
                try {
                    sQLiteDatabaseM11352a = m11352a();
                    sQLiteDatabaseM11352a.beginTransaction();
                    Iterator<C4311a> it = list.iterator();
                    while (it.hasNext()) {
                        NBSSQLiteInstrumentation.delete(sQLiteDatabaseM11352a, "host", "id = ? ", new String[]{String.valueOf(it.next().m11330a())});
                    }
                    sQLiteDatabaseM11352a.setTransactionSuccessful();
                } catch (Exception e11) {
                    HttpDnsLog.m11668b("delete record fail " + this.f9054a, e11);
                    if (sQLiteDatabaseM11352a != null) {
                    }
                }
                try {
                    sQLiteDatabaseM11352a.endTransaction();
                } catch (Exception unused) {
                }
            } catch (Throwable th2) {
                if (sQLiteDatabaseM11352a != null) {
                    try {
                        sQLiteDatabaseM11352a.endTransaction();
                    } catch (Exception unused2) {
                    }
                }
                throw th2;
            }
        }
    }
}
