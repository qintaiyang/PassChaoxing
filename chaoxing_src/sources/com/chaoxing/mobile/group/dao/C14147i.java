package com.chaoxing.mobile.group.dao;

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
import com.chaoxing.mobile.group.GroupUnreadMessage;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import tg.C40293l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.group.dao.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14147i extends C40293l {

    /* renamed from: c */
    public static Map<String, C14147i> f48572c;

    /* renamed from: d */
    public static final InterfaceC6764d<GroupUnreadMessage> f48573d = new a();

    /* renamed from: b */
    public String f48574b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.dao.i$a */
    public class a extends AbstractC6762b<GroupUnreadMessage> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public GroupUnreadMessage mo4261a(Cursor cursor) throws SQLiteException {
            GroupUnreadMessage groupUnreadMessage = new GroupUnreadMessage();
            groupUnreadMessage.setGroupId(m24593h(cursor, "groupId"));
            groupUnreadMessage.setGroupName(m24593h(cursor, C14164z.f48667f));
            groupUnreadMessage.setLastUpdateTime(m24591f(cursor, "lastUpdateTime"));
            groupUnreadMessage.setCancelUnreadMsgRemind(m24590e(cursor, "isCancelUnreadMsgRemind") == 1);
            return groupUnreadMessage;
        }
    }

    /* renamed from: l */
    public static synchronized C14147i m54424l(Context context, String uid) {
        C14147i c14147i;
        try {
            if (f48572c == null) {
                f48572c = new HashMap();
            }
            c14147i = f48572c.get(uid);
            if (c14147i == null) {
                c14147i = new C14147i(context, uid);
                f48572c.put(uid, c14147i);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return c14147i;
    }

    /* renamed from: m */
    private String m54425m() {
        return C14164z.f48665d + this.f48574b;
    }

    /* renamed from: n */
    private String m54426n() {
        return "groupId = ?";
    }

    public boolean exist(String id2) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String strM54425m = m54425m();
        String strM54426n = m54426n();
        String[] strArr = {id2};
        return exist(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(strM54425m, null, strM54426n, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, strM54425m, null, strM54426n, strArr, null, null, null));
    }

    /* renamed from: g */
    public final ContentValues m54427g(long lastUpdateTime) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("lastUpdateTime", Long.valueOf(lastUpdateTime));
        return contentValues;
    }

    /* renamed from: h */
    public final ContentValues m54428h(GroupUnreadMessage groupUnreadMessage) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("groupId", groupUnreadMessage.getGroupId());
        contentValues.put(C14164z.f48667f, groupUnreadMessage.getGroupName());
        contentValues.put("isCancelUnreadMsgRemind", Boolean.valueOf(groupUnreadMessage.isCancelUnreadMsgRemind()));
        contentValues.put("lastUpdateTime", Long.valueOf(groupUnreadMessage.getLastUpdateTime()));
        return contentValues;
    }

    /* renamed from: i */
    public final ContentValues m54429i(boolean z11) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("isCancelUnreadMsgRemind", Integer.valueOf(z11 ? 1 : 0));
        return contentValues;
    }

    /* renamed from: j */
    public List<GroupUnreadMessage> m54430j() {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String strM54425m = m54425m();
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(strM54425m, null, null, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, strM54425m, null, null, null, null, null, null), f48573d);
    }

    /* renamed from: k */
    public GroupUnreadMessage m54431k(String groupId) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String strM54425m = m54425m();
        String strM54426n = m54426n();
        String[] strArr = {groupId};
        return (GroupUnreadMessage) get(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(strM54425m, null, strM54426n, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, strM54425m, null, strM54426n, strArr, null, null, null), f48573d);
    }

    /* renamed from: o */
    public boolean m54432o(GroupUnreadMessage groupUnreadMessage) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        ContentValues contentValuesM54428h = m54428h(groupUnreadMessage);
        String strM54425m = m54425m();
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(strM54425m, null, contentValuesM54428h) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, strM54425m, null, contentValuesM54428h)) > 0;
    }

    /* renamed from: q */
    public boolean m54434q(String groupId, boolean isCancelUnreadMsgRemind) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        ContentValues contentValuesM54429i = m54429i(isCancelUnreadMsgRemind);
        if (exist(groupId)) {
            String strM54425m = m54425m();
            String strM54426n = m54426n();
            String[] strArr = {groupId};
            return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(strM54425m, contentValuesM54429i, strM54426n, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, strM54425m, contentValuesM54429i, strM54426n, strArr)) > 0;
        }
        GroupUnreadMessage groupUnreadMessage = new GroupUnreadMessage();
        groupUnreadMessage.setGroupId(groupId);
        groupUnreadMessage.setCancelUnreadMsgRemind(isCancelUnreadMsgRemind);
        return m54432o(groupUnreadMessage);
    }

    /* renamed from: r */
    public boolean m54435r(String groupId) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        String strM54425m = m54425m();
        String[] strArr = {"isCancelUnreadMsgRemind"};
        String strM54426n = m54426n();
        String[] strArr2 = {groupId};
        return queryForInt(!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.query(strM54425m, strArr, strM54426n, strArr2, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163641i, strM54425m, strArr, strM54426n, strArr2, null, null, null)) == 0;
    }

    /* renamed from: s */
    public boolean m54436s(String groupId) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String strM54425m = m54425m();
        String strM54426n = m54426n();
        String[] strArr = {groupId};
        return (!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.delete(strM54425m, strM54426n, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163640h, strM54425m, strM54426n, strArr)) > 0;
    }

    /* renamed from: u */
    public boolean m54438u(String groupId, long lastUpdateTime) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        ContentValues contentValuesM54427g = m54427g(lastUpdateTime);
        String strM54425m = m54425m();
        String strM54426n = m54426n();
        String[] strArr = {groupId};
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(strM54425m, contentValuesM54427g, strM54426n, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, strM54425m, contentValuesM54427g, strM54426n, strArr)) > 0;
    }

    public C14147i(Context context, String uid) throws InterruptedException, SQLException {
        super(context);
        this.f48574b = uid;
        C6761a.m24577f(this.f146790a.m163641i(), new C14164z(), C14164z.f48665d + uid);
    }

    /* renamed from: p */
    public boolean m54433p(GroupUnreadMessage groupUnreadMessage) {
        if (exist(groupUnreadMessage.getGroupId())) {
            return m54438u(groupUnreadMessage.getGroupId(), groupUnreadMessage.getLastUpdateTime());
        }
        return m54432o(groupUnreadMessage);
    }

    /* renamed from: t */
    public boolean m54437t(String groupId, boolean isCancelUnreadMsgRemind) {
        return m54434q(groupId, isCancelUnreadMsgRemind);
    }
}
