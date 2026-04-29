package hk;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import androidx.activity.C0264s;
import com.chaoxing.core.dao.AbstractC6762b;
import com.chaoxing.core.dao.InterfaceC6764d;
import com.chaoxing.mobile.notify.bean.NoticeOperInfo;
import com.chaoxing.study.account.AccountManager;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.List;
import tg.C40293l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: hk.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C33660i extends C40293l {

    /* renamed from: b */
    public static C33660i f128563b;

    /* renamed from: c */
    public static final InterfaceC6764d<NoticeOperInfo> f128564c = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: hk.i$a */
    public class a extends AbstractC6762b<NoticeOperInfo> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public NoticeOperInfo mo4261a(Cursor cursor) throws SQLiteException {
            NoticeOperInfo noticeOperInfo = new NoticeOperInfo();
            noticeOperInfo.setId(m24590e(cursor, "id"));
            noticeOperInfo.setStatus(m24590e(cursor, "status"));
            noticeOperInfo.setInsert_time(m24590e(cursor, "insert_time"));
            noticeOperInfo.setIdCode(m24593h(cursor, "sid"));
            noticeOperInfo.setTop(m24590e(cursor, "top"));
            noticeOperInfo.setIsread(m24590e(cursor, "isread"));
            noticeOperInfo.setFolderId(m24590e(cursor, "folderId"));
            noticeOperInfo.setSendTag(m24590e(cursor, "sendTag"));
            noticeOperInfo.setRedDot(m24590e(cursor, "redDot"));
            noticeOperInfo.setFoldId(m24591f(cursor, "foldId"));
            noticeOperInfo.setFoldTag(m24590e(cursor, "foldTag"));
            return noticeOperInfo;
        }
    }

    public boolean delete(String id2) {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
                String[] strArr = {AccountManager.m97946E().m97969F().getPuid(), id2};
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C33667p.f128719d, "puid=? and id =?", strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C33667p.f128719d, "puid=? and id =?", strArr)) > 0;
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: n */
    public boolean m136166n(NoticeOperInfo info) {
        synchronized (this) {
            try {
                if (m136160i(info.getId())) {
                    return m136167o(info);
                }
                return m136165m(info);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: g */
    private void m136159g(Cursor cursor) {
        if (cursor != null) {
            cursor.close();
        }
    }

    /* renamed from: i */
    private boolean m136160i(int id2) throws SQLiteException {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid(), id2 + ""};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33667p.f128719d, null, "puid =? and id =?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33667p.f128719d, null, "puid =? and id =?", strArr, null, null, null);
        boolean zExist = exist(cursorQuery);
        m136159g(cursorQuery);
        return zExist;
    }

    /* renamed from: l */
    public static synchronized C33660i m136161l(Context context) {
        try {
            if (f128563b == null) {
                f128563b = new C33660i(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f128563b;
    }

    /* renamed from: h */
    public final ContentValues m136162h(NoticeOperInfo info) {
        ContentValues contentValues = new ContentValues();
        if (info.getInsert_time() <= 0) {
            info.setInsert_time(System.currentTimeMillis());
        }
        contentValues.put("puid", AccountManager.m97946E().m97969F().getPuid());
        contentValues.put("id", Integer.valueOf(info.getId()));
        contentValues.put("status", Integer.valueOf(info.getStatus()));
        contentValues.put("insert_time", Long.valueOf(info.getInsert_time()));
        contentValues.put("sid", info.getIdCode());
        contentValues.put("top", Integer.valueOf(info.getTop()));
        contentValues.put("isread", Integer.valueOf(info.getIsread()));
        contentValues.put("folderId", Integer.valueOf(info.getFolderId()));
        contentValues.put("sendTag", Integer.valueOf(info.getSendTag()));
        contentValues.put("redDot", Integer.valueOf(info.getRedDot()));
        contentValues.put("foldId", Long.valueOf(info.getFoldId()));
        contentValues.put("foldTag", Integer.valueOf(info.getFoldTag()));
        return contentValues;
    }

    /* renamed from: j */
    public List<NoticeOperInfo> m136163j() throws SQLiteException {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid(), "0"};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33667p.f128719d, null, "puid =? and status !=?", strArr, null, null, "insert_time desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33667p.f128719d, null, "puid =? and status !=?", strArr, null, null, "insert_time desc");
        List<NoticeOperInfo> listQuery = query(cursorQuery, f128564c);
        m136159g(cursorQuery);
        return listQuery;
    }

    /* renamed from: k */
    public NoticeOperInfo m136164k(String id2) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid(), id2 + ""};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33667p.f128719d, null, "puid =? and id =?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33667p.f128719d, null, "puid =? and id =?", strArr, null, null, null);
        NoticeOperInfo noticeOperInfo = (NoticeOperInfo) get(cursorQuery, f128564c);
        m136159g(cursorQuery);
        return noticeOperInfo;
    }

    /* renamed from: m */
    public final boolean m136165m(NoticeOperInfo info) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        ContentValues contentValuesM136162h = m136162h(info);
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(C33667p.f128719d, null, contentValuesM136162h) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C33667p.f128719d, null, contentValuesM136162h)) > 0;
    }

    /* renamed from: o */
    public final boolean m136167o(NoticeOperInfo info) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        ContentValues contentValuesM136162h = m136162h(info);
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid(), info.getId() + ""};
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C33667p.f128719d, contentValuesM136162h, "puid=? and id =?", strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C33667p.f128719d, contentValuesM136162h, "puid=? and id =?", strArr)) > 0;
    }

    public C33660i(Context context) {
        super(context);
    }
}
