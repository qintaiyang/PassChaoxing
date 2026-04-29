package com.rongkecloud.sdkbase.impl;

import android.content.Context;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentationHttpClient;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.rongkecloud.android.http.CommonHttpParams;
import com.rongkecloud.sdkbase.RKCloud;
import com.rongkecloud.sdkbase.RKCloudLog;
import com.rongkecloud.sdkbase.Request;
import com.rongkecloud.sdkbase.Result;
import com.rongkecloud.sdkbase.http.HttpUtil;
import com.rongkecloud.sdkbase.http.RKCloudHttpKit;
import com.rongkecloud.sdkbase.util.BaseConfig;
import com.rongkecloud.sdkbase.util.WakeLockPhone;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.http.HttpHost;
import org.apache.http.HttpResponse;
import org.apache.http.ParseException;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;
import org.apache.http.util.EntityUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class GetMessage {
    private static final int CORE_POOL_SIZE = 1;
    private static final int MAX_GETMESSAGE_POW = 8;
    private static final int MAX_RETRYCOUNT = 3;
    private static GetMessage mRKCLoudGetMessage;
    private Context mContext;
    private DispatchMessageThread mDispatchMessageThread;
    private WakeLockPhone wakeLock;
    private String TAG = GetMessage.class.getSimpleName();
    private final LinkedBlockingQueue<HashMap<Integer, ArrayList<String>>> messageQueue = new LinkedBlockingQueue<>();
    private int getMessagePow = 8;
    private int getMessageSucessCount = 0;
    private int retryCount = 0;
    private boolean isRunning = false;
    private AtomicInteger getMessageCount = new AtomicInteger(0);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class DispatchMessageThread extends Thread {
        public DispatchMessageThread() {
            super("DispatchMessageThread");
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            while (!isInterrupted()) {
                try {
                    HashMap map = (HashMap) GetMessage.this.messageQueue.poll(5000L, TimeUnit.SECONDS);
                    if (map != null) {
                        RKCloudLog.m121565d(GetMessage.this.TAG, "have new message to dispatch");
                        for (Map.Entry entry : map.entrySet()) {
                            Integer num = (Integer) entry.getKey();
                            num.intValue();
                            ArrayList<String> arrayList = (ArrayList) entry.getValue();
                            HashMap<Integer, RKCloud.MessageCallBack> messageCallBacks = RKCloudImpl.getMessageCallBacks();
                            if (messageCallBacks.get(num) != null) {
                                messageCallBacks.get(num).onMessageReceive(arrayList);
                            }
                        }
                    }
                } catch (InterruptedException e11) {
                    RKCloudLog.m121567e(GetMessage.this.TAG, e11.toString(), e11);
                    return;
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public class DoRquestThread implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private Request request;

        public DoRquestThread(Request request) {
            this.request = request;
        }

        @Override // java.lang.Runnable
        public void run() {
            RKCloudHttpKit rKCloudHttpKit;
            NBSRunnableInstrumentation.preRunMethod(this);
            Request request = this.request;
            if (request == null) {
                RKCloudLog.m121570w(GetMessage.this.TAG, "getMessage request is null.");
                GetMessage.this.setRunning(false);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            if (request.host == null) {
                RKCloudLog.m121570w(GetMessage.this.TAG, "getMessage request.host is null.");
                GetMessage.this.setRunning(false);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            RKCloudLog.m121565d("DoRquestThread", String.format("start new DoRquestThread url=%s", this.request.host.getHostName() + this.request.url));
            GetMessage.this.wakeLock.wake();
            try {
                GetMessage.this.getMessageCount.set(0);
                GetMessage.this.processRequest(this.request);
                GetMessage.this.setRunning(false);
                if (GetMessage.this.getMessageCount.get() > 0 && (rKCloudHttpKit = RKCloudImpl.rkCloudHttpKit) != null) {
                    rKCloudHttpKit.getMessage();
                }
            } finally {
                GetMessage.this.wakeLock.release();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    private synchronized boolean isRunning() {
        return this.isRunning;
    }

    private synchronized long parseMessage(List<JSONObject> list) {
        long j11;
        try {
            long j12 = RKCloudImpl.config.getLong(BaseConfig.KEY_MAX_MESSAGE_ID, 0L);
            HashMap<Integer, ArrayList<String>> map = new HashMap<>();
            j11 = 0;
            for (JSONObject jSONObject : list) {
                try {
                    long j13 = Long.parseLong(jSONObject.getString("sl"));
                    if (j13 > j11) {
                        j11 = j13;
                    }
                    int i11 = Integer.parseInt(jSONObject.getString("ptype"));
                    ArrayList<String> arrayList = map.get(Integer.valueOf(i11));
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                        map.put(Integer.valueOf(i11), arrayList);
                    }
                    arrayList.add(jSONObject.toString());
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }
            if (map.size() > 0) {
                RKCloudLog.m121565d(this.TAG, "have new message to add queue");
                this.messageQueue.add(map);
            }
            if (0 != j11) {
                if (j12 < j11) {
                    RKCloudLog.m121565d(this.TAG, "mMsgMaxSerialNum < maxSerial:maxSerial=" + j11);
                    RKCloudImpl.config.put(BaseConfig.KEY_MAX_MESSAGE_ID, j11);
                }
                RKCloudImpl.rkCloudHttpKit.ackMessage(j11);
                RKCloudLog.m121565d(this.TAG, "ackMessage serial=" + j11);
            } else {
                RKCloudLog.m121565d(this.TAG, "ackMessage serial= 0 ");
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return j11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void setRunning(boolean z11) {
        this.isRunning = z11;
    }

    public synchronized void execute(Request request) {
        this.getMessageCount.incrementAndGet();
        if (!isRunning()) {
            setRunning(true);
            Thread thread = new Thread(new DoRquestThread(request));
            thread.setName("fetch_message_thread");
            thread.start();
        }
    }

    public static GetMessage getInstance(Context context) {
        if (mRKCLoudGetMessage == null) {
            mRKCLoudGetMessage = new GetMessage(context);
        }
        return mRKCLoudGetMessage;
    }

    private Result processHttpResponse(Request request, HttpResponse httpResponse) throws ParseException {
        Result result = new Result(request.type);
        int statusCode = httpResponse.getStatusLine().getStatusCode();
        if (200 == statusCode) {
            try {
                String string = EntityUtils.toString(httpResponse.getEntity(), "UTF-8");
                RKCloudLog.m121568i(this.TAG, request.url + " : " + string);
                result.setJsonResult(string);
            } catch (UnsupportedEncodingException e11) {
                RKCloudLog.m121567e(this.TAG, "processHttpResponse -- UnsupportedEncodingException info=" + e11.getMessage(), e11);
                result.setResultCode(3);
            } catch (IOException e12) {
                result.setResultCode(3);
                RKCloudLog.m121567e(this.TAG, "processHttpResponse -- IOException info=" + e12.getMessage(), e12);
            } catch (IllegalStateException e13) {
                RKCloudLog.m121567e(this.TAG, "processHttpResponse -- IllegalStateException info=" + e13.getMessage(), e13);
                result.setResultCode(3);
            }
        } else if (404 == statusCode) {
            result.setResultCode(4);
        } else {
            result.setResultCode(1);
        }
        RKCloudLog.m121565d(this.TAG, String.format("%s/result=%s", Integer.valueOf(result.type), Integer.valueOf(result.getResultCode())));
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processRequest(Request request) {
        Result result = new Result(request.type);
        HttpResponse httpResponseExecute = null;
        try {
            try {
                try {
                    try {
                        RKCloudLog.m121565d(this.TAG, request.url + "/Host=" + request.host.toHostString());
                        if (request.method == Request.Method.POST) {
                            HttpPost httpPost = new HttpPost(request.url);
                            HttpParams httpParams = CommonHttpParams.getInstance().getHttpParams();
                            HttpConnectionParams.setSoTimeout(httpParams, 15000);
                            HttpConnectionParams.setConnectionTimeout(httpParams, 10000);
                            httpPost.setParams(httpParams);
                            ArrayList arrayList = new ArrayList();
                            for (String str : request.params.keySet()) {
                                String str2 = request.params.get(str);
                                RKCloudLog.m121565d(this.TAG, request.url + "/" + str + Constants.COLON_SEPARATOR + str2);
                                arrayList.add(new BasicNameValuePair(str, str2));
                            }
                            httpPost.setEntity(new UrlEncodedFormEntity(arrayList, "UTF-8"));
                            DefaultHttpClient httpClient = HttpUtil.getHttpClient(15);
                            HttpHost httpHost = request.host;
                            httpResponseExecute = !C0264s.m968a(httpClient) ? httpClient.execute(httpHost, httpPost) : NBSInstrumentationHttpClient.execute(httpClient, httpHost, httpPost);
                            RKCloudLog.m121565d(this.TAG, "httpResp.getStatusLine=" + httpResponseExecute.getStatusLine());
                            result = processHttpResponse(request, httpResponseExecute);
                        }
                    } finally {
                        if (httpResponseExecute != null) {
                            RKCloudLog.m121565d(this.TAG, "close http entity");
                            HttpUtil.closeHttpEntity(httpResponseExecute.getEntity());
                        }
                    }
                } catch (IOException e11) {
                    RKCloudLog.m121570w(this.TAG, "IOException -- info=" + e11.toString());
                    RKCloudLog.m121570w(this.TAG, String.format("API = %s", request.url));
                    result.setResultCode(1);
                    if (httpResponseExecute != null) {
                    }
                }
            } catch (ClientProtocolException e12) {
                RKCloudLog.m121570w(this.TAG, "ClientProtocolException -- info=" + e12.toString());
                result.setResultCode(2);
                if (httpResponseExecute != null) {
                }
            }
        } catch (NumberFormatException e13) {
            RKCloudLog.m121570w(this.TAG, "NumberFormatException -- info=" + e13.toString());
            result.setResultCode(2);
            if (httpResponseExecute != null) {
            }
        } catch (Exception e14) {
            RKCloudLog.m121570w(this.TAG, "Exception -- info=" + e14.toString());
            result.setResultCode(1);
            if (httpResponseExecute != null) {
            }
        }
        if (httpResponseExecute != null) {
            RKCloudLog.m121565d(this.TAG, "close http entity");
            HttpUtil.closeHttpEntity(httpResponseExecute.getEntity());
        }
        result.requesterId = request.requesterId;
        result.arg0 = request.arg0;
        result.arg1 = request.arg1;
        result.obj = request.obj;
        if (result.getResultCode() == 1011 || result.getResultCode() == 1999) {
            RKCloudImpl.httpResponseOnAccountAbnormal(result.getResultCode());
        }
        if (RKCloudImpl.rkCloudHttpKit != null) {
            if (result.getResultCode() == 0) {
                RKCloudLog.m121565d(this.TAG, "get message sucess, reason=" + result.getResultCode());
                this.retryCount = 0;
                int i11 = this.getMessageSucessCount + 1;
                this.getMessageSucessCount = i11;
                if (i11 > 3) {
                    this.getMessageSucessCount = 0;
                    int i12 = this.getMessagePow;
                    if (i12 < 8) {
                        this.getMessagePow = i12 + 1;
                    }
                    RKCloudLog.m121565d(this.TAG, "get message messageRows=" + this.getMessagePow);
                }
                try {
                    JSONObject jSONObject = new JSONObject(result.getJsonResult()).getJSONObject("result");
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("msg");
                    int i13 = jSONObject.getInt("hasmsg");
                    if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                        RKCloudLog.m121565d(this.TAG, "get message sucess, but get no message.");
                    } else {
                        int length = jSONArrayOptJSONArray.length();
                        RKCloudLog.m121565d(this.TAG, "get message sucess, message count=" + length);
                        ArrayList arrayList2 = new ArrayList(length);
                        for (int i14 = 0; i14 < length; i14++) {
                            arrayList2.add(jSONArrayOptJSONArray.getJSONObject(i14));
                        }
                        long message = parseMessage(arrayList2);
                        RKCloudLog.m121565d(this.TAG, "maxSerial = " + message);
                    }
                    if (i13 > 0) {
                        RKCloudImpl.rkCloudHttpKit.getMessage();
                        return;
                    }
                    return;
                } catch (JSONException e15) {
                    e15.printStackTrace();
                }
            }
            this.getMessageSucessCount = 0;
            if (result.getResultCode() == 2 || result.getResultCode() == 1 || result.getResultCode() == 3) {
                RKCloudLog.m121565d(this.TAG, "get message fail, reason=" + result.getResultCode());
                int i15 = this.getMessagePow;
                if (i15 == 8) {
                    this.getMessagePow = 0;
                    RKCloudLog.m121565d(this.TAG, "getMessagePow = " + this.getMessagePow);
                    RKCloudImpl.rkCloudHttpKit.getMessage();
                    return;
                }
                if (i15 != 0) {
                    this.getMessagePow = i15 - 1;
                    RKCloudLog.m121565d(this.TAG, "get message messageRows=" + this.getMessagePow);
                    RKCloudImpl.rkCloudHttpKit.getMessage();
                    return;
                }
                if (this.retryCount < 3) {
                    RKCloudLog.m121565d(this.TAG, "get message retry times < 3 do retry get message.");
                    this.retryCount++;
                    RKCloudImpl.rkCloudHttpKit.getMessage();
                } else {
                    RKCloudLog.m121565d(this.TAG, "get message retry times > 3 reset all params.");
                    this.retryCount = 0;
                    this.getMessagePow = 0;
                    this.getMessageSucessCount = 0;
                }
            }
        }
    }

    public int getCountOfGetMessage() {
        return (int) Math.pow(2.0d, this.getMessagePow);
    }

    private GetMessage(Context context) {
        this.mContext = context;
        this.wakeLock = new WakeLockPhone(context);
        DispatchMessageThread dispatchMessageThread = new DispatchMessageThread();
        this.mDispatchMessageThread = dispatchMessageThread;
        dispatchMessageThread.start();
    }

    public void interuptAllRequest() {
    }
}
