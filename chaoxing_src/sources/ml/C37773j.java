package ml;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import androidx.activity.C0264s;
import com.chaoxing.core.dao.AbstractC6762b;
import com.chaoxing.core.dao.InterfaceC6764d;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.ArrayList;
import java.util.List;
import tg.C40293l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: ml.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C37773j extends C40293l {

    /* renamed from: c */
    public static C37773j f139362c;

    /* renamed from: b */
    public final InterfaceC6764d<Resource> f139363b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ml.j$a */
    public class a extends AbstractC6762b<Resource> {
        public a() {
        }

        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Resource mo4261a(Cursor cursor) throws SQLiteException {
            if (cursor == null) {
                return null;
            }
            Resource resource = new Resource();
            resource.setOwner(m24593h(cursor, "owner"));
            resource.setUnitId(m24593h(cursor, "unitId"));
            resource.setCataid(m24593h(cursor, "cataId"));
            resource.setCataName(m24593h(cursor, "cataName"));
            resource.setKey(m24593h(cursor, "key"));
            resource.setCfid(m24591f(cursor, "folderId"));
            resource.setContent(m24593h(cursor, "content"));
            resource.setOrder(m24590e(cursor, "resOrder"));
            resource.setTopsign(m24590e(cursor, "topSign"));
            resource.set_flag(m24590e(cursor, C37777n.f139419r));
            return resource;
        }
    }

    /* renamed from: A */
    public boolean m155403A(Resource resource) {
        try {
            SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
            ContentValues contentValues = new ContentValues();
            contentValues.put("folderId", Long.valueOf(resource.getCfid()));
            contentValues.put("resOrder", Integer.valueOf(resource.getOrder()));
            String[] strArr = {resource.getOwner(), resource.getCataid(), resource.getKey()};
            return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update("resource", contentValues, "owner = ? AND cataId = ? AND key = ?", strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, "resource", contentValues, "owner = ? AND cataId = ? AND key = ?", strArr)) > 0;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: C */
    public boolean m155405C(Resource resource, int order) {
        try {
            SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
            ContentValues contentValues = new ContentValues();
            contentValues.put("resOrder", Integer.valueOf(order));
            String[] strArr = {resource.getOwner(), resource.getCataid(), resource.getKey()};
            return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update("resource", contentValues, "owner = ? AND cataId = ? AND key = ?", strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, "resource", contentValues, "owner = ? AND cataId = ? AND key = ?", strArr)) > 0;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: D */
    public boolean m155406D(String uid, String cataId, String key, int topSign) {
        try {
            SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
            int iM155423x = m155423x();
            ContentValues contentValues = new ContentValues();
            contentValues.put("topSign", Integer.valueOf(topSign));
            contentValues.put("resOrder", Integer.valueOf(iM155423x));
            String[] strArr = {uid, cataId, key};
            return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update("resource", contentValues, "owner = ? AND cataId = ? AND key = ?", strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, "resource", contentValues, "owner = ? AND cataId = ? AND key = ?", strArr)) > 0;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: g */
    public boolean m155407g(Resource resource) {
        try {
            String owner = resource.getOwner();
            if (owner == null) {
                resource.setOwner(AccountManager.m97946E().m97969F().getUid());
            }
            SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
            m155412l(resource.getOwner(), resource.getCataid(), resource.getKey());
            ContentValues contentValuesM155410j = m155410j(resource);
            boolean z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert("resource", null, contentValuesM155410j) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, "resource", null, contentValuesM155410j)) >= 0;
            resource.setOwner(owner);
            return z11;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: l */
    public boolean m155412l(String uid, String cataId, String key) {
        try {
            SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
            String[] strArr = {uid, cataId, key};
            return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete("resource", "owner = ? AND cataId = ? AND key = ?", strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, "resource", "owner = ? AND cataId = ? AND key = ?", strArr)) > 0;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: p */
    public boolean m155416p(String uid, String cataId, String key) {
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
                String[] strArr = C37777n.f139420s;
                String[] strArr2 = {uid, cataId, key};
                cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query("resource", strArr, "owner = ? AND cataId = ? AND key = ? AND _flag >= 0", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, "resource", strArr, "owner = ? AND cataId = ? AND key = ? AND _flag >= 0", strArr2, null, null, null);
                if (cursorQuery != null) {
                    if (cursorQuery.getCount() > 0) {
                        try {
                            cursorQuery.close();
                            return true;
                        } catch (Exception e11) {
                            e11.printStackTrace();
                            return true;
                        }
                    }
                }
                if (cursorQuery == null) {
                    return false;
                }
            } catch (Throwable th2) {
                if (cursorQuery == null) {
                    throw th2;
                }
                try {
                    cursorQuery.close();
                    throw th2;
                } catch (Exception e12) {
                    e12.printStackTrace();
                    throw th2;
                }
            }
        } catch (Exception e13) {
            e13.printStackTrace();
            if (cursorQuery == null) {
                return false;
            }
        }
        try {
            cursorQuery.close();
            return false;
        } catch (Exception e14) {
            e14.printStackTrace();
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x006b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[SYNTHETIC] */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Resource m155420t(String uid, String cataId, String key) throws Throwable {
        Throwable th2;
        Exception exc;
        Cursor cursor;
        Cursor cursorQuery;
        Cursor cursor2 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
                String[] strArr = C37777n.f139420s;
                String[] strArr2 = {uid, cataId, key};
                cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query("resource", strArr, "owner = ? AND cataId = ? AND key = ? AND _flag >= 0", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, "resource", strArr, "owner = ? AND cataId = ? AND key = ? AND _flag >= 0", strArr2, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToNext()) {
                            Resource resourceMo4261a = this.f139363b.mo4261a(cursorQuery);
                            try {
                                cursorQuery.close();
                                return resourceMo4261a;
                            } catch (Exception e11) {
                                e11.printStackTrace();
                                return resourceMo4261a;
                            }
                        }
                    } catch (Exception e12) {
                        cursor = cursorQuery;
                        exc = e12;
                        try {
                            exc.printStackTrace();
                            if (cursor != null) {
                                cursor.close();
                            }
                            return null;
                        } catch (Throwable th3) {
                            th2 = th3;
                            cursor2 = cursor;
                            if (cursor2 != null) {
                                throw th2;
                            }
                            try {
                                cursor2.close();
                                throw th2;
                            } catch (Exception e13) {
                                e13.printStackTrace();
                                throw th2;
                            }
                        }
                    } catch (Throwable th4) {
                        cursor2 = cursorQuery;
                        th2 = th4;
                        if (cursor2 != null) {
                        }
                    }
                }
            } catch (Exception e14) {
                e14.printStackTrace();
            }
        } catch (Exception e15) {
            exc = e15;
            cursor = null;
        } catch (Throwable th5) {
            th2 = th5;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    /* renamed from: x */
    public int m155423x() {
        int order = 0;
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
                String[] strArr = C37777n.f139420s;
                cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query("resource", strArr, null, null, null, null, "resOrder DESC") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, "resource", strArr, null, null, null, null, "resOrder DESC");
                if (cursorQuery != null && cursorQuery.moveToNext()) {
                    order = this.f139363b.mo4261a(cursorQuery).getOrder() + 1;
                    cursorQuery.close();
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return order;
            } catch (Exception e11) {
                e11.printStackTrace();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return order;
            }
        } catch (Throwable th2) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th2;
        }
    }

    /* renamed from: z */
    public boolean m155425z(Resource resource) {
        try {
            SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
            ContentValues contentValues = new ContentValues();
            contentValues.put("content", resource.getContent());
            String[] strArr = {resource.getOwner(), resource.getCataid(), resource.getKey()};
            return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update("resource", contentValues, "owner = ? AND cataId = ? AND key = ?", strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, "resource", contentValues, "owner = ? AND cataId = ? AND key = ?", strArr)) > 0;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: w */
    public static C37773j m155402w(Context context) {
        if (f139362c == null) {
            synchronized (C37773j.class) {
                try {
                    if (f139362c == null) {
                        f139362c = new C37773j(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f139362c;
    }

    /* renamed from: B */
    public void m155404B(List<Resource> resourceList) {
        try {
            SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
            sQLiteDatabaseM163641i.beginTransaction();
            for (Resource resource : resourceList) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("resOrder", Integer.valueOf(resource.getOrder()));
                NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, "resource", contentValues, "owner = ? AND cataId = ? AND key = ?", new String[]{resource.getOwner(), resource.getCataid(), resource.getKey()});
            }
            sQLiteDatabaseM163641i.setTransactionSuccessful();
            sQLiteDatabaseM163641i.endTransaction();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: h */
    public void m155408h(List<Resource> resourceList) {
        try {
            SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
            sQLiteDatabaseM163641i.beginTransaction();
            for (Resource resource : resourceList) {
                String owner = resource.getOwner();
                if (owner == null) {
                    resource.setOwner(AccountManager.m97946E().m97969F().getUid());
                }
                NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, "resource", null, m155410j(resource));
                resource.setOwner(owner);
            }
            sQLiteDatabaseM163641i.setTransactionSuccessful();
            sQLiteDatabaseM163641i.endTransaction();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: i */
    public int m155409i(String uid) {
        try {
            SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
            String[] strArr = {uid};
            return !C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete("resource", "owner = ?", strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, "resource", "owner = ?", strArr);
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    /* renamed from: j */
    public final ContentValues m155410j(Resource resource) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("owner", resource.getOwner());
        contentValues.put("unitId", resource.getUnitId());
        contentValues.put("cataId", resource.getCataid());
        contentValues.put("cataName", resource.getCataName());
        contentValues.put("key", resource.getKey());
        contentValues.put("folderId", Long.valueOf(resource.getCfid()));
        contentValues.put("content", resource.getContent());
        contentValues.put("resOrder", Integer.valueOf(resource.getOrder()));
        contentValues.put("topSign", Integer.valueOf(resource.getTopsign()));
        contentValues.put(C37777n.f139419r, Integer.valueOf(resource.get_flag()));
        return contentValues;
    }

    /* renamed from: k */
    public void m155411k(List<Resource> resourceList) {
        try {
            SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
            sQLiteDatabaseM163641i.beginTransaction();
            for (Resource resource : resourceList) {
                String owner = resource.getOwner();
                if (owner == null) {
                    resource.setOwner(AccountManager.m97946E().m97969F().getUid());
                }
                NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, "resource", "owner = ? AND cataId = ? AND key = ?", new String[]{resource.getOwner(), resource.getCataid(), resource.getKey()});
                resource.setOwner(owner);
            }
            sQLiteDatabaseM163641i.setTransactionSuccessful();
            sQLiteDatabaseM163641i.endTransaction();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: m */
    public void m155413m(List<Resource> resourceList) {
        try {
            SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
            sQLiteDatabaseM163641i.beginTransaction();
            for (Resource resource : resourceList) {
                String owner = resource.getOwner();
                if (owner == null) {
                    resource.setOwner(AccountManager.m97946E().m97969F().getUid());
                }
                NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, "resource", "owner = ? AND cataId = ? AND key = ?", new String[]{resource.getOwner(), resource.getCataid(), resource.getKey()});
                resource.set_flag(-1);
                NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, "resource", null, m155410j(resource));
                resource.set_flag(0);
                resource.setOwner(owner);
            }
            sQLiteDatabaseM163641i.setTransactionSuccessful();
            sQLiteDatabaseM163641i.endTransaction();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: n */
    public void m155414n(String uid, List<Resource> resourceList) {
        try {
            SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
            sQLiteDatabaseM163641i.beginTransaction();
            NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, "resource", "owner = ? AND _flag = 1", new String[]{uid});
            ContentValues contentValues = new ContentValues();
            contentValues.put(C37777n.f139419r, (Integer) 0);
            NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, "resource", contentValues, "owner = ? AND _flag = ?", new String[]{uid, "-1"});
            for (Resource resource : resourceList) {
                String owner = resource.getOwner();
                if (owner == null) {
                    resource.setOwner(AccountManager.m97946E().m97969F().getUid());
                }
                NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, "resource", "owner = ? AND cataId = ? AND key = ?", new String[]{resource.getOwner(), resource.getCataid(), resource.getKey()});
                if (resource.getStatus() > 0) {
                    if (!C26117w.m106865q(resource.getCataid()) && !C26117w.m106865q(resource.getKey()) && !C26117w.m106865q(resource.getContent())) {
                        NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, "resource", null, m155410j(resource));
                    }
                }
                resource.setOwner(owner);
            }
            sQLiteDatabaseM163641i.setTransactionSuccessful();
            sQLiteDatabaseM163641i.endTransaction();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: o */
    public List<Resource> m155415o(String uid, List<Resource> resourceList) {
        ArrayList arrayList = new ArrayList();
        if (!C26117w.m106865q(uid) && !resourceList.isEmpty()) {
            Cursor cursorRawQuery = null;
            try {
                try {
                    try {
                        StringBuilder sb2 = new StringBuilder();
                        for (int i11 = 0; i11 < resourceList.size(); i11++) {
                            Resource resource = resourceList.get(i11);
                            if (i11 < resourceList.size() - 1) {
                                sb2.append("'");
                                sb2.append(resource.getKey());
                                sb2.append("'");
                                sb2.append(",");
                            } else {
                                sb2.append("'");
                                sb2.append(resource.getKey());
                                sb2.append("'");
                            }
                        }
                        ArrayList<Resource> arrayList2 = new ArrayList();
                        String str = "SELECT cataId, key FROM (SELECT cataId, key FROM resource WHERE owner = ? AND _flag >= 0) tb WHERE key IN (" + sb2.toString() + ")";
                        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
                        String[] strArr = {uid};
                        cursorRawQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery(str, strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, str, strArr);
                        while (cursorRawQuery != null && cursorRawQuery.moveToNext()) {
                            Resource resource2 = new Resource();
                            resource2.setCataid(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("cataId")));
                            resource2.setKey(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("key")));
                            arrayList2.add(resource2);
                        }
                        for (Resource resource3 : resourceList) {
                            for (Resource resource4 : arrayList2) {
                                if (C26117w.m106852d(resource3.getCataid(), resource4.getCataid()) && C26117w.m106852d(resource3.getKey(), resource4.getKey())) {
                                    arrayList.add(resource3);
                                }
                            }
                        }
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                            return arrayList;
                        }
                    } catch (Throwable th2) {
                        if (cursorRawQuery != null) {
                            try {
                                cursorRawQuery.close();
                            } catch (Exception e11) {
                                e11.printStackTrace();
                            }
                        }
                        throw th2;
                    }
                } catch (Exception e12) {
                    e12.printStackTrace();
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                }
            } catch (Exception e13) {
                e13.printStackTrace();
            }
        }
        return arrayList;
    }

    /* renamed from: q */
    public List<Resource> m155417q(String uid) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                try {
                    SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
                    String[] strArr = C37777n.f139420s;
                    String[] strArr2 = {uid};
                    cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query("resource", strArr, "owner = ? AND _flag >= 0", strArr2, null, null, "folderId, resOrder DESC") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, "resource", strArr, "owner = ? AND _flag >= 0", strArr2, null, null, "folderId, resOrder DESC");
                    while (cursorQuery != null) {
                        if (!cursorQuery.moveToNext()) {
                            break;
                        }
                        arrayList.add(this.f139363b.mo4261a(cursorQuery));
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                        return arrayList;
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                }
            } catch (Exception e12) {
                e12.printStackTrace();
            }
            return arrayList;
        } catch (Throwable th2) {
            if (cursorQuery == null) {
                throw th2;
            }
            try {
                cursorQuery.close();
                throw th2;
            } catch (Exception e13) {
                e13.printStackTrace();
                throw th2;
            }
        }
    }

    /* renamed from: r */
    public List<Resource> m155418r(String uid) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                try {
                    SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
                    String[] strArr = C37777n.f139420s;
                    String[] strArr2 = {uid};
                    cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query("resource", strArr, "owner = ? AND folderId <> 0 AND _flag >= 0", strArr2, null, null, "folderId, resOrder DESC") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, "resource", strArr, "owner = ? AND folderId <> 0 AND _flag >= 0", strArr2, null, null, "folderId, resOrder DESC");
                    while (cursorQuery != null) {
                        if (!cursorQuery.moveToNext()) {
                            break;
                        }
                        arrayList.add(this.f139363b.mo4261a(cursorQuery));
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                        return arrayList;
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                }
            } catch (Exception e12) {
                e12.printStackTrace();
            }
            return arrayList;
        } catch (Throwable th2) {
            if (cursorQuery == null) {
                throw th2;
            }
            try {
                cursorQuery.close();
                throw th2;
            } catch (Exception e13) {
                e13.printStackTrace();
                throw th2;
            }
        }
    }

    /* renamed from: s */
    public List<String> m155419s(String uid, String cataId) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                try {
                    SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
                    String[] strArr = {"key"};
                    String[] strArr2 = {uid, cataId};
                    cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query("resource", strArr, "owner = ? AND cataId = ? AND _flag >= 0", strArr2, null, null, "folderId, resOrder DESC") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, "resource", strArr, "owner = ? AND cataId = ? AND _flag >= 0", strArr2, null, null, "folderId, resOrder DESC");
                    while (cursorQuery != null) {
                        if (!cursorQuery.moveToNext()) {
                            break;
                        }
                        arrayList.add(cursorQuery.getString(cursorQuery.getColumnIndex("key")));
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                        return arrayList;
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            } catch (Exception e12) {
                e12.printStackTrace();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            }
            return arrayList;
        } catch (Throwable th2) {
            if (0 == 0) {
                throw th2;
            }
            try {
                cursorQuery.close();
                throw th2;
            } catch (Exception e13) {
                e13.printStackTrace();
                throw th2;
            }
        }
    }

    /* renamed from: u */
    public List<Resource> m155421u(String uid, long folderId) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                try {
                    SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
                    String[] strArr = C37777n.f139420s;
                    String[] strArr2 = {uid, folderId + ""};
                    cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query("resource", strArr, "owner = ? AND folderId = ? AND _flag >= 0", strArr2, null, null, "resOrder DESC") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, "resource", strArr, "owner = ? AND folderId = ? AND _flag >= 0", strArr2, null, null, "resOrder DESC");
                    while (cursorQuery != null) {
                        if (!cursorQuery.moveToNext()) {
                            break;
                        }
                        arrayList.add(this.f139363b.mo4261a(cursorQuery));
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                        return arrayList;
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                }
            } catch (Exception e12) {
                e12.printStackTrace();
            }
            return arrayList;
        } catch (Throwable th2) {
            if (cursorQuery == null) {
                throw th2;
            }
            try {
                cursorQuery.close();
                throw th2;
            } catch (Exception e13) {
                e13.printStackTrace();
                throw th2;
            }
        }
    }

    /* renamed from: v */
    public List<Resource> m155422v(String uid, String cataId) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                try {
                    SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
                    String[] strArr = C37777n.f139420s;
                    String[] strArr2 = {uid, cataId};
                    cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query("resource", strArr, "owner = ? AND cataId = ? AND _flag >= 0", strArr2, null, null, "folderId, resOrder DESC") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, "resource", strArr, "owner = ? AND cataId = ? AND _flag >= 0", strArr2, null, null, "folderId, resOrder DESC");
                    while (cursorQuery != null) {
                        if (!cursorQuery.moveToNext()) {
                            break;
                        }
                        arrayList.add(this.f139363b.mo4261a(cursorQuery));
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                        return arrayList;
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                }
            } catch (Exception e12) {
                e12.printStackTrace();
            }
            return arrayList;
        } catch (Throwable th2) {
            if (cursorQuery == null) {
                throw th2;
            }
            try {
                cursorQuery.close();
                throw th2;
            } catch (Exception e13) {
                e13.printStackTrace();
                throw th2;
            }
        }
    }

    public C37773j(Context context) {
        super(context);
        this.f139363b = new a();
    }

    /* renamed from: y */
    public void m155424y(String uid, List<Resource> resourceList) {
        try {
            m155409i(uid);
            SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
            sQLiteDatabaseM163641i.beginTransaction();
            for (Resource resource : resourceList) {
                if (!C26117w.m106865q(resource.getCataid()) && !C26117w.m106865q(resource.getKey()) && !C26117w.m106865q(resource.getContent())) {
                    NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, "resource", null, m155410j(resource));
                }
            }
            sQLiteDatabaseM163641i.setTransactionSuccessful();
            sQLiteDatabaseM163641i.endTransaction();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
