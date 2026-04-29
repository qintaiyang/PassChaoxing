package com.chaoxing.mobile.group.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.activity.C0264s;
import com.chaoxing.mobile.group.TopicReplyOrder;
import com.chaoxing.mobile.group.dao.C14156r;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.group.dao.d0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14142d0 {

    /* renamed from: a */
    public C14135a f48562a;

    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TopicReplyOrder m54385a(int id2, int type) {
        SQLiteDatabase readableDatabase = this.f48562a.getReadableDatabase();
        String[] strArr = C14156r.a.f48604e;
        String[] strArr2 = {id2 + "", type + ""};
        Cursor cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query(C14156r.a.f48600a, strArr, "id = ? AND type = ? ", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, C14156r.a.f48600a, strArr, "id = ? AND type = ? ", strArr2, null, null, null);
        if (cursorQuery != null) {
            try {
                try {
                    if (cursorQuery.moveToNext()) {
                        TopicReplyOrder topicReplyOrder = new TopicReplyOrder();
                        topicReplyOrder.set_id(cursorQuery.getInt(cursorQuery.getColumnIndex("_id")));
                        topicReplyOrder.setId(cursorQuery.getInt(cursorQuery.getColumnIndex("id")));
                        topicReplyOrder.setType(cursorQuery.getInt(cursorQuery.getColumnIndex("type")));
                        topicReplyOrder.setOrders(cursorQuery.getInt(cursorQuery.getColumnIndex(C14156r.a.f48603d)));
                        cursorQuery.close();
                        return topicReplyOrder;
                    }
                    if (cursorQuery == null) {
                        return null;
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            } catch (Throwable th2) {
                cursorQuery.close();
                throw th2;
            }
        } else if (cursorQuery == null) {
        }
        cursorQuery.close();
        return null;
    }

    /* renamed from: b */
    public long m54386b(TopicReplyOrder topicReplyOrder) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Long.valueOf(topicReplyOrder.getId()));
        contentValues.put("type", Integer.valueOf(topicReplyOrder.getType()));
        contentValues.put(C14156r.a.f48603d, Integer.valueOf(topicReplyOrder.getOrders()));
        SQLiteDatabase writableDatabase = this.f48562a.getWritableDatabase();
        try {
            return !C0264s.m968a(writableDatabase) ? writableDatabase.insert(C14156r.a.f48600a, "id", contentValues) : NBSSQLiteInstrumentation.insert(writableDatabase, C14156r.a.f48600a, "id", contentValues);
        } catch (Exception e11) {
            e11.printStackTrace();
            return -1L;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: c */
    public long m54387c(TopicReplyOrder topicReplyOrder) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_id", Integer.valueOf(topicReplyOrder.get_id()));
        contentValues.put("id", Long.valueOf(topicReplyOrder.getId()));
        contentValues.put("type", Integer.valueOf(topicReplyOrder.getType()));
        contentValues.put(C14156r.a.f48603d, Integer.valueOf(topicReplyOrder.getOrders()));
        SQLiteDatabase writableDatabase = this.f48562a.getWritableDatabase();
        try {
            String[] strArr = {topicReplyOrder.getId() + "", topicReplyOrder.getType() + ""};
            return !C0264s.m968a(writableDatabase) ? writableDatabase.update(C14156r.a.f48600a, contentValues, "id = ? AND type = ? ", strArr) : NBSSQLiteInstrumentation.update(writableDatabase, C14156r.a.f48600a, contentValues, "id = ? AND type = ? ", strArr);
        } catch (Exception e11) {
            e11.printStackTrace();
            return -1L;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public C14142d0(Context context) {
        this.f48562a = new C14135a(context);
    }
}
