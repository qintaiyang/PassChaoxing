package hk;

import android.content.ContentValues;
import android.content.Context;
import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Build;
import android.text.TextUtils;
import androidx.activity.C0264s;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.C6759c;
import com.chaoxing.core.dao.AbstractC6762b;
import com.chaoxing.core.dao.InterfaceC6764d;
import com.chaoxing.libhtmleditor.dao.C7679a;
import com.chaoxing.mobile.notify.C19065e;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.notify.bean.Folders;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import com.tencent.connect.common.Constants;
import ie.C33960f;
import io.noties.markwon.image.C34306j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import tg.C40293l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: hk.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C33659h extends C40293l {

    /* renamed from: b */
    public static C33659h f128555b = null;

    /* renamed from: c */
    public static final int f128556c = 0;

    /* renamed from: d */
    public static final int f128557d = 1;

    /* renamed from: e */
    public static final int f128558e = 1;

    /* renamed from: f */
    public static final int f128559f = 0;

    /* renamed from: g */
    public static final String f128560g = "h";

    /* renamed from: h */
    public static final InterfaceC6764d<NoticeInfo> f128561h = new a();

    /* renamed from: i */
    public static final InterfaceC6764d<NoticeInfo> f128562i = new b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: hk.h$a */
    public class a extends AbstractC6762b<NoticeInfo> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public NoticeInfo mo4261a(Cursor cursor) throws SQLiteException {
            NoticeInfo noticeInfo = new NoticeInfo();
            noticeInfo.setId(m24590e(cursor, "id"));
            noticeInfo.setLogo(m24593h(cursor, "logo"));
            noticeInfo.setTitle(m24593h(cursor, "title"));
            noticeInfo.setContent(m24593h(cursor, "content"));
            noticeInfo.setCreaterPuid(m24590e(cursor, "createrPuid"));
            noticeInfo.setInsertTime(m24591f(cursor, "insertTime"));
            noticeInfo.setCreaterName(m24593h(cursor, "createrName"));
            noticeInfo.setToNameStr(m24593h(cursor, "toNames"));
            noticeInfo.setSourceType(m24590e(cursor, "sourceType"));
            noticeInfo.setTag(m24593h(cursor, "tag"));
            noticeInfo.setIdCode(m24593h(cursor, "idCode"));
            noticeInfo.setSend_sign(m24590e(cursor, "send_sign"));
            noticeInfo.setTop(m24590e(cursor, "top"));
            noticeInfo.setCount_all(m24590e(cursor, "count_all"));
            noticeInfo.setCount_read(m24590e(cursor, "count_read"));
            noticeInfo.setIsread(m24590e(cursor, "isread"));
            noticeInfo.setReadStatus(m24590e(cursor, C33666o.f128714v));
            noticeInfo.setFolderId(m24590e(cursor, "folderId"));
            noticeInfo.setLetterMode(m24593h(cursor, "letterMode"));
            noticeInfo.setAllowComments(m24590e(cursor, "allowComments"));
            noticeInfo.setReceiverArrayStr(m24593h(cursor, "receiverArray"));
            noticeInfo.setToccStr(m24593h(cursor, "tocc"));
            noticeInfo.setEditorId(m24593h(cursor, "editor_data_id"));
            noticeInfo.setIsRtf(m24590e(cursor, "is_rtf"));
            noticeInfo.setRtf_content(m24593h(cursor, "rtf_content"));
            noticeInfo.setExtendParamStr(m24593h(cursor, "extend_param"));
            noticeInfo.setImgStr(m24593h(cursor, "imgs"));
            noticeInfo.setAttachment(m24593h(cursor, "attachment"));
            noticeInfo.setReplyStr(m24593h(cursor, "reply"));
            noticeInfo.setIssuingDeptId(m24593h(cursor, "issuing_dept_id"));
            noticeInfo.setSourceUrl(m24593h(cursor, "sourceUrl"));
            noticeInfo.setIsProcess(m24590e(cursor, C33666o.f128677K));
            noticeInfo.setStatus(m24590e(cursor, "status"));
            noticeInfo.setIssuingArrayStr(m24593h(cursor, C33666o.f128679M));
            noticeInfo.setSendTag(m24590e(cursor, "sendTag"));
            noticeInfo.setTopTime(m24591f(cursor, C33666o.f128681O));
            noticeInfo.setUpdateTime(m24591f(cursor, "updateTime"));
            noticeInfo.setReqSendParams(m24590e(cursor, C33666o.f128683Q));
            noticeInfo.setRedDot(m24590e(cursor, "redDot"));
            noticeInfo.setFoldId(m24591f(cursor, "foldId"));
            noticeInfo.setFoldTag(m24590e(cursor, "foldTag"));
            noticeInfo.setCollect(m24593h(cursor, C33666o.f128687U));
            noticeInfo.setCollectTime(m24591f(cursor, C33666o.f128688V));
            noticeInfo.setRecycle(m24590e(cursor, C33666o.f128689W));
            noticeInfo.setRecycleTime(m24591f(cursor, C33666o.f128690X));
            noticeInfo.setUuid(m24593h(cursor, "uuid"));
            noticeInfo.setGrayReadTag(m24590e(cursor, C33666o.f128692Z) == 1);
            return noticeInfo;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: hk.h$b */
    public class b extends AbstractC6762b<NoticeInfo> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public NoticeInfo mo4261a(Cursor cursor) throws SQLiteException {
            NoticeInfo noticeInfo = new NoticeInfo();
            noticeInfo.setId(m24590e(cursor, "id"));
            noticeInfo.setLogo(m24593h(cursor, "logo"));
            noticeInfo.setTitle(m24593h(cursor, "title"));
            noticeInfo.setContent(m24593h(cursor, "content"));
            noticeInfo.setCreaterPuid(m24590e(cursor, "createrPuid"));
            noticeInfo.setInsertTime(m24591f(cursor, "insertTime"));
            noticeInfo.setCreaterName(m24593h(cursor, "createrName"));
            noticeInfo.setToNameStr(m24593h(cursor, "toNames"));
            noticeInfo.setSourceType(m24590e(cursor, "sourceType"));
            noticeInfo.setTag(m24593h(cursor, "tag"));
            noticeInfo.setIdCode(m24593h(cursor, "idCode"));
            noticeInfo.setSend_sign(m24590e(cursor, "send_sign"));
            noticeInfo.setTop(m24590e(cursor, "top"));
            noticeInfo.setCount_all(m24590e(cursor, "count_all"));
            noticeInfo.setCount_read(m24590e(cursor, "count_read"));
            noticeInfo.setIsread(m24590e(cursor, "isread"));
            noticeInfo.setReadStatus(m24590e(cursor, C33666o.f128714v));
            noticeInfo.setFolderId(m24590e(cursor, "folderId"));
            noticeInfo.setLetterMode(m24593h(cursor, "letterMode"));
            noticeInfo.setAllowComments(m24590e(cursor, "allowComments"));
            noticeInfo.setReceiverArrayStr(m24593h(cursor, "receiverArray"));
            noticeInfo.setToccStr(m24593h(cursor, "tocc"));
            noticeInfo.setEditorId(m24593h(cursor, "editor_data_id"));
            noticeInfo.setIsRtf(m24590e(cursor, "is_rtf"));
            noticeInfo.setExtendParamStr(m24593h(cursor, "extend_param"));
            noticeInfo.setImgStr(m24593h(cursor, "imgs"));
            noticeInfo.setAttachment(m24593h(cursor, "attachment"));
            noticeInfo.setReplyStr(m24593h(cursor, "reply"));
            noticeInfo.setIssuingDeptId(m24593h(cursor, "issuing_dept_id"));
            noticeInfo.setSourceUrl(m24593h(cursor, "sourceUrl"));
            noticeInfo.setIsProcess(m24590e(cursor, C33666o.f128677K));
            noticeInfo.setStatus(m24590e(cursor, "status"));
            noticeInfo.setIssuingArrayStr(m24593h(cursor, C33666o.f128679M));
            noticeInfo.setSendTag(m24590e(cursor, "sendTag"));
            noticeInfo.setTopTime(m24591f(cursor, C33666o.f128681O));
            noticeInfo.setUpdateTime(m24591f(cursor, "updateTime"));
            noticeInfo.setReqSendParams(m24590e(cursor, C33666o.f128683Q));
            noticeInfo.setRedDot(m24590e(cursor, "redDot"));
            noticeInfo.setFoldId(m24591f(cursor, "foldId"));
            noticeInfo.setFoldTag(m24590e(cursor, "foldTag"));
            noticeInfo.setCollect(m24593h(cursor, C33666o.f128687U));
            noticeInfo.setCollectTime(m24591f(cursor, C33666o.f128688V));
            noticeInfo.setRecycle(m24590e(cursor, C33666o.f128689W));
            noticeInfo.setRecycleTime(m24591f(cursor, C33666o.f128690X));
            noticeInfo.setUuid(m24593h(cursor, "uuid"));
            noticeInfo.setGrayReadTag(m24590e(cursor, C33666o.f128692Z) == 1);
            return noticeInfo;
        }
    }

    /* renamed from: J */
    public List<NoticeInfo> m136098J(String kw2, int type, int folderId, String tag, int offset) {
        return m136099K(kw2, type, folderId, tag, 0, offset);
    }

    /* renamed from: q0 */
    public final boolean m136140q0(NoticeInfo noticeInfo, String puid) {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
                ContentValues contentValuesM136122h = m136122h(noticeInfo, puid);
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(C33666o.f128696d, null, contentValuesM136122h) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C33666o.f128696d, null, contentValuesM136122h)) > 0;
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: u0 */
    public boolean m136146u0(NoticeInfo noticeInfo, String puid) {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
                ContentValues contentValuesM136122h = m136122h(noticeInfo, puid);
                String[] strArr = {puid, noticeInfo.getId() + "", noticeInfo.getSendTag() + ""};
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C33666o.f128696d, contentValuesM136122h, "puid =? and id =? and sendTag =?", strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C33666o.f128696d, contentValuesM136122h, "puid =? and id =? and sendTag =?", strArr)) > 0;
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: x0 */
    public int m136152x0(List<NoticeInfo> noticeInfos, int folderId) {
        synchronized (this) {
            if (noticeInfos != null) {
                try {
                    if (!noticeInfos.isEmpty()) {
                        StringBuilder sb2 = new StringBuilder();
                        Iterator<NoticeInfo> it = noticeInfos.iterator();
                        while (it.hasNext()) {
                            sb2.append(it.next().getId());
                            sb2.append(",");
                        }
                        String strSubstring = sb2.substring(0, sb2.length() - 1);
                        C6335d.m22919d().mo22905d("sb", "----" + strSubstring);
                        C6335d.m22919d().mo22905d("sb", "++++" + folderId);
                        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("folderId", Integer.valueOf(folderId));
                        String str = "id in (" + strSubstring + ") and puid =? and sendTag =?";
                        C6335d.m22919d().mo22905d("sb", "where=" + str);
                        String[] strArr = {AccountManager.m97946E().m97969F().getPuid(), "0"};
                        return !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.update(C33666o.f128696d, contentValues, str, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163640h, C33666o.f128696d, contentValues, str, strArr);
                    }
                } finally {
                }
            }
            return 1;
        }
    }

    /* renamed from: g */
    private void m136083g(Cursor cursor) {
        if (cursor != null) {
            cursor.close();
        }
    }

    /* renamed from: n */
    private void m136084n(Cursor cursor) {
        if (Build.VERSION.SDK_INT < 28 || !(cursor instanceof AbstractWindowedCursor)) {
            return;
        }
        ((AbstractWindowedCursor) cursor).setWindow(C7679a.m29061a("test", 5000000L));
    }

    /* renamed from: t */
    public static synchronized C33659h m136085t(Context context) {
        if (context == null) {
            try {
                context = C6759c.m24570a();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (f128555b == null) {
            f128555b = new C33659h(context.getApplicationContext());
        }
        return f128555b;
    }

    /* renamed from: A */
    public String m136087A() {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        StringBuilder sb2 = new StringBuilder();
        String[] strArr = {puid};
        Cursor cursorRawQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery("SELECT MAX( insertTime ) from list_noticeinfo where puid =?", strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, "SELECT MAX( insertTime ) from list_noticeinfo where puid =?", strArr);
        long j11 = (cursorRawQuery == null || !cursorRawQuery.moveToNext()) ? 0L : cursorRawQuery.getLong(0);
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        String[] strArr2 = {puid, j11 + ""};
        Cursor cursorRawQuery2 = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery(" SELECT idCode FROM list_noticeinfo where puid =? and insertTime =?", strArr2) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, " SELECT idCode FROM list_noticeinfo where puid =? and insertTime =?", strArr2);
        if (cursorRawQuery2 != null && cursorRawQuery2.moveToFirst()) {
            do {
                int columnIndex = cursorRawQuery2.getColumnIndex("idCode");
                if (columnIndex != -1) {
                    sb2.append(cursorRawQuery2.getString(columnIndex));
                    sb2.append(",");
                }
            } while (cursorRawQuery2.moveToNext());
        }
        if (cursorRawQuery2 != null) {
            cursorRawQuery2.close();
        }
        if (sb2.length() > 0) {
            sb2.deleteCharAt(sb2.length() - 1);
        }
        return sb2.toString();
    }

    /* renamed from: B */
    public int m136089B() {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid(), "0", "0", "2", "3"};
        Cursor cursorRawQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery("SELECT MAX( id ) from list_noticeinfo where puid =? and sendTag =? and recycle =? and ( rawType =? or rawType =? )", strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, "SELECT MAX( id ) from list_noticeinfo where puid =? and sendTag =? and recycle =? and ( rawType =? or rawType =? )", strArr);
        int i11 = 0;
        if (cursorRawQuery != null && cursorRawQuery.moveToNext()) {
            i11 = cursorRawQuery.getInt(0);
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        return i11;
    }

    /* renamed from: B0 */
    public boolean m136090B0(NoticeInfo noticeInfo, int type) {
        boolean zM136144s0;
        if (noticeInfo == null) {
            return false;
        }
        synchronized (this) {
            try {
                noticeInfo.setRecycle(type);
                noticeInfo.setRecycleTime(type == 1 ? System.currentTimeMillis() : 0L);
                zM136144s0 = m136144s0(noticeInfo, AccountManager.m97946E().m97969F().getPuid());
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zM136144s0;
    }

    /* renamed from: C */
    public int m136091C(Folders folders) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {"count(1)"};
        String[] strArr2 = {AccountManager.m97946E().m97969F().getPuid(), "0", folders.getId() + ""};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, strArr, "puid =? and recycle =? and folderId =?", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, strArr, "puid =? and recycle =? and folderId =?", strArr2, null, null, null);
        int i11 = 0;
        if (cursorQuery != null && cursorQuery.moveToNext()) {
            i11 = cursorQuery.getInt(0);
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return i11;
    }

    /* renamed from: D */
    public NoticeInfo m136092D(int id2, int sendTag) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid(), id2 + "", sendTag + ""};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "puid =? and id =? and sendTag =?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "puid =? and id =? and sendTag =?", strArr, null, null, null);
        m136084n(cursorQuery);
        NoticeInfo noticeInfo = (NoticeInfo) get(cursorQuery, f128561h);
        m136083g(cursorQuery);
        return noticeInfo;
    }

    /* renamed from: E */
    public NoticeInfo m136093E(NoticeInfo noticeInfo) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid(), noticeInfo.getId() + "", noticeInfo.getSendTag() + ""};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "puid =? and id =? and sendTag =?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "puid =? and id =? and sendTag =?", strArr, null, null, null);
        m136084n(cursorQuery);
        NoticeInfo noticeInfo2 = (NoticeInfo) get(cursorQuery, f128561h);
        m136083g(cursorQuery);
        return noticeInfo2;
    }

    /* renamed from: F */
    public NoticeInfo m136094F(String id2) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid(), id2, "0"};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "puid =? and id =? and sendTag =?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "puid =? and id =? and sendTag =?", strArr, null, null, null);
        m136084n(cursorQuery);
        NoticeInfo noticeInfo = (NoticeInfo) get(cursorQuery, f128561h);
        m136083g(cursorQuery);
        return noticeInfo;
    }

    /* renamed from: G */
    public NoticeInfo m136095G(String idCode) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid(), idCode, "0"};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "puid =? and idCode =? and sendTag =?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "puid =? and idCode =? and sendTag =?", strArr, null, null, null);
        m136084n(cursorQuery);
        NoticeInfo noticeInfo = (NoticeInfo) get(cursorQuery, f128561h);
        m136083g(cursorQuery);
        return noticeInfo;
    }

    /* renamed from: H */
    public List<NoticeInfo> m136096H(String lastId, String sendTag, String tag) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        ArrayList arrayList = new ArrayList();
        if (sendTag == null || sendTag.length() == 0) {
            if (TextUtils.isEmpty(lastId)) {
                String[] strArr = {tag, "1", "0", puid};
                Cursor cursorQuery2 = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "tag =? and top =? and recycle =? and puid =?", strArr, null, null, "topTime desc ") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "tag =? and top =? and recycle =? and puid =?", strArr, null, null, "topTime desc ");
                m136084n(cursorQuery2);
                arrayList.addAll(query(cursorQuery2, f128561h));
                m136083g(cursorQuery2);
                String[] strArr2 = {tag, "0", "0", puid};
                cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "tag =? and top =? and recycle =? and puid =?", strArr2, null, null, "id desc ", "0,20") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "tag =? and top =? and recycle =? and puid =?", strArr2, null, null, "id desc ", "0,20");
            } else {
                String[] strArr3 = {tag, "0", "0", puid, lastId};
                cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "tag =? and top =? and recycle =? and puid =? and id <?", strArr3, null, null, "id desc ", "0,20") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "tag =? and top =? and recycle =? and puid =? and id <?", strArr3, null, null, "id desc ", "0,20");
            }
        } else if (TextUtils.isEmpty(lastId)) {
            String[] strArr4 = {sendTag, tag, "1", "0", puid};
            Cursor cursorQuery3 = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sendTag =? and tag =? and top =? and recycle =? and puid =?", strArr4, null, null, "topTime desc ") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sendTag =? and tag =? and top =? and recycle =? and puid =?", strArr4, null, null, "topTime desc ");
            m136084n(cursorQuery3);
            arrayList.addAll(query(cursorQuery3, f128561h));
            m136083g(cursorQuery3);
            String[] strArr5 = {sendTag, tag, "0", "0", puid};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sendTag =? and tag =? and top =? and recycle =? and puid =?", strArr5, null, null, "id desc ", "0,20") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sendTag =? and tag =? and top =? and recycle =? and puid =?", strArr5, null, null, "id desc ", "0,20");
        } else {
            String[] strArr6 = {sendTag, tag, "0", "0", puid, lastId};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sendTag =? and tag =? and top =? and recycle =? and puid =? and id <?", strArr6, null, null, "id desc ", "0,20") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sendTag =? and tag =? and top =? and recycle =? and puid =? and id <?", strArr6, null, null, "id desc ", "0,20");
        }
        m136084n(cursorQuery);
        arrayList.addAll(query(cursorQuery, f128561h));
        m136083g(cursorQuery);
        return arrayList;
    }

    /* renamed from: I */
    public NoticeInfo m136097I(String uuid) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid(), uuid, "0"};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "puid =? and uuid =? and sendTag =?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "puid =? and uuid =? and sendTag =?", strArr, null, null, null);
        m136084n(cursorQuery);
        NoticeInfo noticeInfo = (NoticeInfo) get(cursorQuery, f128561h);
        m136083g(cursorQuery);
        return noticeInfo;
    }

    /* renamed from: K */
    public List<NoticeInfo> m136099K(String kw2, int type, int folderId, String tag, int isShow, int offset) {
        ArrayList arrayList;
        Cursor cursorRawQuery;
        Cursor cursorRawQuery2;
        C33659h c33659h = this;
        ArrayList arrayList2 = new ArrayList();
        if (TextUtils.isEmpty(kw2)) {
            return arrayList2;
        }
        String puid = AccountManager.m97946E().m97969F().getPuid();
        SQLiteDatabase sQLiteDatabaseM163640h = c33659h.f146790a.m163640h();
        String str = C34306j.f129810a + kw2 + C34306j.f129810a;
        if (type == 1) {
            String strM136120f0 = m136120f0(kw2, type, folderId, tag, isShow, offset);
            String[] strArr = {str, str, str, str, str, str, puid, str, str, str, str, str, str};
            cursorRawQuery2 = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery(strM136120f0, strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, strM136120f0, strArr);
        } else {
            if (type != 2) {
                if (type == 3 || type == 9) {
                    arrayList = arrayList2;
                    String strM136120f02 = m136120f0(kw2, type, folderId, tag, isShow, offset);
                    String[] strArr2 = {str, str, str, str, str, str, puid, str, str, str, str, str, str};
                    cursorRawQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery(strM136120f02, strArr2) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, strM136120f02, strArr2);
                } else if (type == 4) {
                    String strM136120f03 = m136120f0(kw2, type, folderId, tag, isShow, offset);
                    String[] strArr3 = {str, str, str, str, str, str, puid, "0", "0", "1", str, str, str, str, str, str};
                    cursorRawQuery2 = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery(strM136120f03, strArr3) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, strM136120f03, strArr3);
                } else if (type == 5) {
                    String strM136120f04 = m136120f0(kw2, type, folderId, tag, isShow, offset);
                    String[] strArr4 = {str, str, str, str, str, str, puid, "1", tag, str, str, str, str, str, str};
                    cursorRawQuery2 = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery(strM136120f04, strArr4) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, strM136120f04, strArr4);
                } else if (type == 6) {
                    String strM136120f05 = m136120f0(kw2, type, folderId, tag, isShow, offset);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(folderId);
                    arrayList = arrayList2;
                    sb2.append("");
                    String[] strArr5 = {str, str, str, str, str, str, puid, sb2.toString(), str, str, str, str, str, str};
                    cursorRawQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery(strM136120f05, strArr5) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, strM136120f05, strArr5);
                    if (isShow == 1) {
                        String strM136120f06 = m136120f0(kw2, type, folderId, tag, isShow, offset);
                        String[] strArr6 = {str, str, str, str, str, str, puid, folderId + "", str, str, str, str, str, str};
                        cursorRawQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery(strM136120f06, strArr6) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, strM136120f06, strArr6);
                    } else if (isShow == 2) {
                        String strM136120f07 = m136120f0(kw2, type, folderId, tag, isShow, offset);
                        String[] strArr7 = {str, str, str, str, str, str, puid, folderId + "", Constants.DEFAULT_UIN, str, str, str, str, str, str};
                        cursorRawQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery(strM136120f07, strArr7) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, strM136120f07, strArr7);
                    } else if (isShow == 3 || isShow == 6) {
                        String strM136120f08 = m136120f0(kw2, type, folderId, tag, isShow, offset);
                        String[] strArr8 = {str, str, str, str, str, str, puid, folderId + "", str, str, str, str, str, str};
                        cursorRawQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery(strM136120f08, strArr8) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, strM136120f08, strArr8);
                    } else if (isShow == 4) {
                        String strM136120f09 = m136120f0(kw2, type, folderId, tag, isShow, offset);
                        String[] strArr9 = {str, str, str, str, str, str, puid, folderId + "", "0", "0", "1", str, str, str, str, str, str};
                        cursorRawQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery(strM136120f09, strArr9) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, strM136120f09, strArr9);
                    }
                } else {
                    arrayList = arrayList2;
                    if (type == 7) {
                        String strM136120f010 = m136120f0(kw2, type, folderId, tag, isShow, offset);
                        String[] strArr10 = {str, str, str, str, str, str, puid, "1", str, str, str, str, str, str};
                        cursorRawQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery(strM136120f010, strArr10) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, strM136120f010, strArr10);
                    } else if (type == 8) {
                        String strM136120f011 = m136120f0(kw2, type, folderId, tag, isShow, offset);
                        String[] strArr11 = {str, str, str, str, str, str, puid, tag, str, str, str, str, str, str};
                        cursorRawQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery(strM136120f011, strArr11) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, strM136120f011, strArr11);
                    } else if (type == 4000) {
                        String strM136120f012 = m136120f0(kw2, type, folderId, tag, isShow, offset);
                        String[] strArr12 = {str, str, str, str, str, str, puid, str, str, str, str, str, str};
                        cursorRawQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery(strM136120f012, strArr12) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, strM136120f012, strArr12);
                    } else if (type == 4001) {
                        String strM136120f013 = m136120f0(kw2, type, folderId, tag, isShow, offset);
                        String[] strArr13 = {str, str, str, str, str, str, puid, str, str, str, str, str, str};
                        cursorRawQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery(strM136120f013, strArr13) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, strM136120f013, strArr13);
                    } else {
                        String strM136120f014 = m136120f0(kw2, type, folderId, tag, isShow, offset);
                        String[] strArr14 = {str, str, str, str, str, str, puid, str, str, str, str, str, str};
                        cursorRawQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery(strM136120f014, strArr14) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, strM136120f014, strArr14);
                    }
                }
                cursorRawQuery2 = cursorRawQuery;
                c33659h = this;
                c33659h.m136084n(cursorRawQuery2);
                ArrayList arrayList3 = arrayList;
                arrayList3.addAll(c33659h.query(cursorRawQuery2, f128561h));
                c33659h.m136083g(cursorRawQuery2);
                return arrayList3;
            }
            String strM136120f015 = m136120f0(kw2, type, folderId, tag, isShow, offset);
            String[] strArr15 = {str, str, str, str, str, str, puid, Constants.DEFAULT_UIN, str, str, str, str, str, str};
            cursorRawQuery2 = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery(strM136120f015, strArr15) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, strM136120f015, strArr15);
        }
        arrayList = arrayList2;
        c33659h.m136084n(cursorRawQuery2);
        ArrayList arrayList32 = arrayList;
        arrayList32.addAll(c33659h.query(cursorRawQuery2, f128561h));
        c33659h.m136083g(cursorRawQuery2);
        return arrayList32;
    }

    /* renamed from: L */
    public List<NoticeInfo> m136100L(String lastId, String limit) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(lastId)) {
            String[] strArr = {"0", "0", puid, "2", "3"};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sendTag =? and recycle =? and puid =? and ( rawType =? or rawType =? )", strArr, null, null, "id desc ", limit) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sendTag =? and recycle =? and puid =? and ( rawType =? or rawType =? )", strArr, null, null, "id desc ", limit);
        } else {
            String[] strArr2 = {"0", "0", "2", "3", puid, lastId};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sendTag =? and recycle =? and (rawType =? or rawType =? ) and puid =? and id <?", strArr2, null, null, "id desc ", limit) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sendTag =? and recycle =? and (rawType =? or rawType =? ) and puid =? and id <?", strArr2, null, null, "id desc ", limit);
        }
        m136084n(cursorQuery);
        arrayList.addAll(query(cursorQuery, f128561h));
        m136083g(cursorQuery);
        return arrayList;
    }

    /* renamed from: M */
    public List<NoticeInfo> m136101M(String lastId) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(lastId)) {
            String[] strArr = {"1", "1", "0", puid};
            Cursor cursorQuery2 = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "top =? and collect =? and recycle =? and puid =?", strArr, "id", null, "topTime desc ") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "top =? and collect =? and recycle =? and puid =?", strArr, "id", null, "topTime desc ");
            m136084n(cursorQuery2);
            arrayList.addAll(query(cursorQuery2, f128561h));
            m136083g(cursorQuery2);
            String[] strArr2 = {"0", "1", "0", puid};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "top =? and collect =? and recycle =? and puid =?", strArr2, "id", null, "collectTime desc ", "0,20") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "top =? and collect =? and recycle =? and puid =?", strArr2, "id", null, "collectTime desc ", "0,20");
        } else {
            String[] strArr3 = {"0", "0", "0", "1", puid, lastId};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sendTag =? and top =? and recycle =? and collect =? and puid =? and id <?", strArr3, "id", null, "collectTime desc ", "0,20") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sendTag =? and top =? and recycle =? and collect =? and puid =? and id <?", strArr3, "id", null, "collectTime desc ", "0,20");
        }
        m136084n(cursorQuery);
        arrayList.addAll(query(cursorQuery, f128561h));
        m136083g(cursorQuery);
        return arrayList;
    }

    /* renamed from: N */
    public List<NoticeInfo> m136102N(String lastId, int folderId, int showType) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        ArrayList arrayList = new ArrayList();
        if (showType == 2) {
            if (!TextUtils.isEmpty(lastId)) {
                String[] strArr = {puid, folderId + "", "0", Constants.DEFAULT_UIN, "0", "0", lastId + "", "20"};
                Cursor cursorRawQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery("select * from list_noticeinfo where puid =? and folderId =? and recycle =? and sourceType =? and top =? and foldTag =? and id < ? order by id desc limit ?", strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, "select * from list_noticeinfo where puid =? and folderId =? and recycle =? and sourceType =? and top =? and foldTag =? and id < ? order by id desc limit ?", strArr);
                m136084n(cursorRawQuery);
                arrayList.addAll(query(cursorRawQuery, f128561h));
                m136083g(cursorRawQuery);
                return arrayList;
            }
            String[] strArr2 = {puid, folderId + "", "0", Constants.DEFAULT_UIN, "1", "0"};
            Cursor cursorRawQuery2 = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery("select * from list_noticeinfo where puid =? and folderId =? and recycle =? and sourceType =? and top =? and foldTag =? order by topTime desc", strArr2) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, "select * from list_noticeinfo where puid =? and folderId =? and recycle =? and sourceType =? and top =? and foldTag =? order by topTime desc", strArr2);
            m136084n(cursorRawQuery2);
            InterfaceC6764d<NoticeInfo> interfaceC6764d = f128561h;
            arrayList.addAll(query(cursorRawQuery2, interfaceC6764d));
            m136083g(cursorRawQuery2);
            String[] strArr3 = {puid, folderId + "", "0", Constants.DEFAULT_UIN, "0", "0", "20"};
            Cursor cursorRawQuery3 = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery("select * from list_noticeinfo where puid =? and folderId =? and recycle =? and sourceType =? and top =? and foldTag =? order by id desc limit ?", strArr3) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, "select * from list_noticeinfo where puid =? and folderId =? and recycle =? and sourceType =? and top =? and foldTag =? order by id desc limit ?", strArr3);
            m136084n(cursorRawQuery3);
            arrayList.addAll(query(cursorRawQuery3, interfaceC6764d));
            m136083g(cursorRawQuery3);
            return arrayList;
        }
        if (!TextUtils.isEmpty(lastId)) {
            String[] strArr4 = {puid, folderId + "", "0", "0", "0", lastId + "", "20"};
            Cursor cursorRawQuery4 = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery("select * from list_noticeinfo where puid =? and folderId =? and top =? and foldTag =? and recycle =? and id < ? order by id desc limit ?", strArr4) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, "select * from list_noticeinfo where puid =? and folderId =? and top =? and foldTag =? and recycle =? and id < ? order by id desc limit ?", strArr4);
            m136084n(cursorRawQuery4);
            arrayList.addAll(query(cursorRawQuery4, f128561h));
            m136083g(cursorRawQuery4);
            return arrayList;
        }
        String[] strArr5 = {puid, folderId + "", "0", "1", "0"};
        Cursor cursorRawQuery5 = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery("select * from list_noticeinfo where puid =? and folderId =? and recycle =? and top =? and foldTag =? order by topTime desc", strArr5) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, "select * from list_noticeinfo where puid =? and folderId =? and recycle =? and top =? and foldTag =? order by topTime desc", strArr5);
        m136084n(cursorRawQuery5);
        InterfaceC6764d<NoticeInfo> interfaceC6764d2 = f128561h;
        arrayList.addAll(query(cursorRawQuery5, interfaceC6764d2));
        m136083g(cursorRawQuery5);
        String[] strArr6 = {puid, folderId + "", "0", "0", "0", "20"};
        Cursor cursorRawQuery6 = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery("select * from list_noticeinfo where puid =? and folderId =? and top =? and foldTag =? and recycle =? order by id desc limit ?", strArr6) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, "select * from list_noticeinfo where puid =? and folderId =? and top =? and foldTag =? and recycle =? order by id desc limit ?", strArr6);
        m136084n(cursorRawQuery6);
        arrayList.addAll(query(cursorRawQuery6, interfaceC6764d2));
        m136083g(cursorRawQuery6);
        return arrayList;
    }

    /* renamed from: O */
    public List<NoticeInfo> m136103O(String lastId, int folderId, int showType) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        ArrayList arrayList = new ArrayList();
        if (showType == 1) {
            if (!TextUtils.isEmpty(lastId)) {
                String[] strArr = {puid, folderId + "", "0", "0", lastId + "", "20"};
                Cursor cursorRawQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery("select * from list_noticeinfo where puid =? and folderId =? and recycle =? and sourceType in (0,14) and top =? and id < ? order by id desc limit ?", strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, "select * from list_noticeinfo where puid =? and folderId =? and recycle =? and sourceType in (0,14) and top =? and id < ? order by id desc limit ?", strArr);
                m136084n(cursorRawQuery);
                arrayList.addAll(query(cursorRawQuery, f128561h));
                m136083g(cursorRawQuery);
                return arrayList;
            }
            String[] strArr2 = {puid, folderId + "", "0", "1"};
            Cursor cursorRawQuery2 = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery("select * from list_noticeinfo where puid =? and folderId =? and recycle =? and sourceType in (0,14) and top =? order by topTime desc", strArr2) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, "select * from list_noticeinfo where puid =? and folderId =? and recycle =? and sourceType in (0,14) and top =? order by topTime desc", strArr2);
            m136084n(cursorRawQuery2);
            InterfaceC6764d<NoticeInfo> interfaceC6764d = f128561h;
            arrayList.addAll(query(cursorRawQuery2, interfaceC6764d));
            m136083g(cursorRawQuery2);
            String[] strArr3 = {puid, folderId + "", "0", "0", "20"};
            Cursor cursorRawQuery3 = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery("select * from list_noticeinfo where puid =? and folderId =? and recycle =? and sourceType in (0,14) and top =? order by id desc limit ?", strArr3) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, "select * from list_noticeinfo where puid =? and folderId =? and recycle =? and sourceType in (0,14) and top =? order by id desc limit ?", strArr3);
            m136084n(cursorRawQuery3);
            arrayList.addAll(query(cursorRawQuery3, interfaceC6764d));
            m136083g(cursorRawQuery3);
            return arrayList;
        }
        if (showType == 2) {
            if (!TextUtils.isEmpty(lastId)) {
                String[] strArr4 = {puid, folderId + "", "0", Constants.DEFAULT_UIN, "0", lastId + "", "20"};
                Cursor cursorRawQuery4 = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery("select * from list_noticeinfo where puid =? and folderId =? and recycle =? and sourceType =? and top =? and id < ? order by id desc limit ?", strArr4) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, "select * from list_noticeinfo where puid =? and folderId =? and recycle =? and sourceType =? and top =? and id < ? order by id desc limit ?", strArr4);
                m136084n(cursorRawQuery4);
                arrayList.addAll(query(cursorRawQuery4, f128561h));
                m136083g(cursorRawQuery4);
                return arrayList;
            }
            String[] strArr5 = {puid, folderId + "", "0", Constants.DEFAULT_UIN, "1"};
            Cursor cursorRawQuery5 = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery("select * from list_noticeinfo where puid =? and folderId =? and recycle =? and sourceType =? and top =? order by topTime desc", strArr5) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, "select * from list_noticeinfo where puid =? and folderId =? and recycle =? and sourceType =? and top =? order by topTime desc", strArr5);
            m136084n(cursorRawQuery5);
            InterfaceC6764d<NoticeInfo> interfaceC6764d2 = f128561h;
            arrayList.addAll(query(cursorRawQuery5, interfaceC6764d2));
            m136083g(cursorRawQuery5);
            String[] strArr6 = {puid, folderId + "", "0", Constants.DEFAULT_UIN, "0", "20"};
            Cursor cursorRawQuery6 = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery("select * from list_noticeinfo where puid =? and folderId =? and recycle =? and sourceType =? and top =? order by id desc limit ?", strArr6) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, "select * from list_noticeinfo where puid =? and folderId =? and recycle =? and sourceType =? and top =? order by id desc limit ?", strArr6);
            m136084n(cursorRawQuery6);
            arrayList.addAll(query(cursorRawQuery6, interfaceC6764d2));
            m136083g(cursorRawQuery6);
            return arrayList;
        }
        if (showType == 3) {
            if (!TextUtils.isEmpty(lastId)) {
                String[] strArr7 = {puid, folderId + "", "0", "0", lastId + "", "20"};
                Cursor cursorRawQuery7 = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery("select * from list_noticeinfo where puid =? and folderId =? and recycle =? and sourceType in (4000,4001,4002) and top =? and id < ? order by id desc limit ?", strArr7) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, "select * from list_noticeinfo where puid =? and folderId =? and recycle =? and sourceType in (4000,4001,4002) and top =? and id < ? order by id desc limit ?", strArr7);
                m136084n(cursorRawQuery7);
                arrayList.addAll(query(cursorRawQuery7, f128561h));
                m136083g(cursorRawQuery7);
                return arrayList;
            }
            String[] strArr8 = {puid, folderId + "", "0", "1"};
            Cursor cursorRawQuery8 = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery("select * from list_noticeinfo where puid =? and folderId =? and recycle =? and sourceType in (4000,4001,4002) and top =? order by topTime desc", strArr8) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, "select * from list_noticeinfo where puid =? and folderId =? and recycle =? and sourceType in (4000,4001,4002) and top =? order by topTime desc", strArr8);
            m136084n(cursorRawQuery8);
            InterfaceC6764d<NoticeInfo> interfaceC6764d3 = f128561h;
            arrayList.addAll(query(cursorRawQuery8, interfaceC6764d3));
            m136083g(cursorRawQuery8);
            String[] strArr9 = {puid, folderId + "", "0", "0", "20"};
            Cursor cursorRawQuery9 = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery("select * from list_noticeinfo where puid =? and folderId =? and recycle =? and sourceType in (4000,4001,4002) and top =? order by id desc limit ?", strArr9) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, "select * from list_noticeinfo where puid =? and folderId =? and recycle =? and sourceType in (4000,4001,4002) and top =? order by id desc limit ?", strArr9);
            m136084n(cursorRawQuery9);
            arrayList.addAll(query(cursorRawQuery9, interfaceC6764d3));
            m136083g(cursorRawQuery9);
            return arrayList;
        }
        if (showType == 4) {
            if (!TextUtils.isEmpty(lastId)) {
                String[] strArr10 = {puid, folderId + "", "0", "0", "0", "1", "0", lastId + "", "20"};
                Cursor cursorRawQuery10 = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery("select * from list_noticeinfo where puid =? and folderId =? and recycle =? and sendTag =? and (isread =? or readStatus =? ) and top =? and id < ? order by id desc limit ?", strArr10) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, "select * from list_noticeinfo where puid =? and folderId =? and recycle =? and sendTag =? and (isread =? or readStatus =? ) and top =? and id < ? order by id desc limit ?", strArr10);
                m136084n(cursorRawQuery10);
                arrayList.addAll(query(cursorRawQuery10, f128561h));
                m136083g(cursorRawQuery10);
                return arrayList;
            }
            String[] strArr11 = {puid, folderId + "", "0", "0", "0", "1", "1"};
            Cursor cursorRawQuery11 = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery("select * from list_noticeinfo where puid =? and folderId =? and recycle =? and sendTag =? and (isread =? or readStatus =? ) and top =? order by topTime desc", strArr11) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, "select * from list_noticeinfo where puid =? and folderId =? and recycle =? and sendTag =? and (isread =? or readStatus =? ) and top =? order by topTime desc", strArr11);
            m136084n(cursorRawQuery11);
            InterfaceC6764d<NoticeInfo> interfaceC6764d4 = f128561h;
            arrayList.addAll(query(cursorRawQuery11, interfaceC6764d4));
            m136083g(cursorRawQuery11);
            String[] strArr12 = {puid, folderId + "", "0", "0", "0", "1", "0", "20"};
            Cursor cursorRawQuery12 = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery("select * from list_noticeinfo where puid =? and folderId =? and sendTag =? and recycle =? and (isread =? or readStatus =? ) and top =? order by id desc limit ?", strArr12) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, "select * from list_noticeinfo where puid =? and folderId =? and sendTag =? and recycle =? and (isread =? or readStatus =? ) and top =? order by id desc limit ?", strArr12);
            m136084n(cursorRawQuery12);
            arrayList.addAll(query(cursorRawQuery12, interfaceC6764d4));
            m136083g(cursorRawQuery12);
            return arrayList;
        }
        if (!TextUtils.isEmpty(lastId)) {
            String[] strArr13 = {puid, folderId + "", "0", "0", lastId + "", "20"};
            Cursor cursorRawQuery13 = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery("select * from list_noticeinfo where puid =? and folderId =? and recycle =? and top =? and id < ? order by id desc limit ?", strArr13) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, "select * from list_noticeinfo where puid =? and folderId =? and recycle =? and top =? and id < ? order by id desc limit ?", strArr13);
            m136084n(cursorRawQuery13);
            arrayList.addAll(query(cursorRawQuery13, f128561h));
            m136083g(cursorRawQuery13);
            return arrayList;
        }
        String[] strArr14 = {puid, folderId + "", "0", "1"};
        Cursor cursorRawQuery14 = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery("select * from list_noticeinfo where puid =? and folderId =? and recycle =? and top =? order by topTime desc", strArr14) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, "select * from list_noticeinfo where puid =? and folderId =? and recycle =? and top =? order by topTime desc", strArr14);
        m136084n(cursorRawQuery14);
        InterfaceC6764d<NoticeInfo> interfaceC6764d5 = f128561h;
        arrayList.addAll(query(cursorRawQuery14, interfaceC6764d5));
        m136083g(cursorRawQuery14);
        String[] strArr15 = {puid, folderId + "", "0", "0", "20"};
        Cursor cursorRawQuery15 = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery("select * from list_noticeinfo where puid =? and folderId =? and recycle =? and top =? order by id desc limit ?", strArr15) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, "select * from list_noticeinfo where puid =? and folderId =? and recycle =? and top =? order by id desc limit ?", strArr15);
        m136084n(cursorRawQuery15);
        arrayList.addAll(query(cursorRawQuery15, interfaceC6764d5));
        m136083g(cursorRawQuery15);
        return arrayList;
    }

    /* renamed from: P */
    public List<NoticeInfo> m136104P(String lastId, int sourceType) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(lastId)) {
            String[] strArr = {sourceType + "", "1", "0", puid};
            Cursor cursorQuery2 = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sourceType =? and top =? and recycle =? and puid =?", strArr, null, null, "topTime desc ") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sourceType =? and top =? and recycle =? and puid =?", strArr, null, null, "topTime desc ");
            m136084n(cursorQuery2);
            arrayList.addAll(query(cursorQuery2, f128561h));
            m136083g(cursorQuery2);
            String[] strArr2 = {sourceType + "", "0", "0", puid};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sourceType =? and top =? and recycle =? and puid =?", strArr2, null, null, "id desc ", "0,20") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sourceType =? and top =? and recycle =? and puid =?", strArr2, null, null, "id desc ", "0,20");
        } else {
            String[] strArr3 = {sourceType + "", "0", "0", puid, lastId};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sourceType =? and top =? and recycle =? and puid =? and id <?", strArr3, null, null, "id desc ", "0,20") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sourceType =? and top =? and recycle =? and puid =? and id <?", strArr3, null, null, "id desc ", "0,20");
        }
        m136084n(cursorQuery);
        arrayList.addAll(query(cursorQuery, f128561h));
        m136083g(cursorQuery);
        return arrayList;
    }

    /* renamed from: Q */
    public List<NoticeInfo> m136105Q(String lastId) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(lastId)) {
            String[] strArr = {"1", "0", puid};
            Cursor cursorQuery2 = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sourceType in (4000,4001,4002) and top =? and recycle =? and puid =?", strArr, null, null, "topTime desc ") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sourceType in (4000,4001,4002) and top =? and recycle =? and puid =?", strArr, null, null, "topTime desc ");
            m136084n(cursorQuery2);
            arrayList.addAll(query(cursorQuery2, f128561h));
            m136083g(cursorQuery2);
            String[] strArr2 = {"0", "0", puid};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sourceType in (4000,4001,4002) and top =? and recycle =? and puid =?", strArr2, null, null, "id desc ", "0,20") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sourceType in (4000,4001,4002) and top =? and recycle =? and puid =?", strArr2, null, null, "id desc ", "0,20");
        } else {
            String[] strArr3 = {"0", "0", puid, lastId};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sourceType in (4000,4001,4002) and top =? and recycle =? and puid =? and id <?", strArr3, null, null, "id desc ", "0,20") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sourceType in (4000,4001,4002) and top =? and recycle =? and puid =? and id <?", strArr3, null, null, "id desc ", "0,20");
        }
        m136084n(cursorQuery);
        arrayList.addAll(query(cursorQuery, f128561h));
        m136083g(cursorQuery);
        return arrayList;
    }

    /* renamed from: R */
    public List<NoticeInfo> m136106R(String lastId) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(lastId)) {
            String[] strArr = {"1", "0", puid};
            Cursor cursorQuery2 = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sourceType in (0,14) and top =? and recycle =? and puid =?", strArr, null, null, "topTime desc ") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sourceType in (0,14) and top =? and recycle =? and puid =?", strArr, null, null, "topTime desc ");
            m136084n(cursorQuery2);
            arrayList.addAll(query(cursorQuery2, f128561h));
            m136083g(cursorQuery2);
            String[] strArr2 = {"0", "0", puid};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sourceType in (0,14) and top =? and recycle =? and puid =?", strArr2, null, null, "id desc ", "0,20") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sourceType in (0,14) and top =? and recycle =? and puid =?", strArr2, null, null, "id desc ", "0,20");
        } else {
            String[] strArr3 = {"0", "0", puid, lastId};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sourceType in (0,14) and top =? and recycle =? and puid =? and id <?", strArr3, null, null, "id desc ", "0,20") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sourceType in (0,14) and top =? and recycle =? and puid =? and id <?", strArr3, null, null, "id desc ", "0,20");
        }
        m136084n(cursorQuery);
        arrayList.addAll(query(cursorQuery, f128561h));
        m136083g(cursorQuery);
        return arrayList;
    }

    /* renamed from: S */
    public List<NoticeInfo> m136107S(String lastId) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(lastId)) {
            String[] strArr = {"0", "1", "0", puid};
            Cursor cursorQuery2 = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sendTag =? and top =? and recycle =? and puid =?", strArr, null, null, "topTime desc ") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sendTag =? and top =? and recycle =? and puid =?", strArr, null, null, "topTime desc ");
            m136084n(cursorQuery2);
            arrayList.addAll(query(cursorQuery2, f128561h));
            m136083g(cursorQuery2);
            String[] strArr2 = {"0", "0", "0", puid};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sendTag =? and top =? and recycle =? and puid =?", strArr2, null, null, "id desc ", "0,20") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sendTag =? and top =? and recycle =? and puid =?", strArr2, null, null, "id desc ", "0,20");
        } else {
            String[] strArr3 = {"0", "0", "0", puid, lastId};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sendTag =? and top =? and recycle =? and puid =? and id <?", strArr3, null, null, "id desc ", "0,20") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sendTag =? and top =? and recycle =? and puid =? and id <?", strArr3, null, null, "id desc ", "0,20");
        }
        m136084n(cursorQuery);
        arrayList.addAll(query(cursorQuery, f128561h));
        m136083g(cursorQuery);
        return arrayList;
    }

    /* renamed from: T */
    public List<NoticeInfo> m136108T(String lastId) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(lastId)) {
            String[] strArr = {"0", "0", "0", "1", puid, "0"};
            Cursor cursorQuery2 = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and top =? and puid =? and foldTag =?", strArr, null, null, "topTime desc ") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and top =? and puid =? and foldTag =?", strArr, null, null, "topTime desc ");
            m136084n(cursorQuery2);
            arrayList.addAll(query(cursorQuery2, f128562i));
            m136083g(cursorQuery2);
            String[] strArr2 = {"0", "0", "0", "0", puid, "0"};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and top =? and puid =? and foldTag =?", strArr2, null, null, "id desc ", "0,20") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and top =? and puid =? and foldTag =?", strArr2, null, null, "id desc ", "0,20");
        } else {
            String[] strArr3 = {"0", "0", "0", "0", puid, "0", lastId};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and top =? and puid =? and foldTag =? and id <?", strArr3, null, null, "id desc ", "0,20") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and top =? and puid =? and foldTag =? and id <?", strArr3, null, null, "id desc ", "0,20");
        }
        m136084n(cursorQuery);
        arrayList.addAll(query(cursorQuery, f128562i));
        m136083g(cursorQuery);
        return arrayList;
    }

    /* renamed from: U */
    public List<NoticeInfo> m136109U(String lastId, int sourceType) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(lastId)) {
            String[] strArr = {"0", "0", "0", sourceType + "", "1", puid, "0"};
            Cursor cursorQuery2 = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and sourceType =? and top =? and puid =? and foldTag =?", strArr, null, null, "topTime desc ") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and sourceType =? and top =? and puid =? and foldTag =?", strArr, null, null, "topTime desc ");
            m136084n(cursorQuery2);
            arrayList.addAll(query(cursorQuery2, f128562i));
            m136083g(cursorQuery2);
            String[] strArr2 = {"0", "0", "0", sourceType + "", "0", puid, "0"};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and sourceType =? and top =? and puid =? and foldTag =?", strArr2, null, null, "id desc ", "0,20") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and sourceType =? and top =? and puid =? and foldTag =?", strArr2, null, null, "id desc ", "0,20");
        } else {
            String[] strArr3 = {"0", "0", "0", sourceType + "", "0", puid, "0", lastId};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and sourceType =? and top =? and puid =? and foldTag =? and id <?", strArr3, null, null, "id desc ", "0,20") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and sourceType =? and top =? and puid =? and foldTag =? and id <?", strArr3, null, null, "id desc ", "0,20");
        }
        m136084n(cursorQuery);
        arrayList.addAll(query(cursorQuery, f128562i));
        m136083g(cursorQuery);
        return arrayList;
    }

    /* renamed from: V */
    public List<NoticeInfo> m136110V(String lastId, String limit) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(lastId)) {
            String[] strArr = {"0", "0", "0", "1", puid};
            Cursor cursorQuery2 = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and top =? and puid =?", strArr, null, null, "topTime desc ") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and top =? and puid =?", strArr, null, null, "topTime desc ");
            m136084n(cursorQuery2);
            arrayList.addAll(query(cursorQuery2, f128562i));
            m136083g(cursorQuery2);
            String[] strArr2 = {"0", "0", "0", "0", puid};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and top =? and puid =?", strArr2, null, null, "id desc ", limit) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and top =? and puid =?", strArr2, null, null, "id desc ", limit);
        } else {
            String[] strArr3 = {"0", "0", "0", "0", puid, lastId};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and top =? and puid =? and id <?", strArr3, null, null, "id desc ", "0,20") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and top =? and puid =? and id <?", strArr3, null, null, "id desc ", "0,20");
        }
        m136084n(cursorQuery);
        arrayList.addAll(query(cursorQuery, f128562i));
        m136083g(cursorQuery);
        return arrayList;
    }

    /* renamed from: W */
    public List<NoticeInfo> m136111W(String lastId, int isRead) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(lastId)) {
            String[] strArr = {"0", "0", "0", "1", "0", puid, isRead + "", "1"};
            Cursor cursorQuery2 = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and top =? and foldTag =? and puid =? and ( isread =? or readStatus =? )", strArr, null, null, "topTime desc ") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and top =? and foldTag =? and puid =? and ( isread =? or readStatus =? )", strArr, null, null, "topTime desc ");
            m136084n(cursorQuery2);
            arrayList.addAll(query(cursorQuery2, f128562i));
            m136083g(cursorQuery2);
            String str = "select * from list_noticeinfo where puid = " + puid + " and top = 0 and recycle = 0 and (isread = " + isRead + " or redDot = 0) and sendTag = 0  and folderId = '0'and (foldId = 0 or foldId is null) UNION select * from list_noticeinfo where puid = " + puid + " and recycle = 0 and (isread = " + isRead + " or redDot = 0) and sendTag = 0  and folderId = '0'  and foldId != 0  group by foldId HAVING MAX(id) ORDER BY redDot ASC, id DESC LIMIT 20 ";
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery(str, null) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, str, null);
        } else {
            String[] strArr2 = {"0", "0", "0", "0", "0", puid, isRead + "", "1", lastId};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and top =? and foldTag =? and puid =? and ( isread =? or readStatus =? ) and id <?", strArr2, null, null, "id desc ", "0,20") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and top =? and foldTag =? and puid =? and ( isread =? or readStatus =? ) and id <?", strArr2, null, null, "id desc ", "0,20");
        }
        m136084n(cursorQuery);
        arrayList.addAll(query(cursorQuery, f128562i));
        m136083g(cursorQuery);
        return arrayList;
    }

    /* renamed from: X */
    public List<NoticeInfo> m136112X(String lastId, int isRead) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(lastId)) {
            String[] strArr = {"0", "0", "0", "1", puid, isRead + "", "1"};
            Cursor cursorQuery2 = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and top =? and puid =? and ( isread =? or readStatus =? )", strArr, null, null, "topTime desc ") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and top =? and puid =? and ( isread =? or readStatus =? )", strArr, null, null, "topTime desc ");
            m136084n(cursorQuery2);
            arrayList.addAll(query(cursorQuery2, f128562i));
            m136083g(cursorQuery2);
            String str = " select * from list_noticeinfo where  puid = " + puid + " and sendTag = 0 and folderId = 0 and recycle = 0 and top = 0  and (isread = " + isRead + " or readStatus = 1) ORDER BY redDot ASC, id DESC LIMIT 20";
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery(str, null) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, str, null);
        } else {
            String[] strArr2 = {"0", "0", "0", "0", puid, isRead + "", "1", lastId};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and top =? and puid =? and ( isread =? or readStatus =? ) and id <?", strArr2, null, null, "id desc ", "0,20") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and top =? and puid =? and ( isread =? or readStatus =? ) and id <?", strArr2, null, null, "id desc ", "0,20");
        }
        m136084n(cursorQuery);
        arrayList.addAll(query(cursorQuery, f128562i));
        m136083g(cursorQuery);
        return arrayList;
    }

    /* renamed from: Y */
    public List<NoticeInfo> m136113Y(String lastId, int sourceType) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(lastId)) {
            String[] strArr = {"0", "0", "0", sourceType + "", "1", puid};
            Cursor cursorQuery2 = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and sourceType =? and top =? and puid =?", strArr, null, null, "topTime desc ") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and sourceType =? and top =? and puid =?", strArr, null, null, "topTime desc ");
            m136084n(cursorQuery2);
            arrayList.addAll(query(cursorQuery2, f128562i));
            m136083g(cursorQuery2);
            String[] strArr2 = {"0", "0", "0", sourceType + "", "0", puid};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and sourceType =? and top =? and puid =?", strArr2, null, null, "id desc ", "0,20") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and sourceType =? and top =? and puid =?", strArr2, null, null, "id desc ", "0,20");
        } else {
            String[] strArr3 = {"0", "0", "0", sourceType + "", "0", puid, lastId};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and sourceType =? and top =? and puid =? and id <?", strArr3, null, null, "id desc ", "0,20") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and sourceType =? and top =? and puid =? and id <?", strArr3, null, null, "id desc ", "0,20");
        }
        m136084n(cursorQuery);
        arrayList.addAll(query(cursorQuery, f128562i));
        m136083g(cursorQuery);
        return arrayList;
    }

    /* renamed from: Z */
    public List<NoticeInfo> m136114Z(String lastId) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(lastId)) {
            String[] strArr = {"0", "0", "0", "1", puid};
            Cursor cursorQuery2 = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and sourceType in (4000,4001,4002) and top =? and puid =?", strArr, null, null, "topTime desc ") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and sourceType in (4000,4001,4002) and top =? and puid =?", strArr, null, null, "topTime desc ");
            m136084n(cursorQuery2);
            arrayList.addAll(query(cursorQuery2, f128562i));
            m136083g(cursorQuery2);
            String[] strArr2 = {"0", "0", "0", "0", puid};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and sourceType in (4000,4001,4002) and top =? and puid =?", strArr2, null, null, "id desc ", "0,20") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and sourceType in (4000,4001,4002) and top =? and puid =?", strArr2, null, null, "id desc ", "0,20");
        } else {
            String[] strArr3 = {"0", "0", "0", "0", puid, lastId};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and sourceType in (4000,4001,4002) and top =? and puid =? and id <?", strArr3, null, null, "id desc ", "0,20") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and sourceType in (4000,4001,4002) and top =? and puid =? and id <?", strArr3, null, null, "id desc ", "0,20");
        }
        m136084n(cursorQuery);
        arrayList.addAll(query(cursorQuery, f128562i));
        m136083g(cursorQuery);
        return arrayList;
    }

    /* renamed from: a0 */
    public List<NoticeInfo> m136115a0(String lastId) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(lastId)) {
            String[] strArr = {"0", "0", "0", "1", puid};
            Cursor cursorQuery2 = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and sourceType in (0,14) and top =? and puid =?", strArr, null, null, "topTime desc ") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and sourceType in (0,14) and top =? and puid =?", strArr, null, null, "topTime desc ");
            m136084n(cursorQuery2);
            arrayList.addAll(query(cursorQuery2, f128562i));
            m136083g(cursorQuery2);
            String[] strArr2 = {"0", "0", "0", "0", puid};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and sourceType in (0,14) and top =? and puid =?", strArr2, null, null, "id desc ", "0,20") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and sourceType in (0,14) and top =? and puid =?", strArr2, null, null, "id desc ", "0,20");
        } else {
            String[] strArr3 = {"0", "0", "0", "0", puid, lastId};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and sourceType in (0,14) and top =? and puid =? and id <?", strArr3, null, null, "id desc ", "0,20") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and sourceType in (0,14) and top =? and puid =? and id <?", strArr3, null, null, "id desc ", "0,20");
        }
        m136084n(cursorQuery);
        arrayList.addAll(query(cursorQuery, f128562i));
        m136083g(cursorQuery);
        return arrayList;
    }

    /* renamed from: b0 */
    public List<NoticeInfo> m136116b0(String lastId) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(lastId)) {
            String[] strArr = {"0", "0", "0", "1", puid};
            Cursor cursorQuery2 = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and sourceType =5000 and top =? and puid =?", strArr, null, null, "topTime desc ") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and sourceType =5000 and top =? and puid =?", strArr, null, null, "topTime desc ");
            arrayList.addAll(query(cursorQuery2, f128562i));
            m136083g(cursorQuery2);
            String[] strArr2 = {"0", "0", "0", "0", puid};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and sourceType =5000 and top =? and puid =?", strArr2, null, null, "id desc ", "0,20") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and sourceType =5000 and top =? and puid =?", strArr2, null, null, "id desc ", "0,20");
        } else {
            String[] strArr3 = {"0", "0", "0", "0", puid, lastId};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and sourceType =5000 and top =? and puid =? and id <?", strArr3, null, null, "id desc ", "0,20") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and sourceType =5000 and top =? and puid =? and id <?", strArr3, null, null, "id desc ", "0,20");
        }
        arrayList.addAll(query(cursorQuery, f128562i));
        m136083g(cursorQuery);
        return arrayList;
    }

    /* renamed from: c0 */
    public List<NoticeInfo> m136117c0() {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        ArrayList arrayList = new ArrayList();
        String[] strArr = {"1", puid};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "recycle =? and puid =?", strArr, null, null, "recycleTime desc ") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "recycle =? and puid =?", strArr, null, null, "recycleTime desc ");
        m136084n(cursorQuery);
        arrayList.addAll(query(cursorQuery, f128561h));
        m136083g(cursorQuery);
        return arrayList;
    }

    /* renamed from: d0 */
    public List<NoticeInfo> m136118d0(String lastId) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(lastId)) {
            String[] strArr = {"1", "0", "0", "1", puid};
            Cursor cursorQuery2 = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and top =? and puid =?", strArr, null, null, "topTime desc ") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and top =? and puid =?", strArr, null, null, "topTime desc ");
            m136084n(cursorQuery2);
            arrayList.addAll(query(cursorQuery2, f128561h));
            m136083g(cursorQuery2);
            String[] strArr2 = {"1", "0", "0", "0", puid};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and top =? and puid =?", strArr2, null, null, "id desc ", "0,20") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and top =? and puid =?", strArr2, null, null, "id desc ", "0,20");
        } else {
            String[] strArr3 = {"1", "0", "0", "0", puid, lastId};
            cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and top =? and puid =? and id <?", strArr3, null, null, "id desc ", "0,20") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sendTag =? and folderId =? and recycle =? and top =? and puid =? and id <?", strArr3, null, null, "id desc ", "0,20");
        }
        m136084n(cursorQuery);
        arrayList.addAll(query(cursorQuery, f128561h));
        m136083g(cursorQuery);
        return arrayList;
    }

    public boolean delete(String id2) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid(), id2};
        if (C0264s.m968a(sQLiteDatabaseM163641i)) {
            NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C33666o.f128696d, "puid =? and id =?", strArr);
            return true;
        }
        sQLiteDatabaseM163641i.delete(C33666o.f128696d, "puid =? and id =?", strArr);
        return true;
    }

    /* renamed from: f0 */
    public final String m136120f0(String kw2, int type, int folderId, String tag, int isShow, int offset) {
        String strM136129k0;
        String strM136131l0;
        StringBuilder sb2 = new StringBuilder();
        if (type == 4001 || type == 4000 || type == 0 || type == 1 || type == 2 || type == 6) {
            strM136129k0 = m136129k0(m136133m0(kw2));
            strM136131l0 = m136131l0(m136133m0(kw2));
        } else {
            strM136129k0 = "";
            if (type == 7) {
                strM136129k0 = m136129k0(m136133m0(kw2));
                strM136131l0 = "";
            } else {
                strM136131l0 = (type == 3 || type == 4 || type == 9) ? m136131l0(m136133m0(kw2)) : "";
            }
        }
        sb2.append("select *, ");
        sb2.append("case when title like ? then 5 ");
        sb2.append("when createrName like ? then 5 ");
        sb2.append("when toNames like ? then 4 ");
        sb2.append("when tocc like ? then 3 ");
        sb2.append("when content like ? then 2 ");
        sb2.append("when reply like ? then 1 else 0 end as searchType ");
        sb2.append("from list_noticeinfo where");
        sb2.append(m136119e0(type, folderId, tag, isShow));
        sb2.append("(title like ? ");
        sb2.append("or createrName like ? ");
        sb2.append("or content like ? ");
        sb2.append("or toNames like ? ");
        sb2.append("or tocc like ? ");
        sb2.append(strM136129k0);
        sb2.append(strM136131l0);
        sb2.append(" or reply like ?) ");
        sb2.append("order by searchType desc, id desc");
        sb2.append(" limit 20 offset " + offset);
        C6335d.m22919d().mo22905d("#getQueryString#", sb2.toString());
        return sb2.toString();
    }

    /* renamed from: g0 */
    public List<NoticeInfo> m136121g0(int isRead, int redDot) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        ArrayList arrayList = new ArrayList();
        String[] strArr = {"0", "1", redDot + "", puid, isRead + "", "1"};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sendTag =? and top =? and redDot =? and puid =? and ( isread =? or readStatus =? )", strArr, null, null, "topTime desc ") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sendTag =? and top =? and redDot =? and puid =? and ( isread =? or readStatus =? )", strArr, null, null, "topTime desc ");
        m136084n(cursorQuery);
        InterfaceC6764d<NoticeInfo> interfaceC6764d = f128561h;
        arrayList.addAll(query(cursorQuery, interfaceC6764d));
        String[] strArr2 = {"0", "0", redDot + "", puid, isRead + "", "1"};
        Cursor cursorQuery2 = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sendTag =? and top =? and redDot =? and puid =? and ( isread =? or readStatus =? )", strArr2, null, null, "id desc ") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sendTag =? and top =? and redDot =? and puid =? and ( isread =? or readStatus =? )", strArr2, null, null, "id desc ");
        m136084n(cursorQuery2);
        arrayList.addAll(query(cursorQuery2, interfaceC6764d));
        m136083g(cursorQuery);
        m136083g(cursorQuery2);
        return arrayList;
    }

    /* renamed from: h */
    public final ContentValues m136122h(NoticeInfo noticeInfo, String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("puid", str);
        contentValues.put("id", Integer.valueOf(noticeInfo.getId()));
        contentValues.put("logo", noticeInfo.getLogo());
        contentValues.put("title", noticeInfo.getTitle());
        if (noticeInfo.getContent() != null) {
            contentValues.put("content", noticeInfo.getContent());
        }
        contentValues.put("createrPuid", Integer.valueOf(noticeInfo.getCreaterPuid()));
        contentValues.put("insertTime", Long.valueOf(noticeInfo.getInsertTime()));
        contentValues.put("createrName", noticeInfo.getCreaterName());
        contentValues.put("toNames", noticeInfo.getToNameStr());
        contentValues.put("sourceType", Integer.valueOf(noticeInfo.getSourceType()));
        contentValues.put("tag", noticeInfo.getTag());
        contentValues.put("idCode", noticeInfo.getIdCode());
        contentValues.put("send_sign", Integer.valueOf(noticeInfo.getSend_sign()));
        contentValues.put("top", Integer.valueOf(noticeInfo.getTop()));
        contentValues.put("count_all", Integer.valueOf(noticeInfo.getCount_all()));
        contentValues.put("count_read", Integer.valueOf(noticeInfo.getCount_read()));
        contentValues.put("isread", Integer.valueOf(noticeInfo.getIsread()));
        contentValues.put(C33666o.f128714v, Integer.valueOf(noticeInfo.getReadStatus()));
        contentValues.put("folderId", Integer.valueOf(noticeInfo.getFolderId()));
        contentValues.put("letterMode", noticeInfo.getLetterMode());
        contentValues.put("allowComments", Integer.valueOf(noticeInfo.getAllowComments()));
        contentValues.put("receiverArray", noticeInfo.getReceiverArrayStr());
        contentValues.put("tocc", noticeInfo.getToccStr());
        contentValues.put("editor_data_id", noticeInfo.getEditorId());
        contentValues.put("is_rtf", Integer.valueOf(noticeInfo.getIsRtf()));
        if (noticeInfo.getRtf_content() != null) {
            contentValues.put("rtf_content", noticeInfo.getRtf_content());
        }
        contentValues.put("extend_param", noticeInfo.getExtendParamStr());
        contentValues.put("imgs", noticeInfo.getImgStr());
        contentValues.put("attachment", noticeInfo.getAttachment());
        contentValues.put("reply", noticeInfo.getReplyStr());
        contentValues.put("issuing_dept_id", noticeInfo.getIssuingDeptId());
        contentValues.put("sourceUrl", noticeInfo.getSourceUrl());
        contentValues.put(C33666o.f128677K, Integer.valueOf(noticeInfo.getIsProcess()));
        contentValues.put("status", Integer.valueOf(noticeInfo.getStatus()));
        contentValues.put(C33666o.f128679M, noticeInfo.getIssuingArrayStr());
        contentValues.put("sendTag", Integer.valueOf(noticeInfo.getSendTag()));
        contentValues.put(C33666o.f128681O, Long.valueOf(noticeInfo.getTopTime()));
        contentValues.put("updateTime", Long.valueOf(noticeInfo.getUpdateTime()));
        contentValues.put(C33666o.f128683Q, Integer.valueOf(noticeInfo.getReqSendParams()));
        contentValues.put("redDot", Integer.valueOf(noticeInfo.getRedDot()));
        contentValues.put("foldId", Long.valueOf(noticeInfo.getFoldId()));
        contentValues.put("foldTag", Integer.valueOf(noticeInfo.getFoldTag()));
        contentValues.put(C33666o.f128687U, noticeInfo.getCollect());
        contentValues.put(C33666o.f128688V, Long.valueOf(noticeInfo.getCollectTime()));
        contentValues.put(C33666o.f128689W, Integer.valueOf(noticeInfo.getRecycle()));
        contentValues.put(C33666o.f128690X, Long.valueOf(noticeInfo.getRecycleTime()));
        contentValues.put("uuid", noticeInfo.getUuid());
        contentValues.put(C33666o.f128692Z, Integer.valueOf(noticeInfo.isGrayReadTag() ? 1 : 0));
        if (noticeInfo.getExtendParam() != null) {
            contentValues.put(C33666o.f128693a0, Integer.valueOf(noticeInfo.getExtendParam().getRawType()));
        }
        return contentValues;
    }

    /* renamed from: h0 */
    public List<NoticeInfo> m136123h0(long foldId) throws SQLiteException {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid(), foldId + "", "0", "0"};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "puid =? and foldId =? and recycle =? and folderId =?", strArr, null, null, "id desc ") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "puid =? and foldId =? and recycle =? and folderId =?", strArr, null, null, "id desc ");
        m136084n(cursorQuery);
        List<NoticeInfo> listQuery = query(cursorQuery, f128562i);
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return listQuery;
    }

    /* renamed from: i */
    public boolean m136124i(int id2, int sendTag) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid(), id2 + "", sendTag + ""};
        if (C0264s.m968a(sQLiteDatabaseM163641i)) {
            NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C33666o.f128696d, "puid =? and id =? and sendTag =?", strArr);
            return true;
        }
        sQLiteDatabaseM163641i.delete(C33666o.f128696d, "puid =? and id =? and sendTag =?", strArr);
        return true;
    }

    /* renamed from: i0 */
    public int m136125i0(long foldId) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {"count(1)"};
        String[] strArr2 = {AccountManager.m97946E().m97969F().getPuid(), foldId + "", "0", "0"};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, strArr, "puid =? and foldId =? and recycle =? and folderId =?", strArr2, null, null, "id desc ") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, strArr, "puid =? and foldId =? and recycle =? and folderId =?", strArr2, null, null, "id desc ");
        if (cursorQuery != null) {
            i = cursorQuery.moveToNext() ? cursorQuery.getInt(0) : 0;
            cursorQuery.close();
        }
        return i;
    }

    /* renamed from: j0 */
    public List<NoticeInfo> m136127j0(long foldId) throws SQLiteException {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid(), foldId + "", "0", "0", "0"};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "puid =? and foldId =? and recycle =? and sendTag =? and folderId =?", strArr, null, null, "id desc ") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "puid =? and foldId =? and recycle =? and sendTag =? and folderId =?", strArr, null, null, "id desc ");
        m136084n(cursorQuery);
        List<NoticeInfo> listQuery = query(cursorQuery, f128561h);
        m136083g(cursorQuery);
        return listQuery;
    }

    /* renamed from: k */
    public boolean m136128k() throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid()};
        if (C0264s.m968a(sQLiteDatabaseM163641i)) {
            NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C33666o.f128696d, "puid =?", strArr);
            return true;
        }
        sQLiteDatabaseM163641i.delete(C33666o.f128696d, "puid =?", strArr);
        return true;
    }

    /* renamed from: k0 */
    public final String m136129k0(List<String> puids) {
        StringBuilder sb2 = new StringBuilder();
        if (!C33960f.m137131g(puids)) {
            Iterator<String> it = puids.iterator();
            while (it.hasNext()) {
                sb2.append(" or receiverArray like " + ("'%\"puid\":\"" + it.next() + "\"%'"));
            }
        }
        return sb2.toString();
    }

    /* renamed from: l */
    public boolean m136130l(String folderId) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid(), folderId};
        if (C0264s.m968a(sQLiteDatabaseM163641i)) {
            NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C33666o.f128696d, "puid =? and folderId =?", strArr);
            return true;
        }
        sQLiteDatabaseM163641i.delete(C33666o.f128696d, "puid =? and folderId =?", strArr);
        return true;
    }

    /* renamed from: l0 */
    public final String m136131l0(List<String> puids) {
        StringBuilder sb2 = new StringBuilder();
        if (!C33960f.m137131g(puids)) {
            Iterator<String> it = puids.iterator();
            while (it.hasNext()) {
                sb2.append(" or createrPuid = " + it.next());
            }
        }
        return sb2.toString();
    }

    /* renamed from: m */
    public boolean m136132m(NoticeInfo noticeInfo) throws SQLiteException {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid(), noticeInfo.getId() + "", noticeInfo.getSendTag() + ""};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "puid =? and id =? and sendTag =?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "puid =? and id =? and sendTag =?", strArr, null, null, null);
        boolean zExist = exist(cursorQuery);
        m136083g(cursorQuery);
        return zExist;
    }

    /* renamed from: n0 */
    public int m136134n0() {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {"count(1)"};
        String[] strArr2 = {AccountManager.m97946E().m97969F().getPuid(), "0", "1"};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, strArr, "puid =? and recycle =? and sendTag =?", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, strArr, "puid =? and recycle =? and sendTag =?", strArr2, null, null, null);
        int i11 = 0;
        if (cursorQuery != null && cursorQuery.moveToNext()) {
            i11 = cursorQuery.getInt(0);
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return i11;
    }

    /* renamed from: o */
    public int m136135o() {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid()};
        Cursor cursorRawQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery("select count(1) from list_noticeinfo where puid =?", strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, "select count(1) from list_noticeinfo where puid =?", strArr);
        int i11 = 0;
        if (cursorRawQuery != null && cursorRawQuery.moveToNext()) {
            i11 = cursorRawQuery.getInt(0);
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        return i11;
    }

    /* renamed from: o0 */
    public int m136136o0() throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        String[] strArr = {"count(1)"};
        String[] strArr2 = {AccountManager.m97946E().m97969F().getPuid(), "1"};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.query(C33666o.f128696d, strArr, "puid =? and recycle =?", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163641i, C33666o.f128696d, strArr, "puid =? and recycle =?", strArr2, null, null, null);
        int i11 = 0;
        if (cursorQuery != null && cursorQuery.moveToNext()) {
            i11 = cursorQuery.getInt(0);
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return i11;
    }

    /* renamed from: p */
    public List<NoticeInfo> m136137p(long foldId, int folderId) throws SQLiteException {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid(), foldId + "", "0", folderId + "", "0"};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "puid =? and foldId =? and recycle =? and folderId =? and sendTag =?", strArr, null, null, "id desc ") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "puid =? and foldId =? and recycle =? and folderId =? and sendTag =?", strArr, null, null, "id desc ");
        m136084n(cursorQuery);
        List<NoticeInfo> listQuery = query(cursorQuery, f128561h);
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return listQuery;
    }

    /* renamed from: p0 */
    public int m136138p0(Folders folders) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {"count(1)"};
        String[] strArr2 = {AccountManager.m97946E().m97969F().getPuid(), "0", "0", folders.getId() + "", "0", "0", "1"};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, strArr, "puid =? and redDot =? and recycle =? and folderId =? and sendTag =? and ( isread =? or readStatus =? ) ", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, strArr, "puid =? and redDot =? and recycle =? and folderId =? and sendTag =? and ( isread =? or readStatus =? ) ", strArr2, null, null, null);
        int i11 = 0;
        if (cursorQuery != null && cursorQuery.moveToNext()) {
            i11 = cursorQuery.getInt(0);
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return i11;
    }

    /* renamed from: q */
    public int m136139q(long foldId, int folderId) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {"count(1)"};
        String[] strArr2 = {AccountManager.m97946E().m97969F().getPuid(), foldId + "", "0", folderId + "", "0"};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, strArr, "puid =? and foldId =? and recycle =? and folderId =? and sendTag =?", strArr2, null, null, "id desc ") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, strArr, "puid =? and foldId =? and recycle =? and folderId =? and sendTag =?", strArr2, null, null, "id desc ");
        if (cursorQuery != null) {
            i = cursorQuery.moveToNext() ? cursorQuery.getInt(0) : 0;
            cursorQuery.close();
        }
        return i;
    }

    /* renamed from: r */
    public List<NoticeInfo> m136141r() {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        ArrayList arrayList = new ArrayList();
        String[] strArr = {"0", "0", puid, "2", "3"};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "sendTag =? and recycle =? and puid =? and ( rawType =? or rawType =? )", strArr, null, null, "id desc ") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "sendTag =? and recycle =? and puid =? and ( rawType =? or rawType =? )", strArr, null, null, "id desc ");
        m136084n(cursorQuery);
        arrayList.addAll(query(cursorQuery, f128561h));
        m136083g(cursorQuery);
        return arrayList;
    }

    /* renamed from: r0 */
    public boolean m136142r0(List<NoticeInfo> listNoticeInfo, String puid) {
        if (listNoticeInfo == null || listNoticeInfo.isEmpty()) {
            return false;
        }
        Iterator<NoticeInfo> it = listNoticeInfo.iterator();
        while (it.hasNext()) {
            m136144s0(it.next(), puid);
        }
        return true;
    }

    /* renamed from: s */
    public int m136143s() throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        String[] strArr = {"count(1)"};
        String[] strArr2 = {AccountManager.m97946E().m97969F().getPuid(), "0", "1"};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.query(C33666o.f128696d, strArr, "puid =? and recycle =? and collect =?", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163641i, C33666o.f128696d, strArr, "puid =? and recycle =? and collect =?", strArr2, null, null, null);
        int i11 = 0;
        if (cursorQuery != null && cursorQuery.moveToNext()) {
            i11 = cursorQuery.getInt(0);
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return i11;
    }

    /* renamed from: s0 */
    public boolean m136144s0(NoticeInfo noticeInfo, String puid) {
        if (noticeInfo == null) {
            return false;
        }
        synchronized (this) {
            try {
                if (m136132m(noticeInfo)) {
                    return m136146u0(noticeInfo, puid);
                }
                return m136140q0(noticeInfo, puid);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: u */
    public int m136145u(long foldId, int folderId) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {"count(1)"};
        String[] strArr2 = {AccountManager.m97946E().m97969F().getPuid(), foldId + "", "0", folderId + "", "0", "0", "0", "1"};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, strArr, "puid =? and foldId =? and recycle =? and folderId =? and redDot =? and sendTag =? and ( isread =? or readStatus =? ) ", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, strArr, "puid =? and foldId =? and recycle =? and folderId =? and redDot =? and sendTag =? and ( isread =? or readStatus =? ) ", strArr2, null, null, null);
        int i11 = 0;
        if (cursorQuery != null && cursorQuery.moveToNext()) {
            i11 = cursorQuery.getInt(0);
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return i11;
    }

    /* renamed from: v */
    public int m136147v(long foldId) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {"count(1)"};
        String[] strArr2 = {AccountManager.m97946E().m97969F().getPuid(), foldId + "", "0", "0", "0", "0", "0", "1"};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, strArr, "puid =? and foldId =? and recycle =? and folderId =? and redDot =? and sendTag =? and ( isread =? or readStatus =? ) ", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, strArr, "puid =? and foldId =? and recycle =? and folderId =? and redDot =? and sendTag =? and ( isread =? or readStatus =? ) ", strArr2, null, null, null);
        int i11 = 0;
        if (cursorQuery != null && cursorQuery.moveToNext()) {
            i11 = cursorQuery.getInt(0);
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return i11;
    }

    /* renamed from: v0 */
    public int m136148v0(int folderId, long foldId) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        ContentValues contentValues = new ContentValues();
        contentValues.put("foldTag", (Integer) 1);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("folderId =? and ");
        sb2.append("foldId = ? and ");
        sb2.append("sendTag = ? and ");
        sb2.append("puid = ?");
        String string = sb2.toString();
        String[] strArr = {folderId + "", foldId + "", "0", AccountManager.m97946E().m97969F().getPuid()};
        if (C0264s.m968a(sQLiteDatabaseM163640h)) {
            NBSSQLiteInstrumentation.update(sQLiteDatabaseM163640h, C33666o.f128696d, contentValues, string, strArr);
        } else {
            sQLiteDatabaseM163640h.update(C33666o.f128696d, contentValues, string, strArr);
        }
        ContentValues contentValues2 = new ContentValues();
        contentValues2.put("foldTag", (Integer) 0);
        sb2.append(" and id =(select max( id) from list_noticeinfo where folderId = ? and foldId =? and recycle =? and sendTag =? and puid = ?)");
        String string2 = sb2.toString();
        String[] strArr2 = {folderId + "", foldId + "", "0", AccountManager.m97946E().m97969F().getPuid(), folderId + "", foldId + "", "0", "0", AccountManager.m97946E().m97969F().getPuid()};
        return !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.update(C33666o.f128696d, contentValues2, string2, strArr2) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163640h, C33666o.f128696d, contentValues2, string2, strArr2);
    }

    /* renamed from: w */
    public int m136149w() {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {"count(1)"};
        String[] strArr2 = {AccountManager.m97946E().m97969F().getPuid(), "0", "0", "0", "0", "1"};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, strArr, "puid =? and redDot =? and recycle =? and sendTag =? and ( isread =? or readStatus =? ) ", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, strArr, "puid =? and redDot =? and recycle =? and sendTag =? and ( isread =? or readStatus =? ) ", strArr2, null, null, null);
        int i11 = 0;
        if (cursorQuery != null && cursorQuery.moveToNext()) {
            i11 = cursorQuery.getInt(0);
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return i11;
    }

    /* renamed from: w0 */
    public int m136150w0(NoticeInfo noticeInfo, int newFolderId, int mode) {
        if (noticeInfo == null) {
            return 1;
        }
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        ContentValues contentValues = new ContentValues();
        contentValues.put("folderId", Integer.valueOf(newFolderId));
        if (mode == 0) {
            String[] strArr = {noticeInfo.getId() + "", AccountManager.m97946E().m97969F().getPuid()};
            return !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.update(C33666o.f128696d, contentValues, "id =? and puid =?", strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163640h, C33666o.f128696d, contentValues, "id =? and puid =?", strArr);
        }
        String[] strArr2 = {noticeInfo.getFolderId() + "", AccountManager.m97946E().m97969F().getPuid(), noticeInfo.getFoldId() + ""};
        return !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.update(C33666o.f128696d, contentValues, "folderId =? and puid =? and foldId =?", strArr2) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163640h, C33666o.f128696d, contentValues, "folderId =? and puid =? and foldId =?", strArr2);
    }

    /* renamed from: x */
    public List<NoticeInfo> m136151x() throws SQLiteException {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid(), "1", "0", "1"};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33666o.f128696d, null, "puid =? and isread =? and recycle =? and readStatus =?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33666o.f128696d, null, "puid =? and isread =? and recycle =? and readStatus =?", strArr, null, null, null);
        m136084n(cursorQuery);
        List<NoticeInfo> listQuery = query(cursorQuery, f128561h);
        m136083g(cursorQuery);
        return listQuery;
    }

    /* renamed from: y */
    public int m136153y() {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid()};
        Cursor cursorRawQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery("SELECT MAX( id ) from list_noticeinfo where puid =? and sourceType in (4000,4001,4002)", strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, "SELECT MAX( id ) from list_noticeinfo where puid =? and sourceType in (4000,4001,4002)", strArr);
        int i11 = 0;
        if (cursorRawQuery != null && cursorRawQuery.moveToNext()) {
            i11 = cursorRawQuery.getInt(0);
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        return i11;
    }

    /* renamed from: y0 */
    public void m136154y0(int createrPuid, String createrName) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        ContentValues contentValues = new ContentValues();
        contentValues.put("createrName", createrName);
        String[] strArr = {createrPuid + "", createrName};
        if (C0264s.m968a(sQLiteDatabaseM163641i)) {
            NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C33666o.f128696d, contentValues, "createrPuid =? and createrName !=?", strArr);
        } else {
            sQLiteDatabaseM163641i.update(C33666o.f128696d, contentValues, "createrPuid =? and createrName !=?", strArr);
        }
    }

    /* renamed from: z */
    public int m136155z() {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid()};
        Cursor cursorRawQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery("SELECT MAX( id ) from list_noticeinfo where puid =?", strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, "SELECT MAX( id ) from list_noticeinfo where puid =?", strArr);
        int i11 = 0;
        if (cursorRawQuery != null && cursorRawQuery.moveToNext()) {
            i11 = cursorRawQuery.getInt(0);
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        return i11;
    }

    /* renamed from: z0 */
    public boolean m136156z0() throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        ContentValues contentValues = new ContentValues();
        contentValues.put("redDot", (Integer) 1);
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid(), "0"};
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C33666o.f128696d, contentValues, "puid =? and sendTag =?", strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C33666o.f128696d, contentValues, "puid =? and sendTag =?", strArr)) > 0;
    }

    public C33659h(Context context) {
        super(context);
    }

    /* renamed from: t0 */
    public static boolean m136086t0(SQLiteDatabase db2, String tableName) {
        Cursor cursorRawQuery;
        String[] strArr = {tableName};
        if (!C0264s.m968a(db2)) {
            cursorRawQuery = db2.rawQuery("select name from sqlite_temp_master where type='table' and name = ? ", strArr);
        } else {
            cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(db2, "select name from sqlite_temp_master where type='table' and name = ? ", strArr);
        }
        boolean z11 = false;
        if (cursorRawQuery != null) {
            if (cursorRawQuery.getCount() > 0) {
                z11 = true;
            }
            cursorRawQuery.close();
        }
        return z11;
    }

    /* renamed from: A0 */
    public boolean m136088A0(int id2, int sendTag, int type) {
        return m136090B0(m136092D(id2, sendTag), type);
    }

    /* renamed from: e0 */
    public final String m136119e0(int type, int folderId, String tag, int isShow) {
        AccountManager.m97946E().m97969F().getPuid();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(" puid =? and ");
        if (type == 1) {
            sb2.append(" sourceType in (0,14) and ");
        } else if (type == 2) {
            sb2.append(" sourceType =? and ");
        } else if (type == 3) {
            sb2.append(" sourceType in (4000,4001,4002) and ");
        } else if (type == 4) {
            sb2.append(" sendTag =? and (isread =? or readStatus =? ) and ");
        } else if (type == 5) {
            sb2.append(" sendTag =? and tag =? and ");
        } else if (type == 6) {
            sb2.append(" folderId =? and ");
            if (isShow == 1) {
                sb2.append(" sourceType in (0,14) and ");
            } else if (isShow == 2) {
                sb2.append(" sourceType =? and ");
            } else if (isShow == 3) {
                sb2.append(" sourceType in (4000,4001,4002) and ");
            } else if (isShow == 4) {
                sb2.append(" sendTag =? and (isread =? or readStatus =? ) and ");
            } else if (isShow == 6) {
                sb2.append(" sourceType = 5000 and ");
            }
        } else if (type == 7) {
            sb2.append(" sendTag =? and ");
        } else if (type == 4000) {
            sb2.append(" collect = 1 and ");
        } else if (type == 8) {
            sb2.append("tag =? and ");
        } else if (type == 9) {
            sb2.append(" sourceType = 5000 and ");
        }
        if (type == 4001) {
            sb2.append(" recycle = 1 and ");
        } else {
            sb2.append(" recycle = 0 and ");
        }
        return sb2.toString();
    }

    /* renamed from: j */
    public boolean m136126j(NoticeInfo noticeInfo) throws InterruptedException {
        C6335d.m22919d().m23008u().mo22905d(f128560g, noticeInfo.getSendTag() + " = delete = " + noticeInfo.getId());
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid(), noticeInfo.getId() + "", noticeInfo.getSendTag() + ""};
        if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
            sQLiteDatabaseM163641i.delete(C33666o.f128696d, "puid =? and id =? and sendTag =?", strArr);
            return true;
        }
        NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C33666o.f128696d, "puid =? and id =? and sendTag =?", strArr);
        return true;
    }

    /* renamed from: m0 */
    public final List<String> m136133m0(String kw2) {
        List<ContactPersonInfo> listM74970e = C19065e.m74966a().m74970e(kw2);
        ArrayList arrayList = new ArrayList();
        if (!C33960f.m137131g(listM74970e)) {
            Iterator<ContactPersonInfo> it = listM74970e.iterator();
            while (it.hasNext()) {
                String puid = it.next().getPuid();
                if (!C26117w.m106867s(puid)) {
                    arrayList.add(puid);
                }
            }
        }
        return arrayList;
    }
}
