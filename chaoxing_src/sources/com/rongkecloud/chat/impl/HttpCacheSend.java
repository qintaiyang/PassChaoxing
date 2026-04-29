package com.rongkecloud.chat.impl;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import com.rongkecloud.chat.p437db.RequestDao;
import com.rongkecloud.chat.p437db.table.ChatRequests;
import com.rongkecloud.sdkbase.RKCloud;
import com.rongkecloud.sdkbase.RKCloudLog;
import com.rongkecloud.sdkbase.Request;
import com.rongkecloud.sdkbase.Result;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class HttpCacheSend {
    private static final int MAX_RETRY_COUNT = 5;
    private String TAG = getClass().getSimpleName();
    private SendThread sendThread;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public class SendThread extends Thread {

        /* renamed from: db */
        private final SQLiteDatabase f113875db;

        /* renamed from: id */
        private long f113876id;
        private final RequestDao requestDao;
        private int retryCnt;
        private AtomicBoolean running = new AtomicBoolean(false);

        private void rest(long j11) {
            synchronized (this) {
                try {
                    wait(j11);
                } catch (InterruptedException e11) {
                    e11.printStackTrace();
                }
            }
        }

        @Override // java.lang.Thread
        public synchronized void start() {
            this.running.set(true);
            super.start();
        }

        public SendThread(SQLiteDatabase sQLiteDatabase) {
            this.f113875db = sQLiteDatabase;
            this.requestDao = new RequestDao(sQLiteDatabase);
        }

        public void addRequest(Request request) {
            long jInsertRequest = this.requestDao.insertRequest(request);
            RKCloudLog.m121565d(HttpCacheSend.this.TAG, "insert new req id = " + jInsertRequest);
            synchronized (this) {
                notify();
            }
        }

        @Override // java.lang.Thread
        public void interrupt() {
            this.running.set(false);
            super.interrupt();
        }

        public Request next() {
            SQLiteDatabase sQLiteDatabase = this.f113875db;
            Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(ChatRequests.TABLE_NAME, null, null, null, null, null, "create_time ASC, _id ASC", "1") : NBSSQLiteInstrumentation.query(sQLiteDatabase, ChatRequests.TABLE_NAME, null, null, null, null, null, "create_time ASC, _id ASC", "1");
            try {
                if (cursorQuery == null) {
                    return null;
                }
                try {
                    if (cursorQuery.moveToFirst()) {
                        this.f113876id = cursorQuery.getLong(cursorQuery.getColumnIndex("_id"));
                        this.retryCnt = cursorQuery.getInt(cursorQuery.getColumnIndex(ChatRequests.REQUEST_COUNT));
                        Request request = new Request(cursorQuery.getInt(cursorQuery.getColumnIndex("type")), RKCloud.getAPIHost(), cursorQuery.getString(cursorQuery.getColumnIndex("url")));
                        request.method = Request.Method.valueOf(cursorQuery.getString(cursorQuery.getColumnIndex("method")));
                        request.params = new HashMap<>();
                        request.requestType = Request.RequestType.valueOf(cursorQuery.getString(cursorQuery.getColumnIndex(ChatRequests.REQUEST_TYPE)));
                        request.requesterId = cursorQuery.getString(cursorQuery.getColumnIndex(ChatRequests.REQUEST_ID));
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex(ChatRequests.PARAMETER));
                        if (!TextUtils.isEmpty(string)) {
                            JSONArray jSONArray = new JSONArray(string);
                            int length = jSONArray.length();
                            for (int i11 = 0; i11 < length; i11++) {
                                JSONObject jSONObject = jSONArray.getJSONObject(i11);
                                request.params.put(jSONObject.getString("key"), jSONObject.getString("value"));
                            }
                        }
                        return request;
                    }
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
                return null;
            } finally {
                cursorQuery.close();
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            while (this.running.get()) {
                Request next = next();
                if (next != null) {
                    RKCloudLog.m121565d(HttpCacheSend.this.TAG, "retry cnt = " + this.retryCnt + ", maxRetryCnt = 5");
                    if (this.retryCnt > 5) {
                        int iDelRequest = this.requestDao.delRequest(this.f113876id);
                        RKCloudLog.m121570w(HttpCacheSend.this.TAG, "retry cnt timeout ,so delete  req delId = " + iDelRequest);
                    } else {
                        Result resultDirectChatRequest = RKCloud.directChatRequest(next);
                        if (resultDirectChatRequest != null && resultDirectChatRequest.getResultCode() == 0) {
                            int iDelRequest2 = this.requestDao.delRequest(this.f113876id);
                            RKCloudLog.m121565d(HttpCacheSend.this.TAG, "delete a req delId = " + iDelRequest2);
                        } else if (resultDirectChatRequest != null && resultDirectChatRequest.getResultCode() == 9997) {
                            RKCloudLog.m121565d(HttpCacheSend.this.TAG, "server was busy, so wait 100 ms.");
                            rest(100L);
                        } else if (resultDirectChatRequest == null || resultDirectChatRequest.getResultCode() == 1 || resultDirectChatRequest.getResultCode() == 2) {
                            RKCloudLog.m121570w(HttpCacheSend.this.TAG, "request errorCode = " + resultDirectChatRequest.getResultCode());
                            rest(5000L);
                        } else {
                            int iIncreatedRequestId = this.requestDao.increatedRequestId(this.f113876id);
                            RKCloudLog.m121570w(HttpCacheSend.this.TAG, "not network error code so add retry count,, request errorCode = " + resultDirectChatRequest.getResultCode() + ", increateId = " + iIncreatedRequestId);
                            rest(5000L);
                        }
                    }
                } else {
                    rest(30000L);
                }
            }
        }
    }

    public synchronized void sendRequest(Request request) {
        try {
            SendThread sendThread = this.sendThread;
            if (sendThread != null) {
                sendThread.addRequest(request);
            } else {
                RKCloudLog.m121570w(this.TAG, "sendRequest but sendThread was null.");
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void start(SQLiteDatabase sQLiteDatabase) {
        try {
            SendThread sendThread = this.sendThread;
            if (sendThread != null) {
                sendThread.interrupt();
            }
            SendThread sendThread2 = new SendThread(sQLiteDatabase);
            this.sendThread = sendThread2;
            sendThread2.setName("HttpCacheSend");
            this.sendThread.start();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void stop() {
        SendThread sendThread = this.sendThread;
        if (sendThread != null) {
            sendThread.interrupt();
            this.sendThread = null;
        }
    }
}
