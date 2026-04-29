package ml;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import androidx.activity.C0264s;
import com.chaoxing.core.dao.AbstractC6762b;
import com.chaoxing.core.dao.C6761a;
import com.chaoxing.core.dao.InterfaceC6764d;
import com.chaoxing.mobile.resource.Resource;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import tg.C40293l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: ml.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C37769f extends C40293l {

    /* renamed from: d */
    public static C37769f f139348d;

    /* renamed from: e */
    public static final InterfaceC6764d<Resource> f139349e = new a();

    /* renamed from: b */
    public String f139350b;

    /* renamed from: c */
    public String f139351c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ml.f$a */
    public class a extends AbstractC6762b<Resource> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Resource mo4261a(Cursor cursor) throws SQLiteException {
            Resource resource = new Resource();
            resource.setOwner(m24593h(cursor, "user_id"));
            resource.setCataid(m24593h(cursor, "cata_id"));
            resource.setKey(m24593h(cursor, "key"));
            resource.setContent(m24593h(cursor, "content"));
            resource.setOrder(m24590e(cursor, "sn"));
            resource.setCfid(m24591f(cursor, "cfid"));
            resource.setTopsign(m24590e(cursor, "topsign"));
            return resource;
        }
    }

    /* renamed from: p */
    public int m155352p() {
        int order = 0;
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
                String[] strArr = C37781r.f139467l;
                cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C37781r.f139459d, strArr, null, null, null, null, "sn DESC") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C37781r.f139459d, strArr, null, null, null, null, "sn DESC");
                if (cursorQuery != null && cursorQuery.moveToNext()) {
                    order = f139349e.mo4261a(cursorQuery).getOrder() + 1;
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
                return 0;
            }
        } catch (Throwable th2) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th2;
        }
    }

    /* renamed from: o */
    public static C37769f m155342o(Context context) {
        if (f139348d == null) {
            f139348d = new C37769f(context.getApplicationContext());
        }
        return f139348d;
    }

    /* renamed from: r */
    private ContentValues m155343r(Resource subject) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("user_id", subject.getOwner());
        contentValues.put("cata_id", subject.getCataid());
        contentValues.put("key", subject.getKey());
        contentValues.put("content", subject.getContent());
        contentValues.put("sn", Integer.valueOf(subject.getOrder()));
        contentValues.put("cfid", Long.valueOf(subject.getCfid()));
        contentValues.put("topsign", Integer.valueOf(subject.getTopsign()));
        return contentValues;
    }

    /* renamed from: h */
    public void m155345h(List<Resource> subjectList) throws InterruptedException {
        ArrayList arrayList = new ArrayList();
        Iterator<Resource> it = subjectList.iterator();
        while (it.hasNext()) {
            arrayList.add(m155343r(it.next()));
        }
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        sQLiteDatabaseM163641i.beginTransaction();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C37781r.f139459d, null, (ContentValues) it2.next());
        }
        sQLiteDatabaseM163641i.setTransactionSuccessful();
        sQLiteDatabaseM163641i.endTransaction();
    }

    /* renamed from: i */
    public int m155346i(String userId) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        String str = this.f139350b;
        String[] strArr = {userId};
        return !C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C37781r.f139459d, str, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C37781r.f139459d, str, strArr);
    }

    /* renamed from: j */
    public int m155347j(String userId, String cataId, String key) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        String str = this.f139351c;
        String[] strArr = {userId, cataId, key};
        return !C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C37781r.f139459d, str, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C37781r.f139459d, str, strArr);
    }

    /* renamed from: l */
    public List<Resource> m155349l(String uid, long folderId) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
                String[] strArr = {uid, folderId + ""};
                cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C37781r.f139459d, null, "user_id = ? AND cfid = ? ", strArr, null, null, "sn ASC") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C37781r.f139459d, null, "user_id = ? AND cfid = ? ", strArr, null, null, "sn ASC");
                while (cursorQuery != null) {
                    if (!cursorQuery.moveToNext()) {
                        break;
                    }
                    arrayList.add(f139349e.mo4261a(cursorQuery));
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
            return arrayList;
        } finally {
        }
    }

    /* renamed from: m */
    public Resource m155350m(String userId, String cataId, String key) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String str = this.f139351c;
        String[] strArr = {userId, cataId, key};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C37781r.f139459d, null, str, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C37781r.f139459d, null, str, strArr, null, null, null);
        Resource resourceMo4261a = cursorQuery.moveToNext() ? f139349e.mo4261a(cursorQuery) : null;
        cursorQuery.close();
        return resourceMo4261a;
    }

    /* renamed from: n */
    public List<Resource> m155351n(String userId) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String str = this.f139350b;
        String[] strArr = {userId};
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C37781r.f139459d, null, str, strArr, null, null, "sn DESC") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C37781r.f139459d, null, str, strArr, null, null, "sn DESC"), f139349e);
    }

    /* renamed from: q */
    public void m155353q(String userId, List<Resource> subjectList) throws InterruptedException {
        ArrayList arrayList = new ArrayList();
        Iterator<Resource> it = subjectList.iterator();
        while (it.hasNext()) {
            arrayList.add(m155343r(it.next()));
        }
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        sQLiteDatabaseM163641i.beginTransaction();
        NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C37781r.f139459d, this.f139350b, new String[]{userId});
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C37781r.f139459d, null, (ContentValues) it2.next());
        }
        sQLiteDatabaseM163641i.setTransactionSuccessful();
        sQLiteDatabaseM163641i.endTransaction();
    }

    /* renamed from: s */
    public int m155354s(Resource subject) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        ContentValues contentValuesM155343r = m155343r(subject);
        String str = this.f139351c;
        String[] strArr = {subject.getOwner(), subject.getCataid(), subject.getKey()};
        return !C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C37781r.f139459d, contentValuesM155343r, str, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C37781r.f139459d, contentValuesM155343r, str, strArr);
    }

    public C37769f(Context context) throws SQLException {
        super(context);
        this.f139350b = "user_id = ? ";
        this.f139351c = "user_id = ? AND cata_id = ? AND key = ? ";
        C6761a.m24577f(this.f146790a.m163641i(), new C37781r(), C37781r.f139459d);
    }

    /* renamed from: g */
    public long m155344g(Resource subject) throws InterruptedException {
        ContentValues contentValuesM155343r = m155343r(subject);
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
            return sQLiteDatabaseM163641i.insert(C37781r.f139459d, null, contentValuesM155343r);
        }
        return NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C37781r.f139459d, null, contentValuesM155343r);
    }

    /* renamed from: k */
    public boolean m155348k(String userId, String cataId, String key) {
        if (m155350m(userId, cataId, key) == null) {
            return false;
        }
        return true;
    }
}
