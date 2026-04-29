package com.rongkecloud.android.http;

import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.rongkecloud.android.http.Request;
import com.rongkecloud.android.http.listener.HttpCallback;
import com.rongkecloud.android.lps.util.RKCloudLog;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RequestTask implements Runnable {
    private static int SERIAL = 0;
    private static final String TAG = "RequestTask";
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
    private final Request request;
    private Result result;

    public RequestTask(Request request) {
        this.request = request;
        if (TextUtils.isEmpty(request.requesterId)) {
            request.requesterId = getNextRequestId();
        }
    }

    private static synchronized String getNextRequestId() {
        try {
            if (SERIAL >= 99) {
                SERIAL = 0;
            }
            SERIAL++;
        } catch (Throwable th2) {
            throw th2;
        }
        return String.format(Locale.US, "%d_%d", Long.valueOf(System.currentTimeMillis()), Integer.valueOf(SERIAL));
    }

    public Request getRequest() {
        return this.request;
    }

    public Result getResult() {
        return this.result;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        String str2;
        NBSRunnableInstrumentation.preRunMethod(this);
        if (this.request.isCancel()) {
            RKCloudLog.log(5, TAG, "requestId " + this.request.requesterId + ", was cancelEd_11111111");
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        String str3 = TAG;
        Request request = this.request;
        Request.Method method = request.method;
        Request.Method method2 = Request.Method.GET;
        if (method == method2) {
            str = request.url;
        } else {
            str = this.request.host.getHostName() + this.request.url;
        }
        RKCloudLog.log(3, str3, String.format("--run--start new DoRquestThread url=%s", str));
        this.result = HttpUtil.processRequest(this.request);
        if (this.request.isCancel()) {
            RKCloudLog.log(5, str3, "requestId " + this.request.requesterId + ", was cancelEd_22222222");
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        HttpCallback httpCallback = this.request.mHttpCallback;
        if (httpCallback != null) {
            httpCallback.onThreadResponse(this.result);
        } else {
            RKCloudLog.log(5, str3, "requestId " + this.request.requesterId + ", http callback was null.");
        }
        Request request2 = this.request;
        if (request2.method == method2) {
            str2 = request2.url;
        } else {
            str2 = this.request.host.getHostName() + this.request.url;
        }
        RKCloudLog.log(3, str3, String.format("DoRquestThread--run--end new DoRquestThread url=%s", str2));
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
