package hk;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import androidx.activity.C0264s;
import com.chaoxing.core.dao.AbstractC6762b;
import com.chaoxing.core.dao.InterfaceC6764d;
import com.chaoxing.mobile.notify.bean.NoticeFolderOperInfo;
import com.chaoxing.study.account.AccountManager;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.List;
import tg.C40293l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: hk.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C33656e extends C40293l {

    /* renamed from: b */
    public static C33656e f128549b;

    /* renamed from: c */
    public static final InterfaceC6764d<NoticeFolderOperInfo> f128550c = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: hk.e$a */
    public class a extends AbstractC6762b<NoticeFolderOperInfo> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public NoticeFolderOperInfo mo4261a(Cursor cursor) throws SQLiteException {
            NoticeFolderOperInfo noticeFolderOperInfo = new NoticeFolderOperInfo();
            noticeFolderOperInfo.setId(m24590e(cursor, "id"));
            noticeFolderOperInfo.setStatus(m24590e(cursor, "status"));
            noticeFolderOperInfo.setInsert_time(m24590e(cursor, "insert_time"));
            noticeFolderOperInfo.setPid(m24590e(cursor, "pid"));
            noticeFolderOperInfo.setFolderName(m24593h(cursor, "folderName"));
            noticeFolderOperInfo.setTop(m24590e(cursor, "top"));
            noticeFolderOperInfo.setOrder(m24590e(cursor, "folderOrder"));
            return noticeFolderOperInfo;
        }
    }

    public boolean delete(String id2) {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
                String[] strArr = {AccountManager.m97946E().m97969F().getPuid(), id2};
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C33663l.f128582d, "puid=? and id =?", strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C33663l.f128582d, "puid=? and id =?", strArr)) > 0;
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: n */
    public boolean m136050n(NoticeFolderOperInfo info) {
        synchronized (this) {
            try {
                if (m136044i(info.getId())) {
                    return m136051o(info);
                }
                return m136049m(info);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: g */
    private void m136043g(Cursor cursor) {
        if (cursor != null) {
            cursor.close();
        }
    }

    /* renamed from: i */
    private boolean m136044i(int id2) throws SQLiteException {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid(), id2 + ""};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33663l.f128582d, null, "puid =? and id =?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33663l.f128582d, null, "puid =? and id =?", strArr, null, null, null);
        boolean zExist = exist(cursorQuery);
        m136043g(cursorQuery);
        return zExist;
    }

    /* renamed from: l */
    public static synchronized C33656e m136045l(Context context) {
        try {
            if (f128549b == null) {
                f128549b = new C33656e(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f128549b;
    }

    /* renamed from: h */
    public final ContentValues m136046h(NoticeFolderOperInfo info) {
        ContentValues contentValues = new ContentValues();
        if (info.getInsert_time() <= 0) {
            info.setInsert_time(System.currentTimeMillis());
        }
        contentValues.put("puid", AccountManager.m97946E().m97969F().getPuid());
        contentValues.put("id", Integer.valueOf(info.getId()));
        contentValues.put("status", Integer.valueOf(info.getStatus()));
        contentValues.put("insert_time", Long.valueOf(info.getInsert_time()));
        contentValues.put("pid", Integer.valueOf(info.getPid()));
        contentValues.put("folderName", info.getFolderName());
        contentValues.put("top", Integer.valueOf(info.getTop()));
        contentValues.put("folderOrder", Integer.valueOf(info.getOrder()));
        return contentValues;
    }

    /* renamed from: j */
    public List<NoticeFolderOperInfo> m136047j() throws SQLiteException {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid(), "0"};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33663l.f128582d, null, "puid =? and status !=?", strArr, null, null, "insert_time desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33663l.f128582d, null, "puid =? and status !=?", strArr, null, null, "insert_time desc");
        List<NoticeFolderOperInfo> listQuery = query(cursorQuery, f128550c);
        m136043g(cursorQuery);
        return listQuery;
    }

    /* renamed from: k */
    public NoticeFolderOperInfo m136048k(String id2) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid(), id2 + ""};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33663l.f128582d, null, "puid =? and id =?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33663l.f128582d, null, "puid =? and id =?", strArr, null, null, null);
        NoticeFolderOperInfo noticeFolderOperInfo = (NoticeFolderOperInfo) get(cursorQuery, f128550c);
        m136043g(cursorQuery);
        return noticeFolderOperInfo;
    }

    /* renamed from: m */
    public final boolean m136049m(NoticeFolderOperInfo info) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        ContentValues contentValuesM136046h = m136046h(info);
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(C33663l.f128582d, null, contentValuesM136046h) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C33663l.f128582d, null, contentValuesM136046h)) > 0;
    }

    /* renamed from: o */
    public final boolean m136051o(NoticeFolderOperInfo info) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        ContentValues contentValuesM136046h = m136046h(info);
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid(), info.getId() + ""};
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C33663l.f128582d, contentValuesM136046h, "puid=? and id =?", strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C33663l.f128582d, contentValuesM136046h, "puid=? and id =?", strArr)) > 0;
    }

    public C33656e(Context context) {
        super(context);
    }
}
