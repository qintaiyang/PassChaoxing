package com.huawei.hms.common;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.huawei.hmf.tasks.Task;
import com.huawei.hmf.tasks.TaskCompletionSource;
import com.huawei.hms.adapter.AvailableUtil;
import com.huawei.hms.adapter.BinderAdapter;
import com.huawei.hms.api.Api;
import com.huawei.hms.api.Api.ApiOptions;
import com.huawei.hms.api.ConnectionResult;
import com.huawei.hms.common.internal.AbstractClientBuilder;
import com.huawei.hms.common.internal.AnyClient;
import com.huawei.hms.common.internal.BaseHmsClient;
import com.huawei.hms.common.internal.BindResolveClients;
import com.huawei.hms.common.internal.ClientSettings;
import com.huawei.hms.common.internal.HmsClient;
import com.huawei.hms.common.internal.RequestHeader;
import com.huawei.hms.common.internal.RequestManager;
import com.huawei.hms.common.internal.ResolveClientBean;
import com.huawei.hms.common.internal.ResponseHeader;
import com.huawei.hms.common.internal.TaskApiCall;
import com.huawei.hms.common.internal.TaskApiCallWrapper;
import com.huawei.hms.common.internal.TransactionIdCreater;
import com.huawei.hms.core.aidl.IAIDLInvoke;
import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.support.api.client.Status;
import com.huawei.hms.support.api.client.SubAppInfo;
import com.huawei.hms.support.api.entity.auth.Scope;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.huawei.hms.support.hianalytics.HiAnalyticsInnerClient;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.Checker;
import com.huawei.hms.utils.HMSBIInitializer;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.Util;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class HuaweiApi<TOption extends Api.ApiOptions> {

    /* renamed from: a */
    private Context f102745a;

    /* renamed from: b */
    private TOption f102746b;

    /* renamed from: c */
    private Context f102747c;

    /* renamed from: d */
    private AbstractClientBuilder<?, TOption> f102748d;

    /* renamed from: e */
    private String f102749e;

    /* renamed from: f */
    private String f102750f;

    /* renamed from: g */
    private SubAppInfo f102751g;

    /* renamed from: h */
    private WeakReference<Activity> f102752h;

    /* renamed from: i */
    private int f102753i;

    /* renamed from: j */
    private int f102754j = 1;

    /* renamed from: k */
    private boolean f102755k = false;

    /* renamed from: l */
    private String f102756l;

    /* renamed from: m */
    private boolean f102757m;

    /* renamed from: n */
    private RequestManager f102758n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class RequestHandler<OptionsT extends Api.ApiOptions> implements BaseHmsClient.ConnectionCallbacks, BaseHmsClient.OnConnectionFailedListener {

        /* renamed from: b */
        private final AnyClient f102763b;

        /* renamed from: d */
        private final HuaweiApi<OptionsT> f102765d;

        /* renamed from: e */
        private ResolveClientBean f102766e;
        public final Queue<TaskApiCallbackWrapper> callbackWaitQueue = new LinkedList();

        /* renamed from: a */
        private final Queue<TaskApiCallbackWrapper> f102762a = new LinkedList();

        /* renamed from: c */
        private ConnectionResult f102764c = null;

        /* renamed from: b */
        private TaskApiCallbackWrapper m109667b(final TaskApiCallWrapper taskApiCallWrapper) {
            return new TaskApiCallbackWrapper(taskApiCallWrapper, new AnyClient.CallBack() { // from class: com.huawei.hms.common.HuaweiApi.RequestHandler.1

                /* renamed from: a */
                private AtomicBoolean f102767a = new AtomicBoolean(true);

                @Override // com.huawei.hms.common.internal.AnyClient.CallBack
                public void onCallback(IMessageEntity iMessageEntity, String str) {
                    if (!(iMessageEntity instanceof ResponseHeader)) {
                        HMSLog.m112534e("HuaweiApi", "header is not instance of ResponseHeader");
                        return;
                    }
                    ResponseHeader responseHeader = (ResponseHeader) iMessageEntity;
                    if (responseHeader.getErrorCode() == 11) {
                        RequestHandler.this.m109675a();
                        HMSLog.m112536i("HuaweiApi", "unbind service");
                    }
                    if (!TextUtils.isEmpty(responseHeader.getResolution())) {
                        HMSLog.m112534e("HuaweiApi", "Response has resolution: " + responseHeader.getResolution());
                    }
                    if (this.f102767a.compareAndSet(true, false)) {
                        HiAnalyticsInnerClient.reportEntryExit(RequestHandler.this.f102765d.getContext(), responseHeader, String.valueOf(RequestHandler.this.f102765d.getKitSdkVersion()));
                    }
                    taskApiCallWrapper.getTaskApiCall().onResponse(RequestHandler.this.f102763b, responseHeader, str, taskApiCallWrapper.getTaskCompletionSource());
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public void m109672c() {
            HMSLog.m112536i("HuaweiApi", "wait queue size = " + this.callbackWaitQueue.size());
            HMSLog.m112536i("HuaweiApi", "run queue size = " + this.f102762a.size());
            Iterator<TaskApiCallbackWrapper> it = this.callbackWaitQueue.iterator();
            while (it.hasNext()) {
                m109666a(it.next());
            }
            Iterator<TaskApiCallbackWrapper> it2 = this.f102762a.iterator();
            while (it2.hasNext()) {
                m109666a(it2.next());
            }
            this.callbackWaitQueue.clear();
            this.f102762a.clear();
            this.f102764c = null;
            this.f102763b.disconnect();
        }

        public AnyClient getClient() {
            return this.f102763b;
        }

        @Override // com.huawei.hms.common.internal.BaseHmsClient.ConnectionCallbacks
        public void onConnected() {
            HMSLog.m112536i("HuaweiApi", "onConnected");
            BindResolveClients.getInstance().unRegister(this.f102766e);
            this.f102766e = null;
            RequestManager.getHandler().post(new Runnable() { // from class: com.huawei.hms.common.HuaweiApi.RequestHandler.4
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    RequestHandler.this.m109668b();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }

        @Override // com.huawei.hms.common.internal.BaseHmsClient.OnConnectionFailedListener
        public void onConnectionFailed(final ConnectionResult connectionResult) {
            HMSLog.m112536i("HuaweiApi", "onConnectionFailed");
            BindResolveClients.getInstance().unRegister(this.f102766e);
            this.f102766e = null;
            RequestManager.getHandler().post(new Runnable() { // from class: com.huawei.hms.common.HuaweiApi.RequestHandler.3
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    RequestHandler.this.m109669b(connectionResult);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }

        @Override // com.huawei.hms.common.internal.BaseHmsClient.ConnectionCallbacks
        public void onConnectionSuspended(int i11) {
            HMSLog.m112536i("HuaweiApi", "onConnectionSuspended");
            BindResolveClients.getInstance().unRegister(this.f102766e);
            this.f102766e = null;
            RequestManager.getHandler().post(new Runnable() { // from class: com.huawei.hms.common.HuaweiApi.RequestHandler.5
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    RequestHandler.this.m109672c();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }

        public RequestHandler(HuaweiApi<OptionsT> huaweiApi) {
            this.f102765d = huaweiApi;
            this.f102763b = huaweiApi.getClient(RequestManager.getHandler().getLooper(), this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void m109669b(ConnectionResult connectionResult) {
            this.f102764c = connectionResult;
            Iterator<TaskApiCallbackWrapper> it = this.callbackWaitQueue.iterator();
            boolean z11 = true;
            while (it.hasNext()) {
                TaskApiCallWrapper taskApiCallWrapperM109678a = it.next().m109678a();
                ResponseHeader responseHeader = new ResponseHeader(1, CommonCode.ErrorCode.CLIENT_API_INVALID, "Connection Failed:" + m109663a(connectionResult) + "(" + connectionResult.getErrorCode() + ")");
                responseHeader.setTransactionId(taskApiCallWrapperM109678a.getTaskApiCall().getTransactionId());
                HiAnalyticsInnerClient.reportEntryExit(this.f102765d.getContext(), responseHeader, String.valueOf(this.f102765d.getKitSdkVersion()));
                if (this.f102764c.getResolution() != null && z11) {
                    responseHeader.setParcelable(this.f102764c.getResolution());
                    if (Util.isAvailableLibExist(this.f102765d.getContext()) && this.f102764c.getErrorCode() == 26) {
                        responseHeader.setResolution(CommonCode.Resolution.HAS_RESOLUTION);
                    }
                    z11 = false;
                }
                int errorCode = this.f102764c.getErrorCode();
                if (errorCode == 30 || errorCode == 31) {
                    responseHeader.setErrorCode(errorCode);
                }
                taskApiCallWrapperM109678a.getTaskApiCall().onResponse(this.f102763b, responseHeader, null, taskApiCallWrapperM109678a.getTaskCompletionSource());
            }
            this.callbackWaitQueue.clear();
            this.f102762a.clear();
            this.f102764c = null;
            this.f102763b.disconnect();
        }

        /* renamed from: a */
        public void m109677a(TaskApiCallWrapper taskApiCallWrapper) {
            HMSLog.m112536i("HuaweiApi", "sendRequest");
            TaskApiCallbackWrapper taskApiCallbackWrapperM109667b = m109667b(taskApiCallWrapper);
            if (HMSPackageManager.getInstance(this.f102765d.getContext()).isUpdateHmsForThirdPartyDevice()) {
                this.f102763b.disconnect();
            }
            int hmsVersionCode = HMSPackageManager.getInstance(((HuaweiApi) this.f102765d).f102745a).getHmsVersionCode();
            if (hmsVersionCode < 40000000 && hmsVersionCode > 0 && this.f102763b.isConnected() && !((HuaweiApi) this.f102765d).f102757m && ((BaseHmsClient) this.f102763b).getAdapter().getServiceAction().equals("com.huawei.hms.core.aidlservice")) {
                int requestHmsVersionCode = this.f102763b.getRequestHmsVersionCode();
                if (requestHmsVersionCode <= taskApiCallWrapper.getTaskApiCall().getMinApkVersion()) {
                    requestHmsVersionCode = taskApiCallWrapper.getTaskApiCall().getMinApkVersion();
                }
                if (requestHmsVersionCode > hmsVersionCode) {
                    this.f102763b.disconnect();
                }
            }
            if (this.f102763b.isConnected()) {
                HMSLog.m112536i("HuaweiApi", "isConnected:true.");
                BinderAdapter adapter = ((BaseHmsClient) this.f102763b).getAdapter();
                adapter.updateDelayTask();
                ((HmsClient) this.f102763b).setService(IAIDLInvoke.Stub.asInterface(adapter.getServiceBinder()));
                postMessage(taskApiCallbackWrapperM109667b);
                return;
            }
            HMSLog.m112536i("HuaweiApi", "isConnected:false.");
            this.callbackWaitQueue.add(taskApiCallbackWrapperM109667b);
            ConnectionResult connectionResult = this.f102764c;
            if (connectionResult != null && connectionResult.getErrorCode() != 0) {
                HMSLog.m112536i("HuaweiApi", "onConnectionFailed, ErrorCode:" + this.f102764c.getErrorCode());
                onConnectionFailed(this.f102764c);
                return;
            }
            RequestManager.addRequestToQueue(this);
            Object obj = this.f102763b;
            if (obj instanceof BaseHmsClient) {
                ((BaseHmsClient) obj).setInternalRequest(this);
            }
            m109676a(taskApiCallWrapper.getTaskApiCall().getMinApkVersion(), taskApiCallbackWrapperM109667b);
        }

        public void postMessage(final TaskApiCallbackWrapper taskApiCallbackWrapper) {
            Context context;
            RequestManager.addToConnectedReqMap(taskApiCallbackWrapper.m109678a().getTaskApiCall().getTransactionId(), this);
            this.f102762a.add(taskApiCallbackWrapper);
            String uri = taskApiCallbackWrapper.m109678a().getTaskApiCall().getUri();
            if (((HuaweiApi) this.f102765d).f102747c != null) {
                context = ((HuaweiApi) this.f102765d).f102747c;
            } else {
                context = this.f102765d.getContext();
            }
            String packageName = context.getPackageName();
            if (((HuaweiApi) this.f102765d).f102747c != null) {
                HuaweiApi<OptionsT> huaweiApi = this.f102765d;
                huaweiApi.m109659b(((HuaweiApi) huaweiApi).f102747c);
            }
            final RequestHeader requestHeader = new RequestHeader();
            requestHeader.setSrvName(uri.split("\\.")[0]);
            requestHeader.setApiName(uri);
            requestHeader.setAppID(this.f102765d.getAppID() + "|" + this.f102765d.getSubAppID());
            requestHeader.setPkgName(packageName);
            requestHeader.setSessionId(this.f102763b.getSessionId());
            TaskApiCall taskApiCall = taskApiCallbackWrapper.m109678a().getTaskApiCall();
            requestHeader.setTransactionId(m109664a(taskApiCall.getTransactionId(), uri));
            requestHeader.setParcelable(taskApiCall.getParcelable());
            requestHeader.setKitSdkVersion(this.f102765d.getKitSdkVersion());
            requestHeader.setApiLevel(Math.max(this.f102765d.getApiLevel(), taskApiCall.getApiLevel()));
            this.f102763b.post(requestHeader, taskApiCall.getRequestJson(), new AnyClient.CallBack() { // from class: com.huawei.hms.common.HuaweiApi.RequestHandler.2
                @Override // com.huawei.hms.common.internal.AnyClient.CallBack
                public void onCallback(IMessageEntity iMessageEntity, String str) {
                    AnyClient.CallBack callBackM109679b = taskApiCallbackWrapper.m109679b();
                    if (callBackM109679b != null) {
                        callBackM109679b.onCallback(iMessageEntity, str);
                    }
                    RequestManager.removeReqByTransId(requestHeader.getTransactionId());
                    RequestManager.getHandler().post(new Runnable() { // from class: com.huawei.hms.common.HuaweiApi.RequestHandler.2.1
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            RequestHandler.this.f102762a.remove(taskApiCallbackWrapper);
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    });
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void m109668b() {
            this.f102764c = null;
            this.f102762a.clear();
            Iterator<TaskApiCallbackWrapper> it = this.callbackWaitQueue.iterator();
            while (it.hasNext()) {
                postMessage(it.next());
            }
            this.callbackWaitQueue.clear();
        }

        /* renamed from: a */
        private String m109664a(String str, String str2) {
            return TextUtils.isEmpty(str) ? TransactionIdCreater.getId(this.f102765d.getAppID(), str2) : str;
        }

        /* renamed from: a */
        public synchronized void m109676a(int i11, TaskApiCallbackWrapper taskApiCallbackWrapper) {
            if (this.f102763b.isConnected()) {
                HMSLog.m112531d("HuaweiApi", "client is connected");
                return;
            }
            if (this.f102763b.isConnecting()) {
                HMSLog.m112531d("HuaweiApi", "client is isConnecting");
                return;
            }
            if (this.f102765d.getActivity() != null) {
                if (this.f102766e == null) {
                    this.f102766e = new ResolveClientBean(this.f102763b, i11);
                }
                if (BindResolveClients.getInstance().isClientRegistered(this.f102766e)) {
                    HMSLog.m112536i("HuaweiApi", "mResolveClientBean has already register, return!");
                    return;
                }
                BindResolveClients.getInstance().register(this.f102766e);
            }
            this.f102763b.connect(i11);
        }

        /* renamed from: a */
        public void m109675a() {
            this.f102763b.disconnect();
        }

        /* renamed from: a */
        private void m109666a(TaskApiCallbackWrapper taskApiCallbackWrapper) {
            TaskApiCallWrapper taskApiCallWrapperM109678a = taskApiCallbackWrapper.m109678a();
            ResponseHeader responseHeader = new ResponseHeader(1, CommonCode.ErrorCode.CLIENT_API_INVALID, "Connection Suspended");
            responseHeader.setTransactionId(taskApiCallWrapperM109678a.getTaskApiCall().getTransactionId());
            taskApiCallWrapperM109678a.getTaskApiCall().onResponse(this.f102763b, responseHeader, null, taskApiCallWrapperM109678a.getTaskCompletionSource());
        }

        /* renamed from: a */
        private String m109663a(ConnectionResult connectionResult) {
            if (Util.isAvailableLibExist(this.f102765d.getContext())) {
                int errorCode = connectionResult.getErrorCode();
                if (errorCode == -1) {
                    return "get update result, but has other error codes";
                }
                if (errorCode == 3) {
                    return "HuaWei Mobile Service is disabled";
                }
                if (errorCode == 8) {
                    return "internal error";
                }
                if (errorCode == 10) {
                    return "application configuration error, please developer check configuration";
                }
                if (errorCode == 13) {
                    return "update cancelled";
                }
                if (errorCode != 21) {
                    switch (errorCode) {
                        case 25:
                            return "failed to get update result";
                        case 26:
                            return "update failed, because no activity incoming, can't pop update page";
                        case 27:
                            return "there is already an update popup at the front desk, but it hasn't been clicked or it is not effective for a while";
                        default:
                            return "unknown errorReason";
                    }
                }
                return "device is too old to be support";
            }
            int errorCode2 = connectionResult.getErrorCode();
            return errorCode2 != -1 ? errorCode2 != 8 ? errorCode2 != 10 ? "unknown errorReason" : "application configuration error, please developer check configuration" : "internal error" : "get update result, but has other error codes";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class TaskApiCallbackWrapper {

        /* renamed from: a */
        private final TaskApiCallWrapper f102778a;

        /* renamed from: b */
        private final AnyClient.CallBack f102779b;

        /* renamed from: a */
        public TaskApiCallWrapper m109678a() {
            return this.f102778a;
        }

        /* renamed from: b */
        public AnyClient.CallBack m109679b() {
            return this.f102779b;
        }

        public TaskApiCallbackWrapper(TaskApiCallWrapper taskApiCallWrapper, AnyClient.CallBack callBack) {
            this.f102778a = taskApiCallWrapper;
            this.f102779b = callBack;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.huawei.hms.common.HuaweiApi$a */
    public static class RunnableC27290a<OptionsT extends Api.ApiOptions> implements Runnable {

        /* renamed from: a */
        private final HuaweiApi<OptionsT> f102780a;

        /* renamed from: b */
        private final TaskApiCallWrapper f102781b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC27290a(HuaweiApi<OptionsT> huaweiApi, TaskApiCallWrapper taskApiCallWrapper) {
            this.f102780a = huaweiApi;
            this.f102781b = taskApiCallWrapper;
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0058 A[ADDED_TO_REGION] */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private void m109680a(RequestHandler requestHandler, Throwable th2) {
            Throwable th3;
            AnyClient client;
            String string;
            ResponseHeader responseHeader;
            TaskCompletionSource taskCompletionSource;
            TaskApiCall taskApiCall = null;
            try {
                client = requestHandler.getClient();
                try {
                    responseHeader = new ResponseHeader(1, CommonCode.ErrorCode.INTERNAL_ERROR, th2.getMessage());
                    try {
                        string = new JSONObject().toString();
                        try {
                            taskCompletionSource = this.f102781b.getTaskCompletionSource();
                            try {
                                taskApiCall = this.f102781b.getTaskApiCall();
                            } catch (Throwable th4) {
                                th3 = th4;
                                HMSLog.m112534e("HuaweiApi", "<notifyCpException> " + th3.getMessage());
                                if (client != null) {
                                }
                                HMSLog.m112534e("HuaweiApi", "<notifyCpException> isNotify is false, Can not notify CP.");
                            }
                        } catch (Throwable th5) {
                            th3 = th5;
                            taskCompletionSource = null;
                        }
                    } catch (Throwable th6) {
                        th3 = th6;
                        string = null;
                        taskCompletionSource = null;
                    }
                } catch (Throwable th7) {
                    th3 = th7;
                    string = null;
                    responseHeader = null;
                    taskCompletionSource = null;
                    HMSLog.m112534e("HuaweiApi", "<notifyCpException> " + th3.getMessage());
                    if (client != null) {
                    }
                    HMSLog.m112534e("HuaweiApi", "<notifyCpException> isNotify is false, Can not notify CP.");
                }
            } catch (Throwable th8) {
                th3 = th8;
                client = null;
            }
            if (client != null || responseHeader == null || string == null || taskCompletionSource == null || taskApiCall == null) {
                HMSLog.m112534e("HuaweiApi", "<notifyCpException> isNotify is false, Can not notify CP.");
            } else {
                taskApiCall.onResponse(client, responseHeader, string, taskCompletionSource);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            RequestHandler requestHandler = new RequestHandler(this.f102780a);
            try {
                requestHandler.m109677a(this.f102781b);
            } catch (Throwable th2) {
                m109680a(requestHandler, th2);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public HuaweiApi(Activity activity, Api<TOption> api, TOption toption, AbstractClientBuilder abstractClientBuilder, int i11) {
        Checker.checkNonNull(activity, "Null activity is not permitted.");
        this.f102752h = new WeakReference<>(activity);
        m109655a(activity, api, toption, abstractClientBuilder, i11, null);
    }

    public <TResult, TClient extends AnyClient> Task<TResult> doWrite(TaskApiCall<TClient, TResult> taskApiCall) {
        this.f102755k = true;
        if (taskApiCall == null) {
            HMSLog.m112534e("HuaweiApi", "in doWrite:taskApiCall is null");
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            taskCompletionSource.setException(new ApiException(Status.FAILURE));
            return taskCompletionSource.getTask();
        }
        HiAnalyticsInnerClient.reportEntryClient(this.f102745a, taskApiCall.getUri(), TextUtils.isEmpty(this.f102751g.getSubAppID()) ? this.f102750f : this.f102751g.getSubAppID(), taskApiCall.getTransactionId(), String.valueOf(getKitSdkVersion()));
        if (this.f102758n == null) {
            this.f102758n = RequestManager.getInstance();
        }
        return m109653a(taskApiCall);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m109659b(Context context) {
        String appId = Util.getAppId(context);
        this.f102749e = appId;
        this.f102750f = appId;
    }

    @Deprecated
    public Task<Boolean> disconnectService() {
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        RequestManager.getInstance();
        RequestManager.getHandler().post(new Runnable() { // from class: com.huawei.hms.common.HuaweiApi.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                HuaweiApi.this.m109657a((HuaweiApi<?>) this, (TaskCompletionSource<Boolean>) taskCompletionSource);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
        return taskCompletionSource.getTask();
    }

    public Activity getActivity() {
        WeakReference<Activity> weakReference = this.f102752h;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public int getApiLevel() {
        return this.f102754j;
    }

    public String getAppID() {
        return this.f102750f;
    }

    public AnyClient getClient(Looper looper, RequestHandler requestHandler) {
        return this.f102748d.buildClient(this.f102745a, getClientSetting(), requestHandler, requestHandler);
    }

    public ClientSettings getClientSetting() {
        ClientSettings clientSettings = new ClientSettings(this.f102745a.getPackageName(), this.f102745a.getClass().getName(), getScopes(), this.f102749e, null, this.f102751g);
        if (!this.f102757m) {
            String hMSPackageNameForMultiService = HMSPackageManager.getInstance(this.f102745a).getHMSPackageNameForMultiService();
            if (TextUtils.isEmpty(hMSPackageNameForMultiService)) {
                hMSPackageNameForMultiService = "com.huawei.hwid";
            }
            this.f102756l = hMSPackageNameForMultiService;
            HMSLog.m112536i("HuaweiApi", "No setInnerHms, hms pkg name is " + this.f102756l);
        }
        clientSettings.setInnerHmsPkg(this.f102756l);
        clientSettings.setUseInnerHms(this.f102757m);
        WeakReference<Activity> weakReference = this.f102752h;
        if (weakReference != null) {
            clientSettings.setCpActivity(weakReference.get());
        }
        return clientSettings;
    }

    public Context getContext() {
        return this.f102745a;
    }

    public int getKitSdkVersion() {
        return this.f102753i;
    }

    public TOption getOption() {
        return this.f102746b;
    }

    public List<Scope> getScopes() {
        return Collections.EMPTY_LIST;
    }

    public String getSubAppID() {
        return this.f102751g.getSubAppID();
    }

    public void setApiLevel(int i11) {
        this.f102754j = i11;
    }

    public void setHostContext(Context context) {
        this.f102747c = context;
    }

    public void setInnerHms() {
        this.f102756l = this.f102745a.getPackageName();
        this.f102757m = true;
        HMSLog.m112536i("HuaweiApi", "<setInnerHms> init inner hms pkg info:" + this.f102756l);
    }

    public void setKitSdkVersion(int i11) {
        this.f102753i = i11;
    }

    public void setSubAppId(String str) throws ApiException {
        if (!setSubAppInfo(new SubAppInfo(str))) {
            throw new ApiException(Status.FAILURE);
        }
    }

    @Deprecated
    public boolean setSubAppInfo(SubAppInfo subAppInfo) {
        HMSLog.m112536i("HuaweiApi", "Enter setSubAppInfo");
        SubAppInfo subAppInfo2 = this.f102751g;
        if (subAppInfo2 != null && !TextUtils.isEmpty(subAppInfo2.getSubAppID())) {
            HMSLog.m112534e("HuaweiApi", "subAppInfo is already set");
            return false;
        }
        if (subAppInfo == null) {
            HMSLog.m112534e("HuaweiApi", "subAppInfo is null");
            return false;
        }
        String subAppID = subAppInfo.getSubAppID();
        if (TextUtils.isEmpty(subAppID)) {
            HMSLog.m112534e("HuaweiApi", "subAppId is empty");
            return false;
        }
        if (subAppID.equals(this.f102749e)) {
            HMSLog.m112534e("HuaweiApi", "subAppId is host appid");
            return false;
        }
        if (this.f102755k) {
            HMSLog.m112534e("HuaweiApi", "Client has sent request to Huawei Mobile Services, setting subAppId is not allowed");
            return false;
        }
        this.f102751g = new SubAppInfo(subAppInfo);
        return true;
    }

    /* renamed from: a */
    private void m109655a(Context context, Api<TOption> api, TOption toption, AbstractClientBuilder abstractClientBuilder, int i11, String str) {
        this.f102745a = context.getApplicationContext();
        this.f102746b = toption;
        this.f102748d = abstractClientBuilder;
        m109659b(context);
        this.f102751g = new SubAppInfo("");
        this.f102753i = i11;
        if (!TextUtils.isEmpty(str)) {
            if (str.equals(this.f102749e)) {
                HMSLog.m112534e("HuaweiApi", "subAppId is host appid");
            } else {
                HMSLog.m112536i("HuaweiApi", "subAppId is " + str);
                this.f102751g = new SubAppInfo(str);
            }
        }
        m109654a(context);
        if (Util.isAvailableLibExist(context)) {
            AvailableUtil.asyncCheckHmsUpdateInfo(context);
        }
    }

    public HuaweiApi(Activity activity, Api<TOption> api, TOption toption, AbstractClientBuilder abstractClientBuilder, int i11, String str) {
        Checker.checkNonNull(activity, "Null activity is not permitted.");
        this.f102752h = new WeakReference<>(activity);
        m109655a(activity, api, toption, abstractClientBuilder, i11, str);
    }

    public HuaweiApi(Activity activity, Api<TOption> api, TOption toption, AbstractClientBuilder abstractClientBuilder) {
        Checker.checkNonNull(activity, "Null activity is not permitted.");
        this.f102752h = new WeakReference<>(activity);
        m109655a(activity, api, toption, abstractClientBuilder, 0, null);
    }

    /* renamed from: a */
    private void m109654a(Context context) {
        HMSBIInitializer.getInstance(context).initBI();
    }

    public HuaweiApi(Context context, Api<TOption> api, TOption toption, AbstractClientBuilder abstractClientBuilder, int i11) {
        Checker.checkNonNull(context, "Null context is not permitted.");
        m109655a(context, api, toption, abstractClientBuilder, i11, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m109657a(HuaweiApi<?> huaweiApi, TaskCompletionSource<Boolean> taskCompletionSource) {
        HMSLog.m112536i("HuaweiApi", "innerDisconnect.");
        try {
            huaweiApi.getClient(RequestManager.getHandler().getLooper(), null).disconnect();
            taskCompletionSource.setResult(Boolean.TRUE);
        } catch (Exception e11) {
            HMSLog.m112537w("HuaweiApi", "disconnect the binder failed for:" + e11.getMessage());
        }
    }

    public HuaweiApi(Context context, Api<TOption> api, TOption toption, AbstractClientBuilder abstractClientBuilder, int i11, String str) {
        Checker.checkNonNull(context, "Null context is not permitted.");
        m109655a(context, api, toption, abstractClientBuilder, i11, str);
    }

    /* renamed from: a */
    private <TResult, TClient extends AnyClient> Task<TResult> m109653a(TaskApiCall<TClient, TResult> taskApiCall) {
        TaskCompletionSource taskCompletionSource;
        if (taskApiCall.getToken() == null) {
            taskCompletionSource = new TaskCompletionSource();
        } else {
            taskCompletionSource = new TaskCompletionSource(taskApiCall.getToken());
        }
        RequestManager.getHandler().post(new RunnableC27290a(this, new TaskApiCallWrapper(taskApiCall, taskCompletionSource)));
        return taskCompletionSource.getTask();
    }

    public HuaweiApi(Context context, Api<TOption> api, TOption toption, AbstractClientBuilder abstractClientBuilder) {
        Checker.checkNonNull(context, "Null context is not permitted.");
        m109655a(context, api, toption, abstractClientBuilder, 0, null);
    }
}
