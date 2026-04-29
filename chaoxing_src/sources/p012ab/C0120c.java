package p012ab;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.chaoxing.download.entity.DownloadFileInfo;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import p012ab.C0119b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: ab.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0120c {

    /* renamed from: b */
    public static C0120c f366b;

    /* renamed from: a */
    public C0118a f367a;

    /* renamed from: a */
    public synchronized boolean m599a(String id2) {
        SQLiteDatabase sQLiteDatabaseM592i = this.f367a.m592i();
        if (sQLiteDatabaseM592i.isOpen()) {
            return NBSSQLiteInstrumentation.delete(sQLiteDatabaseM592i, C0119b.c.f359a, "id = ?", new String[]{id2}) > 0;
        }
        return false;
    }

    /* renamed from: b */
    public synchronized boolean m600b() {
        SQLiteDatabase sQLiteDatabaseM592i = this.f367a.m592i();
        if (sQLiteDatabaseM592i.isOpen()) {
            return NBSSQLiteInstrumentation.delete(sQLiteDatabaseM592i, C0119b.c.f359a, null, null) > 0;
        }
        return false;
    }

    /* renamed from: c */
    public synchronized boolean m601c(String id2) {
        SQLiteDatabase sQLiteDatabaseM592i = this.f367a.m592i();
        if (!sQLiteDatabaseM592i.isOpen()) {
            return false;
        }
        Cursor cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM592i, C0119b.c.f359a, null, "id = ? ", new String[]{id2}, null, null, null);
        if (cursorQuery == null) {
            return false;
        }
        int count = cursorQuery.getCount();
        cursorQuery.close();
        return count > 0;
    }

    /* renamed from: d */
    public synchronized DownloadFileInfo m602d(String id2) {
        try {
            SQLiteDatabase sQLiteDatabaseM591h = this.f367a.m591h();
            if (!sQLiteDatabaseM591h.isOpen()) {
                return null;
            }
            Cursor cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM591h, C0119b.c.f359a, null, "id = ?", new String[]{id2}, null, null, null);
            if (cursorQuery == null) {
                return null;
            }
            DownloadFileInfo downloadFileInfoM603e = cursorQuery.moveToNext() ? m603e(cursorQuery) : null;
            cursorQuery.close();
            return downloadFileInfoM603e;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: h */
    public synchronized boolean m605h(DownloadFileInfo downloadFile) {
        SQLiteDatabase sQLiteDatabaseM592i = this.f367a.m592i();
        if (sQLiteDatabaseM592i.isOpen()) {
            return NBSSQLiteInstrumentation.insert(sQLiteDatabaseM592i, C0119b.c.f359a, null, m604g(downloadFile)) > 0;
        }
        return false;
    }

    /* renamed from: j */
    public synchronized boolean m607j(DownloadFileInfo downloadFile) {
        SQLiteDatabase sQLiteDatabaseM592i = this.f367a.m592i();
        if (sQLiteDatabaseM592i.isOpen()) {
            return NBSSQLiteInstrumentation.update(sQLiteDatabaseM592i, C0119b.c.f359a, m604g(downloadFile), "id = ?", new String[]{downloadFile.getId()}) > 0;
        }
        return false;
    }

    /* renamed from: k */
    public synchronized boolean m608k(String id2, long existLen, long totalLen) {
        SQLiteDatabase sQLiteDatabaseM592i = this.f367a.m592i();
        if (!sQLiteDatabaseM592i.isOpen()) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(C0119b.c.f362d, Long.valueOf(existLen));
        contentValues.put(C0119b.c.f363e, Long.valueOf(totalLen));
        return NBSSQLiteInstrumentation.update(sQLiteDatabaseM592i, C0119b.c.f359a, contentValues, "id = ?", new String[]{id2}) > 0;
    }

    /* renamed from: f */
    public static synchronized C0120c m598f(Context context) {
        try {
            if (f366b == null) {
                f366b = new C0120c(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f366b;
    }

    /* renamed from: e */
    public DownloadFileInfo m603e(Cursor cursor) {
        DownloadFileInfo downloadFileInfo = new DownloadFileInfo();
        downloadFileInfo.setId(cursor.getString(cursor.getColumnIndex("id")));
        downloadFileInfo.setUrl(cursor.getString(cursor.getColumnIndex("url")));
        downloadFileInfo.setExistLen(cursor.getLong(cursor.getColumnIndex(C0119b.c.f362d)));
        downloadFileInfo.setTotalLen(cursor.getLong(cursor.getColumnIndex(C0119b.c.f363e)));
        return downloadFileInfo;
    }

    /* renamed from: g */
    public ContentValues m604g(DownloadFileInfo downloadFile) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", downloadFile.getId());
        contentValues.put("url", downloadFile.getUrl());
        if (downloadFile.getExistLen() > 0) {
            contentValues.put(C0119b.c.f362d, Long.valueOf(downloadFile.getExistLen()));
        }
        if (downloadFile.getTotalLen() > 0) {
            contentValues.put(C0119b.c.f363e, Long.valueOf(downloadFile.getTotalLen()));
        }
        return contentValues;
    }

    public C0120c(Context context) {
        this.f367a = C0118a.m586g(context);
    }

    /* renamed from: i */
    public boolean m606i(DownloadFileInfo downloadFile) {
        if (m601c(downloadFile.getId())) {
            return m607j(downloadFile);
        }
        return m605h(downloadFile);
    }
}
