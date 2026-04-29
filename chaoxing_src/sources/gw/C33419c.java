package gw;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.fanzhou.statistics.dao.StatisticInfo;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import gw.C33418b;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: gw.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C33419c {

    /* renamed from: b */
    public static C33419c f128063b;

    /* renamed from: a */
    public C33417a f128064a;

    /* renamed from: a */
    public synchronized boolean m135384a(int id2) {
        SQLiteDatabase sQLiteDatabaseM135377j = this.f128064a.m135377j();
        if (!sQLiteDatabaseM135377j.isOpen()) {
            return false;
        }
        try {
            return NBSSQLiteInstrumentation.delete(sQLiteDatabaseM135377j, C33418b.c.f128054c, "id=?", new String[]{String.valueOf(id2)}) > 0;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: g */
    public synchronized boolean m135389g(StatisticInfo statisticInfo) {
        SQLiteDatabase sQLiteDatabaseM135378k = this.f128064a.m135378k();
        if (!sQLiteDatabaseM135378k.isOpen()) {
            return false;
        }
        ContentValues contentValuesM135390h = m135390h(statisticInfo);
        if (contentValuesM135390h == null) {
            return false;
        }
        return NBSSQLiteInstrumentation.insert(sQLiteDatabaseM135378k, C33418b.c.f128054c, null, contentValuesM135390h) > 0;
    }

    /* renamed from: e */
    public static synchronized C33419c m135383e(Context context) {
        try {
            if (f128063b == null) {
                f128063b = new C33419c(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f128063b;
    }

    /* renamed from: b */
    public List<StatisticInfo> m135385b() {
        SQLiteDatabase sQLiteDatabaseM135377j = this.f128064a.m135377j();
        if (!sQLiteDatabaseM135377j.isOpen()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM135377j, C33418b.c.f128054c, null, null, null, null, null, null);
        if (cursorQuery == null) {
            return arrayList;
        }
        while (cursorQuery.moveToNext()) {
            arrayList.add(m135388f(cursorQuery));
        }
        cursorQuery.close();
        return arrayList;
    }

    /* renamed from: c */
    public StatisticInfo m135386c() {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM135377j = this.f128064a.m135377j();
        if (!sQLiteDatabaseM135377j.isOpen() || (cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM135377j, C33418b.c.f128054c, null, null, null, null, null, null, "1")) == null) {
            return null;
        }
        StatisticInfo statisticInfoM135388f = cursorQuery.moveToFirst() ? m135388f(cursorQuery) : null;
        cursorQuery.close();
        return statisticInfoM135388f;
    }

    /* renamed from: d */
    public StatisticInfo m135387d(String schoolId, String username) {
        String str;
        SQLiteDatabase sQLiteDatabaseM135377j = this.f128064a.m135377j();
        if (!sQLiteDatabaseM135377j.isOpen()) {
            return null;
        }
        if (username == null) {
            str = "username is null";
        } else {
            str = "username = '" + username + "' ";
        }
        Cursor cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM135377j, C33418b.c.f128054c, null, "(schoolId = ? and " + str + ") or username = 'guest' ", new String[]{schoolId}, null, null, null, "1");
        if (cursorQuery == null) {
            return null;
        }
        StatisticInfo statisticInfoM135388f = cursorQuery.moveToFirst() ? m135388f(cursorQuery) : null;
        cursorQuery.close();
        return statisticInfoM135388f;
    }

    /* renamed from: f */
    public StatisticInfo m135388f(Cursor cursor) {
        StatisticInfo statisticInfo = new StatisticInfo();
        statisticInfo.setId(cursor.getInt(cursor.getColumnIndex("id")));
        statisticInfo.setUrl(cursor.getString(cursor.getColumnIndex("url")));
        statisticInfo.setMethod(cursor.getString(cursor.getColumnIndex("method")));
        statisticInfo.setParams(cursor.getString(cursor.getColumnIndex("params")));
        statisticInfo.setUsername(cursor.getString(cursor.getColumnIndex("username")));
        statisticInfo.setSchoolId(cursor.getString(cursor.getColumnIndex(C33418b.c.f128060i)));
        return statisticInfo;
    }

    /* renamed from: h */
    public ContentValues m135390h(StatisticInfo statisticInfo) {
        if (statisticInfo == null) {
            return null;
        }
        ContentValues contentValues = new ContentValues();
        if (statisticInfo.getUrl() != null) {
            contentValues.put("url", statisticInfo.getUrl());
        }
        if (statisticInfo.getUrl() != null) {
            contentValues.put("method", statisticInfo.getMethod());
        }
        if (statisticInfo.getUrl() != null) {
            contentValues.put("params", statisticInfo.getParams());
        }
        if (statisticInfo.getUsername() != null) {
            contentValues.put("username", statisticInfo.getUsername());
        }
        contentValues.put(C33418b.c.f128060i, statisticInfo.getSchoolId());
        return contentValues;
    }

    public C33419c(Context context) {
        this.f128064a = C33417a.m135371i(context);
    }
}
