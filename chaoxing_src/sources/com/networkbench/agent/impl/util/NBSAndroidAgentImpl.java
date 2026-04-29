package com.networkbench.agent.impl.util;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.GestureDetector;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.PrivacyDataType;
import com.networkbench.agent.impl.background.C29149a;
import com.networkbench.agent.impl.background.InterfaceC29150b;
import com.networkbench.agent.impl.background.NBSApplicationStateMonitor;
import com.networkbench.agent.impl.crash.C29220b;
import com.networkbench.agent.impl.crash.NativeCrashInterface;
import com.networkbench.agent.impl.data.C29285f;
import com.networkbench.agent.impl.data.C29289j;
import com.networkbench.agent.impl.data.p392a.C29254d;
import com.networkbench.agent.impl.data.p392a.C29261k;
import com.networkbench.agent.impl.data.p395d.GestureDetectorOnGestureListenerC29278e;
import com.networkbench.agent.impl.floatbtnmanager.C29355c;
import com.networkbench.agent.impl.fragmentadapt.C29373d;
import com.networkbench.agent.impl.fragmentadapt.C29375f;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.harvest.ApplicationInformation;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.harvest.DeviceData;
import com.networkbench.agent.impl.harvest.DeviceInformation;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.harvest.HarvestConfiguration;
import com.networkbench.agent.impl.harvest.HarvestConnection;
import com.networkbench.agent.impl.harvest.HarvestURLConnection;
import com.networkbench.agent.impl.harvest.SystemInfo;
import com.networkbench.agent.impl.harvest.p406a.C29419l;
import com.networkbench.agent.impl.harvest.p406a.EnumC29425r;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NetworkLibInit;
import com.networkbench.agent.impl.p377b.C29140j;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.p396e.C29328g;
import com.networkbench.agent.impl.p400f.C29329a;
import com.networkbench.agent.impl.p400f.C29330b;
import com.networkbench.agent.impl.p402g.C29381d;
import com.networkbench.agent.impl.p403h.p404a.C29389e;
import com.networkbench.agent.impl.p403h.p404a.C29391g;
import com.networkbench.agent.impl.p403h.p404a.GestureDetectorOnDoubleTapListenerC29390f;
import com.networkbench.agent.impl.p410i.C29438a;
import com.networkbench.agent.impl.session.NBSNetworkCallback;
import com.networkbench.agent.impl.util.p430b.C29688c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import p1096xr.C41468i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSAndroidAgentImpl implements InterfaceC29150b {

    /* renamed from: a */
    private static final String f112037a = "NBSAgent.NBSAndroidAgentImpl";

    /* renamed from: b */
    private static final InterfaceC29242e f112038b = C29243f.m117462a();

    /* renamed from: c */
    private final Context f112039c;

    /* renamed from: f */
    private C29677ab f112042f;

    /* renamed from: i */
    private DeviceInformation f112045i;

    /* renamed from: j */
    private NBSNetworkCallback f112046j;

    /* renamed from: k */
    private ApplicationInformation f112047k;

    /* renamed from: d */
    private final ArrayList<C29285f> f112040d = new ArrayList<>();

    /* renamed from: e */
    private C29289j f112041e = C29289j.f110601c;

    /* renamed from: g */
    private final Lock f112043g = new ReentrantLock();

    /* renamed from: h */
    private boolean f112044h = false;

    /* renamed from: c */
    public DeviceInformation m119265c() {
        DeviceInformation deviceInformation = this.f112045i;
        if (deviceInformation != null) {
            deviceInformation.addMisc("uid", C29705p.m119822v().m119974u());
            m119248b(this.f112045i);
            return this.f112045i;
        }
        DeviceInformation deviceInformation2 = new DeviceInformation();
        deviceInformation2.setOsName(m119255t());
        m119248b(deviceInformation2);
        m119244a(deviceInformation2);
        deviceInformation2.setAgentName("agent-android");
        deviceInformation2.setAgentVersion(NBSAgent.getVersion());
        deviceInformation2.setDeviceId(m119260y());
        if (!TextUtils.isEmpty(m119279q())) {
            deviceInformation2.addMisc("brsAgentMd5", m119279q());
        }
        String strM119974u = C29705p.m119822v().m119974u();
        String nativeVersion = "";
        if (TextUtils.isEmpty(strM119974u)) {
            try {
                Context context = this.f112039c;
                deviceInformation2.addMisc("uid", context.getSharedPreferences(C29705p.m119819m(context.getPackageName()), 0).getString("userId", ""));
            } catch (Throwable th2) {
                C29705p.f112214B.mo117455a("getDeviceInformation error :", th2);
            }
        } else {
            deviceInformation2.addMisc("uid", strM119974u);
        }
        try {
            nativeVersion = NativeCrashInterface.getNativeVersion();
        } catch (Throwable unused) {
        }
        if (!TextUtils.isEmpty(nativeVersion)) {
            deviceInformation2.addMisc("ndkversion", nativeVersion);
        }
        deviceInformation2.addMisc(C41468i.f150785a, C29705p.m119822v().m119911d());
        DeviceData.userId = strM119974u;
        this.f112045i = deviceInformation2;
        return deviceInformation2;
    }

    /* renamed from: d */
    public DeviceData m119266d() {
        DeviceData deviceData = new DeviceData();
        deviceData.setCarrier(C29705p.m119822v().m119897aw());
        deviceData.setConnectType(C29705p.m119822v().m119898ax());
        deviceData.setNetwrokType(C29705p.m119822v().m119896av());
        C29707r c29707rM119967r = C29705p.m119822v().m119967r();
        try {
            if (c29707rM119967r != null) {
                deviceData.setLatitude(c29707rM119967r.m119985a());
                deviceData.setLongitude(c29707rM119967r.m119987b());
                return deviceData;
            }
            deviceData.setLatitude(0.0d);
            deviceData.setLongitude(0.0d);
            return deviceData;
        } catch (Throwable th2) {
            f112038b.mo117455a("location is not null,but getLatitude() or getLongtitude() occur an error ", th2);
            deviceData.setLatitude(0.0d);
            deviceData.setLongitude(0.0d);
            return deviceData;
        }
    }

    /* renamed from: e */
    public ApplicationInformation m119267e() {
        ApplicationInformation applicationInformation = this.f112047k;
        if (applicationInformation != null) {
            applicationInformation.generateData();
            return this.f112047k;
        }
        ApplicationInformation applicationInformation2 = new ApplicationInformation(this.f112039c);
        this.f112047k = applicationInformation2;
        applicationInformation2.generateAppInfo();
        return this.f112047k;
    }

    /* renamed from: k */
    public boolean m119273k() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w */
    public static void m119258w() {
        try {
            new HarvestURLConnection(C29682ag.m119665i(), NBSAgent.getDeviceInformation().initUserHeaderValue(), C29705p.m119822v().m119823A()).sendDataStr(null, C29419l.m118432a(EnumC29425r.UPDATE_HINT, HarvestConnection.redirectHost, true));
        } catch (Throwable th2) {
            f112038b.mo117460d("getUpdateHintRunnable error:" + th2.getMessage());
        }
    }

    /* renamed from: y */
    private String m119260y() {
        String strM119528r = this.f112042f.m119528r();
        if (strM119528r != null) {
            return strM119528r;
        }
        String string = UUID.randomUUID().toString();
        this.f112042f.m119522n(string);
        return string;
    }

    /* renamed from: a */
    public void m119261a() {
        if (m119273k()) {
            m119246a(false);
            return;
        }
        try {
            m119264b();
            C29705p.f112227p = false;
            C29705p.f112223l = System.nanoTime();
            Harvest.start();
            if (C29705p.m119822v().m119848Z() && C29705p.f112228q == 0 && C29705p.m119822v().m119865aB()) {
                C29355c.m118140a().m118155a(C29140j.m116981a());
            }
            if (C29705p.m119822v().m119883ah()) {
                Logger.debug(f112037a, "register fragment callback");
                FragmentTrackHelper.addFragmentCallbacks(C29375f.f110985a);
                FragmentTrackHelper.addFragmentCallbacks(new C29373d());
            }
        } catch (Exception e11) {
            f112038b.mo117456a("NBSAndroidAgentImpl start() has an error : ", e11);
        }
    }

    /* renamed from: b */
    public void m119264b() {
        try {
            Harvest.addHarvestListener(this.f112042f);
            Harvest.initialize();
            Harvest.setHarvestConfiguration(this.f112042f.m119514k());
            C29328g.m118042a();
        } catch (Throwable th2) {
            C29705p.f112214B.mo117455a("initialize error :", th2);
        }
    }

    /* renamed from: f */
    public List<C29285f> m119268f() {
        ArrayList arrayList;
        synchronized (this.f112040d) {
            arrayList = new ArrayList(this.f112040d);
            this.f112040d.clear();
        }
        return arrayList;
    }

    /* renamed from: g */
    public int m119269g() {
        this.f112043g.lock();
        try {
            return this.f112042f.m119534x();
        } finally {
            this.f112043g.unlock();
        }
    }

    /* renamed from: h */
    public int m119270h() {
        this.f112043g.lock();
        try {
            return this.f112042f.m119514k().getErrRspSize();
        } finally {
            this.f112043g.unlock();
        }
    }

    /* renamed from: j */
    public void m119272j() {
        f112038b.mo117461e("PERMANENTLY DISABLING AGENT v" + NBSAgent.getVersion());
        try {
            this.f112042f.m119510i(NBSAgent.getVersion());
            try {
                m119246a(false);
            } finally {
            }
        } catch (Throwable th2) {
            try {
                m119246a(false);
                throw th2;
            } finally {
            }
        }
    }

    /* renamed from: l */
    public String m119274l() {
        String simOperator = ((TelephonyManager) this.f112039c.getSystemService("phone")).getSimOperator();
        return C29713x.m120074c(simOperator) ? "00000" : simOperator;
    }

    /* renamed from: m */
    public HarvestConfiguration m119275m() {
        C29677ab c29677ab = this.f112042f;
        if (c29677ab != null) {
            return c29677ab.m119514k();
        }
        return null;
    }

    /* renamed from: n */
    public SystemInfo m119276n() {
        SystemInfo systemInfo = new SystemInfo();
        systemInfo.setMemory(C29220b.m117307h(this.f112039c));
        systemInfo.setCpuUtilizationRateUser(0);
        systemInfo.setCpuUtilizationRateSystem(0);
        systemInfo.setCpuUtilizationRateTotal(0);
        return systemInfo;
    }

    /* renamed from: p */
    public C29677ab m119278p() {
        return this.f112042f;
    }

    /* renamed from: q */
    public String m119279q() {
        String strM119487c = this.f112042f.m119487c(ConfigurationName.brsAgentMD5);
        return TextUtils.isEmpty(strM119487c) ? "" : strM119487c;
    }

    public NBSAndroidAgentImpl(Context context) {
        Context contextM119247b = m119247b(context);
        this.f112039c = contextM119247b;
        C29677ab c29677ab = new C29677ab(contextM119247b);
        this.f112042f = c29677ab;
        c29677ab.m119511j();
        C29688c.m119730a().m119733a(new AbstractRunnableC29711v() { // from class: com.networkbench.agent.impl.util.NBSAndroidAgentImpl.1
            @Override // com.networkbench.agent.impl.util.AbstractRunnableC29711v
            public void tryCatchRun() {
                try {
                    NBSAndroidAgentImpl.f112038b.mo117460d("getVersion : " + NBSAgent.getVersion());
                    NBSAndroidAgentImpl.f112038b.mo117460d("saveState : " + NBSAndroidAgentImpl.this.f112042f.m119525p());
                    if (TextUtils.isEmpty(NBSAndroidAgentImpl.this.f112042f.m119525p())) {
                        C29705p.m119822v().m119904b(true);
                    } else if (!NBSAgent.getVersion().equals(NBSAndroidAgentImpl.this.f112042f.m119525p())) {
                        if (!NBSAndroidAgentImpl.this.f112042f.m119525p().startsWith("2.15") && !NBSAndroidAgentImpl.this.f112042f.m119525p().startsWith("2.16")) {
                            C29705p.m119822v().m119904b(true);
                        }
                    } else {
                        C29705p.m119822v().m119904b(false);
                    }
                } finally {
                    try {
                    } finally {
                    }
                }
            }
        });
        NBSApplicationStateMonitor.getInstance().addApplicationStateListener(this);
        Application applicationM119645e = C29682ag.m119645e();
        if (applicationM119645e != null && C29705p.m119822v().m119952l() && !C29355c.f110898a) {
            f112038b.mo117454a("application start to registerActivityLifecycleCallbacks");
            applicationM119645e.registerActivityLifecycleCallbacks(C29355c.m118147b());
        }
        if (applicationM119645e != null && C29705p.m119822v().m119881af()) {
            f112038b.mo117454a("application start to NBSH5ActivityLifeMonitor");
        }
        C29705p.m119822v().m119929g(C29220b.m117299b(context));
    }

    /* renamed from: t */
    private String m119255t() {
        if (m119256u()) {
            return "HarmonyOS";
        }
        return "Android";
    }

    /* renamed from: u */
    private static boolean m119256u() throws ClassNotFoundException {
        if (C29705p.m119822v().f112305e) {
            try {
                Class.forName("ohos.utils.system.SystemCapability");
                return true;
            } catch (ClassNotFoundException unused) {
            }
        }
        return false;
    }

    /* renamed from: v */
    private static void m119257v() {
        C29688c.m119730a().m119733a(new AbstractRunnableC29711v() { // from class: com.networkbench.agent.impl.util.NBSAndroidAgentImpl.3
            @Override // com.networkbench.agent.impl.util.AbstractRunnableC29711v
            public void tryCatchRun() {
                try {
                    NBSAndroidAgentImpl.m119258w();
                } catch (Throwable th2) {
                    C29245h.m117490q("getUpdateHint  has an error : " + th2.getMessage());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x */
    public void m119259x() {
        if (C29705p.m119822v().m119952l()) {
            try {
                m119264b();
                C29705p.f112227p = false;
                C29705p.f112223l = System.nanoTime();
                Harvest.start();
                C29381d.m118287a().m118290b();
                if (C29705p.m119822v().m119848Z() && C29705p.f112228q == 0 && C29705p.m119822v().m119865aB()) {
                    C29355c.m118140a().m118155a(C29140j.m116981a());
                }
                if (C29705p.m119822v().m119882ag()) {
                    f112038b.mo117461e("reStart plugin_enabled is enabled");
                }
                m119250c(C29705p.m119822v().m119833K());
            } catch (Throwable th2) {
                f112038b.mo117456a("NBSAndroidAgentImpl start() has an error : ", th2);
            }
        }
    }

    /* renamed from: i */
    public void m119271i() {
        C29705p.f112224m = System.nanoTime();
        m119246a(true);
    }

    /* renamed from: o */
    public String m119277o() {
        return C29705p.m119822v().m119843U();
    }

    /* renamed from: b */
    private void m119248b(DeviceInformation deviceInformation) {
        deviceInformation.setOsVersion(C29330b.m118055a(PrivacyDataType.PrivacyDataOSVersion));
        deviceInformation.setModel(C29330b.m118055a(PrivacyDataType.PrivacyDataManufacturerModel));
        deviceInformation.setManufacturer(C29330b.m118055a(PrivacyDataType.PrivacyDataManufacturer));
        deviceInformation.setScreenSize(C29330b.m118058b(PrivacyDataType.PrivacyDataDeviceType));
        deviceInformation.addMisc("size", Integer.valueOf(C29330b.m118059c(PrivacyDataType.PrivacyDataDeviceSize)));
    }

    /* renamed from: e */
    private static void m119252e(Context context) {
        if (C29705p.m119822v().f112238A && C29220b.m117306g(context)) {
            m119257v();
        }
    }

    /* renamed from: b */
    private static Context m119247b(Context context) {
        return context instanceof Application ? context.getApplicationContext() : context;
    }

    /* renamed from: d */
    private void m119251d(final Context context) {
        new Handler(Looper.getMainLooper()).post(new AbstractRunnableC29711v() { // from class: com.networkbench.agent.impl.util.NBSAndroidAgentImpl.2
            @Override // com.networkbench.agent.impl.util.AbstractRunnableC29711v
            public void tryCatchRun() {
                try {
                    if (C29705p.m119822v().m119954m() || C29705p.m119822v().m119930g()) {
                        NBSGestureInstrument.registerMotionEventListener(new C29391g(new GestureDetector(context, new GestureDetectorOnDoubleTapListenerC29390f(new C29389e()))));
                    }
                    if (C29705p.m119822v().m119883ah()) {
                        NBSGestureInstrument.registerMotionEventListener(new C29391g(new GestureDetector(context, new GestureDetectorOnGestureListenerC29278e())));
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.networkbench.agent.impl.background.InterfaceC29150b
    /* renamed from: b */
    public void mo117036b(C29149a c29149a) {
        m119271i();
    }

    /* renamed from: a */
    private void m119244a(DeviceInformation deviceInformation) {
        deviceInformation.setCpuArch(C29220b.m117294a());
        deviceInformation.setCpuType(C29220b.m117303d());
    }

    /* renamed from: a */
    public static Boolean m119243a(Context context, String str) {
        if (context.getPackageManager().checkPermission(str, context.getPackageName()) == -1) {
            return Boolean.FALSE;
        }
        return Boolean.TRUE;
    }

    @SuppressLint({"MissingPermission"})
    private void addLocationListener() {
    }

    /* renamed from: a */
    public void m119263a(List<C29285f> list) {
        this.f112043g.lock();
        try {
            if (this.f112041e.m117851k()) {
                long jM117852l = this.f112041e.m117852l();
                this.f112043g.unlock();
                synchronized (this.f112040d) {
                    try {
                        int size = ((int) jM117852l) - this.f112040d.size();
                        if (size > 0) {
                            Iterator<C29285f> it = list.iterator();
                            for (int i11 = 0; i11 < size && it.hasNext(); i11++) {
                                this.f112040d.add(it.next());
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        } finally {
            this.f112043g.unlock();
        }
    }

    /* renamed from: c */
    private void m119250c(Context context) {
        if (C29329a.m118049a().m118052a(PrivacyDataType.PrivacyDataNetType)) {
            return;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            f112038b.mo117454a("initNetworkMonitor error ....");
            return;
        }
        int i11 = Build.VERSION.SDK_INT;
        NBSNetworkCallback nBSNetworkCallback = new NBSNetworkCallback(connectivityManager);
        this.f112046j = nBSNetworkCallback;
        if (i11 >= 26) {
            connectivityManager.registerDefaultNetworkCallback(nBSNetworkCallback);
        } else {
            connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().build(), this.f112046j);
        }
    }

    /* renamed from: a */
    private void m119246a(boolean z11) {
        try {
            m119245a(this.f112046j);
            C29355c.m118140a().m118156b(C29140j.m116981a());
            C29254d.m117559a();
            C29261k.m117636a();
            if (z11) {
                C29705p.f112227p = true;
                Harvest.harvestNow();
            }
            C29381d.m118287a().m118291c();
            Harvest.shutdown();
            C29328g.m118046b();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public void m119262a(Context context) {
        try {
            if (this.f112042f != null && C29705p.m119822v().m119847Y() && Build.VERSION.SDK_INT < 27) {
                C29705p.m119822v().m119920e(NetworkLibInit.installNetworkMonitor());
                C29705p.f112214B.mo117454a("--->init network in : NBSAndroidAgentImpl start...");
            }
            if (C29705p.m119822v().f112239C && !C29438a.m118502a().m118508b()) {
                f112038b.mo117461e("root ca certificate validity is false, please check");
                return;
            }
            NBSAgent.start();
            C29705p.f112226o = C29220b.m117294a();
            m119251d(context);
            m119250c(context);
        } catch (Throwable th2) {
            f112038b.mo117455a("Failed to initialize the agent: ", th2);
        }
    }

    /* renamed from: a */
    private void m119245a(NBSNetworkCallback nBSNetworkCallback) {
        try {
            if (!C29329a.m118049a().m118052a(PrivacyDataType.PrivacyDataNetType) && nBSNetworkCallback != null) {
                ConnectivityManager connectivityManager = (ConnectivityManager) this.f112039c.getSystemService("connectivity");
                if (connectivityManager == null) {
                    f112038b.mo117454a("initNetworkMonitor error ....");
                } else {
                    connectivityManager.unregisterNetworkCallback(nBSNetworkCallback);
                    this.f112046j = null;
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.networkbench.agent.impl.background.InterfaceC29150b
    /* renamed from: a */
    public void mo117035a(C29149a c29149a) {
        new Handler(Looper.getMainLooper()).postDelayed(new AbstractRunnableC29711v() { // from class: com.networkbench.agent.impl.util.NBSAndroidAgentImpl.4
            @Override // com.networkbench.agent.impl.util.AbstractRunnableC29711v
            public void tryCatchRun() {
                try {
                    C29688c.m119730a().m119733a(new Runnable() { // from class: com.networkbench.agent.impl.util.NBSAndroidAgentImpl.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                NBSAndroidAgentImpl.this.m119259x();
                            } catch (Throwable th2) {
                                C29245h.m117490q("applicationForegrounded  NBSThreadExecutor.getInstance().executeRunnable has an error : " + th2.getMessage());
                            }
                        }
                    });
                } catch (Throwable th2) {
                    C29245h.m117490q("applicationForegrounded  has an error : " + th2.getMessage());
                }
            }
        }, C23470c.f86893b);
    }
}
