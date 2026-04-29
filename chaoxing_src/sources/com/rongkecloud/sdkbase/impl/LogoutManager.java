package com.rongkecloud.sdkbase.impl;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.rongkecloud.android.http.Progress;
import com.rongkecloud.android.http.Request;
import com.rongkecloud.android.http.RequestTask;
import com.rongkecloud.android.http.Result;
import com.rongkecloud.android.http.listener.HttpCallback;
import com.rongkecloud.android.lps.util.NetWorkUtil;
import com.rongkecloud.foundation.common.util.RKCloudLog;
import com.rongkecloud.sdkbase.util.CommonConfig;
import com.umeng.analytics.pro.C30836f;
import com.umeng.commonsdk.framework.UMModuleRegister;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import okhttp3.HttpUrl;
import org.apache.http.HttpHost;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class LogoutManager {
    private static LogoutManager INSTANCE = new LogoutManager();
    private static final int MAX_IO_ERROR_CNT = 10000;
    private static final int MAX_SERVER_ERROR_CNT = 1000;
    private static final String TAG = "LogoutManager";
    private static final int WHAT_DO_REQUEST = 1;
    private static final int WHAT_RE_DO_REQUEST = 2;
    private CommonConfig commconfig;
    private Context context;
    private RequestHandler requestHandler;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public class RequestHandler extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RequestHandler(Looper looper) {
            super(looper);
        }

        private void processReq(final TockenRequest tockenRequest) {
            if (NetWorkUtil.isNetworkAvailable(LogoutManager.this.context)) {
                Request request = new Request(1000, new HttpHost(tockenRequest.host, tockenRequest.port, "https"), BaseHttpRequestApi.LOGOUT);
                request.requesterId = UUID.randomUUID().toString();
                request.params.put("ss", tockenRequest.session);
                request.params.put("mid", tockenRequest.tocken);
                request.mHttpCallback = new HttpCallback() { // from class: com.rongkecloud.sdkbase.impl.LogoutManager.RequestHandler.1
                    @Override // com.rongkecloud.android.http.listener.HttpCallback
                    public void onThreadResponse(Result result) {
                        if (200 == result.getHttpCode() || 404 == result.getHttpCode()) {
                            tockenRequest.sucess = true;
                        } else if (-1 == result.getHttpCode()) {
                            tockenRequest.ioErrorCnt++;
                        } else {
                            tockenRequest.serverErrorCnt++;
                        }
                    }

                    @Override // com.rongkecloud.android.http.listener.HttpCallback
                    public void onThreadProgress(Progress progress) {
                    }
                };
                new RequestTask(request).run();
            }
        }

        private Map<String, TockenRequest> getReqList() {
            String string;
            synchronized (LogoutManager.INSTANCE) {
                string = LogoutManager.this.commconfig.getString(CommonConfig.KEY_LOGOUT_REQUEST, HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
            }
            HashMap map = new HashMap();
            try {
                JSONArray jSONArray = new JSONArray(string);
                int length = jSONArray.length();
                for (int i11 = 0; i11 < length; i11++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i11);
                    TockenRequest tockenRequest = new TockenRequest();
                    tockenRequest.f113882id = jSONObject.getString("id");
                    tockenRequest.host = jSONObject.getString("host");
                    tockenRequest.tocken = jSONObject.getString("tocken");
                    tockenRequest.port = jSONObject.getInt("port");
                    tockenRequest.ioErrorCnt = jSONObject.getInt("io_error_cnt");
                    tockenRequest.serverErrorCnt = jSONObject.getInt("server_error_cnt");
                    tockenRequest.session = jSONObject.getString(C30836f.f118337aC);
                    map.put(tockenRequest.f113882id, tockenRequest);
                }
                return map;
            } catch (Exception e11) {
                RKCloudLog.m121530w(LogoutManager.TAG, "handler request", e11);
                return new HashMap();
            }
        }

        private void process() {
            Map<String, TockenRequest> reqList = getReqList();
            if (reqList.size() != 0) {
                Iterator<TockenRequest> it = reqList.values().iterator();
                while (it.hasNext()) {
                    processReq(it.next());
                }
                synchronized (LogoutManager.INSTANCE) {
                    try {
                        ArrayList arrayList = new ArrayList();
                        boolean z11 = false;
                        for (Map.Entry<String, TockenRequest> entry : getReqList().entrySet()) {
                            TockenRequest tockenRequest = reqList.get(entry.getKey());
                            if (tockenRequest == null) {
                                arrayList.add(entry.getValue());
                            } else if (!tockenRequest.sucess && (tockenRequest.ioErrorCnt < 10000 || tockenRequest.serverErrorCnt < 1000)) {
                                arrayList.add(tockenRequest);
                                if (tockenRequest.ioErrorCnt != entry.getValue().ioErrorCnt || tockenRequest.serverErrorCnt != entry.getValue().serverErrorCnt) {
                                    z11 = true;
                                }
                            }
                        }
                        JSONArray jSONArray = new JSONArray();
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            try {
                                jSONArray.put(((TockenRequest) it2.next()).toJson());
                            } catch (JSONException e11) {
                                RKCloudLog.m121530w(LogoutManager.TAG, UMModuleRegister.PROCESS, e11);
                            }
                        }
                        LogoutManager.this.commconfig.put(CommonConfig.KEY_LOGOUT_REQUEST, jSONArray.toString());
                        if (arrayList.size() > 0 && z11 && !hasMessages(2)) {
                            sendEmptyMessageDelayed(2, 180000L);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            super.handleMessage(message);
            process();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public abstract class Task implements Runnable {
        final Context con;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public Task(Context context) {
            this.con = context;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class TockenRequest {
        private String host;

        /* renamed from: id */
        private String f113882id;
        private int ioErrorCnt;
        private int port;
        private int serverErrorCnt;
        private String session;
        private boolean sucess;
        private String tocken;

        private TockenRequest() {
            this.sucess = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public JSONObject toJson() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", this.f113882id);
            jSONObject.put("host", this.host);
            jSONObject.put("tocken", this.tocken);
            jSONObject.put("port", this.port);
            jSONObject.put("io_error_cnt", this.ioErrorCnt);
            jSONObject.put("server_error_cnt", this.serverErrorCnt);
            jSONObject.put(C30836f.f118337aC, this.session);
            return jSONObject;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void init(Context context) {
        if (this.commconfig == null) {
            this.context = context.getApplicationContext();
            this.commconfig = new CommonConfig(this.context);
            HandlerThread handlerThread = new HandlerThread("logoutrequest");
            handlerThread.start();
            this.requestHandler = new RequestHandler(handlerThread.getLooper());
        }
    }

    public static LogoutManager getInstance() {
        return INSTANCE;
    }

    public void clearCache(Context context, String str) {
        if (context == null && this.context == null) {
            return;
        }
        init(context);
        synchronized (INSTANCE) {
            this.commconfig.remove(CommonConfig.KEY_LOGOUT_REQUEST);
        }
    }

    public void logout(Context context, String str, int i11, String str2, String str3) {
        if (context == null && this.context == null) {
            return;
        }
        init(context);
        synchronized (INSTANCE) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("id", UUID.randomUUID().toString());
                jSONObject.put("host", str);
                jSONObject.put("tocken", str2);
                jSONObject.put("port", i11);
                jSONObject.put("io_error_cnt", 0);
                jSONObject.put("server_error_cnt", 0);
                jSONObject.put(C30836f.f118337aC, str3);
                JSONArray jSONArray = new JSONArray(this.commconfig.getString(CommonConfig.KEY_LOGOUT_REQUEST, HttpUrl.PATH_SEGMENT_ENCODE_SET_URI));
                jSONArray.put(jSONObject);
                this.commconfig.put(CommonConfig.KEY_LOGOUT_REQUEST, jSONArray.toString());
            } catch (JSONException e11) {
                RKCloudLog.m121530w(TAG, "logout data error", e11);
                return;
            }
        }
        this.requestHandler.sendEmptyMessage(1);
    }

    public void systemWakeUp(Context context) {
        if (context == null && this.context == null) {
            return;
        }
        if (context == null) {
            context = this.context;
        }
        new Thread(new Task(context) { // from class: com.rongkecloud.sdkbase.impl.LogoutManager.1
            @Override // java.lang.Runnable
            public void run() {
                LogoutManager.this.init(this.con);
                LogoutManager.this.requestHandler.sendEmptyMessage(1);
            }
        }).start();
    }

    private LogoutManager() {
    }
}
