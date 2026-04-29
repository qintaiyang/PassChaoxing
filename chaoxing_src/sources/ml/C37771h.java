package ml;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import androidx.activity.C0264s;
import androidx.annotation.NonNull;
import com.chaoxing.core.dao.AbstractC6762b;
import com.chaoxing.core.dao.C6761a;
import com.chaoxing.core.dao.InterfaceC6764d;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import tg.C40293l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: ml.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C37771h extends C40293l {

    /* renamed from: b */
    public static C37771h f139357b;

    /* renamed from: c */
    public static final InterfaceC6764d<ResourceLog> f139358c = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ml.h$a */
    public class a extends AbstractC6762b<ResourceLog> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public ResourceLog mo4261a(Cursor cursor) throws SQLiteException {
            ResourceLog resourceLog = new ResourceLog();
            resourceLog.setUserId(m24593h(cursor, "user_id"));
            resourceLog.setCataid(m24593h(cursor, "cataid"));
            resourceLog.setKey(m24593h(cursor, "resource_key"));
            resourceLog.setResourceJson(m24593h(cursor, "resource_json"));
            resourceLog.setUpdateTime(m24591f(cursor, "update_time"));
            resourceLog.setTopSign(m24590e(cursor, "top_sign"));
            resourceLog.setOrderNumber(m24590e(cursor, "order_number"));
            resourceLog.setRecordCount(m24590e(cursor, "record_count"));
            resourceLog.setShowInHp(m24590e(cursor, C37775l.f139389n));
            resourceLog.setSpeTop(m24590e(cursor, C37775l.f139390o));
            return resourceLog;
        }
    }

    /* renamed from: z */
    public static C37771h m155367z(Context context) {
        if (f139357b == null) {
            f139357b = new C37771h(context.getApplicationContext());
        }
        return f139357b;
    }

    /* renamed from: A */
    public int m155368A(String str, int i11) throws Throwable {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String str2 = "SELECT * FROM " + m155369B() + " WHERE " + m155374G() + " ORDER BY order_number ASC LIMIT 1";
        Cursor cursor = null;
        resourceLogMo4261a = null;
        ResourceLog resourceLogMo4261a = null;
        try {
            String[] strArr = {str, i11 + ""};
            Cursor cursorRawQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery(str2, strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, str2, strArr);
            if (cursorRawQuery != null) {
                try {
                    if (cursorRawQuery.moveToNext()) {
                        resourceLogMo4261a = f139358c.mo4261a(cursorRawQuery);
                    }
                } catch (Throwable th2) {
                    cursor = cursorRawQuery;
                    th = th2;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            if (resourceLogMo4261a != null) {
                return resourceLogMo4261a.getOrderNumber() - 1;
            }
            return 0;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: C */
    public boolean m155370C() {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {C37775l.f139380e};
        Cursor cursorRawQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery("SELECT name FROM sqlite_master where type='table' and name = ?  LIMIT 1", strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, "SELECT name FROM sqlite_master where type='table' and name = ?  LIMIT 1", strArr);
        int count = cursorRawQuery.getCount();
        cursorRawQuery.close();
        return count == 1;
    }

    /* renamed from: D */
    public int m155371D(ResourceLog resourceLog) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        ContentValues contentValuesM155381k = m155381k(resourceLog);
        String strM155369B = m155369B();
        String strM155373F = m155373F();
        String[] strArr = {resourceLog.getUserId(), resourceLog.getCataid(), resourceLog.getKey()};
        return !C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(strM155369B, contentValuesM155381k, strM155373F, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, strM155369B, contentValuesM155381k, strM155373F, strArr);
    }

    /* renamed from: E */
    public String m155372E() {
        return "user_id = ? ";
    }

    /* renamed from: F */
    public String m155373F() {
        return "user_id = ? AND cataid = ? AND resource_key = ? ";
    }

    /* renamed from: G */
    public String m155374G() {
        return "user_id = ? AND top_sign = ? ";
    }

    /* renamed from: H */
    public String m155375H() {
        return "user_id = ? AND top_sign > 0 ";
    }

    /* renamed from: I */
    public String m155376I() {
        return "user_id = ? AND cataid = ?";
    }

    /* renamed from: g */
    public long m155377g(ResourceLog log) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        ContentValues contentValuesM155381k = m155381k(log);
        String strM155369B = m155369B();
        return !C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(strM155369B, null, contentValuesM155381k) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, strM155369B, null, contentValuesM155381k);
    }

    /* renamed from: h */
    public void m155378h(List<ResourceLog> logList) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        sQLiteDatabaseM163641i.beginTransaction();
        try {
            try {
                Iterator<ResourceLog> it = logList.iterator();
                while (it.hasNext()) {
                    NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, m155369B(), null, m155381k(it.next()));
                }
                sQLiteDatabaseM163641i.setTransactionSuccessful();
                sQLiteDatabaseM163641i.endTransaction();
            } catch (Exception e11) {
                e11.printStackTrace();
                sQLiteDatabaseM163641i.endTransaction();
            }
        } catch (Throwable th2) {
            sQLiteDatabaseM163641i.endTransaction();
            throw th2;
        }
    }

    /* renamed from: i */
    public void m155379i() {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {"100000024"};
        if (C0264s.m968a(sQLiteDatabaseM163640h)) {
            NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163640h, C37775l.f139379d, "cataid = ? ", strArr);
        } else {
            sQLiteDatabaseM163640h.delete(C37775l.f139379d, "cataid = ? ", strArr);
        }
    }

    /* renamed from: k */
    public final ContentValues m155381k(ResourceLog log) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("user_id", log.getUserId());
        contentValues.put("cataid", log.getCataid());
        contentValues.put("resource_key", log.getKey());
        contentValues.put("resource_json", log.getResourceJson());
        contentValues.put("update_time", Long.valueOf(log.getUpdateTime()));
        contentValues.put("top_sign", Integer.valueOf(log.getTopSign()));
        contentValues.put("order_number", Integer.valueOf(log.getOrderNumber()));
        contentValues.put("record_count", Integer.valueOf(log.getRecordCount()));
        contentValues.put(C37775l.f139389n, Integer.valueOf(log.getShowInHp()));
        contentValues.put(C37775l.f139390o, Integer.valueOf(log.getSpeTop()));
        return contentValues;
    }

    /* renamed from: l */
    public int m155382l(String userId, String cataid, String key) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        String strM155369B = m155369B();
        String strM155373F = m155373F();
        String[] strArr = {userId, cataid, key};
        return !C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(strM155369B, strM155373F, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, strM155369B, strM155373F, strArr);
    }

    /* renamed from: m */
    public int m155383m(String userId) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        String strM155369B = m155369B();
        String strM155372E = m155372E();
        String[] strArr = {userId};
        return !C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(strM155369B, strM155372E, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, strM155369B, strM155372E, strArr);
    }

    /* renamed from: n */
    public boolean m155384n(String userId, List<ResourceLog> delList) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        sQLiteDatabaseM163641i.beginTransaction();
        try {
            for (ResourceLog resourceLog : delList) {
                NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, m155369B(), m155373F(), new String[]{userId, resourceLog.getCataid(), resourceLog.getKey()});
            }
            sQLiteDatabaseM163641i.setTransactionSuccessful();
            sQLiteDatabaseM163641i.endTransaction();
            return true;
        } catch (Throwable th2) {
            try {
                th2.printStackTrace();
                sQLiteDatabaseM163641i.endTransaction();
                return false;
            } catch (Throwable th3) {
                sQLiteDatabaseM163641i.endTransaction();
                throw th3;
            }
        }
    }

    /* renamed from: o */
    public int m155385o(String userId) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        String strM155369B = m155369B();
        String strM155374G = m155374G();
        String[] strArr = {userId, "0"};
        return !C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(strM155369B, strM155374G, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, strM155369B, strM155374G, strArr);
    }

    /* renamed from: p */
    public void m155386p() throws SQLException {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        if (C0264s.m968a(sQLiteDatabaseM163640h)) {
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseM163640h, "DELETE FROM tb_new_resource_log");
        } else {
            sQLiteDatabaseM163640h.execSQL("DELETE FROM tb_new_resource_log");
        }
    }

    /* renamed from: q */
    public int m155387q(String userId) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        String strM155369B = m155369B();
        String strM155375H = m155375H();
        String[] strArr = {userId};
        return !C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(strM155369B, strM155375H, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, strM155369B, strM155375H, strArr);
    }

    /* renamed from: r */
    public void m155388r() throws SQLException {
        try {
            SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
            if (C0264s.m968a(sQLiteDatabaseM163640h)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseM163640h, "DROP TABLE tb_resource_log");
            } else {
                sQLiteDatabaseM163640h.execSQL("DROP TABLE tb_resource_log");
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: s */
    public List<ResourceLog> m155389s() {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = new String[0];
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery("SELECT * FROM tb_resource_log ORDER BY order_number ASC", strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, "SELECT * FROM tb_resource_log ORDER BY order_number ASC", strArr), f139358c);
    }

    /* renamed from: t */
    public ResourceLog m155390t(String str, String str2, String str3) throws Throwable {
        Throwable th2;
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        Cursor cursor = null;
        resourceLogMo4261a = null;
        ResourceLog resourceLogMo4261a = null;
        try {
            String strM155369B = m155369B();
            String strM155373F = m155373F();
            String[] strArr = {str, str2, str3};
            Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(strM155369B, null, strM155373F, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, strM155369B, null, strM155373F, strArr, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToNext()) {
                        resourceLogMo4261a = f139358c.mo4261a(cursorQuery);
                    }
                } catch (Throwable th3) {
                    cursor = cursorQuery;
                    th2 = th3;
                    if (cursor == null) {
                        throw th2;
                    }
                    cursor.close();
                    throw th2;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return resourceLogMo4261a;
        } catch (Throwable th4) {
            th2 = th4;
        }
    }

    /* renamed from: u */
    public List<ResourceLog> m155391u(String userId, String cataId) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String strM155369B = m155369B();
        String strM155376I = m155376I();
        String[] strArr = {userId, cataId};
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(strM155369B, null, strM155376I, strArr, null, null, "update_time DESC") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, strM155369B, null, strM155376I, strArr, null, null, "update_time DESC"), f139358c);
    }

    /* renamed from: v */
    public List<ResourceLog> m155392v(String userId) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String str = "SELECT * FROM " + m155369B() + " WHERE " + m155372E() + " ORDER BY update_time DESC ";
        String[] strArr = {userId};
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery(str, strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, str, strArr), f139358c);
    }

    /* renamed from: w */
    public List<ResourceLog> m155393w(String userId, int limitCount) {
        String str;
        if (limitCount > 0) {
            str = " LIMIT " + limitCount;
        } else {
            str = "";
        }
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String str2 = "SELECT * FROM " + m155369B() + " WHERE " + m155374G() + " ORDER BY order_number ASC " + str;
        String[] strArr = {userId, "0"};
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery(str2, strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, str2, strArr), f139358c);
    }

    /* renamed from: x */
    public List<ResourceLog> m155394x(String userId, int limitCount) {
        String str;
        if (limitCount > 0) {
            str = " LIMIT " + limitCount;
        } else {
            str = "";
        }
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String str2 = "SELECT * FROM " + m155369B() + " WHERE " + m155375H() + " ORDER BY order_number ASC " + str;
        String[] strArr = {userId};
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery(str2, strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, str2, strArr), f139358c);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0069  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Integer m155395y(String userId) throws Throwable {
        ResourceLog resourceLogMo4261a;
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String str = "SELECT * FROM " + m155369B() + " WHERE " + m155374G() + " ORDER BY order_number ASC LIMIT 1";
        Cursor cursor = null;
        try {
            String[] strArr = {userId, "1"};
            Cursor cursorRawQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery(str, strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, str, strArr);
            if (cursorRawQuery != null) {
                try {
                    resourceLogMo4261a = cursorRawQuery.moveToNext() ? f139358c.mo4261a(cursorRawQuery) : null;
                } catch (Throwable th2) {
                    cursor = cursorRawQuery;
                    th = th2;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            if (resourceLogMo4261a != null) {
                return Integer.valueOf(resourceLogMo4261a.getOrderNumber());
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public C37771h(Context context) throws SQLException {
        super(context);
        C6761a.m24577f(this.f146790a.m163641i(), new C37775l(), C37775l.f139379d);
    }

    @NonNull
    /* renamed from: B */
    public final String m155369B() {
        if (m155370C()) {
            return C37775l.f139380e;
        }
        return C37775l.f139379d;
    }

    /* renamed from: j */
    public void m155380j(String userId, int maxSize) throws InterruptedException, SQLException {
        Cursor cursorRawQuery;
        String strM155369B = m155369B();
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        String str = "SELECT * FROM " + m155369B() + " WHERE " + m155374G() + " ORDER BY order_number ASC";
        String[] strArr = {userId, "0"};
        if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
            cursorRawQuery = sQLiteDatabaseM163641i.rawQuery(str, strArr);
        } else {
            cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163641i, str, strArr);
        }
        if (cursorRawQuery.getCount() <= maxSize) {
            cursorRawQuery.close();
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; cursorRawQuery.moveToNext() && i11 < maxSize; i11++) {
            arrayList.add(f139358c.mo4261a(cursorRawQuery));
        }
        cursorRawQuery.close();
        String str2 = "DELETE FROM " + strM155369B + " WHERE " + m155374G();
        String[] strArr2 = {userId, "0"};
        if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
            sQLiteDatabaseM163641i.execSQL(str2, strArr2);
        } else {
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseM163641i, str2, strArr2);
        }
        try {
            try {
                sQLiteDatabaseM163641i.beginTransaction();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, strM155369B, null, m155381k((ResourceLog) it.next()));
                }
                sQLiteDatabaseM163641i.setTransactionSuccessful();
                sQLiteDatabaseM163641i.endTransaction();
            } catch (Exception e11) {
                e11.printStackTrace();
                sQLiteDatabaseM163641i.endTransaction();
            }
        } catch (Throwable th2) {
            sQLiteDatabaseM163641i.endTransaction();
            throw th2;
        }
    }
}
