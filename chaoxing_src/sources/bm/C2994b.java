package bm;

import am.C0163c;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import androidx.activity.C0264s;
import com.chaoxing.study.account.AccountManager;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.ArrayList;
import java.util.List;
import tg.C40293l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: bm.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C2994b extends C40293l {

    /* renamed from: b */
    public static C2994b f3207b;

    /* renamed from: g */
    public synchronized boolean m4530g(int type) {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        if (sQLiteDatabaseM163641i.isOpen()) {
            return NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, "search_history", "type = ? and puid = ?", new String[]{String.valueOf(type), AccountManager.m97946E().m97969F().getPuid()}) > 0;
        }
        return false;
    }

    /* renamed from: h */
    public synchronized boolean m4531h(int type, String keyword) {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        if (sQLiteDatabaseM163641i.isOpen()) {
            return NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, "search_history", "keyword = ? and type = ? and puid = ?", new String[]{keyword, String.valueOf(type), AccountManager.m97946E().m97969F().getPuid()}) > 0;
        }
        return false;
    }

    /* renamed from: n */
    public synchronized boolean m4536n(C0163c searchHistory) {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        if (!sQLiteDatabaseM163641i.isOpen()) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("keyword", searchHistory.m916b());
        contentValues.put("count", Integer.valueOf(searchHistory.m915a()));
        contentValues.put("searchTime", Long.valueOf(searchHistory.m918d()));
        contentValues.put("type", Integer.valueOf(searchHistory.m919e()));
        contentValues.put("puid", AccountManager.m97946E().m97969F().getPuid());
        return NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, "search_history", null, contentValues) > 0;
    }

    /* renamed from: o */
    public synchronized boolean m4537o(C0163c searchHistory) {
        if (m4532i(searchHistory.m919e(), searchHistory.m916b())) {
            return m4538p(searchHistory);
        }
        return m4536n(searchHistory);
    }

    /* renamed from: p */
    public synchronized boolean m4538p(C0163c searchHistory) {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        if (!sQLiteDatabaseM163641i.isOpen()) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("keyword", searchHistory.m916b());
        contentValues.put("count", Integer.valueOf(searchHistory.m915a()));
        contentValues.put("searchTime", Long.valueOf(searchHistory.m918d()));
        contentValues.put("type", Integer.valueOf(searchHistory.m919e()));
        contentValues.put("puid", AccountManager.m97946E().m97969F().getPuid());
        return NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, "search_history", contentValues, "keyword = ? and type = ? and puid = ?", new String[]{searchHistory.m916b(), String.valueOf(searchHistory.m919e()), AccountManager.m97946E().m97969F().getPuid()}) > 0;
    }

    /* renamed from: q */
    public synchronized void m4539q() {
        try {
            String puid = AccountManager.m97946E().m97969F().getPuid();
            if (TextUtils.isEmpty(puid)) {
                return;
            }
            SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
            String[] strArr = {puid, ""};
            if (C0264s.m968a(sQLiteDatabaseM163641i)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseM163641i, "update search_history set puid=? where puid= ? or puid is null", strArr);
            } else {
                sQLiteDatabaseM163641i.execSQL("update search_history set puid=? where puid= ? or puid is null", strArr);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: l */
    public static synchronized C2994b m4529l(Context context) {
        try {
            if (f3207b == null) {
                f3207b = new C2994b(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f3207b;
    }

    /* renamed from: i */
    public boolean m4532i(int type, String keyWord) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        if (!sQLiteDatabaseM163640h.isOpen() || (cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, "search_history", null, "keyword = ? and type = ? and puid = ?", new String[]{keyWord, String.valueOf(type), AccountManager.m97946E().m97969F().getPuid()}, null, null, null)) == null) {
            return false;
        }
        int count = cursorQuery.getCount();
        cursorQuery.close();
        return count > 0;
    }

    /* renamed from: j */
    public C0163c m4533j(int type, String keyword) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        if (!sQLiteDatabaseM163640h.isOpen() || (cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, "search_history", null, "type = ? and keyword = ? and puid = ?", new String[]{String.valueOf(type), keyword, AccountManager.m97946E().m97969F().getPuid()}, null, null, null)) == null) {
            return null;
        }
        new ArrayList();
        if (!cursorQuery.moveToNext()) {
            cursorQuery.close();
            return null;
        }
        C0163c c0163cM4535m = m4535m(cursorQuery);
        cursorQuery.close();
        return c0163cM4535m;
    }

    /* renamed from: k */
    public List<C0163c> m4534k(int type) {
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        if (!sQLiteDatabaseM163640h.isOpen()) {
            return null;
        }
        Cursor cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, "search_history", null, "type = ? and puid = ?", new String[]{String.valueOf(type), AccountManager.m97946E().m97969F().getPuid()}, null, null, "searchTime desc");
        if (cursorQuery != null) {
            while (cursorQuery.moveToNext()) {
                arrayList.add(m4535m(cursorQuery));
            }
            cursorQuery.close();
        }
        return arrayList;
    }

    /* renamed from: m */
    public C0163c m4535m(Cursor cursor) {
        C0163c c0163c = new C0163c();
        c0163c.m921g(cursor.getString(cursor.getColumnIndex("keyword")));
        c0163c.m920f(cursor.getInt(cursor.getColumnIndex("count")));
        c0163c.m923i(cursor.getLong(cursor.getColumnIndex("searchTime")));
        c0163c.m924j(cursor.getInt(cursor.getColumnIndex("type")));
        c0163c.m922h(cursor.getString(cursor.getColumnIndex("puid")));
        return c0163c;
    }

    public C2994b(Context context) {
        super(context);
    }
}
