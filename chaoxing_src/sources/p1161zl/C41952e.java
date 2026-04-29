package p1161zl;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.chaoxing.core.dao.C6761a;
import com.fanzhou.document.RssFavoriteInfo;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p1161zl.C41948a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: zl.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41952e {

    /* renamed from: c */
    public static Map<String, C41952e> f152429c;

    /* renamed from: a */
    public C41949b f152430a;

    /* renamed from: b */
    public String f152431b;

    /* renamed from: a */
    public synchronized boolean m169892a(String id2) {
        SQLiteDatabase sQLiteDatabaseM169845i = this.f152430a.m169845i();
        boolean z11 = false;
        if (!sQLiteDatabaseM169845i.isOpen()) {
            return false;
        }
        try {
            if (NBSSQLiteInstrumentation.delete(sQLiteDatabaseM169845i, "\"favorite" + this.f152431b + "\"", "newsID = ?", new String[]{id2}) > 0) {
                z11 = true;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return z11;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003a  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean m169893b(String id2, String username) {
        SQLiteDatabase sQLiteDatabaseM169845i = this.f152430a.m169845i();
        boolean z11 = false;
        if (!sQLiteDatabaseM169845i.isOpen()) {
            return false;
        }
        if (username == null) {
            try {
                if (NBSSQLiteInstrumentation.delete(sQLiteDatabaseM169845i, "\"favorite" + this.f152431b + "\"", "newsID = ?", new String[]{id2}) > 0) {
                    z11 = true;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        } else {
            RssFavoriteInfo rssFavoriteInfoM169898g = m169898g(id2);
            if (rssFavoriteInfoM169898g == null) {
                return false;
            }
            if (rssFavoriteInfoM169898g.isOneOwner(username)) {
                rssFavoriteInfoM169898g.deleteOneOwner(username);
            }
            if (rssFavoriteInfoM169898g.getOwner() == null || rssFavoriteInfoM169898g.getOwner().equals("")) {
                try {
                    if (NBSSQLiteInstrumentation.delete(sQLiteDatabaseM169845i, "\"favorite" + this.f152431b + "\"", "newsID = ?", new String[]{id2}) > 0) {
                    }
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
            } else {
                try {
                    if (NBSSQLiteInstrumentation.update(sQLiteDatabaseM169845i, "\"favorite" + this.f152431b + "\"", m169900j(rssFavoriteInfoM169898g), "newsID = ?", new String[]{rssFavoriteInfoM169898g.getNewsId()}) > 0) {
                    }
                } catch (Exception e13) {
                    e13.printStackTrace();
                }
            }
        }
        return z11;
    }

    /* renamed from: c */
    public synchronized boolean m169894c() {
        SQLiteDatabase sQLiteDatabaseM169845i = this.f152430a.m169845i();
        boolean z11 = false;
        if (!sQLiteDatabaseM169845i.isOpen()) {
            return false;
        }
        try {
            if (NBSSQLiteInstrumentation.delete(sQLiteDatabaseM169845i, "\"favorite" + this.f152431b + "\"", null, null) > 0) {
                z11 = true;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return z11;
    }

    /* renamed from: k */
    public synchronized boolean m169901k(RssFavoriteInfo favoriteInfo) {
        SQLiteDatabase sQLiteDatabaseM169845i = this.f152430a.m169845i();
        boolean z11 = false;
        if (!sQLiteDatabaseM169845i.isOpen()) {
            return false;
        }
        try {
            if (NBSSQLiteInstrumentation.insert(sQLiteDatabaseM169845i, "\"favorite" + this.f152431b + "\"", null, m169900j(favoriteInfo)) > 0) {
                z11 = true;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return z11;
    }

    /* renamed from: l */
    public synchronized boolean m169902l(RssFavoriteInfo siteInfo) {
        if (siteInfo != null) {
            if (siteInfo.getNewsId() != null) {
                RssFavoriteInfo rssFavoriteInfoM169898g = m169898g(siteInfo.getNewsId());
                if (rssFavoriteInfoM169898g != null) {
                    return m169904n(rssFavoriteInfoM169898g, siteInfo);
                }
                return m169901k(siteInfo);
            }
        }
        return false;
    }

    /* renamed from: n */
    public synchronized boolean m169904n(RssFavoriteInfo oldInfo, RssFavoriteInfo favoriteInfo) {
        SQLiteDatabase sQLiteDatabaseM169845i = this.f152430a.m169845i();
        boolean z11 = false;
        if (!sQLiteDatabaseM169845i.isOpen()) {
            return false;
        }
        try {
            if (NBSSQLiteInstrumentation.update(sQLiteDatabaseM169845i, "\"favorite" + this.f152431b + "\"", m169900j(favoriteInfo), "newsID = ?", new String[]{favoriteInfo.getNewsId()}) > 0) {
                z11 = true;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return z11;
    }

    /* renamed from: h */
    public static synchronized C41952e m169891h(Context context, String owner) {
        C41952e c41952e;
        if (f152429c == null) {
            f152429c = new HashMap();
        }
        try {
            owner = URLEncoder.encode(owner, "utf-8");
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
        }
        c41952e = f152429c.get(owner);
        if (c41952e == null) {
            c41952e = new C41952e(context.getApplicationContext(), owner);
            f152429c.put(owner, c41952e);
        }
        return c41952e;
    }

    /* renamed from: d */
    public boolean m169895d(String id2) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM169844h = this.f152430a.m169844h();
        if (!sQLiteDatabaseM169844h.isOpen()) {
            return false;
        }
        try {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM169844h, "\"favorite" + this.f152431b + "\"", null, "newsID = ?", new String[]{String.valueOf(id2)}, null, null, null);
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
    public List<RssFavoriteInfo> m169896e() {
        SQLiteDatabase sQLiteDatabaseM169844h = this.f152430a.m169844h();
        Cursor cursorQuery = null;
        if (!sQLiteDatabaseM169844h.isOpen()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM169844h, "\"favorite" + this.f152431b + "\" order by RowId desc", null, null, null, null, null, null);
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
            arrayList.add(m169903m(cursorQuery));
        }
        cursorQuery.close();
        return arrayList;
    }

    /* renamed from: f */
    public int m169897f() {
        SQLiteDatabase sQLiteDatabaseM169844h = this.f152430a.m169844h();
        if (!sQLiteDatabaseM169844h.isOpen()) {
            return 0;
        }
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM169844h, "select count(*) from \"favorite" + this.f152431b + "\"", null);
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

    /* renamed from: g */
    public RssFavoriteInfo m169898g(String id2) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM169844h = this.f152430a.m169844h();
        if (!sQLiteDatabaseM169844h.isOpen()) {
            return null;
        }
        try {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM169844h, "\"favorite" + this.f152431b + "\"", null, "newsID = ?", new String[]{String.valueOf(id2)}, null, null, null);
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
        RssFavoriteInfo rssFavoriteInfoM169903m = cursorQuery.moveToFirst() ? m169903m(cursorQuery) : null;
        cursorQuery.close();
        return rssFavoriteInfoM169903m;
    }

    /* renamed from: i */
    public List<RssFavoriteInfo> m169899i(int pageNo, int limit) {
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase sQLiteDatabaseM169844h = this.f152430a.m169844h();
        if (sQLiteDatabaseM169844h.isOpen()) {
            String str = "select * from \"favorite" + this.f152431b + "\" order by RowId desc" + (" limit " + limit + " offset " + (pageNo * limit));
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
                    arrayList.add(m169903m(cursorRawQuery));
                }
                cursorRawQuery.close();
                return arrayList;
            }
        }
        return arrayList;
    }

    /* renamed from: j */
    public final ContentValues m169900j(RssFavoriteInfo favoriteInfo) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("cataID", favoriteInfo.getCataId());
        contentValues.put("newsID", favoriteInfo.getNewsId());
        contentValues.put("title", favoriteInfo.getTitle());
        contentValues.put("cover", favoriteInfo.getCover());
        contentValues.put("pubData", favoriteInfo.getPubData());
        contentValues.put("article", favoriteInfo.getArticle());
        contentValues.put("abstract", favoriteInfo.getAbstracts());
        contentValues.put("insertTime", Long.valueOf(favoriteInfo.getInsertTime()));
        contentValues.put("resourceType", Integer.valueOf(favoriteInfo.getResourceType()));
        contentValues.put("owner", this.f152431b);
        contentValues.put("author", favoriteInfo.getAuthor());
        contentValues.put("isbn", favoriteInfo.getIsbn());
        contentValues.put(C41948a.a.f152335q, favoriteInfo.getDetailUrl());
        contentValues.put("source", favoriteInfo.getSource());
        contentValues.put("sourceUrl", favoriteInfo.getSourceUrl());
        contentValues.put("siteId", favoriteInfo.getChnlUuid());
        contentValues.put("version", Integer.valueOf(favoriteInfo.getVersion()));
        return contentValues;
    }

    /* renamed from: m */
    public final RssFavoriteInfo m169903m(Cursor cursor) {
        RssFavoriteInfo rssFavoriteInfo = new RssFavoriteInfo();
        rssFavoriteInfo.setCataId(cursor.getString(cursor.getColumnIndex("cataID")));
        rssFavoriteInfo.setNewsId(cursor.getString(cursor.getColumnIndex("newsID")));
        rssFavoriteInfo.setTitle(cursor.getString(cursor.getColumnIndex("title")));
        rssFavoriteInfo.setCover(cursor.getString(cursor.getColumnIndex("cover")));
        rssFavoriteInfo.setPubData(cursor.getString(cursor.getColumnIndex("pubData")));
        rssFavoriteInfo.setArticle(cursor.getString(cursor.getColumnIndex("article")));
        rssFavoriteInfo.setAbstracts(cursor.getString(cursor.getColumnIndex("abstract")));
        rssFavoriteInfo.setInsertTime(cursor.getInt(cursor.getColumnIndex("insertTime")));
        rssFavoriteInfo.setResourceType(cursor.getInt(cursor.getColumnIndex("resourceType")));
        rssFavoriteInfo.setAuthor(cursor.getString(cursor.getColumnIndex("author")));
        rssFavoriteInfo.setIsbn(cursor.getString(cursor.getColumnIndex("isbn")));
        rssFavoriteInfo.setDetailUrl(cursor.getString(cursor.getColumnIndex(C41948a.a.f152335q)));
        rssFavoriteInfo.setSource(cursor.getString(cursor.getColumnIndex("source")));
        rssFavoriteInfo.setSourceUrl(cursor.getString(cursor.getColumnIndex("sourceUrl")));
        rssFavoriteInfo.setChnlUuid(cursor.getString(cursor.getColumnIndex("siteId")));
        rssFavoriteInfo.setVersion(cursor.getInt(cursor.getColumnIndex("version")));
        return rssFavoriteInfo;
    }

    public C41952e(Context context, String encodeStr) {
        C41949b c41949bM169838g = C41949b.m169838g(context);
        this.f152430a = c41949bM169838g;
        this.f152431b = encodeStr;
        SQLiteDatabase sQLiteDatabaseM169845i = c41949bM169838g.m169845i();
        try {
            C6761a.m24577f(sQLiteDatabaseM169845i, new C41948a.a(), C41948a.a.f152322d + encodeStr);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
