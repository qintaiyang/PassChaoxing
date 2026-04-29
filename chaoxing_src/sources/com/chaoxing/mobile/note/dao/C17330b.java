package com.chaoxing.mobile.note.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.activity.C0264s;
import com.chaoxing.mobile.group.ForwardHistory;
import com.chaoxing.mobile.group.dao.C14137b;
import com.chaoxing.mobile.group.dao.C14141d;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.note.dao.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17330b {

    /* renamed from: a */
    public C14137b f61858a;

    /* renamed from: f */
    public List<ForwardHistory> m67128f(String userId, int[] targetTypes, int limit) {
        Cursor cursorQuery;
        if (targetTypes.length == 1) {
            return m67127e(userId, targetTypes[0], limit);
        }
        ArrayList arrayList = new ArrayList();
        try {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(userId);
            StringBuilder sb2 = new StringBuilder("(");
            for (int i11 = 0; i11 < targetTypes.length; i11++) {
                sb2.append("target_type = ? ");
                if (i11 < targetTypes.length - 1) {
                    sb2.append(" or ");
                }
                arrayList2.add(targetTypes[i11] + "");
            }
            sb2.append(")");
            SQLiteDatabase readableDatabase = this.f61858a.getReadableDatabase();
            if (limit > 0) {
                StringBuilder sb3 = new StringBuilder("SELECT * FROM tb_note_topic_history WHERE user_id = ?  AND ");
                sb3.append((CharSequence) sb2);
                sb3.append(" ORDER BY update_time DESC LIMIT " + limit);
                String string = sb3.toString();
                String[] strArr = (String[]) arrayList2.toArray(new String[0]);
                cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.rawQuery(string, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, string, strArr);
            } else {
                String[] strArr2 = C14141d.a.f48561j;
                String str = "user_id = ? AND " + sb2.toString();
                String[] strArr3 = (String[]) arrayList2.toArray(new String[0]);
                cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("tb_note_topic_history", strArr2, str, strArr3, null, null, "update_time DESC") : NBSSQLiteInstrumentation.query(readableDatabase, "tb_note_topic_history", strArr2, str, strArr3, null, null, "update_time DESC");
            }
            while (cursorQuery.moveToNext()) {
                arrayList.add(m67131i(cursorQuery));
            }
            cursorQuery.close();
            return arrayList;
        } catch (Exception e11) {
            e11.printStackTrace();
            return arrayList;
        }
    }

    /* renamed from: g */
    public ForwardHistory m67129g(String userId, String id2, int targetType) {
        try {
            SQLiteDatabase readableDatabase = this.f61858a.getReadableDatabase();
            String[] strArr = C14141d.a.f48561j;
            String[] strArr2 = {userId, id2, targetType + ""};
            Cursor cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("tb_note_topic_history", strArr, "user_id = ? AND id = ? AND target_type = ? ", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, "tb_note_topic_history", strArr, "user_id = ? AND id = ? AND target_type = ? ", strArr2, null, null, null);
            forwardHistoryM67131i = cursorQuery.moveToNext() ? m67131i(cursorQuery) : null;
            cursorQuery.close();
            return forwardHistoryM67131i;
        } catch (Exception e11) {
            e11.printStackTrace();
            return forwardHistoryM67131i;
        }
    }

    /* renamed from: a */
    public void m67123a(String userId, int maxCount) throws SQLException {
        SQLiteDatabase writableDatabase = this.f61858a.getWritableDatabase();
        String[] strArr = {userId, "0"};
        Cursor cursorRawQuery = !C0264s.m968a(writableDatabase) ? writableDatabase.rawQuery("SELECT * FROM tb_note_topic_history WHERE user_id = ? AND top_sign = ?  ORDER BY update_time DESC", strArr) : NBSSQLiteInstrumentation.rawQuery(writableDatabase, "SELECT * FROM tb_note_topic_history WHERE user_id = ? AND top_sign = ?  ORDER BY update_time DESC", strArr);
        if (cursorRawQuery.getCount() <= maxCount) {
            cursorRawQuery.close();
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; cursorRawQuery.moveToNext() && i11 < maxCount; i11++) {
            arrayList.add(m67131i(cursorRawQuery));
        }
        cursorRawQuery.close();
        String[] strArr2 = {userId, "0"};
        if (C0264s.m968a(writableDatabase)) {
            NBSSQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM tb_note_topic_history WHERE user_id = ? AND top_sign = ? ", strArr2);
        } else {
            writableDatabase.execSQL("DELETE FROM tb_note_topic_history WHERE user_id = ? AND top_sign = ? ", strArr2);
        }
        writableDatabase.beginTransaction();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            NBSSQLiteInstrumentation.insert(writableDatabase, "tb_note_topic_history", null, m67135m((ForwardHistory) it.next()));
        }
        writableDatabase.setTransactionSuccessful();
        writableDatabase.endTransaction();
    }

    /* renamed from: b */
    public int m67124b(String userId, String id2, int targetType) {
        try {
            SQLiteDatabase writableDatabase = this.f61858a.getWritableDatabase();
            String[] strArr = {userId, id2, targetType + ""};
            return !C0264s.m968a(writableDatabase) ? writableDatabase.delete("tb_note_topic_history", "user_id = ? AND id = ? AND target_type = ? ", strArr) : NBSSQLiteInstrumentation.delete(writableDatabase, "tb_note_topic_history", "user_id = ? AND id = ? AND target_type = ? ", strArr);
        } catch (Exception e11) {
            e11.printStackTrace();
            return -1;
        }
    }

    /* renamed from: d */
    public List<ForwardHistory> m67126d(String userId, int limit) {
        Cursor cursorQuery;
        ArrayList arrayList = new ArrayList();
        try {
            SQLiteDatabase readableDatabase = this.f61858a.getReadableDatabase();
            if (limit > 0) {
                String str = "SELECT * FROM tb_note_topic_history WHERE user_id = ? ORDER BY update_time DESC LIMIT " + limit;
                String[] strArr = {userId};
                cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.rawQuery(str, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, str, strArr);
            } else {
                String[] strArr2 = C14141d.a.f48561j;
                String[] strArr3 = {userId};
                cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("tb_note_topic_history", strArr2, "user_id = ? ", strArr3, null, null, "update_time DESC") : NBSSQLiteInstrumentation.query(readableDatabase, "tb_note_topic_history", strArr2, "user_id = ? ", strArr3, null, null, "update_time DESC");
            }
            while (cursorQuery.moveToNext()) {
                arrayList.add(m67131i(cursorQuery));
            }
            cursorQuery.close();
            return arrayList;
        } catch (Exception e11) {
            e11.printStackTrace();
            return arrayList;
        }
    }

    /* renamed from: e */
    public List<ForwardHistory> m67127e(String userId, int targetType, int limit) {
        Cursor cursorQuery;
        ArrayList arrayList = new ArrayList();
        try {
            SQLiteDatabase readableDatabase = this.f61858a.getReadableDatabase();
            if (limit > 0) {
                String str = "SELECT * FROM tb_note_topic_history WHERE user_id = ?  AND target_type = ?  ORDER BY update_time DESC LIMIT " + limit;
                String[] strArr = {userId, targetType + ""};
                cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.rawQuery(str, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, str, strArr);
            } else {
                String[] strArr2 = C14141d.a.f48561j;
                String[] strArr3 = {userId, targetType + ""};
                cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("tb_note_topic_history", strArr2, "user_id = ? AND target_type = ? ", strArr3, null, null, "update_time DESC") : NBSSQLiteInstrumentation.query(readableDatabase, "tb_note_topic_history", strArr2, "user_id = ? AND target_type = ? ", strArr3, null, null, "update_time DESC");
            }
            while (cursorQuery.moveToNext()) {
                arrayList.add(m67131i(cursorQuery));
            }
            cursorQuery.close();
            return arrayList;
        } catch (Exception e11) {
            e11.printStackTrace();
            return arrayList;
        }
    }

    /* renamed from: h */
    public List<ForwardHistory> m67130h(String userId, int topSign, int limit) {
        String str;
        ArrayList arrayList = new ArrayList();
        try {
            SQLiteDatabase readableDatabase = this.f61858a.getReadableDatabase();
            if (topSign == 0) {
                str = "SELECT * FROM tb_note_topic_history WHERE user_id = ? AND top_sign = ?  ORDER BY order_number ASC LIMIT " + limit;
            } else {
                str = "SELECT * FROM tb_note_topic_history WHERE user_id = ? AND top_sign = ?  ORDER BY order_number ASC";
            }
            String[] strArr = {userId, topSign + ""};
            Cursor cursorRawQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.rawQuery(str, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, str, strArr);
            while (cursorRawQuery.moveToNext()) {
                arrayList.add(m67131i(cursorRawQuery));
            }
            cursorRawQuery.close();
            return arrayList;
        } catch (Exception e11) {
            e11.printStackTrace();
            return arrayList;
        }
    }

    /* renamed from: i */
    public final ForwardHistory m67131i(Cursor cursor) {
        ForwardHistory forwardHistory = new ForwardHistory();
        forwardHistory.setUserId(cursor.getString(cursor.getColumnIndex("user_id")));
        forwardHistory.setId(cursor.getString(cursor.getColumnIndex("id")));
        forwardHistory.setTargetType(cursor.getInt(cursor.getColumnIndex(C14141d.a.f48555d)));
        forwardHistory.setJson(cursor.getString(cursor.getColumnIndex("json")));
        forwardHistory.setUpdateTime(cursor.getLong(cursor.getColumnIndex("update_time")));
        forwardHistory.setTopSign(cursor.getInt(cursor.getColumnIndex("top_sign")));
        forwardHistory.setOrderNumber(cursor.getInt(cursor.getColumnIndex("order_number")));
        return forwardHistory;
    }

    /* renamed from: j */
    public int m67132j(String userId) {
        SQLiteDatabase readableDatabase = this.f61858a.getReadableDatabase();
        String[] strArr = {userId, "1"};
        Cursor cursorRawQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.rawQuery("SELECT * FROM tb_note_topic_history WHERE user_id = ? AND top_sign = ?  ORDER BY order_number DESC", strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, "SELECT * FROM tb_note_topic_history WHERE user_id = ? AND top_sign = ?  ORDER BY order_number DESC", strArr);
        ForwardHistory forwardHistoryM67131i = cursorRawQuery.moveToNext() ? m67131i(cursorRawQuery) : null;
        cursorRawQuery.close();
        if (forwardHistoryM67131i == null) {
            return 0;
        }
        return forwardHistoryM67131i.getOrderNumber() + 1;
    }

    /* renamed from: k */
    public int m67133k(String userId) {
        SQLiteDatabase readableDatabase = this.f61858a.getReadableDatabase();
        String[] strArr = {userId, "0"};
        Cursor cursorRawQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.rawQuery("SELECT * FROM tb_note_topic_history WHERE user_id = ? AND top_sign = ?  ORDER BY order_number ASC", strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, "SELECT * FROM tb_note_topic_history WHERE user_id = ? AND top_sign = ?  ORDER BY order_number ASC", strArr);
        ForwardHistory forwardHistoryM67131i = cursorRawQuery.moveToNext() ? m67131i(cursorRawQuery) : null;
        cursorRawQuery.close();
        if (forwardHistoryM67131i == null) {
            return 0;
        }
        return forwardHistoryM67131i.getOrderNumber() - 1;
    }

    /* renamed from: m */
    public final ContentValues m67135m(ForwardHistory history) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("user_id", history.getUserId());
        contentValues.put("id", history.getId());
        contentValues.put(C14141d.a.f48555d, Integer.valueOf(history.getTargetType()));
        contentValues.put("json", history.getJson());
        contentValues.put("update_time", Long.valueOf(history.getUpdateTime()));
        contentValues.put("top_sign", Integer.valueOf(history.getTopSign()));
        contentValues.put("order_number", Integer.valueOf(history.getOrderNumber()));
        return contentValues;
    }

    public C17330b(Context context) {
        this.f61858a = new C14137b(context);
    }

    /* renamed from: c */
    public List<ForwardHistory> m67125c(String userId) {
        return m67125c(userId);
    }

    /* renamed from: l */
    public long m67134l(ForwardHistory history) {
        try {
            ContentValues contentValuesM67135m = m67135m(history);
            SQLiteDatabase writableDatabase = this.f61858a.getWritableDatabase();
            if (!C0264s.m968a(writableDatabase)) {
                return writableDatabase.insert("tb_note_topic_history", "user_id", contentValuesM67135m);
            }
            return NBSSQLiteInstrumentation.insert(writableDatabase, "tb_note_topic_history", "user_id", contentValuesM67135m);
        } catch (Exception e11) {
            e11.printStackTrace();
            return -1L;
        }
    }

    /* renamed from: n */
    public long m67136n(ForwardHistory history) {
        int iUpdate;
        try {
            ContentValues contentValuesM67135m = m67135m(history);
            SQLiteDatabase writableDatabase = this.f61858a.getWritableDatabase();
            String[] strArr = {history.getUserId(), history.getId(), history.getTargetType() + ""};
            if (!C0264s.m968a(writableDatabase)) {
                iUpdate = writableDatabase.update("tb_note_topic_history", contentValuesM67135m, "user_id = ? AND id = ? AND target_type = ? ", strArr);
            } else {
                iUpdate = NBSSQLiteInstrumentation.update(writableDatabase, "tb_note_topic_history", contentValuesM67135m, "user_id = ? AND id = ? AND target_type = ? ", strArr);
            }
            return iUpdate;
        } catch (Exception e11) {
            e11.printStackTrace();
            return -1L;
        }
    }
}
