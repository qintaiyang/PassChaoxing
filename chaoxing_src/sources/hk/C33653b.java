package hk;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.activity.C0264s;
import com.chaoxing.mobile.notify.NotifyHistory;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import hk.C33654c;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: hk.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C33653b {

    /* renamed from: a */
    public C33652a f128533a;

    /* renamed from: e */
    public NotifyHistory m136023e(String str, String str2, String str3, int i11) throws Throwable {
        Exception exc;
        NotifyHistory notifyHistory;
        Throwable th2;
        Cursor cursor = null;
        NotifyHistory notifyHistory2 = null;
        Cursor cursor2 = null;
        try {
            try {
                SQLiteDatabase readableDatabase = this.f128533a.getReadableDatabase();
                String[] strArr = C33654c.a.f128546j;
                String[] strArr2 = {str, str2, str3, i11 + ""};
                Cursor cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("tb_notify_history", strArr, "puid = ? AND id = ? AND uuid = ? AND (source_type = ? OR source_type IS NULL)", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, "tb_notify_history", strArr, "puid = ? AND id = ? AND uuid = ? AND (source_type = ? OR source_type IS NULL)", strArr2, null, null, null);
                while (cursorQuery.moveToNext()) {
                    try {
                        try {
                            notifyHistory = new NotifyHistory();
                        } catch (Exception e11) {
                            NotifyHistory notifyHistory3 = notifyHistory2;
                            cursor = cursorQuery;
                            exc = e11;
                            notifyHistory = notifyHistory3;
                        }
                        try {
                            notifyHistory.setId(cursorQuery.getString(cursorQuery.getColumnIndex("id")));
                            notifyHistory.setInsertTime(cursorQuery.getLong(cursorQuery.getColumnIndex("insert_time")));
                            notifyHistory.setPuid(cursorQuery.getString(cursorQuery.getColumnIndex("puid")));
                            notifyHistory.setReceiverJson(cursorQuery.getString(cursorQuery.getColumnIndex("receiver")));
                            notifyHistory.setSourceType(cursorQuery.getInt(cursorQuery.getColumnIndex(C33654c.a.f128542f)));
                            notifyHistory.setTop(cursorQuery.getInt(cursorQuery.getColumnIndex("top")));
                            notifyHistory.setUpdateTime(cursorQuery.getLong(cursorQuery.getColumnIndex("update_time")));
                            notifyHistory.setUuid(cursorQuery.getString(cursorQuery.getColumnIndex("uuid")));
                            notifyHistory2 = notifyHistory;
                        } catch (Exception e12) {
                            cursor = cursorQuery;
                            exc = e12;
                            exc.printStackTrace();
                            if (cursor != null) {
                                cursor.close();
                            }
                            return notifyHistory;
                        }
                    } catch (Throwable th3) {
                        cursor2 = cursorQuery;
                        th2 = th3;
                        if (cursor2 == null) {
                            throw th2;
                        }
                        cursor2.close();
                        throw th2;
                    }
                }
                cursorQuery.close();
                return notifyHistory2;
            } catch (Throwable th4) {
                th2 = th4;
            }
        } catch (Exception e13) {
            exc = e13;
            notifyHistory = null;
        }
    }

    /* renamed from: a */
    public int m136019a(String puid, int sourceType) {
        try {
            SQLiteDatabase writableDatabase = this.f128533a.getWritableDatabase();
            String[] strArr = {puid, sourceType + ""};
            return !C0264s.m968a(writableDatabase) ? writableDatabase.delete("tb_notify_history", "puid = ? AND (source_type = ? OR source_type IS NULL)", strArr) : NBSSQLiteInstrumentation.delete(writableDatabase, "tb_notify_history", "puid = ? AND (source_type = ? OR source_type IS NULL)", strArr);
        } catch (Exception e11) {
            e11.printStackTrace();
            return -1;
        }
    }

    /* renamed from: b */
    public int m136020b(String puid, String id2, String uuid, int sourceType) {
        try {
            SQLiteDatabase writableDatabase = this.f128533a.getWritableDatabase();
            String[] strArr = {puid, id2, uuid, sourceType + ""};
            return !C0264s.m968a(writableDatabase) ? writableDatabase.delete("tb_notify_history", "puid = ? AND id = ? AND uuid = ? AND (source_type = ? OR source_type IS NULL)", strArr) : NBSSQLiteInstrumentation.delete(writableDatabase, "tb_notify_history", "puid = ? AND id = ? AND uuid = ? AND (source_type = ? OR source_type IS NULL)", strArr);
        } catch (Exception e11) {
            e11.printStackTrace();
            return -1;
        }
    }

    /* renamed from: c */
    public List<NotifyHistory> m136021c(String puid, int sourceType) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase readableDatabase = this.f128533a.getReadableDatabase();
                String[] strArr = C33654c.a.f128546j;
                String[] strArr2 = {puid, sourceType + ""};
                cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("tb_notify_history", strArr, "puid = ? AND (source_type = ? OR source_type IS NULL)", strArr2, null, null, "update_time asc") : NBSSQLiteInstrumentation.query(readableDatabase, "tb_notify_history", strArr, "puid = ? AND (source_type = ? OR source_type IS NULL)", strArr2, null, null, "update_time asc");
                while (cursorQuery.moveToNext()) {
                    NotifyHistory notifyHistory = new NotifyHistory();
                    notifyHistory.setId(cursorQuery.getString(cursorQuery.getColumnIndex("id")));
                    notifyHistory.setInsertTime(cursorQuery.getLong(cursorQuery.getColumnIndex("insert_time")));
                    notifyHistory.setPuid(cursorQuery.getString(cursorQuery.getColumnIndex("puid")));
                    notifyHistory.setReceiverJson(cursorQuery.getString(cursorQuery.getColumnIndex("receiver")));
                    notifyHistory.setSourceType(cursorQuery.getInt(cursorQuery.getColumnIndex(C33654c.a.f128542f)));
                    notifyHistory.setTop(cursorQuery.getInt(cursorQuery.getColumnIndex("top")));
                    notifyHistory.setUpdateTime(cursorQuery.getLong(cursorQuery.getColumnIndex("update_time")));
                    notifyHistory.setUuid(cursorQuery.getString(cursorQuery.getColumnIndex("uuid")));
                    arrayList.add(notifyHistory);
                }
                cursorQuery.close();
                return arrayList;
            } catch (Exception e11) {
                e11.printStackTrace();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return arrayList;
            }
        } finally {
        }
    }

    /* renamed from: d */
    public List<NotifyHistory> m136022d(String puid, int sourceType) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase readableDatabase = this.f128533a.getReadableDatabase();
                String[] strArr = C33654c.a.f128546j;
                String[] strArr2 = {puid, sourceType + ""};
                cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("tb_notify_history", strArr, "puid = ? AND (source_type = ? OR source_type IS NULL)", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, "tb_notify_history", strArr, "puid = ? AND (source_type = ? OR source_type IS NULL)", strArr2, null, null, null);
                while (cursorQuery.moveToNext()) {
                    NotifyHistory notifyHistory = new NotifyHistory();
                    notifyHistory.setId(cursorQuery.getString(cursorQuery.getColumnIndex("id")));
                    notifyHistory.setInsertTime(cursorQuery.getLong(cursorQuery.getColumnIndex("insert_time")));
                    notifyHistory.setPuid(cursorQuery.getString(cursorQuery.getColumnIndex("puid")));
                    notifyHistory.setReceiverJson(cursorQuery.getString(cursorQuery.getColumnIndex("receiver")));
                    notifyHistory.setSourceType(cursorQuery.getInt(cursorQuery.getColumnIndex(C33654c.a.f128542f)));
                    notifyHistory.setTop(cursorQuery.getInt(cursorQuery.getColumnIndex("top")));
                    notifyHistory.setUpdateTime(cursorQuery.getLong(cursorQuery.getColumnIndex("update_time")));
                    notifyHistory.setUuid(cursorQuery.getString(cursorQuery.getColumnIndex("uuid")));
                    arrayList.add(notifyHistory);
                }
                cursorQuery.close();
                return arrayList;
            } catch (Exception e11) {
                e11.printStackTrace();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return arrayList;
            }
        } finally {
        }
    }

    /* renamed from: f */
    public long m136024f(NotifyHistory history) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", history.getId());
            contentValues.put("insert_time", Long.valueOf(history.getInsertTime()));
            contentValues.put("puid", history.getPuid());
            contentValues.put("receiver", history.getReceiverJson());
            contentValues.put(C33654c.a.f128542f, Integer.valueOf(history.getSourceType()));
            contentValues.put("top", Integer.valueOf(history.getTop()));
            contentValues.put("update_time", Long.valueOf(history.getUpdateTime()));
            contentValues.put("uuid", history.getUuid());
            SQLiteDatabase writableDatabase = this.f128533a.getWritableDatabase();
            return !C0264s.m968a(writableDatabase) ? writableDatabase.insert("tb_notify_history", "puid", contentValues) : NBSSQLiteInstrumentation.insert(writableDatabase, "tb_notify_history", "puid", contentValues);
        } catch (Exception e11) {
            e11.printStackTrace();
            return -1L;
        }
    }

    /* renamed from: g */
    public void m136025g(NotifyHistory history) {
        if (history != null) {
            if (m136026h(history).booleanValue()) {
                m136027i(history);
            } else {
                m136024f(history);
            }
        }
    }

    /* renamed from: i */
    public long m136027i(NotifyHistory history) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", history.getId());
            contentValues.put("insert_time", Long.valueOf(history.getInsertTime()));
            contentValues.put("puid", history.getPuid());
            contentValues.put("receiver", history.getReceiverJson());
            contentValues.put(C33654c.a.f128542f, Integer.valueOf(history.getSourceType()));
            contentValues.put("top", Integer.valueOf(history.getTop()));
            contentValues.put("update_time", Long.valueOf(history.getUpdateTime()));
            contentValues.put("uuid", history.getUuid());
            SQLiteDatabase writableDatabase = this.f128533a.getWritableDatabase();
            String[] strArr = {history.getPuid(), history.getUuid()};
            return !C0264s.m968a(writableDatabase) ? writableDatabase.update("tb_notify_history", contentValues, "puid = ? AND uuid = ? ", strArr) : NBSSQLiteInstrumentation.update(writableDatabase, "tb_notify_history", contentValues, "puid = ? AND uuid = ? ", strArr);
        } catch (Exception e11) {
            e11.printStackTrace();
            return -1L;
        }
    }

    public C33653b(Context context) {
        this.f128533a = new C33652a(context);
    }

    /* renamed from: h */
    public Boolean m136026h(NotifyHistory history) {
        if (m136023e(history.getPuid(), history.getId(), history.getUuid(), history.getSourceType()) != null) {
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }
}
