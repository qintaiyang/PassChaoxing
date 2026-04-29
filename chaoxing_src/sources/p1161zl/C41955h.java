package p1161zl;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import p1126yl.C41666v;
import p1161zl.C41948a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: zl.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41955h {

    /* renamed from: b */
    public static C41955h f152437b;

    /* renamed from: a */
    public C41949b f152438a;

    /* renamed from: a */
    public synchronized boolean m169930a() {
        SQLiteDatabase sQLiteDatabaseM169845i = this.f152438a.m169845i();
        if (sQLiteDatabaseM169845i.isOpen()) {
            return NBSSQLiteInstrumentation.delete(sQLiteDatabaseM169845i, C41948a.f.f152400d, null, null) > 0;
        }
        return false;
    }

    /* renamed from: e */
    public synchronized boolean m169933e(C41666v userSettingInfo) {
        SQLiteDatabase sQLiteDatabaseM169845i = this.f152438a.m169845i();
        if (!sQLiteDatabaseM169845i.isOpen()) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("username", userSettingInfo.m168810c());
        contentValues.put(C41948a.f.f152402f, Integer.valueOf(userSettingInfo.m168811d()));
        contentValues.put(C41948a.f.f152405i, Integer.valueOf(userSettingInfo.m168808a()));
        contentValues.put(C41948a.f.f152403g, Integer.valueOf(userSettingInfo.m168809b()));
        return NBSSQLiteInstrumentation.insert(sQLiteDatabaseM169845i, C41948a.f.f152400d, null, contentValues) > 0;
    }

    /* renamed from: g */
    public synchronized boolean m169935g(C41666v userSettingInfo) {
        SQLiteDatabase sQLiteDatabaseM169845i = this.f152438a.m169845i();
        if (!sQLiteDatabaseM169845i.isOpen()) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("username", userSettingInfo.m168810c());
        contentValues.put(C41948a.f.f152402f, Integer.valueOf(userSettingInfo.m168811d()));
        contentValues.put(C41948a.f.f152405i, Integer.valueOf(userSettingInfo.m168808a()));
        contentValues.put(C41948a.f.f152403g, Integer.valueOf(userSettingInfo.m168809b()));
        return NBSSQLiteInstrumentation.update(sQLiteDatabaseM169845i, C41948a.f.f152400d, contentValues, "username = ?", new String[]{userSettingInfo.m168810c()}) > 0;
    }

    /* renamed from: d */
    public static synchronized C41955h m169929d(Context context) {
        try {
            if (f152437b == null) {
                f152437b = new C41955h(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f152437b;
    }

    /* renamed from: b */
    public boolean m169931b(String username) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM169844h = this.f152438a.m169844h();
        if (!sQLiteDatabaseM169844h.isOpen() || (cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM169844h, C41948a.f.f152400d, null, "username = ?", new String[]{username}, null, null, null)) == null) {
            return false;
        }
        int count = cursorQuery.getCount();
        cursorQuery.close();
        return count > 0;
    }

    /* renamed from: c */
    public C41666v m169932c(String username) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM169844h = this.f152438a.m169844h();
        if (!sQLiteDatabaseM169844h.isOpen() || (cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM169844h, C41948a.f.f152400d, null, "username = ?", new String[]{username}, null, null, null)) == null) {
            return null;
        }
        if (cursorQuery.getCount() == 0) {
            cursorQuery.close();
            return null;
        }
        C41666v c41666v = new C41666v();
        if (cursorQuery.moveToFirst()) {
            c41666v.m168814g(cursorQuery.getString(cursorQuery.getColumnIndex("username")));
            c41666v.m168815h(cursorQuery.getInt(cursorQuery.getColumnIndex(C41948a.f.f152402f)));
            c41666v.m168813f(cursorQuery.getInt(cursorQuery.getColumnIndex(C41948a.f.f152403g)));
            c41666v.m168812e(cursorQuery.getInt(cursorQuery.getColumnIndex(C41948a.f.f152405i)));
        }
        cursorQuery.close();
        return c41666v;
    }

    public C41955h(Context context) {
        this.f152438a = C41949b.m169838g(context);
    }

    /* renamed from: f */
    public boolean m169934f(C41666v userSettingInfo) {
        if (m169931b(userSettingInfo.m168810c())) {
            return m169935g(userSettingInfo);
        }
        return m169933e(userSettingInfo);
    }
}
