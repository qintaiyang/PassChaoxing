package com.taobao.accs.p439b;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.activity.C0264s;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import com.taobao.accs.common.Constants;
import com.taobao.accs.p440ut.monitor.TrafficsMonitor;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.C30255j;
import com.taobao.accs.utl.UtilityImpl;
import com.umeng.analytics.pro.C30836f;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.taobao.accs.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30179a extends SQLiteOpenHelper {

    /* renamed from: c */
    private static volatile C30179a f114799c;

    /* renamed from: e */
    private static final Lock f114800e = new ReentrantLock();

    /* renamed from: a */
    public int f114801a;

    /* renamed from: b */
    LinkedList<a> f114802b;

    /* renamed from: d */
    private Context f114803d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.taobao.accs.b.a$a */
    public class a {

        /* renamed from: a */
        String f114804a;

        /* renamed from: b */
        Object[] f114805b;

        private a(String str, Object[] objArr) {
            this.f114804a = str;
            this.f114805b = objArr;
        }
    }

    /* renamed from: a */
    public static C30179a m122235a(Context context) {
        if (f114799c == null) {
            synchronized (C30179a.class) {
                try {
                    if (f114799c == null) {
                        f114799c = new C30179a(context, Constants.DB_NAME, null, 3);
                    }
                } finally {
                }
            }
        }
        return f114799c;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            Lock lock = f114800e;
            if (lock.tryLock()) {
                if (C0264s.m968a(sQLiteDatabase)) {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS traffic(_id INTEGER PRIMARY KEY AUTOINCREMENT, date TEXT, host TEXT,serviceid TEXT, bid TEXT, isbackground TEXT, size TEXT)");
                } else {
                    sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS traffic(_id INTEGER PRIMARY KEY AUTOINCREMENT, date TEXT, host TEXT,serviceid TEXT, bid TEXT, isbackground TEXT, size TEXT)");
                }
            }
            lock.unlock();
        } catch (Throwable th2) {
            f114800e.unlock();
            throw th2;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) throws SQLException {
        if (i11 < i12) {
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS service");
            } else {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS service");
            }
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS network");
            } else {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS network");
            }
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS ping");
            } else {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS ping");
            }
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS msg");
            } else {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS msg");
            }
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS ack");
            } else {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS ack");
            }
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS election");
            } else {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS election");
            }
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS bindApp");
            } else {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS bindApp");
            }
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS bindUser");
            } else {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS bindUser");
            }
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS traffic");
            } else {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS traffic");
            }
            onCreate(sQLiteDatabase);
        }
    }

    private C30179a(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i11) {
        super(context, str, cursorFactory, i11);
        this.f114801a = 0;
        this.f114802b = new LinkedList<>();
        this.f114803d = context;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public SQLiteDatabase getWritableDatabase() {
        if (!C30255j.m122533a(super.getWritableDatabase().getPath(), 102400)) {
            return null;
        }
        return super.getWritableDatabase();
    }

    /* renamed from: a */
    public void m122240a(String str, String str2, String str3, boolean z11, long j11, String str4) {
        if (!m122237a(str, str3, z11, str4)) {
            m122236a("INSERT INTO traffic VALUES(null,?,?,?,?,?,?)", new Object[]{str4, str, str2, str3, String.valueOf(z11), Long.valueOf(j11)}, true);
        } else {
            m122236a("UPDATE traffic SET size=? WHERE date=? AND host=? AND bid=? AND isbackground=?", new Object[]{Long.valueOf(j11), str4, str, str3, String.valueOf(z11)}, true);
        }
    }

    /* renamed from: a */
    private synchronized boolean m122237a(String str, String str2, boolean z11, String str3) {
        SQLiteDatabase writableDatabase;
        Cursor cursorQuery = null;
        try {
            try {
                writableDatabase = getWritableDatabase();
            } catch (Exception e11) {
                ALog.m122471w("DBHelper", e11.toString(), new Object[0]);
                if (cursorQuery != null) {
                }
            }
            if (writableDatabase == null) {
                return false;
            }
            cursorQuery = NBSSQLiteInstrumentation.query(writableDatabase, C30836f.f118313F, new String[]{"_id", "date", "host", "serviceid", MapBundleKey.MapObjKey.OBJ_BID, "isbackground", "size"}, "date=? AND host=? AND bid=? AND isbackground=?", new String[]{str3, str, str2, String.valueOf(z11)}, null, null, null, String.valueOf(100));
            if (cursorQuery != null) {
                if (cursorQuery.getCount() > 0) {
                    cursorQuery.close();
                    return true;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return false;
        } finally {
        }
    }

    /* renamed from: a */
    public void m122239a() {
        m122236a("DELETE FROM traffic", null, true);
    }

    /* renamed from: a */
    public List<TrafficsMonitor.C30245a> m122238a(boolean z11) {
        SQLiteDatabase writableDatabase;
        Cursor cursorQuery;
        synchronized (this) {
            ArrayList arrayList = new ArrayList();
            Cursor cursor = null;
            try {
                try {
                    writableDatabase = getWritableDatabase();
                } catch (Exception e11) {
                    e = e11;
                }
                if (writableDatabase != null) {
                    if (z11) {
                        cursorQuery = NBSSQLiteInstrumentation.query(writableDatabase, C30836f.f118313F, new String[]{"_id", "date", "host", "serviceid", MapBundleKey.MapObjKey.OBJ_BID, "isbackground", "size"}, "date=?", new String[]{UtilityImpl.m122480a(System.currentTimeMillis())}, null, null, null, String.valueOf(100));
                    } else {
                        cursorQuery = NBSSQLiteInstrumentation.query(writableDatabase, C30836f.f118313F, new String[]{"_id", "date", "host", "serviceid", MapBundleKey.MapObjKey.OBJ_BID, "isbackground", "size"}, null, null, null, null, null, String.valueOf(100));
                    }
                    if (cursorQuery != null) {
                        try {
                            if (cursorQuery.moveToFirst()) {
                                do {
                                    String string = cursorQuery.getString(1);
                                    String string2 = cursorQuery.getString(2);
                                    String string3 = cursorQuery.getString(3);
                                    String string4 = cursorQuery.getString(4);
                                    boolean zBooleanValue = Boolean.valueOf(cursorQuery.getString(5)).booleanValue();
                                    long j11 = cursorQuery.getLong(6);
                                    if (string4 != null && j11 > 0) {
                                        arrayList.add(new TrafficsMonitor.C30245a(string, string4, string3, zBooleanValue, string2, j11));
                                    }
                                } while (cursorQuery.moveToNext());
                            }
                            cursorQuery.close();
                        } catch (Exception e12) {
                            e = e12;
                            cursor = cursorQuery;
                            ALog.m122471w("DBHelper", e.toString(), new Object[0]);
                            if (cursor != null) {
                                cursor.close();
                            }
                            return arrayList;
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = cursorQuery;
                            Throwable th3 = th;
                            if (cursor != null) {
                                cursor.close();
                                throw th3;
                            }
                            throw th3;
                        }
                        return arrayList;
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                }
                return null;
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0056, code lost:
    
        com.taobao.accs.utl.ALog.m122465d("DBHelper", "db is full!", new java.lang.Object[0]);
        onUpgrade(r5, 0, 1);
        r4.f114801a = 0;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private synchronized void m122236a(String str, Object[] objArr, boolean z11) {
        try {
            this.f114802b.add(new a(str, objArr));
            if (this.f114802b.size() > 5 || z11) {
                SQLiteDatabase writableDatabase = getWritableDatabase();
                if (writableDatabase == null) {
                    return;
                }
                while (true) {
                    try {
                        if (this.f114802b.size() <= 0) {
                            break;
                        }
                        a aVarRemoveFirst = this.f114802b.removeFirst();
                        Object[] objArr2 = aVarRemoveFirst.f114805b;
                        if (objArr2 != null) {
                            NBSSQLiteInstrumentation.execSQL(writableDatabase, aVarRemoveFirst.f114804a, objArr2);
                        } else {
                            NBSSQLiteInstrumentation.execSQL(writableDatabase, aVarRemoveFirst.f114804a);
                        }
                        if (aVarRemoveFirst.f114804a.contains("INSERT")) {
                            int i11 = this.f114801a + 1;
                            this.f114801a = i11;
                            if (i11 > 4000) {
                                break;
                            }
                        }
                    } catch (Throwable th2) {
                        writableDatabase.close();
                        throw th2;
                    }
                }
                writableDatabase.close();
            }
        } catch (Exception e11) {
            ALog.m122465d("DBHelper", e11.toString(), new Object[0]);
        } finally {
        }
    }
}
