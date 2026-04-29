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
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.List;
import tg.C40293l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.group.dao.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14143e extends C40293l {

    /* renamed from: b */
    public static C14143e f48563b;

    /* renamed from: c */
    public static final InterfaceC6764d<GroupMessageTip> f48564c = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.dao.e$a */
    public class a extends AbstractC6762b<GroupMessageTip> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public GroupMessageTip mo4261a(Cursor cursor) throws SQLiteException {
            GroupMessageTip groupMessageTip = new GroupMessageTip();
            groupMessageTip.setUserId(m24593h(cursor, "user_id"));
            groupMessageTip.setGroupId(m24593h(cursor, "group_id"));
            groupMessageTip.setGroupBBSId(m24593h(cursor, C14155q.f48595g));
            groupMessageTip.setLastUpdateTime(m24591f(cursor, C14155q.f48596h));
            groupMessageTip.setSuppressTip(m24590e(cursor, C14155q.f48597i));
            return groupMessageTip;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[SYNTHETIC] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public GroupMessageTip m54393k(String str, String str2) throws Throwable {
        Throwable th2;
        Exception exc;
        Cursor cursor;
        Cursor cursor2 = null;
        groupMessageTipMo4261a = null;
        GroupMessageTip groupMessageTipMo4261a = null;
        try {
            SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
            String strM54401t = m54401t();
            String[] strArr = {str, str2};
            Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C14155q.f48592d, null, strM54401t, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C14155q.f48592d, null, strM54401t, strArr, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToNext()) {
                        groupMessageTipMo4261a = f48564c.mo4261a(cursorQuery);
                    }
                } catch (Exception e11) {
                    cursor = cursorQuery;
                    exc = e11;
                    try {
                        exc.printStackTrace();
                        if (cursor != null) {
                            cursor.close();
                        }
                        return null;
                    } catch (Throwable th3) {
                        th2 = th3;
                        cursor2 = cursor;
                        if (cursor2 != null) {
                            throw th2;
                        }
                        cursor2.close();
                        throw th2;
                    }
                } catch (Throwable th4) {
                    cursor2 = cursorQuery;
                    th2 = th4;
                    if (cursor2 != null) {
                    }
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return groupMessageTipMo4261a;
        } catch (Exception e12) {
            exc = e12;
            cursor = null;
        } catch (Throwable th5) {
            th2 = th5;
        }
    }

    /* renamed from: m */
    public static C14143e m54388m(Context context) {
        if (f48563b == null) {
            synchronized (C14143e.class) {
                try {
                    if (f48563b == null) {
                        f48563b = new C14143e(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f48563b;
    }

    /* renamed from: g */
    public long m54389g(GroupMessageTip messageTip) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        ContentValues contentValuesM54390h = m54390h(messageTip);
        return !C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(C14155q.f48592d, null, contentValuesM54390h) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C14155q.f48592d, null, contentValuesM54390h);
    }

    /* renamed from: h */
    public final ContentValues m54390h(GroupMessageTip messageTip) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("user_id", messageTip.getUserId());
        contentValues.put("group_id", messageTip.getGroupId());
        contentValues.put(C14155q.f48595g, messageTip.getGroupBBSId());
        contentValues.put(C14155q.f48596h, Long.valueOf(messageTip.getLastUpdateTime()));
        contentValues.put(C14155q.f48597i, Integer.valueOf(messageTip.getSuppressTip()));
        return contentValues;
    }

    /* renamed from: i */
    public int m54391i(String userId, String groupId) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        String strM54401t = m54401t();
        String[] strArr = {userId, groupId};
        return !C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C14155q.f48592d, strM54401t, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C14155q.f48592d, strM54401t, strArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m54392j(String userId, String groupId) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String strM54401t = m54401t();
        String[] strArr = {userId, groupId};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C14155q.f48592d, null, strM54401t, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C14155q.f48592d, null, strM54401t, strArr, null, null, null);
        if (cursorQuery != null) {
            try {
                if (cursorQuery.getCount() > 0) {
                    cursorQuery.close();
                    return true;
                }
                if (cursorQuery == null) {
                    return false;
                }
            } catch (Exception unused) {
            } catch (Throwable th2) {
                cursorQuery.close();
                throw th2;
            }
        } else if (cursorQuery == null) {
        }
        cursorQuery.close();
        return false;
    }

    /* renamed from: l */
    public List<GroupMessageTip> m54394l(String userId) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String strM54400s = m54400s();
        String[] strArr = {userId};
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C14155q.f48592d, null, strM54400s, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C14155q.f48592d, null, strM54400s, strArr, null, null, null), f48564c);
    }

    /* renamed from: n */
    public int m54395n(String userId, String groupId, long lastTime) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        ContentValues contentValuesM54396o = m54396o(lastTime);
        String strM54401t = m54401t();
        String[] strArr = {userId, groupId};
        return !C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C14155q.f48592d, contentValuesM54396o, strM54401t, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C14155q.f48592d, contentValuesM54396o, strM54401t, strArr);
    }

    /* renamed from: o */
    public final ContentValues m54396o(long lastTime) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(C14155q.f48596h, Long.valueOf(lastTime));
        return contentValues;
    }

    /* renamed from: p */
    public int m54397p(GroupMessageTip messageTip) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        ContentValues contentValuesM54390h = m54390h(messageTip);
        String strM54401t = m54401t();
        String[] strArr = {messageTip.getUserId(), messageTip.getGroupId()};
        return !C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C14155q.f48592d, contentValuesM54390h, strM54401t, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C14155q.f48592d, contentValuesM54390h, strM54401t, strArr);
    }

    /* renamed from: q */
    public final ContentValues m54398q(int suppressTip) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(C14155q.f48597i, Integer.valueOf(suppressTip));
        return contentValues;
    }

    /* renamed from: r */
    public int m54399r(String userId, String groupId, int suppressTip) {
        try {
            SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
            ContentValues contentValuesM54398q = m54398q(suppressTip);
            String strM54401t = m54401t();
            String[] strArr = {userId, groupId};
            return !C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C14155q.f48592d, contentValuesM54398q, strM54401t, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C14155q.f48592d, contentValuesM54398q, strM54401t, strArr);
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    /* renamed from: s */
    public String m54400s() {
        return "user_id = ? ";
    }

    /* renamed from: t */
    public String m54401t() {
        return "user_id = ? AND group_id = ? ";
    }

    public C14143e(Context context) throws SQLException {
        super(context);
        C6761a.m24577f(this.f146790a.m163641i(), new C14155q(), C14155q.f48592d);
    }
}
