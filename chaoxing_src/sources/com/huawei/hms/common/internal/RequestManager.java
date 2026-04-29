package com.huawei.hms.common.internal;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.huawei.hms.common.HuaweiApi;
import com.huawei.hms.common.internal.BaseHmsClient;
import com.huawei.hms.core.aidl.IAIDLInvoke;
import com.huawei.hms.support.log.HMSLog;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class RequestManager implements Handler.Callback {
    public static final int NOTIFY_CONNECT_FAILED = 10012;
    public static final int NOTIFY_CONNECT_SUCCESS = 10011;
    public static final int NOTIFY_CONNECT_SUSPENDED = 10013;

    /* renamed from: b */
    private static volatile RequestManager f102833b;

    /* renamed from: c */
    private static Handler f102834c;

    /* renamed from: a */
    private static final Object f102832a = new Object();

    /* renamed from: d */
    private static Queue<HuaweiApi.RequestHandler> f102835d = new ConcurrentLinkedQueue();

    /* renamed from: e */
    private static Map<String, HuaweiApi.RequestHandler> f102836e = new LinkedHashMap();

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message == null) {
            return false;
        }
        HMSLog.m112536i("RequestManager", "RequestManager handleMessage.");
        switch (message.what) {
            case 10011:
                m109712b();
                break;
            case 10012:
                m109711a(message);
                break;
            case 10013:
                m109713c();
                break;
            default:
                HMSLog.m112536i("RequestManager", "handleMessage unknown msg:" + message.what);
                break;
        }
        return false;
    }

    /* renamed from: a */
    private void m109711a(Message message) {
        HMSLog.m112536i("RequestManager", "NOTIFY_CONNECT_FAILED.");
        try {
            BaseHmsClient.ConnectionResultWrapper connectionResultWrapper = (BaseHmsClient.ConnectionResultWrapper) message.obj;
            HuaweiApi.RequestHandler request = connectionResultWrapper.getRequest();
            f102835d.remove(request);
            request.onConnectionFailed(connectionResultWrapper.getConnectionResult());
        } catch (RuntimeException e11) {
            HMSLog.m112534e("RequestManager", "<handleConnectFailed> handle Failed" + e11.getMessage());
        }
    }

    public static void addRequestToQueue(HuaweiApi.RequestHandler requestHandler) {
        f102835d.add(requestHandler);
    }

    public static void addToConnectedReqMap(final String str, final HuaweiApi.RequestHandler requestHandler) {
        if (f102834c == null) {
            return;
        }
        HMSLog.m112536i("RequestManager", "addToConnectedReqMap");
        f102834c.post(new Runnable() { // from class: com.huawei.hms.common.internal.RequestManager.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                RequestManager.f102836e.put(str, requestHandler);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* renamed from: b */
    private void m109712b() {
        while (!f102835d.isEmpty()) {
            HuaweiApi.RequestHandler requestHandlerPoll = f102835d.poll();
            if (requestHandlerPoll != null) {
                Object client = requestHandlerPoll.getClient();
                if (client instanceof BaseHmsClient) {
                    BaseHmsClient baseHmsClient = (BaseHmsClient) client;
                    baseHmsClient.setService(IAIDLInvoke.Stub.asInterface(baseHmsClient.getAdapter().getServiceBinder()));
                    requestHandlerPoll.onConnected();
                }
            }
        }
    }

    /* renamed from: c */
    private void m109713c() {
        HMSLog.m112536i("RequestManager", "NOTIFY_CONNECT_SUSPENDED.");
        while (!f102835d.isEmpty()) {
            f102835d.poll().onConnectionSuspended(1);
        }
        m109714d();
    }

    /* renamed from: d */
    private void m109714d() {
        HMSLog.m112536i("RequestManager", "notifyRunningRequestConnectSuspend, connectedReqMap.size(): " + f102836e.size());
        Iterator<Map.Entry<String, HuaweiApi.RequestHandler>> it = f102836e.entrySet().iterator();
        while (it.hasNext()) {
            try {
                it.next().getValue().onConnectionSuspended(1);
            } catch (RuntimeException e11) {
                HMSLog.m112534e("RequestManager", "NOTIFY_CONNECT_SUSPENDED Exception: " + e11.getMessage());
            }
            it.remove();
        }
    }

    public static Handler getHandler() {
        return f102834c;
    }

    public static RequestManager getInstance() {
        synchronized (f102832a) {
            try {
                if (f102833b == null) {
                    HandlerThread handlerThread = new HandlerThread("RequestManager");
                    handlerThread.start();
                    f102833b = new RequestManager(handlerThread.getLooper());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f102833b;
    }

    public static void removeReqByTransId(final String str) {
        if (f102834c == null) {
            return;
        }
        HMSLog.m112536i("RequestManager", "removeReqByTransId");
        f102834c.post(new Runnable() { // from class: com.huawei.hms.common.internal.RequestManager.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                RequestManager.f102836e.remove(str);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    private RequestManager(Looper looper) {
        f102834c = new Handler(looper, this);
    }
}
