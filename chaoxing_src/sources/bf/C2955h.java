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
import com.chaoxing.mobile.chat.bean.ChatGroupHelp;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import tg.C40294m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: bf.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C2955h extends C40294m {

    /* renamed from: b */
    public static C2955h f3037b;

    /* renamed from: c */
    public static final InterfaceC6764d<ChatGroupHelp> f3038c = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: bf.h$a */
    public class a extends AbstractC6762b<ChatGroupHelp> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public ChatGroupHelp mo4261a(Cursor cursor) throws SQLiteException {
            ChatGroupHelp chatGroupHelp = new ChatGroupHelp();
            chatGroupHelp.setId(m24593h(cursor, "id"));
            chatGroupHelp.setMembers(m24593h(cursor, C2964q.f3067f));
            chatGroupHelp.setMembersSize(m24590e(cursor, C2964q.f3068g));
            return chatGroupHelp;
        }
    }

    /* renamed from: h */
    public boolean m4267h() {
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146791a.m163641i();
                if (C0264s.m968a(sQLiteDatabaseM163641i)) {
                    NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C2964q.f3065d, null, null);
                } else {
                    sQLiteDatabaseM163641i.delete(C2964q.f3065d, null, null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    /* renamed from: m */
    public boolean m4269m(ChatGroupHelp chatGroupHelp) {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146791a.m163641i();
                ContentValues contentValuesM4266g = m4266g(chatGroupHelp);
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(C2964q.f3065d, null, contentValuesM4266g) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C2964q.f3065d, null, contentValuesM4266g)) > 0;
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: p */
    public boolean m4272p(ChatGroupHelp chatGroupHelp) {
        boolean z11;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabaseM163641i = this.f146791a.m163641i();
                ContentValues contentValuesM4266g = m4266g(chatGroupHelp);
                String strM4265l = m4265l();
                String[] strArr = {chatGroupHelp.getId()};
                z11 = (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C2964q.f3065d, contentValuesM4266g, strM4265l, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C2964q.f3065d, contentValuesM4266g, strM4265l, strArr)) > 0;
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: j */
    public static synchronized C2955h m4263j(Context context) {
        try {
            if (f3037b == null) {
                f3037b = new C2955h(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f3037b;
    }

    /* renamed from: k */
    private String m4264k() {
        return C2964q.f3065d;
    }

    /* renamed from: l */
    private String m4265l() {
        return "id = ?";
    }

    /* renamed from: g */
    public final ContentValues m4266g(ChatGroupHelp chatGroupHelp) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", chatGroupHelp.getId());
        contentValues.put(C2964q.f3067f, chatGroupHelp.getMembers());
        contentValues.put(C2964q.f3068g, Integer.valueOf(chatGroupHelp.getMembersSize()));
        return contentValues;
    }

    /* renamed from: i */
    public ChatGroupHelp m4268i(String id2) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146791a.m163640h();
        String strM4265l = m4265l();
        String[] strArr = {id2};
        return (ChatGroupHelp) get(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C2964q.f3065d, null, strM4265l, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C2964q.f3065d, null, strM4265l, strArr, null, null, null), f3038c);
    }

    /* renamed from: o */
    public boolean m4271o(String id2) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146791a.m163641i();
        String strM4265l = m4265l();
        String[] strArr = {id2};
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C2964q.f3065d, strM4265l, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C2964q.f3065d, strM4265l, strArr)) > 0;
    }

    public C2955h(Context context) {
        super(context);
    }

    public boolean exist(String id2) {
        Cursor cursorQuery;
        if (TextUtils.isEmpty(id2)) {
            return false;
        }
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146791a.m163640h();
        String strM4264k = m4264k();
        String strM4265l = m4265l();
        String[] strArr = {id2};
        if (!C0264s.m968a(sQLiteDatabaseM163640h)) {
            cursorQuery = sQLiteDatabaseM163640h.query(strM4264k, null, strM4265l, strArr, null, null, null);
        } else {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, strM4264k, null, strM4265l, strArr, null, null, null);
        }
        return exist(cursorQuery);
    }

    /* renamed from: n */
    public boolean m4270n(ChatGroupHelp chatGroupHelp) {
        if (exist(chatGroupHelp.getId())) {
            return m4272p(chatGroupHelp);
        }
        return m4269m(chatGroupHelp);
    }
}
