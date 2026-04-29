package com.huawei.hms.adapter;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.huawei.hms.activity.BridgeActivity;
import com.huawei.hms.adapter.AvailableAdapter;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.adapter.p305ui.BaseResolutionAdapter;
import com.huawei.hms.adapter.p305ui.UpdateAdapter;
import com.huawei.hms.adapter.sysobs.ApkResolutionFailedManager;
import com.huawei.hms.adapter.sysobs.SystemManager;
import com.huawei.hms.adapter.sysobs.SystemObserver;
import com.huawei.hms.common.internal.RequestHeader;
import com.huawei.hms.common.internal.ResponseHeader;
import com.huawei.hms.common.internal.ResponseWrap;
import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.framework.common.ExceptionCode;
import com.huawei.hms.support.api.PendingResultImpl;
import com.huawei.hms.support.api.ResolveResult;
import com.huawei.hms.support.api.client.ApiClient;
import com.huawei.hms.support.api.client.PendingResult;
import com.huawei.hms.support.api.client.ResultCallback;
import com.huawei.hms.support.api.client.Status;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.hms.support.hianalytics.HiAnalyticsUtil;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.update.kpms.KpmsConstant;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.IntentUtil;
import com.huawei.hms.utils.JsonUtil;
import com.huawei.hms.utils.ResolutionFlagUtil;
import com.huawei.hms.utils.Util;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.common.Constants;
import java.lang.ref.WeakReference;
import java.sql.Timestamp;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class BaseAdapter {

    /* renamed from: a */
    private WeakReference<ApiClient> f102568a;

    /* renamed from: b */
    private WeakReference<Activity> f102569b;

    /* renamed from: c */
    private BaseCallBack f102570c;

    /* renamed from: d */
    private String f102571d;

    /* renamed from: e */
    private String f102572e;

    /* renamed from: f */
    private Parcelable f102573f;

    /* renamed from: g */
    private BaseCallBack f102574g;

    /* renamed from: h */
    private String f102575h;

    /* renamed from: i */
    private Context f102576i;

    /* renamed from: j */
    private RequestHeader f102577j = new RequestHeader();

    /* renamed from: k */
    private ResponseHeader f102578k = new ResponseHeader();

    /* renamed from: l */
    private SystemObserver f102579l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface BaseCallBack {
        void onComplete(String str, String str2, Parcelable parcelable);

        void onError(String str);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class BaseRequestResultCallback implements ResultCallback<ResolveResult<CoreBaseResponse>> {

        /* renamed from: a */
        private AtomicBoolean f102583a = new AtomicBoolean(true);

        /* renamed from: a */
        private void m109486a(String str, BaseCallBack baseCallBack, CoreBaseResponse coreBaseResponse, int i11) {
            if (!CommonCode.Resolution.HAS_RESOLUTION_FROM_APK.equals(str)) {
                if (!"installHMS".equals(str)) {
                    BaseAdapter.this.m109452a(baseCallBack, coreBaseResponse);
                    return;
                } else {
                    HMSLog.m112536i("BaseAdapter", "has resolutin: installHMS");
                    m109485a(baseCallBack, coreBaseResponse);
                    return;
                }
            }
            Activity activityM109470c = BaseAdapter.this.m109470c();
            HMSLog.m112536i("BaseAdapter", "activity is: " + activityM109470c);
            if (activityM109470c == null || activityM109470c.isFinishing()) {
                HMSLog.m112534e("BaseAdapter", "activity null");
                BaseAdapter.this.m109452a(baseCallBack, coreBaseResponse);
                return;
            }
            PendingIntent pendingIntent = coreBaseResponse.getPendingIntent();
            if (pendingIntent != null) {
                if (Util.isAvailableLibExist(BaseAdapter.this.f102576i)) {
                    BaseAdapter.this.m109446a(activityM109470c, pendingIntent, coreBaseResponse);
                    return;
                } else {
                    baseCallBack.onError(BaseAdapter.this.m109463b(-9));
                    return;
                }
            }
            Intent intent = coreBaseResponse.getIntent();
            if (intent != null) {
                if (Util.isAvailableLibExist(BaseAdapter.this.f102576i)) {
                    BaseAdapter.this.m109446a(activityM109470c, intent, coreBaseResponse);
                    return;
                } else {
                    baseCallBack.onError(BaseAdapter.this.m109463b(-9));
                    return;
                }
            }
            if (i11 == 2) {
                BaseAdapter baseAdapter = BaseAdapter.this;
                baseCallBack.onError(baseAdapter.m109463b(baseAdapter.f102578k.getErrorCode()));
            } else {
                HMSLog.m112534e("BaseAdapter", "hasResolution is true but NO_SOLUTION");
                baseCallBack.onError(BaseAdapter.this.m109463b(-4));
            }
        }

        public BaseRequestResultCallback() {
        }

        @Override // com.huawei.hms.support.api.client.ResultCallback
        public void onResult(ResolveResult<CoreBaseResponse> resolveResult) {
            HMSLog.m112536i("BaseAdapter", "BaseRequestResultCallback onResult");
            BaseCallBack baseCallBackM109462b = BaseAdapter.this.m109462b();
            if (baseCallBackM109462b == null) {
                HMSLog.m112534e("BaseAdapter", "onResult baseCallBack null");
                return;
            }
            if (resolveResult == null) {
                HMSLog.m112534e("BaseAdapter", "result null");
                baseCallBackM109462b.onError(BaseAdapter.this.m109463b(-1));
                return;
            }
            CoreBaseResponse value = resolveResult.getValue();
            if (value == null) {
                HMSLog.m112534e("BaseAdapter", "response null");
                baseCallBackM109462b.onError(BaseAdapter.this.m109463b(-1));
                return;
            }
            if (TextUtils.isEmpty(value.getJsonHeader())) {
                HMSLog.m112534e("BaseAdapter", "jsonHeader null");
                baseCallBackM109462b.onError(BaseAdapter.this.m109463b(-1));
                return;
            }
            JsonUtil.jsonToEntity(value.getJsonHeader(), BaseAdapter.this.f102578k);
            if (this.f102583a.compareAndSet(true, false)) {
                BaseAdapter baseAdapter = BaseAdapter.this;
                baseAdapter.m109448a(baseAdapter.f102576i, BaseAdapter.this.f102578k);
            }
            String resolution = BaseAdapter.this.f102578k.getResolution();
            int statusCode = BaseAdapter.this.f102578k.getStatusCode();
            HMSLog.m112536i("BaseAdapter", "api is: " + BaseAdapter.this.f102578k.getApiName() + ", resolution: " + resolution + ", status_code: " + statusCode);
            m109486a(resolution, baseCallBackM109462b, value, statusCode);
        }

        /* renamed from: a */
        private void m109485a(final BaseCallBack baseCallBack, CoreBaseResponse coreBaseResponse) {
            if (Util.isAvailableLibExist(BaseAdapter.this.f102576i)) {
                Activity activityM109470c = BaseAdapter.this.m109470c();
                if (activityM109470c != null && !activityM109470c.isFinishing()) {
                    HMSLog.m112536i("BaseAdapter", "start handleSolutionForHMS");
                    AvailableAdapter availableAdapter = new AvailableAdapter(ExceptionCode.CRASH_EXCEPTION);
                    availableAdapter.setCalledBySolutionInstallHms(true);
                    availableAdapter.startResolution(activityM109470c, new AvailableAdapter.AvailableCallBack() { // from class: com.huawei.hms.adapter.BaseAdapter.BaseRequestResultCallback.1
                        @Override // com.huawei.hms.adapter.AvailableAdapter.AvailableCallBack
                        public void onComplete(int i11) {
                            HMSLog.m112536i("BaseAdapter", "complete handleSolutionForHMS, result: " + i11);
                            if (i11 != 0) {
                                BaseAdapter baseAdapter = BaseAdapter.this;
                                baseCallBack.onError(baseAdapter.m109441a(i11, baseAdapter.m109444a(i11)).toJson());
                            } else {
                                HMSPackageManager.getInstance(BaseAdapter.this.f102576i).resetMultiServiceState();
                                BaseAdapter baseAdapter2 = BaseAdapter.this;
                                baseCallBack.onError(baseAdapter2.m109441a(11, baseAdapter2.m109444a(11)).toJson());
                                BaseAdapter.this.m109484i();
                            }
                        }
                    });
                    return;
                }
                HMSLog.m112534e("BaseAdapter", "activity is null");
                try {
                    if (BaseAdapter.this.f102576i != null && AvailableUtil.isInstallerLibExist(BaseAdapter.this.f102576i)) {
                        HMSLog.m112536i("BaseAdapter", "pass installHMS intent");
                        Intent intentStartBridgeActivity = BridgeActivity.getIntentStartBridgeActivity(BaseAdapter.this.f102576i, UpdateAdapter.class.getName());
                        intentStartBridgeActivity.putExtra(CommonCode.MapKey.UPDATE_VERSION, ExceptionCode.CRASH_EXCEPTION);
                        intentStartBridgeActivity.putExtra("installHMS", "installHMS");
                        coreBaseResponse.setIntent(intentStartBridgeActivity);
                        BaseAdapter.this.m109452a(baseCallBack, coreBaseResponse);
                        return;
                    }
                    HMSLog.m112536i("BaseAdapter", "pass ACTIVITY_NULL error");
                    BaseAdapter baseAdapter = BaseAdapter.this;
                    baseCallBack.onError(baseAdapter.m109441a(-3, baseAdapter.m109444a(-3)).toJson());
                    return;
                } catch (RuntimeException unused) {
                    HMSLog.m112534e("BaseAdapter", "handleSolutionForHms pass result failed");
                    return;
                }
            }
            HMSLog.m112536i("BaseAdapter", "handleSolutionForHms: no Available lib exist");
            baseCallBack.onError(BaseAdapter.this.m109463b(-9));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.adapter.BaseAdapter$a */
    public static class C27247a extends PendingResultImpl<ResolveResult<CoreBaseResponse>, CoreBaseResponse> {
        @Override // com.huawei.hms.support.api.PendingResultImpl
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResolveResult<CoreBaseResponse> onComplete(CoreBaseResponse coreBaseResponse) {
            ResolveResult<CoreBaseResponse> resolveResult = new ResolveResult<>(coreBaseResponse);
            resolveResult.setStatus(Status.SUCCESS);
            return resolveResult;
        }

        public C27247a(ApiClient apiClient, String str, IMessageEntity iMessageEntity) {
            super(apiClient, str, iMessageEntity);
        }
    }

    public BaseAdapter(ApiClient apiClient) {
        this.f102568a = new WeakReference<>(apiClient);
        if (apiClient == null) {
            HMSLog.m112537w("BaseAdapter", "BaseAdapter constructor client is null");
            return;
        }
        this.f102576i = apiClient.getContext().getApplicationContext();
        HMSLog.m112536i("BaseAdapter", "In constructor, WeakReference is " + this.f102568a);
    }

    /* renamed from: d */
    private String m109475d() {
        return this.f102571d;
    }

    /* renamed from: e */
    private String m109478e() {
        return this.f102572e;
    }

    /* renamed from: f */
    private Parcelable m109480f() {
        return this.f102573f;
    }

    /* renamed from: g */
    private void m109482g() {
        this.f102579l = new SystemObserver() { // from class: com.huawei.hms.adapter.BaseAdapter.2
            @Override // com.huawei.hms.adapter.sysobs.SystemObserver
            public boolean onNoticeResult(int i11) {
                return false;
            }

            @Override // com.huawei.hms.adapter.sysobs.SystemObserver
            public boolean onUpdateResult(int i11) {
                return false;
            }

            @Override // com.huawei.hms.adapter.sysobs.SystemObserver
            public boolean onSolutionResult(Intent intent, String str) {
                if (TextUtils.isEmpty(str)) {
                    HMSLog.m112534e("BaseAdapter", "onSolutionResult but id is null");
                    BaseCallBack baseCallBackM109462b = BaseAdapter.this.m109462b();
                    if (baseCallBackM109462b == null) {
                        HMSLog.m112534e("BaseAdapter", "onSolutionResult baseCallBack null");
                        return true;
                    }
                    baseCallBackM109462b.onError(BaseAdapter.this.m109463b(-6));
                    return true;
                }
                if (str.equals(BaseAdapter.this.f102575h)) {
                    HMSLog.m112536i("BaseAdapter", "onSolutionResult + id is :" + str);
                    BaseCallBack baseCallBackM109462b2 = BaseAdapter.this.m109462b();
                    if (baseCallBackM109462b2 == null) {
                        HMSLog.m112534e("BaseAdapter", "onResult baseCallBack null");
                        return true;
                    }
                    if (intent == null) {
                        HMSLog.m112534e("BaseAdapter", "onSolutionResult but data is null");
                        String strM109463b = BaseAdapter.this.m109463b(-7);
                        BaseAdapter baseAdapter = BaseAdapter.this;
                        baseAdapter.m109449a(baseAdapter.f102576i, BaseAdapter.this.f102578k, 0L);
                        baseCallBackM109462b2.onError(strM109463b);
                        return true;
                    }
                    if (BaseAdapter.this.m109468b(intent, baseCallBackM109462b2) || BaseAdapter.this.m109460a(intent, baseCallBackM109462b2)) {
                        return true;
                    }
                    HMSLog.m112534e("BaseAdapter", "onComplete for on activity result");
                    BaseAdapter.this.m109473c(intent, baseCallBackM109462b2);
                    return true;
                }
                return false;
            }
        };
    }

    /* renamed from: h */
    private void m109483h() {
        if (this.f102571d == null || this.f102574g == null) {
            return;
        }
        this.f102578k = null;
        this.f102578k = new ResponseHeader();
        baseRequest(m109475d(), m109478e(), m109480f(), m109439a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m109484i() {
        if (this.f102576i == null) {
            HMSLog.m112534e("BaseAdapter", "sendBroadcastAfterResolutionHms, context is null");
            return;
        }
        Intent intent = new Intent("com.huawei.hms.core.action.SESSION_INVALID");
        try {
            intent.setPackage(this.f102576i.getPackageName());
            this.f102576i.sendBroadcast(intent);
        } catch (IllegalArgumentException unused) {
            HMSLog.m112534e("BaseAdapter", "IllegalArgumentException when sendBroadcastAfterResolutionHms intent.setPackage");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public Activity m109470c() {
        if (this.f102569b == null) {
            HMSLog.m112536i("BaseAdapter", "activityWeakReference is " + this.f102569b);
            return null;
        }
        ApiClient apiClient = this.f102568a.get();
        if (apiClient == null) {
            HMSLog.m112536i("BaseAdapter", "tmpApi is null");
            return null;
        }
        HMSLog.m112536i("BaseAdapter", "activityWeakReference has " + this.f102569b.get());
        return Util.getActiveActivity(this.f102569b.get(), apiClient.getContext());
    }

    public void baseRequest(String str, String str2, Parcelable parcelable, BaseCallBack baseCallBack) {
        m109459a(str, str2, parcelable, baseCallBack);
        if (this.f102568a == null) {
            HMSLog.m112534e("BaseAdapter", "client is null");
            baseCallBack.onError(m109463b(-2));
            return;
        }
        this.f102570c = baseCallBack;
        JsonUtil.jsonToEntity(str, this.f102577j);
        CoreBaseRequest coreBaseRequest = new CoreBaseRequest();
        coreBaseRequest.setJsonObject(str2);
        coreBaseRequest.setJsonHeader(str);
        coreBaseRequest.setParcelable(parcelable);
        String apiName = this.f102577j.getApiName();
        if (TextUtils.isEmpty(apiName)) {
            HMSLog.m112534e("BaseAdapter", "get uri null");
            baseCallBack.onError(m109463b(-5));
            return;
        }
        String transactionId = this.f102577j.getTransactionId();
        this.f102575h = transactionId;
        if (TextUtils.isEmpty(transactionId)) {
            HMSLog.m112534e("BaseAdapter", "get transactionId null");
            baseCallBack.onError(m109463b(-6));
            return;
        }
        HMSLog.m112536i("BaseAdapter", "in baseRequest + uri is :" + apiName + ", transactionId is : " + this.f102575h);
        m109447a(this.f102576i, this.f102577j);
        m109443a(this.f102568a.get(), apiName, coreBaseRequest).setResultCallback(new BaseRequestResultCallback());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public BaseCallBack m109462b() {
        BaseCallBack baseCallBack = this.f102570c;
        if (baseCallBack != null) {
            return baseCallBack;
        }
        HMSLog.m112534e("BaseAdapter", "callback null");
        return null;
    }

    /* renamed from: b */
    private void m109465b(Context context, RequestHeader requestHeader) {
        Map<String, String> mapFromRequestHeader = HiAnalyticsUtil.getInstance().getMapFromRequestHeader(requestHeader);
        mapFromRequestHeader.put("direction", HiAnalyticsConstant.Direction.REQUEST);
        mapFromRequestHeader.put("version", HiAnalyticsUtil.versionCodeToName(String.valueOf(requestHeader.getKitSdkVersion())));
        mapFromRequestHeader.put(HiAnalyticsConstant.HaKey.BI_KEY_PHONETYPE, Util.getSystemProperties("ro.logsystem.usertype", ""));
        HiAnalyticsUtil.getInstance().onNewEvent(context, HiAnalyticsConstant.HMS_SDK_BASE_START_RESOLUTION, mapFromRequestHeader);
    }

    public BaseAdapter(ApiClient apiClient, Activity activity) {
        this.f102568a = new WeakReference<>(apiClient);
        this.f102569b = new WeakReference<>(activity);
        if (activity == null) {
            HMSLog.m112537w("BaseAdapter", "BaseAdapter constructor activity is null");
            return;
        }
        this.f102576i = activity.getApplicationContext();
        HMSLog.m112536i("BaseAdapter", "In constructor, activityWeakReference is " + this.f102569b + ", activity is " + this.f102569b.get());
    }

    /* renamed from: a */
    private PendingResult<ResolveResult<CoreBaseResponse>> m109443a(ApiClient apiClient, String str, CoreBaseRequest coreBaseRequest) {
        return new C27247a(apiClient, str, coreBaseRequest);
    }

    /* renamed from: c */
    private void m109472c(int i11) {
        this.f102578k.setTransactionId(this.f102577j.getTransactionId());
        this.f102578k.setAppID(this.f102577j.getAppID());
        this.f102578k.setApiName(this.f102577j.getApiName());
        this.f102578k.setSrvName(this.f102577j.getSrvName());
        this.f102578k.setPkgName(this.f102577j.getPkgName());
        this.f102578k.setStatusCode(1);
        this.f102578k.setErrorCode(i11);
        this.f102578k.setErrorReason("Core error");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m109452a(BaseCallBack baseCallBack, CoreBaseResponse coreBaseResponse) {
        HMSLog.m112536i("BaseAdapter", "baseCallBack.onComplete");
        PendingIntent pendingIntent = coreBaseResponse.getPendingIntent();
        if (pendingIntent != null) {
            baseCallBack.onComplete(coreBaseResponse.getJsonHeader(), coreBaseResponse.getJsonBody(), pendingIntent);
            return;
        }
        Intent intentModifyIntentBehaviorsSafe = IntentUtil.modifyIntentBehaviorsSafe(coreBaseResponse.getIntent());
        if (intentModifyIntentBehaviorsSafe != null) {
            baseCallBack.onComplete(coreBaseResponse.getJsonHeader(), coreBaseResponse.getJsonBody(), intentModifyIntentBehaviorsSafe);
        } else {
            baseCallBack.onComplete(coreBaseResponse.getJsonHeader(), coreBaseResponse.getJsonBody(), null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public String m109463b(int i11) {
        m109472c(i11);
        return this.f102578k.toJson();
    }

    /* renamed from: b */
    private void m109467b(String str) {
        this.f102572e = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public boolean m109468b(Intent intent, BaseCallBack baseCallBack) {
        if (!intent.hasExtra(KpmsConstant.KIT_UPDATE_RESULT)) {
            return false;
        }
        int intExtra = intent.getIntExtra(KpmsConstant.KIT_UPDATE_RESULT, 0);
        HMSLog.m112536i("BaseAdapter", "kit_update_result is " + intExtra);
        if (intExtra == 1) {
            HMSLog.m112534e("BaseAdapter", "kit update success,replay request");
            m109483h();
        } else {
            HMSLog.m112534e("BaseAdapter", "kit update failed");
            baseCallBack.onError(m109441a(-10, m109444a(intExtra)).toJson());
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m109446a(Activity activity, Parcelable parcelable, CoreBaseResponse coreBaseResponse) {
        HMSLog.m112536i("BaseAdapter", "startResolution");
        RequestHeader requestHeader = this.f102577j;
        if (requestHeader != null) {
            m109465b(this.f102576i, requestHeader);
        }
        if (this.f102579l == null) {
            m109482g();
        }
        SystemManager.getSystemNotifier().registerObserver(this.f102579l);
        if (Build.VERSION.SDK_INT >= 29) {
            m109457a(coreBaseResponse);
        }
        Intent intentStartBridgeActivity = BridgeActivity.getIntentStartBridgeActivity(activity, BaseResolutionAdapter.class.getName());
        Bundle bundle = new Bundle();
        bundle.putParcelable("resolution", parcelable);
        intentStartBridgeActivity.putExtras(bundle);
        intentStartBridgeActivity.putExtra(CommonCode.MapKey.TRANSACTION_ID, this.f102575h);
        long time = new Timestamp(System.currentTimeMillis()).getTime();
        intentStartBridgeActivity.putExtra(CommonCode.MapKey.RESOLUTION_FLAG, time);
        ResolutionFlagUtil.getInstance().saveResolutionFlag(this.f102575h, time);
        activity.startActivity(intentStartBridgeActivity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x003b  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m109473c(Intent intent, BaseCallBack baseCallBack) {
        long jLongValue;
        String stringExtra = intent.getStringExtra(CommonCode.MapKey.JSON_HEADER);
        String stringExtra2 = intent.getStringExtra(CommonCode.MapKey.JSON_BODY);
        Object infoFromJsonobject = JsonUtil.getInfoFromJsonobject(stringExtra, "status_code");
        Object infoFromJsonobject2 = JsonUtil.getInfoFromJsonobject(stringExtra, "error_code");
        if (intent.hasExtra(CommonCode.MapKey.HMS_FOREGROUND_RES_UI)) {
            Object infoFromJsonobject3 = JsonUtil.getInfoFromJsonobject(intent.getStringExtra(CommonCode.MapKey.HMS_FOREGROUND_RES_UI), "uiDuration");
            jLongValue = infoFromJsonobject3 instanceof Long ? ((Long) infoFromJsonobject3).longValue() : 0L;
        }
        if ((infoFromJsonobject instanceof Integer) && (infoFromJsonobject2 instanceof Integer)) {
            int iIntValue = ((Integer) infoFromJsonobject).intValue();
            m109463b(((Integer) infoFromJsonobject2).intValue());
            this.f102578k.setStatusCode(iIntValue);
            m109449a(this.f102576i, this.f102578k, jLongValue);
        } else {
            m109463b(-8);
            m109449a(this.f102576i, this.f102578k, jLongValue);
        }
        baseCallBack.onComplete(stringExtra, stringExtra2, null);
    }

    /* renamed from: a */
    private void m109457a(final CoreBaseResponse coreBaseResponse) {
        HMSLog.m112536i("BaseAdapter", "postResolutionTimeoutHandle");
        ApkResolutionFailedManager.getInstance().postTask(this.f102575h, new Runnable() { // from class: com.huawei.hms.adapter.BaseAdapter.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                HMSLog.m112536i("BaseAdapter", "postResolutionTimeoutHandle handle");
                SystemManager.getSystemNotifier().unRegisterObserver(BaseAdapter.this.f102579l);
                ApkResolutionFailedManager.getInstance().removeValueOnly(BaseAdapter.this.f102575h);
                BaseCallBack baseCallBackM109462b = BaseAdapter.this.m109462b();
                if (baseCallBackM109462b != null) {
                    BaseAdapter.this.m109452a(baseCallBackM109462b, coreBaseResponse);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } else {
                    HMSLog.m112534e("BaseAdapter", "timeoutRunnable callBack is null");
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
        });
    }

    /* renamed from: a */
    private void m109447a(Context context, RequestHeader requestHeader) {
        Map<String, String> mapFromRequestHeader = HiAnalyticsUtil.getInstance().getMapFromRequestHeader(requestHeader);
        mapFromRequestHeader.put("direction", HiAnalyticsConstant.Direction.REQUEST);
        mapFromRequestHeader.put("version", HiAnalyticsUtil.versionCodeToName(String.valueOf(requestHeader.getKitSdkVersion())));
        mapFromRequestHeader.put(HiAnalyticsConstant.HaKey.BI_KEY_PHONETYPE, Util.getSystemProperties("ro.logsystem.usertype", ""));
        HiAnalyticsUtil.getInstance().onNewEvent(context, HiAnalyticsConstant.HMS_SDK_BASE_CALL_AIDL, mapFromRequestHeader);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m109448a(Context context, ResponseHeader responseHeader) {
        HiAnalyticsUtil.getInstance();
        Map<String, String> mapFromRequestHeader = HiAnalyticsUtil.getMapFromRequestHeader(responseHeader);
        mapFromRequestHeader.put("direction", HiAnalyticsConstant.Direction.RESPONSE);
        mapFromRequestHeader.put("version", HiAnalyticsUtil.versionCodeToName(String.valueOf(this.f102577j.getKitSdkVersion())));
        mapFromRequestHeader.put(HiAnalyticsConstant.HaKey.BI_KEY_PHONETYPE, Util.getSystemProperties("ro.logsystem.usertype", ""));
        HiAnalyticsUtil.getInstance().onNewEvent(context, HiAnalyticsConstant.HMS_SDK_BASE_CALL_AIDL, mapFromRequestHeader);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m109449a(Context context, ResponseHeader responseHeader, long j11) {
        HiAnalyticsUtil.getInstance();
        Map<String, String> mapFromRequestHeader = HiAnalyticsUtil.getMapFromRequestHeader(responseHeader);
        mapFromRequestHeader.put("direction", HiAnalyticsConstant.Direction.RESPONSE);
        mapFromRequestHeader.put(HiAnalyticsConstant.HaKey.BI_KEY_WAITTIME, String.valueOf(j11));
        mapFromRequestHeader.put("version", HiAnalyticsUtil.versionCodeToName(String.valueOf(this.f102577j.getKitSdkVersion())));
        mapFromRequestHeader.put(HiAnalyticsConstant.HaKey.BI_KEY_PHONETYPE, Util.getSystemProperties("ro.logsystem.usertype", ""));
        HiAnalyticsUtil.getInstance().onNewEvent(context, HiAnalyticsConstant.HMS_SDK_BASE_START_RESOLUTION, mapFromRequestHeader);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public ResponseWrap m109441a(int i11, String str) {
        m109472c(i11);
        ResponseWrap responseWrap = new ResponseWrap(this.f102578k);
        responseWrap.setBody(str);
        return responseWrap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m109444a(int i11) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Constants.KEY_ERROR_CODE, i11);
        } catch (JSONException e11) {
            HMSLog.m112534e("BaseAdapter", "buildBodyStr failed: " + e11.getMessage());
        }
        return jSONObject.toString();
    }

    /* renamed from: a */
    private void m109458a(String str) {
        this.f102571d = str;
    }

    /* renamed from: a */
    private void m109450a(Parcelable parcelable) {
        this.f102573f = parcelable;
    }

    /* renamed from: a */
    private BaseCallBack m109439a() {
        return this.f102574g;
    }

    /* renamed from: a */
    private void m109451a(BaseCallBack baseCallBack) {
        this.f102574g = baseCallBack;
    }

    /* renamed from: a */
    private void m109459a(String str, String str2, Parcelable parcelable, BaseCallBack baseCallBack) {
        m109458a(str);
        m109467b(str2);
        m109450a(parcelable);
        m109451a(baseCallBack);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m109460a(Intent intent, BaseCallBack baseCallBack) {
        if (!intent.hasExtra(CommonCode.MapKey.PRIVACY_STATEMENT_CONFIRM_RESULT)) {
            return false;
        }
        int intExtra = intent.getIntExtra(CommonCode.MapKey.PRIVACY_STATEMENT_CONFIRM_RESULT, 1001);
        if (intExtra == 1001) {
            HMSLog.m112536i("BaseAdapter", "privacy_statement_confirm_result agreed: " + intExtra + ", replay request");
            m109483h();
            return true;
        }
        HMSLog.m112536i("BaseAdapter", "privacy_statement_confirm_result rejected: " + intExtra);
        baseCallBack.onError(m109441a(CommonCode.BusInterceptor.PRIVACY_CNCEL_ERROR_CODE, m109444a(CommonCode.BusInterceptor.PRIVACY_CNCEL_ERROR_CODE)).toJson());
        return true;
    }
}
