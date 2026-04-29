package com.chaoxing.mobile.group.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import androidx.activity.C0264s;
import com.chaoxing.core.dao.AbstractC6762b;
import com.chaoxing.core.dao.InterfaceC6764d;
import com.chaoxing.mobile.group.bean.GroupInTopicCache;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.ArrayList;
import java.util.List;
import tg.C40301t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.group.dao.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14153o extends C40301t {

    /* renamed from: c */
    public static C14153o f48586c;

    /* renamed from: d */
    public static final InterfaceC6764d<GroupInTopicCache> f48587d = new a();

    /* renamed from: b */
    public Context f48588b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.dao.o$a */
    public class a extends AbstractC6762b<GroupInTopicCache> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public GroupInTopicCache mo4261a(Cursor cursor) throws SQLiteException {
            GroupInTopicCache groupInTopicCache = new GroupInTopicCache();
            groupInTopicCache.setGroupType(m24593h(cursor, "group_type"));
            groupInTopicCache.setGroupId(m24593h(cursor, "group_id"));
            groupInTopicCache.setPuids(m24593h(cursor, "puids"));
            groupInTopicCache.setCacheContent(m24593h(cursor, "cache_content"));
            groupInTopicCache.setTopicId(m24593h(cursor, "topicId"));
            return groupInTopicCache;
        }
    }

    /* renamed from: h */
    public boolean m54528h() {
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146798a.m163641i();
                if (C0264s.m968a(sQLiteDatabaseM163641i)) {
                    NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C14161w.f48636d, null, null);
                } else {
                    sQLiteDatabaseM163641i.delete(C14161w.f48636d, null, null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    /* renamed from: g */
    private ContentValues m54523g(GroupInTopicCache pGroupInTopicCache) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("group_type", pGroupInTopicCache.getGroupType());
        contentValues.put("group_id", pGroupInTopicCache.getGroupId());
        contentValues.put("puids", pGroupInTopicCache.getPuids());
        contentValues.put("cache_content", pGroupInTopicCache.getCacheContent());
        contentValues.put("topicId", pGroupInTopicCache.getTopicId());
        return contentValues;
    }

    /* renamed from: n */
    public static synchronized C14153o m54524n(Context context) {
        try {
            if (f48586c == null) {
                f48586c = new C14153o(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f48586c;
    }

    /* renamed from: p */
    private String m54525p() {
        return m54527r() + " AND group_id = ?  AND topicId = ? ";
    }

    /* renamed from: q */
    private String m54526q() {
        return m54527r() + " AND group_id = ?  AND topicId = ?  AND cache_content != ? ";
    }

    /* renamed from: r */
    private String m54527r() {
        return "puids = ? ";
    }

    /* renamed from: i */
    public void m54529i(int type, String groupId, String puids) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146798a.m163640h();
        ArrayList arrayList = new ArrayList();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("group_type");
        sb2.append("=?");
        arrayList.add(type + "");
        if (!TextUtils.isEmpty(groupId)) {
            sb2.append(" and ");
            sb2.append("group_id");
            sb2.append("=?");
            arrayList.add(groupId);
        }
        if (!TextUtils.isEmpty(puids)) {
            sb2.append(" and ");
            sb2.append("puids");
            sb2.append("=?");
            arrayList.add(puids);
        }
        String string = sb2.toString();
        String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
        if (C0264s.m968a(sQLiteDatabaseM163640h)) {
            NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163640h, C14161w.f48636d, string, strArr);
        } else {
            sQLiteDatabaseM163640h.delete(C14161w.f48636d, string, strArr);
        }
    }

    /* renamed from: j */
    public void m54530j(int type, String groupId, String puids, int page) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146798a.m163640h();
        ArrayList arrayList = new ArrayList();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("group_type");
        sb2.append("=?");
        arrayList.add(type + "");
        if (!TextUtils.isEmpty(groupId)) {
            sb2.append(" and ");
            sb2.append("group_id");
            sb2.append("=?");
            arrayList.add(groupId);
        }
        if (!TextUtils.isEmpty(puids)) {
            sb2.append(" and ");
            sb2.append("puids");
            sb2.append("=?");
            arrayList.add(puids);
        }
        arrayList.add(page + "");
        String string = sb2.toString();
        String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
        if (C0264s.m968a(sQLiteDatabaseM163640h)) {
            NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163640h, C14161w.f48636d, string, strArr);
        } else {
            sQLiteDatabaseM163640h.delete(C14161w.f48636d, string, strArr);
        }
    }

    /* renamed from: k */
    public boolean m54531k(String puid, String groupId) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146798a.m163640h();
        if (C26117w.m106865q(groupId)) {
            return false;
        }
        String strM54525p = m54525p();
        String[] strArr = {puid, groupId};
        return exist(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C14161w.f48636d, null, strM54525p, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C14161w.f48636d, null, strM54525p, strArr, null, null, null));
    }

    /* renamed from: l */
    public List<GroupInTopicCache> m54532l(String puid) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146798a.m163640h();
        String strM54527r = m54527r();
        String[] strArr = {puid};
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C14161w.f48636d, null, strM54527r, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C14161w.f48636d, null, strM54527r, strArr, null, null, null), f48587d);
    }

    /* renamed from: m */
    public String m54533m(int type, String groupId, String puids, int page) throws SQLiteException {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146798a.m163640h();
        ArrayList arrayList = new ArrayList();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("group_type");
        sb2.append("=? ");
        arrayList.add(type + "");
        if (!TextUtils.isEmpty(groupId)) {
            sb2.append(" and ");
            sb2.append("group_id");
            sb2.append("=? ");
            arrayList.add(groupId);
        }
        if (!TextUtils.isEmpty(puids)) {
            sb2.append(" and ");
            sb2.append("puids");
            sb2.append("=? ");
            arrayList.add(puids);
        }
        arrayList.add(page + "");
        String string = sb2.toString();
        String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
        List listQuery = query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C14161w.f48636d, null, string, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C14161w.f48636d, null, string, strArr, null, null, null), f48587d);
        if (listQuery.isEmpty()) {
            return null;
        }
        return ((GroupInTopicCache) listQuery.get(0)).getCacheContent();
    }

    /* renamed from: o */
    public GroupInTopicCache m54534o(String puid, String groupId, String topicId) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146798a.m163640h();
        if (C26117w.m106865q(groupId)) {
            return null;
        }
        String strM54525p = m54525p();
        String[] strArr = {puid, groupId, topicId};
        return (GroupInTopicCache) get(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C14161w.f48636d, null, strM54525p, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C14161w.f48636d, null, strM54525p, strArr, null, null, null), f48587d);
    }

    /* renamed from: s */
    public boolean m54535s(GroupInTopicCache pGroupInTopicCache) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146798a.m163641i();
        ContentValues contentValuesM54523g = m54523g(pGroupInTopicCache);
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(C14161w.f48636d, null, contentValuesM54523g) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C14161w.f48636d, null, contentValuesM54523g)) > 0;
    }

    /* renamed from: v */
    public void m54538v(String type, String groupId, int page, String puids, String cacheContent, String topicID) {
        GroupInTopicCache groupInTopicCache = new GroupInTopicCache();
        groupInTopicCache.setGroupType(type + "");
        groupInTopicCache.setGroupId(groupId);
        groupInTopicCache.setPage(page + "");
        groupInTopicCache.setPuids(puids);
        groupInTopicCache.setCacheContent(cacheContent);
        groupInTopicCache.setTopicId(topicID);
        m54537u(groupInTopicCache);
    }

    /* renamed from: w */
    public boolean m54539w(GroupInTopicCache pGroupInTopicCache) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146798a.m163641i();
        ContentValues contentValuesM54523g = m54523g(pGroupInTopicCache);
        if (!C26117w.m106865q(pGroupInTopicCache.getGroupId())) {
            String strM54526q = m54526q();
            String[] strArr = {pGroupInTopicCache.getPuids(), pGroupInTopicCache.getGroupId(), pGroupInTopicCache.getCacheContent()};
            if ((!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C14161w.f48636d, contentValuesM54523g, strM54526q, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C14161w.f48636d, contentValuesM54523g, strM54526q, strArr)) > 0) {
                return true;
            }
        }
        return false;
    }

    public C14153o(Context context) {
        super(context);
        this.f48588b = context;
    }

    /* renamed from: t */
    public void m54536t(int type, String groupId, int page, String puids, String cacheContent) throws InterruptedException {
        m54530j(type, groupId, puids, page);
        GroupInTopicCache groupInTopicCache = new GroupInTopicCache();
        groupInTopicCache.setGroupType(type + "");
        groupInTopicCache.setGroupId(groupId);
        groupInTopicCache.setPage(page + "");
        groupInTopicCache.setPuids(puids);
        groupInTopicCache.setCacheContent(cacheContent);
        m54535s(groupInTopicCache);
    }

    /* renamed from: u */
    public boolean m54537u(GroupInTopicCache pGroupInTopicCache) {
        if (m54531k(pGroupInTopicCache.getPuids(), pGroupInTopicCache.getGroupId())) {
            return m54539w(pGroupInTopicCache);
        }
        return m54535s(pGroupInTopicCache);
    }
}
