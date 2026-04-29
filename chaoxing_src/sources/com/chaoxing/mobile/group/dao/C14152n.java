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
import com.chaoxing.mobile.group.TopicFolderUnreadMessage;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.List;
import tg.C40293l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.group.dao.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14152n extends C40293l {

    /* renamed from: c */
    public static C14152n f48583c;

    /* renamed from: d */
    public static final InterfaceC6764d<TopicFolderUnreadMessage> f48584d = new a();

    /* renamed from: b */
    public String f48585b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.dao.n$a */
    public class a extends AbstractC6762b<TopicFolderUnreadMessage> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public TopicFolderUnreadMessage mo4261a(Cursor cursor) throws SQLiteException {
            TopicFolderUnreadMessage topicFolderUnreadMessage = new TopicFolderUnreadMessage();
            topicFolderUnreadMessage.setGroupId(m24593h(cursor, "groupId"));
            topicFolderUnreadMessage.setFolderId(m24593h(cursor, "folderId"));
            topicFolderUnreadMessage.setUid(m24593h(cursor, "uid"));
            topicFolderUnreadMessage.setLastUpdateTime(m24591f(cursor, "lastUpdateTime"));
            topicFolderUnreadMessage.setCancelUnreadMsgRemind(m24590e(cursor, "isCancelUnreadMsgRemind") == 1);
            return topicFolderUnreadMessage;
        }
    }

    /* renamed from: g */
    private ContentValues m54509g(long lastUpdateTime) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("lastUpdateTime", Long.valueOf(lastUpdateTime));
        return contentValues;
    }

    /* renamed from: i */
    private ContentValues m54510i(boolean z11) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("isCancelUnreadMsgRemind", Integer.valueOf(z11 ? 1 : 0));
        return contentValues;
    }

    /* renamed from: k */
    public static C14152n m54511k(Context context, String uid) {
        if (f48583c == null) {
            synchronized (C14152n.class) {
                try {
                    if (f48583c == null) {
                        f48583c = new C14152n(context, uid);
                    }
                } finally {
                }
            }
        }
        return f48583c;
    }

    /* renamed from: l */
    private String m54512l() {
        return C14160v.f48628d + this.f48585b;
    }

    /* renamed from: n */
    private String m54513n() {
        return "folderId = ?";
    }

    public boolean exist(String id2) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String strM54512l = m54512l();
        String strM54513n = m54513n();
        String[] strArr = {id2};
        return exist(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(strM54512l, null, strM54513n, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, strM54512l, null, strM54513n, strArr, null, null, null));
    }

    /* renamed from: h */
    public final ContentValues m54514h(TopicFolderUnreadMessage topicFolderUnreadMessage) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("groupId", topicFolderUnreadMessage.getGroupId());
        contentValues.put("folderId", topicFolderUnreadMessage.getFolderId());
        contentValues.put("uid", topicFolderUnreadMessage.getUid());
        contentValues.put("isCancelUnreadMsgRemind", Boolean.valueOf(topicFolderUnreadMessage.isCancelUnreadMsgRemind()));
        contentValues.put("lastUpdateTime", Long.valueOf(topicFolderUnreadMessage.getLastUpdateTime()));
        return contentValues;
    }

    /* renamed from: j */
    public List<TopicFolderUnreadMessage> m54515j() {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String strM54512l = m54512l();
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(strM54512l, null, null, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, strM54512l, null, null, null, null, null, null), f48584d);
    }

    /* renamed from: m */
    public TopicFolderUnreadMessage m54516m(String id2) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        String strM54512l = m54512l();
        String strM54513n = m54513n();
        String[] strArr = {id2};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.query(strM54512l, null, strM54513n, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163641i, strM54512l, null, strM54513n, strArr, null, null, null);
        TopicFolderUnreadMessage topicFolderUnreadMessageMo4261a = cursorQuery.moveToNext() ? f48584d.mo4261a(cursorQuery) : null;
        cursorQuery.close();
        return topicFolderUnreadMessageMo4261a;
    }

    /* renamed from: o */
    public boolean m54517o(TopicFolderUnreadMessage topicFolderUnreadMessage) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        ContentValues contentValuesM54514h = m54514h(topicFolderUnreadMessage);
        String strM54512l = m54512l();
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(strM54512l, null, contentValuesM54514h) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, strM54512l, null, contentValuesM54514h)) > 0;
    }

    /* renamed from: q */
    public boolean m54519q(String folderId, boolean isCancelUnreadMsgRemind) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        ContentValues contentValuesM54510i = m54510i(isCancelUnreadMsgRemind);
        if (exist(folderId)) {
            String strM54512l = m54512l();
            String strM54513n = m54513n();
            String[] strArr = {folderId};
            return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(strM54512l, contentValuesM54510i, strM54513n, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, strM54512l, contentValuesM54510i, strM54513n, strArr)) > 0;
        }
        TopicFolderUnreadMessage topicFolderUnreadMessage = new TopicFolderUnreadMessage();
        topicFolderUnreadMessage.setFolderId(folderId);
        topicFolderUnreadMessage.setCancelUnreadMsgRemind(isCancelUnreadMsgRemind);
        return m54517o(topicFolderUnreadMessage);
    }

    /* renamed from: r */
    public boolean m54520r(String folderId) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String strM54512l = m54512l();
        String strM54513n = m54513n();
        String[] strArr = {folderId};
        return (!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.delete(strM54512l, strM54513n, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163640h, strM54512l, strM54513n, strArr)) > 0;
    }

    /* renamed from: s */
    public boolean m54521s(String folderId, long lastUpdateTime) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        ContentValues contentValuesM54509g = m54509g(lastUpdateTime);
        String strM54512l = m54512l();
        String strM54513n = m54513n();
        String[] strArr = {folderId};
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(strM54512l, contentValuesM54509g, strM54513n, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, strM54512l, contentValuesM54509g, strM54513n, strArr)) > 0;
    }

    public C14152n(Context context, String uid) throws InterruptedException, SQLException {
        super(context);
        this.f48585b = uid;
        C6761a.m24577f(this.f146790a.m163641i(), new C14160v(), C14160v.f48628d + uid);
    }

    /* renamed from: p */
    public boolean m54518p(TopicFolderUnreadMessage topicFolderUnreadMessage) {
        if (exist(topicFolderUnreadMessage.getFolderId())) {
            return m54521s(topicFolderUnreadMessage.getFolderId(), topicFolderUnreadMessage.getLastUpdateTime());
        }
        return m54517o(topicFolderUnreadMessage);
    }
}
