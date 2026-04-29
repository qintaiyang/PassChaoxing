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
import com.chaoxing.mobile.chat.bean.MessageFileInfo;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import io.noties.markwon.image.C34306j;
import java.util.List;
import tg.C40294m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: bf.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C2961n extends C40294m {

    /* renamed from: b */
    public static C2961n f3053b;

    /* renamed from: c */
    public static final InterfaceC6764d<MessageFileInfo> f3054c = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: bf.n$a */
    public class a extends AbstractC6762b<MessageFileInfo> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public MessageFileInfo mo4261a(Cursor cursor) throws SQLiteException {
            MessageFileInfo messageFileInfo = new MessageFileInfo();
            messageFileInfo.setConversationId(m24593h(cursor, C2970w.f3132m));
            messageFileInfo.setMsgId(m24593h(cursor, "msg_id"));
            messageFileInfo.setAttachStr(m24593h(cursor, C2970w.f3125f));
            messageFileInfo.setName(m24593h(cursor, "name"));
            messageFileInfo.setTuid(m24593h(cursor, C2970w.f3128i));
            messageFileInfo.setSend_time(m24591f(cursor, "send_time"));
            messageFileInfo.setTitle(m24593h(cursor, "title"));
            messageFileInfo.setStatus(m24590e(cursor, "status"));
            messageFileInfo.setSync(m24590e(cursor, "sync"));
            messageFileInfo.setTopTime(m24591f(cursor, C2970w.f3133n));
            return messageFileInfo;
        }
    }

    /* renamed from: A */
    public boolean m4349A(boolean success, List<MessageFileInfo> msgList) throws InterruptedException {
        if (msgList == null || msgList.isEmpty()) {
            return false;
        }
        if (!success) {
            return m4366z(msgList, 0);
        }
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146791a.m163641i();
        sQLiteDatabaseM163641i.beginTransaction();
        for (int i11 = 0; i11 < msgList.size(); i11++) {
            MessageFileInfo messageFileInfo = msgList.get(i11);
            if (messageFileInfo.getStatus() == 1) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("status", (Integer) 0);
                contentValues.put("sync", (Integer) 0);
                NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C2970w.f3123d, contentValues, "msg_id=?", new String[]{messageFileInfo.getMsgId()});
            } else if (messageFileInfo.getStatus() == 3) {
                NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C2970w.f3123d, "msg_id=?", new String[]{messageFileInfo.getMsgId()});
            }
        }
        sQLiteDatabaseM163641i.setTransactionSuccessful();
        sQLiteDatabaseM163641i.endTransaction();
        return true;
    }

    /* renamed from: i */
    public boolean m4352i() {
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146791a.m163641i();
                if (C0264s.m968a(sQLiteDatabaseM163641i)) {
                    NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C2970w.f3123d, null, null);
                } else {
                    sQLiteDatabaseM163641i.delete(C2970w.f3123d, null, null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    /* renamed from: q */
    public boolean m4357q(MessageFileInfo messageFileInfo) {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146791a.m163641i();
                ContentValues contentValuesM4351h = m4351h(messageFileInfo);
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(C2970w.f3123d, null, contentValuesM4351h) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C2970w.f3123d, null, contentValuesM4351h)) > 0;
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: v */
    public boolean m4362v(String... msgids) throws InterruptedException {
        if (msgids != null && msgids.length != 0) {
            StringBuilder sb2 = new StringBuilder();
            for (int i11 = 0; i11 < msgids.length; i11++) {
                sb2.append("msg_id");
                sb2.append("=?");
                if (i11 < msgids.length - 1) {
                    sb2.append(" or ");
                }
            }
            SQLiteDatabase sQLiteDatabaseM163641i = this.f146791a.m163641i();
            String string = sb2.toString();
            if ((!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C2970w.f3123d, string, msgids) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C2970w.f3123d, string, msgids)) > 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: x */
    public boolean m4364x(MessageFileInfo messageFileInfo) {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146791a.m163641i();
                ContentValues contentValuesM4351h = m4351h(messageFileInfo);
                String strM4348p = m4348p();
                String[] strArr = {messageFileInfo.getMsgId()};
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C2970w.f3123d, contentValuesM4351h, strM4348p, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C2970w.f3123d, contentValuesM4351h, strM4348p, strArr)) > 0;
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: y */
    public boolean m4365y(List<MessageFileInfo> msgList) throws InterruptedException {
        if (msgList == null || msgList.isEmpty()) {
            return false;
        }
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146791a.m163641i();
        sQLiteDatabaseM163641i.beginTransaction();
        for (MessageFileInfo messageFileInfo : msgList) {
            NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C2970w.f3123d, "msg_id=?", new String[]{messageFileInfo.getMsgId()});
            messageFileInfo.setStatus(0);
            messageFileInfo.setSync(0);
            NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C2970w.f3123d, null, m4351h(messageFileInfo));
        }
        sQLiteDatabaseM163641i.setTransactionSuccessful();
        sQLiteDatabaseM163641i.endTransaction();
        return true;
    }

    /* renamed from: z */
    public boolean m4366z(List<MessageFileInfo> msgList, int syncstatus) throws InterruptedException {
        if (msgList != null && !msgList.isEmpty()) {
            SQLiteDatabase sQLiteDatabaseM163641i = this.f146791a.m163641i();
            ContentValues contentValues = new ContentValues();
            contentValues.put("sync", Integer.valueOf(syncstatus));
            StringBuilder sb2 = new StringBuilder();
            String[] strArr = new String[msgList.size()];
            for (int i11 = 0; i11 < msgList.size(); i11++) {
                strArr[i11] = msgList.get(i11).getMsgId();
                sb2.append("msg_id");
                sb2.append("=?");
                if (i11 < msgList.size() - 1) {
                    sb2.append(" or ");
                }
            }
            String string = sb2.toString();
            if ((!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C2970w.f3123d, contentValues, string, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C2970w.f3123d, contentValues, string, strArr)) > 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: m */
    public static synchronized C2961n m4346m(Context context) {
        try {
            if (f3053b == null) {
                f3053b = new C2961n(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f3053b;
    }

    /* renamed from: o */
    private String m4347o() {
        return C2970w.f3123d;
    }

    /* renamed from: p */
    private String m4348p() {
        return "msg_id = ?";
    }

    /* renamed from: g */
    public void m4350g() throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146791a.m163641i();
        ContentValues contentValues = new ContentValues();
        contentValues.put("sync", (Integer) 0);
        String[] strArr = {"1"};
        if (C0264s.m968a(sQLiteDatabaseM163641i)) {
            NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C2970w.f3123d, contentValues, "sync=? or sync is null", strArr);
        } else {
            sQLiteDatabaseM163641i.update(C2970w.f3123d, contentValues, "sync=? or sync is null", strArr);
        }
    }

    /* renamed from: h */
    public final ContentValues m4351h(MessageFileInfo messageFileInfo) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(C2970w.f3132m, messageFileInfo.getConversationId());
        contentValues.put("msg_id", messageFileInfo.getMsgId());
        contentValues.put("name", messageFileInfo.getName());
        contentValues.put(C2970w.f3125f, messageFileInfo.getAttachStr());
        contentValues.put("title", messageFileInfo.getTitle());
        contentValues.put(C2970w.f3128i, messageFileInfo.getTuid());
        contentValues.put("send_time", Long.valueOf(messageFileInfo.getSend_time()));
        contentValues.put(C2970w.f3133n, Long.valueOf(messageFileInfo.getTopTime()));
        contentValues.put("status", Integer.valueOf(messageFileInfo.getStatus()));
        contentValues.put("sync", Integer.valueOf(messageFileInfo.getSync()));
        return contentValues;
    }

    /* renamed from: j */
    public boolean m4353j(String chatId) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146791a.m163641i();
        String[] strArr = {chatId, "0", "0"};
        if (C0264s.m968a(sQLiteDatabaseM163641i)) {
            NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C2970w.f3123d, "conversation_id=? and sync=? and status=?", strArr);
            return true;
        }
        sQLiteDatabaseM163641i.delete(C2970w.f3123d, "conversation_id=? and sync=? and status=?", strArr);
        return true;
    }

    /* renamed from: k */
    public List<MessageFileInfo> m4354k(String conversionId) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146791a.m163640h();
        String[] strArr = {conversionId, "3"};
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C2970w.f3123d, null, "conversation_id=? and status!=?", strArr, null, null, "top_time desc,send_time desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C2970w.f3123d, null, "conversation_id=? and status!=?", strArr, null, null, "top_time desc,send_time desc"), f3054c);
    }

    /* renamed from: l */
    public MessageFileInfo m4355l(String id2) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146791a.m163640h();
        String strM4348p = m4348p();
        String[] strArr = {id2};
        return (MessageFileInfo) get(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C2970w.f3123d, null, strM4348p, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C2970w.f3123d, null, strM4348p, strArr, null, null, null), f3054c);
    }

    /* renamed from: n */
    public List<MessageFileInfo> m4356n() {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146791a.m163640h();
        String[] strArr = {"1", "3", "1"};
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C2970w.f3123d, null, "(status=? or status=?) and sync!=?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C2970w.f3123d, null, "(status=? or status=?) and sync!=?", strArr, null, null, null), f3054c);
    }

    /* renamed from: s */
    public boolean m4359s(String msgId) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146791a.m163641i();
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) 3);
        String[] strArr = {msgId};
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C2970w.f3123d, contentValues, "msg_id=?", strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C2970w.f3123d, contentValues, "msg_id=?", strArr)) > 0;
    }

    /* renamed from: t */
    public boolean m4360t(String id2) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146791a.m163641i();
        String strM4348p = m4348p();
        String[] strArr = {id2};
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C2970w.f3123d, strM4348p, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C2970w.f3123d, strM4348p, strArr)) > 0;
    }

    /* renamed from: u */
    public boolean m4361u(String chatid) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146791a.m163641i();
        String[] strArr = {chatid};
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C2970w.f3123d, "conversation_id=?", strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C2970w.f3123d, "conversation_id=?", strArr)) > 0;
    }

    public C2961n(Context context) {
        super(context);
    }

    public boolean exist(String id2) {
        Cursor cursorQuery;
        if (TextUtils.isEmpty(id2)) {
            return false;
        }
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146791a.m163640h();
        String strM4347o = m4347o();
        String strM4348p = m4348p();
        String[] strArr = {id2};
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            cursorQuery = sQLiteDatabaseM163640h.query(strM4347o, null, strM4348p, strArr, null, null, null);
        } else {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, strM4347o, null, strM4348p, strArr, null, null, null);
        }
        return exist(cursorQuery);
    }

    /* renamed from: r */
    public boolean m4358r(MessageFileInfo messageFileInfo) {
        if (exist(messageFileInfo.getMsgId())) {
            return m4364x(messageFileInfo);
        }
        return m4357q(messageFileInfo);
    }

    /* renamed from: w */
    public List<MessageFileInfo> m4363w(String conversionId, String kw2) {
        Cursor cursorQuery;
        if (TextUtils.isEmpty(kw2)) {
            return m4354k(conversionId);
        }
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146791a.m163640h();
        String[] strArr = {conversionId, "3", C34306j.f129810a + kw2 + C34306j.f129810a};
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            cursorQuery = sQLiteDatabaseM163640h.query(C2970w.f3123d, null, "conversation_id=? and status!=? and name like ", strArr, null, null, "top_time desc,send_time desc");
        } else {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C2970w.f3123d, null, "conversation_id=? and status!=? and name like ", strArr, null, null, "top_time desc,send_time desc");
        }
        return query(cursorQuery, f3054c);
    }
}
