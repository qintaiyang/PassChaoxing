package p1161zl;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.chaoxing.mobile.rss.RssSiteInfo;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p1161zl.C41948a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: zl.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41954g {

    /* renamed from: c */
    public static Map<String, C41954g> f152434c;

    /* renamed from: a */
    public C41949b f152435a;

    /* renamed from: b */
    public String f152436b;

    /* renamed from: b */
    public synchronized boolean m169915b(String id2) {
        SQLiteDatabase sQLiteDatabaseM169845i = this.f152435a.m169845i();
        boolean z11 = false;
        if (!sQLiteDatabaseM169845i.isOpen()) {
            return false;
        }
        try {
            if (NBSSQLiteInstrumentation.delete(sQLiteDatabaseM169845i, "\"site" + this.f152436b + "\"", "newsID = ?", new String[]{id2}) > 0) {
                z11 = true;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return z11;
    }

    /* renamed from: c */
    public synchronized boolean m169916c() {
        SQLiteDatabase sQLiteDatabaseM169845i = this.f152435a.m169845i();
        boolean z11 = false;
        if (!sQLiteDatabaseM169845i.isOpen()) {
            return false;
        }
        try {
            if (NBSSQLiteInstrumentation.delete(sQLiteDatabaseM169845i, "\"site" + this.f152436b + "\"", null, null) > 0) {
                z11 = true;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return z11;
    }

    /* renamed from: m */
    public synchronized boolean m169925m(RssSiteInfo siteInfo) {
        SQLiteDatabase sQLiteDatabaseM169845i = this.f152435a.m169845i();
        boolean z11 = false;
        if (!sQLiteDatabaseM169845i.isOpen()) {
            return false;
        }
        try {
            if (NBSSQLiteInstrumentation.insert(sQLiteDatabaseM169845i, "\"site" + this.f152436b + "\"", null, m169924l(siteInfo)) > 0) {
                z11 = true;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return z11;
    }

    /* renamed from: o */
    public synchronized boolean m169927o(RssSiteInfo siteInfo) {
        SQLiteDatabase sQLiteDatabaseM169845i = this.f152435a.m169845i();
        boolean z11 = false;
        if (!sQLiteDatabaseM169845i.isOpen()) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("newsID", siteInfo.getId());
        contentValues.put("title", siteInfo.getTitle());
        contentValues.put("cover", siteInfo.getCover());
        contentValues.put("pubData", siteInfo.getPubData());
        contentValues.put("article", siteInfo.getArticle());
        contentValues.put(C41948a.d.f152376p, siteInfo.getArticleLink());
        contentValues.put("abstract", siteInfo.getAbstracts());
        contentValues.put("insertTime", Long.valueOf(siteInfo.getInsertTime()));
        contentValues.put("source", siteInfo.getSource());
        contentValues.put("sourceUrl", siteInfo.getSourceUrl());
        contentValues.put("version", Integer.valueOf(siteInfo.getVersion()));
        try {
            if (NBSSQLiteInstrumentation.update(sQLiteDatabaseM169845i, "\"site" + this.f152436b + "\"", contentValues, "newsID = ?", new String[]{siteInfo.getId()}) > 0) {
                z11 = true;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return z11;
    }

    /* renamed from: p */
    public synchronized boolean m169928p(String id2, String username) {
        SQLiteDatabase sQLiteDatabaseM169845i = this.f152435a.m169845i();
        boolean z11 = false;
        if (!sQLiteDatabaseM169845i.isOpen()) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(C41948a.d.f152373m, m169914a(id2, username));
        try {
            if (NBSSQLiteInstrumentation.update(sQLiteDatabaseM169845i, "\"site" + this.f152436b + "\"", contentValues, "newsID = ?", new String[]{id2}) > 0) {
                z11 = true;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return z11;
    }

    /* renamed from: g */
    public static synchronized C41954g m169913g(Context context, String siteId) {
        C41954g c41954g;
        try {
            if (f152434c == null) {
                f152434c = new HashMap();
            }
            c41954g = f152434c.get(siteId);
            if (c41954g == null) {
                c41954g = new C41954g(context.getApplicationContext(), siteId);
                f152434c.put(siteId, c41954g);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return c41954g;
    }

    /* renamed from: a */
    public final String m169914a(String id2, String username) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\"");
        RssSiteInfo rssSiteInfoM169921i = m169921i(id2);
        String alreadyReadedUsers = rssSiteInfoM169921i != null ? rssSiteInfoM169921i.getAlreadyReadedUsers() : null;
        if (alreadyReadedUsers != null && !alreadyReadedUsers.equals("")) {
            sb2.append(alreadyReadedUsers.substring(1, alreadyReadedUsers.length() - 1));
            sb2.append(", ");
        }
        sb2.append(username);
        sb2.append("\"");
        return sb2.toString();
    }

    /* renamed from: d */
    public boolean m169917d(String id2) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM169844h = this.f152435a.m169844h();
        if (!sQLiteDatabaseM169844h.isOpen()) {
            return false;
        }
        try {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM169844h, "\"site" + this.f152436b + "\"", null, "newsID = ?", new String[]{String.valueOf(id2)}, null, null, null);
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

    /* renamed from: e */
    public List<RssSiteInfo> m169918e() {
        SQLiteDatabase sQLiteDatabaseM169844h = this.f152435a.m169844h();
        Cursor cursorQuery = null;
        if (!sQLiteDatabaseM169844h.isOpen()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM169844h, "\"site" + this.f152436b + "\"", null, null, null, null, null, "pubData desc");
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
            arrayList.add(m169923k(cursorQuery));
        }
        cursorQuery.close();
        return arrayList;
    }

    /* renamed from: f */
    public int m169919f() {
        SQLiteDatabase sQLiteDatabaseM169844h = this.f152435a.m169844h();
        if (!sQLiteDatabaseM169844h.isOpen()) {
            return 0;
        }
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM169844h, "select count(*) from \"site" + this.f152436b + "\"", null);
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

    /* renamed from: h */
    public List<RssSiteInfo> m169920h(int pageNo, int limit) {
        SQLiteDatabase sQLiteDatabaseM169844h = this.f152435a.m169844h();
        Cursor cursorRawQuery = null;
        if (!sQLiteDatabaseM169844h.isOpen()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM169844h, "select * from \"site" + this.f152436b + "\" order by pubData desc, rowid" + (" limit " + limit + " offset " + (pageNo * limit)), null);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (cursorRawQuery == null) {
            return arrayList;
        }
        if (cursorRawQuery.getCount() == 0) {
            cursorRawQuery.close();
            return arrayList;
        }
        while (cursorRawQuery.moveToNext()) {
            arrayList.add(m169923k(cursorRawQuery));
        }
        cursorRawQuery.close();
        return arrayList;
    }

    /* renamed from: i */
    public RssSiteInfo m169921i(String id2) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM169844h = this.f152435a.m169844h();
        if (!sQLiteDatabaseM169844h.isOpen()) {
            return null;
        }
        try {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM169844h, "\"site" + this.f152436b + "\"", null, "newsID = ?", new String[]{String.valueOf(id2)}, null, null, null);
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
        RssSiteInfo rssSiteInfoM169923k = cursorQuery.moveToFirst() ? m169923k(cursorQuery) : null;
        cursorQuery.close();
        return rssSiteInfoM169923k;
    }

    /* renamed from: j */
    public List<RssSiteInfo> m169922j(int limit) {
        SQLiteDatabase sQLiteDatabaseM169844h = this.f152435a.m169844h();
        Cursor cursorRawQuery = null;
        if (!sQLiteDatabaseM169844h.isOpen()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM169844h, "select * from \"site" + this.f152436b + "\" order by pubData desc, rowid" + (" limit " + limit + " offset 0"), null);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (cursorRawQuery == null) {
            return arrayList;
        }
        if (cursorRawQuery.getCount() == 0) {
            cursorRawQuery.close();
            return arrayList;
        }
        while (cursorRawQuery.moveToNext()) {
            arrayList.add(m169923k(cursorRawQuery));
        }
        cursorRawQuery.close();
        return arrayList;
    }

    /* renamed from: k */
    public final RssSiteInfo m169923k(Cursor cursor) {
        RssSiteInfo rssSiteInfo = new RssSiteInfo();
        rssSiteInfo.setId(cursor.getString(cursor.getColumnIndex("newsID")));
        rssSiteInfo.setTitle(cursor.getString(cursor.getColumnIndex("title")));
        rssSiteInfo.setCover(cursor.getString(cursor.getColumnIndex("cover")));
        rssSiteInfo.setPubData(cursor.getString(cursor.getColumnIndex("pubData")));
        rssSiteInfo.setArticle(cursor.getString(cursor.getColumnIndex("article")));
        rssSiteInfo.setArticleLink(cursor.getString(cursor.getColumnIndex(C41948a.d.f152376p)));
        rssSiteInfo.setAbstracts(cursor.getString(cursor.getColumnIndex("abstract")));
        rssSiteInfo.setResourceType(cursor.getInt(cursor.getColumnIndex("resourceType")));
        rssSiteInfo.setInsertTime(cursor.getInt(cursor.getColumnIndex("insertTime")));
        rssSiteInfo.setAlreadyReadedUsers(cursor.getString(cursor.getColumnIndex(C41948a.d.f152373m)));
        rssSiteInfo.setSource(cursor.getString(cursor.getColumnIndex("source")));
        rssSiteInfo.setSourceUrl(cursor.getString(cursor.getColumnIndex("sourceUrl")));
        rssSiteInfo.setVersion(cursor.getInt(cursor.getColumnIndex("version")));
        rssSiteInfo.setReversion(cursor.getString(cursor.getColumnIndex(C41948a.d.f152380t)));
        return rssSiteInfo;
    }

    /* renamed from: l */
    public final ContentValues m169924l(RssSiteInfo siteInfo) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("newsID", siteInfo.getId());
        contentValues.put("title", siteInfo.getTitle());
        contentValues.put("cover", siteInfo.getCover());
        contentValues.put("pubData", siteInfo.getPubData());
        contentValues.put("article", siteInfo.getArticle());
        contentValues.put(C41948a.d.f152376p, siteInfo.getArticleLink());
        contentValues.put("resourceType", Integer.valueOf(siteInfo.getResourceType()));
        contentValues.put(C41948a.d.f152373m, siteInfo.getAlreadyReadedUsers());
        contentValues.put("abstract", siteInfo.getAbstracts());
        contentValues.put("insertTime", Long.valueOf(siteInfo.getInsertTime()));
        contentValues.put("source", siteInfo.getSource());
        contentValues.put("sourceUrl", siteInfo.getSourceUrl());
        contentValues.put("version", Integer.valueOf(siteInfo.getVersion()));
        contentValues.put(C41948a.d.f152380t, siteInfo.getReversion());
        return contentValues;
    }

    /* renamed from: n */
    public boolean m169926n(RssSiteInfo siteInfo) {
        if (siteInfo == null || siteInfo.getId() == null) {
            return false;
        }
        return m169917d(siteInfo.getId()) ? m169927o(siteInfo) : m169925m(siteInfo);
    }

    public C41954g(Context context, String siteId) throws SQLException {
        C41949b c41949bM169838g = C41949b.m169838g(context);
        this.f152435a = c41949bM169838g;
        this.f152436b = siteId;
        this.f152435a.m169842e(c41949bM169838g.m169845i(), siteId);
    }
}
