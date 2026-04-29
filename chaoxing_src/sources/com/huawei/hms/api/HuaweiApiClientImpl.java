package com.huawei.hms.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.text.TextUtils;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.huawei.hms.api.Api;
import com.huawei.hms.api.HuaweiApiClient;
import com.huawei.hms.common.api.ConnectionPostProcessor;
import com.huawei.hms.common.internal.AutoLifecycleFragment;
import com.huawei.hms.core.aidl.CodecLookup;
import com.huawei.hms.core.aidl.DataBuffer;
import com.huawei.hms.core.aidl.IAIDLCallback;
import com.huawei.hms.core.aidl.IAIDLInvoke;
import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.core.aidl.MessageCodec;
import com.huawei.hms.core.aidl.RequestHeader;
import com.huawei.hms.core.aidl.ResponseHeader;
import com.huawei.hms.support.api.PendingResultImpl;
import com.huawei.hms.support.api.ResolveResult;
import com.huawei.hms.support.api.client.ApiClient;
import com.huawei.hms.support.api.client.BundleResult;
import com.huawei.hms.support.api.client.InnerApiClient;
import com.huawei.hms.support.api.client.PendingResult;
import com.huawei.hms.support.api.client.ResultCallback;
import com.huawei.hms.support.api.client.Status;
import com.huawei.hms.support.api.client.SubAppInfo;
import com.huawei.hms.support.api.core.ConnectService;
import com.huawei.hms.support.api.entity.auth.PermissionInfo;
import com.huawei.hms.support.api.entity.auth.Scope;
import com.huawei.hms.support.api.entity.core.CheckConnectInfo;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.huawei.hms.support.api.entity.core.ConnectInfo;
import com.huawei.hms.support.api.entity.core.ConnectResp;
import com.huawei.hms.support.api.entity.core.DisconnectInfo;
import com.huawei.hms.support.api.entity.core.DisconnectResp;
import com.huawei.hms.support.api.entity.core.JosGetNoticeResp;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.Checker;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.PackageManagerHelper;
import com.huawei.hms.utils.UIUtil;
import com.huawei.hms.utils.Util;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class HuaweiApiClientImpl extends HuaweiApiClient implements InnerApiClient, ServiceConnection {

    /* renamed from: A */
    private static final Object f102674A = new Object();

    /* renamed from: B */
    private static final Object f102675B = new Object();
    public static final String DEFAULT_ACCOUNT = "<<default account>>";
    public static final int SIGN_IN_MODE_OPTIONAL = 2;
    public static final int SIGN_IN_MODE_REQUIRED = 1;

    /* renamed from: b */
    private final Context f102677b;

    /* renamed from: c */
    private final String f102678c;

    /* renamed from: d */
    private String f102679d;

    /* renamed from: e */
    private String f102680e;

    /* renamed from: f */
    private volatile IAIDLInvoke f102681f;

    /* renamed from: g */
    private String f102682g;

    /* renamed from: h */
    private WeakReference<Activity> f102683h;

    /* renamed from: i */
    private WeakReference<Activity> f102684i;

    /* renamed from: l */
    private List<Scope> f102687l;

    /* renamed from: m */
    private List<PermissionInfo> f102688m;

    /* renamed from: n */
    private Map<Api<?>, Api.ApiOptions> f102689n;

    /* renamed from: o */
    private SubAppInfo f102690o;

    /* renamed from: s */
    private final ReentrantLock f102694s;

    /* renamed from: t */
    private final Condition f102695t;

    /* renamed from: u */
    private ConnectionResult f102696u;

    /* renamed from: v */
    private HuaweiApiClient.ConnectionCallbacks f102697v;

    /* renamed from: w */
    private HuaweiApiClient.OnConnectionFailedListener f102698w;

    /* renamed from: x */
    private Handler f102699x;

    /* renamed from: y */
    private Handler f102700y;

    /* renamed from: z */
    private CheckUpdatelistener f102701z;

    /* renamed from: a */
    private int f102676a = -1;

    /* renamed from: j */
    private boolean f102685j = false;

    /* renamed from: k */
    private AtomicInteger f102686k = new AtomicInteger(1);

    /* renamed from: p */
    private long f102691p = 0;

    /* renamed from: q */
    private int f102692q = 0;

    /* renamed from: r */
    private final Object f102693r = new Object();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.api.HuaweiApiClientImpl$a */
    public class C27265a implements Handler.Callback {
        public C27265a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message == null || message.what != 2) {
                return false;
            }
            HMSLog.m112534e("HuaweiApiClientImpl", "In connect, bind core service time out");
            if (HuaweiApiClientImpl.this.f102686k.get() == 5) {
                HuaweiApiClientImpl.this.m109602c(1);
                HuaweiApiClientImpl.this.m109595b();
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.api.HuaweiApiClientImpl$b */
    public class C27266b implements Handler.Callback {
        public C27266b() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message == null || message.what != 3) {
                return false;
            }
            HMSLog.m112534e("HuaweiApiClientImpl", "In connect, process time out");
            if (HuaweiApiClientImpl.this.f102686k.get() == 2) {
                HuaweiApiClientImpl.this.m109602c(1);
                HuaweiApiClientImpl.this.m109595b();
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.huawei.hms.api.HuaweiApiClientImpl$c */
    public class BinderC27267c extends IAIDLCallback.Stub {

        /* renamed from: a */
        final /* synthetic */ ResultCallback f102704a;

        public BinderC27267c(ResultCallback resultCallback) {
            this.f102704a = resultCallback;
        }

        @Override // com.huawei.hms.core.aidl.IAIDLCallback
        public void call(DataBuffer dataBuffer) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (dataBuffer != null) {
                MessageCodec messageCodecFind = CodecLookup.find(dataBuffer.getProtocol());
                ResponseHeader responseHeader = new ResponseHeader();
                messageCodecFind.decode(dataBuffer.header, responseHeader);
                BundleResult bundleResult = new BundleResult(responseHeader.getStatusCode(), dataBuffer.getBody());
                HMSLog.m112536i("HuaweiApiClientImpl", "Exit asyncRequest onResult");
                this.f102704a.onResult(bundleResult);
            } else {
                HMSLog.m112536i("HuaweiApiClientImpl", "Exit asyncRequest onResult -1");
                this.f102704a.onResult(new BundleResult(-1, null));
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.api.HuaweiApiClientImpl$d */
    public static class C27268d extends PendingResultImpl<Status, IMessageEntity> {
        @Override // com.huawei.hms.support.api.PendingResultImpl
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Status onComplete(IMessageEntity iMessageEntity) {
            return new Status(0);
        }

        public C27268d(ApiClient apiClient, String str, IMessageEntity iMessageEntity) {
            super(apiClient, str, iMessageEntity);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.api.HuaweiApiClientImpl$e */
    public class C27269e implements ResultCallback<ResolveResult<ConnectResp>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.huawei.hms.api.HuaweiApiClientImpl$e$a */
        public class a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ ResolveResult f102707a;
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a(ResolveResult resolveResult) {
                this.f102707a = resolveResult;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                HuaweiApiClientImpl.this.m109593a((ResolveResult<ConnectResp>) this.f102707a);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        private C27269e() {
        }

        public /* synthetic */ C27269e(HuaweiApiClientImpl huaweiApiClientImpl, C27265a c27265a) {
            this();
        }

        @Override // com.huawei.hms.support.api.client.ResultCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(ResolveResult<ConnectResp> resolveResult) {
            new Handler(Looper.getMainLooper()).post(new a(resolveResult));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.api.HuaweiApiClientImpl$f */
    public class C27270f implements ResultCallback<ResolveResult<DisconnectResp>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.huawei.hms.api.HuaweiApiClientImpl$f$a */
        public class a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ ResolveResult f102710a;
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a(ResolveResult resolveResult) {
                this.f102710a = resolveResult;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                HuaweiApiClientImpl.this.m109599b((ResolveResult<DisconnectResp>) this.f102710a);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        private C27270f() {
        }

        public /* synthetic */ C27270f(HuaweiApiClientImpl huaweiApiClientImpl, C27265a c27265a) {
            this();
        }

        @Override // com.huawei.hms.support.api.client.ResultCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(ResolveResult<DisconnectResp> resolveResult) {
            new Handler(Looper.getMainLooper()).post(new a(resolveResult));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.api.HuaweiApiClientImpl$g */
    public class C27271g implements ResultCallback<ResolveResult<JosGetNoticeResp>> {
        private C27271g() {
        }

        public /* synthetic */ C27271g(HuaweiApiClientImpl huaweiApiClientImpl, C27265a c27265a) {
            this();
        }

        @Override // com.huawei.hms.support.api.client.ResultCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(ResolveResult<JosGetNoticeResp> resolveResult) {
            JosGetNoticeResp value;
            Intent noticeIntent;
            if (resolveResult == null || !resolveResult.getStatus().isSuccess() || (noticeIntent = (value = resolveResult.getValue()).getNoticeIntent()) == null || value.getStatusCode() != 0) {
                return;
            }
            HMSLog.m112536i("HuaweiApiClientImpl", "get notice has intent.");
            Activity validActivity = Util.getValidActivity((Activity) HuaweiApiClientImpl.this.f102683h.get(), HuaweiApiClientImpl.this.getTopActivity());
            if (validActivity == null) {
                HMSLog.m112534e("HuaweiApiClientImpl", "showNotice no valid activity!");
            } else {
                HuaweiApiClientImpl.this.f102685j = true;
                validActivity.startActivity(noticeIntent);
            }
        }
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void connect(Activity activity) {
        HMSLog.m112536i("HuaweiApiClientImpl", "====== HMSSDK version: 61100302 ======");
        int i11 = this.f102686k.get();
        HMSLog.m112536i("HuaweiApiClientImpl", "Enter connect, Connection Status: " + i11);
        if (i11 == 3 || i11 == 5 || i11 == 2 || i11 == 4) {
            return;
        }
        if (activity != null) {
            this.f102683h = new WeakReference<>(activity);
            this.f102684i = new WeakReference<>(activity);
        }
        this.f102679d = TextUtils.isEmpty(this.f102678c) ? Util.getAppId(this.f102677b) : this.f102678c;
        int iM109605e = m109605e();
        HMSLog.m112536i("HuaweiApiClientImpl", "connect minVersion:" + iM109605e);
        HuaweiApiAvailability.setServicesVersionCode(iM109605e);
        int iIsHuaweiMobileServicesAvailable = HuaweiMobileServicesUtil.isHuaweiMobileServicesAvailable(this.f102677b, iM109605e);
        HMSLog.m112536i("HuaweiApiClientImpl", "In connect, isHuaweiMobileServicesAvailable result: " + iIsHuaweiMobileServicesAvailable);
        this.f102692q = HMSPackageManager.getInstance(this.f102677b).getHmsMultiServiceVersion();
        if (iIsHuaweiMobileServicesAvailable != 0) {
            if (this.f102698w != null) {
                m109596b(iIsHuaweiMobileServicesAvailable);
                return;
            }
            return;
        }
        m109602c(5);
        if (this.f102681f == null) {
            m109589a();
            return;
        }
        m109602c(2);
        m109610j();
        m109609i();
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public ConnectionResult holdUpConnect() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException("blockingConnect must not be called on the UI thread");
        }
        this.f102694s.lock();
        try {
            connect((Activity) null);
            while (isConnecting()) {
                this.f102695t.await();
            }
            if (isConnected()) {
                this.f102696u = null;
                return new ConnectionResult(0, (PendingIntent) null);
            }
            ConnectionResult connectionResult = this.f102696u;
            return connectionResult != null ? connectionResult : new ConnectionResult(13, (PendingIntent) null);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return new ConnectionResult(15, (PendingIntent) null);
        } finally {
            this.f102694s.unlock();
        }
    }

    public void resetListener() {
        this.f102701z = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m109602c(int i11) {
        this.f102686k.set(i11);
        if (i11 == 1 || i11 == 3 || i11 == 2) {
            this.f102694s.lock();
            try {
                this.f102695t.signalAll();
            } finally {
                this.f102694s.unlock();
            }
        }
    }

    /* renamed from: d */
    private DisconnectInfo m109604d() {
        ArrayList arrayList = new ArrayList();
        Map<Api<?>, Api.ApiOptions> map = this.f102689n;
        if (map != null) {
            Iterator<Api<?>> it = map.keySet().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getApiName());
            }
        }
        return new DisconnectInfo(this.f102687l, arrayList);
    }

    /* renamed from: e */
    private int m109605e() {
        int hmsVersion = Util.getHmsVersion(this.f102677b);
        if (hmsVersion != 0 && hmsVersion >= 20503000) {
            return hmsVersion;
        }
        int iM109606f = m109606f();
        if (m109607g()) {
            if (iM109606f < 20503000) {
                return 20503000;
            }
        } else if (iM109606f < 20600000) {
            return 20600000;
        }
        return iM109606f;
    }

    /* renamed from: g */
    private boolean m109607g() {
        Map<Api<?>, Api.ApiOptions> map = this.f102689n;
        if (map == null) {
            return false;
        }
        Iterator<Api<?>> it = map.keySet().iterator();
        while (it.hasNext()) {
            if (HuaweiApiAvailability.HMS_API_NAME_GAME.equals(it.next().getApiName())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: h */
    private void m109608h() {
        Handler handler = this.f102699x;
        if (handler != null) {
            handler.removeMessages(2);
        } else {
            this.f102699x = new Handler(Looper.getMainLooper(), new C27265a());
        }
        this.f102699x.sendEmptyMessageDelayed(2, 5000L);
    }

    /* renamed from: i */
    private void m109609i() {
        synchronized (f102675B) {
            try {
                Handler handler = this.f102700y;
                if (handler != null) {
                    handler.removeMessages(3);
                } else {
                    this.f102700y = new Handler(Looper.getMainLooper(), new C27266b());
                }
                HMSLog.m112531d("HuaweiApiClientImpl", "sendEmptyMessageDelayed for onConnectionResult 3 seconds. the result is : " + this.f102700y.sendEmptyMessageDelayed(3, 3000L));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: j */
    private void m109610j() {
        HMSLog.m112536i("HuaweiApiClientImpl", "Enter sendConnectApiServceRequest.");
        ConnectService.connect(this, m109600c()).setResultCallback(new C27269e(this, null));
    }

    /* renamed from: l */
    private void m109612l() {
        HMSLog.m112536i("HuaweiApiClientImpl", "Enter sendForceConnectApiServceRequest.");
        ConnectService.forceConnect(this, m109600c()).setResultCallback(new C27269e(this, null));
    }

    /* renamed from: m */
    private void m109613m() {
        if (this.f102685j) {
            HMSLog.m112536i("HuaweiApiClientImpl", "Connect notice has been shown.");
        } else if (HuaweiApiAvailability.getInstance().isHuaweiMobileNoticeAvailable(this.f102677b) == 0) {
            ConnectService.getNotice(this, 0, "6.11.0.302").setResultCallback(new C27271g(this, null));
        }
    }

    /* renamed from: n */
    private void m109614n() {
        Util.unBindServiceCatchException(this.f102677b, this);
        this.f102681f = null;
    }

    public int asyncRequest(Bundle bundle, String str, int i11, ResultCallback<BundleResult> resultCallback) {
        HMSLog.m112536i("HuaweiApiClientImpl", "Enter asyncRequest.");
        if (resultCallback == null || str == null || bundle == null) {
            HMSLog.m112534e("HuaweiApiClientImpl", "arguments is invalid.");
            return CommonCode.ErrorCode.ARGUMENTS_INVALID;
        }
        if (!innerIsConnected()) {
            HMSLog.m112534e("HuaweiApiClientImpl", "client is unConnect.");
            return CommonCode.ErrorCode.CLIENT_API_INVALID;
        }
        DataBuffer dataBuffer = new DataBuffer(str, i11);
        MessageCodec messageCodecFind = CodecLookup.find(dataBuffer.getProtocol());
        dataBuffer.addBody(bundle);
        RequestHeader requestHeader = new RequestHeader(getAppID(), getPackageName(), 61100302, getSessionId());
        requestHeader.setApiNameList(getApiNameList());
        dataBuffer.header = messageCodecFind.encode(requestHeader, new Bundle());
        try {
            getService().asyncCall(dataBuffer, new BinderC27267c(resultCallback));
            return 0;
        } catch (RemoteException e11) {
            HMSLog.m112534e("HuaweiApiClientImpl", "remote exception:" + e11.getMessage());
            return CommonCode.ErrorCode.INTERNAL_ERROR;
        }
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void checkUpdate(Activity activity, CheckUpdatelistener checkUpdatelistener) throws IllegalAccessException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        if (checkUpdatelistener == null) {
            HMSLog.m112534e("HuaweiApiClientImpl", "listener is null!");
            return;
        }
        if (activity == null || activity.isFinishing()) {
            HMSLog.m112534e("HuaweiApiClientImpl", "checkUpdate, activity is illegal: " + activity);
            checkUpdatelistener.onResult(-1);
            return;
        }
        this.f102701z = checkUpdatelistener;
        try {
            Class<?> cls = Class.forName("com.huawei.hms.update.manager.CheckUpdateLegacy");
            cls.getMethod("initCheckUpdateCallBack", Object.class, Activity.class).invoke(cls.getDeclaredConstructor(null).newInstance(null), this, activity);
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | IllegalArgumentException | InstantiationException | NoSuchMethodException | InvocationTargetException e11) {
            HMSLog.m112534e("HuaweiApiClientImpl", "invoke CheckUpdateLegacy.initCheckUpdateCallBack fail. " + e11.getMessage());
            checkUpdatelistener.onResult(-1);
        }
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void connectForeground() {
        HMSLog.m112536i("HuaweiApiClientImpl", "====== HMSSDK version: 61100302 ======");
        int i11 = this.f102686k.get();
        HMSLog.m112536i("HuaweiApiClientImpl", "Enter forceConnect, Connection Status: " + i11);
        if (i11 == 3 || i11 == 5 || i11 == 2 || i11 == 4) {
            return;
        }
        this.f102679d = TextUtils.isEmpty(this.f102678c) ? Util.getAppId(this.f102677b) : this.f102678c;
        m109612l();
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void disableLifeCycleManagement(Activity activity) {
        if (this.f102676a < 0) {
            throw new IllegalStateException("disableLifeCycleManagement failed");
        }
        AutoLifecycleFragment.getInstance(activity).stopAutoManage(this.f102676a);
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public PendingResult<Status> discardAndReconnect() {
        return new C27268d(this, null, null);
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void disconnect() {
        int i11 = this.f102686k.get();
        HMSLog.m112536i("HuaweiApiClientImpl", "Enter disconnect, Connection Status: " + i11);
        if (i11 == 2) {
            m109602c(4);
            return;
        }
        if (i11 == 3) {
            m109602c(4);
            m109611k();
        } else {
            if (i11 != 5) {
                return;
            }
            m109590a(2);
            m109602c(4);
        }
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public Map<Api<?>, Api.ApiOptions> getApiMap() {
        return this.f102689n;
    }

    @Override // com.huawei.hms.support.api.client.AidlApiClient
    public List<String> getApiNameList() {
        ArrayList arrayList = new ArrayList();
        Map<Api<?>, Api.ApiOptions> map = this.f102689n;
        if (map != null) {
            Iterator<Api<?>> it = map.keySet().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getApiName());
            }
        }
        return arrayList;
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getAppID() {
        return this.f102679d;
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public Context getContext() {
        return this.f102677b;
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getCpID() {
        return this.f102680e;
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getPackageName() {
        return this.f102677b.getPackageName();
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public List<PermissionInfo> getPermissionInfos() {
        return this.f102688m;
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public List<Scope> getScopes() {
        return this.f102687l;
    }

    @Override // com.huawei.hms.support.api.client.AidlApiClient
    public IAIDLInvoke getService() {
        return this.f102681f;
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getSessionId() {
        return this.f102682g;
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public final SubAppInfo getSubAppInfo() {
        return this.f102690o;
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public Activity getTopActivity() {
        WeakReference<Activity> weakReference = this.f102684i;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getTransportName() {
        return IPCTransport.class.getName();
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public boolean hasConnectionFailureListener(HuaweiApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        Checker.checkNonNull(onConnectionFailedListener, "onConnectionFailedListener should not be null");
        synchronized (this.f102693r) {
            try {
                return this.f102698w == onConnectionFailedListener;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public boolean hasConnectionSuccessListener(HuaweiApiClient.ConnectionCallbacks connectionCallbacks) {
        Checker.checkNonNull(connectionCallbacks, "connectionCallbacksListener should not be null");
        synchronized (this.f102693r) {
            try {
                return this.f102697v == connectionCallbacks;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.huawei.hms.support.api.client.InnerApiClient
    public boolean innerIsConnected() {
        return this.f102686k.get() == 3 || this.f102686k.get() == 4;
    }

    @Override // com.huawei.hms.api.HuaweiApiClient, com.huawei.hms.support.api.client.ApiClient
    public boolean isConnected() {
        if (this.f102692q == 0) {
            this.f102692q = HMSPackageManager.getInstance(this.f102677b).getHmsMultiServiceVersion();
        }
        if (this.f102692q >= 20504000) {
            return innerIsConnected();
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f102691p;
        if (jCurrentTimeMillis > 0 && jCurrentTimeMillis < 300000) {
            return innerIsConnected();
        }
        if (!innerIsConnected()) {
            return false;
        }
        Status status = ((ResolveResult) ConnectService.checkconnect(this, new CheckConnectInfo()).awaitOnAnyThread(C23470c.f86893b, TimeUnit.MILLISECONDS)).getStatus();
        if (status.isSuccess()) {
            this.f102691p = System.currentTimeMillis();
            return true;
        }
        int statusCode = status.getStatusCode();
        HMSLog.m112536i("HuaweiApiClientImpl", "isConnected is false, statuscode:" + statusCode);
        if (statusCode == 907135004) {
            return false;
        }
        m109614n();
        m109602c(1);
        this.f102691p = System.currentTimeMillis();
        return false;
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public boolean isConnecting() {
        int i11 = this.f102686k.get();
        return i11 == 2 || i11 == 5;
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void onPause(Activity activity) {
        HMSLog.m112536i("HuaweiApiClientImpl", "onPause");
    }

    public void onResult(int i11) {
        this.f102701z.onResult(i11);
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void onResume(Activity activity) {
        if (activity != null) {
            HMSLog.m112536i("HuaweiApiClientImpl", "onResume");
            this.f102684i = new WeakReference<>(activity);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        HMSLog.m112536i("HuaweiApiClientImpl", "HuaweiApiClientImpl Enter onServiceConnected.");
        m109590a(2);
        this.f102681f = IAIDLInvoke.Stub.asInterface(iBinder);
        if (this.f102681f != null) {
            if (this.f102686k.get() == 5) {
                m109602c(2);
                m109610j();
                m109609i();
                return;
            } else {
                if (this.f102686k.get() != 3) {
                    m109614n();
                    return;
                }
                return;
            }
        }
        HMSLog.m112534e("HuaweiApiClientImpl", "In onServiceConnected, mCoreService must not be null.");
        m109614n();
        m109602c(1);
        if (this.f102698w != null) {
            WeakReference<Activity> weakReference = this.f102683h;
            ConnectionResult connectionResult = new ConnectionResult(10, (weakReference == null || weakReference.get() == null) ? null : HuaweiApiAvailability.getInstance().getResolveErrorPendingIntent(this.f102683h.get(), 10));
            this.f102698w.onConnectionFailed(connectionResult);
            this.f102696u = connectionResult;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        HMSLog.m112536i("HuaweiApiClientImpl", "Enter onServiceDisconnected.");
        this.f102681f = null;
        m109602c(1);
        HuaweiApiClient.ConnectionCallbacks connectionCallbacks = this.f102697v;
        if (connectionCallbacks != null) {
            connectionCallbacks.onConnectionSuspended(1);
        }
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void removeConnectionFailureListener(HuaweiApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        Checker.checkNonNull(onConnectionFailedListener, "onConnectionFailedListener should not be null");
        synchronized (this.f102693r) {
            try {
                if (this.f102698w != onConnectionFailedListener) {
                    HMSLog.m112537w("HuaweiApiClientImpl", "unregisterConnectionFailedListener: this onConnectionFailedListener has not been registered");
                } else {
                    this.f102698w = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void removeConnectionSuccessListener(HuaweiApiClient.ConnectionCallbacks connectionCallbacks) {
        Checker.checkNonNull(connectionCallbacks, "connectionCallbacksListener should not be null");
        synchronized (this.f102693r) {
            try {
                if (this.f102697v != connectionCallbacks) {
                    HMSLog.m112537w("HuaweiApiClientImpl", "unregisterConnectionCallback: this connectionCallbacksListener has not been registered");
                } else {
                    this.f102697v = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void setApiMap(Map<Api<?>, Api.ApiOptions> map) {
        this.f102689n = map;
    }

    public void setAutoLifecycleClientId(int i11) {
        this.f102676a = i11;
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void setConnectionCallbacks(HuaweiApiClient.ConnectionCallbacks connectionCallbacks) {
        this.f102697v = connectionCallbacks;
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void setConnectionFailedListener(HuaweiApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        this.f102698w = onConnectionFailedListener;
    }

    public void setHasShowNotice(boolean z11) {
        this.f102685j = z11;
    }

    public void setPermissionInfos(List<PermissionInfo> list) {
        this.f102688m = list;
    }

    public void setScopes(List<Scope> list) {
        this.f102687l = list;
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public boolean setSubAppInfo(SubAppInfo subAppInfo) {
        HMSLog.m112536i("HuaweiApiClientImpl", "Enter setSubAppInfo");
        if (subAppInfo == null) {
            HMSLog.m112534e("HuaweiApiClientImpl", "subAppInfo is null");
            return false;
        }
        String subAppID = subAppInfo.getSubAppID();
        if (TextUtils.isEmpty(subAppID)) {
            HMSLog.m112534e("HuaweiApiClientImpl", "subAppId is empty");
            return false;
        }
        if (subAppID.equals(TextUtils.isEmpty(this.f102678c) ? Util.getAppId(this.f102677b) : this.f102678c)) {
            HMSLog.m112534e("HuaweiApiClientImpl", "subAppId is host appid");
            return false;
        }
        this.f102690o = new SubAppInfo(subAppInfo);
        return true;
    }

    public HuaweiApiClientImpl(Context context) {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f102694s = reentrantLock;
        this.f102695t = reentrantLock.newCondition();
        this.f102699x = null;
        this.f102700y = null;
        this.f102701z = null;
        this.f102677b = context;
        String appId = Util.getAppId(context);
        this.f102678c = appId;
        this.f102679d = appId;
        this.f102680e = Util.getCpId(context);
    }

    /* renamed from: b */
    private void m109596b(int i11) {
        PendingIntent resolveErrorPendingIntent;
        WeakReference<Activity> weakReference = this.f102683h;
        if (weakReference == null || weakReference.get() == null) {
            resolveErrorPendingIntent = null;
        } else {
            resolveErrorPendingIntent = HuaweiApiAvailability.getInstance().getResolveErrorPendingIntent(this.f102683h.get(), i11);
            HMSLog.m112536i("HuaweiApiClientImpl", "connect 2.0 fail: " + i11);
        }
        ConnectionResult connectionResult = new ConnectionResult(i11, resolveErrorPendingIntent);
        this.f102698w.onConnectionFailed(connectionResult);
        this.f102696u = connectionResult;
    }

    /* renamed from: f */
    private int m109606f() {
        Integer num;
        int iIntValue;
        Map<Api<?>, Api.ApiOptions> apiMap = getApiMap();
        int i11 = 0;
        if (apiMap == null) {
            return 0;
        }
        Iterator<Api<?>> it = apiMap.keySet().iterator();
        while (it.hasNext()) {
            String apiName = it.next().getApiName();
            if (!TextUtils.isEmpty(apiName) && (num = HuaweiApiAvailability.getApiMap().get(apiName)) != null && (iIntValue = num.intValue()) > i11) {
                i11 = iIntValue;
            }
        }
        return i11;
    }

    /* renamed from: k */
    private void m109611k() {
        ConnectService.disconnect(this, m109604d()).setResultCallback(new C27270f(this, null));
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public ConnectionResult getConnectionResult(Api<?> api) {
        if (isConnected()) {
            this.f102696u = null;
            return new ConnectionResult(0, (PendingIntent) null);
        }
        ConnectionResult connectionResult = this.f102696u;
        if (connectionResult != null) {
            return connectionResult;
        }
        return new ConnectionResult(13, (PendingIntent) null);
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public boolean hasConnectedApi(Api<?> api) {
        return isConnected();
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void reconnect() {
        disconnect();
        connect((Activity) null);
    }

    /* renamed from: a */
    private void m109589a() {
        Intent intent = new Intent(HMSPackageManager.getInstance(this.f102677b).getServiceAction());
        HMSPackageManager.getInstance(this.f102677b).refreshForMultiService();
        try {
            String hMSPackageNameForMultiService = HMSPackageManager.getInstance(this.f102677b).getHMSPackageNameForMultiService();
            if (TextUtils.isEmpty(hMSPackageNameForMultiService)) {
                HMSLog.m112534e("HuaweiApiClientImpl", "servicePackageName is empty, Service is invalid, bind core service fail.");
                m109602c(1);
                m109595b();
                return;
            }
            intent.setPackage(hMSPackageNameForMultiService);
            synchronized (f102674A) {
                try {
                    if (this.f102677b.bindService(intent, this, 1)) {
                        m109608h();
                        return;
                    }
                    m109602c(1);
                    HMSLog.m112534e("HuaweiApiClientImpl", "In connect, bind core service fail");
                    m109595b();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (IllegalArgumentException unused) {
            HMSLog.m112534e("HuaweiApiClientImpl", "IllegalArgumentException when bindCoreService intent.setPackage");
            m109602c(1);
            HMSLog.m112534e("HuaweiApiClientImpl", "In connect, bind core service fail");
            m109595b();
        }
    }

    /* renamed from: c */
    private ConnectInfo m109600c() throws PackageManager.NameNotFoundException {
        String packageSignature = new PackageManagerHelper(this.f102677b).getPackageSignature(this.f102677b.getPackageName());
        if (packageSignature == null) {
            packageSignature = "";
        }
        SubAppInfo subAppInfo = this.f102690o;
        return new ConnectInfo(getApiNameList(), this.f102687l, packageSignature, subAppInfo == null ? null : subAppInfo.getSubAppID());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m109595b() {
        m109614n();
        if (this.f102698w != null) {
            int i11 = UIUtil.isBackground(this.f102677b) ? 7 : 6;
            WeakReference<Activity> weakReference = this.f102683h;
            ConnectionResult connectionResult = new ConnectionResult(i11, (weakReference == null || weakReference.get() == null) ? null : HuaweiApiAvailability.getInstance().getResolveErrorPendingIntent(this.f102683h.get(), i11));
            this.f102698w.onConnectionFailed(connectionResult);
            this.f102696u = connectionResult;
        }
    }

    /* renamed from: c */
    private void m109603c(ResolveResult<ConnectResp> resolveResult) {
        if (resolveResult.getValue() != null) {
            ProtocolNegotiate.getInstance().negotiate(resolveResult.getValue().protocolVersion);
        }
        m109602c(3);
        this.f102696u = null;
        HuaweiApiClient.ConnectionCallbacks connectionCallbacks = this.f102697v;
        if (connectionCallbacks != null) {
            connectionCallbacks.onConnected();
        }
        if (this.f102683h != null) {
            m109613m();
        }
        for (Map.Entry<Api<?>, Api.ApiOptions> entry : getApiMap().entrySet()) {
            if (entry.getKey().getmConnetctPostList() != null && !entry.getKey().getmConnetctPostList().isEmpty()) {
                HMSLog.m112536i("HuaweiApiClientImpl", "Enter onConnectionResult, get the ConnetctPostList ");
                for (ConnectionPostProcessor connectionPostProcessor : entry.getKey().getmConnetctPostList()) {
                    HMSLog.m112536i("HuaweiApiClientImpl", "Enter onConnectionResult, processor.run");
                    connectionPostProcessor.run(this, this.f102683h);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m109599b(ResolveResult<DisconnectResp> resolveResult) {
        HMSLog.m112536i("HuaweiApiClientImpl", "Enter onDisconnectionResult, disconnect from server result: " + resolveResult.getStatus().getStatusCode());
        m109614n();
        m109602c(1);
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public ConnectionResult holdUpConnect(long j11, TimeUnit timeUnit) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            this.f102694s.lock();
            try {
                connect((Activity) null);
                long nanos = timeUnit.toNanos(j11);
                while (isConnecting()) {
                    if (nanos <= 0) {
                        disconnect();
                        return new ConnectionResult(14, (PendingIntent) null);
                    }
                    nanos = this.f102695t.awaitNanos(nanos);
                }
                if (isConnected()) {
                    this.f102696u = null;
                    return new ConnectionResult(0, (PendingIntent) null);
                }
                ConnectionResult connectionResult = this.f102696u;
                return connectionResult != null ? connectionResult : new ConnectionResult(13, (PendingIntent) null);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return new ConnectionResult(15, (PendingIntent) null);
            } finally {
                this.f102694s.unlock();
            }
        }
        throw new IllegalStateException("blockingConnect must not be called on the UI thread");
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void connect(int i11) {
        connect((Activity) null);
    }

    /* renamed from: a */
    private void m109590a(int i11) {
        if (i11 == 2) {
            synchronized (f102674A) {
                try {
                    Handler handler = this.f102699x;
                    if (handler != null) {
                        handler.removeMessages(i11);
                        this.f102699x = null;
                    }
                } finally {
                }
            }
        }
        if (i11 == 3) {
            synchronized (f102675B) {
                try {
                    Handler handler2 = this.f102700y;
                    if (handler2 != null) {
                        handler2.removeMessages(i11);
                        this.f102700y = null;
                    }
                } finally {
                }
            }
        }
        synchronized (f102674A) {
            try {
                Handler handler3 = this.f102699x;
                if (handler3 != null) {
                    handler3.removeMessages(2);
                    this.f102699x = null;
                }
            } finally {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m109593a(ResolveResult<ConnectResp> resolveResult) {
        HMSLog.m112536i("HuaweiApiClientImpl", "Enter onConnectionResult");
        if (this.f102681f != null && this.f102686k.get() == 2) {
            m109590a(3);
            ConnectResp value = resolveResult.getValue();
            if (value != null) {
                this.f102682g = value.sessionId;
            }
            SubAppInfo subAppInfo = this.f102690o;
            PendingIntent resolveErrorPendingIntent = null;
            String subAppID = subAppInfo == null ? null : subAppInfo.getSubAppID();
            if (!TextUtils.isEmpty(subAppID)) {
                this.f102679d = subAppID;
            }
            int statusCode = resolveResult.getStatus().getStatusCode();
            HMSLog.m112536i("HuaweiApiClientImpl", "Enter onConnectionResult, connect to server result: " + statusCode);
            if (Status.SUCCESS.equals(resolveResult.getStatus())) {
                m109603c(resolveResult);
                return;
            }
            if (resolveResult.getStatus() != null && resolveResult.getStatus().getStatusCode() == 1001) {
                m109614n();
                m109602c(1);
                HuaweiApiClient.ConnectionCallbacks connectionCallbacks = this.f102697v;
                if (connectionCallbacks != null) {
                    connectionCallbacks.onConnectionSuspended(3);
                    return;
                }
                return;
            }
            m109614n();
            m109602c(1);
            if (this.f102698w != null) {
                WeakReference<Activity> weakReference = this.f102683h;
                if (weakReference != null && weakReference.get() != null) {
                    resolveErrorPendingIntent = HuaweiApiAvailability.getInstance().getResolveErrorPendingIntent(this.f102683h.get(), statusCode);
                }
                ConnectionResult connectionResult = new ConnectionResult(statusCode, resolveErrorPendingIntent);
                this.f102698w.onConnectionFailed(connectionResult);
                this.f102696u = connectionResult;
                return;
            }
            return;
        }
        HMSLog.m112534e("HuaweiApiClientImpl", "Invalid onConnectionResult");
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void print(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
