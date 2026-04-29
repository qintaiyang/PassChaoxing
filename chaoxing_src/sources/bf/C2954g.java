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
import com.chaoxing.mobile.chat.bean.ChatFromInfo;
import com.chaoxing.study.account.AccountManager;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import tg.C40294m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: bf.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C2954g extends C40294m {

    /* renamed from: b */
    public static C2954g f3035b;

    /* renamed from: c */
    public static final InterfaceC6764d<ChatFromInfo> f3036c = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: bf.g$a */
    public class a extends AbstractC6762b<ChatFromInfo> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public ChatFromInfo mo4261a(Cursor cursor) throws SQLiteException {
            ChatFromInfo chatFromInfo = new ChatFromInfo();
            chatFromInfo.setPuid(m24593h(cursor, "puid"));
            chatFromInfo.setUid(m24593h(cursor, "uid"));
            chatFromInfo.setType(m24590e(cursor, "type"));
            chatFromInfo.setDataInfo(m24593h(cursor, C2963p.f3062i));
            return chatFromInfo;
        }
    }

    /* renamed from: h */
    public boolean m4254h() {
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146791a.m163641i();
                if (C0264s.m968a(sQLiteDatabaseM163641i)) {
                    NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C2963p.f3057d, null, null);
                } else {
                    sQLiteDatabaseM163641i.delete(C2963p.f3057d, null, null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    /* renamed from: m */
    public boolean m4257m(ChatFromInfo chatFromInfo) {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146791a.m163641i();
                ContentValues contentValuesM4253g = m4253g(chatFromInfo);
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(C2963p.f3057d, null, contentValuesM4253g) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C2963p.f3057d, null, contentValuesM4253g)) > 0;
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: p */
    public boolean m4260p(ChatFromInfo chatFromInfo) {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146791a.m163641i();
                ContentValues contentValuesM4253g = m4253g(chatFromInfo);
                String strM4252l = m4252l();
                String[] strArr = {chatFromInfo.getUid()};
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C2963p.f3057d, contentValuesM4253g, strM4252l, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C2963p.f3057d, contentValuesM4253g, strM4252l, strArr)) > 0;
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: j */
    public static synchronized C2954g m4251j(Context context) {
        try {
            if (f3035b == null) {
                f3035b = new C2954g(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f3035b;
    }

    /* renamed from: l */
    private String m4252l() {
        return "uid = ? and mypuid='" + AccountManager.m97946E().m97969F().getPuid() + "'";
    }

    /* renamed from: g */
    public final ContentValues m4253g(ChatFromInfo chatFromInfo) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(C2963p.f3058e, AccountManager.m97946E().m97969F().getPuid());
        contentValues.put("uid", chatFromInfo.getUid());
        contentValues.put("puid", chatFromInfo.getPuid());
        contentValues.put("type", Integer.valueOf(chatFromInfo.getType()));
        contentValues.put(C2963p.f3062i, chatFromInfo.getDataInfo());
        return contentValues;
    }

    /* renamed from: i */
    public ChatFromInfo m4255i(String uid) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146791a.m163640h();
        String strM4252l = m4252l();
        String[] strArr = {uid};
        return (ChatFromInfo) get(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C2963p.f3057d, null, strM4252l, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C2963p.f3057d, null, strM4252l, strArr, null, null, null), f3036c);
    }

    /* renamed from: k */
    public final String m4256k() {
        return C2963p.f3057d;
    }

    /* renamed from: o */
    public boolean m4259o(String uid) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146791a.m163641i();
        String strM4252l = m4252l();
        String[] strArr = {uid};
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C2963p.f3057d, strM4252l, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C2963p.f3057d, strM4252l, strArr)) > 0;
    }

    public C2954g(Context context) {
        super(context);
    }

    public boolean exist(String id2) {
        Cursor cursorQuery;
        if (TextUtils.isEmpty(id2)) {
            return false;
        }
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146791a.m163640h();
        String strM4256k = m4256k();
        String strM4252l = m4252l();
        String[] strArr = {id2};
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            cursorQuery = sQLiteDatabaseM163640h.query(strM4256k, null, strM4252l, strArr, null, null, null);
        } else {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, strM4256k, null, strM4252l, strArr, null, null, null);
        }
        return exist(cursorQuery);
    }

    /* renamed from: n */
    public boolean m4258n(ChatFromInfo chatFromInfo) {
        if (exist(chatFromInfo.getUid())) {
            return m4260p(chatFromInfo);
        }
        return m4257m(chatFromInfo);
    }
}
