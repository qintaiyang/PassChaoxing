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
/* renamed from: com.chaoxing.mobile.group.dao.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14151m extends C40301t {

    /* renamed from: c */
    public static C14151m f48580c;

    /* renamed from: d */
    public static final InterfaceC6764d<GroupInTopicCache> f48581d = new a();

    /* renamed from: b */
    public Context f48582b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.dao.m$a */
    public class a extends AbstractC6762b<GroupInTopicCache> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public GroupInTopicCache mo4261a(Cursor cursor) throws SQLiteException {
            GroupInTopicCache groupInTopicCache = new GroupInTopicCache();
            groupInTopicCache.setGroupType(m24593h(cursor, "group_type"));
            groupInTopicCache.setGroupId(m24593h(cursor, "group_id"));
            groupInTopicCache.setPuids(m24593h(cursor, "puids"));
            groupInTopicCache.setCacheContent(m24593h(cursor, "cache_content"));
            groupInTopicCache.setFolder_uuid(m24593h(cursor, "folder_uuid"));
            return groupInTopicCache;
        }
    }

    /* renamed from: h */
    public boolean m54495h() {
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146798a.m163641i();
                if (C0264s.m968a(sQLiteDatabaseM163641i)) {
                    NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C14159u.f48620d, null, null);
                } else {
                    sQLiteDatabaseM163641i.delete(C14159u.f48620d, null, null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    /* renamed from: g */
    private ContentValues m54487g(GroupInTopicCache pGroupInTopicCache) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("group_type", pGroupInTopicCache.getGroupType());
        contentValues.put("group_id", pGroupInTopicCache.getGroupId());
        contentValues.put("puids", pGroupInTopicCache.getPuids());
        contentValues.put("cache_content", pGroupInTopicCache.getCacheContent());
        contentValues.put("folder_uuid", pGroupInTopicCache.getFolder_uuid());
        return contentValues;
    }

    /* renamed from: n */
    public static synchronized C14151m m54488n(Context context) {
        try {
            if (f48580c == null) {
                f48580c = new C14151m(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f48580c;
    }

    /* renamed from: q */
    private String m54489q() {
        return m54493u() + " AND group_id = ? ";
    }

    /* renamed from: r */
    private String m54490r() {
        return m54493u() + " AND group_id = ?  AND cache_content != ? ";
    }

    /* renamed from: s */
    private String m54491s() {
        return m54493u() + " AND group_id = ?  AND folder_uuid = ? ";
    }

    /* renamed from: t */
    private String m54492t() {
        return m54493u() + " AND group_id = ?  AND folder_uuid = ?  AND cache_content != ? ";
    }

    /* renamed from: u */
    private String m54493u() {
        return "puids = ? ";
    }

    /* renamed from: A */
    public boolean m54494A(GroupInTopicCache pGroupInTopicCache) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146798a.m163641i();
        ContentValues contentValuesM54487g = m54487g(pGroupInTopicCache);
        if (!C26117w.m106865q(pGroupInTopicCache.getGroupId())) {
            String strM54490r = m54490r();
            String[] strArr = {pGroupInTopicCache.getPuids(), pGroupInTopicCache.getGroupId(), pGroupInTopicCache.getCacheContent()};
            if ((!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C14159u.f48620d, contentValuesM54487g, strM54490r, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C14159u.f48620d, contentValuesM54487g, strM54490r, strArr)) > 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: i */
    public void m54496i(int type, String groupId, String puids) {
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
            NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163640h, C14159u.f48620d, string, strArr);
        } else {
            sQLiteDatabaseM163640h.delete(C14159u.f48620d, string, strArr);
        }
    }

    /* renamed from: j */
    public void m54497j(int type, String groupId, String puids, int page) {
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
            NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163640h, C14159u.f48620d, string, strArr);
        } else {
            sQLiteDatabaseM163640h.delete(C14159u.f48620d, string, strArr);
        }
    }

    /* renamed from: k */
    public boolean m54498k(String puid, String groupId, String folderID, String cache_content) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146798a.m163640h();
        if (C26117w.m106865q(groupId)) {
            return false;
        }
        if (TextUtils.isEmpty(folderID)) {
            String strM54490r = m54490r();
            String[] strArr = {puid, groupId, cache_content};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C14159u.f48620d, null, strM54490r, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C14159u.f48620d, null, strM54490r, strArr, null, null, null);
        } else {
            String strM54492t = m54492t();
            String[] strArr2 = {puid, groupId, folderID, cache_content};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C14159u.f48620d, null, strM54492t, strArr2, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C14159u.f48620d, null, strM54492t, strArr2, null, null, null);
        }
        return exist(cursorQuery);
    }

    /* renamed from: l */
    public List<GroupInTopicCache> m54499l(String puid) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146798a.m163640h();
        String strM54493u = m54493u();
        String[] strArr = {puid};
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C14159u.f48620d, null, strM54493u, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C14159u.f48620d, null, strM54493u, strArr, null, null, null), f48581d);
    }

    /* renamed from: m */
    public String m54500m(int type, String groupId, String puids, int page) throws SQLiteException {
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
        List listQuery = query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C14159u.f48620d, null, string, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C14159u.f48620d, null, string, strArr, null, null, null), f48581d);
        if (listQuery.isEmpty()) {
            return null;
        }
        return ((GroupInTopicCache) listQuery.get(0)).getCacheContent();
    }

    /* renamed from: o */
    public GroupInTopicCache m54501o(String puid, String groupId, String folderID) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146798a.m163640h();
        if (C26117w.m106865q(groupId)) {
            return null;
        }
        String strM54491s = m54491s();
        String[] strArr = {puid, groupId, folderID};
        return (GroupInTopicCache) get(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C14159u.f48620d, null, strM54491s, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C14159u.f48620d, null, strM54491s, strArr, null, null, null), f48581d);
    }

    /* renamed from: p */
    public GroupInTopicCache m54502p(String puid, String groupId) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146798a.m163640h();
        if (C26117w.m106865q(groupId)) {
            return null;
        }
        String strM54489q = m54489q();
        String[] strArr = {puid, groupId};
        return (GroupInTopicCache) get(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C14159u.f48620d, null, strM54489q, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C14159u.f48620d, null, strM54489q, strArr, null, null, null), f48581d);
    }

    /* renamed from: v */
    public boolean m54503v(GroupInTopicCache pGroupInTopicCache) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146798a.m163641i();
        ContentValues contentValuesM54487g = m54487g(pGroupInTopicCache);
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(C14159u.f48620d, null, contentValuesM54487g) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C14159u.f48620d, null, contentValuesM54487g)) > 0;
    }

    /* renamed from: y */
    public void m54506y(String type, String groupId, int page, String puids, String cacheContent) {
        GroupInTopicCache groupInTopicCache = new GroupInTopicCache();
        groupInTopicCache.setGroupType(type + "");
        groupInTopicCache.setGroupId(groupId);
        groupInTopicCache.setPage(page + "");
        groupInTopicCache.setPuids(puids);
        groupInTopicCache.setCacheContent(cacheContent);
        m54505x(groupInTopicCache);
    }

    /* renamed from: z */
    public void m54507z(String type, String groupId, int page, String puids, String cacheContent, String folder_uuid) {
        GroupInTopicCache groupInTopicCache = new GroupInTopicCache();
        groupInTopicCache.setGroupType(type + "");
        groupInTopicCache.setGroupId(groupId);
        groupInTopicCache.setPage(page + "");
        groupInTopicCache.setPuids(puids);
        groupInTopicCache.setCacheContent(cacheContent);
        groupInTopicCache.setFolder_uuid(folder_uuid);
        m54505x(groupInTopicCache);
    }

    public C14151m(Context context) {
        super(context);
        this.f48582b = context;
    }

    /* renamed from: w */
    public void m54504w(int type, String groupId, int page, String puids, String cacheContent) throws InterruptedException {
        m54497j(type, groupId, puids, page);
        GroupInTopicCache groupInTopicCache = new GroupInTopicCache();
        groupInTopicCache.setGroupType(type + "");
        groupInTopicCache.setGroupId(groupId);
        groupInTopicCache.setPage(page + "");
        groupInTopicCache.setPuids(puids);
        groupInTopicCache.setCacheContent(cacheContent);
        m54503v(groupInTopicCache);
    }

    /* renamed from: x */
    public boolean m54505x(GroupInTopicCache pGroupInTopicCache) {
        if (m54498k(pGroupInTopicCache.getPuids(), pGroupInTopicCache.getGroupId(), pGroupInTopicCache.getFolder_uuid(), pGroupInTopicCache.getCacheContent())) {
            return m54494A(pGroupInTopicCache);
        }
        return m54503v(pGroupInTopicCache);
    }
}
