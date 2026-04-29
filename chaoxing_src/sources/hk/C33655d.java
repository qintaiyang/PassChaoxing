package hk;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import androidx.activity.C0264s;
import com.chaoxing.core.dao.AbstractC6762b;
import com.chaoxing.core.dao.InterfaceC6764d;
import com.chaoxing.mobile.notify.bean.Folders;
import com.chaoxing.study.account.AccountManager;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import io.noties.markwon.image.C34306j;
import java.util.Iterator;
import java.util.List;
import tg.C40293l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: hk.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C33655d extends C40293l {

    /* renamed from: b */
    public static C33655d f128547b;

    /* renamed from: c */
    public static final InterfaceC6764d<Folders> f128548c = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: hk.d$a */
    public class a extends AbstractC6762b<Folders> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Folders mo4261a(Cursor cursor) throws SQLiteException {
            Folders folders = new Folders();
            folders.setId(m24590e(cursor, "folderId"));
            folders.setCreaterPuid(m24590e(cursor, "createrPuid"));
            folders.setTop(m24590e(cursor, C33662k.f128571h));
            folders.setFolderName(m24593h(cursor, "folderName"));
            folders.setNoticeCount(m24590e(cursor, C33662k.f128573j));
            folders.setOrder(m24590e(cursor, "folderOrder"));
            folders.setUuid(m24593h(cursor, C33662k.f128575l));
            folders.setNoReadCount(m24590e(cursor, C33662k.f128576m));
            folders.setPid(m24590e(cursor, C33662k.f128577n));
            folders.setSendFolder(m24590e(cursor, C33662k.f128578o));
            folders.setNoticeFilters(m24593h(cursor, C33662k.f128579p));
            return folders;
        }
    }

    /* renamed from: m */
    public static synchronized C33655d m136028m(Context context) {
        try {
            if (f128547b == null) {
                f128547b = new C33655d(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f128547b;
    }

    public boolean delete(String folderId) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        String[] strArr = {folderId, AccountManager.m97946E().m97969F().getPuid()};
        if (C0264s.m968a(sQLiteDatabaseM163641i)) {
            NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C33662k.f128567d, "folderId =? and puid =?", strArr);
            return true;
        }
        sQLiteDatabaseM163641i.delete(C33662k.f128567d, "folderId =? and puid =?", strArr);
        return true;
    }

    /* renamed from: g */
    public final void m136029g(Cursor cursor) {
        if (cursor != null) {
            cursor.close();
        }
    }

    /* renamed from: h */
    public final ContentValues m136030h(Folders folders) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("puid", AccountManager.m97946E().m97969F().getPuid());
        contentValues.put("folderId", Integer.valueOf(folders.getId()));
        contentValues.put("createrPuid", Integer.valueOf(folders.getCreaterPuid()));
        contentValues.put(C33662k.f128571h, Integer.valueOf(folders.getTop()));
        contentValues.put("folderName", folders.getFolderName());
        contentValues.put(C33662k.f128573j, Integer.valueOf(folders.getNoticeCount()));
        contentValues.put("folderOrder", Integer.valueOf(folders.getOrder()));
        contentValues.put(C33662k.f128575l, folders.getUuid());
        contentValues.put(C33662k.f128576m, Integer.valueOf(folders.getNoReadCount()));
        contentValues.put(C33662k.f128577n, Integer.valueOf(folders.getPid()));
        contentValues.put(C33662k.f128578o, Integer.valueOf(folders.getSendFolder()));
        contentValues.put(C33662k.f128579p, folders.getNoticeFilters());
        return contentValues;
    }

    /* renamed from: i */
    public boolean m136031i() throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid()};
        if (C0264s.m968a(sQLiteDatabaseM163641i)) {
            NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C33662k.f128567d, "puid =?", strArr);
            return true;
        }
        sQLiteDatabaseM163641i.delete(C33662k.f128567d, "puid =?", strArr);
        return true;
    }

    /* renamed from: j */
    public boolean m136032j(int folderId) throws SQLiteException {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {folderId + "", AccountManager.m97946E().m97969F().getPuid()};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33662k.f128567d, null, "folderId =? and puid =?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33662k.f128567d, null, "folderId =? and puid =?", strArr, null, null, null);
        boolean zExist = exist(cursorQuery);
        m136029g(cursorQuery);
        return zExist;
    }

    /* renamed from: k */
    public int m136033k() {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid()};
        Cursor cursorRawQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery("select count(1) from list_noticefolder where puid =?", strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, "select count(1) from list_noticefolder where puid =?", strArr);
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
    public List<Folders> m136034l() throws SQLiteException {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid()};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33662k.f128567d, null, "puid =?", strArr, null, null, "folderOrder desc") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33662k.f128567d, null, "puid =?", strArr, null, null, "folderOrder desc");
        List<Folders> listQuery = query(cursorQuery, f128548c);
        m136029g(cursorQuery);
        return listQuery;
    }

    /* renamed from: n */
    public Folders m136035n(String folderId) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {folderId, AccountManager.m97946E().m97969F().getPuid()};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33662k.f128567d, null, "folderId =? and puid =?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33662k.f128567d, null, "folderId =? and puid =?", strArr, null, null, null);
        Folders folders = (Folders) get(cursorQuery, f128548c);
        m136029g(cursorQuery);
        return folders;
    }

    /* renamed from: o */
    public boolean m136036o(Folders folders) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        ContentValues contentValuesM136030h = m136030h(folders);
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(C33662k.f128567d, null, contentValuesM136030h) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C33662k.f128567d, null, contentValuesM136030h)) > 0;
    }

    /* renamed from: p */
    public boolean m136037p(List<Folders> listFolders) {
        if (listFolders == null || listFolders.isEmpty()) {
            return false;
        }
        Iterator<Folders> it = listFolders.iterator();
        while (it.hasNext()) {
            m136038q(it.next());
        }
        return true;
    }

    /* renamed from: q */
    public boolean m136038q(Folders folders) {
        if (folders == null) {
            return false;
        }
        return m136032j(folders.getId()) ? m136040s(folders) : m136036o(folders);
    }

    /* renamed from: r */
    public List<Folders> m136039r(String kw2) throws SQLiteException {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {C34306j.f129810a + kw2 + C34306j.f129810a, AccountManager.m97946E().m97969F().getPuid()};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C33662k.f128567d, null, "folderName like ?  and puid =?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C33662k.f128567d, null, "folderName like ?  and puid =?", strArr, null, null, null);
        List<Folders> listQuery = query(cursorQuery, f128548c);
        m136029g(cursorQuery);
        return listQuery;
    }

    /* renamed from: s */
    public boolean m136040s(Folders folders) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        ContentValues contentValuesM136030h = m136030h(folders);
        String[] strArr = {folders.getId() + "", AccountManager.m97946E().m97969F().getPuid()};
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C33662k.f128567d, contentValuesM136030h, "folderId =? and puid =?", strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C33662k.f128567d, contentValuesM136030h, "folderId =? and puid =?", strArr)) > 0;
    }

    /* renamed from: t */
    public boolean m136041t() throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        ContentValues contentValues = new ContentValues();
        contentValues.put(C33662k.f128573j, (Integer) 0);
        String[] strArr = {AccountManager.m97946E().m97969F().getPuid()};
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C33662k.f128567d, contentValues, "puid =?", strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C33662k.f128567d, contentValues, "puid =?", strArr)) > 0;
    }

    public C33655d(Context context) {
        super(context);
    }
}
