package com.rongkecloud.sdkbase.http;

import android.content.Context;
import android.text.TextUtils;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentationHttpClient;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.rongkecloud.android.http.mime.content.FileBody;
import com.rongkecloud.android.http.mime.content.StringBody;
import com.rongkecloud.sdkbase.Progress;
import com.rongkecloud.sdkbase.RKCloudLog;
import com.rongkecloud.sdkbase.Request;
import com.rongkecloud.sdkbase.Result;
import com.rongkecloud.sdkbase.impl.RKCloudImpl;
import com.rongkecloud.sdkbase.util.WakeLockPhone;
import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import org.apache.http.HttpHost;
import org.apache.http.HttpResponse;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpRequestBase;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class SynRequest {
    private static final int CORE_POOL_SIZE = 3;
    private static final String TAG = "SynRequest";
    private static SynRequest mSynRequest;
    private DefaultHttpClient mClient;
    private Context mContext;
    private SendRequestThread mDispatichRequestThread;
    private WakeLockPhone mWakeLock;
    private final LinkedBlockingQueue<Request> workQueue = new LinkedBlockingQueue<>();
    private ExecutorService mNewCachedThreadPool = Executors.newFixedThreadPool(3);
    private HashMap<String, HttpRequestBase> requestList = new HashMap<>();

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
            NBSRunnableInstrumentation.preRunMethod(this);
            RKCloudLog.m121565d(SynRequest.TAG, String.format("DoRquestThread--run--start new DoRquestThread url=%s", this.request.host.getHostName() + this.request.url));
            SynRequest.this.mWakeLock.wake();
            try {
                SynRequest.this.processRequest(this.request);
            } finally {
                SynRequest.this.mWakeLock.release();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class SendRequestThread extends Thread {
        public SendRequestThread() {
            super("SynHTTPRequestThread");
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            while (!isInterrupted()) {
                try {
                    Request request = (Request) SynRequest.this.workQueue.poll(30L, TimeUnit.SECONDS);
                    if (request != null) {
                        if (request.requestType == Request.RequestType.MESSAGE) {
                            RKCloudLog.m121570w(SynRequest.TAG, "SendRequestThread--run--remove more request,type=" + request.type);
                            SynRequest.this.removeMoreGetMessageRequest(request.type);
                        }
                        SynRequest.this.mNewCachedThreadPool.submit(SynRequest.this.new DoRquestThread(request));
                    }
                } catch (InterruptedException e11) {
                    RKCloudLog.m121570w(SynRequest.TAG, "SendRequestThread--run--exception info=" + e11.getMessage());
                    return;
                }
            }
        }
    }

    private synchronized void addRequest(String str, HttpRequestBase httpRequestBase) {
        if (str != null && httpRequestBase != null) {
            RKCloudLog.m121565d(TAG, "addRequest--requestId=" + str);
            this.requestList.put(str, httpRequestBase);
        }
    }

    private synchronized boolean checkRequestExists(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Iterator<Request> it = this.workQueue.iterator();
        while (it.hasNext()) {
            Request next = it.next();
            if (next != null && str.equals(next.requesterId)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void removeMoreGetMessageRequest(int i11) {
        Iterator<Request> it = this.workQueue.iterator();
        while (it.hasNext()) {
            Request next = it.next();
            if (next != null && i11 == next.type) {
                RKCloudLog.m121565d(TAG, "removeMoreGetMessageRequest--remove more getMessage rquest.");
                it.remove();
            }
        }
    }

    private synchronized void removeRequest(String str) {
        if (str != null) {
            RKCloudLog.m121565d(TAG, "removeRequest--requestId=" + str);
            this.requestList.remove(str);
        }
    }

    public synchronized void abortRequest(String str) {
        HttpRequestBase httpRequestBaseRemove = this.requestList.remove(str);
        RKCloudLog.m121565d(TAG, "abortRequest--requestId=" + str);
        if (httpRequestBaseRemove != null && !httpRequestBaseRemove.isAborted()) {
            RKCloudLog.m121565d(TAG, "abortRequest--call htb.abort()");
            httpRequestBaseRemove.abort();
        }
    }

    public synchronized void execute(Request request) {
        try {
            RKCloudLog.m121565d(TAG, "execute--begin ");
            RKCloudLog.m121565d(TAG, String.format("execute--requestBufferSize=%s, requestId=%s", Integer.valueOf(this.workQueue.size()), request.requesterId));
            try {
            } catch (InterruptedException unused) {
                RKCloudLog.m121570w(TAG, String.format("execute--exception info--thread id:%s, thread running:%s, thread state:%s", Long.valueOf(this.mDispatichRequestThread.getId()), Boolean.valueOf(this.mDispatichRequestThread.isAlive()), this.mDispatichRequestThread.getState()));
                RKCloudLog.m121570w(TAG, "thread id = " + this.mDispatichRequestThread.getId());
            }
            if (!checkRequestExists(request.requesterId) && !this.requestList.containsKey(request.requesterId)) {
                this.workQueue.put(request);
                return;
            }
            RKCloudLog.m121570w(TAG, "execute--request has been exist, so ignore this request.");
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x01b8 A[PHI: r0 r7
  0x01b8: PHI (r0v13 com.rongkecloud.sdkbase.Result) = 
  (r0v7 com.rongkecloud.sdkbase.Result)
  (r0v9 com.rongkecloud.sdkbase.Result)
  (r0v11 com.rongkecloud.sdkbase.Result)
  (r0v26 com.rongkecloud.sdkbase.Result)
 binds: [B:64:0x01e8, B:69:0x0232, B:67:0x020e, B:60:0x01b6] A[DONT_GENERATE, DONT_INLINE]
  0x01b8: PHI (r7v8 org.apache.http.HttpResponse) = 
  (r7v5 org.apache.http.HttpResponse)
  (r7v6 org.apache.http.HttpResponse)
  (r7v7 org.apache.http.HttpResponse)
  (r7v18 org.apache.http.HttpResponse)
 binds: [B:64:0x01e8, B:69:0x0232, B:67:0x020e, B:60:0x01b6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x023d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Result doHttpRequest(final Request request, Result result) throws Throwable {
        HttpResponse httpResponse;
        HttpResponse httpResponseExecute;
        Result result2;
        Request.Method method;
        try {
            try {
                RKCloudLog.m121565d(TAG, String.format("processRequest--url:%s%s", request.host.toHostString(), request.url));
                method = request.method;
                try {
                } catch (NumberFormatException e11) {
                    e = e11;
                    RKCloudLog.m121567e(TAG, "processRequest--NumberFormatException info=" + e.getMessage(), e);
                    result2 = new Result(request.type);
                    result2.setResultCode(2);
                    if (httpResponseExecute != null) {
                        RKCloudLog.m121565d(TAG, "processRequest--close http entity");
                        HttpUtil.closeHttpEntity(httpResponseExecute.getEntity());
                    }
                    removeRequest(request.requesterId);
                    return result2;
                } catch (ClientProtocolException e12) {
                    e = e12;
                    RKCloudLog.m121567e(TAG, "processRequest--ClientProtocolException info=" + e.getMessage(), e);
                    result2 = new Result(request.type);
                    result2.setResultCode(2);
                    if (httpResponseExecute != null) {
                    }
                    removeRequest(request.requesterId);
                    return result2;
                } catch (Exception e13) {
                    e = e13;
                    RKCloudLog.m121567e(TAG, "processRequest--Exception info=" + e.getMessage(), e);
                    result2 = new Result(request.type);
                    result2.setResultCode(1);
                    if (httpResponseExecute != null) {
                        RKCloudLog.m121565d(TAG, "processRequest--close http entity");
                        HttpUtil.closeHttpEntity(httpResponseExecute.getEntity());
                    }
                    removeRequest(request.requesterId);
                    return result2;
                }
            } catch (Throwable th2) {
                th = th2;
                if (0 != 0) {
                    RKCloudLog.m121565d(TAG, "processRequest--close http entity");
                    HttpUtil.closeHttpEntity(httpResponse.getEntity());
                }
                throw th;
            }
        } catch (NumberFormatException e14) {
            e = e14;
            httpResponseExecute = null;
        } catch (ClientProtocolException e15) {
            e = e15;
            httpResponseExecute = null;
        } catch (Exception e16) {
            e = e16;
            httpResponseExecute = null;
        } catch (Throwable th3) {
            th = th3;
            httpResponse = null;
            if (0 != 0) {
            }
            throw th;
        }
        if (method == Request.Method.POST) {
            HttpPost httpPost = new HttpPost(request.url);
            HttpParams httpParams = CommonHttpParams.getInstance().getHttpParams();
            HttpConnectionParams.setSoTimeout(httpParams, 30000);
            HttpConnectionParams.setConnectionTimeout(httpParams, 10000);
            httpPost.setParams(httpParams);
            HashMap<String, File> map = request.files;
            if (map == null || map.size() == 0) {
                ArrayList arrayList = new ArrayList();
                for (String str : request.params.keySet()) {
                    String str2 = request.params.get(str);
                    RKCloudLog.m121565d(TAG, String.format("processRequest--%s/%s:%s", request.url, str, str2));
                    arrayList.add(new BasicNameValuePair(str, str2));
                }
                httpPost.setEntity(new UrlEncodedFormEntity(arrayList, "UTF-8"));
            } else {
                request.totalUploadFilesSize = 0L;
                BaseCustomMultipartEntity baseCustomMultipartEntity = new BaseCustomMultipartEntity(new UploadProgressListener() { // from class: com.rongkecloud.sdkbase.http.SynRequest.1
                    @Override // com.rongkecloud.sdkbase.http.UploadProgressListener
                    public void progress(long j11) {
                        if (request.mHttpCallback != null) {
                            int iFloor = (int) Math.floor((j11 * 100) / r0.totalUploadFilesSize);
                            if (iFloor > 100) {
                                iFloor = 100;
                            }
                            Request request2 = request;
                            if (iFloor != request2.processValue) {
                                request2.mHttpCallback.onThreadProgress(new Progress(request2.type, request2.requesterId, iFloor));
                            }
                        }
                    }
                });
                for (String str3 : request.params.keySet()) {
                    String str4 = request.params.get(str3);
                    RKCloudLog.m121565d(TAG, String.format("processRequest--%s/%s:%s", request.url, str3, str4));
                    baseCustomMultipartEntity.addPart(str3, new StringBody(str4, Charset.forName("UTF-8")));
                }
                for (String str5 : request.files.keySet()) {
                    baseCustomMultipartEntity.addPart(str5, new FileBody(request.files.get(str5)));
                }
                long contentLength = baseCustomMultipartEntity.getContentLength();
                request.totalUploadFilesSize = contentLength;
                RKCloudLog.m121565d(TAG, String.format("processRequest--totalFileSize=%s", Long.valueOf(contentLength)));
                httpPost.setEntity(baseCustomMultipartEntity);
            }
            addRequest(request.requesterId, httpPost);
            DefaultHttpClient httpClient = HttpUtil.getHttpClient(30);
            HttpHost httpHost = request.host;
            httpResponseExecute = !C0264s.m968a(httpClient) ? httpClient.execute(httpHost, httpPost) : NBSInstrumentationHttpClient.execute(httpClient, httpHost, httpPost);
            RKCloudLog.m121565d(TAG, "processRequest--httpResp.getStatusLine=" + httpResponseExecute.getStatusLine());
            result2 = processHttpResponse(request, httpResponseExecute);
        } else {
            if (method != Request.Method.GET) {
                result2 = result;
                httpResponseExecute = null;
                if (httpResponseExecute != null) {
                    RKCloudLog.m121565d(TAG, "processRequest--close http entity");
                    HttpUtil.closeHttpEntity(httpResponseExecute.getEntity());
                }
                removeRequest(request.requesterId);
                return result2;
            }
            HttpRequestBase httpGet = new HttpGet(request.url);
            addRequest(request.requesterId, httpGet);
            DefaultHttpClient defaultHttpClient = this.mClient;
            HttpHost httpHost2 = request.host;
            httpResponseExecute = !C0264s.m968a(defaultHttpClient) ? defaultHttpClient.execute(httpHost2, httpGet) : NBSInstrumentationHttpClient.execute(defaultHttpClient, httpHost2, httpGet);
            result2 = processHttpResponse(request, httpResponseExecute);
        }
        if (httpResponseExecute != null) {
        }
        removeRequest(request.requesterId);
        return result2;
    }

    public static SynRequest getInstance(Context context) {
        if (mSynRequest == null) {
            mSynRequest = new SynRequest(context);
        }
        return mSynRequest;
    }

    private Result processHttpResponse(Request request, HttpResponse httpResponse) {
        Result result = new Result(request.type);
        int statusCode = httpResponse.getStatusLine().getStatusCode();
        if (200 == statusCode) {
            try {
                result = HttpUtil.process(request, httpResponse);
            } catch (Exception e11) {
                result.setResultCode(3);
                RKCloudLog.m121570w(TAG, "processHttpResponse -- Exception info=" + e11.getMessage());
            }
        } else if (404 == statusCode) {
            result.setResultCode(4);
        } else if (408 == statusCode) {
            result.setResultCode(5);
        } else {
            result.setResultCode(1);
        }
        RKCloudLog.m121565d(TAG, String.format("processHttpResponse--%s/result recode=%s", Integer.valueOf(result.type), Integer.valueOf(result.getResultCode())));
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processRequest(Request request) throws Throwable {
        Result resultDoHttpRequest = doHttpRequest(request, new Result(request.type));
        if (request.isCanceled()) {
            RKCloudLog.m121570w(TAG, "processRequest--the request was canceled , url = " + request.url);
            return;
        }
        resultDoHttpRequest.requesterId = request.requesterId;
        resultDoHttpRequest.arg0 = request.arg0;
        resultDoHttpRequest.arg1 = request.arg1;
        resultDoHttpRequest.obj = request.obj;
        if (resultDoHttpRequest.getResultCode() == 1011 || resultDoHttpRequest.getResultCode() == 1999) {
            RKCloudImpl.httpResponseOnAccountAbnormal(resultDoHttpRequest.getResultCode());
        } else {
            request.mHttpCallback.onThreadResponse(resultDoHttpRequest);
        }
    }

    public Result directRequest(Request request) throws Throwable {
        Result resultDoHttpRequest = doHttpRequest(request, new Result(request.type));
        if (request.isCanceled()) {
            RKCloudLog.m121570w(TAG, "processRequest--the request was canceled , url = " + request.url);
            return null;
        }
        if (resultDoHttpRequest.getResultCode() == 1011 || resultDoHttpRequest.getResultCode() == 1999) {
            RKCloudImpl.httpResponseOnAccountAbnormal(resultDoHttpRequest.getResultCode());
        }
        resultDoHttpRequest.requesterId = request.requesterId;
        resultDoHttpRequest.arg0 = request.arg0;
        resultDoHttpRequest.arg1 = request.arg1;
        resultDoHttpRequest.obj = request.obj;
        return resultDoHttpRequest;
    }

    public void interuptAllRequest() {
        this.workQueue.clear();
    }

    private SynRequest(Context context) {
        this.mClient = null;
        this.mContext = context;
        this.mWakeLock = new WakeLockPhone(context);
        this.mClient = HttpUtil.getHttpClient(30);
        SendRequestThread sendRequestThread = new SendRequestThread();
        this.mDispatichRequestThread = sendRequestThread;
        sendRequestThread.start();
    }
}
