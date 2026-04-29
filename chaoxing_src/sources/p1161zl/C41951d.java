package p1161zl;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.chaoxing.mobile.rss.RssCollectionsInfo;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.ArrayList;
import java.util.List;
import p1161zl.C41948a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: zl.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41951d {

    /* renamed from: b */
    public static C41951d f152427b;

    /* renamed from: a */
    public C41949b f152428a;

    /* renamed from: b */
    public synchronized boolean m169867b() {
        SQLiteDatabase sQLiteDatabaseM169845i = this.f152428a.m169845i();
        if (!sQLiteDatabaseM169845i.isOpen()) {
            return false;
        }
        NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM169845i, "delete from subscription where siteOrder < 0", null);
        return false;
    }

    /* renamed from: c */
    public synchronized boolean m169868c(String id2, String schoolId, String owner) {
        String str;
        try {
            SQLiteDatabase sQLiteDatabaseM169845i = this.f152428a.m169845i();
            boolean z11 = false;
            if (!sQLiteDatabaseM169845i.isOpen()) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            if (owner == null) {
                str = "owner is null";
            } else {
                arrayList.add(owner);
                str = "owner = ? ";
            }
            String str2 = "siteId = ? and unitId = ? and " + str;
            arrayList.add(0, id2);
            arrayList.add(1, schoolId);
            try {
                if (NBSSQLiteInstrumentation.delete(sQLiteDatabaseM169845i, "subscription", str2, (String[]) arrayList.toArray(new String[arrayList.size()])) > 0) {
                    z11 = true;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            return z11;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: d */
    public synchronized boolean m169869d() {
        SQLiteDatabase sQLiteDatabaseM169845i = this.f152428a.m169845i();
        boolean z11 = false;
        if (!sQLiteDatabaseM169845i.isOpen()) {
            return false;
        }
        try {
            if (NBSSQLiteInstrumentation.delete(sQLiteDatabaseM169845i, "subscription", null, null) > 0) {
                z11 = true;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return z11;
    }

    /* renamed from: e */
    public synchronized boolean m169870e(String id2, String schoolId, String owner) {
        String[] strArr;
        String str;
        Cursor cursorQuery;
        try {
            SQLiteDatabase sQLiteDatabaseM169844h = this.f152428a.m169844h();
            if (!sQLiteDatabaseM169844h.isOpen()) {
                return false;
            }
            if (owner == null) {
                strArr = new String[]{id2, schoolId};
                str = "siteId = ? AND unitId = ? AND (owner IS NULL)";
            } else {
                strArr = new String[]{id2, schoolId, owner};
                str = "siteId = ? AND unitId = ? AND (owner = ? OR owner IS NULL)";
            }
            try {
                cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM169844h, "subscription", null, str, strArr, null, null, null);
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
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: h */
    public List<RssCollectionsInfo> m169873h(int[] resourceTypes, String schoolId, String owner) {
        return m169874i(resourceTypes, schoolId, owner, false);
    }

    /* renamed from: r */
    public synchronized boolean m169882r(RssCollectionsInfo collection) {
        try {
            SQLiteDatabase sQLiteDatabaseM169845i = this.f152428a.m169845i();
            boolean z11 = false;
            if (!sQLiteDatabaseM169845i.isOpen()) {
                return false;
            }
            ContentValues contentValuesM169876k = m169876k(collection);
            int order = collection.getOrder();
            if (order == 0) {
                order = Math.max(m169880p(collection.getUnitId(), collection.getOwner()), 0) + 1;
            }
            contentValuesM169876k.put("siteOrder", Integer.valueOf(order));
            try {
                if (NBSSQLiteInstrumentation.insert(sQLiteDatabaseM169845i, "subscription", null, contentValuesM169876k) > 0) {
                    z11 = true;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            return z11;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: t */
    public synchronized boolean m169884t(String schoolId, String owner, String siteId) {
        SQLiteDatabase sQLiteDatabaseM169845i = this.f152428a.m169845i();
        if (!sQLiteDatabaseM169845i.isOpen()) {
            return false;
        }
        NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseM169845i, "update subscription set readOffline=? where unitId=? and owner=? and siteId=?", new String[]{"0", schoolId, owner, siteId});
        return true;
    }

    /* renamed from: u */
    public synchronized boolean m169885u(RssCollectionsInfo collection) {
        String str;
        try {
            SQLiteDatabase sQLiteDatabaseM169845i = this.f152428a.m169845i();
            boolean z11 = false;
            if (!sQLiteDatabaseM169845i.isOpen()) {
                return false;
            }
            ContentValues contentValuesM169876k = m169876k(collection);
            String owner = collection.getOwner();
            ArrayList arrayList = new ArrayList();
            if (owner == null) {
                str = "owner is null";
            } else {
                arrayList.add(owner);
                str = "owner = ? ";
            }
            String str2 = "siteId=? and unitId=? and " + str;
            arrayList.add(0, collection.getSiteId());
            arrayList.add(1, collection.getUnitId());
            try {
                if (NBSSQLiteInstrumentation.update(sQLiteDatabaseM169845i, "subscription", contentValuesM169876k, str2, (String[]) arrayList.toArray(new String[arrayList.size()])) > 0) {
                    z11 = true;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            return z11;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: v */
    public synchronized boolean m169886v(RssCollectionsInfo oldInfo, RssCollectionsInfo collection) {
        String str;
        try {
            SQLiteDatabase sQLiteDatabaseM169845i = this.f152428a.m169845i();
            boolean z11 = false;
            if (!sQLiteDatabaseM169845i.isOpen()) {
                return false;
            }
            ContentValues contentValuesM169876k = m169876k(collection);
            String owner = collection.getOwner();
            ArrayList arrayList = new ArrayList();
            if (owner == null) {
                str = "owner is null";
            } else {
                arrayList.add(owner);
                str = "owner = ? ";
            }
            String str2 = "siteId=? and unitId=? and " + str;
            arrayList.add(0, oldInfo.getSiteId());
            arrayList.add(1, oldInfo.getUnitId());
            try {
                if (NBSSQLiteInstrumentation.update(sQLiteDatabaseM169845i, "subscription", contentValuesM169876k, str2, (String[]) arrayList.toArray(new String[arrayList.size()])) > 0) {
                    z11 = true;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            return z11;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: w */
    public synchronized boolean m169887w(int episode, String siteId) {
        SQLiteDatabase sQLiteDatabaseM169845i = this.f152428a.m169845i();
        if (!sQLiteDatabaseM169845i.isOpen()) {
            return false;
        }
        try {
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseM169845i, "update subscription set audioepisode=? where siteId=?", new String[]{episode + "", siteId});
            return true;
        } catch (SQLException unused) {
            return false;
        }
    }

    /* renamed from: x */
    public synchronized boolean m169888x(RssCollectionsInfo info) {
        String str;
        try {
            SQLiteDatabase sQLiteDatabaseM169845i = this.f152428a.m169845i();
            boolean z11 = false;
            if (!sQLiteDatabaseM169845i.isOpen()) {
                return false;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("cover", info.getCover());
            ArrayList arrayList = new ArrayList();
            if (C26117w.m106865q(info.getOwner())) {
                str = "owner is null";
            } else {
                str = "owner = ? ";
                arrayList.add(info.getOwner());
            }
            String str2 = "siteId=? and unitId=? and " + str;
            arrayList.add(0, info.getSiteId());
            arrayList.add(1, info.getUnitId());
            try {
                if (NBSSQLiteInstrumentation.update(sQLiteDatabaseM169845i, "subscription", contentValues, str2, (String[]) arrayList.toArray(new String[arrayList.size()])) > 0) {
                    z11 = true;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            return z11;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: y */
    public synchronized boolean m169889y(List<String> list, String str, String str2) {
        RssCollectionsInfo rssCollectionsInfoM169881q;
        try {
            SQLiteDatabase sQLiteDatabaseM169845i = this.f152428a.m169845i();
            boolean z11 = false;
            int i11 = 0;
            if (!sQLiteDatabaseM169845i.isOpen()) {
                return false;
            }
            if (list != null && str2 != null && !str2.equals("")) {
                sQLiteDatabaseM169845i.beginTransaction();
                try {
                    try {
                        boolean zM169886v = false;
                        for (String str3 : list) {
                            try {
                                if (str3 != null && (rssCollectionsInfoM169881q = m169881q(str3, str, str2)) != null) {
                                    i11++;
                                    rssCollectionsInfoM169881q.setOrder(i11);
                                    zM169886v = m169886v(rssCollectionsInfoM169881q, rssCollectionsInfoM169881q);
                                    if (!zM169886v) {
                                        break;
                                    }
                                }
                            } catch (Exception unused) {
                                z11 = zM169886v;
                            }
                        }
                        z11 = zM169886v;
                        if (z11) {
                            sQLiteDatabaseM169845i.setTransactionSuccessful();
                        }
                    } catch (Throwable th2) {
                        sQLiteDatabaseM169845i.endTransaction();
                        throw th2;
                    }
                } catch (Exception unused2) {
                }
                sQLiteDatabaseM169845i.endTransaction();
                return z11;
            }
            return false;
        } finally {
        }
    }

    /* renamed from: z */
    public synchronized boolean m169890z(String schoolId, String owner, String siteId) {
        SQLiteDatabase sQLiteDatabaseM169845i = this.f152428a.m169845i();
        if (!sQLiteDatabaseM169845i.isOpen()) {
            return false;
        }
        NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseM169845i, "update subscription set readOffline=?,lastUpdate=? where unitId=? and owner=? and siteId=?", new String[]{"1", System.currentTimeMillis() + "", schoolId, owner, siteId});
        return true;
    }

    /* renamed from: o */
    public static synchronized C41951d m169865o(Context context) {
        try {
            if (f152427b == null) {
                f152427b = new C41951d(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f152427b;
    }

    /* renamed from: f */
    public List<RssCollectionsInfo> m169871f() {
        SQLiteDatabase sQLiteDatabaseM169844h = this.f152428a.m169844h();
        Cursor cursorQuery = null;
        if (!sQLiteDatabaseM169844h.isOpen()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM169844h, "subscription", null, null, null, null, null, null);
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
            arrayList.add(m169875j(cursorQuery));
        }
        cursorQuery.close();
        return arrayList;
    }

    /* renamed from: g */
    public List<RssCollectionsInfo> m169872g(String schoolId, String owner) {
        String str;
        String[] strArr;
        SQLiteDatabase sQLiteDatabaseM169844h = this.f152428a.m169844h();
        Cursor cursorQuery = null;
        if (!sQLiteDatabaseM169844h.isOpen()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (owner == null) {
            String[] strArr2 = {schoolId};
            str = "unitId = ? and (owner is null)";
            strArr = strArr2;
        } else {
            String[] strArr3 = {schoolId, owner};
            str = "unitId = ? and (owner = ? or owner is null)";
            strArr = strArr3;
        }
        try {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM169844h, "subscription", null, str, strArr, null, null, "siteOrder");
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
            arrayList.add(m169875j(cursorQuery));
        }
        cursorQuery.close();
        return arrayList;
    }

    /* renamed from: i */
    public List<RssCollectionsInfo> m169874i(int[] resourceTypes, String schoolId, String owner, boolean isDesc) {
        SQLiteDatabase sQLiteDatabase;
        ArrayList arrayList;
        String str;
        Cursor cursorQuery;
        int[] iArr = resourceTypes;
        SQLiteDatabase sQLiteDatabaseM169844h = this.f152428a.m169844h();
        if (!sQLiteDatabaseM169844h.isOpen()) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        String str2 = "resourceType = ? ";
        if (owner == null) {
            StringBuilder sb2 = new StringBuilder();
            sQLiteDatabase = sQLiteDatabaseM169844h;
            sb2.append(iArr[0]);
            sb2.append("");
            arrayList3.add(sb2.toString());
            int i11 = 1;
            while (i11 < iArr.length) {
                str2 = str2 + "or resourceType = ? ";
                StringBuilder sb3 = new StringBuilder();
                int i12 = i11;
                sb3.append(iArr[i12]);
                sb3.append("");
                arrayList3.add(sb3.toString());
                i11 = i12 + 1;
            }
            str = "(" + str2 + ") AND unitId = ? AND (owner IS NULL)";
            arrayList3.add(schoolId);
            arrayList = arrayList2;
        } else {
            sQLiteDatabase = sQLiteDatabaseM169844h;
            arrayList3.add(iArr[0] + "");
            arrayList = arrayList2;
            String str3 = "resourceType = ? ";
            int i13 = 1;
            while (i13 < iArr.length) {
                str3 = str3 + "or resourceType = ? ";
                arrayList3.add(resourceTypes[i13] + "");
                i13++;
                iArr = resourceTypes;
            }
            str = "(" + str3 + ") AND unitId = ? AND (owner = ? OR owner IS NULL)";
            arrayList3.add(schoolId);
            arrayList3.add(owner);
        }
        String str4 = str;
        try {
            String[] strArr = (String[]) arrayList3.toArray(new String[arrayList3.size()]);
            StringBuilder sb4 = new StringBuilder();
            sb4.append("siteOrder");
            sb4.append(isDesc ? " desc" : "");
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabase, "subscription", null, str4, strArr, null, null, sb4.toString());
        } catch (Exception e11) {
            e11.printStackTrace();
            cursorQuery = null;
        }
        if (cursorQuery == null) {
            return arrayList;
        }
        if (cursorQuery.getCount() == 0) {
            cursorQuery.close();
            return arrayList;
        }
        while (cursorQuery.moveToNext()) {
            arrayList.add(m169875j(cursorQuery));
        }
        ArrayList arrayList4 = arrayList;
        cursorQuery.close();
        return arrayList4;
    }

    /* renamed from: j */
    public RssCollectionsInfo m169875j(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        RssCollectionsInfo rssCollectionsInfo = new RssCollectionsInfo();
        rssCollectionsInfo.setSiteId(cursor.getString(cursor.getColumnIndex("siteId")));
        rssCollectionsInfo.setSiteName(cursor.getString(cursor.getColumnIndex(C41948a.e.f152385f)));
        rssCollectionsInfo.setCateId(cursor.getString(cursor.getColumnIndex("cateId")));
        rssCollectionsInfo.setCateName(cursor.getString(cursor.getColumnIndex(C41948a.e.f152387h)));
        rssCollectionsInfo.setLogoUrl(cursor.getString(cursor.getColumnIndex("logoUrl")));
        rssCollectionsInfo.setCover(cursor.getString(cursor.getColumnIndex("cover")));
        rssCollectionsInfo.setOwner(cursor.getString(cursor.getColumnIndex("owner")));
        rssCollectionsInfo.setUnitId(cursor.getString(cursor.getColumnIndex("unitId")));
        rssCollectionsInfo.setOrder(cursor.getInt(cursor.getColumnIndex("siteOrder")));
        rssCollectionsInfo.setLastUpdate(cursor.getLong(cursor.getColumnIndex(C41948a.e.f152397r)));
        rssCollectionsInfo.setResourceType(cursor.getInt(cursor.getColumnIndex("resourceType")));
        rssCollectionsInfo.setReadOffline(cursor.getInt(cursor.getColumnIndex(C41948a.e.f152394o)));
        rssCollectionsInfo.setAudioEpisode(cursor.getInt(cursor.getColumnIndex(C41948a.e.f152395p)));
        rssCollectionsInfo.setLastUpdate(cursor.getLong(cursor.getColumnIndex(C41948a.e.f152397r)));
        return rssCollectionsInfo;
    }

    /* renamed from: k */
    public final ContentValues m169876k(RssCollectionsInfo collection) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("siteId", collection.getSiteId());
        contentValues.put(C41948a.e.f152385f, collection.getSiteName());
        contentValues.put("cateId", collection.getCateId());
        contentValues.put(C41948a.e.f152387h, collection.getCateName());
        contentValues.put("logoUrl", collection.getLogoUrl());
        contentValues.put("cover", collection.getCover());
        contentValues.put("owner", collection.getOwner());
        contentValues.put("unitId", collection.getUnitId());
        contentValues.put("siteOrder", Integer.valueOf(collection.getOrder()));
        contentValues.put(C41948a.e.f152397r, Long.valueOf(collection.getLastUpdate()));
        contentValues.put("abstract", collection.getAbstracts());
        contentValues.put(C41948a.e.f152394o, Integer.valueOf(collection.getReadOffline()));
        contentValues.put("resourceType", Integer.valueOf(collection.getResourceType()));
        contentValues.put(C41948a.e.f152395p, Integer.valueOf(collection.getAudioEpisode()));
        contentValues.put(C41948a.e.f152397r, Long.valueOf(System.currentTimeMillis()));
        return contentValues;
    }

    /* renamed from: l */
    public int m169877l(String schoolId, String owner) {
        String str;
        Cursor cursorRawQuery;
        SQLiteDatabase sQLiteDatabaseM169844h = this.f152428a.m169844h();
        if (sQLiteDatabaseM169844h.isOpen()) {
            ArrayList arrayList = new ArrayList();
            if (owner == null) {
                str = "owner IS NULL";
            } else {
                arrayList.add(owner);
                str = "owner = ? OR owner IS NULL";
            }
            String str2 = "SELECT count(*)  FROM subscription WHERE unitId = ? AND (" + str + ")";
            arrayList.add(0, schoolId);
            try {
                cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM169844h, str2, (String[]) arrayList.toArray(new String[arrayList.size()]));
            } catch (Exception e11) {
                e11.printStackTrace();
                cursorRawQuery = null;
            }
            if (cursorRawQuery != null) {
                int i11 = cursorRawQuery.moveToFirst() ? cursorRawQuery.getInt(0) : 0;
                cursorRawQuery.close();
                return i11;
            }
        }
        return 0;
    }

    /* renamed from: m */
    public List<RssCollectionsInfo> m169878m(String schoolId, String owner) {
        SQLiteDatabase sQLiteDatabaseM169844h = this.f152428a.m169844h();
        if (!sQLiteDatabaseM169844h.isOpen()) {
            return null;
        }
        Cursor cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM169844h, "subscription", new String[]{"siteId", C41948a.e.f152385f, "resourceType", C41948a.e.f152397r}, "unitId = ? and owner=? and readOffline= 1", new String[]{schoolId, owner}, null, null, C41948a.e.f152397r);
        if (cursorQuery.getCount() == 0) {
            cursorQuery.close();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (cursorQuery.moveToNext()) {
            RssCollectionsInfo rssCollectionsInfo = new RssCollectionsInfo();
            rssCollectionsInfo.setSiteId(cursorQuery.getString(0));
            rssCollectionsInfo.setSiteName(cursorQuery.getString(1));
            rssCollectionsInfo.setResourceType(cursorQuery.getInt(2));
            arrayList.add(rssCollectionsInfo);
        }
        cursorQuery.close();
        return arrayList;
    }

    /* renamed from: n */
    public List<RssCollectionsInfo> m169879n(int[] resourceTypes, String schoolId, boolean isDesc) {
        SQLiteDatabase sQLiteDatabaseM169844h = this.f152428a.m169844h();
        Cursor cursorQuery = null;
        if (!sQLiteDatabaseM169844h.isOpen()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String str = "resourceType = ? ";
        for (int i11 = 1; i11 < resourceTypes.length; i11++) {
            str = str + "or resourceType = ? ";
        }
        String str2 = "(" + str + ") and (unitId = ? or unitId<=0) and owner = 'guest'";
        int length = resourceTypes.length;
        String[] strArr = new String[length + 1];
        for (int i12 = 0; i12 < resourceTypes.length; i12++) {
            strArr[i12] = String.valueOf(resourceTypes[i12]);
        }
        strArr[length] = schoolId;
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("siteOrder");
            sb2.append(isDesc ? " desc" : "");
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM169844h, "subscription", null, str2, strArr, null, null, sb2.toString());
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
            arrayList.add(m169875j(cursorQuery));
        }
        cursorQuery.close();
        return arrayList;
    }

    /* renamed from: p */
    public int m169880p(String schoolId, String owner) {
        String str;
        Cursor cursorRawQuery;
        SQLiteDatabase sQLiteDatabaseM169844h = this.f152428a.m169844h();
        if (!sQLiteDatabaseM169844h.isOpen()) {
            return 2147483646;
        }
        ArrayList arrayList = new ArrayList();
        if (owner == null) {
            str = "owner IS NULL";
        } else {
            arrayList.add(owner);
            str = "owner = ? OR owner IS NULL";
        }
        try {
            cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM169844h, "SELECT max(siteOrder) FROM subscription WHERE " + str + (C26117w.m106865q(schoolId) ? "" : " AND unitId = ?"), (String[]) arrayList.toArray(new String[arrayList.size()]));
        } catch (Exception e11) {
            e11.printStackTrace();
            cursorRawQuery = null;
        }
        if (cursorRawQuery == null || !cursorRawQuery.moveToFirst()) {
            return 2147483646;
        }
        int i11 = cursorRawQuery.getInt(0);
        cursorRawQuery.close();
        return i11;
    }

    /* renamed from: q */
    public RssCollectionsInfo m169881q(String id2, String schoolId, String owner) {
        String str;
        String[] strArr;
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM169844h = this.f152428a.m169844h();
        if (!sQLiteDatabaseM169844h.isOpen()) {
            return null;
        }
        if (owner == null) {
            String[] strArr2 = {id2, schoolId};
            str = "siteId = ? AND unitId = ? AND (owner IS NULL)";
            strArr = strArr2;
        } else {
            String[] strArr3 = {id2, schoolId, owner};
            str = "siteId = ? AND unitId = ? AND (owner = ? OR owner IS NULL)";
            strArr = strArr3;
        }
        try {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM169844h, "subscription", null, str, strArr, null, null, null);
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
        RssCollectionsInfo rssCollectionsInfoM169875j = cursorQuery.moveToFirst() ? m169875j(cursorQuery) : null;
        cursorQuery.close();
        return rssCollectionsInfoM169875j;
    }

    /* renamed from: s */
    public boolean m169883s(RssCollectionsInfo collection) {
        if (collection == null || collection.getSiteId() == null) {
            return false;
        }
        return m169870e(collection.getSiteId(), collection.getUnitId(), collection.getOwner()) ? m169886v(m169881q(collection.getSiteId(), collection.getUnitId(), collection.getOwner()), collection) : m169882r(collection);
    }

    public C41951d(Context context) {
        this.f152428a = C41949b.m169838g(context);
    }

    /* renamed from: a */
    public void m169866a() {
    }
}
