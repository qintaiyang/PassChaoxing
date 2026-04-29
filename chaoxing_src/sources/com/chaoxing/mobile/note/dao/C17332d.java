package com.chaoxing.mobile.note.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import androidx.activity.C0264s;
import com.chaoxing.core.dao.AbstractC6762b;
import com.chaoxing.core.dao.InterfaceC6764d;
import com.chaoxing.mobile.note.EditRecord;
import com.chaoxing.study.account.AccountManager;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import tg.C40300s;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.note.dao.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17332d extends C40300s {

    /* renamed from: c */
    public static C17332d f61862c;

    /* renamed from: d */
    public static final InterfaceC6764d<EditRecord> f61863d = new a();

    /* renamed from: b */
    public Context f61864b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.dao.d$a */
    public class a extends AbstractC6762b<EditRecord> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public EditRecord mo4261a(Cursor cursor) throws SQLiteException {
            EditRecord editRecord = new EditRecord();
            editRecord.setCid(m24593h(cursor, "local_id"));
            editRecord.setType(m24590e(cursor, C17340l.f61902g));
            editRecord.setCreaterPuid(m24593h(cursor, C17340l.f61903h));
            editRecord.setCreateTime(m24591f(cursor, "create_time"));
            editRecord.setInfo_json(m24593h(cursor, C17340l.f61905j));
            return editRecord;
        }
    }

    /* renamed from: h */
    public boolean m67149h() {
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
                if (C0264s.m968a(sQLiteDatabaseM163641i)) {
                    NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C17340l.f61899d, null, null);
                } else {
                    sQLiteDatabaseM163641i.delete(C17340l.f61899d, null, null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    /* renamed from: n */
    public final boolean m67153n(EditRecord editRecord) {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
                ContentValues contentValuesM67148g = m67148g(editRecord);
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(C17340l.f61899d, null, contentValuesM67148g) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C17340l.f61899d, null, contentValuesM67148g)) > 0;
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: p */
    public boolean m67155p(EditRecord editRecord) {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
                String strM67152m = m67152m();
                String[] strArr = {editRecord.getCreaterPuid(), editRecord.getType() + ""};
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C17340l.f61899d, strM67152m, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C17340l.f61899d, strM67152m, strArr)) > 0;
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: q */
    public final boolean m67156q(EditRecord editRecord) {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146797a.m163641i();
                ContentValues contentValuesM67148g = m67148g(editRecord);
                String strM67152m = m67152m();
                String[] strArr = {editRecord.getCreaterPuid(), editRecord.getType() + ""};
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C17340l.f61899d, contentValuesM67148g, strM67152m, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C17340l.f61899d, contentValuesM67148g, strM67152m, strArr)) > 0;
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: k */
    public static synchronized C17332d m67146k(Context context) {
        try {
            if (f61862c == null) {
                f61862c = new C17332d(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f61862c;
    }

    /* renamed from: l */
    private String m67147l() {
        return C17340l.f61899d;
    }

    /* renamed from: g */
    public final ContentValues m67148g(EditRecord editRecord) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("local_id", editRecord.getCid());
        contentValues.put(C17340l.f61902g, Integer.valueOf(editRecord.getType()));
        contentValues.put(C17340l.f61903h, editRecord.getCreaterPuid());
        contentValues.put("create_time", Long.valueOf(System.currentTimeMillis()));
        contentValues.put(C17340l.f61905j, editRecord.getInfo_json());
        return contentValues;
    }

    /* renamed from: i */
    public boolean m67150i(EditRecord editRecord) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String strM67147l = m67147l();
        String strM67152m = m67152m();
        String[] strArr = {editRecord.getCreaterPuid(), editRecord.getType() + ""};
        return exist(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(strM67147l, null, strM67152m, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, strM67147l, null, strM67152m, strArr, null, null, null));
    }

    /* renamed from: j */
    public EditRecord m67151j(int type) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146797a.m163640h();
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid(), type + ""};
        return (EditRecord) get(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C17340l.f61899d, null, "user_puid=? and TYPE=?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C17340l.f61899d, null, "user_puid=? and TYPE=?", strArr, null, null, null), f61863d);
    }

    /* renamed from: m */
    public final String m67152m() {
        return "user_puid=? and TYPE=?";
    }

    public C17332d(Context context) {
        super(context);
        this.f61864b = context.getApplicationContext();
    }

    /* renamed from: o */
    public boolean m67154o(EditRecord editRecord) {
        if (m67150i(editRecord)) {
            return m67156q(editRecord);
        }
        return m67153n(editRecord);
    }
}
