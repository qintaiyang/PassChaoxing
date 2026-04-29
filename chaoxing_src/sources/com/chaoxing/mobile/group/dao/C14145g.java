package com.chaoxing.mobile.group.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.ArrayList;
import java.util.List;
import tg.C40293l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.group.dao.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14145g extends C40293l {

    /* renamed from: b */
    public static C14145g f48568b;

    /* renamed from: g */
    public synchronized boolean m54410g() {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        if (sQLiteDatabaseM163641i.isOpen()) {
            return NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C14136a0.f48510d, null, null) > 0;
        }
        return false;
    }

    /* renamed from: k */
    public synchronized boolean m54413k(C14144f searchHistory) {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        if (!sQLiteDatabaseM163641i.isOpen()) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("keyword", searchHistory.m54404b());
        contentValues.put("count", Integer.valueOf(searchHistory.m54403a()));
        contentValues.put("searchTime", Long.valueOf(searchHistory.m54405c()));
        return NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C14136a0.f48510d, null, contentValues) > 0;
    }

    /* renamed from: l */
    public synchronized boolean m54414l(C14144f searchHistory) {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        if (!sQLiteDatabaseM163641i.isOpen()) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("keyword", searchHistory.m54404b());
        contentValues.put("count", Integer.valueOf(searchHistory.m54403a()));
        contentValues.put("searchTime", Long.valueOf(searchHistory.m54405c()));
        return NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C14136a0.f48510d, contentValues, "keyword = ?", new String[]{searchHistory.m54404b()}) > 0;
    }

    /* renamed from: i */
    public static synchronized C14145g m54409i(Context context) {
        try {
            if (f48568b == null) {
                f48568b = new C14145g(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f48568b;
    }

    public boolean exist(String keyWord) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        if (!sQLiteDatabaseM163640h.isOpen() || (cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C14136a0.f48510d, null, "keyword = ?", new String[]{keyWord}, null, null, null)) == null) {
            return false;
        }
        int count = cursorQuery.getCount();
        cursorQuery.close();
        return count > 0;
    }

    /* renamed from: h */
    public List<C14144f> m54411h() {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        if (!sQLiteDatabaseM163640h.isOpen() || (cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C14136a0.f48510d, null, null, null, null, null, "searchTime desc")) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (cursorQuery.moveToNext()) {
            arrayList.add(m54412j(cursorQuery));
        }
        cursorQuery.close();
        return arrayList;
    }

    /* renamed from: j */
    public C14144f m54412j(Cursor cursor) {
        C14144f c14144f = new C14144f();
        c14144f.m54407e(cursor.getString(cursor.getColumnIndex("keyword")));
        c14144f.m54406d(cursor.getInt(cursor.getColumnIndex("count")));
        c14144f.m54408f(cursor.getLong(cursor.getColumnIndex("searchTime")));
        return c14144f;
    }

    public C14145g(Context context) {
        super(context);
    }
}
