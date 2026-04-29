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
import com.chaoxing.mobile.chat.bean.ConversationItem;
import com.chaoxing.mobile.chat.manager.ConversationFolderManager;
import com.chaoxing.study.account.AccountManager;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.Iterator;
import java.util.List;
import tg.C40296o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: bf.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C2957j extends C40296o {

    /* renamed from: b */
    public static C2957j f3041b;

    /* renamed from: c */
    public static final InterfaceC6764d<ConversationItem> f3042c = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: bf.j$a */
    public class a extends AbstractC6762b<ConversationItem> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public ConversationItem mo4261a(Cursor cursor) throws SQLiteException {
            ConversationItem conversationItem = new ConversationItem();
            conversationItem.setId(m24593h(cursor, "id"));
            conversationItem.setType(m24590e(cursor, "type"));
            conversationItem.setUpdateTime(m24591f(cursor, "update_time"));
            conversationItem.setInsertTime(m24591f(cursor, "insert_time"));
            conversationItem.setFolderId(m24593h(cursor, "folderId"));
            conversationItem.setStatus(m24590e(cursor, "status"));
            conversationItem.setIsDelConversation(m24590e(cursor, C2966s.f3088j));
            return conversationItem;
        }
    }

    /* renamed from: h */
    public boolean m4292h() {
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146793a.m163641i();
                String[] strArr = {ConversationFolderManager.f28308j, ConversationFolderManager.f28309k};
                if (C0264s.m968a(sQLiteDatabaseM163641i)) {
                    NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C2966s.f3082d, "folderId!=? and folderId!=?", strArr);
                } else {
                    sQLiteDatabaseM163641i.delete(C2966s.f3082d, "folderId!=? and folderId!=?", strArr);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    /* renamed from: o */
    public boolean m4296o(ConversationItem conversationItem) {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146793a.m163641i();
                ContentValues contentValuesM4291g = m4291g(conversationItem);
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(C2966s.f3082d, null, contentValuesM4291g) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C2966s.f3082d, null, contentValuesM4291g)) > 0;
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: q */
    public boolean m4298q(String id2, int type) {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146793a.m163641i();
                String strM4290n = m4290n();
                String[] strArr = {id2, type + ""};
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C2966s.f3082d, strM4290n, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C2966s.f3082d, strM4290n, strArr)) > 0;
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: r */
    public boolean m4299r() {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146793a.m163641i();
                String[] strArr = {"0", AccountManager.m97946E().m97969F().getUid()};
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C2966s.f3082d, "folderId != ? and folderId is not null and uid = ?", strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C2966s.f3082d, "folderId != ? and folderId is not null and uid = ?", strArr)) > 0;
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: s */
    public boolean m4300s() {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146793a.m163641i();
                String[] strArr = {"0", AccountManager.m97946E().m97969F().getUid()};
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C2966s.f3082d, "(folderId = ? or folderId is null) and status = 1 and uid = ?", strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C2966s.f3082d, "(folderId = ? or folderId is null) and status = 1 and uid = ?", strArr)) > 0;
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: t */
    public boolean m4301t(String folderId) {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146793a.m163641i();
                String[] strArr = {folderId, AccountManager.m97946E().m97969F().getUid()};
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C2966s.f3082d, "folderId = ? and uid = ?", strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C2966s.f3082d, "folderId = ? and uid = ?", strArr)) > 0;
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: u */
    public boolean m4302u(ConversationItem conversationItem) {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146793a.m163641i();
                ContentValues contentValuesM4291g = m4291g(conversationItem);
                String strM4290n = m4290n();
                String[] strArr = {conversationItem.getId(), conversationItem.getType() + ""};
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C2966s.f3082d, contentValuesM4291g, strM4290n, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C2966s.f3082d, contentValuesM4291g, strM4290n, strArr)) > 0;
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: v */
    public boolean m4303v(List<ConversationItem> conversationItemList) {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146793a.m163641i();
                sQLiteDatabaseM163641i.beginTransaction();
                Iterator<ConversationItem> it = conversationItemList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z11 = true;
                        break;
                    }
                    ConversationItem next = it.next();
                    ContentValues contentValuesM4291g = m4291g(next);
                    z11 = false;
                    if (m4295k(next.getId(), next.getType()) != null) {
                        if (NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C2966s.f3082d, contentValuesM4291g, m4290n(), new String[]{next.getId(), next.getType() + ""}) <= 0) {
                            break;
                        }
                    } else if (NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C2966s.f3082d, null, contentValuesM4291g) <= 0) {
                        break;
                    }
                }
                if (z11) {
                    sQLiteDatabaseM163641i.setTransactionSuccessful();
                }
                sQLiteDatabaseM163641i.endTransaction();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z11;
    }

    /* renamed from: w */
    public boolean m4304w(String id2, int type, int status) {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146793a.m163641i();
                ContentValues contentValues = new ContentValues();
                contentValues.put("status", Integer.valueOf(status));
                String strM4290n = m4290n();
                String[] strArr = {id2, type + ""};
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C2966s.f3082d, contentValues, strM4290n, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C2966s.f3082d, contentValues, strM4290n, strArr)) > 0;
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: l */
    public static synchronized C2957j m4288l(Context context) {
        try {
            if (f3041b == null) {
                f3041b = new C2957j(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f3041b;
    }

    /* renamed from: m */
    private String m4289m() {
        return C2966s.f3082d;
    }

    /* renamed from: g */
    public final ContentValues m4291g(ConversationItem conversationItem) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", conversationItem.getId());
        contentValues.put("type", Integer.valueOf(conversationItem.getType()));
        contentValues.put("update_time", Long.valueOf(conversationItem.getUpdateTime()));
        contentValues.put("insert_time", Long.valueOf(conversationItem.getInsertTime()));
        contentValues.put("folderId", conversationItem.getFolderId());
        contentValues.put("status", Integer.valueOf(conversationItem.getStatus()));
        contentValues.put(C2966s.f3088j, Integer.valueOf(conversationItem.getIsDelConversation()));
        contentValues.put("uid", AccountManager.m97946E().m97969F().getUid());
        return contentValues;
    }

    /* renamed from: k */
    public ConversationItem m4295k(String id2, int type) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146793a.m163640h();
        String strM4290n = m4290n();
        String[] strArr = {id2, type + ""};
        return (ConversationItem) get(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C2966s.f3082d, null, strM4290n, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C2966s.f3082d, null, strM4290n, strArr, null, null, null), f3042c);
    }

    public C2957j(Context context) {
        super(context);
    }

    /* renamed from: n */
    private String m4290n() {
        return "id = ? and type = ? and uid = " + AccountManager.m97946E().m97969F().getUid();
    }

    /* renamed from: i */
    public boolean m4293i(String id2, int type) {
        Cursor cursorQuery;
        if (TextUtils.isEmpty(id2)) {
            return false;
        }
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146793a.m163640h();
        String strM4289m = m4289m();
        String strM4290n = m4290n();
        String[] strArr = {id2, type + ""};
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            cursorQuery = sQLiteDatabaseM163640h.query(strM4289m, null, strM4290n, strArr, null, null, null);
        } else {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, strM4289m, null, strM4290n, strArr, null, null, null);
        }
        return exist(cursorQuery);
    }

    /* renamed from: j */
    public List<ConversationItem> m4294j() {
        Cursor cursorQuery;
        String uid = AccountManager.m97946E().m97969F().getUid();
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146793a.m163640h();
        String[] strArr = {uid};
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            cursorQuery = sQLiteDatabaseM163640h.query(C2966s.f3082d, null, "uid = ?", strArr, null, null, null);
        } else {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C2966s.f3082d, null, "uid = ?", strArr, null, null, null);
        }
        return query(cursorQuery, f3042c);
    }

    /* renamed from: p */
    public boolean m4297p(ConversationItem conversationItem) {
        if (m4293i(conversationItem.getId(), conversationItem.getType())) {
            return m4302u(conversationItem);
        }
        return m4296o(conversationItem);
    }
}
