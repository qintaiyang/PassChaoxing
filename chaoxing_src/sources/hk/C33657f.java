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
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import io.noties.markwon.image.C34306j;
import java.util.List;
import tg.C40293l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: hk.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C33657f extends C40293l {

    /* renamed from: b */
    public static C33657f f128551b;

    /* renamed from: c */
    public static final InterfaceC6764d<NoticeInfo> f128552c = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: hk.f$a */
    public class a extends AbstractC6762b<NoticeInfo> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public NoticeInfo mo4261a(Cursor cursor) throws SQLiteException {
            NoticeInfo noticeInfo = new NoticeInfo();
            noticeInfo.setId(m24590e(cursor, "id"));
            noticeInfo.setTitle(m24593h(cursor, "title"));
            noticeInfo.setContent(m24593h(cursor, "content"));
            noticeInfo.setImgStr(m24593h(cursor, "imgs"));
            noticeInfo.setCreaterPuid(m24590e(cursor, "createrPuid"));
            noticeInfo.setInsertTime(m24591f(cursor, "insertTime"));
            noticeInfo.setCreaterName(m24593h(cursor, "createrName"));
            noticeInfo.setToNameStr(m24593h(cursor, "toNames"));
            noticeInfo.setAttachment(m24593h(cursor, "attachment"));
            noticeInfo.setSourceType(m24590e(cursor, "sourceType"));
            noticeInfo.setTag(m24593h(cursor, "tag"));
            noticeInfo.setReplyStr(m24593h(cursor, "reply"));
            noticeInfo.setIdCode(m24593h(cursor, "idCode"));
            noticeInfo.setSend_sign(m24590e(cursor, "send_sign"));
            noticeInfo.setCount_all(m24590e(cursor, "count_all"));
            noticeInfo.setCount_read(m24590e(cursor, "count_read"));
            noticeInfo.setLogo(m24593h(cursor, "logo"));
            noticeInfo.setIsread(m24590e(cursor, "isread"));
            noticeInfo.setLetterMode(m24593h(cursor, "letterMode"));
            noticeInfo.setAllowComments(m24590e(cursor, "allowComments"));
            noticeInfo.setReceiverArrayStr(m24593h(cursor, "receiverArray"));
            noticeInfo.setToccStr(m24593h(cursor, "tocc"));
            noticeInfo.setEditorId(m24593h(cursor, "editor_data_id"));
            noticeInfo.setIsRtf(m24590e(cursor, "is_rtf"));
            noticeInfo.setRtf_content(m24593h(cursor, "rtf_content"));
            noticeInfo.setExtendParamStr(m24593h(cursor, "extend_param"));
            noticeInfo.setIssuingDeptId(m24593h(cursor, "issuing_dept_id"));
            noticeInfo.setRedDot(m24590e(cursor, "redDot"));
            return noticeInfo;
        }
    }

    /* renamed from: l */
    public static synchronized C33657f m136053l(Context context) {
        try {
            if (f128551b == null) {
                f128551b = new C33657f(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f128551b;
    }

    public boolean delete(String id2) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        String[] strArr = {id2, AccountManager.m97946E().m97969F().getPuid()};
        if (C0264s.m968a(sQLiteDatabaseM163641i)) {
            NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C33664m.f128602d, "id=? and puid =?", strArr);
            return true;
        }
        sQLiteDatabaseM163641i.delete(C33664m.f128602d, "id=? and puid =?", strArr);
        return true;
    }

    /* renamed from: g */
    public final ContentValues m136054g(NoticeInfo noticeInfo) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("puid", AccountManager.m97946E().m97969F().getPuid());
        contentValues.put("id", String.valueOf(noticeInfo.getId()));
        contentValues.put("title", noticeInfo.getTitle());
        contentValues.put("content", noticeInfo.getContent());
        contentValues.put("imgs", noticeInfo.getImgStr());
        contentValues.put("createrPuid", Integer.valueOf(noticeInfo.getCreaterPuid()));
        contentValues.put("insertTime", Long.valueOf(noticeInfo.getInsertTime()));
        contentValues.put("createrName", noticeInfo.getCreaterName());
        contentValues.put("toNames", noticeInfo.getToNameStr());
        contentValues.put("attachment", noticeInfo.getAttachment());
        contentValues.put("sourceType", Integer.valueOf(noticeInfo.getSourceType()));
        contentValues.put("tag", noticeInfo.getTag());
        contentValues.put("reply", noticeInfo.getReplyStr());
        contentValues.put("idCode", noticeInfo.getIdCode());
        contentValues.put("send_sign", Integer.valueOf(noticeInfo.getSend_sign()));
        contentValues.put("count_all", Integer.valueOf(noticeInfo.getCount_all()));
        contentValues.put("count_read", Integer.valueOf(noticeInfo.getCount_read()));
        contentValues.put("logo", noticeInfo.getLogo());
        contentValues.put("isread", Integer.valueOf(noticeInfo.getIsread()));
        contentValues.put("letterMode", noticeInfo.getLetterMode());
        contentValues.put("allowComments", Integer.valueOf(noticeInfo.getAllowComments()));
        contentValues.put("receiverArray", noticeInfo.getReceiverArrayStr());
        contentValues.put("tocc", noticeInfo.getToccStr());
        contentValues.put("editor_data_id", noticeInfo.getEditorId());
        contentValues.put("is_rtf", Integer.valueOf(noticeInfo.getIsRtf()));
        contentValues.put("rtf_content", noticeInfo.getRtf_content());
        contentValues.put("extend_param", noticeInfo.getExtendParamStr());
        contentValues.put("issuing_dept_id", noticeInfo.getIssuingDeptId());
        contentValues.put("redDot", Integer.valueOf(noticeInfo.getRedDot()));
        return contentValues;
    }

    /* renamed from: h */
    public boolean m136055h() throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        String[] strArr = {"0", AccountManager.m97946E().m97969F().getPuid()};
        if (C0264s.m968a(sQLiteDatabaseM163641i)) {
            NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C33664m.f128602d, "send_sign =? and puid =?", strArr);
            return true;
        }
        sQLiteDatabaseM163641i.delete(C33664m.f128602d, "send_sign =? and puid =?", strArr);
        return true;
    }

    /* renamed from: i */
    public boolean m136056i() throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        String[] strArr = {"1", AccountManager.m97946E().m97969F().getPuid()};
        if (C0264s.m968a(sQLiteDatabaseM163641i)) {
            NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C33664m.f128602d, "send_sign =? and puid =?", strArr);
            return true;
        }
        sQLiteDatabaseM163641i.delete(C33664m.f128602d, "send_sign =? and puid =?", strArr);
        return true;
    }

    /* renamed from: j */
    public int m136057j() {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid()};
        Cursor cursorRawQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery("select count(1) from noticeinfo where puid =?", strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, "select count(1) from noticeinfo where puid =?", strArr);
        int i11 = 0;
        if (cursorRawQuery != null && cursorRawQuery.moveToNext()) {
            i11 = cursorRawQuery.getInt(0);
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        return i11;
    }

    /* renamed from: k */
    public List<NoticeInfo> m136058k() {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid()};
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33664m.f128602d, null, "puid =?", strArr, null, null, "insertTime desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33664m.f128602d, null, "puid =?", strArr, null, null, "insertTime desc"), f128552c);
    }

    /* renamed from: m */
    public NoticeInfo m136059m(String id2) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {id2, AccountManager.m97946E().m97969F().getPuid()};
        return (NoticeInfo) get(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33664m.f128602d, null, "id =? and puid =?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33664m.f128602d, null, "id =? and puid =?", strArr, null, null, null), f128552c);
    }

    /* renamed from: n */
    public boolean m136060n(NoticeInfo noticeInfo) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        if (noticeInfo.getInsertTime() <= 0) {
            noticeInfo.setInsertTime(System.currentTimeMillis());
        }
        ContentValues contentValuesM136054g = m136054g(noticeInfo);
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(C33664m.f128602d, null, contentValuesM136054g) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C33664m.f128602d, null, contentValuesM136054g)) > 0;
    }

    /* renamed from: o */
    public boolean m136061o(NoticeInfo noticeInfo) {
        if (noticeInfo == null) {
            return false;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(noticeInfo.getId());
        sb2.append("");
        return m136059m(sb2.toString()) != null ? m136063q(noticeInfo) : m136060n(noticeInfo);
    }

    /* renamed from: p */
    public List<NoticeInfo> m136062p(String kw2) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String str = C34306j.f129810a + kw2 + C34306j.f129810a;
        String[] strArr = {str, str, AccountManager.m97946E().m97969F().getPuid()};
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33664m.f128602d, null, "(title like ? or content like ?) and puid =?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33664m.f128602d, null, "(title like ? or content like ?) and puid =?", strArr, null, null, null), f128552c);
    }

    /* renamed from: q */
    public boolean m136063q(NoticeInfo noticeInfo) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        ContentValues contentValuesM136054g = m136054g(noticeInfo);
        String[] strArr = {noticeInfo.getId() + "", AccountManager.m97946E().m97969F().getPuid()};
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C33664m.f128602d, contentValuesM136054g, "id=? and puid =?", strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C33664m.f128602d, contentValuesM136054g, "id=? and puid =?", strArr)) > 0;
    }

    public C33657f(Context context) {
        super(context);
    }
}
