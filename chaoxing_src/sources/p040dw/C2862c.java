package p040dw;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.fanzhou.scholarship.document.b;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.ArrayList;
import java.util.List;
import p040dw.C2861b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: dw.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2862c {

    /* renamed from: b */
    public static C2862c f3817b;

    /* renamed from: a */
    public C2860a f3818a;

    /* renamed from: a */
    public synchronized boolean m4097a() {
        SQLiteDatabase sQLiteDatabaseM4090i = this.f3818a.m4090i();
        if (sQLiteDatabaseM4090i.isOpen()) {
            return NBSSQLiteInstrumentation.delete(sQLiteDatabaseM4090i, C2861b.c.f3810a, (String) null, (String[]) null) > 0;
        }
        return false;
    }

    /* renamed from: b */
    public synchronized boolean m4098b(long channel) {
        SQLiteDatabase sQLiteDatabaseM4090i = this.f3818a.m4090i();
        if (sQLiteDatabaseM4090i.isOpen()) {
            return NBSSQLiteInstrumentation.delete(sQLiteDatabaseM4090i, C2861b.c.f3810a, "channel = ?", new String[]{String.valueOf(channel)}) > 0;
        }
        return false;
    }

    /* renamed from: c */
    public synchronized boolean m4099c(long channel, String keyword) {
        SQLiteDatabase sQLiteDatabaseM4090i = this.f3818a.m4090i();
        if (sQLiteDatabaseM4090i.isOpen()) {
            return NBSSQLiteInstrumentation.delete(sQLiteDatabaseM4090i, C2861b.c.f3810a, "channel = ? and keyword=?", new String[]{String.valueOf(channel), keyword}) > 0;
        }
        return false;
    }

    /* renamed from: i */
    public synchronized boolean m4104i(b searchHistory) {
        SQLiteDatabase sQLiteDatabaseM4090i = this.f3818a.m4090i();
        if (!sQLiteDatabaseM4090i.isOpen()) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(C2861b.c.f3811b, searchHistory.c());
        contentValues.put("channel", Integer.valueOf(searchHistory.a()));
        contentValues.put(C2861b.c.f3813d, Integer.valueOf(searchHistory.b()));
        contentValues.put(C2861b.c.f3814e, Long.valueOf(searchHistory.d()));
        return NBSSQLiteInstrumentation.insert(sQLiteDatabaseM4090i, C2861b.c.f3810a, (String) null, contentValues) > 0;
    }

    /* renamed from: j */
    public synchronized boolean m4105j(b searchHistory) {
        SQLiteDatabase sQLiteDatabaseM4090i = this.f3818a.m4090i();
        if (!sQLiteDatabaseM4090i.isOpen()) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(C2861b.c.f3811b, searchHistory.c());
        contentValues.put("channel", Integer.valueOf(searchHistory.a()));
        contentValues.put(C2861b.c.f3813d, Integer.valueOf(searchHistory.b()));
        contentValues.put(C2861b.c.f3814e, Long.valueOf(searchHistory.d()));
        return NBSSQLiteInstrumentation.update(sQLiteDatabaseM4090i, C2861b.c.f3810a, contentValues, "keyword = ?", new String[]{searchHistory.c()}) > 0;
    }

    /* renamed from: g */
    public static synchronized C2862c m4096g(Context context) {
        try {
            if (f3817b == null) {
                f3817b = new C2862c(context.getApplicationContext());
            }
        } catch (Throwable th) {
            throw th;
        }
        return f3817b;
    }

    /* renamed from: d */
    public boolean m4100d(b searchHistory) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM4089h = this.f3818a.m4089h();
        if (!sQLiteDatabaseM4089h.isOpen() || (cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM4089h, C2861b.c.f3810a, (String[]) null, "channel = ? and keyword = ?", new String[]{String.valueOf(searchHistory.a()), searchHistory.c()}, (String) null, (String) null, (String) null)) == null) {
            return false;
        }
        int count = cursorQuery.getCount();
        cursorQuery.close();
        return count > 0;
    }

    /* renamed from: e */
    public List<b> m4101e() {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM4089h = this.f3818a.m4089h();
        if (!sQLiteDatabaseM4089h.isOpen() || (cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM4089h, C2861b.c.f3810a, (String[]) null, (String) null, (String[]) null, (String) null, (String) null, "searchTime desc")) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (cursorQuery.moveToNext()) {
            arrayList.add(m4103h(cursorQuery));
        }
        cursorQuery.close();
        return arrayList;
    }

    /* renamed from: f */
    public List<b> m4102f(int channel) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM4089h = this.f3818a.m4089h();
        if (!sQLiteDatabaseM4089h.isOpen() || (cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM4089h, C2861b.c.f3810a, (String[]) null, "channel = ?", new String[]{String.valueOf(channel)}, (String) null, (String) null, "searchTime desc")) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (cursorQuery.moveToNext()) {
            arrayList.add(m4103h(cursorQuery));
        }
        cursorQuery.close();
        return arrayList;
    }

    /* renamed from: h */
    public b m4103h(Cursor cursor) {
        b bVar = new b();
        bVar.g(cursor.getString(cursor.getColumnIndex(C2861b.c.f3811b)));
        bVar.e(cursor.getInt(cursor.getColumnIndex("channel")));
        bVar.f(cursor.getInt(cursor.getColumnIndex(C2861b.c.f3813d)));
        bVar.h(cursor.getLong(cursor.getColumnIndex(C2861b.c.f3814e)));
        return bVar;
    }

    public C2862c(Context context) {
        C2860a c2860aM4084g = C2860a.m4084g(context);
        this.f3818a = c2860aM4084g;
        try {
            this.f3818a.m4087e(c2860aM4084g.m4090i());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
