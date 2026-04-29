package com.chaoxing.mobile.group.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Build;
import androidx.activity.C0264s;
import com.chaoxing.core.dao.AbstractC6762b;
import com.chaoxing.core.dao.C6761a;
import com.chaoxing.core.dao.InterfaceC6764d;
import com.chaoxing.libhtmleditor.dao.C7679a;
import com.chaoxing.mobile.group.TopicReplyCache;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import tg.C40293l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.group.dao.c0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14140c0 extends C40293l {

    /* renamed from: b */
    public static C14140c0 f48546b;

    /* renamed from: c */
    public static final InterfaceC6764d<TopicReplyCache> f48547c = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.dao.c0$a */
    public class a extends AbstractC6762b<TopicReplyCache> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public TopicReplyCache mo4261a(Cursor cursor) throws SQLiteException {
            TopicReplyCache topicReplyCache = new TopicReplyCache();
            topicReplyCache.setUid(m24593h(cursor, "uid"));
            topicReplyCache.setGroupId(m24593h(cursor, "groupId"));
            topicReplyCache.setTopicId(m24590e(cursor, "topicId"));
            topicReplyCache.setParentId(m24590e(cursor, C14163y.f48657h));
            topicReplyCache.setParentName(m24593h(cursor, C14163y.f48658i));
            topicReplyCache.setContent(m24593h(cursor, "replyContent"));
            topicReplyCache.setAtTo(m24593h(cursor, "atTo"));
            topicReplyCache.setImages(m24593h(cursor, "images"));
            return topicReplyCache;
        }
    }

    /* renamed from: h */
    public synchronized boolean m54372h(String uid, String groupId) {
        try {
            if (!m54374j(uid, groupId)) {
                return false;
            }
            SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
            String strM54370p = m54370p();
            String[] strArr = {uid, groupId};
            return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C14163y.f48653d, strM54370p, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C14163y.f48653d, strM54370p, strArr)) > 0;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: i */
    public synchronized boolean m54373i(String topicId) {
        try {
            if (!m54375k(topicId)) {
                return false;
            }
            SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
            String strM54379q = m54379q();
            String[] strArr = {topicId};
            return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C14163y.f48653d, strM54379q, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C14163y.f48653d, strM54379q, strArr)) > 0;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[SYNTHETIC] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TopicReplyCache m54376l(String uid, String groupId) throws Throwable {
        Throwable th2;
        Exception exc;
        Cursor cursor;
        Cursor cursor2 = null;
        try {
            SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
            String strM54370p = m54370p();
            String[] strArr = {uid, groupId};
            Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C14163y.f48653d, null, strM54370p, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C14163y.f48653d, null, strM54370p, strArr, null, null, null);
            try {
                TopicReplyCache topicReplyCache = (TopicReplyCache) get(cursorQuery, f48547c);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return topicReplyCache;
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
        } catch (Exception e12) {
            exc = e12;
            cursor = null;
        } catch (Throwable th5) {
            th2 = th5;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[SYNTHETIC] */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TopicReplyCache m54377m(String topicId) throws Throwable {
        Exception exc;
        Cursor cursor;
        Throwable th2;
        Cursor cursor2 = null;
        try {
            SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
            String strM54379q = m54379q();
            String[] strArr = {topicId};
            Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C14163y.f48653d, null, strM54379q, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C14163y.f48653d, null, strM54379q, strArr, null, null, null);
            try {
                m54378n(cursorQuery);
                TopicReplyCache topicReplyCache = (TopicReplyCache) get(cursorQuery, f48547c);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return topicReplyCache;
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
                th = th4;
                cursor2 = cursorQuery;
                th2 = th;
                if (cursor2 != null) {
                }
            }
        } catch (Exception e12) {
            exc = e12;
            cursor = null;
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* renamed from: s */
    public synchronized boolean m54381s(TopicReplyCache cache) {
        if (m54375k(String.valueOf(cache.getTopicId()))) {
            return m54383u(cache);
        }
        return m54380r(cache);
    }

    /* renamed from: o */
    public static C14140c0 m54369o(Context context) {
        if (f48546b == null) {
            f48546b = new C14140c0(context.getApplicationContext());
        }
        return f48546b;
    }

    /* renamed from: p */
    private String m54370p() {
        return "uid = ? AND groupId = ? ";
    }

    /* renamed from: g */
    public final ContentValues m54371g(TopicReplyCache cache) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("uid", cache.getUid());
        contentValues.put("groupId", cache.getGroupId());
        contentValues.put("topicId", Long.valueOf(cache.getTopicId()));
        contentValues.put(C14163y.f48657h, Long.valueOf(cache.getParentId()));
        contentValues.put(C14163y.f48658i, cache.getParentName());
        contentValues.put("replyContent", cache.getContent());
        contentValues.put("atTo", cache.getAtTo());
        contentValues.put("images", cache.getImages());
        contentValues.put("updateTime", Long.valueOf(System.currentTimeMillis()));
        return contentValues;
    }

    /* renamed from: j */
    public boolean m54374j(String uid, String groupId) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        String strM54370p = m54370p();
        String[] strArr = {uid, groupId};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.query(C14163y.f48653d, null, strM54370p, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163641i, C14163y.f48653d, null, strM54370p, strArr, null, null, null);
        m54378n(cursorQuery);
        return exist(cursorQuery);
    }

    /* renamed from: k */
    public boolean m54375k(String topicId) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        String strM54379q = m54379q();
        String[] strArr = {topicId};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.query(C14163y.f48653d, null, strM54379q, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163641i, C14163y.f48653d, null, strM54379q, strArr, null, null, null);
        m54378n(cursorQuery);
        return exist(cursorQuery);
    }

    /* renamed from: n */
    public final void m54378n(Cursor cursor) {
        if (Build.VERSION.SDK_INT < 28 || !(cursor instanceof AbstractWindowedCursor)) {
            return;
        }
        ((AbstractWindowedCursor) cursor).setWindow(C7679a.m29061a("test", 5000000L));
    }

    /* renamed from: q */
    public final String m54379q() {
        return "topicId=?";
    }

    /* renamed from: r */
    public final boolean m54380r(TopicReplyCache cache) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        ContentValues contentValuesM54371g = m54371g(cache);
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(C14163y.f48653d, null, contentValuesM54371g) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C14163y.f48653d, null, contentValuesM54371g)) > 0;
    }

    /* renamed from: t */
    public final boolean m54382t(TopicReplyCache cache) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        ContentValues contentValuesM54371g = m54371g(cache);
        String strM54370p = m54370p();
        String[] strArr = {cache.getUid(), cache.getGroupId()};
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C14163y.f48653d, contentValuesM54371g, strM54370p, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C14163y.f48653d, contentValuesM54371g, strM54370p, strArr)) > 0;
    }

    /* renamed from: u */
    public final boolean m54383u(TopicReplyCache cache) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        ContentValues contentValuesM54371g = m54371g(cache);
        String strM54379q = m54379q();
        String[] strArr = {String.valueOf(cache.getTopicId())};
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C14163y.f48653d, contentValuesM54371g, strM54379q, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C14163y.f48653d, contentValuesM54371g, strM54379q, strArr)) > 0;
    }

    public C14140c0(Context context) throws SQLException {
        super(context);
        C6761a.m24577f(this.f146790a.m163641i(), new C14163y(), C14163y.f48653d);
    }
}
