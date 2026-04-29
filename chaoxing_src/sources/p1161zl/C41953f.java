package p1161zl;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.chaoxing.core.dao.C6761a;
import com.chaoxing.mobile.rss.RssActionHistory;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.ArrayList;
import java.util.List;
import p1161zl.C41948a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: zl.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41953f {

    /* renamed from: b */
    public static C41953f f152432b;

    /* renamed from: a */
    public C41949b f152433a;

    /* renamed from: a */
    public synchronized boolean m169906a(long id2) {
        SQLiteDatabase sQLiteDatabaseM169845i = this.f152433a.m169845i();
        if (!sQLiteDatabaseM169845i.isOpen()) {
            return false;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(id2);
        sb2.append("");
        return NBSSQLiteInstrumentation.delete(sQLiteDatabaseM169845i, C41948a.b.f152342d, "id = ?", new String[]{sb2.toString()}) > 0;
    }

    /* renamed from: b */
    public synchronized boolean m169907b(String uuid, String owner, int action) {
        SQLiteDatabase sQLiteDatabaseM169845i = this.f152433a.m169845i();
        if (!sQLiteDatabaseM169845i.isOpen()) {
            return false;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(action);
        sb2.append("");
        return NBSSQLiteInstrumentation.delete(sQLiteDatabaseM169845i, C41948a.b.f152342d, "uuid = ? and owner = ? and action = ?", new String[]{uuid, owner, sb2.toString()}) > 0;
    }

    /* renamed from: c */
    public synchronized boolean m169908c() {
        SQLiteDatabase sQLiteDatabaseM169845i = this.f152433a.m169845i();
        if (sQLiteDatabaseM169845i.isOpen()) {
            return NBSSQLiteInstrumentation.delete(sQLiteDatabaseM169845i, C41948a.b.f152342d, null, null) > 0;
        }
        return false;
    }

    /* renamed from: h */
    public synchronized boolean m169912h(RssActionHistory actionHistory) {
        SQLiteDatabase sQLiteDatabaseM169845i = this.f152433a.m169845i();
        if (!sQLiteDatabaseM169845i.isOpen()) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Long.valueOf(actionHistory.getId()));
        contentValues.put("action", Integer.valueOf(actionHistory.getAction()));
        contentValues.put("owner", actionHistory.getOwner());
        contentValues.put("resourceType", Integer.valueOf(actionHistory.getType()));
        contentValues.put("uuid", actionHistory.getUuid());
        return NBSSQLiteInstrumentation.insert(sQLiteDatabaseM169845i, C41948a.b.f152342d, null, contentValues) > 0;
    }

    /* renamed from: g */
    public static synchronized C41953f m169905g(Context context) {
        try {
            if (f152432b == null) {
                f152432b = new C41953f(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f152432b;
    }

    /* renamed from: d */
    public boolean m169909d(String uuid, String owner, int action) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM169845i = this.f152433a.m169845i();
        if (!sQLiteDatabaseM169845i.isOpen() || (cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM169845i, C41948a.b.f152342d, null, "uuid = ? and owner = ? and action = ?", new String[]{uuid, owner, String.valueOf(action)}, null, null, null)) == null) {
            return false;
        }
        int count = cursorQuery.getCount();
        cursorQuery.close();
        return count > 0;
    }

    /* renamed from: e */
    public List<RssActionHistory> m169910e(String username) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM169844h = this.f152433a.m169844h();
        if (!sQLiteDatabaseM169844h.isOpen() || (cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM169844h, C41948a.b.f152342d, null, "owner = ?", new String[]{username}, null, null, null)) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (cursorQuery.moveToNext()) {
            arrayList.add(m169911f(cursorQuery));
        }
        cursorQuery.close();
        return arrayList;
    }

    /* renamed from: f */
    public RssActionHistory m169911f(Cursor cursor) {
        RssActionHistory rssActionHistory = new RssActionHistory();
        rssActionHistory.setId(cursor.getLong(cursor.getColumnIndex("id")));
        rssActionHistory.setAction(cursor.getInt(cursor.getColumnIndex("action")));
        rssActionHistory.setOwner(cursor.getString(cursor.getColumnIndex("owner")));
        rssActionHistory.setType(cursor.getInt(cursor.getColumnIndex("resourceType")));
        rssActionHistory.setUuid(cursor.getString(cursor.getColumnIndex("uuid")));
        return rssActionHistory;
    }

    public C41953f(Context context) {
        C41949b c41949bM169838g = C41949b.m169838g(context);
        this.f152433a = c41949bM169838g;
        try {
            C6761a.m24577f(c41949bM169838g.m169845i(), new C41948a.b(), null);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
