package com.networkbench.agent.impl.harvest;

import android.text.TextUtils;
import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.NBSAppAgent;
import com.networkbench.agent.impl.crash.p390b.C29221a;
import com.networkbench.agent.impl.crash.p390b.C29222b;
import com.networkbench.agent.impl.data.C29285f;
import com.networkbench.agent.impl.data.C29286g;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.p415m.C29535c;
import com.networkbench.agent.impl.p415m.C29540h;
import com.networkbench.agent.impl.plugin.p421f.C29593c;
import com.networkbench.agent.impl.plugin.p421f.C29594d;
import com.networkbench.agent.impl.plugin.p421f.C29598h;
import com.networkbench.agent.impl.socket.AbstractC29647p;
import com.networkbench.agent.impl.socket.C29648q;
import com.networkbench.agent.impl.util.C29677ab;
import com.networkbench.agent.impl.util.C29680ae;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.p430b.C29690e;
import com.networkbench.agent.impl.webview.p432b.C29721a;
import com.networkbench.agent.impl.webview.p432b.C29724d;
import com.networkbench.agent.impl.webview.p432b.C29726f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class Harvest {

    /* renamed from: b */
    protected HarvestData f111055b;
    private HarvestConnection harvestConnection;
    private HarvestTimer harvestTimer;
    private Harvester harvester;
    private static final InterfaceC29242e log = C29243f.m117462a();

    /* renamed from: a */
    protected static Harvest f111054a = new Harvest();
    private static final Collection<HarvestLifecycleAware> unregisteredLifecycleListeners = new ArrayList();
    private static final HarvestableCache activityTraceCache = new HarvestableCache();
    public static C29540h mSessionInfo = new C29540h();
    public static volatile String currentActivityOrFragmentName = "";
    public static volatile String currentActivity = "";
    public boolean disable = false;
    private HarvestConfiguration configuration = HarvestConfiguration.getDefaultHarvestConfiguration();
    public C29222b actionAndInteractions = new C29222b();

    public static synchronized void addActionAndInteraction(String str, String str2, String str3) {
        if (C29705p.m119822v().m119878ac() < 0) {
            return;
        }
        C29221a c29221a = new C29221a(ScreenNameManager.getCurrentScreenName(), str, str3, str2);
        C29222b c29222b = f111054a.actionAndInteractions;
        if (c29222b != null) {
            c29222b.m117321a(c29221a);
            log.mo117454a("harvester add actionAndInteraction " + ScreenNameManager.getCurrentScreenName() + "," + str + "," + str2 + "," + str3);
        }
    }

    public static int addHttpTransaction(ActionData actionData) {
        if (isDisabled() || !isHttp_network_enabled() || f111054a.getHarvestData() == null) {
            return -2;
        }
        if (actionData.calcTotalTime() >= C29705p.f112218a) {
            return 0;
        }
        ActionDatas actionDatas = f111054a.getHarvestData().getActionDatas();
        f111054a.getHarvester().expireHttpTransactions();
        int actions = f111054a.getConfiguration().getActions();
        if (C29598h.f111754a && actionData.getStatusCode() == 200 && actionData.getUrl().startsWith("http")) {
            C29594d c29594d = new C29594d(actionData);
            C29598h.m119057a(c29594d);
            c29594d.m119066d();
        } else {
            if (actionDatas.count() >= actions) {
                return -1;
            }
            actionDatas.add(actionData);
        }
        C29245h.m117478e("addHttpTransaction  SceneRegisterObserver.after_net : " + C29598h.f111754a);
        return 0;
    }

    public static boolean isDisabled() {
        try {
            if (isInitialized() && f111054a.getHarvester() != null) {
                return f111054a.getHarvester().isDisabled();
            }
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    public synchronized void disableSdk(long j11) {
        try {
            if (!isDisabled()) {
                NBSAgent.disable();
            }
            new C29677ab(C29705p.m119822v().m119833K()).m119496e(j11 + System.currentTimeMillis());
            C29705p.m119822v().m119907c(0);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void shutdownHarvester() {
        this.harvestTimer = null;
        this.harvester = null;
        this.f111055b.reset();
    }

    public static void addHarvestListener(HarvestLifecycleAware harvestLifecycleAware) {
        if (harvestLifecycleAware == null) {
            log.mo117460d("Harvest: Argument to addHarvestListener cannot be null.");
        } else if (isInitialized()) {
            f111054a.getHarvester().addHarvestListener(harvestLifecycleAware);
        } else {
            if (isUnregisteredListener(harvestLifecycleAware)) {
                return;
            }
            addUnregisteredListener(harvestLifecycleAware);
        }
    }

    public static void addHttpError(ActionData actionData, C29285f c29285f) {
        if (c29285f == null) {
            return;
        }
        actionData.setErrorInfo(c29285f.m117817m(), c29285f.m117809e());
        if (C29598h.f111755b && c29285f.m117814j().startsWith("http")) {
            C29593c c29593c = new C29593c(actionData, c29285f);
            C29598h.m119057a(c29593c);
            c29593c.m119066d();
        } else {
            addHttpErrorForScene(c29285f);
            addHttpTransaction(actionData);
        }
        try {
            if (C29705p.m119822v().m119870aG()) {
                NetworkPerfMetrics networkPerfMetrics = new NetworkPerfMetrics();
                networkPerfMetrics.getActionDatas().add(actionData);
                networkPerfMetrics.getErrorDatas().m117826a(c29285f);
                NBSAppAgent.debugLog(networkPerfMetrics.asJsonObject().toString(), "TingyunSDK_network");
            }
        } catch (Throwable th2) {
            C29245h.m117490q("addNetwork action debuglog has error :" + th2.getMessage());
        }
    }

    public static void addHttpErrorForScene(C29285f c29285f) {
        try {
            Harvester harvester = f111054a.getHarvester();
            if (f111054a.shouldCollectNetworkErrors() && !isDisabled() && isHttp_network_enabled() && f111054a.getHarvestData() != null) {
                C29286g httpErrors = f111054a.getHarvestData().getHttpErrors();
                if (harvester != null) {
                    harvester.expireHttpErrors();
                }
                if (httpErrors.m117829c() >= f111054a.getConfiguration().getErrs()) {
                    httpErrors.m117825a(0);
                }
                httpErrors.m117826a(c29285f);
            }
        } catch (Throwable unused) {
        }
    }

    public static void addHttpTransactionForScene(ActionData actionData) {
        if (f111054a.getHarvestData().getActionDatas().count() >= f111054a.getConfiguration().getActions()) {
            C29680ae.m119551a(actionData);
        } else if (f111054a.getHarvestData() != null) {
            f111054a.getHarvestData().getActionDatas().add(actionData);
        }
    }

    private static void addUnregisteredListener(HarvestLifecycleAware harvestLifecycleAware) {
        if (harvestLifecycleAware == null) {
            return;
        }
        Collection<HarvestLifecycleAware> collection = unregisteredLifecycleListeners;
        synchronized (collection) {
            collection.add(harvestLifecycleAware);
        }
    }

    public static int getActionFailureThreshold() {
        return f111054a.getConfiguration().getActionFailureThreshold();
    }

    public static int getActivityTraceCacheSize() {
        return activityTraceCache.getSize();
    }

    public static Harvest getInstance() {
        return f111054a;
    }

    public static void harvestNow() {
        try {
            HarvestTimer harvestTimer = f111054a.getHarvestTimer();
            if (harvestTimer != null) {
                harvestTimer.tickNow();
            }
            mSessionInfo.m118814b((int) TimeUnit.SECONDS.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS));
            C29535c.m118781a(mSessionInfo);
            mSessionInfo.m118817d();
        } catch (Throwable th2) {
            log.mo117454a("harvestNow has a Exception: " + th2.toString());
        }
    }

    public static void initialize() {
        f111054a.initializeHarvester();
        registerUnregisteredListeners();
    }

    public static boolean isInitialized() {
        Harvest harvest = f111054a;
        return (harvest == null || harvest.getHarvester() == null) ? false : true;
    }

    private static boolean isUnregisteredListener(HarvestLifecycleAware harvestLifecycleAware) {
        if (harvestLifecycleAware == null) {
            return false;
        }
        return unregisteredLifecycleListeners.contains(harvestLifecycleAware);
    }

    private static void registerUnregisteredListeners() {
        Iterator<HarvestLifecycleAware> it = unregisteredLifecycleListeners.iterator();
        while (it.hasNext()) {
            addHarvestListener(it.next());
        }
        unregisteredLifecycleListeners.clear();
    }

    public static void removeHarvestListener(HarvestLifecycleAware harvestLifecycleAware) {
        if (harvestLifecycleAware == null) {
            log.mo117460d("Harvest: Argument to removeHarvestListener cannot be null.");
        } else if (isInitialized()) {
            f111054a.getHarvester().removeHarvestListener(harvestLifecycleAware);
        } else if (isUnregisteredListener(harvestLifecycleAware)) {
            removeUnregisteredListener(harvestLifecycleAware);
        }
    }

    private static void removeUnregisteredListener(HarvestLifecycleAware harvestLifecycleAware) {
        if (harvestLifecycleAware == null) {
            return;
        }
        Collection<HarvestLifecycleAware> collection = unregisteredLifecycleListeners;
        synchronized (collection) {
            collection.remove(harvestLifecycleAware);
        }
    }

    public static void setInstance(Harvest harvest) {
        f111054a = harvest;
    }

    public static void setPeriod(long j11) {
        f111054a.getHarvestTimer().setPeriod(j11);
    }

    public static void start() {
        f111054a.getHarvestTimer().start();
        mSessionInfo.m118811a((int) TimeUnit.SECONDS.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS));
    }

    public static void stop() {
        Harvest harvest = f111054a;
        if (harvest == null || harvest.getHarvestTimer() == null) {
            log.mo117461e("instance == null || instance.getHarvestTimer() == null");
        } else {
            f111054a.getHarvestTimer().stop();
        }
    }

    public void createHarvester() {
        if (this.harvestConnection == null) {
            this.harvestConnection = new HarvestConnection();
        }
        if (this.f111055b == null) {
            this.f111055b = new HarvestData();
        }
        Harvester harvester = new Harvester();
        this.harvester = harvester;
        harvester.setHarvestConnection(this.harvestConnection);
        this.harvester.setHarvestData(this.f111055b);
        this.harvestTimer = new HarvestTimer(this.harvester);
    }

    public HarvestConfiguration getConfiguration() {
        return this.configuration;
    }

    public HarvestConnection getHarvestConnection() {
        return this.harvestConnection;
    }

    public HarvestData getHarvestData() {
        return this.f111055b;
    }

    public HarvestTimer getHarvestTimer() {
        return this.harvestTimer;
    }

    public Harvester getHarvester() {
        return this.harvester;
    }

    public C29690e getSchedule() {
        return this.harvester.getScheduleSingleThread();
    }

    public void initCrashActions() {
        if (this.actionAndInteractions == null) {
            this.actionAndInteractions = new C29222b();
        }
    }

    public void setConfiguration(HarvestConfiguration harvestConfiguration) {
        try {
            this.configuration.reconfigure(harvestConfiguration);
            try {
                this.harvestTimer.setPeriod(TimeUnit.MILLISECONDS.convert(this.configuration.getInterval(), TimeUnit.SECONDS));
            } catch (Throwable unused) {
            }
            C29705p.m119822v().m119853a(this.configuration.getInterval());
            C29705p.m119822v().m119953m(this.configuration.isPluginSwitch());
            this.harvester.setConfiguration(this.configuration);
        } catch (Throwable unused2) {
        }
    }

    public void setHarvestData(HarvestData harvestData) {
        this.f111055b = harvestData;
    }

    public void setHarvester(Harvester harvester) {
        this.harvester = harvester;
    }

    public boolean shouldCollectNetworkErrors() {
        return this.configuration.isEnableErrTrace();
    }

    public static void addJsError(C29721a c29721a) {
        if (isDisabled() || !isWebView_enabled()) {
            return;
        }
        C29726f webViewPerfMetrics = f111054a.getHarvestData().getWebViewPerfMetrics();
        int actions = f111054a.getConfiguration().getActions();
        if (webViewPerfMetrics.m120268b().m120146b() >= actions) {
            log.mo117461e("Maximum number of webviewTransaction (" + actions + ") reached. WebViewTransaction dropped.");
            return;
        }
        log.mo117454a("add JsError begin: jserror:" + c29721a.toString());
        webViewPerfMetrics.m120269c().m120145a(c29721a);
    }

    public static void addPagePerfData(C29724d c29724d) {
        if (isDisabled() || !isWebView_enabled()) {
            return;
        }
        addActionAndInteraction(c29724d.m120168a(), null, null);
        C29726f webViewPerfMetrics = f111054a.getHarvestData().getWebViewPerfMetrics();
        int actions = f111054a.getConfiguration().getActions();
        if (webViewPerfMetrics.m120268b().m120146b() >= actions) {
            log.mo117461e("Maximum number of webviewTransaction (" + actions + ") reached. WebViewTransaction dropped.");
            return;
        }
        log.mo117454a("addPagePerfData begin");
        webViewPerfMetrics.m120268b().m120145a(c29724d);
    }

    public static void addSocketDatasInfo(AbstractC29647p abstractC29647p) {
        if (isDisabled() || !C29705p.m119822v().m119847Y()) {
            return;
        }
        C29648q socketDatas = f111054a.getHarvestData().getSocketDatas();
        int actions = f111054a.getConfiguration().getActions();
        if (socketDatas.m119215c() >= actions) {
            log.mo117461e("Maximum number of transactions (" + actions + ") reached. socketdata dropped.");
            return;
        }
        if (abstractC29647p.m119210m() > 150000) {
            log.mo117454a("timeelapsed is over 150000 ");
        } else {
            socketDatas.m119212a(abstractC29647p);
        }
    }

    public static boolean isAnr_enabled() {
        return C29705p.m119822v().m119848Z();
    }

    public static boolean isCdn_enabled() {
        return C29705p.m119822v().m119877ab();
    }

    public static boolean isCrash_enabled() {
        return C29705p.m119822v().m119879ad();
    }

    public static boolean isHttp_network_enabled() {
        try {
            return C29705p.m119822v().m119846X();
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean isUI_enabled() {
        return C29705p.m119822v().m119883ah();
    }

    public static boolean isUser_action_enabled() {
        return C29705p.m119822v().m119876aa();
    }

    public static boolean isWebView_enabled() {
        return C29705p.m119822v().m119881af();
    }

    public static void setHarvestConfiguration(HarvestConfiguration harvestConfiguration) {
        if (!isInitialized()) {
            log.mo117460d("Cannot configure Harvester before initialization.");
            new Exception().printStackTrace();
        } else {
            f111054a.setConfiguration(harvestConfiguration);
        }
    }

    public static boolean shouldCollectActivityTraces() {
        if (isDisabled()) {
            return false;
        }
        if (isInitialized() && f111054a.getConfiguration().getUiTraces() <= 0) {
            return false;
        }
        return true;
    }

    public static void shutdown() {
        if (!isInitialized()) {
            return;
        }
        stop();
        f111054a.shutdownHarvester();
    }

    public void initializeHarvester() {
        createHarvester();
        this.harvester.setConfiguration(f111054a.getConfiguration());
    }

    public static synchronized void addActionAndInteraction(String str, String str2) {
        if (C29705p.m119822v().m119878ac() < 0) {
            return;
        }
        C29221a c29221a = new C29221a(str, str2, null, null);
        C29222b c29222b = f111054a.actionAndInteractions;
        if (c29222b != null) {
            c29222b.m117321a(c29221a);
            log.mo117454a("add actionAndInteraction " + ScreenNameManager.getCurrentScreenName() + "," + str2);
        }
    }

    public static synchronized boolean addActionAndInteraction(String str) {
        if (TextUtils.isEmpty(str)) {
            if (C29705p.m119822v().m119948k()) {
                C29245h.m117473b(" leaveBreadcrumb is Empty ! ", new Object[0]);
            }
            return false;
        }
        if (str.length() > 110) {
            str = str.substring(0, 110);
            if (C29705p.m119822v().m119948k()) {
                C29245h.m117473b(" leaveBreadcrumb 超过限定超短, 截取前100单位  : " + str, new Object[0]);
            }
        }
        if (C29705p.m119822v().m119841S() <= 0) {
            if (C29705p.m119822v().m119948k()) {
                C29245h.m117473b("Breadcrumb was Add failed  because the MobileAgentApp not init", new Object[0]);
            }
            return false;
        }
        C29221a c29221a = new C29221a(str, null, null, null);
        C29222b c29222b = f111054a.actionAndInteractions;
        if (c29222b != null) {
            c29222b.m117321a(c29221a);
            log.mo117454a("Breadcrumb: " + str + " was added to the breadcrumb list");
        }
        return true;
    }
}
