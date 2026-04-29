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
import com.chaoxing.mobile.resource.home.HomeResource;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.Iterator;
import java.util.List;
import tg.C40293l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: ml.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C37764a extends C40293l {

    /* renamed from: b */
    public static final InterfaceC6764d<HomeResource> f139329b = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ml.a$a */
    public class a extends AbstractC6762b<HomeResource> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public HomeResource mo4261a(Cursor cursor) throws SQLiteException {
            HomeResource homeResource = new HomeResource();
            homeResource.setUserId(m24593h(cursor, "user_id"));
            homeResource.setCataid(m24593h(cursor, "cataid"));
            homeResource.setKey(m24593h(cursor, "resource_key"));
            homeResource.setResourceJson(m24593h(cursor, "resource_json"));
            homeResource.setUpdateTime(m24591f(cursor, "update_time"));
            homeResource.setTopSign(m24590e(cursor, "top_sign"));
            homeResource.setOrderNumber(m24590e(cursor, "order_number"));
            homeResource.setRecordCount(m24590e(cursor, "record_count"));
            return homeResource;
        }
    }

    /* renamed from: g */
    public long m155301g(HomeResource resource) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        ContentValues contentValuesM155302h = m155302h(resource);
        return !C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(C37779p.f139434d, null, contentValuesM155302h) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C37779p.f139434d, null, contentValuesM155302h);
    }

    /* renamed from: h */
    public final ContentValues m155302h(HomeResource resource) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("user_id", resource.getUserId());
        contentValues.put("cataid", resource.getCataid());
        contentValues.put("resource_key", resource.getKey());
        contentValues.put("resource_json", resource.getResourceJson());
        contentValues.put("update_time", Long.valueOf(resource.getUpdateTime()));
        contentValues.put("top_sign", Integer.valueOf(resource.getTopSign()));
        contentValues.put("order_number", Integer.valueOf(resource.getOrderNumber()));
        contentValues.put("record_count", Integer.valueOf(resource.getRecordCount()));
        return contentValues;
    }

    /* renamed from: i */
    public int m155303i(String userId) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        String strM155310p = m155310p();
        String[] strArr = {userId};
        return !C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C37779p.f139434d, strM155310p, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C37779p.f139434d, strM155310p, strArr);
    }

    /* renamed from: j */
    public int m155304j(String userId, String cataid, String key) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        String strM155311q = m155311q();
        String[] strArr = {userId, cataid, key};
        return !C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C37779p.f139434d, strM155311q, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C37779p.f139434d, strM155311q, strArr);
    }

    /* renamed from: k */
    public boolean m155305k(String userId, String cataid, String key) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String strM155311q = m155311q();
        String[] strArr = {userId, cataid, key};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C37779p.f139434d, null, strM155311q, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C37779p.f139434d, null, strM155311q, strArr, null, null, null);
        boolean zMoveToNext = cursorQuery.moveToNext();
        cursorQuery.close();
        return zMoveToNext;
    }

    /* renamed from: l */
    public HomeResource m155306l(String userId, String cataid, String key) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String strM155311q = m155311q();
        String[] strArr = {userId, cataid, key};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C37779p.f139434d, null, strM155311q, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C37779p.f139434d, null, strM155311q, strArr, null, null, null);
        HomeResource homeResourceMo4261a = cursorQuery.moveToNext() ? f139329b.mo4261a(cursorQuery) : null;
        cursorQuery.close();
        return homeResourceMo4261a;
    }

    /* renamed from: m */
    public List<HomeResource> m155307m(String userId) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String str = "SELECT * FROM tb_home_resource WHERE " + m155310p() + " ORDER BY update_time DESC";
        String[] strArr = {userId};
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery(str, strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, str, strArr), f139329b);
    }

    /* renamed from: n */
    public void m155308n(String userId, List<HomeResource> resourceList) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        sQLiteDatabaseM163641i.beginTransaction();
        NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C37779p.f139434d, m155310p(), new String[]{userId});
        Iterator<HomeResource> it = resourceList.iterator();
        while (it.hasNext()) {
            NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C37779p.f139434d, null, m155302h(it.next()));
        }
        sQLiteDatabaseM163641i.setTransactionSuccessful();
        sQLiteDatabaseM163641i.endTransaction();
    }

    /* renamed from: o */
    public int m155309o(HomeResource resource) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        ContentValues contentValuesM155302h = m155302h(resource);
        String strM155311q = m155311q();
        String[] strArr = {resource.getUserId(), resource.getCataid(), resource.getKey()};
        return !C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C37779p.f139434d, contentValuesM155302h, strM155311q, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C37779p.f139434d, contentValuesM155302h, strM155311q, strArr);
    }

    /* renamed from: p */
    public String m155310p() {
        return "user_id = ? ";
    }

    /* renamed from: q */
    public String m155311q() {
        return "user_id = ? AND cataid = ? AND resource_key = ? ";
    }

    public C37764a(Context context) throws SQLException {
        super(context);
        C6761a.m24577f(this.f146790a.m163641i(), new C37779p(), C37779p.f139434d);
    }
}
