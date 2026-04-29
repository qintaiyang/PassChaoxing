package p527dw;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.fanzhou.scholarship.document.C25894b;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: dw.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C32662c {

    /* renamed from: b */
    public static C32662c f126136b;

    /* renamed from: a */
    public C32660a f126137a;

    /* renamed from: a */
    public synchronized boolean m132809a() {
        SQLiteDatabase sQLiteDatabaseM132802i = this.f126137a.m132802i();
        if (sQLiteDatabaseM132802i.isOpen()) {
            return NBSSQLiteInstrumentation.delete(sQLiteDatabaseM132802i, "search_history", null, null) > 0;
        }
        return false;
    }

    /* renamed from: b */
    public synchronized boolean m132810b(long channel) {
        SQLiteDatabase sQLiteDatabaseM132802i = this.f126137a.m132802i();
        if (sQLiteDatabaseM132802i.isOpen()) {
            return NBSSQLiteInstrumentation.delete(sQLiteDatabaseM132802i, "search_history", "channel = ?", new String[]{String.valueOf(channel)}) > 0;
        }
        return false;
    }

    /* renamed from: c */
    public synchronized boolean m132811c(long channel, String keyword) {
        SQLiteDatabase sQLiteDatabaseM132802i = this.f126137a.m132802i();
        if (sQLiteDatabaseM132802i.isOpen()) {
            return NBSSQLiteInstrumentation.delete(sQLiteDatabaseM132802i, "search_history", "channel = ? and keyword=?", new String[]{String.valueOf(channel), keyword}) > 0;
        }
        return false;
    }

    /* renamed from: i */
    public synchronized boolean m132816i(C25894b searchHistory) {
        SQLiteDatabase sQLiteDatabaseM132802i = this.f126137a.m132802i();
        if (!sQLiteDatabaseM132802i.isOpen()) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("keyword", searchHistory.m105752c());
        contentValues.put("channel", Integer.valueOf(searchHistory.m105750a()));
        contentValues.put("count", Integer.valueOf(searchHistory.m105751b()));
        contentValues.put("searchTime", Long.valueOf(searchHistory.m105753d()));
        return NBSSQLiteInstrumentation.insert(sQLiteDatabaseM132802i, "search_history", null, contentValues) > 0;
    }

    /* renamed from: j */
    public synchronized boolean m132817j(C25894b searchHistory) {
        SQLiteDatabase sQLiteDatabaseM132802i = this.f126137a.m132802i();
        if (!sQLiteDatabaseM132802i.isOpen()) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("keyword", searchHistory.m105752c());
        contentValues.put("channel", Integer.valueOf(searchHistory.m105750a()));
        contentValues.put("count", Integer.valueOf(searchHistory.m105751b()));
        contentValues.put("searchTime", Long.valueOf(searchHistory.m105753d()));
        return NBSSQLiteInstrumentation.update(sQLiteDatabaseM132802i, "search_history", contentValues, "keyword = ?", new String[]{searchHistory.m105752c()}) > 0;
    }

    /* renamed from: g */
    public static synchronized C32662c m132808g(Context context) {
        try {
            if (f126136b == null) {
                f126136b = new C32662c(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f126136b;
    }

    /* renamed from: d */
    public boolean m132812d(C25894b searchHistory) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM132801h = this.f126137a.m132801h();
        if (!sQLiteDatabaseM132801h.isOpen() || (cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM132801h, "search_history", null, "channel = ? and keyword = ?", new String[]{String.valueOf(searchHistory.m105750a()), searchHistory.m105752c()}, null, null, null)) == null) {
            return false;
        }
        int count = cursorQuery.getCount();
        cursorQuery.close();
        return count > 0;
    }

    /* renamed from: e */
    public List<C25894b> m132813e() {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM132801h = this.f126137a.m132801h();
        if (!sQLiteDatabaseM132801h.isOpen() || (cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM132801h, "search_history", null, null, null, null, null, "searchTime desc")) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (cursorQuery.moveToNext()) {
            arrayList.add(m132815h(cursorQuery));
        }
        cursorQuery.close();
        return arrayList;
    }

    /* renamed from: f */
    public List<C25894b> m132814f(int channel) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM132801h = this.f126137a.m132801h();
        if (!sQLiteDatabaseM132801h.isOpen() || (cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM132801h, "search_history", null, "channel = ?", new String[]{String.valueOf(channel)}, null, null, "searchTime desc")) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (cursorQuery.moveToNext()) {
            arrayList.add(m132815h(cursorQuery));
        }
        cursorQuery.close();
        return arrayList;
    }

    /* renamed from: h */
    public C25894b m132815h(Cursor cursor) {
        C25894b c25894b = new C25894b();
        c25894b.m105756g(cursor.getString(cursor.getColumnIndex("keyword")));
        c25894b.m105754e(cursor.getInt(cursor.getColumnIndex("channel")));
        c25894b.m105755f(cursor.getInt(cursor.getColumnIndex("count")));
        c25894b.m105757h(cursor.getLong(cursor.getColumnIndex("searchTime")));
        return c25894b;
    }

    public C32662c(Context context) {
        C32660a c32660aM132796g = C32660a.m132796g(context);
        this.f126137a = c32660aM132796g;
        try {
            this.f126137a.m132799e(c32660aM132796g.m132802i());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
