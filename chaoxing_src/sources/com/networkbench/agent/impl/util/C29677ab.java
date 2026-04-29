package com.networkbench.agent.impl.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.harvest.HarvestAdapter;
import com.networkbench.agent.impl.harvest.HarvestConfiguration;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.plugin.p418c.C29574b;
import com.networkbench.agent.impl.session.screen.NBSSessionConfig;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import p1096xr.C41468i;
import wf.C41199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.ab */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29677ab extends HarvestAdapter {

    /* renamed from: a */
    private static final String f112118a = "NBSAgent.SavedState";

    /* renamed from: b */
    private static final InterfaceC29242e f112119b = C29243f.m117462a();

    /* renamed from: d */
    private static final String f112120d = "_main";

    /* renamed from: c */
    private final Context f112121c;

    /* renamed from: f */
    private Float f112123f;

    /* renamed from: g */
    private final SharedPreferences f112124g;

    /* renamed from: h */
    private final SharedPreferences.Editor f112125h;

    /* renamed from: e */
    private HarvestConfiguration f112122e = new HarvestConfiguration();

    /* renamed from: i */
    private final Lock f112126i = new ReentrantLock();

    /* renamed from: b */
    private void m119443b(HarvestConfiguration harvestConfiguration) {
        this.f112122e = harvestConfiguration;
        m119516k(harvestConfiguration.getToken());
        m119513j(harvestConfiguration.getTingyunId());
        m119483b(harvestConfiguration.getInterval());
        m119445m(harvestConfiguration.getIntervalOnIdle());
        m119501f(harvestConfiguration.getActions());
        m119495e(harvestConfiguration.getActionAge());
        m119444l(harvestConfiguration.getCrashTrails());
        m119479a(harvestConfiguration.isEnableErrTrace());
        m119504g(harvestConfiguration.getStackDepth());
        m119507h(harvestConfiguration.getErrRspSize());
        m119512j(harvestConfiguration.getErrs());
        m119470a(harvestConfiguration.getUiTraceThreshold());
        m119515k(harvestConfiguration.getControllerInterval());
        m119489c(harvestConfiguration.getHotStartThreshold());
        m119493d(harvestConfiguration.getSlowStartThreshold());
        m119509i(harvestConfiguration.getUrlFilterMode());
        m119452w(harvestConfiguration.getUrlRulesToString());
        m119451v(harvestConfiguration.getIgnoredErrorRulestoString());
        m119492d(harvestConfiguration.getEnabled());
        m119471a(harvestConfiguration.getFeature());
        m119482b(C29705p.m119822v().m119825C());
        m119475a(ConfigurationName.anrThresholdName, harvestConfiguration.getAnrThreshold());
        m119475a(ConfigurationName.betaOn, harvestConfiguration.getBetaonFlag());
        m119475a("uiPages", harvestConfiguration.getUiPages());
        m119448s(harvestConfiguration.getBrsAgent());
        m119478a(ConfigurationName.enableBrsAgent, harvestConfiguration.isEnableBrsAgent());
        m119478a(ConfigurationName.enableNdk, harvestConfiguration.isEnableNdk());
        m119477a(ConfigurationName.tyId, harvestConfiguration.getTyId());
        m119477a(ConfigurationName.tyIdNew, harvestConfiguration.getTyIdNew());
        m119477a(ConfigurationName.apmsIssue, harvestConfiguration.getApmsIssue());
        m119475a(ConfigurationName.tyPlatform, harvestConfiguration.getTyPlatformValue());
        if (m119447r("deviceId")) {
            m119446q("deviceId");
        }
        m119440a(harvestConfiguration.getNbsSessionConfig());
        m119439a(harvestConfiguration.getLogTrackConfig());
        m119475a(ConfigurationName.stackInterval, harvestConfiguration.getStackInterval());
        m119476a(ConfigurationName.httpBodyMaxSize, harvestConfiguration.getHttpBodyMaxSize());
    }

    /* renamed from: l */
    private void m119444l(int i11) {
        m119475a("crashTrails", i11);
    }

    /* renamed from: q */
    private void m119446q(String str) {
        this.f112126i.lock();
        try {
            this.f112125h.remove(str);
            this.f112125h.apply();
        } finally {
            this.f112126i.unlock();
        }
    }

    /* renamed from: r */
    private boolean m119447r(String str) {
        return this.f112124g.contains(str);
    }

    /* renamed from: s */
    private void m119448s(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m119477a(ConfigurationName.brsAgent, str);
        m119477a(ConfigurationName.brsAgentMD5, C29679ad.m119547d(str).toLowerCase());
    }

    /* renamed from: t */
    private boolean m119449t(String str) {
        return this.f112124g.contains(C29703n.m119809b(str));
    }

    /* renamed from: u */
    private boolean m119450u(String str) {
        String str2;
        if (C29682ag.m119624b(this.f112121c)) {
            str2 = this.f112121c.getPackageName() + f112120d;
        } else {
            str2 = ConfigurationName.processName;
        }
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        return this.f112121c.getSharedPreferences(C29682ag.m119663h(str2), 0).contains(C29703n.m119809b(str));
    }

    /* renamed from: a */
    public void m119473a(HarvestConfiguration harvestConfiguration) {
        if (this.f112122e.equals(harvestConfiguration)) {
            m119471a(harvestConfiguration.getFeature());
        } else {
            m119443b(harvestConfiguration);
        }
    }

    /* renamed from: c */
    public int m119486c() {
        return this.f112124g.getInt(C29703n.m119809b("crashTrails"), 20);
    }

    /* renamed from: d */
    public String m119491d() {
        return m119487c(C41468i.f150785a);
    }

    /* renamed from: e */
    public boolean m119497e() {
        Context context = this.f112121c;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f112121c.getPackageName());
        sb2.append(f112120d);
        return context.getSharedPreferences(C29682ag.m119663h(sb2.toString()), 0).contains(C29703n.m119809b(ConfigurationName.features));
    }

    /* renamed from: f */
    public int m119499f() {
        return this.f112124g.getInt(C29703n.m119809b(ConfigurationName.appVersion), -1);
    }

    /* renamed from: g */
    public int m119502g() {
        return this.f112124g.getInt(C29703n.m119809b(ConfigurationName.appVersionOfPrivacy), -1);
    }

    /* renamed from: h */
    public int m119505h() {
        if (!C29682ag.m119624b(this.f112121c)) {
            return m119442b(ConfigurationName.sdkEnabled, ConfigurationName.processName);
        }
        return m119442b(ConfigurationName.sdkEnabled, this.f112121c.getPackageName() + f112120d);
    }

    /* renamed from: i */
    public int m119508i() {
        return m119503g(ConfigurationName.betaOn);
    }

    /* renamed from: j */
    public void m119511j() {
        try {
            if (m119449t("token")) {
                this.f112122e.setToken(m119521n());
            }
            if (m119447r("deviceId")) {
                C29705p.m119822v().m119955n(m119468a("deviceId"));
            }
            if (m119449t("deviceId")) {
                this.f112122e.setTingyunId(m119523o());
                C29705p.m119822v().m119955n(m119523o());
            }
            if (m119449t("harvestIntervalInSeconds")) {
                this.f112122e.setInterval(m119455C());
            }
            if (m119449t("maxActionAgeInSeconds")) {
                this.f112122e.setActionAge(m119456D());
            }
            if (m119449t("maxActionCount")) {
                this.f112122e.setActions(m119533w());
            }
            if (m119449t("stackTraceLimit")) {
                this.f112122e.setStackDepth(m119534x());
            }
            if (m119449t("responseBodyLimit")) {
                this.f112122e.setErrRspSize(m119535y());
            }
            if (m119449t("collectNetworkErrors")) {
                this.f112122e.setEnableErrTrace(m119529s());
            }
            if (m119449t("errorLimit")) {
                this.f112122e.setErrs(m119536z());
            }
            if (m119449t("urlFilterMode")) {
                this.f112122e.setUrlFilterMode(m119453A());
            }
            if (m119449t("activityTraceThreshold")) {
                this.f112122e.setUiTraceThreshold(m119454B());
            }
            if (m119449t("harvestIntervalOnIdleInSeconds")) {
                this.f112122e.setIntervalOnIdle(m119438P());
            }
            if (m119449t("controllerInterval")) {
                this.f112122e.setControllerInterval(m119458F());
            }
            if (m119449t("hotStartThreshold")) {
                this.f112122e.setHotStartThreshold(m119460H());
            }
            if (m119449t("slowStartThreshold")) {
                this.f112122e.setSlowStartThreshold(m119461I());
            }
            if (m119449t("urlRules")) {
                this.f112122e.setUrlRules(m119463K());
            }
            if (m119449t("ignoreErrRules")) {
                this.f112122e.setIgnoreErrRules(m119464L());
            }
            if (m119449t("uiPages")) {
                this.f112122e.setUiPages(m119466N());
            }
            if (m119450u(ConfigurationName.features)) {
                C29705p.m119822v().m119907c(m119465M());
                this.f112122e.setFeature(m119465M());
            }
            if (m119450u(ConfigurationName.sdkEnabled)) {
                C29705p.m119822v().m119915d(m119505h() != 0);
            }
            if (m119449t(ConfigurationName.anrThresholdName)) {
                this.f112122e.setAnrThreshold(m119462J());
            }
            if (m119449t(ConfigurationName.betaOn)) {
                C29705p.m119822v().m119918e(m119503g(ConfigurationName.betaOn));
            }
            if (m119449t(ConfigurationName.enableBrsAgent)) {
                C29705p.m119822v().m119951l(m119494d(ConfigurationName.enableBrsAgent));
            }
            if (m119449t(ConfigurationName.brsAgent)) {
                C29705p.m119822v().m119858a(m119487c(ConfigurationName.brsAgent));
            } else {
                C29705p.m119822v().m119858a("");
            }
            if (m119449t(ConfigurationName.enableNdk)) {
                C29705p.m119822v().m119863a(m119494d(ConfigurationName.enableNdk));
            }
            if (m119449t(ConfigurationName.tyId)) {
                C29705p.m119822v().m119958o(m119487c(ConfigurationName.tyId));
            }
            if (m119449t(ConfigurationName.tyIdNew)) {
                C29705p.m119822v().m119961p(m119487c(ConfigurationName.tyIdNew));
            }
            if (m119449t(ConfigurationName.tyPlatform)) {
                C29705p.m119822v().m119927g(m119503g(ConfigurationName.tyPlatform));
                C29705p.m119822v().m119951l(m119503g(ConfigurationName.tyPlatform) == 1);
            }
            if (m119449t(ConfigurationName.apmsIssue)) {
                C29705p.m119822v().m119903b(m119487c(ConfigurationName.apmsIssue));
            }
            m119469a();
            if (m119449t(ConfigurationName.LOG_TRACK_SP_KEY)) {
                this.f112122e.setLogTrackConfig(m119481b());
            }
            if (m119449t(ConfigurationName.stackInterval)) {
                C29705p.m119822v().m119945k(m119503g(ConfigurationName.stackInterval));
            } else {
                C29705p.m119822v().m119945k(-1);
            }
            if (m119449t(ConfigurationName.httpBodyMaxSize)) {
                this.f112122e.setHttpBodyMaxSize(m119500f(ConfigurationName.httpBodyMaxSize));
            }
            if (m119449t(ConfigurationName.INITSWITCHLOG)) {
                C29705p.m119822v().m119969r(m119494d(ConfigurationName.INITSWITCHLOG));
                Log.d("TingYun", "logSwitch:" + C29705p.m119822v().m119870aG());
            } else {
                Log.d("TingYun", "logSwitch:" + C29705p.m119822v().m119870aG());
            }
            if (m119449t(ConfigurationName.UPLOADSWITCH)) {
                C29705p.m119822v().m119966q(m119494d(ConfigurationName.UPLOADSWITCH));
                Log.d("TingYun", "uploadSwitch:" + C29705p.m119822v().m119869aF());
            } else {
                Log.d("TingYun", "uploadSwitch:" + C29705p.m119822v().m119869aF());
            }
            if (m119449t(ConfigurationName.BATTERYCONFIG)) {
                C29705p.m119822v().m119971s(m119487c(ConfigurationName.BATTERYCONFIG));
            }
            f112119b.mo117454a("Loaded configuration: " + this.f112122e);
        } catch (Throwable unused) {
            this.f112125h.clear().apply();
        }
    }

    /* renamed from: k */
    public HarvestConfiguration m119514k() {
        return this.f112122e;
    }

    /* renamed from: m */
    public String m119519m() {
        return m119487c("NBSNewLensAgentDisabledVersion");
    }

    /* renamed from: n */
    public String m119521n() {
        return m119487c("token");
    }

    /* renamed from: o */
    public String m119523o() {
        return m119487c(ConfigurationName.deviceId);
    }

    /* renamed from: p */
    public String m119525p() {
        return m119487c("agentVersion");
    }

    /* renamed from: v */
    public int m119532v() {
        return m119503g("maxActionAgeInSeconds");
    }

    /* renamed from: w */
    public int m119533w() {
        return m119503g("maxActionCount");
    }

    /* renamed from: P */
    private int m119438P() {
        return m119503g("harvestIntervalOnIdleInSeconds");
    }

    /* renamed from: v */
    private void m119451v(String str) {
        m119477a("ignoreErrRules", str);
    }

    /* renamed from: w */
    private void m119452w(String str) {
        m119477a("urlRules", str);
    }

    /* renamed from: B */
    public float m119454B() {
        if (this.f112123f == null) {
            this.f112123f = m119506h("activityTraceThreshold");
        }
        Float f11 = this.f112123f;
        if (f11 != null) {
            return f11.floatValue();
        }
        return 0.0f;
    }

    /* renamed from: F */
    public int m119458F() {
        return m119503g("controllerInterval");
    }

    /* renamed from: G */
    public void m119459G() {
        this.f112126i.lock();
        try {
            m119516k("");
        } finally {
            this.f112126i.unlock();
        }
    }

    /* renamed from: H */
    public long m119460H() {
        return this.f112124g.getLong(C29703n.m119809b("hotStartThreshold"), HarvestConfiguration.HOT_START_THRESHOLD);
    }

    /* renamed from: I */
    public long m119461I() {
        return this.f112124g.getLong(C29703n.m119809b("slowStartThreshold"), 3000L);
    }

    /* renamed from: J */
    public int m119462J() {
        return this.f112124g.getInt(C29703n.m119809b(ConfigurationName.anrThresholdName), 5000);
    }

    /* renamed from: L */
    public String m119464L() {
        return m119487c("ignoreErrRules");
    }

    /* renamed from: M */
    public int m119465M() {
        if (!C29682ag.m119624b(this.f112121c)) {
            return m119442b(ConfigurationName.features, ConfigurationName.processName);
        }
        return m119442b(ConfigurationName.features, this.f112121c.getPackageName() + f112120d);
    }

    /* renamed from: O */
    public long m119467O() {
        return m119500f("disableTimeout");
    }

    /* renamed from: d */
    public void m119492d(int i11) {
        if (!C29682ag.m119624b(this.f112121c)) {
            m119441a(ConfigurationName.sdkEnabled, i11, ConfigurationName.processName);
            return;
        }
        m119441a(ConfigurationName.sdkEnabled, i11, this.f112121c.getPackageName() + f112120d);
    }

    /* renamed from: f */
    public long m119500f(String str) {
        return this.f112124g.getLong(C29703n.m119809b(str), 0L);
    }

    /* renamed from: g */
    public int m119503g(String str) {
        return this.f112124g.getInt(C29703n.m119809b(str), 0);
    }

    /* renamed from: i */
    public void m119510i(String str) {
        m119477a("NBSNewLensAgentDisabledVersion", str);
    }

    /* renamed from: k */
    public void m119516k(String str) {
        m119477a("token", str);
    }

    /* renamed from: l */
    public String m119517l() {
        return m119487c(ConfigurationName.Native_Crash_UUID);
    }

    /* renamed from: m */
    public void m119520m(String str) {
        m119477a("crossProcessId", str);
    }

    /* renamed from: n */
    public void m119522n(String str) {
        m119477a("androidIdBugWorkAround", str);
    }

    /* renamed from: o */
    public void m119524o(String str) {
        m119477a(C41199a.f149530c, str);
    }

    @Override // com.networkbench.agent.impl.harvest.HarvestAdapter, com.networkbench.agent.impl.harvest.HarvestLifecycleAware
    public void onHarvestDeviceIdError() {
        f112119b.mo117454a("onHarvestError  初始化出现错误 清除掉 缓存的feature状态!");
    }

    @Override // com.networkbench.agent.impl.harvest.HarvestAdapter, com.networkbench.agent.impl.harvest.HarvestLifecycleAware
    public void onHarvestDisconnected() {
        f112119b.mo117454a("Clearing harvest configuration.");
        m119459G();
    }

    /* renamed from: p */
    public void m119526p(String str) {
        m119477a(C41468i.f150785a, str);
    }

    /* renamed from: r */
    public String m119528r() {
        return m119487c("androidIdBugWorkAround");
    }

    /* renamed from: t */
    public long m119530t() {
        return m119500f("serverTimestamp");
    }

    /* renamed from: y */
    public int m119535y() {
        return m119503g("responseBodyLimit");
    }

    /* renamed from: z */
    public int m119536z() {
        return m119503g("errorLimit");
    }

    public C29677ab(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(C29682ag.m119663h(context.getPackageName()), 0);
        this.f112124g = sharedPreferences;
        this.f112125h = sharedPreferences.edit();
        this.f112121c = context;
    }

    /* renamed from: m */
    private void m119445m(int i11) {
        m119475a("harvestIntervalOnIdleInSeconds", i11);
    }

    /* renamed from: A */
    public int m119453A() {
        return m119503g("urlFilterMode");
    }

    /* renamed from: C */
    public long m119455C() {
        return m119531u();
    }

    /* renamed from: D */
    public int m119456D() {
        return m119532v();
    }

    /* renamed from: E */
    public String m119457E() {
        return m119487c(C41199a.f149530c);
    }

    /* renamed from: K */
    public String m119463K() {
        return m119487c("urlRules");
    }

    /* renamed from: N */
    public int m119466N() {
        return m119503g("uiPages");
    }

    /* renamed from: c */
    public void m119488c(int i11) {
        m119475a(ConfigurationName.appVersionOfPrivacy, i11);
    }

    /* renamed from: i */
    public void m119509i(int i11) {
        m119475a("urlFilterMode", i11);
    }

    /* renamed from: k */
    public void m119515k(int i11) {
        m119475a("controllerInterval", i11);
    }

    /* renamed from: l */
    public void m119518l(String str) {
        m119477a("agentVersion", str);
    }

    @Override // com.networkbench.agent.impl.harvest.HarvestAdapter, com.networkbench.agent.impl.harvest.HarvestLifecycleAware
    public void onHarvestComplete() {
        m119473a(HarvestConfiguration.getDefaultHarvestConfiguration());
    }

    @Override // com.networkbench.agent.impl.harvest.HarvestAdapter, com.networkbench.agent.impl.harvest.HarvestLifecycleAware
    public void onHarvestConnected() {
        m119443b(HarvestConfiguration.getDefaultHarvestConfiguration());
    }

    /* renamed from: x */
    public int m119534x() {
        return m119503g("stackTraceLimit");
    }

    /* renamed from: a */
    private void m119440a(NBSSessionConfig nBSSessionConfig) {
        f112119b.mo117454a("Saving sessionConfig: " + nBSSessionConfig.toString());
        m119475a(ConfigurationName.REPLAYTHRESHOLD, nBSSessionConfig.getReplayThreshold());
        m119475a(ConfigurationName.REPLAYQUALITY, nBSSessionConfig.getReplayQuality());
        m119475a(ConfigurationName.REPLAYUPLOADTYPE, nBSSessionConfig.getReplayUploadType());
        m119475a(ConfigurationName.REPLAYCACHESIZE, nBSSessionConfig.getReplayCacheSize());
        m119478a(ConfigurationName.MASK_INPUT_ENABLED, nBSSessionConfig.maskInputEnabled);
        m119478a(ConfigurationName.MASK_TEXT_ENABLED, nBSSessionConfig.maskTextEnabled);
        m119478a(ConfigurationName.MASK_IMAGE_ENABLED, nBSSessionConfig.maskImageEnabled);
        m119477a(ConfigurationName.MASK_PAGE_BLACKLIST, nBSSessionConfig.maskPageBlacklist);
        m119477a(ConfigurationName.MASK_VIEWID_BLACKLIST, nBSSessionConfig.maskViewIdBlacklist);
    }

    /* renamed from: c */
    public String m119487c(String str) {
        String strM119809b = C29703n.m119809b(str);
        if (this.f112124g.contains(strM119809b)) {
            return C29703n.m119810c(this.f112124g.getString(strM119809b, null));
        }
        return null;
    }

    /* renamed from: e */
    public boolean m119498e(String str) {
        return this.f112124g.getBoolean(C29703n.m119809b(str), true);
    }

    /* renamed from: f */
    public void m119501f(int i11) {
        m119475a("maxActionCount", i11);
    }

    /* renamed from: g */
    public void m119504g(int i11) {
        m119475a("stackTraceLimit", i11);
    }

    /* renamed from: h */
    public Float m119506h(String str) {
        if (!this.f112124g.contains(C29703n.m119809b(str))) {
            return Float.valueOf(0.0f);
        }
        return Float.valueOf(((int) (this.f112124g.getFloat(r3, 0.0f) * 100.0f)) / 100.0f);
    }

    /* renamed from: s */
    public boolean m119529s() {
        return m119494d("collectNetworkErrors");
    }

    /* renamed from: d */
    public boolean m119494d(String str) {
        return this.f112124g.getBoolean(C29703n.m119809b(str), false);
    }

    /* renamed from: e */
    public void m119495e(int i11) {
        m119475a("maxActionAgeInSeconds", i11);
    }

    /* renamed from: q */
    public String m119527q() {
        return m119487c("crossProcessId");
    }

    /* renamed from: c */
    public void m119489c(long j11) {
        m119476a("hotStartThreshold", j11);
    }

    /* renamed from: d */
    public void m119493d(long j11) {
        m119476a("slowStartThreshold", j11);
    }

    /* renamed from: e */
    public void m119496e(long j11) {
        m119476a("disableTimeout", j11);
    }

    /* renamed from: u */
    public long m119531u() {
        return m119500f("harvestIntervalInSeconds");
    }

    /* renamed from: c */
    public void m119490c(boolean z11) {
        m119478a(ConfigurationName.UPLOADSWITCH, z11);
    }

    /* renamed from: h */
    public void m119507h(int i11) {
        m119475a("responseBodyLimit", i11);
    }

    /* renamed from: a */
    public void m119469a() {
        NBSSessionConfig.initInstance(0, m119449t(ConfigurationName.REPLAYQUALITY) ? m119480b(ConfigurationName.REPLAYQUALITY, 180) : 180, m119449t(ConfigurationName.REPLAYUPLOADTYPE) ? m119503g(ConfigurationName.REPLAYUPLOADTYPE) : 0, m119449t(ConfigurationName.REPLAYCACHESIZE) ? m119503g(ConfigurationName.REPLAYCACHESIZE) : 10, Boolean.valueOf(m119449t(ConfigurationName.MASK_INPUT_ENABLED) ? m119494d(ConfigurationName.MASK_INPUT_ENABLED) : true), Boolean.valueOf(m119449t(ConfigurationName.MASK_TEXT_ENABLED) ? m119494d(ConfigurationName.MASK_TEXT_ENABLED) : false), Boolean.valueOf(m119449t(ConfigurationName.MASK_IMAGE_ENABLED) ? m119494d(ConfigurationName.MASK_IMAGE_ENABLED) : false), m119449t(ConfigurationName.MASK_PAGE_BLACKLIST) ? m119487c(ConfigurationName.MASK_PAGE_BLACKLIST) : "", m119449t(ConfigurationName.MASK_VIEWID_BLACKLIST) ? m119487c(ConfigurationName.MASK_VIEWID_BLACKLIST) : "");
        Logger.debug(f112118a, "sessionConfig: " + NBSSessionConfig.getInstance().toString());
    }

    @Override // com.networkbench.agent.impl.harvest.HarvestAdapter, com.networkbench.agent.impl.harvest.HarvestLifecycleAware
    public void onHarvestDisabled() {
    }

    /* renamed from: a */
    private void m119439a(C29574b c29574b) {
        if (C29713x.m120074c(c29574b.m118922b())) {
            Logger.debug(f112118a, "logTrackConfig is empty, not save");
            return;
        }
        Logger.debug(f112118a, "save log config:" + c29574b.m118922b());
        m119477a(ConfigurationName.LOG_TRACK_SP_KEY, c29574b.m118922b());
    }

    /* renamed from: a */
    public String m119468a(String str) {
        if (this.f112124g.contains(str)) {
            return this.f112124g.getString(str, "");
        }
        return null;
    }

    /* renamed from: a */
    public void m119471a(int i11) {
        if (C29682ag.m119624b(this.f112121c)) {
            m119441a(ConfigurationName.features, i11, this.f112121c.getPackageName() + f112120d);
            return;
        }
        m119441a(ConfigurationName.features, i11, ConfigurationName.processName);
    }

    /* renamed from: b */
    public C29574b m119481b() {
        String strM119487c = m119487c(ConfigurationName.LOG_TRACK_SP_KEY);
        Logger.debug(f112118a, "get log config from sp is:" + strM119487c);
        C29574b c29574bM118919a = C29574b.m118919a();
        if (C29713x.m120074c(strM119487c)) {
            Logger.debug(f112118a, "logTrack string is empty");
            return c29574bM118919a;
        }
        c29574bM118919a.m118923b(strM119487c);
        return c29574bM118919a;
    }

    /* renamed from: a */
    private void m119441a(String str, int i11, String str2) {
        SharedPreferences.Editor editorEdit = this.f112121c.getSharedPreferences(C29682ag.m119663h(str2), 0).edit();
        String strM119809b = C29703n.m119809b(str);
        C29245h.m117490q("saveFeatureWithProcess path:" + C29682ag.m119663h(ConfigurationName.processName));
        editorEdit.putInt(strM119809b, i11);
        editorEdit.apply();
    }

    /* renamed from: b */
    public void m119482b(int i11) {
        m119475a(ConfigurationName.appVersion, i11);
    }

    /* renamed from: b */
    public void m119484b(String str) {
        m119477a(ConfigurationName.Native_Crash_UUID, str);
    }

    /* renamed from: b */
    public int m119480b(String str, int i11) {
        return this.f112124g.getInt(C29703n.m119809b(str), i11);
    }

    /* renamed from: a */
    public void m119477a(String str, String str2) {
        this.f112126i.lock();
        try {
            this.f112125h.putString(C29703n.m119809b(str), C29703n.m119809b(str2));
            this.f112125h.apply();
        } finally {
            this.f112126i.unlock();
        }
    }

    /* renamed from: b */
    public void m119483b(long j11) {
        m119476a("harvestIntervalInSeconds", j11);
    }

    /* renamed from: b */
    private int m119442b(String str, String str2) {
        return this.f112121c.getSharedPreferences(C29682ag.m119663h(str2), 0).getInt(C29703n.m119809b(str), 0);
    }

    /* renamed from: b */
    public void m119485b(boolean z11) {
        m119478a(ConfigurationName.INITSWITCHLOG, z11);
    }

    /* renamed from: a */
    public void m119478a(String str, boolean z11) {
        this.f112126i.lock();
        try {
            this.f112125h.putBoolean(C29703n.m119809b(str), z11);
            this.f112125h.apply();
        } finally {
            this.f112126i.unlock();
        }
    }

    /* renamed from: a */
    public void m119475a(String str, int i11) {
        this.f112126i.lock();
        try {
            this.f112125h.putInt(C29703n.m119809b(str), i11);
            this.f112125h.apply();
        } finally {
            this.f112126i.unlock();
        }
    }

    /* renamed from: a */
    public void m119476a(String str, long j11) {
        this.f112126i.lock();
        try {
            this.f112125h.putLong(C29703n.m119809b(str), j11);
            this.f112125h.apply();
        } finally {
            this.f112126i.unlock();
        }
    }

    /* renamed from: a */
    public void m119474a(String str, float f11) {
        this.f112126i.lock();
        try {
            this.f112125h.putFloat(C29703n.m119809b(str), f11);
            this.f112125h.apply();
        } finally {
            this.f112126i.unlock();
        }
    }

    /* renamed from: a */
    public void m119479a(boolean z11) {
        m119478a("collectNetworkErrors", z11);
    }

    /* renamed from: a */
    public void m119472a(long j11) {
        m119476a("serverTimestamp", j11);
    }

    /* renamed from: a */
    public void m119470a(float f11) {
        this.f112123f = Float.valueOf(f11);
        m119474a("activityTraceThreshold", f11);
    }

    /* renamed from: j */
    public void m119513j(String str) {
        m119477a(ConfigurationName.deviceId, str);
    }

    /* renamed from: j */
    public void m119512j(int i11) {
        m119475a("errorLimit", i11);
    }
}
