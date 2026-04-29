package com.chaoxing.mobile.note.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import androidx.activity.C0264s;
import com.chaoxing.core.dao.AbstractC6762b;
import com.chaoxing.core.dao.InterfaceC6764d;
import com.chaoxing.mobile.note.bean.ThreadLog;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.Iterator;
import java.util.List;
import tg.C40299r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.note.dao.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17338j extends C40299r {

    /* renamed from: b */
    public static C17338j f61889b;

    /* renamed from: c */
    public static final InterfaceC6764d<ThreadLog> f61890c = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.dao.j$a */
    public class a extends AbstractC6762b<ThreadLog> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public ThreadLog mo4261a(Cursor cursor) throws SQLiteException {
            ThreadLog threadLog = new ThreadLog();
            threadLog.setId(m24593h(cursor, "id"));
            threadLog.setMsg(m24593h(cursor, "msg"));
            threadLog.setPuid(m24593h(cursor, "puid"));
            threadLog.setCreateTime(m24591f(cursor, "create_time"));
            return threadLog;
        }
    }

    /* renamed from: n */
    public synchronized boolean m67350n(ThreadLog threadLog) {
        SQLiteDatabase sQLiteDatabaseM163641i;
        ContentValues contentValuesM67346g;
        try {
            sQLiteDatabaseM163641i = this.f146796a.m163641i();
            contentValuesM67346g = m67346g(threadLog);
        } catch (Throwable th2) {
            throw th2;
        }
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(C17349u.f62042d, null, contentValuesM67346g) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C17349u.f62042d, null, contentValuesM67346g)) > 0;
    }

    /* renamed from: p */
    public synchronized boolean m67352p(String id2) {
        SQLiteDatabase sQLiteDatabaseM163640h;
        String strM67345m;
        String[] strArr;
        try {
            sQLiteDatabaseM163640h = this.f146796a.m163640h();
            strM67345m = m67345m();
            strArr = new String[]{id2};
        } catch (Throwable th2) {
            throw th2;
        }
        return (!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.delete(C17349u.f62042d, strM67345m, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163640h, C17349u.f62042d, strM67345m, strArr)) > 0;
    }

    /* renamed from: j */
    public static synchronized C17338j m67343j(Context context) {
        try {
            if (f61889b == null) {
                f61889b = new C17338j(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f61889b;
    }

    /* renamed from: k */
    private String m67344k() {
        return C17349u.f62042d;
    }

    /* renamed from: m */
    private String m67345m() {
        return "id = ?";
    }

    /* renamed from: g */
    public final ContentValues m67346g(ThreadLog threadLog) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", threadLog.getId());
        contentValues.put("msg", threadLog.getMsg());
        contentValues.put("puid", threadLog.getPuid());
        contentValues.put("create_time", Long.valueOf(threadLog.getCreateTime()));
        return contentValues;
    }

    /* renamed from: h */
    public boolean m67347h() throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146796a.m163641i();
        if (C0264s.m968a(sQLiteDatabaseM163641i)) {
            NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C17349u.f62042d, null, null);
            return true;
        }
        sQLiteDatabaseM163641i.delete(C17349u.f62042d, null, null);
        return true;
    }

    /* renamed from: i */
    public List<ThreadLog> m67348i() {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146796a.m163640h();
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17349u.f62042d, null, null, null, null, null, "create_time desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17349u.f62042d, null, null, null, null, null, "create_time desc"), f61890c);
    }

    /* renamed from: l */
    public ThreadLog m67349l(String id2) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146796a.m163640h();
        String strM67345m = m67345m();
        String[] strArr = {id2};
        return (ThreadLog) get(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17349u.f62042d, null, strM67345m, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17349u.f62042d, null, strM67345m, strArr, null, null, null), f61890c);
    }

    /* renamed from: o */
    public boolean m67351o(List<ThreadLog> list_noteInfo) throws InterruptedException {
        boolean z11;
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146796a.m163641i();
        sQLiteDatabaseM163641i.beginTransaction();
        Iterator<ThreadLog> it = list_noteInfo.iterator();
        while (true) {
            if (!it.hasNext()) {
                z11 = true;
                break;
            }
            if (NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C17349u.f62042d, null, m67346g(it.next())) <= 0) {
                z11 = false;
                break;
            }
        }
        if (z11) {
            sQLiteDatabaseM163641i.setTransactionSuccessful();
        }
        sQLiteDatabaseM163641i.endTransaction();
        return z11;
    }

    /* renamed from: q */
    public boolean m67353q(ThreadLog threadLog) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146796a.m163641i();
        ContentValues contentValuesM67346g = m67346g(threadLog);
        String strM67345m = m67345m();
        String[] strArr = {threadLog.getId()};
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C17349u.f62042d, contentValuesM67346g, strM67345m, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C17349u.f62042d, contentValuesM67346g, strM67345m, strArr)) > 0;
    }

    public C17338j(Context context) {
        super(context);
    }

    public boolean exist(String id2) {
        Cursor cursorQuery;
        if (TextUtils.isEmpty(id2)) {
            return false;
        }
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146796a.m163640h();
        String strM67344k = m67344k();
        String strM67345m = m67345m();
        String[] strArr = {id2};
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            cursorQuery = sQLiteDatabaseM163640h.query(strM67344k, null, strM67345m, strArr, null, null, null);
        } else {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, strM67344k, null, strM67345m, strArr, null, null, null);
        }
        return exist(cursorQuery);
    }
}
