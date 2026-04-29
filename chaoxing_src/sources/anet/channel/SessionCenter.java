package anet.channel;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.LruCache;
import anet.channel.Config;
import anet.channel.detect.C2629n;
import anet.channel.entity.C2640c;
import anet.channel.entity.ConnType;
import anet.channel.entity.ENV;
import anet.channel.p031e.C2631a;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.C2701l;
import anet.channel.strategy.ConnProtocol;
import anet.channel.strategy.IStrategyListener;
import anet.channel.strategy.StrategyCenter;
import anet.channel.strategy.dispatch.AmdcRuntimeInfo;
import anet.channel.util.ALog;
import anet.channel.util.AppLifecycle;
import anet.channel.util.C2720f;
import anet.channel.util.HttpConstant;
import anet.channel.util.HttpUrl;
import anet.channel.util.StringUtils;
import anet.channel.util.Utils;
import com.umeng.analytics.pro.C30777bt;
import com.umeng.analytics.pro.C30836f;
import java.net.ConnectException;
import java.security.InvalidParameterException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeoutException;
import org.android.spdy.SpdyAgent;
import org.android.spdy.SpdySessionKind;
import org.android.spdy.SpdyVersion;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class SessionCenter {
    public static final String TAG = "awcn.SessionCenter";

    /* renamed from: a */
    static Map<Config, SessionCenter> f1979a = new HashMap();

    /* renamed from: j */
    private static boolean f1980j = false;

    /* renamed from: b */
    Context f1981b;

    /* renamed from: c */
    String f1982c;

    /* renamed from: d */
    Config f1983d;

    /* renamed from: e */
    final C2630e f1984e = new C2630e();

    /* renamed from: f */
    final LruCache<String, SessionRequest> f1985f = new LruCache<>(32);

    /* renamed from: g */
    final C2610c f1986g = new C2610c();

    /* renamed from: h */
    final AccsSessionManager f1987h;

    /* renamed from: i */
    final C2595a f1988i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anet.channel.SessionCenter$a */
    public class C2595a implements NetworkStatusHelper.INetworkStatusChangeListener, IStrategyListener, AppLifecycle.AppLifecycleListener {

        /* renamed from: a */
        boolean f1989a;

        private C2595a() {
            this.f1989a = false;
        }

        @Override // anet.channel.util.AppLifecycle.AppLifecycleListener
        public void background() {
            ALog.m2655i(SessionCenter.TAG, "[background]", SessionCenter.this.f1982c, new Object[0]);
            if (!SessionCenter.f1980j) {
                ALog.m2654e(SessionCenter.TAG, "background not inited!", SessionCenter.this.f1982c, new Object[0]);
                return;
            }
            try {
                StrategyCenter.getInstance().saveData();
                if (AwcnConfig.isAccsSessionCreateForbiddenInBg() && "OPPO".equalsIgnoreCase(Build.BRAND)) {
                    ALog.m2655i(SessionCenter.TAG, "close session for OPPO", SessionCenter.this.f1982c, new Object[0]);
                    SessionCenter.this.f1987h.forceCloseSession(false);
                }
            } catch (Exception unused) {
            }
        }

        @Override // anet.channel.util.AppLifecycle.AppLifecycleListener
        public void forground() {
            ALog.m2655i(SessionCenter.TAG, "[forground]", SessionCenter.this.f1982c, new Object[0]);
            if (SessionCenter.this.f1981b == null || this.f1989a) {
                return;
            }
            this.f1989a = true;
            try {
                if (!SessionCenter.f1980j) {
                    ALog.m2654e(SessionCenter.TAG, "forground not inited!", SessionCenter.this.f1982c, new Object[0]);
                    return;
                }
                try {
                    if (AppLifecycle.lastEnterBackgroundTime == 0 || System.currentTimeMillis() - AppLifecycle.lastEnterBackgroundTime <= 60000) {
                        SessionCenter.this.f1987h.checkAndStartSession();
                    } else {
                        SessionCenter.this.f1987h.forceCloseSession(true);
                    }
                } catch (Exception unused) {
                } catch (Throwable th2) {
                    this.f1989a = false;
                    throw th2;
                }
                this.f1989a = false;
            } catch (Exception unused2) {
            }
        }

        @Override // anet.channel.status.NetworkStatusHelper.INetworkStatusChangeListener
        public void onNetworkStatusChanged(NetworkStatusHelper.NetworkStatus networkStatus) {
            ALog.m2654e(SessionCenter.TAG, "onNetworkStatusChanged.", SessionCenter.this.f1982c, "networkStatus", networkStatus);
            List<SessionRequest> listM2424a = SessionCenter.this.f1984e.m2424a();
            if (!listM2424a.isEmpty()) {
                for (SessionRequest sessionRequest : listM2424a) {
                    ALog.m2652d(SessionCenter.TAG, "network change, try recreate session", SessionCenter.this.f1982c, new Object[0]);
                    sessionRequest.m2374a((String) null);
                }
            }
            SessionCenter.this.f1987h.checkAndStartSession();
        }

        @Override // anet.channel.strategy.IStrategyListener
        public void onStrategyUpdated(C2701l.d dVar) {
            SessionCenter.this.m2353a(dVar);
            SessionCenter.this.f1987h.checkAndStartSession();
        }

        public /* synthetic */ C2595a(SessionCenter sessionCenter, C2613d c2613d) {
            this();
        }

        /* renamed from: a */
        public void m2359a() {
            AppLifecycle.registerLifecycleListener(this);
            NetworkStatusHelper.addStatusChangeListener(this);
            StrategyCenter.getInstance().registerListener(this);
        }

        /* renamed from: b */
        public void m2360b() {
            StrategyCenter.getInstance().unregisterListener(this);
            AppLifecycle.unregisterLifecycleListener(this);
            NetworkStatusHelper.removeStatusChangeListener(this);
        }
    }

    public static synchronized SessionCenter getInstance(String str) {
        Config configByTag;
        configByTag = Config.getConfigByTag(str);
        if (configByTag == null) {
            throw new RuntimeException("tag not exist!");
        }
        return getInstance(configByTag);
    }

    public static synchronized void init(Context context) {
        try {
            if (context == null) {
                ALog.m2654e(TAG, "context is null!", null, new Object[0]);
                throw new NullPointerException("init failed. context is null");
            }
            GlobalAppRuntimeInfo.setContext(context.getApplicationContext());
            if (!f1980j) {
                Map<Config, SessionCenter> map = f1979a;
                Config config = Config.DEFAULT_CONFIG;
                map.put(config, new SessionCenter(config));
                AppLifecycle.initialize();
                NetworkStatusHelper.startListener(context);
                if (!AwcnConfig.isTbNextLaunch()) {
                    StrategyCenter.getInstance().initialize(GlobalAppRuntimeInfo.getContext());
                }
                if (GlobalAppRuntimeInfo.isTargetProcess()) {
                    C2629n.m2421a();
                    C2631a.m2431a();
                }
                f1980j = true;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: b */
    public void m2358b(HttpUrl httpUrl, int i11, long j11, SessionGetCallback sessionGetCallback) throws Exception {
        SessionInfo sessionInfoM2392b;
        if (!f1980j) {
            ALog.m2654e(TAG, "getInternal not inited!", this.f1982c, new Object[0]);
            throw new IllegalStateException("getInternal not inited");
        }
        if (httpUrl == null) {
            throw new InvalidParameterException("httpUrl is null");
        }
        if (sessionGetCallback == null) {
            throw new InvalidParameterException("sessionGetCallback is null");
        }
        ALog.m2652d(TAG, "getInternal", this.f1982c, C30777bt.f117964aN, httpUrl.urlString(), "sessionType", i11 == C2640c.f2113a ? "LongLink" : "ShortLink", "timeout", Long.valueOf(j11));
        SessionRequest sessionRequestM2350a = m2350a(httpUrl);
        Session sessionM2423a = this.f1984e.m2423a(sessionRequestM2350a, i11);
        if (sessionM2423a != null) {
            ALog.m2652d(TAG, "get internal hit cache session", this.f1982c, C30836f.f118337aC, sessionM2423a);
            sessionGetCallback.onSessionGetSuccess(sessionM2423a);
            return;
        }
        if (this.f1983d == Config.DEFAULT_CONFIG && i11 != C2640c.f2114b) {
            sessionGetCallback.onSessionGetFail();
            return;
        }
        if (GlobalAppRuntimeInfo.isAppBackground() && i11 == C2640c.f2113a && AwcnConfig.isAccsSessionCreateForbiddenInBg() && (sessionInfoM2392b = this.f1986g.m2392b(httpUrl.host())) != null && sessionInfoM2392b.isAccs) {
            ALog.m2657w(TAG, "app background, forbid to create accs session", this.f1982c, new Object[0]);
            throw new ConnectException("accs session connecting forbidden in background");
        }
        sessionRequestM2350a.m2377b(this.f1981b, i11, C2720f.m2666a(this.f1982c), sessionGetCallback, j11);
    }

    public Session get(String str, long j11) {
        return get(HttpUrl.parse(str), C2640c.f2115c, j11);
    }

    public Session getThrowsException(String str, long j11) throws Exception {
        return m2356a(HttpUrl.parse(str), C2640c.f2115c, j11, null);
    }

    @Deprecated
    public synchronized void switchEnv(ENV env) {
        switchEnvironment(env);
    }

    public static void checkAndStartAccsSession() {
        Iterator<SessionCenter> it = f1979a.values().iterator();
        while (it.hasNext()) {
            it.next().f1987h.checkAndStartSession();
        }
    }

    public static synchronized void switchEnvironment(ENV env) {
        try {
            if (GlobalAppRuntimeInfo.getEnv() != env) {
                ALog.m2655i(TAG, "switch env", null, "old", GlobalAppRuntimeInfo.getEnv(), "new", env);
                GlobalAppRuntimeInfo.setEnv(env);
                StrategyCenter.getInstance().switchEnv();
                SpdyAgent.getInstance(GlobalAppRuntimeInfo.getContext(), SpdyVersion.SPDY3, SpdySessionKind.NONE_SESSION).switchAccsServer(env == ENV.TEST ? 0 : 1);
            }
            Iterator<Map.Entry<Config, SessionCenter>> it = f1979a.entrySet().iterator();
            while (it.hasNext()) {
                SessionCenter value = it.next().getValue();
                if (value.f1983d.getEnv() != env) {
                    ALog.m2655i(TAG, "remove instance", value.f1982c, C40111a.f146192b, value.f1983d.getEnv());
                    value.f1987h.forceCloseSession(false);
                    value.f1988i.m2360b();
                    it.remove();
                }
            }
        } finally {
        }
    }

    public void asyncGet(HttpUrl httpUrl, int i11, long j11, SessionGetCallback sessionGetCallback) {
        if (sessionGetCallback == null) {
            throw new NullPointerException("cb is null");
        }
        if (j11 <= 0) {
            throw new InvalidParameterException("timeout must > 0");
        }
        try {
            m2358b(httpUrl, i11, j11, sessionGetCallback);
        } catch (Exception unused) {
            sessionGetCallback.onSessionGetFail();
        }
    }

    public void forceRecreateAccsSession() {
        this.f1987h.forceCloseSession(true);
    }

    @Deprecated
    public Session get(String str, ConnType.TypeLevel typeLevel, long j11) {
        return get(HttpUrl.parse(str), typeLevel == ConnType.TypeLevel.SPDY ? C2640c.f2113a : C2640c.f2114b, j11);
    }

    @Deprecated
    public Session getThrowsException(String str, ConnType.TypeLevel typeLevel, long j11) throws Exception {
        return m2356a(HttpUrl.parse(str), typeLevel == ConnType.TypeLevel.SPDY ? C2640c.f2113a : C2640c.f2114b, j11, null);
    }

    public void registerAccsSessionListener(ISessionListener iSessionListener) {
        this.f1987h.registerListener(iSessionListener);
    }

    public void registerPublicKey(String str, int i11) {
        this.f1986g.m2391a(str, i11);
    }

    public void registerSessionInfo(SessionInfo sessionInfo) {
        this.f1986g.m2390a(sessionInfo);
        if (sessionInfo.isKeepAlive) {
            this.f1987h.checkAndStartSession();
        }
    }

    public void unregisterAccsSessionListener(ISessionListener iSessionListener) {
        this.f1987h.unregisterListener(iSessionListener);
    }

    public void unregisterSessionInfo(String str) {
        SessionInfo sessionInfoM2388a = this.f1986g.m2388a(str);
        if (sessionInfoM2388a == null || !sessionInfoM2388a.isKeepAlive) {
            return;
        }
        this.f1987h.checkAndStartSession();
    }

    private SessionCenter(Config config) {
        C2595a c2595a = new C2595a(this, null);
        this.f1988i = c2595a;
        this.f1981b = GlobalAppRuntimeInfo.getContext();
        this.f1983d = config;
        this.f1982c = config.getAppkey();
        c2595a.m2359a();
        this.f1987h = new AccsSessionManager(this);
        if (!config.getAppkey().equals("[default]")) {
            AmdcRuntimeInfo.setSign(new C2613d(this, config.getAppkey(), config.getSecurity()));
        }
    }

    /* renamed from: a */
    private SessionRequest m2350a(HttpUrl httpUrl) {
        String cNameByHost = StrategyCenter.getInstance().getCNameByHost(httpUrl.host());
        if (cNameByHost == null) {
            cNameByHost = httpUrl.host();
        }
        String strScheme = httpUrl.scheme();
        if (!httpUrl.isSchemeLocked()) {
            strScheme = StrategyCenter.getInstance().getSchemeByHost(cNameByHost, strScheme);
        }
        return m2357a(StringUtils.concatString(strScheme, HttpConstant.SCHEME_SPLIT, cNameByHost));
    }

    @Deprecated
    public void enterBackground() {
        AppLifecycle.onBackground();
    }

    @Deprecated
    public void enterForeground() {
        AppLifecycle.onForeground();
    }

    public static synchronized SessionCenter getInstance(Config config) {
        SessionCenter sessionCenter;
        Context appContext;
        try {
            if (config != null) {
                if (!f1980j && (appContext = Utils.getAppContext()) != null) {
                    init(appContext);
                }
                sessionCenter = f1979a.get(config);
                if (sessionCenter == null) {
                    sessionCenter = new SessionCenter(config);
                    f1979a.put(config, sessionCenter);
                }
            } else {
                throw new NullPointerException("config is null!");
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return sessionCenter;
    }

    @Deprecated
    public Session get(HttpUrl httpUrl, ConnType.TypeLevel typeLevel, long j11) {
        return get(httpUrl, typeLevel == ConnType.TypeLevel.SPDY ? C2640c.f2113a : C2640c.f2114b, j11);
    }

    public Session getThrowsException(HttpUrl httpUrl, int i11, long j11) throws Exception {
        return m2356a(httpUrl, i11, j11, null);
    }

    @Deprecated
    public Session getThrowsException(HttpUrl httpUrl, ConnType.TypeLevel typeLevel, long j11) throws Exception {
        return m2356a(httpUrl, typeLevel == ConnType.TypeLevel.SPDY ? C2640c.f2113a : C2640c.f2114b, j11, null);
    }

    public Session get(HttpUrl httpUrl, int i11, long j11) {
        try {
            return m2356a(httpUrl, i11, j11, null);
        } catch (NoAvailStrategyException e11) {
            ALog.m2655i(TAG, "[Get]" + e11.getMessage(), this.f1982c, null, "url", httpUrl.urlString());
            return null;
        } catch (ConnectException e12) {
            ALog.m2654e(TAG, "[Get]connect exception", this.f1982c, "errMsg", e12.getMessage(), "url", httpUrl.urlString());
            return null;
        } catch (InvalidParameterException e13) {
            ALog.m2653e(TAG, "[Get]param url is invalid", this.f1982c, e13, "url", httpUrl);
            return null;
        } catch (TimeoutException e14) {
            ALog.m2653e(TAG, "[Get]timeout exception", this.f1982c, e14, "url", httpUrl.urlString());
            return null;
        } catch (Exception e15) {
            ALog.m2653e(TAG, "[Get]" + e15.getMessage(), this.f1982c, null, "url", httpUrl.urlString());
            return null;
        }
    }

    /* renamed from: a */
    public Session m2356a(HttpUrl httpUrl, int i11, long j11, SessionGetCallback sessionGetCallback) throws Exception {
        SessionInfo sessionInfoM2392b;
        if (!f1980j) {
            ALog.m2654e(TAG, "getInternal not inited!", this.f1982c, new Object[0]);
            throw new IllegalStateException("getInternal not inited");
        }
        if (httpUrl != null) {
            ALog.m2652d(TAG, "getInternal", this.f1982c, C30777bt.f117964aN, httpUrl.urlString(), "sessionType", i11 == C2640c.f2113a ? "LongLink" : "ShortLink", "timeout", Long.valueOf(j11));
            SessionRequest sessionRequestM2350a = m2350a(httpUrl);
            Session sessionM2423a = this.f1984e.m2423a(sessionRequestM2350a, i11);
            if (sessionM2423a != null) {
                ALog.m2652d(TAG, "get internal hit cache session", this.f1982c, C30836f.f118337aC, sessionM2423a);
                return sessionM2423a;
            }
            if (this.f1983d == Config.DEFAULT_CONFIG && i11 != C2640c.f2114b) {
                if (sessionGetCallback == null) {
                    return null;
                }
                sessionGetCallback.onSessionGetFail();
                return null;
            }
            if (GlobalAppRuntimeInfo.isAppBackground() && i11 == C2640c.f2113a && AwcnConfig.isAccsSessionCreateForbiddenInBg() && (sessionInfoM2392b = this.f1986g.m2392b(httpUrl.host())) != null && sessionInfoM2392b.isAccs) {
                ALog.m2657w(TAG, "app background, forbid to create accs session", this.f1982c, new Object[0]);
                throw new ConnectException("accs session connecting forbidden in background");
            }
            sessionRequestM2350a.m2370a(this.f1981b, i11, C2720f.m2666a(this.f1982c), sessionGetCallback, j11);
            if (sessionGetCallback != null || j11 <= 0 || (i11 != C2640c.f2115c && sessionRequestM2350a.m2376b() != i11)) {
                return sessionM2423a;
            }
            sessionRequestM2350a.m2369a(j11);
            Session sessionM2423a2 = this.f1984e.m2423a(sessionRequestM2350a, i11);
            if (sessionM2423a2 != null) {
                return sessionM2423a2;
            }
            throw new ConnectException("session connecting failed or timeout");
        }
        throw new InvalidParameterException("httpUrl is null");
    }

    @Deprecated
    public static synchronized SessionCenter getInstance() {
        Context appContext;
        try {
            if (!f1980j && (appContext = Utils.getAppContext()) != null) {
                init(appContext);
            }
            SessionCenter sessionCenter = null;
            for (Map.Entry<Config, SessionCenter> entry : f1979a.entrySet()) {
                SessionCenter value = entry.getValue();
                if (entry.getKey() != Config.DEFAULT_CONFIG) {
                    return value;
                }
                sessionCenter = value;
            }
            return sessionCenter;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Deprecated
    public static synchronized void init(Context context, String str) {
        init(context, str, GlobalAppRuntimeInfo.getEnv());
    }

    public static synchronized void init(Context context, String str, ENV env) {
        try {
            if (context != null) {
                Config config = Config.getConfig(str, env);
                if (config == null) {
                    config = new Config.Builder().setAppkey(str).setEnv(env).build();
                }
                init(context, config);
            } else {
                ALog.m2654e(TAG, "context is null!", null, new Object[0]);
                throw new NullPointerException("init failed. context is null");
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: b */
    private void m2355b(C2701l.b bVar) {
        int i11;
        ALog.m2655i(TAG, "find effectNow", this.f1982c, "host", bVar.f2384a);
        C2701l.a[] aVarArr = bVar.f2391h;
        String[] strArr = bVar.f2389f;
        for (Session session : this.f1984e.m2425a(m2357a(StringUtils.buildKey(bVar.f2386c, bVar.f2384a)))) {
            if (!session.getConnType().isHttpType()) {
                int i12 = 0;
                while (true) {
                    if (i12 < strArr.length) {
                        if (session.getIp().equals(strArr[i12])) {
                            while (true) {
                                if (i11 < aVarArr.length) {
                                    i11 = (session.getPort() == aVarArr[i11].f2376a && session.getConnType().equals(ConnType.valueOf(ConnProtocol.valueOf(aVarArr[i11])))) ? 0 : i11 + 1;
                                } else {
                                    if (ALog.isPrintLog(2)) {
                                        ALog.m2655i(TAG, "aisle not match", session.f1968p, "port", Integer.valueOf(session.getPort()), "connType", session.getConnType(), "aisle", Arrays.toString(aVarArr));
                                    }
                                    session.close(true);
                                }
                            }
                        } else {
                            i12++;
                        }
                    } else {
                        if (ALog.isPrintLog(2)) {
                            ALog.m2655i(TAG, "ip not match", session.f1968p, "session ip", session.getIp(), "ips", Arrays.toString(strArr));
                        }
                        session.close(true);
                    }
                }
            }
        }
    }

    public static synchronized void init(Context context, Config config) {
        if (context == null) {
            ALog.m2654e(TAG, "context is null!", null, new Object[0]);
            throw new NullPointerException("init failed. context is null");
        }
        if (config != null) {
            init(context);
            if (!f1979a.containsKey(config)) {
                f1979a.put(config, new SessionCenter(config));
            }
        } else {
            ALog.m2654e(TAG, "paramter config is null!", null, new Object[0]);
            throw new NullPointerException("init failed. config is null");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m2353a(C2701l.d dVar) {
        try {
            for (C2701l.b bVar : dVar.f2399b) {
                if (bVar.f2394k) {
                    m2355b(bVar);
                }
                if (bVar.f2388e != null) {
                    m2352a(bVar);
                }
            }
        } catch (Exception e11) {
            ALog.m2653e(TAG, "checkStrategy failed", this.f1982c, e11, new Object[0]);
        }
    }

    /* renamed from: a */
    private void m2352a(C2701l.b bVar) {
        for (Session session : this.f1984e.m2425a(m2357a(StringUtils.buildKey(bVar.f2386c, bVar.f2384a)))) {
            if (!StringUtils.isStringEqual(session.f1964l, bVar.f2388e)) {
                ALog.m2655i(TAG, "unit change", session.f1968p, "session unit", session.f1964l, "unit", bVar.f2388e);
                session.close(true);
            }
        }
    }

    /* renamed from: a */
    public SessionRequest m2357a(String str) {
        SessionRequest sessionRequest;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this.f1985f) {
            try {
                sessionRequest = this.f1985f.get(str);
                if (sessionRequest == null) {
                    sessionRequest = new SessionRequest(str, this);
                    this.f1985f.put(str, sessionRequest);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return sessionRequest;
    }
}
