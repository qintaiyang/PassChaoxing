package com.chaoxing.mobile.note.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import androidx.activity.C0264s;
import com.chaoxing.core.dao.AbstractC6762b;
import com.chaoxing.core.dao.InterfaceC6764d;
import com.chaoxing.mobile.note.bean.DynamicCache;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.ArrayList;
import java.util.List;
import tg.C40300s;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.note.dao.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17331c extends C40300s {

    /* renamed from: c */
    public static C17331c f61859c;

    /* renamed from: d */
    public static final InterfaceC6764d<DynamicCache> f61860d = new a();

    /* renamed from: b */
    public Context f61861b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.dao.c$a */
    public class a extends AbstractC6762b<DynamicCache> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public DynamicCache mo4261a(Cursor cursor) throws SQLiteException {
            DynamicCache dynamicCache = new DynamicCache();
            dynamicCache.setDynamicType(m24590e(cursor, C17339k.f61892e));
            dynamicCache.setGroupId(m24593h(cursor, "group_id"));
            dynamicCache.setPage(m24590e(cursor, "page"));
            dynamicCache.setPuids(m24593h(cursor, "puids"));
            dynamicCache.setCacheContent(m24593h(cursor, "cache_content"));
            return dynamicCache;
        }
    }

    /* renamed from: h */
    public boolean m67139h() {
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
                if (C0264s.m968a(sQLiteDatabaseM163641i)) {
                    NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C17339k.f61891d, null, null);
                } else {
                    sQLiteDatabaseM163641i.delete(C17339k.f61891d, null, null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    /* renamed from: l */
    public static synchronized C17331c m67137l(Context context) {
        try {
            if (f61859c == null) {
                f61859c = new C17331c(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f61859c;
    }

    /* renamed from: g */
    public final ContentValues m67138g(DynamicCache dynamicCache) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(C17339k.f61892e, Integer.valueOf(dynamicCache.getDynamicType()));
        contentValues.put("group_id", dynamicCache.getGroupId());
        contentValues.put("page", Integer.valueOf(dynamicCache.getPage()));
        contentValues.put("puids", dynamicCache.getPuids());
        contentValues.put("cache_content", dynamicCache.getCacheContent());
        return contentValues;
    }

    /* renamed from: i */
    public void m67140i(int type, String groupId, String puids) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        ArrayList arrayList = new ArrayList();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C17339k.f61892e);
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
            NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163640h, C17339k.f61891d, string, strArr);
        } else {
            sQLiteDatabaseM163640h.delete(C17339k.f61891d, string, strArr);
        }
    }

    /* renamed from: j */
    public void m67141j(int type, String groupId, String puids, int page) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        ArrayList arrayList = new ArrayList();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C17339k.f61892e);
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
            NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163640h, C17339k.f61891d, string, strArr);
        } else {
            sQLiteDatabaseM163640h.delete(C17339k.f61891d, string, strArr);
        }
    }

    /* renamed from: k */
    public String m67142k(int type, String groupId, String puids, int page) throws SQLiteException {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        ArrayList arrayList = new ArrayList();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C17339k.f61892e);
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
        List listQuery = query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17339k.f61891d, null, string, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17339k.f61891d, null, string, strArr, null, null, null), f61860d);
        if (listQuery.isEmpty()) {
            return null;
        }
        return ((DynamicCache) listQuery.get(0)).getCacheContent();
    }

    /* renamed from: m */
    public boolean m67143m(DynamicCache DynamicCache) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
        ContentValues contentValuesM67138g = m67138g(DynamicCache);
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(C17339k.f61891d, null, contentValuesM67138g) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C17339k.f61891d, null, contentValuesM67138g)) > 0;
    }

    public C17331c(Context context) {
        super(context);
        this.f61861b = context;
    }

    /* renamed from: n */
    public void m67144n(int type, String groupId, int page, String puids, String cacheContent) throws InterruptedException {
        m67141j(type, groupId, puids, page);
        DynamicCache dynamicCache = new DynamicCache();
        dynamicCache.setDynamicType(type);
        dynamicCache.setGroupId(groupId);
        dynamicCache.setPage(page);
        dynamicCache.setPuids(puids);
        dynamicCache.setCacheContent(cacheContent);
        m67143m(dynamicCache);
    }
}
