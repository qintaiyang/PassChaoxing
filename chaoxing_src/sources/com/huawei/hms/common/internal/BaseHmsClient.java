package com.huawei.hms.common.internal;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import com.huawei.hms.adapter.AvailableAdapter;
import com.huawei.hms.adapter.BinderAdapter;
import com.huawei.hms.adapter.InnerBinderAdapter;
import com.huawei.hms.adapter.OuterBinderAdapter;
import com.huawei.hms.api.ConnectionResult;
import com.huawei.hms.api.FailedBinderCallBack;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.huawei.hms.api.IPCTransport;
import com.huawei.hms.common.HuaweiApi;
import com.huawei.hms.core.aidl.IAIDLInvoke;
import com.huawei.hms.support.api.client.AidlApiClient;
import com.huawei.hms.support.api.client.SubAppInfo;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.PackageManagerHelper;
import com.huawei.hms.utils.Util;
import java.sql.Timestamp;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class BaseHmsClient implements AidlApiClient {
    protected static final int TIMEOUT_DISCONNECTED = 6;

    /* renamed from: i */
    private static final Object f102792i = new Object();

    /* renamed from: j */
    private static final AtomicInteger f102793j = new AtomicInteger(1);

    /* renamed from: k */
    private static final AtomicInteger f102794k = new AtomicInteger(1);

    /* renamed from: l */
    private static BinderAdapter f102795l;

    /* renamed from: m */
    private static BinderAdapter f102796m;

    /* renamed from: a */
    private final Context f102797a;

    /* renamed from: b */
    private String f102798b;

    /* renamed from: c */
    private final ClientSettings f102799c;

    /* renamed from: d */
    private volatile IAIDLInvoke f102800d;

    /* renamed from: e */
    private final ConnectionCallbacks f102801e;

    /* renamed from: f */
    private final OnConnectionFailedListener f102802f;

    /* renamed from: g */
    private Handler f102803g = null;

    /* renamed from: h */
    private HuaweiApi.RequestHandler f102804h;
    protected String sessionId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface ConnectionCallbacks {
        public static final int CAUSE_API_CLIENT_EXPIRED = 3;
        public static final int CAUSE_NETWORK_LOST = 2;
        public static final int CAUSE_SERVICE_DISCONNECTED = 1;

        void onConnected();

        void onConnectionSuspended(int i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ConnectionResultWrapper {

        /* renamed from: a */
        private HuaweiApi.RequestHandler f102809a;

        /* renamed from: b */
        private ConnectionResult f102810b;

        public ConnectionResult getConnectionResult() {
            return this.f102810b;
        }

        public HuaweiApi.RequestHandler getRequest() {
            return this.f102809a;
        }

        public ConnectionResultWrapper(HuaweiApi.RequestHandler requestHandler, ConnectionResult connectionResult) {
            this.f102809a = requestHandler;
            this.f102810b = connectionResult;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnConnectionFailedListener {
        void onConnectionFailed(ConnectionResult connectionResult);
    }

    public void connect(int i11) {
        m109688a(i11, false);
    }

    public final void connectionConnected() {
        m109703b(3);
        RequestManager.getHandler().sendEmptyMessage(10011);
        ConnectionCallbacks connectionCallbacks = this.f102801e;
        if (connectionCallbacks == null || (connectionCallbacks instanceof HuaweiApi.RequestHandler)) {
            return;
        }
        connectionCallbacks.onConnected();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public boolean m109697c() {
        return HMSPackageManager.getInstance(this.f102797a).getHMSPackageStatesForMultiService() == PackageManagerHelper.PackageStates.ENABLED;
    }

    /* renamed from: d */
    private BinderAdapter.BinderCallBack m109699d() {
        return new BinderAdapter.BinderCallBack() { // from class: com.huawei.hms.common.internal.BaseHmsClient.1
            @Override // com.huawei.hms.adapter.BinderAdapter.BinderCallBack
            public void onBinderFailed(int i11) {
                onBinderFailed(i11, null);
            }

            @Override // com.huawei.hms.adapter.BinderAdapter.BinderCallBack
            public void onBinderFailed(int i11, Intent intent) {
                if (intent == null) {
                    HMSLog.m112536i("BaseHmsClient", "onBinderFailed: intent is null!");
                    BaseHmsClient.this.m109690a(new ConnectionResult(10, (PendingIntent) null));
                    BaseHmsClient.this.f102800d = null;
                    return;
                }
                Activity activeActivity = Util.getActiveActivity(BaseHmsClient.this.getClientSettings().getCpActivity(), BaseHmsClient.this.getContext());
                if (activeActivity == null) {
                    HMSLog.m112536i("BaseHmsClient", "onBinderFailed: return pendingIntent to kit and cp");
                    BaseHmsClient.this.m109690a(new ConnectionResult(10, PendingIntent.getActivity(BaseHmsClient.this.f102797a, 11, intent, 67108864)));
                    BaseHmsClient.this.f102800d = null;
                    return;
                }
                HMSLog.m112536i("BaseHmsClient", "onBinderFailed: SDK try to resolve and reConnect!");
                long time = new Timestamp(System.currentTimeMillis()).getTime();
                FailedBinderCallBack.getInstance().setCallBack(Long.valueOf(time), new FailedBinderCallBack.BinderCallBack() { // from class: com.huawei.hms.common.internal.BaseHmsClient.1.1
                    @Override // com.huawei.hms.api.FailedBinderCallBack.BinderCallBack
                    public void binderCallBack(int i12) {
                        if (i12 != 0) {
                            BaseHmsClient.this.m109690a(new ConnectionResult(10, (PendingIntent) null));
                            BaseHmsClient.this.f102800d = null;
                        }
                    }
                });
                intent.putExtra(FailedBinderCallBack.CALLER_ID, time);
                activeActivity.startActivity(intent);
            }

            @Override // com.huawei.hms.adapter.BinderAdapter.BinderCallBack
            public void onNullBinding(ComponentName componentName) {
                BaseHmsClient.this.m109703b(1);
                BaseHmsClient.this.m109687a(10);
            }

            @Override // com.huawei.hms.adapter.BinderAdapter.BinderCallBack
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                HMSLog.m112536i("BaseHmsClient", "Enter onServiceConnected.");
                BaseHmsClient.this.connectedInternal(iBinder);
            }

            @Override // com.huawei.hms.adapter.BinderAdapter.BinderCallBack
            public void onServiceDisconnected(ComponentName componentName) {
                HMSLog.m112536i("BaseHmsClient", "Enter onServiceDisconnected.");
                BaseHmsClient.this.m109703b(1);
                RequestManager.getHandler().sendEmptyMessage(10013);
                if (BaseHmsClient.this.f102801e == null || (BaseHmsClient.this.f102801e instanceof HuaweiApi.RequestHandler)) {
                    return;
                }
                BaseHmsClient.this.f102801e.onConnectionSuspended(1);
            }

            @Override // com.huawei.hms.adapter.BinderAdapter.BinderCallBack
            public void onTimedDisconnected() {
                BaseHmsClient.this.m109703b(6);
                if (BaseHmsClient.this.f102801e == null || (BaseHmsClient.this.f102801e instanceof HuaweiApi.RequestHandler)) {
                    return;
                }
                BaseHmsClient.this.f102801e.onConnectionSuspended(1);
            }
        };
    }

    /* renamed from: e */
    private void m109700e() {
        HMSLog.m112537w("BaseHmsClient", "Failed to get service as interface, trying to unbind.");
        if (this.f102799c.isUseInnerHms()) {
            BinderAdapter binderAdapter = f102796m;
            if (binderAdapter == null) {
                HMSLog.m112537w("BaseHmsClient", "mInnerBinderAdapter is null.");
                return;
            }
            binderAdapter.unBind();
        } else {
            BinderAdapter binderAdapter2 = f102795l;
            if (binderAdapter2 == null) {
                HMSLog.m112537w("BaseHmsClient", "mOuterBinderAdapter is null.");
                return;
            }
            binderAdapter2.unBind();
        }
        m109703b(1);
        m109687a(10);
    }

    /* renamed from: f */
    private void m109701f() {
        if (this.f102799c.isUseInnerHms()) {
            BinderAdapter binderAdapter = f102796m;
            if (binderAdapter != null) {
                binderAdapter.unBind();
                return;
            }
            return;
        }
        BinderAdapter binderAdapter2 = f102795l;
        if (binderAdapter2 != null) {
            binderAdapter2.unBind();
        }
    }

    /* renamed from: b */
    public void m109703b(int i11) {
        if (this.f102799c.isUseInnerHms()) {
            f102794k.set(i11);
        } else {
            f102793j.set(i11);
        }
    }

    public void connect(int i11, boolean z11) {
        m109688a(i11, z11);
    }

    public void disconnect() {
        int i11 = (this.f102799c.isUseInnerHms() ? f102794k : f102793j).get();
        HMSLog.m112536i("BaseHmsClient", "Enter disconnect, Connection Status: " + i11);
        if (i11 == 3) {
            m109701f();
            m109703b(1);
        } else {
            if (i11 != 5) {
                return;
            }
            m109695b();
            m109703b(1);
        }
    }

    public BinderAdapter getAdapter() {
        HMSLog.m112536i("BaseHmsClient", "getAdapter:isInner:" + this.f102799c.isUseInnerHms() + ", mInnerBinderAdapter:" + f102796m + ", mOuterBinderAdapter:" + f102795l);
        return this.f102799c.isUseInnerHms() ? f102796m : f102795l;
    }

    @Override // com.huawei.hms.support.api.client.AidlApiClient
    public List<String> getApiNameList() {
        return this.f102799c.getApiName();
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getAppID() {
        return this.f102798b;
    }

    public ClientSettings getClientSettings() {
        return this.f102799c;
    }

    public int getConnectionStatus() {
        return (this.f102799c.isUseInnerHms() ? f102794k : f102793j).get();
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public Context getContext() {
        return this.f102797a;
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getCpID() {
        return this.f102799c.getCpID();
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getPackageName() {
        return this.f102799c.getClientPackageName();
    }

    @Override // com.huawei.hms.support.api.client.AidlApiClient
    public IAIDLInvoke getService() {
        return this.f102800d;
    }

    public String getServiceAction() {
        HMSPackageManager hMSPackageManager = HMSPackageManager.getInstance(this.f102797a);
        return this.f102799c.isUseInnerHms() ? hMSPackageManager.getInnerServiceAction() : hMSPackageManager.getServiceAction();
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getSessionId() {
        return this.sessionId;
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public SubAppInfo getSubAppInfo() {
        return this.f102799c.getSubAppID();
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getTransportName() {
        return IPCTransport.class.getName();
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public boolean isConnected() {
        return this.f102799c.isUseInnerHms() ? f102794k.get() == 3 : f102793j.get() == 3;
    }

    public boolean isConnecting() {
        return (this.f102799c.isUseInnerHms() ? f102794k : f102793j).get() == 5;
    }

    public final void setInternalRequest(HuaweiApi.RequestHandler requestHandler) {
        this.f102804h = requestHandler;
    }

    public void setService(IAIDLInvoke iAIDLInvoke) {
        this.f102800d = iAIDLInvoke;
    }

    public BaseHmsClient(Context context, ClientSettings clientSettings, OnConnectionFailedListener onConnectionFailedListener, ConnectionCallbacks connectionCallbacks) {
        this.f102797a = context;
        this.f102799c = clientSettings;
        if (clientSettings != null) {
            this.f102798b = clientSettings.getAppID();
        }
        this.f102802f = onConnectionFailedListener;
        this.f102801e = connectionCallbacks;
    }

    public final void checkConnected() {
        if (isConnected()) {
        } else {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    public void connectedInternal(IBinder iBinder) {
        this.f102800d = IAIDLInvoke.Stub.asInterface(iBinder);
        if (this.f102800d == null) {
            HMSLog.m112534e("BaseHmsClient", "mService is null, try to unBind.");
            m109700e();
        } else {
            onConnecting();
        }
    }

    @Deprecated
    public int getMinApkVersion() {
        return 30000000;
    }

    public int getRequestHmsVersionCode() {
        return getMinApkVersion();
    }

    public void onConnecting() {
        connectionConnected();
    }

    /* renamed from: b */
    private void m109695b() {
        synchronized (f102792i) {
            try {
                Handler handler = this.f102803g;
                if (handler != null) {
                    handler.removeMessages(2);
                    this.f102803g = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public void m109702a() {
        String innerHmsPkg = this.f102799c.getInnerHmsPkg();
        String serviceAction = getServiceAction();
        HMSLog.m112536i("BaseHmsClient", "enter bindCoreService, packageName is " + innerHmsPkg + ", serviceAction is " + serviceAction);
        m109693a(innerHmsPkg, serviceAction);
    }

    /* renamed from: a */
    private void m109693a(String str, String str2) {
        if (this.f102799c.isUseInnerHms()) {
            f102796m = InnerBinderAdapter.getInstance(this.f102797a, str2, str);
            if (isConnected()) {
                HMSLog.m112536i("BaseHmsClient", "The binder is already connected.");
                getAdapter().updateDelayTask();
                connectedInternal(getAdapter().getServiceBinder());
                return;
            } else {
                m109703b(5);
                f102796m.binder(m109699d());
                return;
            }
        }
        f102795l = OuterBinderAdapter.getInstance(this.f102797a, str2, str);
        if (isConnected()) {
            HMSLog.m112536i("BaseHmsClient", "The binder is already connected.");
            getAdapter().updateDelayTask();
            connectedInternal(getAdapter().getServiceBinder());
        } else {
            m109703b(5);
            f102795l.binder(m109699d());
        }
    }

    /* renamed from: b */
    private void m109696b(AvailableAdapter availableAdapter, int i11) {
        HMSLog.m112536i("BaseHmsClient", "enter HmsCore resolution");
        if (!getClientSettings().isHasActivity()) {
            m109690a(new ConnectionResult(26, HuaweiApiAvailability.getInstance().getErrPendingIntent(this.f102797a, i11, 0)));
            return;
        }
        Activity activeActivity = Util.getActiveActivity(getClientSettings().getCpActivity(), getContext());
        if (activeActivity != null) {
            availableAdapter.startResolution(activeActivity, new AvailableAdapter.AvailableCallBack() { // from class: com.huawei.hms.common.internal.BaseHmsClient.3
                @Override // com.huawei.hms.adapter.AvailableAdapter.AvailableCallBack
                public void onComplete(int i12) {
                    if (i12 == 0 && BaseHmsClient.this.m109697c()) {
                        BaseHmsClient.this.m109702a();
                    } else {
                        BaseHmsClient.this.m109687a(i12);
                    }
                }
            });
        } else {
            m109687a(26);
        }
    }

    /* renamed from: a */
    private void m109688a(int i11, boolean z11) {
        HMSLog.m112536i("BaseHmsClient", "====== HMSSDK version: 61100302 ======");
        int i12 = (this.f102799c.isUseInnerHms() ? f102794k : f102793j).get();
        HMSLog.m112536i("BaseHmsClient", "Enter connect, Connection Status: " + i12);
        if (z11 || !(i12 == 3 || i12 == 5)) {
            if (getMinApkVersion() > i11) {
                i11 = getMinApkVersion();
            }
            HMSLog.m112536i("BaseHmsClient", "connect minVersion:" + i11 + " packageName:" + this.f102799c.getInnerHmsPkg());
            if (this.f102797a.getPackageName().equals(this.f102799c.getInnerHmsPkg())) {
                HMSLog.m112536i("BaseHmsClient", "service packageName is same, bind core service return");
                m109702a();
                return;
            }
            if (Util.isAvailableLibExist(this.f102797a)) {
                AvailableAdapter availableAdapter = new AvailableAdapter(i11);
                int iIsHuaweiMobileServicesAvailable = availableAdapter.isHuaweiMobileServicesAvailable(this.f102797a);
                HMSLog.m112536i("BaseHmsClient", "check available result: " + iIsHuaweiMobileServicesAvailable);
                if (iIsHuaweiMobileServicesAvailable == 0) {
                    m109702a();
                    return;
                }
                if (availableAdapter.isUserResolvableError(iIsHuaweiMobileServicesAvailable)) {
                    HMSLog.m112536i("BaseHmsClient", "bindCoreService3.0 fail, start resolution now.");
                    m109696b(availableAdapter, iIsHuaweiMobileServicesAvailable);
                    return;
                } else {
                    if (availableAdapter.isUserNoticeError(iIsHuaweiMobileServicesAvailable)) {
                        HMSLog.m112536i("BaseHmsClient", "bindCoreService3.0 fail, start notice now.");
                        m109689a(availableAdapter, iIsHuaweiMobileServicesAvailable);
                        return;
                    }
                    HMSLog.m112536i("BaseHmsClient", "bindCoreService3.0 fail: " + iIsHuaweiMobileServicesAvailable + " is not resolvable.");
                    m109687a(iIsHuaweiMobileServicesAvailable);
                    return;
                }
            }
            int iIsHuaweiMobileServicesAvailable2 = HuaweiApiAvailability.getInstance().isHuaweiMobileServicesAvailable(this.f102797a, i11);
            HMSLog.m112536i("BaseHmsClient", "HuaweiApiAvailability check available result: " + iIsHuaweiMobileServicesAvailable2);
            if (iIsHuaweiMobileServicesAvailable2 == 0) {
                m109702a();
            } else {
                m109687a(iIsHuaweiMobileServicesAvailable2);
            }
        }
    }

    /* renamed from: a */
    private void m109689a(AvailableAdapter availableAdapter, int i11) {
        HMSLog.m112536i("BaseHmsClient", "enter notice");
        if (!getClientSettings().isHasActivity()) {
            if (i11 == 29) {
                i11 = 9;
            }
            m109690a(new ConnectionResult(26, HuaweiApiAvailability.getInstance().getErrPendingIntent(this.f102797a, i11, 0)));
        } else {
            Activity activeActivity = Util.getActiveActivity(getClientSettings().getCpActivity(), getContext());
            if (activeActivity != null) {
                availableAdapter.startNotice(activeActivity, new AvailableAdapter.AvailableCallBack() { // from class: com.huawei.hms.common.internal.BaseHmsClient.2
                    @Override // com.huawei.hms.adapter.AvailableAdapter.AvailableCallBack
                    public void onComplete(int i12) {
                        BaseHmsClient.this.m109687a(i12);
                    }
                });
            } else {
                m109687a(26);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m109687a(int i11) {
        HMSLog.m112536i("BaseHmsClient", "notifyFailed result: " + i11);
        Message message = new Message();
        message.what = 10012;
        message.obj = new ConnectionResultWrapper(this.f102804h, new ConnectionResult(i11));
        RequestManager.getHandler().sendMessage(message);
        OnConnectionFailedListener onConnectionFailedListener = this.f102802f;
        if (onConnectionFailedListener == null || (onConnectionFailedListener instanceof HuaweiApi.RequestHandler)) {
            return;
        }
        onConnectionFailedListener.onConnectionFailed(new ConnectionResult(i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m109690a(ConnectionResult connectionResult) {
        HMSLog.m112536i("BaseHmsClient", "notifyFailed result: " + connectionResult.getErrorCode());
        Message message = new Message();
        message.what = 10012;
        HuaweiApi.RequestHandler requestHandler = this.f102804h;
        this.f102804h = null;
        message.obj = new ConnectionResultWrapper(requestHandler, connectionResult);
        RequestManager.getHandler().sendMessage(message);
        OnConnectionFailedListener onConnectionFailedListener = this.f102802f;
        if (onConnectionFailedListener == null || (onConnectionFailedListener instanceof HuaweiApi.RequestHandler)) {
            return;
        }
        onConnectionFailedListener.onConnectionFailed(connectionResult);
    }
}
