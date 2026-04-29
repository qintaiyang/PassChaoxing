package com.chaoxing.mobile.group.dao;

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
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.HashMap;
import java.util.Map;
import tg.C40293l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.group.dao.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14146h extends C40293l {

    /* renamed from: c */
    public static C14146h f48569c;

    /* renamed from: d */
    public static final InterfaceC6764d<Map<String, String>> f48570d = new a();

    /* renamed from: b */
    public String f48571b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.dao.h$a */
    public class a extends AbstractC6762b<Map<String, String>> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Map<String, String> mo4261a(Cursor cursor) throws SQLiteException {
            HashMap map = new HashMap();
            map.put("groupId", m24593h(cursor, "groupId"));
            map.put("replyContent", m24593h(cursor, "replyContent"));
            map.put("atTo", m24593h(cursor, "atTo"));
            map.put("images", m24593h(cursor, "images"));
            return map;
        }
    }

    public synchronized boolean delete(String groupId) {
        try {
            if (!exist(groupId)) {
                return false;
            }
            SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
            String strM54418j = m54418j();
            String strM54419k = m54419k();
            String[] strArr = {groupId};
            return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(strM54418j, strM54419k, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, strM54418j, strM54419k, strArr)) > 0;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: m */
    public synchronized boolean m54421m(String groupId, String content, String atTo, String images) {
        if (exist(groupId)) {
            return m54422n(groupId, content, atTo, images);
        }
        return m54420l(groupId, content, atTo, images);
    }

    /* renamed from: i */
    public static synchronized C14146h m54415i(Context context, String uid) {
        try {
            C14146h c14146h = f48569c;
            if (c14146h == null || !TextUtils.equals(c14146h.f48571b, uid)) {
                f48569c = new C14146h(context.getApplicationContext(), uid);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f48569c;
    }

    public boolean exist(String groupId) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        String strM54418j = m54418j();
        String strM54419k = m54419k();
        String[] strArr = {groupId};
        return exist(!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.query(strM54418j, null, strM54419k, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163641i, strM54418j, null, strM54419k, strArr, null, null, null));
    }

    /* renamed from: g */
    public final ContentValues m54416g(String groupId, String content, String atTo, String images) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("groupId", groupId);
        contentValues.put("replyContent", content);
        contentValues.put("atTo", atTo);
        contentValues.put("images", images);
        contentValues.put("updateTime", Long.valueOf(System.currentTimeMillis()));
        return contentValues;
    }

    /* renamed from: h */
    public Map<String, String> m54417h(String groupId) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String strM54418j = m54418j();
        String strM54419k = m54419k();
        String[] strArr = {groupId};
        return (Map) get(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(strM54418j, null, strM54419k, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, strM54418j, null, strM54419k, strArr, null, null, null), f48570d);
    }

    /* renamed from: j */
    public final String m54418j() {
        return C14157s.f48605d + this.f48571b;
    }

    /* renamed from: k */
    public final String m54419k() {
        return "groupId = ?";
    }

    /* renamed from: l */
    public final boolean m54420l(String groupId, String content, String atTo, String images) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        ContentValues contentValuesM54416g = m54416g(groupId, content, atTo, images);
        String strM54418j = m54418j();
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(strM54418j, null, contentValuesM54416g) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, strM54418j, null, contentValuesM54416g)) > 0;
    }

    /* renamed from: n */
    public final boolean m54422n(String groupId, String content, String atTo, String images) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        ContentValues contentValuesM54416g = m54416g(groupId, content, atTo, images);
        String strM54418j = m54418j();
        String strM54419k = m54419k();
        String[] strArr = {groupId};
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(strM54418j, contentValuesM54416g, strM54419k, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, strM54418j, contentValuesM54416g, strM54419k, strArr)) > 0;
    }

    public C14146h(Context context, String uid) throws InterruptedException, SQLException {
        super(context);
        this.f48571b = uid;
        String str = C14157s.f48605d + uid;
        C6335d.m22919d().mo22954v("----tableName---" + str);
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        if (C6761a.m24584m(sQLiteDatabaseM163641i, str)) {
            C6761a.m24574c(sQLiteDatabaseM163641i, new C14157s(), str);
        } else {
            C6761a.m24577f(sQLiteDatabaseM163641i, new C14157s(), str);
        }
    }
}
