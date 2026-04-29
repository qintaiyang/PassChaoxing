package p1123yi;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.chaoxing.mobile.librarys.bookshelf.C16353a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.ArrayList;
import java.util.List;
import tg.C40293l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: yi.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C41640a extends C40293l {

    /* renamed from: b */
    public static C41640a f151138b;

    public synchronized boolean delete(String ssid) {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        if (!sQLiteDatabaseM163641i.isOpen()) {
            return false;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C41641b.f151142g);
        sb2.append(" = ?");
        return NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C41641b.f151139d, sb2.toString(), new String[]{ssid}) > 0;
    }

    /* renamed from: h */
    public synchronized boolean m168621h() {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        if (sQLiteDatabaseM163641i.isOpen()) {
            return NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C41641b.f151139d, null, null) > 0;
        }
        return false;
    }

    /* renamed from: n */
    public synchronized boolean m168626n(C16353a downloadAssist) {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        if (!sQLiteDatabaseM163641i.isOpen()) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(C41641b.f151140e, downloadAssist.m63146b());
        contentValues.put(C41641b.f151141f, downloadAssist.m63148d());
        contentValues.put(C41641b.f151142g, downloadAssist.m63147c());
        contentValues.put(C41641b.f151143h, downloadAssist.m63145a());
        return NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C41641b.f151139d, null, contentValues) > 0;
    }

    /* renamed from: p */
    public synchronized boolean m168628p(C16353a downloadAssist) {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        if (!sQLiteDatabaseM163641i.isOpen()) {
            return false;
        }
        String str = C41641b.f151142g + " = ?";
        ContentValues contentValues = new ContentValues();
        contentValues.put(C41641b.f151140e, downloadAssist.m63146b());
        contentValues.put(C41641b.f151141f, downloadAssist.m63148d());
        contentValues.put(C41641b.f151142g, downloadAssist.m63147c());
        contentValues.put(C41641b.f151143h, downloadAssist.m63145a());
        return NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C41641b.f151139d, contentValues, str, new String[]{downloadAssist.m63147c()}) > 0;
    }

    /* renamed from: m */
    public static synchronized C41640a m168619m(Context context) {
        try {
            if (f151138b == null) {
                f151138b = new C41640a(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f151138b;
    }

    public boolean exist(String ssid) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        if (!sQLiteDatabaseM163640h.isOpen()) {
            return false;
        }
        Cursor cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C41641b.f151139d, null, C41641b.f151142g + " = ?", new String[]{ssid}, null, null, null);
        if (cursorQuery == null) {
            return false;
        }
        int count = cursorQuery.getCount();
        cursorQuery.close();
        return count > 0;
    }

    /* renamed from: i */
    public boolean m168622i(String dxNumber) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        if (!sQLiteDatabaseM163640h.isOpen()) {
            return false;
        }
        Cursor cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C41641b.f151139d, null, C41641b.f151140e + " = ?", new String[]{dxNumber}, null, null, null);
        if (cursorQuery == null) {
            return false;
        }
        int count = cursorQuery.getCount();
        cursorQuery.close();
        return count > 0;
    }

    /* renamed from: j */
    public C16353a m168623j(String ssid) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        if (!sQLiteDatabaseM163640h.isOpen()) {
            return null;
        }
        Cursor cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C41641b.f151139d, null, C41641b.f151142g + " = ?", new String[]{ssid}, null, null, null);
        if (cursorQuery == null) {
            return null;
        }
        if (cursorQuery.getCount() == 0) {
            cursorQuery.close();
            return null;
        }
        C16353a c16353a = new C16353a();
        if (cursorQuery.moveToFirst()) {
            c16353a.m63150f(cursorQuery.getString(cursorQuery.getColumnIndex(C41641b.f151140e)));
            c16353a.m63152h(cursorQuery.getString(cursorQuery.getColumnIndex(C41641b.f151141f)));
            c16353a.m63151g(cursorQuery.getString(cursorQuery.getColumnIndex(C41641b.f151142g)));
            c16353a.m63149e(cursorQuery.getString(cursorQuery.getColumnIndex(C41641b.f151143h)));
        }
        cursorQuery.close();
        return c16353a;
    }

    /* renamed from: k */
    public List<C16353a> m168624k() {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        if (!sQLiteDatabaseM163640h.isOpen()) {
            return null;
        }
        Cursor cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C41641b.f151139d, null, C41641b.f151142g + " = ?", null, null, null, null);
        if (cursorQuery == null) {
            return null;
        }
        if (cursorQuery.getCount() == 0) {
            cursorQuery.close();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (cursorQuery.moveToNext()) {
            C16353a c16353a = new C16353a();
            c16353a.m63150f(cursorQuery.getString(cursorQuery.getColumnIndex(C41641b.f151140e)));
            c16353a.m63152h(cursorQuery.getString(cursorQuery.getColumnIndex(C41641b.f151141f)));
            c16353a.m63151g(cursorQuery.getString(cursorQuery.getColumnIndex(C41641b.f151142g)));
            c16353a.m63149e(cursorQuery.getString(cursorQuery.getColumnIndex(C41641b.f151143h)));
            arrayList.add(c16353a);
        }
        cursorQuery.close();
        return arrayList;
    }

    /* renamed from: l */
    public C16353a m168625l(String dxNumber) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        if (!sQLiteDatabaseM163640h.isOpen()) {
            return null;
        }
        Cursor cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C41641b.f151139d, null, C41641b.f151140e + " = ?", new String[]{dxNumber}, null, null, null);
        if (cursorQuery == null) {
            return null;
        }
        if (cursorQuery.getCount() == 0) {
            cursorQuery.close();
            return null;
        }
        C16353a c16353a = new C16353a();
        if (cursorQuery.moveToFirst()) {
            c16353a.m63150f(cursorQuery.getString(cursorQuery.getColumnIndex(C41641b.f151140e)));
            c16353a.m63152h(cursorQuery.getString(cursorQuery.getColumnIndex(C41641b.f151141f)));
            c16353a.m63151g(cursorQuery.getString(cursorQuery.getColumnIndex(C41641b.f151142g)));
            c16353a.m63149e(cursorQuery.getString(cursorQuery.getColumnIndex(C41641b.f151143h)));
        }
        cursorQuery.close();
        return c16353a;
    }

    public C41640a(Context context) {
        super(context);
    }

    /* renamed from: o */
    public boolean m168627o(C16353a downloadAssist) {
        if (exist(downloadAssist.m63147c())) {
            return m168628p(downloadAssist);
        }
        return m168626n(downloadAssist);
    }

    /* renamed from: g */
    public void m168620g() {
    }
}
