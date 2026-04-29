package hk;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import androidx.activity.C0264s;
import com.chaoxing.core.dao.AbstractC6762b;
import com.chaoxing.core.dao.InterfaceC6764d;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import ie.C33960f;
import io.noties.markwon.image.C34306j;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import tg.C40293l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: hk.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C33658g extends C40293l {

    /* renamed from: b */
    public static C33658g f128553b;

    /* renamed from: c */
    public static final InterfaceC6764d<NoticeInfo> f128554c = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: hk.g$a */
    public class a extends AbstractC6762b<NoticeInfo> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public NoticeInfo mo4261a(Cursor cursor) throws SQLiteException {
            NoticeInfo noticeInfo = new NoticeInfo();
            noticeInfo.setUu_id(m24593h(cursor, C33665n.f128645e));
            noticeInfo.setId(m24590e(cursor, "id"));
            noticeInfo.setLogo(m24593h(cursor, "logo"));
            noticeInfo.setTitle(m24593h(cursor, "title"));
            noticeInfo.setContent(m24593h(cursor, "content"));
            noticeInfo.setImgStr(m24593h(cursor, "imgs"));
            noticeInfo.setCreaterPuid(m24590e(cursor, "createrPuid"));
            noticeInfo.setInsertTime(m24591f(cursor, "insertTime"));
            noticeInfo.setCreaterName(m24593h(cursor, "createrName"));
            noticeInfo.setToNameStr(m24593h(cursor, "toNames"));
            noticeInfo.setToclazzs(m24593h(cursor, C33665n.f128655o));
            noticeInfo.setAttachment(m24593h(cursor, "attachment"));
            noticeInfo.setSourceType(m24590e(cursor, "sourceType"));
            noticeInfo.setTag(m24593h(cursor, "tag"));
            noticeInfo.setShareUrl(m24593h(cursor, C33665n.f128659s));
            noticeInfo.setReplyStr(m24593h(cursor, "reply"));
            noticeInfo.setReceiverArrayStr(m24593h(cursor, "receiverArray"));
            noticeInfo.setToccStr(m24593h(cursor, "tocc"));
            noticeInfo.setSourceUrl(m24593h(cursor, "sourceUrl"));
            noticeInfo.setIdCode(m24593h(cursor, "idCode"));
            noticeInfo.setSelPersonInfo(m24593h(cursor, C33665n.f128666z));
            noticeInfo.setSelPersonInfoCs(m24593h(cursor, C33665n.f128625A));
            noticeInfo.setType_notice(m24593h(cursor, C33665n.f128626B));
            noticeInfo.setLetterMode(m24593h(cursor, "letterMode"));
            noticeInfo.setAllowComments(m24590e(cursor, "allowComments"));
            noticeInfo.setDraft_type(m24590e(cursor, C33665n.f128629E));
            noticeInfo.setIsNormalSave(m24590e(cursor, "is_normal_save"));
            noticeInfo.setEditorId(m24593h(cursor, "editor_data_id"));
            noticeInfo.setIsRtf(m24590e(cursor, "is_rtf"));
            noticeInfo.setRtf_content(m24593h(cursor, "rtf_content"));
            noticeInfo.setIssuingId(m24593h(cursor, C33665n.f128634J));
            noticeInfo.setIsSync(m24590e(cursor, "is_sync"));
            noticeInfo.setDelete(m24590e(cursor, C33665n.f128636L));
            noticeInfo.setRemindInfo(m24593h(cursor, "remindInfo"));
            noticeInfo.setCourse_name(m24593h(cursor, "course_name"));
            noticeInfo.setSendTime(m24591f(cursor, "sendTime"));
            noticeInfo.setExtendParamStr(m24593h(cursor, "extend_param"));
            noticeInfo.setSendType(m24590e(cursor, "sendType"));
            return noticeInfo;
        }
    }

    public boolean delete(String uu_id) {
        NoticeInfo noticeInfoM136073n;
        if (uu_id == null || (noticeInfoM136073n = m136073n(uu_id)) == null) {
            return false;
        }
        noticeInfoM136073n.setDelete(1);
        noticeInfoM136073n.setIsNormalSave(0);
        return m136081w(noticeInfoM136073n);
    }

    /* renamed from: j */
    public boolean m136069j(NoticeInfo draft) {
        if (draft == null) {
            return false;
        }
        draft.setDelete(0);
        draft.setIsNormalSave(0);
        return m136081w(draft);
    }

    /* renamed from: g */
    private void m136065g(Cursor cursor) {
        if (cursor != null) {
            cursor.close();
        }
    }

    /* renamed from: h */
    private ContentValues m136066h(NoticeInfo noticeInfo) {
        ContentValues contentValues = new ContentValues();
        if (C26117w.m106867s(noticeInfo.getUu_id())) {
            contentValues.put(C33665n.f128645e, UUID.randomUUID().toString());
        } else {
            contentValues.put(C33665n.f128645e, noticeInfo.getUu_id());
        }
        contentValues.put("id", String.valueOf(noticeInfo.getId()));
        contentValues.put("logo", noticeInfo.getLogo());
        contentValues.put("title", noticeInfo.getTitle());
        contentValues.put("content", noticeInfo.getContent());
        contentValues.put("imgs", noticeInfo.getImgStr());
        contentValues.put("createrPuid", Integer.valueOf(noticeInfo.getCreaterPuid()));
        contentValues.put("insertTime", Long.valueOf(noticeInfo.getInsertTime()));
        contentValues.put("createrName", noticeInfo.getCreaterName());
        contentValues.put("toNames", noticeInfo.getToNameStr());
        contentValues.put(C33665n.f128655o, noticeInfo.getToclazzs());
        contentValues.put("attachment", noticeInfo.getAttachment());
        contentValues.put("sourceType", Integer.valueOf(noticeInfo.getSourceType()));
        contentValues.put("tag", noticeInfo.getTag());
        contentValues.put(C33665n.f128659s, noticeInfo.getShareUrl());
        contentValues.put("reply", noticeInfo.getReplyStr());
        contentValues.put("receiverArray", noticeInfo.getReceiverArrayStr());
        contentValues.put("tocc", noticeInfo.getToccStr());
        contentValues.put("sourceUrl", noticeInfo.getSourceUrl());
        contentValues.put("idCode", noticeInfo.getIdCode());
        contentValues.put(C33665n.f128666z, noticeInfo.getSelPersonInfo());
        contentValues.put(C33665n.f128625A, noticeInfo.getSelPersonInfoCs());
        contentValues.put(C33665n.f128626B, noticeInfo.getType_notice());
        contentValues.put("letterMode", noticeInfo.getLetterMode());
        contentValues.put("allowComments", Integer.valueOf(noticeInfo.getAllowComments()));
        contentValues.put(C33665n.f128629E, Integer.valueOf(noticeInfo.getDraft_type()));
        contentValues.put("is_normal_save", Integer.valueOf(noticeInfo.getIsNormalSave()));
        contentValues.put("editor_data_id", noticeInfo.getEditorId());
        contentValues.put("is_rtf", Integer.valueOf(noticeInfo.getIsRtf()));
        contentValues.put("rtf_content", noticeInfo.getRtf_content());
        contentValues.put(C33665n.f128634J, noticeInfo.getIssuingId());
        contentValues.put("is_sync", Integer.valueOf(noticeInfo.getIsSync()));
        contentValues.put(C33665n.f128636L, Integer.valueOf(noticeInfo.getDelete()));
        contentValues.put("remindInfo", noticeInfo.getRemindInfo());
        contentValues.put("course_name", noticeInfo.getCourse_name());
        contentValues.put("sendTime", Long.valueOf(noticeInfo.getSendTime()));
        contentValues.put("extend_param", noticeInfo.getExtendParamStr());
        contentValues.put("sendType", Integer.valueOf(noticeInfo.getSendType()));
        return contentValues;
    }

    /* renamed from: o */
    public static synchronized C33658g m136067o(Context context) {
        try {
            if (f128553b == null) {
                f128553b = new C33658g(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f128553b;
    }

    public boolean exist(String uu_id) throws SQLiteException {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid(), uu_id};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33665n.f128644d, null, "createrPuid =? and uu_id =?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33665n.f128644d, null, "createrPuid =? and uu_id =?", strArr, null, null, null);
        boolean zExist = exist(cursorQuery);
        m136065g(cursorQuery);
        return zExist;
    }

    /* renamed from: i */
    public void m136068i(int draft_type) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid(), draft_type + ""};
        if (C0264s.m968a(sQLiteDatabaseM163641i)) {
            NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C33665n.f128644d, "createrPuid =? AND draft_type =?", strArr);
        } else {
            sQLiteDatabaseM163641i.delete(C33665n.f128644d, "createrPuid =? AND draft_type =?", strArr);
        }
    }

    /* renamed from: k */
    public int m136070k() {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid()};
        Cursor cursorRawQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery("select count(1) from draft_noticeinfo where createrPuid =?", strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, "select count(1) from draft_noticeinfo where createrPuid =?", strArr);
        int i11 = 0;
        if (cursorRawQuery != null && cursorRawQuery.moveToNext()) {
            i11 = cursorRawQuery.getInt(0);
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        return i11;
    }

    /* renamed from: l */
    public List<NoticeInfo> m136071l(int draft_type) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid(), draft_type + "", "0"};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33665n.f128644d, null, "createrPuid =? and draft_type =? and (is_delete =? or is_delete is null)", strArr, null, null, "insertTime desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33665n.f128644d, null, "createrPuid =? and draft_type =? and (is_delete =? or is_delete is null)", strArr, null, null, "insertTime desc");
        List<NoticeInfo> listQuery = query(cursorQuery, f128554c);
        m136065g(cursorQuery);
        return listQuery;
    }

    /* renamed from: m */
    public NoticeInfo m136072m(String id2) {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid(), id2};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.query(C33665n.f128644d, null, "createrPuid =? and id =?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163641i, C33665n.f128644d, null, "createrPuid =? and id =?", strArr, null, null, null);
        NoticeInfo noticeInfo = (NoticeInfo) get(cursorQuery, f128554c);
        m136065g(cursorQuery);
        return noticeInfo;
    }

    /* renamed from: n */
    public NoticeInfo m136073n(String uu_id) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid(), uu_id};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33665n.f128644d, null, "createrPuid =? and uu_id =?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33665n.f128644d, null, "createrPuid =? and uu_id =?", strArr, null, null, null);
        NoticeInfo noticeInfo = (NoticeInfo) get(cursorQuery, f128554c);
        m136065g(cursorQuery);
        return noticeInfo;
    }

    /* renamed from: p */
    public List<NoticeInfo> m136074p() throws SQLiteException {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid(), "0", "0", "0"};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33665n.f128644d, null, "createrPuid =? and draft_type =? and is_normal_save =? and (is_sync =? or is_sync is null)", strArr, null, null, "insertTime desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33665n.f128644d, null, "createrPuid =? and draft_type =? and is_normal_save =? and (is_sync =? or is_sync is null)", strArr, null, null, "insertTime desc");
        List<NoticeInfo> listQuery = query(cursorQuery, f128554c);
        m136065g(cursorQuery);
        return listQuery;
    }

    /* renamed from: q */
    public List<NoticeInfo> m136075q() {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid(), "0", "1", "0"};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33665n.f128644d, null, "createrPuid =? and draft_type =? and is_normal_save =? and (is_delete =? or is_delete is null)", strArr, null, null, "insertTime desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33665n.f128644d, null, "createrPuid =? and draft_type =? and is_normal_save =? and (is_delete =? or is_delete is null)", strArr, null, null, "insertTime desc");
        List<NoticeInfo> listQuery = query(cursorQuery, f128554c);
        m136065g(cursorQuery);
        return listQuery;
    }

    /* renamed from: r */
    public final String m136076r(List<String> puids) {
        StringBuilder sb2 = new StringBuilder();
        if (!C33960f.m137131g(puids)) {
            Iterator<String> it = puids.iterator();
            while (it.hasNext()) {
                sb2.append(" or selPersonInfo like " + ("'%\"puid\":\"" + it.next() + "\"%'"));
            }
        }
        return sb2.toString();
    }

    /* renamed from: s */
    public boolean m136077s(NoticeInfo noticeInfo) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        if (noticeInfo.getInsertTime() <= 0) {
            noticeInfo.setInsertTime(System.currentTimeMillis());
        }
        ContentValues contentValuesM136066h = m136066h(noticeInfo);
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(C33665n.f128644d, null, contentValuesM136066h) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C33665n.f128644d, null, contentValuesM136066h)) > 0;
    }

    /* renamed from: t */
    public boolean m136078t(NoticeInfo noticeInfo) {
        if (noticeInfo == null) {
            return false;
        }
        return exist(noticeInfo.getUu_id()) ? m136081w(noticeInfo) : m136077s(noticeInfo);
    }

    /* renamed from: u */
    public boolean m136079u(String uu_id) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid(), uu_id};
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C33665n.f128644d, "createrPuid =? AND uu_id =?", strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C33665n.f128644d, "createrPuid =? AND uu_id =?", strArr)) > 0;
    }

    /* renamed from: v */
    public List<NoticeInfo> m136080v(String kw2, int draft_type, List<String> puids) throws SQLiteException {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String str = C34306j.f129810a + kw2 + C34306j.f129810a;
        String strM136076r = m136076r(puids);
        String puid = AccountManager.m97946E().m97969F().getPuid();
        String str2 = "(title like ? or content like ? or toNames like ? " + strM136076r + ") and createrPuid =? and " + C33665n.f128629E + " =? and (" + C33665n.f128636L + " =? or " + C33665n.f128636L + " is null)";
        String[] strArr = {str, str, str, puid, draft_type + "", "0"};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33665n.f128644d, null, str2, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33665n.f128644d, null, str2, strArr, null, null, null);
        List<NoticeInfo> listQuery = query(cursorQuery, f128554c);
        m136065g(cursorQuery);
        return listQuery;
    }

    /* renamed from: w */
    public boolean m136081w(NoticeInfo noticeInfo) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        ContentValues contentValuesM136066h = m136066h(noticeInfo);
        String[] strArr = {noticeInfo.getUu_id()};
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C33665n.f128644d, contentValuesM136066h, "uu_id =?", strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C33665n.f128644d, contentValuesM136066h, "uu_id =?", strArr)) > 0;
    }

    public C33658g(Context context) {
        super(context);
    }
}
