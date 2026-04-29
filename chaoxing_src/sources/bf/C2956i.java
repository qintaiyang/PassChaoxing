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
import com.chaoxing.mobile.chat.bean.ConversationFolder;
import com.chaoxing.mobile.chat.manager.ConversationFolderManager;
import com.chaoxing.study.account.AccountManager;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.Iterator;
import java.util.List;
import tg.C40296o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: bf.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C2956i extends C40296o {

    /* renamed from: b */
    public static C2956i f3039b;

    /* renamed from: c */
    public static final InterfaceC6764d<ConversationFolder> f3040c = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: bf.i$a */
    public class a extends AbstractC6762b<ConversationFolder> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public ConversationFolder mo4261a(Cursor cursor) throws SQLiteException {
            ConversationFolder conversationFolder = new ConversationFolder();
            conversationFolder.setId(m24593h(cursor, "id"));
            conversationFolder.setName(m24593h(cursor, "name"));
            conversationFolder.setCreateTime(m24591f(cursor, "create_time"));
            conversationFolder.setUpdateTime(m24591f(cursor, "update_time"));
            conversationFolder.setPid(m24593h(cursor, "pid"));
            conversationFolder.setLevel(m24590e(cursor, "level"));
            conversationFolder.setIgnored(m24590e(cursor, C2965r.f3078k));
            return conversationFolder;
        }
    }

    /* renamed from: h */
    public boolean m4278h() {
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146793a.m163641i();
                String[] strArr = {ConversationFolderManager.f28308j};
                if (C0264s.m968a(sQLiteDatabaseM163641i)) {
                    NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C2965r.f3071d, "id!=?", strArr);
                } else {
                    sQLiteDatabaseM163641i.delete(C2965r.f3071d, "id!=?", strArr);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    /* renamed from: o */
    public boolean m4282o(ConversationFolder conversationFolder) {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146793a.m163641i();
                ContentValues contentValuesM4277g = m4277g(conversationFolder);
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(C2965r.f3071d, null, contentValuesM4277g) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C2965r.f3071d, null, contentValuesM4277g)) > 0;
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: r */
    public boolean m4285r(ConversationFolder conversationFolder) {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146793a.m163641i();
                ContentValues contentValuesM4277g = m4277g(conversationFolder);
                String strM4276n = m4276n();
                String[] strArr = {conversationFolder.getId()};
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C2965r.f3071d, contentValuesM4277g, strM4276n, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C2965r.f3071d, contentValuesM4277g, strM4276n, strArr)) > 0;
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: s */
    public boolean m4286s(List<ConversationFolder> conversationFolderList) {
        boolean z11 = false;
        if (conversationFolderList == null) {
            return false;
        }
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146793a.m163641i();
                sQLiteDatabaseM163641i.beginTransaction();
                NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C2965r.f3071d, "uid =? or uid is NULL", new String[]{AccountManager.m97946E().m97969F().getUid()});
                Iterator<ConversationFolder> it = conversationFolderList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z11 = true;
                        break;
                    }
                    if (NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C2965r.f3071d, null, m4277g(it.next())) <= 0) {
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

    /* renamed from: l */
    public static synchronized C2956i m4274l(Context context) {
        try {
            if (f3039b == null) {
                f3039b = new C2956i(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f3039b;
    }

    /* renamed from: m */
    private String m4275m() {
        return C2965r.f3071d;
    }

    /* renamed from: g */
    public final ContentValues m4277g(ConversationFolder conversationFolder) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", conversationFolder.getId());
        contentValues.put("name", conversationFolder.getName());
        contentValues.put("create_time", Long.valueOf(conversationFolder.getCreateTime()));
        contentValues.put("update_time", Long.valueOf(conversationFolder.getUpdateTime()));
        contentValues.put("pid", conversationFolder.getPid());
        contentValues.put("level", Integer.valueOf(conversationFolder.getLevel()));
        contentValues.put(C2965r.f3078k, Integer.valueOf(conversationFolder.getIgnored()));
        contentValues.put("uid", AccountManager.m97946E().m97969F().getUid());
        return contentValues;
    }

    /* renamed from: k */
    public ConversationFolder m4281k(String id2) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146793a.m163640h();
        String strM4276n = m4276n();
        String[] strArr = {id2};
        return (ConversationFolder) get(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C2965r.f3071d, null, strM4276n, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C2965r.f3071d, null, strM4276n, strArr, null, null, null), f3040c);
    }

    /* renamed from: q */
    public boolean m4284q(String id2) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146793a.m163641i();
        String strM4276n = m4276n();
        String[] strArr = {id2};
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C2965r.f3071d, strM4276n, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C2965r.f3071d, strM4276n, strArr)) > 0;
    }

    public C2956i(Context context) {
        super(context);
    }

    /* renamed from: n */
    private String m4276n() {
        return "id = ? and uid = " + AccountManager.m97946E().m97969F().getUid();
    }

    public boolean exist(String id2) {
        Cursor cursorQuery;
        if (TextUtils.isEmpty(id2)) {
            return false;
        }
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146793a.m163640h();
        String strM4275m = m4275m();
        String strM4276n = m4276n();
        String[] strArr = {id2};
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            cursorQuery = sQLiteDatabaseM163640h.query(strM4275m, null, strM4276n, strArr, null, null, null);
        } else {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, strM4275m, null, strM4276n, strArr, null, null, null);
        }
        return exist(cursorQuery);
    }

    /* renamed from: i */
    public boolean m4279i(String name) {
        Cursor cursorQuery;
        if (TextUtils.isEmpty(name)) {
            return false;
        }
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146793a.m163640h();
        String uid = AccountManager.m97946E().m97969F().getUid();
        String strM4275m = m4275m();
        String[] strArr = {name, uid};
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            cursorQuery = sQLiteDatabaseM163640h.query(strM4275m, null, "name = ? and uid = ?", strArr, null, null, null);
        } else {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, strM4275m, null, "name = ? and uid = ?", strArr, null, null, null);
        }
        return exist(cursorQuery);
    }

    /* renamed from: j */
    public List<ConversationFolder> m4280j() {
        Cursor cursorQuery;
        String uid = AccountManager.m97946E().m97969F().getUid();
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146793a.m163640h();
        String[] strArr = {uid};
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            cursorQuery = sQLiteDatabaseM163640h.query(C2965r.f3071d, null, "uid = ? or uid is NULL", strArr, null, null, null);
        } else {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C2965r.f3071d, null, "uid = ? or uid is NULL", strArr, null, null, null);
        }
        return query(cursorQuery, f3040c);
    }

    /* renamed from: p */
    public boolean m4283p(ConversationFolder conversationFolder) {
        if (exist(conversationFolder.getId())) {
            return m4285r(conversationFolder);
        }
        return m4282o(conversationFolder);
    }
}
