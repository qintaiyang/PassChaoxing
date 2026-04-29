package com.huawei.hms.activity;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.huawei.hms.activity.internal.BusResponseCallback;
import com.huawei.hms.activity.internal.BusResponseResult;
import com.huawei.hms.activity.internal.ForegroundBusResponseMgr;
import com.huawei.hms.activity.internal.ForegroundInnerHeader;
import com.huawei.hms.adapter.AvailableAdapter;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.huawei.hms.common.internal.RequestHeader;
import com.huawei.hms.common.internal.ResponseHeader;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.hms.support.hianalytics.HiAnalyticsUtil;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.IntentUtil;
import com.huawei.hms.utils.JsonUtil;
import com.huawei.hms.utils.UIUtil;
import com.huawei.hms.utils.Util;
import java.lang.ref.WeakReference;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ForegroundBusDelegate implements IBridgeActivityDelegate {
    public static final String HMS_FOREGROUND_REQ_BODY = "HMS_FOREGROUND_REQ_BODY";
    public static final String HMS_FOREGROUND_REQ_HEADER = "HMS_FOREGROUND_REQ_HEADER";
    public static final String HMS_FOREGROUND_REQ_INNER = "HMS_FOREGROUND_REQ_INNER";
    public static final String HMS_FOREGROUND_RESP_HEADER = "HMS_FOREGROUND_RESP_HEADER";
    public static final String INNER_PKG_NAME = "INNER_PACKAGE_NAME";

    /* renamed from: a */
    private RequestHeader f102539a;

    /* renamed from: b */
    private String f102540b;

    /* renamed from: c */
    private ForegroundInnerHeader f102541c = new ForegroundInnerHeader();

    /* renamed from: d */
    private ResponseHeader f102542d;

    /* renamed from: e */
    private WeakReference<Activity> f102543e;

    /* renamed from: f */
    private boolean f102544f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.activity.ForegroundBusDelegate$b */
    public class C27241b implements AvailableAdapter.AvailableCallBack {
        private C27241b() {
        }

        @Override // com.huawei.hms.adapter.AvailableAdapter.AvailableCallBack
        public void onComplete(int i11) {
            if (i11 == 0) {
                ForegroundBusDelegate.this.m109432h();
            } else {
                HMSLog.m112536i("ForegroundBusDelegate", "version check failed");
                ForegroundBusDelegate.this.m109420a(0, "apk version is invalid");
            }
        }
    }

    /* renamed from: b */
    private BusResponseCallback m109425b(String str) {
        return ForegroundBusResponseMgr.getInstance().get(str);
    }

    /* renamed from: b */
    private void m109426b() {
        Map<String, String> mapFromForegroundRequestHeader = HiAnalyticsUtil.getInstance().getMapFromForegroundRequestHeader(this.f102539a);
        mapFromForegroundRequestHeader.put("direction", HiAnalyticsConstant.Direction.REQUEST);
        mapFromForegroundRequestHeader.put("version", HiAnalyticsUtil.versionCodeToName(String.valueOf(this.f102539a.getKitSdkVersion())));
        if (m109431g() != null) {
            HiAnalyticsUtil.getInstance().onNewEvent(m109431g().getApplicationContext(), HiAnalyticsConstant.HMS_SDK_BASE_START_CORE_ACTIVITY, mapFromForegroundRequestHeader);
        }
    }

    /* renamed from: c */
    private void m109427c() {
        if (this.f102539a != null) {
            m109424a(HiAnalyticsConstant.HMS_SDK_BASE_ACTIVITY_STARTED);
        }
    }

    /* renamed from: d */
    private void m109428d() {
        m109424a(HiAnalyticsConstant.HMS_SDK_BASE_START_CORE_ACTIVITY);
    }

    /* renamed from: g */
    private Activity m109431g() {
        WeakReference<Activity> weakReference = this.f102543e;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m109432h() {
        HMSLog.m112536i("ForegroundBusDelegate", "startApkHubActivity");
        Activity activityM109431g = m109431g();
        if (activityM109431g == null) {
            HMSLog.m112534e("ForegroundBusDelegate", "startApkHubActivity but activity is null");
            return;
        }
        String packageName = this.f102544f ? activityM109431g.getPackageName() : HMSPackageManager.getInstance(activityM109431g.getApplicationContext()).getHMSPackageNameForMultiService();
        if (TextUtils.isEmpty(packageName)) {
            HMSLog.m112534e("ForegroundBusDelegate", "hmsPackageName is null, Service is invalid.");
            m109420a(0, "hmsPackageName is null, Service is invalid.");
            return;
        }
        Intent intent = new Intent(this.f102541c.getAction());
        intent.putExtra(HMS_FOREGROUND_REQ_BODY, this.f102540b);
        try {
            intent.setPackage(packageName);
        } catch (IllegalArgumentException unused) {
            HMSLog.m112534e("ForegroundBusDelegate", "IllegalArgumentException when startApkHubActivity intent.setPackage");
        }
        intent.putExtra(BridgeActivity.EXTRA_IS_FULLSCREEN, UIUtil.isActivityFullscreen(activityM109431g));
        intent.setClassName(packageName, "com.huawei.hms.core.activity.UiJumpActivity");
        intent.putExtra(HMS_FOREGROUND_REQ_HEADER, this.f102539a.toJson());
        intent.putExtra("intent.extra.hms.core.DELEGATE_NAME", "com.huawei.hms.core.activity.ForegroundBus");
        try {
            m109426b();
            activityM109431g.startActivityForResult(intent, 431057);
        } catch (ActivityNotFoundException e11) {
            HMSLog.m112535e("ForegroundBusDelegate", "Launch sign in Intent failed. hms is probably being updated：", e11);
            m109420a(0, "launch bus intent failed");
        }
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityCreate(Activity activity) {
        if (activity == null) {
            HMSLog.m112534e("ForegroundBusDelegate", "activity is null");
            m109420a(0, "activity is null");
            return;
        }
        if (activity.isFinishing()) {
            HMSLog.m112534e("ForegroundBusDelegate", "activity is finishing");
            m109420a(0, "activity is finishing");
            return;
        }
        this.f102543e = new WeakReference<>(activity);
        try {
            Intent intent = activity.getIntent();
            if (intent == null) {
                m109420a(0, "intent is invalid");
                return;
            }
            String stringExtra = intent.getStringExtra(HMS_FOREGROUND_REQ_HEADER);
            RequestHeader requestHeader = new RequestHeader();
            this.f102539a = requestHeader;
            if (!requestHeader.fromJson(stringExtra)) {
                m109420a(0, "header is invalid");
                return;
            }
            this.f102540b = intent.getStringExtra(HMS_FOREGROUND_REQ_BODY);
            ForegroundInnerHeader foregroundInnerHeader = this.f102541c;
            if (foregroundInnerHeader == null) {
                m109420a(0, "inner header is invalid");
                return;
            }
            foregroundInnerHeader.fromJson(intent.getStringExtra(HMS_FOREGROUND_REQ_INNER));
            if (TextUtils.isEmpty(this.f102539a.getApiName())) {
                m109420a(0, "action is invalid");
                return;
            }
            m109418a();
            if (!TextUtils.isEmpty(intent.getStringExtra(INNER_PKG_NAME))) {
                HMSLog.m112536i("ForegroundBusDelegate", "isUseInnerHms: true");
                this.f102544f = true;
            }
            m109429e();
        } catch (Throwable th2) {
            HMSLog.m112534e("ForegroundBusDelegate", "ForegroundBusDelegate getStringExtra error:" + th2.getMessage());
            m109420a(0, "ForegroundBusDelegate getStringExtra error:" + th2.getMessage());
        }
    }

    /* renamed from: a */
    private void m109419a(int i11, Intent intent) {
        HMSLog.m112536i("ForegroundBusDelegate", "succeedReturn");
        Activity activityM109431g = m109431g();
        if (activityM109431g == null) {
            return;
        }
        activityM109431g.setResult(i11, IntentUtil.modifyIntentBehaviorsSafe(intent));
        m109430f();
    }

    /* renamed from: e */
    private void m109429e() {
        if (m109431g() == null) {
            HMSLog.m112534e("ForegroundBusDelegate", "checkMinVersion failed, activity must not be null.");
            m109420a(0, "checkMinVersion failed, activity must not be null.");
            return;
        }
        if (this.f102544f) {
            m109432h();
            return;
        }
        if (!Util.isAvailableLibExist(m109431g().getApplicationContext())) {
            if (HuaweiApiAvailability.getInstance().isHuaweiMobileServicesAvailable(m109431g().getApplicationContext(), this.f102541c.getApkVersion()) != 0) {
                HMSLog.m112534e("ForegroundBusDelegate", "checkMinVersion failed, and no available lib exists.");
                m109420a(0, "apk version is invalid");
                return;
            } else {
                m109432h();
                return;
            }
        }
        C27241b c27241b = new C27241b();
        AvailableAdapter availableAdapter = new AvailableAdapter(this.f102541c.getApkVersion());
        int iIsHuaweiMobileServicesAvailable = availableAdapter.isHuaweiMobileServicesAvailable(m109431g());
        if (iIsHuaweiMobileServicesAvailable == 0) {
            c27241b.onComplete(iIsHuaweiMobileServicesAvailable);
        } else if (availableAdapter.isUserResolvableError(iIsHuaweiMobileServicesAvailable)) {
            m109421a(m109431g(), availableAdapter, c27241b);
        } else {
            c27241b.onComplete(iIsHuaweiMobileServicesAvailable);
        }
    }

    /* renamed from: f */
    private void m109430f() {
        Activity activityM109431g = m109431g();
        if (activityM109431g != null && !activityM109431g.isFinishing()) {
            activityM109431g.finish();
        }
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public int getRequestCode() {
        return 431057;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityDestroy() {
        m109427c();
        this.f102543e = null;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public boolean onBridgeActivityResult(int i11, int i12, Intent intent) {
        String stringExtra;
        if (i11 == 431057) {
            if (intent != null && intent.hasExtra(HMS_FOREGROUND_RESP_HEADER)) {
                try {
                    stringExtra = intent.getStringExtra(HMS_FOREGROUND_RESP_HEADER);
                } catch (Throwable unused) {
                    HMSLog.m112537w("ForegroundBusDelegate", "exception occur, HMS_FOREGROUND_RESP_HEADER get failed.");
                    stringExtra = "";
                }
                ResponseHeader responseHeader = new ResponseHeader();
                this.f102542d = responseHeader;
                JsonUtil.jsonToEntity(stringExtra, responseHeader);
            }
            m109428d();
            BusResponseCallback busResponseCallbackM109425b = m109425b(this.f102541c.getResponseCallbackKey());
            if (busResponseCallbackM109425b == null) {
                m109419a(i12, intent);
                return true;
            }
            BusResponseResult busResponseResultSucceedReturn = busResponseCallbackM109425b.succeedReturn(this.f102543e.get(), i12, intent);
            if (busResponseResultSucceedReturn == null) {
                m109419a(i12, intent);
                return true;
            }
            m109419a(busResponseResultSucceedReturn.getCode(), busResponseResultSucceedReturn.getIntent());
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m109420a(int i11, String str) {
        BusResponseResult busResponseResultInnerError;
        HMSLog.m112534e("ForegroundBusDelegate", str);
        Activity activityM109431g = m109431g();
        if (activityM109431g == null) {
            return;
        }
        BusResponseCallback busResponseCallbackM109425b = m109425b(this.f102541c.getResponseCallbackKey());
        if (busResponseCallbackM109425b == null || (busResponseResultInnerError = busResponseCallbackM109425b.innerError(this.f102543e.get(), i11, str)) == null) {
            activityM109431g.setResult(0);
        } else {
            activityM109431g.setResult(busResponseResultInnerError.getCode(), IntentUtil.modifyIntentBehaviorsSafe(busResponseResultInnerError.getIntent()));
        }
        m109430f();
    }

    /* renamed from: a */
    private static void m109421a(Activity activity, AvailableAdapter availableAdapter, AvailableAdapter.AvailableCallBack availableCallBack) {
        if (activity == null) {
            HMSLog.m112536i("ForegroundBusDelegate", "null activity, could not start resolution intent");
        }
        availableAdapter.startResolution(activity, availableCallBack);
    }

    /* renamed from: a */
    private void m109418a() {
        Map<String, String> mapFromForegroundRequestHeader = HiAnalyticsUtil.getInstance().getMapFromForegroundRequestHeader(this.f102539a);
        mapFromForegroundRequestHeader.put("direction", HiAnalyticsConstant.Direction.REQUEST);
        mapFromForegroundRequestHeader.put("version", HiAnalyticsUtil.versionCodeToName(String.valueOf(this.f102539a.getKitSdkVersion())));
        if (m109431g() != null) {
            HiAnalyticsUtil.getInstance().onNewEvent(m109431g().getApplicationContext(), HiAnalyticsConstant.HMS_SDK_BASE_ACTIVITY_STARTED, mapFromForegroundRequestHeader);
        }
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeConfigurationChanged() {
    }

    /* renamed from: a */
    private void m109424a(String str) {
        Map<String, String> mapFromForegroundRequestHeader = HiAnalyticsUtil.getInstance().getMapFromForegroundRequestHeader(this.f102539a);
        mapFromForegroundRequestHeader.put("direction", HiAnalyticsConstant.Direction.RESPONSE);
        mapFromForegroundRequestHeader.put("version", HiAnalyticsUtil.versionCodeToName(String.valueOf(this.f102539a.getKitSdkVersion())));
        ResponseHeader responseHeader = this.f102542d;
        if (responseHeader != null) {
            mapFromForegroundRequestHeader.put(HiAnalyticsConstant.HaKey.BI_KEY_RESULT, String.valueOf(responseHeader.getStatusCode()));
            mapFromForegroundRequestHeader.put("result", String.valueOf(this.f102542d.getErrorCode()));
        }
        if (m109431g() != null) {
            HiAnalyticsUtil.getInstance().onNewEvent(m109431g().getApplicationContext(), str, mapFromForegroundRequestHeader);
        }
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onKeyUp(int i11, KeyEvent keyEvent) {
    }
}
