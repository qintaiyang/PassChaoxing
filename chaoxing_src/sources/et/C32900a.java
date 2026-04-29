package et;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.chaoxing.upload.entity.UploadFileInfo;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import et.C32902c;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: et.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32900a {

    /* renamed from: b */
    public static C32900a f126774b;

    /* renamed from: a */
    public C32901b f126775a;

    /* renamed from: b */
    public synchronized boolean m133729b(String id2) {
        SQLiteDatabase sQLiteDatabaseM133746i = this.f126775a.m133746i();
        if (sQLiteDatabaseM133746i.isOpen()) {
            return NBSSQLiteInstrumentation.delete(sQLiteDatabaseM133746i, C32902c.c.f126783a, "uid = ?", new String[]{id2}) > 0;
        }
        return false;
    }

    /* renamed from: c */
    public synchronized boolean m133730c() {
        SQLiteDatabase sQLiteDatabaseM133746i = this.f126775a.m133746i();
        if (sQLiteDatabaseM133746i.isOpen()) {
            return NBSSQLiteInstrumentation.delete(sQLiteDatabaseM133746i, C32902c.c.f126783a, null, null) > 0;
        }
        return false;
    }

    /* renamed from: d */
    public synchronized boolean m133731d(String uid) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseM133745h = this.f126775a.m133745h();
        if (!sQLiteDatabaseM133745h.isOpen()) {
            return false;
        }
        try {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM133745h, C32902c.c.f126783a, null, "uid = ?", new String[]{String.valueOf(uid)}, null, null, null);
        } catch (Exception e11) {
            e11.printStackTrace();
            cursorQuery = null;
        }
        if (cursorQuery == null) {
            return false;
        }
        int count = cursorQuery.getCount();
        cursorQuery.close();
        return count > 0;
    }

    /* renamed from: e */
    public synchronized UploadFileInfo m133732e(String id2) {
        try {
            SQLiteDatabase sQLiteDatabaseM133745h = this.f126775a.m133745h();
            if (!sQLiteDatabaseM133745h.isOpen()) {
                return null;
            }
            Cursor cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM133745h, C32902c.c.f126783a, null, "uid = ?", new String[]{id2}, null, null, null);
            if (cursorQuery == null) {
                return null;
            }
            UploadFileInfo uploadFileInfoM133735i = cursorQuery.moveToNext() ? m133735i(cursorQuery) : null;
            cursorQuery.close();
            return uploadFileInfoM133735i;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: j */
    public synchronized boolean m133736j(UploadFileInfo uploadFileInfo) {
        try {
            SQLiteDatabase sQLiteDatabaseM133746i = this.f126775a.m133746i();
            boolean z11 = false;
            if (!sQLiteDatabaseM133746i.isOpen()) {
                return false;
            }
            ContentValues contentValues = new ContentValues();
            if (uploadFileInfo.getUpid() != null) {
                contentValues.put("uid", uploadFileInfo.getUpid());
            }
            if (uploadFileInfo.getTitle() != null) {
                contentValues.put("title", uploadFileInfo.getTitle());
            }
            if (uploadFileInfo.getLocalPath() != null) {
                contentValues.put(C32902c.c.f126787e, uploadFileInfo.getLocalPath());
            }
            if (uploadFileInfo.getLocalPath() != null) {
                contentValues.put("type", Integer.valueOf(uploadFileInfo.getFileType()));
            }
            try {
                if (NBSSQLiteInstrumentation.insert(sQLiteDatabaseM133746i, C32902c.c.f126783a, null, contentValues) > 0) {
                    z11 = true;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            return z11;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: h */
    public static synchronized C32900a m133727h(Context context) {
        try {
            if (f126774b == null) {
                f126774b = new C32900a(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f126774b;
    }

    /* renamed from: f */
    public List<UploadFileInfo> m133733f(int type) {
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase sQLiteDatabaseM133745h = this.f126775a.m133745h();
        if (!sQLiteDatabaseM133745h.isOpen()) {
            return null;
        }
        Cursor cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM133745h, C32902c.c.f126783a, null, "type = ?", new String[]{String.valueOf(type)}, null, null, null);
        while (cursorQuery.moveToNext()) {
            arrayList.add(m133735i(cursorQuery));
        }
        return arrayList;
    }

    /* renamed from: g */
    public List<UploadFileInfo> m133734g(String uid) {
        SQLiteDatabase sQLiteDatabaseM133745h = this.f126775a.m133745h();
        Cursor cursorQuery = null;
        if (!sQLiteDatabaseM133745h.isOpen()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM133745h, C32902c.c.f126783a, null, "uid = ?", new String[]{String.valueOf(uid)}, null, null, null);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (cursorQuery == null) {
            return arrayList;
        }
        if (cursorQuery.getCount() == 0) {
            cursorQuery.close();
            return arrayList;
        }
        while (cursorQuery.moveToNext()) {
            arrayList.add(m133735i(cursorQuery));
        }
        cursorQuery.close();
        return arrayList;
    }

    /* renamed from: i */
    public UploadFileInfo m133735i(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        UploadFileInfo uploadFileInfo = new UploadFileInfo();
        uploadFileInfo.setUpid(cursor.getString(cursor.getColumnIndex("uid")));
        uploadFileInfo.setTitle(cursor.getString(cursor.getColumnIndex("title")));
        uploadFileInfo.setLocalPath(cursor.getString(cursor.getColumnIndex(C32902c.c.f126787e)));
        uploadFileInfo.setAutor(cursor.getString(cursor.getColumnIndex(C32902c.c.f126786d)));
        uploadFileInfo.setFileType(cursor.getInt(cursor.getColumnIndex("type")));
        return uploadFileInfo;
    }

    public C32900a(Context context) {
        this.f126775a = C32901b.m133740g(context);
    }

    /* renamed from: k */
    public void m133737k(UploadFileInfo uploadFile) {
        if (!m133731d(uploadFile.getUpid())) {
            m133736j(uploadFile);
        }
    }

    /* renamed from: a */
    public void m133728a() {
    }
}
