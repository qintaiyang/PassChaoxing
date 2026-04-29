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
import com.chaoxing.mobile.chat.bean.GroupChatInfo;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import tg.C40294m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: bf.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C2959l extends C40294m {

    /* renamed from: b */
    public static C2959l f3046b;

    /* renamed from: c */
    public static final InterfaceC6764d<GroupChatInfo> f3047c = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: bf.l$a */
    public class a extends AbstractC6762b<GroupChatInfo> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public GroupChatInfo mo4261a(Cursor cursor) throws SQLiteException {
            GroupChatInfo groupChatInfo = new GroupChatInfo();
            groupChatInfo.setGroupChatId(m24593h(cursor, "id"));
            groupChatInfo.setCircleId(m24590e(cursor, C2968u.f3107f));
            groupChatInfo.setCircleName(m24593h(cursor, C2968u.f3108g));
            groupChatInfo.setLcGroupChatType(m24593h(cursor, C2968u.f3109h));
            return groupChatInfo;
        }
    }

    public boolean delete(String id2) {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146791a.m163641i();
                String[] strArr = {id2};
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C2968u.f3105d, "id = ?", strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C2968u.f3105d, "id = ?", strArr)) > 0;
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: h */
    public boolean m4325h() {
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146791a.m163641i();
                if (C0264s.m968a(sQLiteDatabaseM163641i)) {
                    NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C2968u.f3105d, null, null);
                } else {
                    sQLiteDatabaseM163641i.delete(C2968u.f3105d, null, null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    /* renamed from: l */
    public boolean m4328l(GroupChatInfo info) {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146791a.m163641i();
                ContentValues contentValuesM4324g = m4324g(info);
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(C2968u.f3105d, null, contentValuesM4324g) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C2968u.f3105d, null, contentValuesM4324g)) > 0;
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: n */
    public boolean m4330n(GroupChatInfo info) {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146791a.m163641i();
                ContentValues contentValuesM4324g = m4324g(info);
                String[] strArr = {info.getGroupChatId()};
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C2968u.f3105d, contentValuesM4324g, "id = ?", strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C2968u.f3105d, contentValuesM4324g, "id = ?", strArr)) > 0;
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: k */
    public static synchronized C2959l m4323k(Context context) {
        try {
            if (f3046b == null) {
                f3046b = new C2959l(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f3046b;
    }

    /* renamed from: g */
    public final ContentValues m4324g(GroupChatInfo info) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", info.getGroupChatId());
        contentValues.put(C2968u.f3107f, Integer.valueOf(info.getCircleId()));
        contentValues.put(C2968u.f3108g, info.getCircleName());
        contentValues.put(C2968u.f3109h, info.getLcGroupChatType());
        return contentValues;
    }

    /* renamed from: i */
    public GroupChatInfo m4326i(String circleId) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146791a.m163640h();
        String[] strArr = {circleId};
        return (GroupChatInfo) get(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C2968u.f3105d, null, "circle_id = ?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C2968u.f3105d, null, "circle_id = ?", strArr, null, null, null), f3047c);
    }

    /* renamed from: j */
    public GroupChatInfo m4327j(String id2) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146791a.m163640h();
        String[] strArr = {id2};
        return (GroupChatInfo) get(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C2968u.f3105d, null, "id = ?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C2968u.f3105d, null, "id = ?", strArr, null, null, null), f3047c);
    }

    public C2959l(Context context) {
        super(context);
    }

    public boolean exist(String id2) {
        Cursor cursorQuery;
        if (TextUtils.isEmpty(id2)) {
            return false;
        }
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146791a.m163640h();
        String[] strArr = {id2};
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            cursorQuery = sQLiteDatabaseM163640h.query(C2968u.f3105d, null, "id = ?", strArr, null, null, null);
        } else {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C2968u.f3105d, null, "id = ?", strArr, null, null, null);
        }
        return exist(cursorQuery);
    }

    /* renamed from: m */
    public boolean m4329m(GroupChatInfo info) {
        if (exist(info.getGroupChatId())) {
            return m4330n(info);
        }
        return m4328l(info);
    }
}
