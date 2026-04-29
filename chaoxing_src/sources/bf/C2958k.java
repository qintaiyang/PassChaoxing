package bf;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import androidx.activity.C0264s;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.dao.AbstractC6762b;
import com.chaoxing.core.dao.C6761a;
import com.chaoxing.core.dao.InterfaceC6764d;
import com.chaoxing.mobile.chat.bean.TopBean;
import com.chaoxing.study.account.AccountManager;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.Iterator;
import java.util.List;
import tg.C40296o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: bf.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C2958k extends C40296o {

    /* renamed from: b */
    public static final String f3043b = "SqliteConversationTopDao";

    /* renamed from: c */
    public static C2958k f3044c;

    /* renamed from: d */
    public static final InterfaceC6764d<TopBean> f3045d = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: bf.k$a */
    public class a extends AbstractC6762b<TopBean> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public TopBean mo4261a(Cursor cursor) throws SQLiteException {
            TopBean topBean = new TopBean();
            topBean.setId(m24590e(cursor, "id"));
            topBean.setType(m24590e(cursor, "type"));
            topBean.setSessionId(m24593h(cursor, C2967t.f3098i));
            topBean.setPuid(m24593h(cursor, "puid"));
            topBean.setSync(m24590e(cursor, "sync"));
            topBean.setOperateType(m24590e(cursor, C2967t.f3099j));
            return topBean;
        }
    }

    /* renamed from: i */
    public boolean m4311i() {
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146793a.m163641i();
                String[] strArr = {AccountManager.m97946E().m97969F().getPuid()};
                if (C0264s.m968a(sQLiteDatabaseM163641i)) {
                    NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C2967t.f3093d, "puid =? ", strArr);
                } else {
                    sQLiteDatabaseM163641i.delete(C2967t.f3093d, "puid =? ", strArr);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    /* renamed from: j */
    public boolean m4312j(List<TopBean> beans) {
        boolean z11 = false;
        if (beans == null) {
            return false;
        }
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146793a.m163641i();
                sQLiteDatabaseM163641i.beginTransaction();
                Iterator<TopBean> it = beans.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z11 = true;
                        break;
                    }
                    TopBean next = it.next();
                    if (NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C2967t.f3093d, m4308q(), new String[]{next.getSessionId(), next.getType() + ""}) <= 0) {
                        break;
                    }
                }
                if (z11) {
                    sQLiteDatabaseM163641i.setTransactionSuccessful();
                }
                sQLiteDatabaseM163641i.endTransaction();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z11;
    }

    /* renamed from: r */
    public boolean m4317r(String puid, TopBean topBean) {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146793a.m163641i();
                topBean.setPuid(puid);
                ContentValues contentValuesM4309g = m4309g(topBean);
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.replace(C2967t.f3093d, null, contentValuesM4309g) : NBSSQLiteInstrumentation.replace(sQLiteDatabaseM163641i, C2967t.f3093d, null, contentValuesM4309g)) > 0;
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: u */
    public boolean m4320u(String puid, TopBean topBean) {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146793a.m163641i();
                ContentValues contentValuesM4309g = m4309g(topBean);
                String strM4308q = m4308q();
                String[] strArr = {topBean.getSessionId(), topBean.getType() + ""};
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C2967t.f3093d, contentValuesM4309g, strM4308q, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C2967t.f3093d, contentValuesM4309g, strM4308q, strArr)) > 0;
            } finally {
            }
        }
        return z11;
    }

    public C2958k(Context context) throws SQLException {
        super(context);
        try {
            SQLiteDatabase sQLiteDatabaseM163641i = this.f146793a.m163641i();
            if (C6761a.m24584m(sQLiteDatabaseM163641i, C2967t.f3093d)) {
                C6761a.m24574c(sQLiteDatabaseM163641i, new C2967t(), C2967t.f3093d);
            } else {
                String str = String.format("CREATE TABLE IF NOT EXISTS '%s' (%s)", C2967t.f3093d, "id INTEGER PRIMARY KEY AUTOINCREMENT, " + C6761a.m24579h(new C2967t()));
                if (C0264s.m968a(sQLiteDatabaseM163641i)) {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseM163641i, str);
                } else {
                    sQLiteDatabaseM163641i.execSQL(str);
                }
            }
            String strM4319t = m4319t();
            if (C0264s.m968a(sQLiteDatabaseM163641i)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseM163641i, strM4319t);
            } else {
                sQLiteDatabaseM163641i.execSQL(strM4319t);
            }
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e(f3043b, "error", e11);
        }
    }

    /* renamed from: o */
    public static synchronized C2958k m4306o(Context context) {
        try {
            if (f3044c == null) {
                f3044c = new C2958k(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f3044c;
    }

    /* renamed from: p */
    private String m4307p() {
        return C2967t.f3093d;
    }

    /* renamed from: g */
    public final ContentValues m4309g(TopBean sortBean) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("puid", sortBean.getPuid());
        contentValues.put(C2967t.f3098i, sortBean.getSessionId());
        contentValues.put(C2967t.f3099j, Integer.valueOf(sortBean.getOperateType()));
        contentValues.put("sort", Integer.valueOf(sortBean.getSort()));
        contentValues.put("type", Integer.valueOf(sortBean.getType()));
        contentValues.put("sync", Integer.valueOf(sortBean.getSync()));
        contentValues.put("insertTime", Long.valueOf(sortBean.getInsertTime()));
        return contentValues;
    }

    /* renamed from: h */
    public boolean m4310h(TopBean bean) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146793a.m163641i();
        String strM4308q = m4308q();
        String[] strArr = {bean.getSessionId(), bean.getType() + ""};
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C2967t.f3093d, strM4308q, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C2967t.f3093d, strM4308q, strArr)) > 0;
    }

    /* renamed from: m */
    public List<TopBean> m4315m(String puid) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146793a.m163640h();
        String[] strArr = {puid, "0"};
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C2967t.f3093d, null, "puid = ? and sync is null or sync = ?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C2967t.f3093d, null, "puid = ? and sync is null or sync = ?", strArr, null, null, null), f3045d);
    }

    /* renamed from: n */
    public TopBean m4316n(String id2, String type) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146793a.m163640h();
        String strM4308q = m4308q();
        String[] strArr = {id2, type};
        return (TopBean) get(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C2967t.f3093d, null, strM4308q, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C2967t.f3093d, null, strM4308q, strArr, null, null, null), f3045d);
    }

    /* renamed from: t */
    public String m4319t() {
        return "create unique index if not exists INDEX_ID on conversation_top(puid,sessionId,type)";
    }

    /* renamed from: q */
    private String m4308q() {
        return "sessionId = ? and puid = " + AccountManager.m97946E().m97969F().getPuid() + " and type = ?";
    }

    /* renamed from: k */
    public boolean m4313k(String id2, String type) {
        Cursor cursorQuery;
        if (TextUtils.isEmpty(id2)) {
            return false;
        }
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146793a.m163640h();
        String strM4307p = m4307p();
        String strM4308q = m4308q();
        String[] strArr = {id2, type};
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            cursorQuery = sQLiteDatabaseM163640h.query(strM4307p, null, strM4308q, strArr, null, null, null);
        } else {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, strM4307p, null, strM4308q, strArr, null, null, null);
        }
        return exist(cursorQuery);
    }

    /* renamed from: l */
    public List<TopBean> m4314l() {
        Cursor cursorQuery;
        String puid = AccountManager.m97946E().m97969F().getPuid();
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146793a.m163640h();
        String[] strArr = {puid};
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            cursorQuery = sQLiteDatabaseM163640h.query(C2967t.f3093d, null, "puid = ? and operateType = 1", strArr, null, null, null);
        } else {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C2967t.f3093d, null, "puid = ? and operateType = 1", strArr, null, null, null);
        }
        return query(cursorQuery, f3045d);
    }

    /* renamed from: s */
    public boolean m4318s(String puid, TopBean topBean) {
        if (m4313k(topBean.getSessionId(), topBean.getType() + "")) {
            return m4320u(puid, topBean);
        }
        return m4317r(puid, topBean);
    }

    /* renamed from: v */
    public boolean m4321v(String puid, List<TopBean> data) {
        boolean z11 = false;
        if (TextUtils.isEmpty(puid) || data == null) {
            return false;
        }
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146793a.m163641i();
                sQLiteDatabaseM163641i.beginTransaction();
                Iterator<TopBean> it = data.iterator();
                while (true) {
                    if (it.hasNext()) {
                        TopBean next = it.next();
                        next.setPuid(puid);
                        if (NBSSQLiteInstrumentation.replace(sQLiteDatabaseM163641i, C2967t.f3093d, null, m4309g(next)) <= 0) {
                            break;
                        }
                    } else {
                        z11 = true;
                        break;
                    }
                }
                if (z11) {
                    sQLiteDatabaseM163641i.setTransactionSuccessful();
                }
                sQLiteDatabaseM163641i.endTransaction();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z11;
    }
}
