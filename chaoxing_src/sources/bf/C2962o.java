package bf;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import androidx.activity.C0264s;
import com.chaoxing.core.dao.AbstractC6762b;
import com.chaoxing.core.dao.InterfaceC6764d;
import com.chaoxing.study.account.AccountManager;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import p811oe.C38140a;
import tg.C40294m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: bf.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C2962o extends C40294m {

    /* renamed from: b */
    public static C2962o f3055b;

    /* renamed from: c */
    public static final InterfaceC6764d<C38140a> f3056c = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: bf.o$a */
    public class a extends AbstractC6762b<C38140a> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public C38140a mo4261a(Cursor cursor) throws SQLiteException {
            C38140a c38140a = new C38140a();
            c38140a.m157016c(m24593h(cursor, "id"));
            c38140a.m157017d(m24590e(cursor, "status"));
            return c38140a;
        }
    }

    /* renamed from: h */
    public boolean m4372h() {
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146791a.m163641i();
                if (C0264s.m968a(sQLiteDatabaseM163641i)) {
                    NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C2971x.f3136d, null, null);
                } else {
                    sQLiteDatabaseM163641i.delete(C2971x.f3136d, null, null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    /* renamed from: m */
    public boolean m4374m(C38140a redPacketStatus) {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146791a.m163641i();
                ContentValues contentValuesM4371g = m4371g(redPacketStatus);
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(C2971x.f3136d, null, contentValuesM4371g) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C2971x.f3136d, null, contentValuesM4371g)) > 0;
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: p */
    public boolean m4377p(C38140a redPacketStatus) {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146791a.m163641i();
                ContentValues contentValuesM4371g = m4371g(redPacketStatus);
                String strM4370l = m4370l();
                String[] strArr = {AccountManager.m97946E().m97969F().getPuid(), redPacketStatus.m157014a()};
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C2971x.f3136d, contentValuesM4371g, strM4370l, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C2971x.f3136d, contentValuesM4371g, strM4370l, strArr)) > 0;
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: j */
    public static synchronized C2962o m4368j(Context context) {
        try {
            if (f3055b == null) {
                f3055b = new C2962o(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f3055b;
    }

    /* renamed from: k */
    private String m4369k() {
        return C2971x.f3136d;
    }

    /* renamed from: l */
    private String m4370l() {
        return "puid = ?  and id = ?";
    }

    /* renamed from: g */
    public final ContentValues m4371g(C38140a redPacketStatus) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("puid", AccountManager.m97946E().m97969F().getPuid());
        contentValues.put("id", redPacketStatus.m157014a());
        contentValues.put("status", Integer.valueOf(redPacketStatus.m157015b()));
        return contentValues;
    }

    /* renamed from: i */
    public C38140a m4373i(String id2) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146791a.m163640h();
        String strM4370l = m4370l();
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid(), id2};
        return (C38140a) get(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C2971x.f3136d, null, strM4370l, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C2971x.f3136d, null, strM4370l, strArr, null, null, null), f3056c);
    }

    /* renamed from: o */
    public boolean m4376o(String id2) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146791a.m163641i();
        String strM4370l = m4370l();
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid(), id2};
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C2971x.f3136d, strM4370l, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C2971x.f3136d, strM4370l, strArr)) > 0;
    }

    public C2962o(Context context) {
        super(context);
    }

    public boolean exist(String id2) {
        Cursor cursorQuery;
        if (TextUtils.isEmpty(id2)) {
            return false;
        }
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146791a.m163640h();
        String strM4369k = m4369k();
        String strM4370l = m4370l();
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid(), id2};
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            cursorQuery = sQLiteDatabaseM163640h.query(strM4369k, null, strM4370l, strArr, null, null, null);
        } else {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, strM4369k, null, strM4370l, strArr, null, null, null);
        }
        return exist(cursorQuery);
    }

    /* renamed from: n */
    public boolean m4375n(C38140a redPacketStatus) {
        if (exist(redPacketStatus.m157014a())) {
            return m4377p(redPacketStatus);
        }
        return m4374m(redPacketStatus);
    }
}
