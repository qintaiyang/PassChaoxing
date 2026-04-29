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
import com.chaoxing.mobile.fanya.model.IClassOption;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.ArrayList;
import java.util.List;
import tg.C40293l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: ml.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C37766c extends C40293l {

    /* renamed from: c */
    public static final InterfaceC6764d<IClassOption> f139337c = new a();

    /* renamed from: b */
    public String f139338b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ml.c$a */
    public class a extends AbstractC6762b<IClassOption> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public IClassOption mo4261a(Cursor cursor) throws SQLiteException {
            IClassOption iClassOption = new IClassOption();
            iClassOption.setUserId(m24593h(cursor, "userId"));
            iClassOption.setInsertTime(m24591f(cursor, "insert_time"));
            iClassOption.setUniqueId(m24593h(cursor, "uniqueId"));
            iClassOption.setLogData(m24593h(cursor, C37765b.f139333g));
            return iClassOption;
        }
    }

    /* renamed from: h */
    public int m155314h(String userId, String uniqueId) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        String str = this.f139338b;
        String[] strArr = {userId, uniqueId};
        return !C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C37765b.f139330d, str, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C37765b.f139330d, str, strArr);
    }

    /* renamed from: i */
    public List<String> m155315i() {
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
                cursorRawQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery("select uniqueId FROM ppt_log GROUP BY uniqueId", null) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, "select uniqueId FROM ppt_log GROUP BY uniqueId", null);
                while (cursorRawQuery != null) {
                    if (!cursorRawQuery.moveToNext()) {
                        break;
                    }
                    arrayList.add(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("uniqueId")));
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                    return arrayList;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            }
            return arrayList;
        } catch (Throwable th2) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th2;
        }
    }

    /* renamed from: j */
    public List<IClassOption> m155316j(String uid, String uniqueId) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
                String str = this.f139338b;
                String[] strArr = {uid, uniqueId};
                cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C37765b.f139330d, null, str, strArr, null, null, "insert_time ASC") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C37765b.f139330d, null, str, strArr, null, null, "insert_time ASC");
                while (cursorQuery != null) {
                    if (!cursorQuery.moveToNext()) {
                        break;
                    }
                    arrayList.add(f139337c.mo4261a(cursorQuery));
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

    /* renamed from: k */
    public ContentValues m155317k(IClassOption classOptionLog) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("userId", classOptionLog.getUserId());
        contentValues.put("uniqueId", classOptionLog.getUniqueId());
        contentValues.put(C37765b.f139333g, classOptionLog.getLogData());
        contentValues.put("insert_time", Long.valueOf(classOptionLog.getInsertTime()));
        return contentValues;
    }

    public C37766c(Context context) throws SQLException {
        super(context);
        this.f139338b = "userId = ? AND uniqueId = ? ";
        C6761a.m24577f(this.f146790a.m163641i(), new C37765b(), C37765b.f139330d);
    }

    /* renamed from: g */
    public long m155313g(IClassOption tpptLog) throws InterruptedException {
        ContentValues contentValuesM155317k = m155317k(tpptLog);
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
            return sQLiteDatabaseM163641i.insert(C37765b.f139330d, null, contentValuesM155317k);
        }
        return NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C37765b.f139330d, null, contentValuesM155317k);
    }
}
