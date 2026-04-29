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
/* renamed from: ml.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C37770g extends C40293l {

    /* renamed from: e */
    public static C37770g f139352e;

    /* renamed from: f */
    public static final InterfaceC6764d<Resource> f139353f = new a();

    /* renamed from: b */
    public String f139354b;

    /* renamed from: c */
    public String f139355c;

    /* renamed from: d */
    public String f139356d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ml.g$a */
    public class a extends AbstractC6762b<Resource> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Resource mo4261a(Cursor cursor) throws SQLiteException {
            Resource resource = new Resource();
            resource.setOwner(m24593h(cursor, "user_id"));
            resource.setCataid(m24593h(cursor, "cata_id"));
            resource.setKey(m24593h(cursor, "key"));
            resource.setContent(m24593h(cursor, "content"));
            resource.setOrder(m24590e(cursor, C37782s.f139476j));
            resource.setCfid(m24590e(cursor, C37782s.f139475i));
            return resource;
        }
    }

    /* renamed from: m */
    public static C37770g m155356m(Context context) {
        if (f139352e == null) {
            f139352e = new C37770g(context.getApplicationContext());
        }
        return f139352e;
    }

    /* renamed from: o */
    private ContentValues m155357o(Resource systemApp) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("user_id", systemApp.getOwner());
        contentValues.put("cata_id", systemApp.getCataid());
        contentValues.put("key", systemApp.getKey());
        contentValues.put("content", systemApp.getContent());
        contentValues.put(C37782s.f139476j, Integer.valueOf(systemApp.getOrder()));
        contentValues.put(C37782s.f139475i, Long.valueOf(systemApp.getCfid()));
        return contentValues;
    }

    /* renamed from: h */
    public void m155359h(List<Resource> courseList) throws InterruptedException {
        ArrayList arrayList = new ArrayList();
        Iterator<Resource> it = courseList.iterator();
        while (it.hasNext()) {
            arrayList.add(m155357o(it.next()));
        }
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        sQLiteDatabaseM163641i.beginTransaction();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C37782s.f139470d, null, (ContentValues) it2.next());
        }
        sQLiteDatabaseM163641i.setTransactionSuccessful();
        sQLiteDatabaseM163641i.endTransaction();
    }

    /* renamed from: i */
    public int m155360i(String userId) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        String str = this.f139354b;
        String[] strArr = {userId};
        return !C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C37782s.f139470d, str, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C37782s.f139470d, str, strArr);
    }

    /* renamed from: j */
    public int m155361j(String userId, String cataId, String key) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        String str = this.f139355c;
        String[] strArr = {userId, cataId, key};
        return !C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C37782s.f139470d, str, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C37782s.f139470d, str, strArr);
    }

    /* renamed from: k */
    public List<Resource> m155362k(String userId) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String str = this.f139354b;
        String[] strArr = {userId};
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C37782s.f139470d, null, str, strArr, null, null, "res_order ASC") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C37782s.f139470d, null, str, strArr, null, null, "res_order ASC"), f139353f);
    }

    /* renamed from: l */
    public List<Resource> m155363l(String userId, String cataId, String cfid) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String str = this.f139356d;
        String[] strArr = {userId, cataId, cfid};
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C37782s.f139470d, null, str, strArr, null, null, "res_order ASC") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C37782s.f139470d, null, str, strArr, null, null, "res_order ASC"), f139353f);
    }

    /* renamed from: n */
    public void m155364n(String userId, List<Resource> systemAppList) throws InterruptedException {
        ArrayList arrayList = new ArrayList();
        Iterator<Resource> it = systemAppList.iterator();
        while (it.hasNext()) {
            arrayList.add(m155357o(it.next()));
        }
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        sQLiteDatabaseM163641i.beginTransaction();
        NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C37782s.f139470d, this.f139354b, new String[]{userId});
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C37782s.f139470d, null, (ContentValues) it2.next());
        }
        sQLiteDatabaseM163641i.setTransactionSuccessful();
        sQLiteDatabaseM163641i.endTransaction();
    }

    /* renamed from: p */
    public int m155365p(Resource systemApp) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        ContentValues contentValuesM155357o = m155357o(systemApp);
        String str = this.f139355c;
        String[] strArr = {systemApp.getOwner(), systemApp.getCataid(), systemApp.getKey()};
        return !C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C37782s.f139470d, contentValuesM155357o, str, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C37782s.f139470d, contentValuesM155357o, str, strArr);
    }

    public C37770g(Context context) throws SQLException {
        super(context);
        this.f139354b = "user_id = ? ";
        this.f139355c = "user_id = ? AND cata_id = ? AND key = ? ";
        this.f139356d = "user_id = ? AND cata_id = ? AND folder_id = ? ";
        C6761a.m24577f(this.f146790a.m163641i(), new C37782s(), C37782s.f139470d);
    }

    /* renamed from: g */
    public long m155358g(Resource systemApp) throws InterruptedException {
        ContentValues contentValuesM155357o = m155357o(systemApp);
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
            return sQLiteDatabaseM163641i.insert(C37782s.f139470d, null, contentValuesM155357o);
        }
        return NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C37782s.f139470d, null, contentValuesM155357o);
    }
}
