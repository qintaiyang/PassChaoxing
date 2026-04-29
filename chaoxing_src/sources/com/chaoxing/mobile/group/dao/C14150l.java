package com.chaoxing.mobile.group.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Build;
import android.text.TextUtils;
import androidx.activity.C0264s;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.dao.AbstractC6762b;
import com.chaoxing.core.dao.C6761a;
import com.chaoxing.core.dao.InterfaceC6764d;
import com.chaoxing.libhtmleditor.dao.C7679a;
import com.chaoxing.mobile.group.TopicHistory;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import ne.C37914j;
import tg.C40293l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.group.dao.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14150l extends C40293l {

    /* renamed from: c */
    public static final InterfaceC6764d<TopicHistory> f48578c = new a();

    /* renamed from: b */
    public ExecutorService f48579b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.dao.l$a */
    public class a extends AbstractC6762b<TopicHistory> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public TopicHistory mo4261a(Cursor cursor) throws SQLiteException {
            TopicHistory topicHistory = new TopicHistory();
            topicHistory.setUid(m24593h(cursor, "uid"));
            topicHistory.setContent(m24593h(cursor, C14138b0.f48526h));
            topicHistory.setGroupId(m24593h(cursor, "groupId"));
            topicHistory.setGroupBBSId(m24593h(cursor, "groupBBSId"));
            topicHistory.setTitle(m24593h(cursor, C14138b0.f48525g));
            topicHistory.setSelectImg(m24593h(cursor, C14138b0.f48527i));
            topicHistory.setAttachments(m24593h(cursor, "attachments"));
            String strM24593h = m24593h(cursor, "temp_attachment");
            if ("null".equals(strM24593h)) {
                topicHistory.setTempAttachment_str(null);
            } else {
                topicHistory.setTempAttachment_str(strM24593h);
            }
            if (!TextUtils.isEmpty(strM24593h) && !"null".equals(strM24593h)) {
                topicHistory.setTempAttachment(C37914j.m156009a(strM24593h));
            }
            topicHistory.setIsNormalSave(m24590e(cursor, "is_normal_save"));
            topicHistory.setIsRtf(m24590e(cursor, C14138b0.f48534p));
            topicHistory.setRtfContent(m24593h(cursor, "rtf_content"));
            topicHistory.setUuid(m24593h(cursor, "uuid"));
            topicHistory.setmFordId(m24593h(cursor, C14138b0.f48535q));
            topicHistory.setChapterId(m24593h(cursor, "chapterId"));
            topicHistory.setDescribes(m24593h(cursor, C14138b0.f48538t));
            topicHistory.setTags(m24593h(cursor, "tags"));
            topicHistory.setCreateTime(m24591f(cursor, C14138b0.f48539u));
            topicHistory.setUpdateTime(m24591f(cursor, C14138b0.f48540v));
            topicHistory.setNoteContent(m24593h(cursor, C14138b0.f48541w));
            topicHistory.setIsEdit(m24590e(cursor, C14138b0.f48542x));
            topicHistory.setFolder_uuid(m24593h(cursor, "folder_uuid"));
            topicHistory.setLabel_list(m24593h(cursor, C14138b0.f48544z));
            topicHistory.setTopicSync(m24590e(cursor, C14138b0.f48517A));
            topicHistory.setTopicState(m24590e(cursor, C14138b0.f48518B));
            topicHistory.setContent_imgs(m24593h(cursor, C14138b0.f48519C));
            return topicHistory;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.dao.l$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ TopicHistory val$topicHistory;

        public b(final TopicHistory val$topicHistory) {
            this.val$topicHistory = val$topicHistory;
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C14150l.this.m54470j(this.val$topicHistory.getUid(), this.val$topicHistory.getGroupId(), this.val$topicHistory.getGroupBBSId(), this.val$topicHistory.getUuid())) {
                C14150l.this.m54465F(this.val$topicHistory);
            } else {
                C14150l.this.m54484y(this.val$topicHistory);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: A */
    public synchronized boolean m54460A(List<TopicHistory> historyList) {
        boolean zM54466G;
        try {
            SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
            sQLiteDatabaseM163641i.beginTransaction();
            zM54466G = true;
            for (TopicHistory topicHistory : historyList) {
                zM54466G = m54470j(topicHistory.getUid(), topicHistory.getGroupId(), topicHistory.getGroupBBSId(), topicHistory.getUuid()) ? m54466G(topicHistory) : m54485z(topicHistory);
                if (!zM54466G) {
                    break;
                }
            }
            if (zM54466G) {
                sQLiteDatabaseM163641i.setTransactionSuccessful();
            }
            sQLiteDatabaseM163641i.endTransaction();
        } catch (Throwable th2) {
            throw th2;
        }
        return zM54466G;
    }

    /* renamed from: B */
    public boolean m54461B(TopicHistory topicHistory) {
        synchronized (this) {
            try {
                if (m54470j(topicHistory.getUid(), topicHistory.getGroupId(), topicHistory.getGroupBBSId(), topicHistory.getUuid())) {
                    return m54465F(topicHistory);
                }
                return m54484y(topicHistory);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: E */
    public boolean m54464E(String state, String uid, String groupId, String groupBBSId) {
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
                boolean z11 = true;
                if (!C26117w.m106865q(groupId)) {
                    String str = m54479t() + " AND " + C14138b0.f48518B + " = 1";
                    String[] strArr = {uid, groupId};
                    if ((!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C14138b0.f48522d, str, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C14138b0.f48522d, str, strArr)) <= 0) {
                        z11 = false;
                    }
                    return z11;
                }
                if (C26117w.m106865q(groupBBSId)) {
                    return false;
                }
                String str2 = m54480u() + " AND " + C14138b0.f48518B + " = 1";
                String[] strArr2 = {uid, groupBBSId};
                if ((!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C14138b0.f48522d, str2, strArr2) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C14138b0.f48522d, str2, strArr2)) <= 0) {
                    z11 = false;
                }
                return z11;
            } finally {
            }
        }
    }

    /* renamed from: l */
    public List<TopicHistory> m54472l(String uid, String groupId, String groupBBSId) {
        Exception exc;
        Cursor cursorQuery;
        synchronized (this) {
            Cursor cursor = null;
            try {
                try {
                    SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
                    if (!C26117w.m106867s(groupId)) {
                        String strM54479t = m54479t();
                        String[] strArr = {uid, groupId};
                        cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C14138b0.f48522d, null, strM54479t, strArr, null, null, "updatetime desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C14138b0.f48522d, null, strM54479t, strArr, null, null, "updatetime desc");
                    } else if (C26117w.m106867s(groupBBSId)) {
                        cursorQuery = null;
                    } else {
                        String strM54480u = m54480u();
                        String[] strArr2 = {uid, groupBBSId};
                        cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C14138b0.f48522d, null, strM54480u, strArr2, null, null, "updatetime desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C14138b0.f48522d, null, strM54480u, strArr2, null, null, "updatetime desc");
                    }
                } catch (Exception e11) {
                    exc = e11;
                }
                if (cursorQuery == null) {
                    return null;
                }
                try {
                    if (Build.VERSION.SDK_INT >= 28) {
                        C14149k.m54458a();
                        ((AbstractWindowedCursor) cursorQuery).setWindow(C7679a.m29061a("test", 5000000L));
                    }
                } catch (Exception e12) {
                    cursor = cursorQuery;
                    exc = e12;
                    C6335d.m22919d().mo22955z("getAllById", exc);
                    cursorQuery = cursor;
                    return query(cursorQuery, f48578c);
                }
                return query(cursorQuery, f48578c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: n */
    public static C14150l m54459n(Context context) {
        return new C14150l(context.getApplicationContext());
    }

    /* renamed from: C */
    public boolean m54462C(String uid, String groupId, String groupBBSId) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        if (!C26117w.m106865q(groupId)) {
            String strM54479t = m54479t();
            String[] strArr = {uid, groupId};
            return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C14138b0.f48522d, strM54479t, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C14138b0.f48522d, strM54479t, strArr)) > 0;
        }
        if (!C26117w.m106865q(groupBBSId)) {
            String strM54480u = m54480u();
            String[] strArr2 = {uid, groupBBSId};
            if ((!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C14138b0.f48522d, strM54480u, strArr2) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C14138b0.f48522d, strM54480u, strArr2)) > 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: D */
    public boolean m54463D(String uid, String groupId, String groupBBSId, String uuid) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        if (!C26117w.m106865q(groupId)) {
            String strM54477r = m54477r();
            String[] strArr = {uid, groupId, uuid};
            return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C14138b0.f48522d, strM54477r, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C14138b0.f48522d, strM54477r, strArr)) > 0;
        }
        if (!C26117w.m106865q(groupBBSId)) {
            String strM54478s = m54478s();
            String[] strArr2 = {uid, groupBBSId, uuid};
            if ((!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C14138b0.f48522d, strM54478s, strArr2) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C14138b0.f48522d, strM54478s, strArr2)) > 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: F */
    public boolean m54465F(TopicHistory topicHistory) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        ContentValues contentValuesM54468h = m54468h(topicHistory);
        contentValuesM54468h.put(C14138b0.f48540v, Long.valueOf(System.currentTimeMillis()));
        if (!C26117w.m106865q(topicHistory.getGroupId())) {
            String strM54477r = m54477r();
            String[] strArr = {topicHistory.getUid(), topicHistory.getGroupId(), topicHistory.getUuid()};
            return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C14138b0.f48522d, contentValuesM54468h, strM54477r, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C14138b0.f48522d, contentValuesM54468h, strM54477r, strArr)) > 0;
        }
        if (!C26117w.m106865q(topicHistory.getGroupBBSId())) {
            String strM54478s = m54478s();
            String[] strArr2 = {topicHistory.getUid(), topicHistory.getGroupBBSId(), topicHistory.getUuid()};
            if ((!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C14138b0.f48522d, contentValuesM54468h, strM54478s, strArr2) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C14138b0.f48522d, contentValuesM54468h, strM54478s, strArr2)) > 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: G */
    public boolean m54466G(TopicHistory topicHistory) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        ContentValues contentValuesM54468h = m54468h(topicHistory);
        if (!C26117w.m106865q(topicHistory.getGroupId())) {
            String strM54477r = m54477r();
            String[] strArr = {topicHistory.getUid(), topicHistory.getGroupId(), topicHistory.getUuid()};
            return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C14138b0.f48522d, contentValuesM54468h, strM54477r, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C14138b0.f48522d, contentValuesM54468h, strM54477r, strArr)) > 0;
        }
        if (!C26117w.m106865q(topicHistory.getGroupBBSId())) {
            String strM54478s = m54478s();
            String[] strArr2 = {topicHistory.getUid(), topicHistory.getGroupBBSId(), topicHistory.getUuid()};
            if ((!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C14138b0.f48522d, contentValuesM54468h, strM54478s, strArr2) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C14138b0.f48522d, contentValuesM54468h, strM54478s, strArr2)) > 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    public void m54467g() {
        this.f48579b.shutdown();
    }

    /* renamed from: h */
    public final ContentValues m54468h(TopicHistory topicHistory) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("uid", topicHistory.getUid());
        contentValues.put("groupId", topicHistory.getGroupId());
        contentValues.put("groupBBSId", topicHistory.getGroupBBSId());
        contentValues.put(C14138b0.f48526h, topicHistory.getContent());
        contentValues.put(C14138b0.f48525g, topicHistory.getTitle());
        contentValues.put(C14138b0.f48527i, topicHistory.getSelectImg());
        contentValues.put("attachments", topicHistory.getAttachments());
        contentValues.put("temp_attachment", topicHistory.getTempAttachment_str());
        contentValues.put("uuid", topicHistory.getUuid());
        contentValues.put("is_normal_save", Integer.valueOf(topicHistory.getIsNormalSave()));
        contentValues.put("rtf_content", topicHistory.getRtfContent());
        contentValues.put(C14138b0.f48534p, Integer.valueOf(topicHistory.getIsRtf()));
        contentValues.put(C14138b0.f48535q, topicHistory.getmFordId());
        contentValues.put("chapterId", topicHistory.getChapterId());
        contentValues.put(C14138b0.f48538t, topicHistory.getDescribes());
        contentValues.put("tags", topicHistory.getTags());
        contentValues.put(C14138b0.f48541w, topicHistory.getNoteContent());
        contentValues.put(C14138b0.f48542x, Integer.valueOf(topicHistory.getIsEdit()));
        contentValues.put("folder_uuid", topicHistory.getFolder_uuid());
        contentValues.put(C14138b0.f48544z, topicHistory.getLabel_list());
        contentValues.put(C14138b0.f48517A, Integer.valueOf(topicHistory.getTopicSync()));
        contentValues.put(C14138b0.f48518B, Integer.valueOf(topicHistory.getTopicState()));
        contentValues.put(C14138b0.f48519C, topicHistory.getContent_imgs());
        return contentValues;
    }

    /* renamed from: i */
    public void m54469i(TopicHistory history) {
        this.f48579b.execute(m54476q(history));
    }

    /* renamed from: j */
    public boolean m54470j(String uid, String groupId, String groupBBSId, String uuid) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        if (!C26117w.m106865q(groupId)) {
            String strM54477r = m54477r();
            String[] strArr = {uid, groupId, uuid};
            Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C14138b0.f48522d, null, strM54477r, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C14138b0.f48522d, null, strM54477r, strArr, null, null, null);
            if (Build.VERSION.SDK_INT >= 28 && cursorQuery != null) {
                ((AbstractWindowedCursor) cursorQuery).setWindow(C7679a.m29061a("test", 5000000L));
            }
            return exist(cursorQuery);
        }
        if (C26117w.m106865q(groupBBSId)) {
            return false;
        }
        String strM54478s = m54478s();
        String[] strArr2 = {uid, groupBBSId, uuid};
        Cursor cursorQuery2 = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C14138b0.f48522d, null, strM54478s, strArr2, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C14138b0.f48522d, null, strM54478s, strArr2, null, null, null);
        if (Build.VERSION.SDK_INT >= 28 && cursorQuery2 != null) {
            ((AbstractWindowedCursor) cursorQuery2).setWindow(C7679a.m29061a("test", 5000000L));
        }
        return exist(cursorQuery2);
    }

    /* renamed from: k */
    public List<TopicHistory> m54471k(String uid) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String strM54483x = m54483x();
        String[] strArr = {uid};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C14138b0.f48522d, null, strM54483x, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C14138b0.f48522d, null, strM54483x, strArr, null, null, null);
        if (Build.VERSION.SDK_INT >= 28 && cursorQuery != null) {
            ((AbstractWindowedCursor) cursorQuery).setWindow(C7679a.m29061a("test", 5000000L));
        }
        return query(cursorQuery, f48578c);
    }

    /* renamed from: o */
    public List<TopicHistory> m54474o(String uid, String groupId, String groupBBSId) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        if (!C26117w.m106867s(groupId)) {
            String strM54481v = m54481v();
            String[] strArr = {uid, groupId, "1"};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C14138b0.f48522d, null, strM54481v, strArr, null, null, "updatetime desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C14138b0.f48522d, null, strM54481v, strArr, null, null, "updatetime desc");
        } else if (C26117w.m106867s(groupBBSId)) {
            cursorQuery = null;
        } else {
            String strM54482w = m54482w();
            String[] strArr2 = {uid, groupBBSId, "1"};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C14138b0.f48522d, null, strM54482w, strArr2, null, null, "updatetime desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C14138b0.f48522d, null, strM54482w, strArr2, null, null, "updatetime desc");
        }
        if (cursorQuery == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            ((AbstractWindowedCursor) cursorQuery).setWindow(C7679a.m29061a("test", 5000000L));
        }
        return query(cursorQuery, f48578c);
    }

    /* renamed from: p */
    public TopicHistory m54475p(String uid, String groupId, String groupBBSId, String uuid) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        if (!C26117w.m106865q(groupId)) {
            String strM54477r = m54477r();
            String[] strArr = {uid, groupId, uuid};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C14138b0.f48522d, null, strM54477r, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C14138b0.f48522d, null, strM54477r, strArr, null, null, null);
        } else {
            if (C26117w.m106865q(groupBBSId)) {
                return null;
            }
            String strM54478s = m54478s();
            String[] strArr2 = {uid, groupBBSId, uuid};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C14138b0.f48522d, null, strM54478s, strArr2, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C14138b0.f48522d, null, strM54478s, strArr2, null, null, null);
        }
        if (Build.VERSION.SDK_INT >= 28 && cursorQuery != null) {
            ((AbstractWindowedCursor) cursorQuery).setWindow(C7679a.m29061a("test", 5000000L));
        }
        return (TopicHistory) get(cursorQuery, f48578c);
    }

    /* renamed from: q */
    public final Runnable m54476q(final TopicHistory topicHistory) {
        return new b(topicHistory);
    }

    /* renamed from: r */
    public final String m54477r() {
        return m54483x() + " AND groupId = ? AND uuid = ?";
    }

    /* renamed from: s */
    public final String m54478s() {
        return m54483x() + " AND groupBBSId = ? AND uuid = ?";
    }

    /* renamed from: t */
    public final String m54479t() {
        return m54483x() + " AND groupId = ?";
    }

    /* renamed from: u */
    public final String m54480u() {
        return m54483x() + " AND groupBBSId = ?";
    }

    /* renamed from: v */
    public final String m54481v() {
        return m54479t() + " AND is_normal_save = ?";
    }

    /* renamed from: w */
    public final String m54482w() {
        return m54480u() + " AND is_normal_save = ?";
    }

    /* renamed from: x */
    public final String m54483x() {
        return "uid = ? ";
    }

    /* renamed from: y */
    public boolean m54484y(TopicHistory topicHistory) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        ContentValues contentValuesM54468h = m54468h(topicHistory);
        long jCurrentTimeMillis = System.currentTimeMillis();
        contentValuesM54468h.put(C14138b0.f48539u, Long.valueOf(jCurrentTimeMillis));
        contentValuesM54468h.put(C14138b0.f48540v, Long.valueOf(jCurrentTimeMillis));
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(C14138b0.f48522d, null, contentValuesM54468h) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C14138b0.f48522d, null, contentValuesM54468h)) > 0;
    }

    /* renamed from: z */
    public boolean m54485z(TopicHistory topicHistory) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        ContentValues contentValuesM54468h = m54468h(topicHistory);
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(C14138b0.f48522d, null, contentValuesM54468h) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C14138b0.f48522d, null, contentValuesM54468h)) > 0;
    }

    public C14150l(Context context) throws SQLException {
        super(context);
        this.f48579b = Executors.newCachedThreadPool();
        C6761a.m24577f(this.f146790a.m163641i(), new C14138b0(), C14138b0.f48522d);
    }

    /* renamed from: m */
    public int m54473m(String groupId, String groupBBSId) {
        Cursor cursorRawQuery;
        int i11 = 0;
        if (C26117w.m106867s(groupId) && C26117w.m106867s(groupBBSId)) {
            return 0;
        }
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        if (!C26117w.m106867s(groupId)) {
            String[] strArr = {AccountManager.m97946E().m97969F().getUid(), groupId};
            if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
                cursorRawQuery = sQLiteDatabaseM163640h.rawQuery("select count(1) from newTopic where uid =? and groupId =?", strArr);
            } else {
                cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, "select count(1) from newTopic where uid =? and groupId =?", strArr);
            }
        } else if (!C26117w.m106867s(groupBBSId)) {
            String[] strArr2 = {AccountManager.m97946E().m97969F().getUid(), groupBBSId};
            if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
                cursorRawQuery = sQLiteDatabaseM163640h.rawQuery("select count(1) from newTopic where uid =? and groupBBSId =?", strArr2);
            } else {
                cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, "select count(1) from newTopic where uid =? and groupBBSId =?", strArr2);
            }
        } else {
            cursorRawQuery = null;
        }
        if (Build.VERSION.SDK_INT >= 28 && cursorRawQuery != null) {
            ((AbstractWindowedCursor) cursorRawQuery).setWindow(C7679a.m29061a("test", 5000000L));
        }
        if (cursorRawQuery != null) {
            if (cursorRawQuery.moveToNext()) {
                i11 = cursorRawQuery.getInt(0);
            }
            cursorRawQuery.close();
        }
        return i11;
    }
}
