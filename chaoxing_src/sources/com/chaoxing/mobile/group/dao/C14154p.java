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
/* renamed from: com.chaoxing.mobile.group.dao.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14154p extends C40301t {

    /* renamed from: c */
    public static C14154p f48589c;

    /* renamed from: d */
    public static final InterfaceC6764d<GroupInTopicCache> f48590d = new a();

    /* renamed from: b */
    public Context f48591b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.dao.p$a */
    public class a extends AbstractC6762b<GroupInTopicCache> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public GroupInTopicCache mo4261a(Cursor cursor) throws SQLiteException {
            GroupInTopicCache groupInTopicCache = new GroupInTopicCache();
            groupInTopicCache.setGroupType(m24593h(cursor, "group_type"));
            groupInTopicCache.setGroupId(m24593h(cursor, "group_id"));
            groupInTopicCache.setPage(m24593h(cursor, "page"));
            groupInTopicCache.setPuids(m24593h(cursor, "puids"));
            groupInTopicCache.setCacheContent(m24593h(cursor, "cache_content"));
            groupInTopicCache.setFolder_uuid(m24593h(cursor, "folder_uuid"));
            return groupInTopicCache;
        }
    }

    /* renamed from: h */
    public boolean m54550h() {
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146798a.m163641i();
                if (C0264s.m968a(sQLiteDatabaseM163641i)) {
                    NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C14162x.f48644d, null, null);
                } else {
                    sQLiteDatabaseM163641i.delete(C14162x.f48644d, null, null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    /* renamed from: g */
    private ContentValues m54541g(GroupInTopicCache pGroupInTopicCache) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("group_type", pGroupInTopicCache.getGroupType());
        contentValues.put("group_id", pGroupInTopicCache.getGroupId());
        contentValues.put("page", pGroupInTopicCache.getPage());
        contentValues.put("puids", pGroupInTopicCache.getPuids());
        contentValues.put("cache_content", pGroupInTopicCache.getCacheContent());
        contentValues.put("folder_uuid", pGroupInTopicCache.getFolder_uuid());
        return contentValues;
    }

    /* renamed from: n */
    public static synchronized C14154p m54542n(Context context) {
        try {
            if (f48589c == null) {
                f48589c = new C14154p(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f48589c;
    }

    /* renamed from: q */
    private String m54543q() {
        return m54547u() + " AND group_id = ?  AND page = ? ";
    }

    /* renamed from: r */
    private String m54544r() {
        return m54547u() + " AND group_id = ?  AND page = ?  AND cache_content != ? ";
    }

    /* renamed from: s */
    private String m54545s() {
        return m54547u() + " AND group_id = ?  AND page = ?  AND folder_uuid = ? ";
    }

    /* renamed from: t */
    private String m54546t() {
        return m54547u() + " AND group_id = ?  AND page = ?  AND folder_uuid = ?  AND cache_content != ? ";
    }

    /* renamed from: u */
    private String m54547u() {
        return "puids = ? ";
    }

    /* renamed from: A */
    public boolean m54548A(GroupInTopicCache pGroupInTopicCache) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146798a.m163641i();
        ContentValues contentValuesM54541g = m54541g(pGroupInTopicCache);
        if (!C26117w.m106865q(pGroupInTopicCache.getGroupId())) {
            String strM54543q = m54543q();
            String[] strArr = {pGroupInTopicCache.getPuids(), pGroupInTopicCache.getGroupId()};
            if ((!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C14162x.f48644d, contentValuesM54541g, strM54543q, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C14162x.f48644d, contentValuesM54541g, strM54543q, strArr)) > 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: B */
    public boolean m54549B(GroupInTopicCache pGroupInTopicCache) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146798a.m163641i();
        ContentValues contentValuesM54541g = m54541g(pGroupInTopicCache);
        if (!C26117w.m106865q(pGroupInTopicCache.getGroupId())) {
            String strM54544r = m54544r();
            String[] strArr = {pGroupInTopicCache.getPuids(), pGroupInTopicCache.getGroupId(), pGroupInTopicCache.getPage(), pGroupInTopicCache.getCacheContent()};
            if ((!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C14162x.f48644d, contentValuesM54541g, strM54544r, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C14162x.f48644d, contentValuesM54541g, strM54544r, strArr)) > 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: i */
    public void m54551i(int type, String groupId, String puids) {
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
            NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163640h, C14162x.f48644d, string, strArr);
        } else {
            sQLiteDatabaseM163640h.delete(C14162x.f48644d, string, strArr);
        }
    }

    /* renamed from: j */
    public void m54552j(int type, String groupId, String puids, int page) {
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
        sb2.append(" and ");
        sb2.append("page");
        sb2.append("=?");
        arrayList.add(page + "");
        String string = sb2.toString();
        String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
        if (C0264s.m968a(sQLiteDatabaseM163640h)) {
            NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163640h, C14162x.f48644d, string, strArr);
        } else {
            sQLiteDatabaseM163640h.delete(C14162x.f48644d, string, strArr);
        }
    }

    /* renamed from: k */
    public boolean m54553k(String puid, String groupId, String page, String folderID, String cache_content) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146798a.m163640h();
        if (C26117w.m106865q(groupId)) {
            return false;
        }
        if (TextUtils.isEmpty(folderID)) {
            String strM54544r = m54544r();
            String[] strArr = {puid, groupId, page, cache_content};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C14162x.f48644d, null, strM54544r, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C14162x.f48644d, null, strM54544r, strArr, null, null, null);
        } else {
            String strM54546t = m54546t();
            String[] strArr2 = {puid, groupId, page, folderID, cache_content};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C14162x.f48644d, null, strM54546t, strArr2, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C14162x.f48644d, null, strM54546t, strArr2, null, null, null);
        }
        return exist(cursorQuery);
    }

    /* renamed from: l */
    public List<GroupInTopicCache> m54554l(String puid) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146798a.m163640h();
        String strM54547u = m54547u();
        String[] strArr = {puid};
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C14162x.f48644d, null, strM54547u, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C14162x.f48644d, null, strM54547u, strArr, null, null, null), f48590d);
    }

    /* renamed from: m */
    public String m54555m(int type, String groupId, String puids, int page) throws SQLiteException {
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
        sb2.append(" and ");
        sb2.append("page");
        sb2.append("=?");
        arrayList.add(page + "");
        String string = sb2.toString();
        String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
        List listQuery = query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C14162x.f48644d, null, string, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C14162x.f48644d, null, string, strArr, null, null, null), f48590d);
        if (listQuery.isEmpty()) {
            return null;
        }
        return ((GroupInTopicCache) listQuery.get(0)).getCacheContent();
    }

    /* renamed from: o */
    public GroupInTopicCache m54556o(String puid, String groupId, String page, String folderID) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146798a.m163640h();
        if (C26117w.m106865q(groupId)) {
            return null;
        }
        String strM54545s = m54545s();
        String[] strArr = {puid, groupId, page, folderID};
        return (GroupInTopicCache) get(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C14162x.f48644d, null, strM54545s, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C14162x.f48644d, null, strM54545s, strArr, null, null, null), f48590d);
    }

    /* renamed from: p */
    public GroupInTopicCache m54557p(String puid, String groupId, String page) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146798a.m163640h();
        if (C26117w.m106865q(groupId)) {
            return null;
        }
        String strM54543q = m54543q();
        String[] strArr = {puid, groupId, page};
        return (GroupInTopicCache) get(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C14162x.f48644d, null, strM54543q, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C14162x.f48644d, null, strM54543q, strArr, null, null, null), f48590d);
    }

    /* renamed from: v */
    public boolean m54558v(GroupInTopicCache pGroupInTopicCache) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146798a.m163641i();
        ContentValues contentValuesM54541g = m54541g(pGroupInTopicCache);
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(C14162x.f48644d, null, contentValuesM54541g) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C14162x.f48644d, null, contentValuesM54541g)) > 0;
    }

    /* renamed from: y */
    public void m54561y(String type, String groupId, int page, String puids, String cacheContent) {
        GroupInTopicCache groupInTopicCache = new GroupInTopicCache();
        groupInTopicCache.setGroupType(type + "");
        groupInTopicCache.setGroupId(groupId);
        groupInTopicCache.setPage(page + "");
        groupInTopicCache.setPuids(puids);
        groupInTopicCache.setCacheContent(cacheContent);
        m54560x(groupInTopicCache);
    }

    /* renamed from: z */
    public void m54562z(String type, String groupId, int page, String puids, String cacheContent, String folder_uuid) {
        GroupInTopicCache groupInTopicCache = new GroupInTopicCache();
        groupInTopicCache.setGroupType(type + "");
        groupInTopicCache.setGroupId(groupId);
        groupInTopicCache.setPage(page + "");
        groupInTopicCache.setPuids(puids);
        groupInTopicCache.setCacheContent(cacheContent);
        groupInTopicCache.setFolder_uuid(folder_uuid);
        m54560x(groupInTopicCache);
    }

    public C14154p(Context context) {
        super(context);
        this.f48591b = context;
    }

    /* renamed from: w */
    public void m54559w(int type, String groupId, int page, String puids, String cacheContent) throws InterruptedException {
        m54552j(type, groupId, puids, page);
        GroupInTopicCache groupInTopicCache = new GroupInTopicCache();
        groupInTopicCache.setGroupType(type + "");
        groupInTopicCache.setGroupId(groupId);
        groupInTopicCache.setPage(page + "");
        groupInTopicCache.setPuids(puids);
        groupInTopicCache.setCacheContent(cacheContent);
        m54558v(groupInTopicCache);
    }

    /* renamed from: x */
    public boolean m54560x(GroupInTopicCache pGroupInTopicCache) {
        if (m54553k(pGroupInTopicCache.getPuids(), pGroupInTopicCache.getGroupId(), pGroupInTopicCache.getPage(), pGroupInTopicCache.getFolder_uuid(), pGroupInTopicCache.getCacheContent())) {
            return m54549B(pGroupInTopicCache);
        }
        return m54558v(pGroupInTopicCache);
    }
}
