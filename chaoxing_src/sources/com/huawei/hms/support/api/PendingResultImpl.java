package com.huawei.hms.support.api;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import com.huawei.hms.adapter.BaseAdapter;
import com.huawei.hms.common.internal.TransactionIdCreater;
import com.huawei.hms.core.aidl.AbstractMessageEntity;
import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.support.api.client.ApiClient;
import com.huawei.hms.support.api.client.InnerPendingResult;
import com.huawei.hms.support.api.client.Result;
import com.huawei.hms.support.api.client.ResultCallback;
import com.huawei.hms.support.api.client.Status;
import com.huawei.hms.support.api.client.SubAppInfo;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.huawei.hms.support.api.transport.DatagramTransport;
import com.huawei.hms.support.gentyref.GenericTypeReflector;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.hms.support.hianalytics.HiAnalyticsUtil;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.Util;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class PendingResultImpl<R extends Result, T extends IMessageEntity> extends InnerPendingResult<R> {

    /* renamed from: a */
    private CountDownLatch f105006a;

    /* renamed from: c */
    private WeakReference<ApiClient> f105008c;
    protected DatagramTransport transport = null;

    /* renamed from: b */
    private R f105007b = null;

    /* renamed from: d */
    private String f105009d = null;

    /* renamed from: e */
    private String f105010e = null;

    /* renamed from: f */
    private boolean f105011f = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.support.api.PendingResultImpl$a */
    public class C27826a implements DatagramTransport.InterfaceC27840a {
        public C27826a() {
        }

        @Override // com.huawei.hms.support.api.transport.DatagramTransport.InterfaceC27840a
        /* renamed from: a */
        public void mo112488a(int i11, IMessageEntity iMessageEntity) {
            PendingResultImpl.this.m112484a(i11, iMessageEntity);
            PendingResultImpl.this.f105006a.countDown();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.support.api.PendingResultImpl$b */
    public class C27827b implements DatagramTransport.InterfaceC27840a {

        /* renamed from: a */
        final /* synthetic */ AtomicBoolean f105013a;

        public C27827b(AtomicBoolean atomicBoolean) {
            this.f105013a = atomicBoolean;
        }

        @Override // com.huawei.hms.support.api.transport.DatagramTransport.InterfaceC27840a
        /* renamed from: a */
        public void mo112488a(int i11, IMessageEntity iMessageEntity) {
            if (!this.f105013a.get()) {
                PendingResultImpl.this.m112484a(i11, iMessageEntity);
            }
            PendingResultImpl.this.f105006a.countDown();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.support.api.PendingResultImpl$c */
    public class C27828c implements DatagramTransport.InterfaceC27840a {

        /* renamed from: a */
        final /* synthetic */ HandlerC27829d f105015a;

        /* renamed from: b */
        final /* synthetic */ ResultCallback f105016b;

        public C27828c(HandlerC27829d handlerC27829d, ResultCallback resultCallback) {
            this.f105015a = handlerC27829d;
            this.f105016b = resultCallback;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.huawei.hms.support.api.transport.DatagramTransport.InterfaceC27840a
        /* renamed from: a */
        public void mo112488a(int i11, IMessageEntity iMessageEntity) {
            PendingResultImpl.this.m112484a(i11, iMessageEntity);
            this.f105015a.m112489a(this.f105016b, PendingResultImpl.this.f105007b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.huawei.hms.support.api.PendingResultImpl$d */
    public static class HandlerC27829d<R extends Result> extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC27829d(Looper looper) {
            super(looper);
        }

        /* renamed from: a */
        public void m112489a(ResultCallback<? super R> resultCallback, R r11) {
            sendMessage(obtainMessage(1, new Pair(resultCallback, r11)));
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: b */
        public void m112490b(ResultCallback<? super R> resultCallback, R r11) {
            resultCallback.onResult(r11);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (message.what == 1) {
                Pair pair = (Pair) message.obj;
                m112490b((ResultCallback) pair.first, (Result) pair.second);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public PendingResultImpl(ApiClient apiClient, String str, IMessageEntity iMessageEntity) {
        m112486a(apiClient, str, iMessageEntity, getResponseType(), 0);
    }

    @Override // com.huawei.hms.support.api.client.PendingResult
    public final R await() {
        HMSLog.m112536i("PendingResultImpl", "await");
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return (R) awaitOnAnyThread();
        }
        HMSLog.m112534e("PendingResultImpl", "await in main thread");
        throw new IllegalStateException("await must not be called on the UI thread");
    }

    @Override // com.huawei.hms.support.api.client.InnerPendingResult
    public final R awaitOnAnyThread() throws InterruptedException {
        HMSLog.m112536i("PendingResultImpl", "awaitOnAnyThread");
        WeakReference<ApiClient> weakReference = this.f105008c;
        if (weakReference == null) {
            HMSLog.m112534e("PendingResultImpl", "api is null");
            m112484a(CommonCode.ErrorCode.CLIENT_API_INVALID, (IMessageEntity) null);
            return this.f105007b;
        }
        ApiClient apiClient = weakReference.get();
        if (!checkApiClient(apiClient)) {
            HMSLog.m112534e("PendingResultImpl", "client invalid");
            m112484a(CommonCode.ErrorCode.CLIENT_API_INVALID, (IMessageEntity) null);
            return this.f105007b;
        }
        if (this.f105011f) {
            m112483a(0, 1);
        }
        this.transport.send(apiClient, new C27826a());
        try {
            this.f105006a.await();
        } catch (InterruptedException unused) {
            HMSLog.m112534e("PendingResultImpl", "await in anythread InterruptedException");
            m112484a(CommonCode.ErrorCode.INTERNAL_ERROR, (IMessageEntity) null);
        }
        return this.f105007b;
    }

    public boolean checkApiClient(ApiClient apiClient) {
        return true;
    }

    @Override // com.huawei.hms.support.api.client.PendingResult
    @Deprecated
    public boolean isCanceled() {
        return false;
    }

    public abstract R onComplete(T t11);

    @Override // com.huawei.hms.support.api.client.PendingResult
    public void setResultCallback(ResultCallback<R> resultCallback) {
        this.f105011f = !(resultCallback instanceof BaseAdapter.BaseRequestResultCallback);
        setResultCallback(Looper.getMainLooper(), resultCallback);
    }

    /* renamed from: a */
    private void m112486a(ApiClient apiClient, String str, IMessageEntity iMessageEntity, Class<T> cls, int i11) {
        HMSLog.m112536i("PendingResultImpl", "init uri:" + str);
        this.f105009d = str;
        if (apiClient == null) {
            HMSLog.m112534e("PendingResultImpl", "client is null");
            return;
        }
        this.f105008c = new WeakReference<>(apiClient);
        this.f105006a = new CountDownLatch(1);
        try {
            this.transport = (DatagramTransport) Class.forName(apiClient.getTransportName()).getConstructor(String.class, IMessageEntity.class, Class.class, Integer.TYPE).newInstance(str, iMessageEntity, cls, Integer.valueOf(i11));
        } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | InstantiationException | NoSuchMethodException | InvocationTargetException e11) {
            HMSLog.m112534e("PendingResultImpl", "gen transport error:" + e11.getMessage());
            throw new IllegalStateException("Instancing transport exception, " + e11.getMessage(), e11);
        }
    }

    public Class<T> getResponseType() {
        Type type;
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass != null && (type = ((ParameterizedType) genericSuperclass).getActualTypeArguments()[1]) != null) {
            return (Class) type;
        }
        return null;
    }

    public R onError(int i11) {
        Type type;
        Class<?> type2;
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass != null) {
            type = ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0];
        } else {
            type = null;
        }
        if (type != null) {
            type2 = GenericTypeReflector.getType(type);
        } else {
            type2 = null;
        }
        if (type2 != null) {
            try {
                R r11 = (R) type2.newInstance();
                this.f105007b = r11;
                r11.setStatus(new Status(i11));
            } catch (Exception e11) {
                HMSLog.m112534e("PendingResultImpl", "on Error:" + e11.getMessage());
                return null;
            }
        }
        return this.f105007b;
    }

    @Override // com.huawei.hms.support.api.client.PendingResult
    public final void setResultCallback(Looper looper, ResultCallback<R> resultCallback) {
        HMSLog.m112536i("PendingResultImpl", "setResultCallback");
        if (looper == null) {
            looper = Looper.myLooper();
        }
        HandlerC27829d handlerC27829d = new HandlerC27829d(looper);
        WeakReference<ApiClient> weakReference = this.f105008c;
        if (weakReference == null) {
            HMSLog.m112534e("PendingResultImpl", "api is null");
            m112484a(CommonCode.ErrorCode.CLIENT_API_INVALID, (IMessageEntity) null);
            return;
        }
        ApiClient apiClient = weakReference.get();
        if (!checkApiClient(apiClient)) {
            HMSLog.m112534e("PendingResultImpl", "client is invalid");
            m112484a(CommonCode.ErrorCode.CLIENT_API_INVALID, (IMessageEntity) null);
            handlerC27829d.m112489a(resultCallback, this.f105007b);
        } else {
            if (this.f105011f) {
                m112483a(0, 1);
            }
            this.transport.post(apiClient, new C27828c(handlerC27829d, resultCallback));
        }
    }

    @Override // com.huawei.hms.support.api.client.PendingResult
    public R await(long j11, TimeUnit timeUnit) {
        HMSLog.m112536i("PendingResultImpl", "await timeout:" + j11 + " unit:" + timeUnit.toString());
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return (R) awaitOnAnyThread(j11, timeUnit);
        }
        HMSLog.m112536i("PendingResultImpl", "await in main thread");
        throw new IllegalStateException("await must not be called on the UI thread");
    }

    public PendingResultImpl(ApiClient apiClient, String str, IMessageEntity iMessageEntity, Class<T> cls) {
        m112486a(apiClient, str, iMessageEntity, cls, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m112484a(int i11, IMessageEntity iMessageEntity) {
        Status status;
        HMSLog.m112536i("PendingResultImpl", "setResult:" + i11);
        Status commonStatus = iMessageEntity instanceof AbstractMessageEntity ? ((AbstractMessageEntity) iMessageEntity).getCommonStatus() : null;
        if (i11 == 0) {
            this.f105007b = (R) onComplete(iMessageEntity);
        } else {
            this.f105007b = (R) onError(i11);
        }
        if (this.f105011f) {
            m112483a(i11, 2);
        }
        R r11 = this.f105007b;
        if (r11 == null || (status = r11.getStatus()) == null || commonStatus == null) {
            return;
        }
        int statusCode = status.getStatusCode();
        String statusMessage = status.getStatusMessage();
        int statusCode2 = commonStatus.getStatusCode();
        String statusMessage2 = commonStatus.getStatusMessage();
        if (statusCode != statusCode2) {
            HMSLog.m112534e("PendingResultImpl", "rstStatus code (" + statusCode + ") is not equal commonStatus code (" + statusCode2 + ")");
            HMSLog.m112534e("PendingResultImpl", "rstStatus msg (" + statusMessage + ") is not equal commonStatus msg (" + statusMessage2 + ")");
            return;
        }
        if (!TextUtils.isEmpty(statusMessage) || TextUtils.isEmpty(statusMessage2)) {
            return;
        }
        HMSLog.m112536i("PendingResultImpl", "rstStatus msg (" + statusMessage + ") is not equal commonStatus msg (" + statusMessage2 + ")");
        this.f105007b.setStatus(new Status(statusCode, statusMessage2, status.getResolution()));
    }

    public PendingResultImpl(ApiClient apiClient, String str, IMessageEntity iMessageEntity, int i11) {
        m112486a(apiClient, str, iMessageEntity, getResponseType(), i11);
    }

    @Override // com.huawei.hms.support.api.client.PendingResult
    @Deprecated
    public void setResultCallback(ResultCallback<R> resultCallback, long j11, TimeUnit timeUnit) {
        setResultCallback(resultCallback);
    }

    @Override // com.huawei.hms.support.api.client.InnerPendingResult
    public final R awaitOnAnyThread(long j11, TimeUnit timeUnit) {
        HMSLog.m112536i("PendingResultImpl", "awaitOnAnyThread timeout:" + j11 + " unit:" + timeUnit.toString());
        WeakReference<ApiClient> weakReference = this.f105008c;
        if (weakReference == null) {
            HMSLog.m112534e("PendingResultImpl", "api is null");
            m112484a(CommonCode.ErrorCode.CLIENT_API_INVALID, (IMessageEntity) null);
            return this.f105007b;
        }
        ApiClient apiClient = weakReference.get();
        if (!checkApiClient(apiClient)) {
            HMSLog.m112534e("PendingResultImpl", "client invalid");
            m112484a(CommonCode.ErrorCode.CLIENT_API_INVALID, (IMessageEntity) null);
            return this.f105007b;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        if (this.f105011f) {
            m112483a(0, 1);
        }
        this.transport.post(apiClient, new C27827b(atomicBoolean));
        try {
            if (!this.f105006a.await(j11, timeUnit)) {
                atomicBoolean.set(true);
                m112484a(CommonCode.ErrorCode.EXECUTE_TIMEOUT, (IMessageEntity) null);
            }
        } catch (InterruptedException unused) {
            HMSLog.m112534e("PendingResultImpl", "awaitOnAnyThread InterruptedException");
            m112484a(CommonCode.ErrorCode.INTERNAL_ERROR, (IMessageEntity) null);
        }
        return this.f105007b;
    }

    @Override // com.huawei.hms.support.api.client.PendingResult
    @Deprecated
    public void cancel() {
    }

    /* renamed from: a */
    private void m112483a(int i11, int i12) {
        SubAppInfo subAppInfo;
        HMSLog.m112536i("PendingResultImpl", "biReportEvent ====== ");
        ApiClient apiClient = this.f105008c.get();
        if (apiClient != null && this.f105009d != null && !HiAnalyticsUtil.getInstance().hasError(apiClient.getContext())) {
            HashMap map = new HashMap();
            map.put("package", apiClient.getPackageName());
            map.put(HiAnalyticsConstant.HaKey.BI_KEY_BASE_VERSION, "6.11.0.302");
            if (i12 == 1) {
                map.put("direction", HiAnalyticsConstant.Direction.REQUEST);
            } else {
                map.put("direction", HiAnalyticsConstant.Direction.RESPONSE);
                map.put("result", String.valueOf(i11));
                R r11 = this.f105007b;
                if (r11 != null && r11.getStatus() != null) {
                    map.put(HiAnalyticsConstant.HaKey.BI_KEY_RESULT, String.valueOf(this.f105007b.getStatus().getStatusCode()));
                }
            }
            map.put("version", "0");
            String appId = Util.getAppId(apiClient.getContext());
            if (TextUtils.isEmpty(appId) && (subAppInfo = apiClient.getSubAppInfo()) != null) {
                appId = subAppInfo.getSubAppID();
            }
            map.put("appid", appId);
            if (TextUtils.isEmpty(this.f105010e)) {
                String id2 = TransactionIdCreater.getId(appId, this.f105009d);
                this.f105010e = id2;
                map.put(HiAnalyticsConstant.HaKey.BI_KEY_TRANSID, id2);
            } else {
                map.put(HiAnalyticsConstant.HaKey.BI_KEY_TRANSID, this.f105010e);
                this.f105010e = null;
            }
            String[] strArrSplit = this.f105009d.split("\\.");
            if (strArrSplit.length >= 2) {
                map.put("service", strArrSplit[0]);
                map.put("apiName", strArrSplit[1]);
            }
            map.put("callTime", String.valueOf(System.currentTimeMillis()));
            map.put(HiAnalyticsConstant.HaKey.BI_KEY_PHONETYPE, Util.getSystemProperties("ro.logsystem.usertype", ""));
            HiAnalyticsUtil.getInstance().onEvent(apiClient.getContext(), HiAnalyticsConstant.HMS_SDK_BASE_CALL_AIDL, map);
            return;
        }
        HMSLog.m112534e("PendingResultImpl", "<biReportEvent> has some error.");
    }
}
