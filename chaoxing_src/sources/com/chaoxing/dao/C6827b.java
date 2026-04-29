package com.chaoxing.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.activity.C0264s;
import com.chaoxing.android.log.C6335d;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.HashMap;
import java.util.Map;
import p584ft.C33159s;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.dao.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6827b {

    /* renamed from: a */
    public Context f21238a;

    /* renamed from: u */
    public static void m24993u(SQLiteDatabase db2) throws SQLException {
        String str = "INSERT INTO bookFont (fontTitle, fontName, fontDefault, insertTime, updateTime) VALUES ('黑体', 'simhei.ttf', 1, " + System.currentTimeMillis() + ", " + System.currentTimeMillis() + ");";
        if (C0264s.m968a(db2)) {
            NBSSQLiteInstrumentation.execSQL(db2, str);
        } else {
            db2.execSQL(str);
        }
    }

    /* renamed from: e */
    public boolean m24999e(String ssid, String title) {
        String[] strArr = {"ssid", "title", "pageType", "pageNo", "remark", "insertTime", "updateTime"};
        SQLiteDatabase sQLiteDatabaseM134700c = C33159s.m134700c();
        String str = "ssid='" + ssid + "' AND title='" + title + "'";
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM134700c) ? sQLiteDatabaseM134700c.query(true, "bookMark", strArr, str, null, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM134700c, true, "bookMark", strArr, str, null, null, null, null, null);
        boolean z11 = cursorQuery.getCount() > 0;
        cursorQuery.close();
        return z11;
    }

    /* renamed from: f */
    public boolean m25000f(String ssid, int pageType, int pageNo) {
        boolean z11 = false;
        Cursor cursorQuery = null;
        try {
            try {
                String[] strArr = {"ssid", "title", "pageType", "pageNo", "remark", "insertTime", "updateTime"};
                SQLiteDatabase sQLiteDatabaseM134700c = C33159s.m134700c();
                String str = "ssid='" + ssid + "' AND pageType=" + pageType + " AND pageNo=" + pageNo + " AND title is not null";
                cursorQuery = !C0264s.m968a(sQLiteDatabaseM134700c) ? sQLiteDatabaseM134700c.query(true, "bookMark", strArr, str, null, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM134700c, true, "bookMark", strArr, str, null, null, null, null, null);
                if (cursorQuery.getCount() > 0) {
                    z11 = true;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                if (cursorQuery != null) {
                }
            }
            try {
                cursorQuery.close();
            } catch (Exception e12) {
                e12.printStackTrace();
            }
            return z11;
        } finally {
        }
    }

    /* renamed from: g */
    public Cursor m25001g(String ssid) {
        String[] strArr = {"ssid", "title", "pageType", "pageNo", "readRecord", "remark", "insertTime", "updateTime"};
        SQLiteDatabase sQLiteDatabaseM134700c = C33159s.m134700c();
        String str = "ssid='" + ssid + "' AND title NOT NULL ORDER BY insertTime ASC";
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM134700c) ? sQLiteDatabaseM134700c.query(true, "bookMark", strArr, str, null, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM134700c, true, "bookMark", strArr, str, null, null, null, null, null);
        if (cursorQuery != null) {
            cursorQuery.moveToFirst();
        }
        return cursorQuery;
    }

    /* renamed from: h */
    public Cursor m25002h(String ssid, String title) throws SQLException {
        Cursor cursorQuery;
        String[] strArr = {"ssid", "title", "pageType", "pageNo", "readRecord", "remark", "insertTime", "updateTime"};
        SQLiteDatabase sQLiteDatabaseM134700c = C33159s.m134700c();
        if (title != null) {
            String str = "ssid='" + ssid + "' AND title='" + title + "'";
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM134700c) ? sQLiteDatabaseM134700c.query(true, "bookMark", strArr, str, null, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM134700c, true, "bookMark", strArr, str, null, null, null, null, null);
            C6335d.m22919d().mo22905d("get bookmark", "title is null");
        } else {
            String str2 = "ssid='" + ssid + "' AND title IS NULL";
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM134700c) ? sQLiteDatabaseM134700c.query(true, "bookMark", strArr, str2, null, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM134700c, true, "bookMark", strArr, str2, null, null, null, null, null);
        }
        if (cursorQuery != null) {
            cursorQuery.moveToFirst();
        }
        return cursorQuery;
    }

    /* renamed from: i */
    public Map<String, Object> m25003i(String ssid) {
        String[] strArr = {"ssid", "title", "pageType", "pageNo", "remark", "fontType", "fontNo", "readRecord"};
        SQLiteDatabase sQLiteDatabaseM134700c = C33159s.m134700c();
        String str = "ssid='" + ssid + "' AND title IS NULL";
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM134700c) ? sQLiteDatabaseM134700c.query(true, "bookMark", strArr, str, null, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM134700c, true, "bookMark", strArr, str, null, null, null, null, null);
        HashMap map = new HashMap();
        if (cursorQuery.getCount() > 0) {
            cursorQuery.moveToFirst();
            map.put("pageType", Integer.valueOf(cursorQuery.getInt(2)));
            map.put("pageNo", Integer.valueOf(cursorQuery.getInt(3)));
            map.put("fontName", cursorQuery.getString(cursorQuery.getColumnIndex("fontType")));
            map.put("fontSize", Integer.valueOf(cursorQuery.getInt(cursorQuery.getColumnIndex("fontNo"))));
            map.put("readRecord", cursorQuery.getString(cursorQuery.getColumnIndex("readRecord")));
        }
        cursorQuery.close();
        return map;
    }

    /* renamed from: j */
    public Map<String, Object> m25004j() {
        String[] strArr = {"fontTitle", "fontName"};
        SQLiteDatabase sQLiteDatabaseM134700c = C33159s.m134700c();
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM134700c) ? sQLiteDatabaseM134700c.query(true, "bookFont", strArr, "fontDefault = 1", null, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM134700c, true, "bookFont", strArr, "fontDefault = 1", null, null, null, null, null);
        HashMap map = new HashMap();
        if (cursorQuery.getCount() > 0) {
            cursorQuery.moveToFirst();
            map.put("title", cursorQuery.getString(0));
            map.put("name", cursorQuery.getString(1));
        }
        cursorQuery.close();
        return map;
    }

    /* renamed from: k */
    public String m25005k(int pageNo) {
        return this.f21238a.getString(C25727R.string.page_index, Integer.valueOf(pageNo));
    }

    /* renamed from: l */
    public String m25006l(int pt2) {
        String string = this.f21238a.getString(C25727R.string.unk_page);
        switch (pt2) {
            case 1:
                return this.f21238a.getString(C25727R.string.cov_page);
            case 2:
                return this.f21238a.getString(C25727R.string.bok_page);
            case 3:
                return this.f21238a.getString(C25727R.string.leg_page);
            case 4:
                return this.f21238a.getString(C25727R.string.fow_page);
            case 5:
                return this.f21238a.getString(C25727R.string.cat_page);
            case 6:
                return this.f21238a.getString(C25727R.string.txt_page);
            case 7:
                return this.f21238a.getString(C25727R.string.insert_page);
            case 8:
                return this.f21238a.getString(C25727R.string.att_page);
            case 9:
                return this.f21238a.getString(C25727R.string.bac_page);
            default:
                return string;
        }
    }

    /* renamed from: m */
    public Cursor m25007m(String ssid) {
        Cursor cursorQuery = null;
        try {
            String[] strArr = {"ssid", "title", "timer", "publisher"};
            SQLiteDatabase sQLiteDatabaseM134700c = C33159s.m134700c();
            String str = "ssid='" + ssid + "' AND title NOT NULL ORDER BY timer ASC";
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM134700c) ? sQLiteDatabaseM134700c.query(true, "commentTable", strArr, str, null, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM134700c, true, "commentTable", strArr, str, null, null, null, null, null);
            if (cursorQuery != null) {
                cursorQuery.moveToFirst();
            }
            return cursorQuery;
        } catch (Exception e11) {
            e11.printStackTrace();
            System.out.println(e11.getMessage());
            return cursorQuery;
        }
    }

    /* renamed from: n */
    public boolean m25008n(String ssid) {
        String[] strArr = {"ssid", "title", "pageType", "pageNo", "remark", "insertTime", "updateTime"};
        SQLiteDatabase sQLiteDatabaseM134700c = C33159s.m134700c();
        String str = "ssid='" + ssid + "' AND title IS NULL";
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM134700c) ? sQLiteDatabaseM134700c.query(true, "bookMark", strArr, str, null, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM134700c, true, "bookMark", strArr, str, null, null, null, null, null);
        boolean z11 = cursorQuery.getCount() > 0;
        cursorQuery.close();
        return z11;
    }

    /* renamed from: o */
    public long m25009o(String ssid, String title, int pageType, int pageNo, String remark, int fontSize, String fontFileName, String readRecord) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("ssid", ssid);
        if (title != null) {
            contentValues.put("title", title);
            contentValues.put("bmType", (Integer) 1);
        }
        contentValues.put("pageType", Integer.valueOf(pageType));
        contentValues.put("pageNo", Integer.valueOf(pageNo));
        contentValues.put("remark", remark);
        contentValues.put("insertTime", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("updateTime", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("fontNo", Integer.valueOf(fontSize));
        contentValues.put("fontType", fontFileName);
        contentValues.put("readRecord", readRecord);
        SQLiteDatabase sQLiteDatabaseM134700c = C33159s.m134700c();
        return !C0264s.m968a(sQLiteDatabaseM134700c) ? sQLiteDatabaseM134700c.insert("bookMark", null, contentValues) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM134700c, "bookMark", null, contentValues);
    }

    /* renamed from: p */
    public int m25010p(String title, String filename) throws SQLException {
        if (filename.equals("")) {
            return -1;
        }
        if (title.equals("")) {
            title = filename;
        }
        SQLiteDatabase sQLiteDatabaseM134700c = C33159s.m134700c();
        try {
            String str = "INSERT INTO bookFont (fontTitle, fontName, insertTime, updateTime) VALUES ('" + title + "', '" + filename + "', " + System.currentTimeMillis() + ", " + System.currentTimeMillis() + ");";
            if (C0264s.m968a(sQLiteDatabaseM134700c)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseM134700c, str);
                return 0;
            }
            sQLiteDatabaseM134700c.execSQL(str);
            return 0;
        } catch (Exception unused) {
            return -2;
        }
    }

    /* renamed from: q */
    public long m25011q(String ssid, String title, int pageType, int pageNo, String readRecord, String remark) {
        if (title.equals("")) {
            title = m25006l(pageType) + " " + m25005k(pageNo);
        }
        if (m24999e(ssid, title)) {
            return -2L;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("ssid", ssid);
        contentValues.put("title", title);
        contentValues.put("pageType", Integer.valueOf(pageType));
        contentValues.put("pageNo", Integer.valueOf(pageNo));
        contentValues.put("remark", remark);
        contentValues.put("bmType", (Integer) 1);
        contentValues.put("readRecord", readRecord);
        contentValues.put("insertTime", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("updateTime", Long.valueOf(System.currentTimeMillis()));
        SQLiteDatabase sQLiteDatabaseM134700c = C33159s.m134700c();
        return !C0264s.m968a(sQLiteDatabaseM134700c) ? sQLiteDatabaseM134700c.insert("bookMark", null, contentValues) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM134700c, "bookMark", null, contentValues);
    }

    /* renamed from: r */
    public boolean m25012r(String ssid, int pageType, int pageNo, int fontSize, String fontFileName, String readRecord) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("ssid", ssid);
        contentValues.put("pageType", Integer.valueOf(pageType));
        contentValues.put("pageNo", Integer.valueOf(pageNo));
        contentValues.put("remark", "");
        contentValues.put("updateTime", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("fontNo", Integer.valueOf(fontSize));
        contentValues.put("fontType", fontFileName);
        contentValues.put("readRecord", readRecord);
        return m25008n(ssid) ? m25013s(ssid, null, contentValues) : m25009o(ssid, null, pageType, pageNo, "", fontSize, fontFileName, readRecord) > 0;
    }

    /* renamed from: t */
    public boolean m25014t(String ssid, String oldTitle, String newTitle) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("title", newTitle);
        contentValues.put("updateTime", Long.valueOf(System.currentTimeMillis()));
        return m25013s(ssid, oldTitle, contentValues);
    }

    public C6827b(Context ctx) {
        this.f21238a = ctx;
    }

    /* renamed from: v */
    public static void m24994v(SQLiteDatabase db2) throws SQLException {
        if (!C0264s.m968a(db2)) {
            db2.execSQL("UPDATE bookMark SET fontNo=4");
        } else {
            NBSSQLiteInstrumentation.execSQL(db2, "UPDATE bookMark SET fontNo=4");
        }
    }

    /* renamed from: a */
    public boolean m24995a(String ssid) {
        int iDelete;
        SQLiteDatabase sQLiteDatabaseM134700c = C33159s.m134700c();
        String str = "ssid='" + ssid + "'";
        if (!C0264s.m968a(sQLiteDatabaseM134700c)) {
            iDelete = sQLiteDatabaseM134700c.delete("bookMark", str, null);
        } else {
            iDelete = NBSSQLiteInstrumentation.delete(sQLiteDatabaseM134700c, "bookMark", str, null);
        }
        if (iDelete > 0) {
            return true;
        }
        return false;
    }

    /* renamed from: b */
    public boolean m24996b(String ssid) {
        int iDelete;
        SQLiteDatabase sQLiteDatabaseM134700c = C33159s.m134700c();
        String str = "ssid='" + ssid + "' AND title<>''";
        if (!C0264s.m968a(sQLiteDatabaseM134700c)) {
            iDelete = sQLiteDatabaseM134700c.delete("bookMark", str, null);
        } else {
            iDelete = NBSSQLiteInstrumentation.delete(sQLiteDatabaseM134700c, "bookMark", str, null);
        }
        if (iDelete > 0) {
            return true;
        }
        return false;
    }

    /* renamed from: c */
    public boolean m24997c(String ssid, int pageType, int pageNo) {
        int iDelete;
        SQLiteDatabase sQLiteDatabaseM134700c = C33159s.m134700c();
        String str = "ssid='" + ssid + "' AND pageType=" + pageType + " AND pageNo=" + pageNo;
        if (!C0264s.m968a(sQLiteDatabaseM134700c)) {
            iDelete = sQLiteDatabaseM134700c.delete("bookMark", str, null);
        } else {
            iDelete = NBSSQLiteInstrumentation.delete(sQLiteDatabaseM134700c, "bookMark", str, null);
        }
        if (iDelete > 0) {
            return true;
        }
        return false;
    }

    /* renamed from: d */
    public boolean m24998d(String ssid, String title) {
        int iDelete;
        SQLiteDatabase sQLiteDatabaseM134700c = C33159s.m134700c();
        String str = "ssid='" + ssid + "' AND title='" + title + "'";
        if (!C0264s.m968a(sQLiteDatabaseM134700c)) {
            iDelete = sQLiteDatabaseM134700c.delete("bookMark", str, null);
        } else {
            iDelete = NBSSQLiteInstrumentation.delete(sQLiteDatabaseM134700c, "bookMark", str, null);
        }
        if (iDelete > 0) {
            return true;
        }
        return false;
    }

    /* renamed from: s */
    public boolean m25013s(String ssid, String title, ContentValues values) {
        int iUpdate;
        int iUpdate2;
        SQLiteDatabase sQLiteDatabaseM134700c = C33159s.m134700c();
        if (title != null) {
            String str = "ssid='" + ssid + "' AND title='" + title + "'";
            if (!C0264s.m968a(sQLiteDatabaseM134700c)) {
                iUpdate2 = sQLiteDatabaseM134700c.update("bookMark", values, str, null);
            } else {
                iUpdate2 = NBSSQLiteInstrumentation.update(sQLiteDatabaseM134700c, "bookMark", values, str, null);
            }
            if (iUpdate2 <= 0) {
                return false;
            }
            return true;
        }
        String str2 = "ssid='" + ssid + "' AND title IS NULL";
        if (!C0264s.m968a(sQLiteDatabaseM134700c)) {
            iUpdate = sQLiteDatabaseM134700c.update("bookMark", values, str2, null);
        } else {
            iUpdate = NBSSQLiteInstrumentation.update(sQLiteDatabaseM134700c, "bookMark", values, str2, null);
        }
        if (iUpdate <= 0) {
            return false;
        }
        return true;
    }
}
