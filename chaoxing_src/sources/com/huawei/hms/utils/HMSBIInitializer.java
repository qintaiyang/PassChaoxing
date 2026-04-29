package com.huawei.hms.utils;

import android.content.Context;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.huawei.hianalytics.process.HiAnalyticsConfig;
import com.huawei.hianalytics.process.HiAnalyticsInstance;
import com.huawei.hianalytics.process.HiAnalyticsManager;
import com.huawei.hms.framework.network.grs.GrsApp;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.GrsClient;
import com.huawei.hms.framework.network.grs.IQueryUrlCallBack;
import com.huawei.hms.hatool.HmsHiAnalyticsUtils;
import com.huawei.hms.stats.C27824a;
import com.huawei.hms.stats.HianalyticsExist;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.hms.support.log.HMSLog;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class HMSBIInitializer {

    /* renamed from: d */
    private static final Object f105113d = new Object();

    /* renamed from: e */
    private static HMSBIInitializer f105114e;

    /* renamed from: f */
    private static HiAnalyticsInstance f105115f;

    /* renamed from: a */
    private final Context f105116a;

    /* renamed from: b */
    private AtomicBoolean f105117b = new AtomicBoolean(false);

    /* renamed from: c */
    private boolean f105118c = HianalyticsExist.isHianalyticsExist();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.utils.HMSBIInitializer$a */
    public class C27857a implements IQueryUrlCallBack {
        public C27857a() {
        }

        @Override // com.huawei.hms.framework.network.grs.IQueryUrlCallBack
        public void onCallBackFail(int i11) {
            HMSLog.m112534e("HMSBIInitializer", "get grs failed, the errorcode is " + i11);
            HMSBIInitializer.this.f105117b.set(false);
            C27824a.m112475c().m112476a();
        }

        @Override // com.huawei.hms.framework.network.grs.IQueryUrlCallBack
        public void onCallBackSuccess(String str) {
            if (!TextUtils.isEmpty(str)) {
                if (HMSBIInitializer.this.f105118c) {
                    HMSBIInitializer.this.m112556a(str);
                } else {
                    HmsHiAnalyticsUtils.init(HMSBIInitializer.this.f105116a, false, false, false, str, "com.huawei.hwid");
                }
                HMSLog.m112536i("HMSBIInitializer", "BI URL acquired successfully");
            }
            HMSBIInitializer.this.f105117b.set(false);
            C27824a.m112475c().m112478b();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.huawei.hms.utils.HMSBIInitializer$b */
    public class AsyncTaskC27858b extends AsyncTask<String, Integer, Void> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private AsyncTaskC27858b() {
        }

        public /* synthetic */ AsyncTaskC27858b(HMSBIInitializer hMSBIInitializer, C27857a c27857a) {
            this();
        }

        /* renamed from: a */
        public Void m112562a(String... strArr) {
            HMSBIInitializer.this.m112560b(strArr[0]);
            return null;
        }

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ Void doInBackground(String[] strArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM112562a = m112562a(strArr);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM112562a;
        }
    }

    public static HMSBIInitializer getInstance(Context context) {
        synchronized (f105113d) {
            try {
                if (f105114e == null && context != null) {
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext != null) {
                        f105114e = new HMSBIInitializer(applicationContext);
                    } else {
                        f105114e = new HMSBIInitializer(context);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f105114e;
    }

    public HiAnalyticsInstance getAnalyticsInstance() {
        return f105115f;
    }

    public void initBI() {
        boolean initFlag = !this.f105118c ? HmsHiAnalyticsUtils.getInitFlag() : HiAnalyticsManager.getInitFlag(HiAnalyticsConstant.HA_SERVICE_TAG);
        HMSLog.m112536i("HMSBIInitializer", "Builder->biInitFlag :" + initFlag);
        if (initFlag || AnalyticsSwitchHolder.isAnalyticsDisabled(this.f105116a)) {
            return;
        }
        HMSLog.m112536i("HMSBIInitializer", "Builder->biInitFlag : start initHaSDK");
        initHaSDK();
    }

    public void initHaSDK() {
        if (this.f105117b.compareAndSet(false, true)) {
            String issueCountryCode = GrsApp.getInstance().getIssueCountryCode(this.f105116a);
            if (!TextUtils.isEmpty(issueCountryCode)) {
                issueCountryCode = issueCountryCode.toUpperCase(Locale.ENGLISH);
            }
            if (!"UNKNOWN".equalsIgnoreCase(issueCountryCode) && !TextUtils.isEmpty(issueCountryCode)) {
                new AsyncTaskC27858b(this, null).execute(issueCountryCode);
            } else {
                HMSLog.m112534e("HMSBIInitializer", "Failed to get device issue country");
                this.f105117b.set(false);
            }
        }
    }

    public boolean isInit() {
        return !this.f105118c ? HmsHiAnalyticsUtils.getInitFlag() : HiAnalyticsManager.getInitFlag(HiAnalyticsConstant.HA_SERVICE_TAG);
    }

    private HMSBIInitializer(Context context) {
        this.f105116a = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m112556a(String str) {
        HiAnalyticsInstance instanceByTag = HiAnalyticsManager.getInstanceByTag(HiAnalyticsConstant.HA_SERVICE_TAG);
        f105115f = instanceByTag;
        if (instanceByTag != null) {
            instanceByTag.setAppid("com.huawei.hwid");
            return;
        }
        HiAnalyticsConfig hiAnalyticsConfigBuild = new HiAnalyticsConfig.Builder().setEnableImei(false).setEnableUDID(false).setEnableSN(false).setCollectURL(str).build();
        HiAnalyticsInstance hiAnalyticsInstanceCreate = new HiAnalyticsInstance.Builder(this.f105116a).setOperConf(hiAnalyticsConfigBuild).setMaintConf(new HiAnalyticsConfig.Builder().setEnableImei(false).setEnableUDID(false).setEnableSN(false).setCollectURL(str).build()).create(HiAnalyticsConstant.HA_SERVICE_TAG);
        f105115f = hiAnalyticsInstanceCreate;
        if (hiAnalyticsInstanceCreate != null) {
            hiAnalyticsInstanceCreate.setAppid("com.huawei.hwid");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m112560b(String str) {
        HMSLog.m112536i("HMSBIInitializer", "Start to query GRS");
        GrsBaseInfo grsBaseInfo = new GrsBaseInfo();
        grsBaseInfo.setIssueCountry(str);
        new GrsClient(this.f105116a, grsBaseInfo).ayncGetGrsUrl("com.huawei.cloud.opensdkhianalytics", "ROOTV2", new C27857a());
    }
}
