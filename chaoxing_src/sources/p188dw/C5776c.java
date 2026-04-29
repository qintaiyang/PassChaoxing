package p188dw;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.fanzhou.scholarship.document.C5645b;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.ArrayList;
import java.util.List;
import p188dw.C5775b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: dw.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C5776c {

    /* renamed from: b */
    public static C5776c f18066b;

    /* renamed from: a */
    public C5774a f18067a;

    /* renamed from: a */
    public synchronized boolean m19344a() {
        SQLiteDatabase sQLiteDatabaseM19337i = this.f18067a.m19337i();
        if (sQLiteDatabaseM19337i.isOpen()) {
            return NBSSQLiteInstrumentation.delete(sQLiteDatabaseM19337i, C5775b.c.f18059a, (String) null, (String[]) null) > 0;
        }
        return false;
    }

    /* renamed from: b */
    public synchronized boolean m19345b(long channel) {
        SQLiteDatabase sQLiteDatabaseM19337i = this.f18067a.m19337i();
        if (sQLiteDatabaseM19337i.isOpen()) {
            return NBSSQLiteInstrumentation.delete(sQLiteDatabaseM19337i, C5775b.c.f18059a, "channel = ?", new String[]{String.valueOf(channel)}) > 0;
        }
        return false;
    }

    /* renamed from: c */
    public synchronized boolean m19346c(long channel, String keyword) {
        SQLiteDatabase sQLiteDatabaseM19337i = this.f18067a.m19337i();
        if (sQLiteDatabaseM19337i.isOpen()) {
            return NBSSQLiteInstrumentation.delete(sQLiteDatabaseM19337i, C5775b.c.f18059a, "channel = ? and keyword=?", new String[]{String.valueOf(channel), keyword}) > 0;
        }
        return false;
    }

    /* renamed from: i */
    public synchronized boolean m19351i(C5645b searchHistory) {
        SQLiteDatabase sQLiteDatabaseM19337i = this.f18067a.m19337i();
        if (!sQLiteDatabaseM19337i.isOpen()) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(C5775b.c.f18060b, searchHistory.m18989c());
        contentValues.put("channel", Integer.valueOf(searchHistory.m18987a()));
        contentValues.put(C5775b.c.f18062d, Integer.valueOf(searchHistory.m18988b()));
        contentValues.put(C5775b.c.f18063e, Long.valueOf(searchHistory.m18990d()));
        return NBSSQLiteInstrumentation.insert(sQLiteDatabaseM19337i, C5775b.c.f18059a, (String) null, contentValues) > 0;
    }

    /* renamed from: j */
    public synchronized boolean m19352j(C5645b searchHistory) {
        SQLiteDatabase sQLiteDatabaseM19337i = this.f18067a.m19337i();
        if (!sQLiteDatabaseM19337i.isOpen()) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(C5775b.c.f18060b, searchHistory.m18989c());
        contentValues.put("channel", Integer.valueOf(searchHistory.m18987a()));
        contentValues.put(C5775b.c.f18062d, Integer.valueOf(searchHistory.m18988b()));
        contentValues.put(C5775b.c.f18063e, Long.valueOf(searchHistory.m18990d()));
        return NBSSQLiteInstrumentation.update(sQLiteDatabaseM19337i, C5775b.c.f18059a, contentValues, "keyword = ?", new String[]{searchHistory.m18989c()}) > 0;
    }

    /* renamed from: g */
    public static synchronized C5776c m19343g(Context context) {
        try {
            if (f18066b == null) {
                f18066b = new C5776c(context.getApplicationContext());
            }
        } catch (Throwable th) {
            throw th;
        }
        return f18066b;
    }

    /* renamed from: d */
    public boolean m19347d(C5645b searchHistory) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM19336h = this.f18067a.m19336h();
        if (!sQLiteDatabaseM19336h.isOpen() || (cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM19336h, C5775b.c.f18059a, (String[]) null, "channel = ? and keyword = ?", new String[]{String.valueOf(searchHistory.m18987a()), searchHistory.m18989c()}, (String) null, (String) null, (String) null)) == null) {
            return false;
        }
        int count = cursorQuery.getCount();
        cursorQuery.close();
        return count > 0;
    }

    /* renamed from: e */
    public List<C5645b> m19348e() {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM19336h = this.f18067a.m19336h();
        if (!sQLiteDatabaseM19336h.isOpen() || (cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM19336h, C5775b.c.f18059a, (String[]) null, (String) null, (String[]) null, (String) null, (String) null, "searchTime desc")) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (cursorQuery.moveToNext()) {
            arrayList.add(m19350h(cursorQuery));
        }
        cursorQuery.close();
        return arrayList;
    }

    /* renamed from: f */
    public List<C5645b> m19349f(int channel) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM19336h = this.f18067a.m19336h();
        if (!sQLiteDatabaseM19336h.isOpen() || (cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM19336h, C5775b.c.f18059a, (String[]) null, "channel = ?", new String[]{String.valueOf(channel)}, (String) null, (String) null, "searchTime desc")) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (cursorQuery.moveToNext()) {
            arrayList.add(m19350h(cursorQuery));
        }
        cursorQuery.close();
        return arrayList;
    }

    /* renamed from: h */
    public C5645b m19350h(Cursor cursor) {
        C5645b c5645b = new C5645b();
        c5645b.m18993g(cursor.getString(cursor.getColumnIndex(C5775b.c.f18060b)));
        c5645b.m18991e(cursor.getInt(cursor.getColumnIndex("channel")));
        c5645b.m18992f(cursor.getInt(cursor.getColumnIndex(C5775b.c.f18062d)));
        c5645b.m18994h(cursor.getLong(cursor.getColumnIndex(C5775b.c.f18063e)));
        return c5645b;
    }

    public C5776c(Context context) {
        C5774a c5774aM19331g = C5774a.m19331g(context);
        this.f18067a = c5774aM19331g;
        try {
            this.f18067a.m19334e(c5774aM19331g.m19337i());
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
