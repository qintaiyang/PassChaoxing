package com.rongkecloud.chat.p437db;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import com.rongkecloud.chat.p437db.table.ChatRequests;
import com.rongkecloud.sdkbase.Request;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RequestDao implements ChatRequests {
    private String TAG = getClass().getSimpleName();

    /* renamed from: db */
    private SQLiteDatabase f113873db;

    public int delRequest(long j11) {
        SQLiteDatabase sQLiteDatabase = this.f113873db;
        String[] strArr = {String.valueOf(j11)};
        return !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.delete(ChatRequests.TABLE_NAME, "_id=?", strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabase, ChatRequests.TABLE_NAME, "_id=?", strArr);
    }

    public int increatedRequestId(long j11) {
        SQLiteDatabase sQLiteDatabase = this.f113873db;
        String[] strArr = {ChatRequests.REQUEST_COUNT};
        String[] strArr2 = {String.valueOf(j11)};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(ChatRequests.TABLE_NAME, strArr, "_id=?", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, ChatRequests.TABLE_NAME, strArr, "_id=?", strArr2, null, null, null);
        if (cursorQuery == null) {
            return 0;
        }
        try {
            if (!cursorQuery.moveToFirst()) {
                cursorQuery.close();
                return 0;
            }
            int i11 = cursorQuery.getInt(cursorQuery.getColumnIndex(ChatRequests.REQUEST_COUNT));
            ContentValues contentValues = new ContentValues();
            contentValues.put(ChatRequests.REQUEST_COUNT, Integer.valueOf(i11 + 1));
            SQLiteDatabase sQLiteDatabase2 = this.f113873db;
            String[] strArr3 = {String.valueOf(j11)};
            int iUpdate = !C0264s.m968a(sQLiteDatabase2) ? sQLiteDatabase2.update(ChatRequests.TABLE_NAME, contentValues, "_id=?", strArr3) : NBSSQLiteInstrumentation.update(sQLiteDatabase2, ChatRequests.TABLE_NAME, contentValues, "_id=?", strArr3);
            cursorQuery.close();
            return iUpdate;
        } catch (Throwable th2) {
            cursorQuery.close();
            throw th2;
        }
    }

    public long insertRequest(Request request) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("url", request.url);
        contentValues.put("method", request.method.name());
        contentValues.put("create_time", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("type", Integer.valueOf(request.type));
        contentValues.put(ChatRequests.REQUEST_TYPE, request.requestType.name());
        String str = request.requesterId;
        if (str == null) {
            str = "";
        }
        contentValues.put(ChatRequests.REQUEST_ID, str);
        HashMap<String, String> map = request.params;
        if (map != null && map.size() > 0) {
            JSONArray jSONArray = new JSONArray();
            for (Map.Entry<String, String> entry : request.params.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("key", key);
                    jSONObject.put("value", value);
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
                jSONArray.put(jSONObject);
            }
            contentValues.put(ChatRequests.PARAMETER, jSONArray.toString());
        }
        SQLiteDatabase sQLiteDatabase = this.f113873db;
        return !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.insert(ChatRequests.TABLE_NAME, null, contentValues) : NBSSQLiteInstrumentation.insert(sQLiteDatabase, ChatRequests.TABLE_NAME, null, contentValues);
    }

    public RequestDao(SQLiteDatabase sQLiteDatabase) {
        this.f113873db = sQLiteDatabase;
    }
}
