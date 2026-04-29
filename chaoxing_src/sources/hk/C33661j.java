package hk;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import androidx.activity.C0264s;
import com.chaoxing.core.dao.AbstractC6762b;
import com.chaoxing.core.dao.InterfaceC6764d;
import com.chaoxing.mobile.notify.bean.NoticePraiseOperInfo;
import com.chaoxing.study.account.AccountManager;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.List;
import tg.C40293l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: hk.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C33661j extends C40293l {

    /* renamed from: b */
    public static C33661j f128565b;

    /* renamed from: c */
    public static final InterfaceC6764d<NoticePraiseOperInfo> f128566c = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: hk.j$a */
    public class a extends AbstractC6762b<NoticePraiseOperInfo> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public NoticePraiseOperInfo mo4261a(Cursor cursor) throws SQLiteException {
            NoticePraiseOperInfo noticePraiseOperInfo = new NoticePraiseOperInfo();
            noticePraiseOperInfo.setInsert_time(m24590e(cursor, "insert_time"));
            noticePraiseOperInfo.setType(m24590e(cursor, "type"));
            noticePraiseOperInfo.setNoticeId(m24590e(cursor, C33668q.f128738h));
            noticePraiseOperInfo.setReplyId(m24590e(cursor, C33668q.f128739i));
            noticePraiseOperInfo.setIsPraise(m24593h(cursor, C33668q.f128740j));
            return noticePraiseOperInfo;
        }
    }

    /* renamed from: l */
    public static synchronized C33661j m136169l(Context context) {
        try {
            if (f128565b == null) {
                f128565b = new C33661j(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f128565b;
    }

    /* renamed from: g */
    public final ContentValues m136170g(NoticePraiseOperInfo info) {
        ContentValues contentValues = new ContentValues();
        if (info.getInsert_time() <= 0) {
            info.setInsert_time(System.currentTimeMillis());
        }
        contentValues.put("puid", AccountManager.m97946E().m97969F().getPuid());
        contentValues.put("insert_time", Long.valueOf(info.getInsert_time()));
        contentValues.put("type", Integer.valueOf(info.getType()));
        contentValues.put(C33668q.f128738h, Integer.valueOf(info.getNoticeId()));
        contentValues.put(C33668q.f128739i, Long.valueOf(info.getReplyId()));
        contentValues.put(C33668q.f128740j, info.getIsPraise());
        return contentValues;
    }

    /* renamed from: h */
    public boolean m136171h(int type, int noticeId, long replyId) {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (type == 0) {
            String[] strArr = {puid, type + "", noticeId + ""};
            return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C33668q.f128734d, "puid=? and type =? and noticeId =?", strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C33668q.f128734d, "puid=? and type =? and noticeId =?", strArr)) > 0;
        }
        String[] strArr2 = {puid, type + "", replyId + ""};
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C33668q.f128734d, "puid=? and type =? and replyId =?", strArr2) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C33668q.f128734d, "puid=? and type =? and replyId =?", strArr2)) > 0;
    }

    /* renamed from: j */
    public List<NoticePraiseOperInfo> m136173j() {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid()};
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33668q.f128734d, null, "puid =?", strArr, null, null, "insert_time desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33668q.f128734d, null, "puid =?", strArr, null, null, "insert_time desc"), f128566c);
    }

    /* renamed from: k */
    public NoticePraiseOperInfo m136174k(int type, int noticeId, long replyId) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (type == 0) {
            String[] strArr = {puid, type + "", noticeId + ""};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33668q.f128734d, null, "puid =? and type =? and noticeId =?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33668q.f128734d, null, "puid =? and type =? and noticeId =?", strArr, null, null, null);
        } else {
            String[] strArr2 = {puid, type + "", replyId + ""};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33668q.f128734d, null, "puid =? and type =? and replyId =?", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33668q.f128734d, null, "puid =? and type =? and replyId =?", strArr2, null, null, null);
        }
        return (NoticePraiseOperInfo) get(cursorQuery, f128566c);
    }

    /* renamed from: m */
    public boolean m136175m(NoticePraiseOperInfo info) {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        ContentValues contentValuesM136170g = m136170g(info);
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(C33668q.f128734d, null, contentValuesM136170g) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C33668q.f128734d, null, contentValuesM136170g)) > 0;
    }

    public C33661j(Context context) {
        super(context);
    }

    /* renamed from: i */
    public boolean m136172i(NoticePraiseOperInfo info) {
        return m136171h(info.getType(), info.getNoticeId(), info.getReplyId());
    }
}
