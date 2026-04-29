package com.chaoxing.mobile.scan;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.fanzhou.document.SearchResultInfo;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p1161zl.C41948a;
import p1161zl.C41949b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.scan.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C21894b {

    /* renamed from: c */
    public static Map<String, C21894b> f80840c;

    /* renamed from: a */
    public C41949b f80841a;

    /* renamed from: b */
    public String f80842b;

    /* renamed from: a */
    public synchronized boolean m87400a(String ssnum) {
        SQLiteDatabase sQLiteDatabaseM169845i = this.f80841a.m169845i();
        boolean z11 = false;
        if (!sQLiteDatabaseM169845i.isOpen()) {
            return false;
        }
        try {
            if (NBSSQLiteInstrumentation.delete(sQLiteDatabaseM169845i, "\"scannedRecords" + this.f80842b + "\"", "ssnum = ?", new String[]{ssnum}) > 0) {
                z11 = true;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return z11;
    }

    /* renamed from: b */
    public synchronized boolean m87401b() {
        SQLiteDatabase sQLiteDatabaseM169845i = this.f80841a.m169845i();
        boolean z11 = false;
        if (!sQLiteDatabaseM169845i.isOpen()) {
            return false;
        }
        try {
            if (NBSSQLiteInstrumentation.delete(sQLiteDatabaseM169845i, "\"scannedRecords" + this.f80842b + "\"", null, null) > 0) {
                z11 = true;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return z11;
    }

    /* renamed from: i */
    public final synchronized boolean m87407i(SearchResultInfo searchResultInfo) {
        SQLiteDatabase sQLiteDatabaseM169845i = this.f80841a.m169845i();
        boolean z11 = false;
        if (!sQLiteDatabaseM169845i.isOpen()) {
            return false;
        }
        try {
            if (NBSSQLiteInstrumentation.insert(sQLiteDatabaseM169845i, "\"scannedRecords" + this.f80842b + "\"", null, m87406h(searchResultInfo)) > 0) {
                z11 = true;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return z11;
    }

    /* renamed from: j */
    public synchronized boolean m87408j(SearchResultInfo searchResultInfo) {
        if (searchResultInfo != null) {
            if (searchResultInfo.getSsnum() != null) {
                SearchResultInfo searchResultInfoM87405g = m87405g(searchResultInfo.getSsnum());
                if (searchResultInfoM87405g != null) {
                    return m87411m(searchResultInfoM87405g, searchResultInfo);
                }
                return m87407i(searchResultInfo);
            }
        }
        return false;
    }

    /* renamed from: m */
    public final synchronized boolean m87411m(SearchResultInfo oldInfo, SearchResultInfo searchResultInfo) {
        SQLiteDatabase sQLiteDatabaseM169845i = this.f80841a.m169845i();
        boolean z11 = false;
        if (!sQLiteDatabaseM169845i.isOpen()) {
            return false;
        }
        try {
            if (NBSSQLiteInstrumentation.update(sQLiteDatabaseM169845i, "\"scannedRecords" + this.f80842b + "\"", m87406h(searchResultInfo), "ssnum = ?", new String[]{searchResultInfo.getSsnum()}) > 0) {
                z11 = true;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return z11;
    }

    /* renamed from: e */
    public static synchronized C21894b m87399e(Context context, String owner) {
        C21894b c21894b;
        try {
            if (f80840c == null) {
                f80840c = new HashMap();
            }
            c21894b = f80840c.get(owner);
            if (c21894b == null) {
                c21894b = new C21894b(context.getApplicationContext(), owner);
                f80840c.put(owner, c21894b);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return c21894b;
    }

    /* renamed from: c */
    public ArrayList<Map<String, Object>> m87402c() {
        SQLiteDatabase sQLiteDatabaseM169844h = this.f80841a.m169844h();
        Cursor cursorQuery = null;
        if (!sQLiteDatabaseM169844h.isOpen()) {
            return null;
        }
        ArrayList<Map<String, Object>> arrayList = new ArrayList<>();
        try {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM169844h, "\"scannedRecords" + this.f80842b + "\" order by insertTime desc", null, null, null, null, null, null);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (cursorQuery == null) {
            return arrayList;
        }
        if (cursorQuery.getCount() == 0) {
            cursorQuery.close();
            return arrayList;
        }
        while (cursorQuery.moveToNext()) {
            SearchResultInfo searchResultInfoM87410l = m87410l(cursorQuery);
            HashMap map = new HashMap();
            map.put("resultInfo", searchResultInfoM87410l);
            arrayList.add(map);
        }
        cursorQuery.close();
        return arrayList;
    }

    /* renamed from: d */
    public int m87403d() {
        SQLiteDatabase sQLiteDatabaseM169844h = this.f80841a.m169844h();
        if (!sQLiteDatabaseM169844h.isOpen()) {
            return 0;
        }
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM169844h, "select count(*) from \"scannedRecords" + this.f80842b + "\"", null);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (cursorRawQuery == null) {
            return 0;
        }
        int i11 = cursorRawQuery.moveToFirst() ? cursorRawQuery.getInt(0) : 0;
        cursorRawQuery.close();
        return i11;
    }

    /* renamed from: f */
    public ArrayList<Map<String, Object>> m87404f(int pageNo, int limit) {
        ArrayList<Map<String, Object>> arrayList = new ArrayList<>();
        SQLiteDatabase sQLiteDatabaseM169844h = this.f80841a.m169844h();
        if (sQLiteDatabaseM169844h.isOpen()) {
            String str = "select * from \"scannedRecords" + this.f80842b + "\" order by insertTime desc" + (" limit " + limit + " offset " + (pageNo * limit));
            Cursor cursorRawQuery = null;
            try {
                cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM169844h, str, null);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            if (cursorRawQuery != null) {
                if (cursorRawQuery.getCount() == 0) {
                    cursorRawQuery.close();
                    return arrayList;
                }
                while (cursorRawQuery.moveToNext()) {
                    SearchResultInfo searchResultInfoM87410l = m87410l(cursorRawQuery);
                    HashMap map = new HashMap();
                    map.put("resultInfo", searchResultInfoM87410l);
                    arrayList.add(map);
                }
                cursorRawQuery.close();
                return arrayList;
            }
        }
        return arrayList;
    }

    /* renamed from: g */
    public SearchResultInfo m87405g(String ssnum) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM169844h = this.f80841a.m169844h();
        SearchResultInfo searchResultInfoM87410l = null;
        if (!sQLiteDatabaseM169844h.isOpen()) {
            return null;
        }
        try {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM169844h, "\"scannedRecords" + this.f80842b + "\"", null, "ssnum = ?", new String[]{String.valueOf(ssnum)}, null, null, null);
        } catch (Exception e11) {
            e11.printStackTrace();
            cursorQuery = null;
        }
        if (cursorQuery == null) {
            return null;
        }
        if (cursorQuery.getCount() == 0) {
            cursorQuery.close();
            return null;
        }
        while (cursorQuery.moveToNext()) {
            searchResultInfoM87410l = m87410l(cursorQuery);
        }
        cursorQuery.close();
        return searchResultInfoM87410l;
    }

    /* renamed from: h */
    public final ContentValues m87406h(SearchResultInfo searchResultInfo) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("author", searchResultInfo.getAuthor());
        contentValues.put(C41948a.c.f152356j, searchResultInfo.getCoverUrl());
        contentValues.put(C41948a.c.f152355i, searchResultInfo.getDxid());
        contentValues.put("introduce", searchResultInfo.getIntroduce());
        contentValues.put("isbn", searchResultInfo.getIsbn());
        contentValues.put("publisher", searchResultInfo.getPublisher());
        contentValues.put(C41948a.c.f152351e, searchResultInfo.getSsnum());
        contentValues.put("title", searchResultInfo.getTitle());
        contentValues.put("year", searchResultInfo.getYear());
        contentValues.put("insertTime", Long.valueOf(System.currentTimeMillis()));
        return contentValues;
    }

    /* renamed from: k */
    public boolean m87409k(String ssnum) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM169844h = this.f80841a.m169844h();
        if (!sQLiteDatabaseM169844h.isOpen()) {
            return false;
        }
        try {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM169844h, "\"scannedRecords" + this.f80842b + "\"", null, "ssnum = ?", new String[]{String.valueOf(ssnum)}, null, null, null);
        } catch (Exception e11) {
            e11.printStackTrace();
            cursorQuery = null;
        }
        if (cursorQuery == null) {
            return false;
        }
        int count = cursorQuery.getCount();
        cursorQuery.close();
        return count > 0;
    }

    /* renamed from: l */
    public final SearchResultInfo m87410l(Cursor cursor) {
        SearchResultInfo searchResultInfo = new SearchResultInfo();
        searchResultInfo.setAuthor(cursor.getString(cursor.getColumnIndex("author")));
        searchResultInfo.setCoverUrl(cursor.getString(cursor.getColumnIndex(C41948a.c.f152356j)));
        searchResultInfo.setIsbn(cursor.getString(cursor.getColumnIndex("isbn")));
        searchResultInfo.setPublisher(cursor.getString(cursor.getColumnIndex("publisher")));
        searchResultInfo.setSsnum(cursor.getString(cursor.getColumnIndex(C41948a.c.f152351e)));
        searchResultInfo.setTitle(cursor.getString(cursor.getColumnIndex("title")));
        searchResultInfo.setYear(cursor.getString(cursor.getColumnIndex("year")));
        searchResultInfo.setIntroduce(cursor.getString(cursor.getColumnIndex("introduce")));
        searchResultInfo.setDxid(cursor.getString(cursor.getColumnIndex(C41948a.c.f152355i)));
        searchResultInfo.setInsertTime(cursor.getInt(cursor.getColumnIndex("insertTime")));
        return searchResultInfo;
    }

    public C21894b(Context context, String owner) {
        this.f80841a = C41949b.m169838g(context);
        this.f80842b = URLEncoder.encode(owner);
        try {
            this.f80841a.m169841d(this.f80841a.m169845i(), this.f80842b);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
