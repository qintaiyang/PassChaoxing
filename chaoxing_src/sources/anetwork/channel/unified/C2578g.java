package anetwork.channel.unified;

import android.text.TextUtils;
import anet.channel.Config;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.NoAvailStrategyException;
import anet.channel.Session;
import anet.channel.SessionCenter;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.bytes.ByteArray;
import anet.channel.entity.C2443a;
import anet.channel.entity.C2445c;
import anet.channel.entity.ENV;
import anet.channel.request.Cancelable;
import anet.channel.request.Request;
import anet.channel.session.C2475d;
import anet.channel.statist.ExceptionStatistic;
import anet.channel.statist.RequestStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.dispatch.DispatchConstants;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anet.channel.util.AppLifecycle;
import anet.channel.util.ErrorConstant;
import anet.channel.util.HttpConstant;
import anet.channel.util.HttpUrl;
import anet.channel.util.StringUtils;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.cache.C2551a;
import anetwork.channel.cache.Cache;
import anetwork.channel.cookie.C2552a;
import anetwork.channel.entity.C2568k;
import anetwork.channel.http.NetworkSdkSetting;
import com.alipay.sdk.app.PayTask;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import p291o.C6301b;
import p326r.InterfaceC6725a;
import p347t.C7227a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.unified.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2578g implements InterfaceRunnableC2572a {
    public static final int MAX_RSP_BUFFER_LENGTH = 131072;
    public static final String TAG = "anet.NetworkTask";

    /* renamed from: a */
    C2583l f1938a;

    /* renamed from: b */
    Cache f1939b;

    /* renamed from: c */
    Cache.Entry f1940c;

    /* renamed from: e */
    String f1942e;

    /* renamed from: h */
    volatile AtomicBoolean f1945h;

    /* renamed from: d */
    ByteArrayOutputStream f1941d = null;

    /* renamed from: f */
    volatile Cancelable f1943f = null;

    /* renamed from: g */
    volatile boolean f1944g = false;

    /* renamed from: i */
    int f1946i = 0;

    /* renamed from: j */
    int f1947j = 0;

    /* renamed from: k */
    boolean f1948k = false;

    /* renamed from: l */
    boolean f1949l = false;

    /* renamed from: m */
    a f1950m = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anetwork.channel.unified.g$a */
    public static class a {

        /* renamed from: a */
        public int f1951a;

        /* renamed from: b */
        public Map<String, List<String>> f1952b;

        /* renamed from: c */
        public List<ByteArray> f1953c = new ArrayList();

        /* renamed from: a */
        public int m1910a(InterfaceC6725a interfaceC6725a, int i9) {
            interfaceC6725a.onResponseCode(this.f1951a, this.f1952b);
            Iterator<ByteArray> it = this.f1953c.iterator();
            int i10 = 1;
            while (it.hasNext()) {
                interfaceC6725a.mo1866a(i10, i9, it.next());
                i10++;
            }
            return i10;
        }

        /* renamed from: b */
        public void m1911b() {
            Iterator<ByteArray> it = this.f1953c.iterator();
            while (it.hasNext()) {
                it.next().recycle();
            }
        }

        public a(int i9, Map<String, List<String>> map) {
            this.f1951a = i9;
            this.f1952b = map;
        }
    }

    @Override // anet.channel.request.Cancelable
    public void cancel() {
        this.f1944g = true;
        if (this.f1943f != null) {
            this.f1943f.cancel();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f1944g) {
            return;
        }
        RequestStatistic requestStatistic = this.f1938a.f1971a.f1912f;
        requestStatistic.f_refer = this.f1942e;
        if (!NetworkStatusHelper.isConnected()) {
            if (C6301b.m21041q() && requestStatistic.statusCode != -200) {
                requestStatistic.statusCode = ErrorConstant.ERROR_NO_NETWORK;
                ThreadPoolExecutorFactory.submitScheduledTask(new RunnableC2579h(this), 1000L, TimeUnit.MILLISECONDS);
                return;
            }
            if (ALog.isPrintLog(2)) {
                ALog.m1719i(TAG, "network unavailable", this.f1938a.f1973c, "NetworkStatus", NetworkStatusHelper.getStatus());
            }
            this.f1945h.set(true);
            this.f1938a.m1912a();
            requestStatistic.isDone.set(true);
            requestStatistic.statusCode = ErrorConstant.ERROR_NO_NETWORK;
            requestStatistic.msg = ErrorConstant.getErrMsg(ErrorConstant.ERROR_NO_NETWORK);
            requestStatistic.rspEnd = System.currentTimeMillis();
            this.f1938a.f1972b.mo1867b(new DefaultFinishEvent(ErrorConstant.ERROR_NO_NETWORK, (String) null, this.f1938a.f1971a.m1870a()));
            return;
        }
        if (!C6301b.m21032h() || !GlobalAppRuntimeInfo.isAppBackground() || AppLifecycle.lastEnterBackgroundTime <= 0 || AppLifecycle.isGoingForeground || System.currentTimeMillis() - AppLifecycle.lastEnterBackgroundTime <= C6301b.m21026b() || C6301b.m21047w(this.f1938a.f1971a.m1880k()) || C6301b.m21034j(this.f1938a.f1971a.m1870a().getBizId()) || this.f1938a.f1971a.m1870a().isAllowRequestInBg()) {
            if (ALog.isPrintLog(2)) {
                C2583l c2583l = this.f1938a;
                ALog.m1719i(TAG, "exec request", c2583l.f1973c, "retryTimes", Integer.valueOf(c2583l.f1971a.f1911e));
            }
            if (C6301b.m21037m()) {
                m1909c();
                return;
            }
            try {
                Session sessionM1908b = m1908b();
                if (sessionM1908b == null) {
                    return;
                }
                m1906a(sessionM1908b, this.f1938a.f1971a.m1870a());
                return;
            } catch (Exception e10) {
                ALog.m1717e(TAG, "send request failed.", this.f1938a.f1973c, e10, new Object[0]);
                return;
            }
        }
        this.f1945h.set(true);
        this.f1938a.m1912a();
        if (ALog.isPrintLog(2)) {
            C2583l c2583l2 = this.f1938a;
            ALog.m1719i(TAG, "request forbidden in background", c2583l2.f1973c, "url", c2583l2.f1971a.m1880k());
        }
        requestStatistic.isDone.set(true);
        requestStatistic.statusCode = ErrorConstant.ERROR_REQUEST_FORBIDDEN_IN_BG;
        requestStatistic.msg = ErrorConstant.getErrMsg(ErrorConstant.ERROR_REQUEST_FORBIDDEN_IN_BG);
        requestStatistic.rspEnd = System.currentTimeMillis();
        this.f1938a.f1972b.mo1867b(new DefaultFinishEvent(ErrorConstant.ERROR_REQUEST_FORBIDDEN_IN_BG, (String) null, this.f1938a.f1971a.m1870a()));
        ExceptionStatistic exceptionStatistic = new ExceptionStatistic(ErrorConstant.ERROR_REQUEST_FORBIDDEN_IN_BG, null, "rt");
        exceptionStatistic.host = this.f1938a.f1971a.m1880k().host();
        exceptionStatistic.url = this.f1938a.f1971a.m1881l();
        AppMonitor.getInstance().commitStat(exceptionStatistic);
    }

    public C2578g(C2583l c2583l, Cache cache, Cache.Entry entry) {
        this.f1939b = null;
        this.f1940c = null;
        this.f1942e = DispatchConstants.OTHER;
        this.f1945h = null;
        this.f1938a = c2583l;
        this.f1945h = c2583l.f1974d;
        this.f1939b = cache;
        this.f1940c = entry;
        this.f1942e = c2583l.f1971a.m1882m().get(HttpConstant.F_REFER);
    }

    /* renamed from: a */
    private HttpUrl m1905a(HttpUrl httpUrl) {
        HttpUrl httpUrl2;
        String str = this.f1938a.f1971a.m1882m().get(HttpConstant.X_HOST_CNAME);
        return (TextUtils.isEmpty(str) || (httpUrl2 = HttpUrl.parse(httpUrl.urlString().replaceFirst(httpUrl.host(), str))) == null) ? httpUrl : httpUrl2;
    }

    /* renamed from: b */
    private Session m1908b() {
        Session throwsException;
        SessionCenter sessionCenterM1903a = m1903a();
        HttpUrl httpUrlM1880k = this.f1938a.f1971a.m1880k();
        boolean zContainsNonDefaultPort = httpUrlM1880k.containsNonDefaultPort();
        C2568k c2568k = this.f1938a.f1971a;
        RequestStatistic requestStatistic = c2568k.f1912f;
        if (c2568k.f1916j == 1 && C6301b.m21045u() && this.f1938a.f1971a.f1911e == 0 && !zContainsNonDefaultPort) {
            HttpUrl httpUrlM1905a = m1905a(httpUrlM1880k);
            try {
                throwsException = sessionCenterM1903a.getThrowsException(httpUrlM1905a, C2445c.f1383a, 0L);
            } catch (NoAvailStrategyException unused) {
                return m1901a(null, sessionCenterM1903a, httpUrlM1880k, zContainsNonDefaultPort);
            } catch (Exception unused2) {
                throwsException = null;
            }
            if (throwsException == null) {
                ThreadPoolExecutorFactory.submitPriorityTask(new RunnableC2580i(this, sessionCenterM1903a, httpUrlM1905a, requestStatistic, httpUrlM1880k, zContainsNonDefaultPort), ThreadPoolExecutorFactory.Priority.NORMAL);
                return null;
            }
            ALog.m1719i(TAG, "tryGetSession", this.f1938a.f1973c, "Session", throwsException);
            requestStatistic.spdyRequestSend = true;
            return throwsException;
        }
        return m1901a(null, sessionCenterM1903a, httpUrlM1880k, zContainsNonDefaultPort);
    }

    /* renamed from: c */
    private void m1909c() {
        SessionCenter sessionCenterM1903a = m1903a();
        HttpUrl httpUrlM1880k = this.f1938a.f1971a.m1880k();
        boolean zContainsNonDefaultPort = httpUrlM1880k.containsNonDefaultPort();
        C2568k c2568k = this.f1938a.f1971a;
        RequestStatistic requestStatistic = c2568k.f1912f;
        Request requestM1870a = c2568k.m1870a();
        if (this.f1938a.f1971a.f1916j == 1 && C6301b.m21045u() && this.f1938a.f1971a.f1911e == 0 && !zContainsNonDefaultPort) {
            sessionCenterM1903a.asyncGet(m1905a(httpUrlM1880k), C2445c.f1383a, PayTask.f7964j, new C2581j(this, requestStatistic, System.currentTimeMillis(), requestM1870a, sessionCenterM1903a, httpUrlM1880k, zContainsNonDefaultPort));
            return;
        }
        m1906a(m1901a(null, sessionCenterM1903a, httpUrlM1880k, zContainsNonDefaultPort), requestM1870a);
    }

    /* renamed from: a */
    private SessionCenter m1903a() {
        String strM1871b = this.f1938a.f1971a.m1871b(C7227a.f22661a);
        if (TextUtils.isEmpty(strM1871b)) {
            return SessionCenter.getInstance();
        }
        ENV env = ENV.ONLINE;
        String strM1871b2 = this.f1938a.f1971a.m1871b(C7227a.f22662b);
        if (C7227a.f22673m.equalsIgnoreCase(strM1871b2)) {
            env = ENV.PREPARE;
        } else if ("test".equalsIgnoreCase(strM1871b2)) {
            env = ENV.TEST;
        }
        if (env != NetworkSdkSetting.CURRENT_ENV) {
            NetworkSdkSetting.CURRENT_ENV = env;
            SessionCenter.switchEnvironment(env);
        }
        Config config = Config.getConfig(strM1871b, env);
        if (config == null) {
            config = new Config.Builder().setAppkey(strM1871b).setEnv(env).setAuthCode(this.f1938a.f1971a.m1871b(C7227a.f22663c)).build();
        }
        return SessionCenter.getInstance(config);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public Session m1901a(Session session, SessionCenter sessionCenter, HttpUrl httpUrl, boolean z9) {
        C2568k c2568k = this.f1938a.f1971a;
        RequestStatistic requestStatistic = c2568k.f1912f;
        if (session == null && c2568k.m1879j() && !z9 && !NetworkStatusHelper.isProxy()) {
            session = sessionCenter.get(httpUrl, C2445c.f1384b, 0L);
        }
        if (session == null) {
            ALog.m1719i(TAG, "create HttpSession with local DNS", this.f1938a.f1973c, new Object[0]);
            session = new C2475d(GlobalAppRuntimeInfo.getContext(), new C2443a(StringUtils.concatString(httpUrl.scheme(), HttpConstant.SCHEME_SPLIT, httpUrl.host()), this.f1938a.f1973c, null));
        }
        if (requestStatistic.spdyRequestSend) {
            requestStatistic.degraded = 1;
        }
        ALog.m1719i(TAG, "tryGetHttpSession", this.f1938a.f1973c, "Session", session);
        return session;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Request m1904a(Request request) {
        Request.Builder builderNewBuilder;
        if (this.f1938a.f1971a.m1883n()) {
            String strM1801j = C2552a.m1801j(this.f1938a.f1971a.m1881l());
            if (TextUtils.isEmpty(strM1801j)) {
                builderNewBuilder = null;
            } else {
                builderNewBuilder = request.newBuilder();
                String str = request.getHeaders().get(HttpConstant.COOKIE);
                if (!TextUtils.isEmpty(str)) {
                    strM1801j = StringUtils.concatString(str, "; ", strM1801j);
                }
                builderNewBuilder.addHeader(HttpConstant.COOKIE, strM1801j);
            }
        }
        if (this.f1940c != null) {
            if (builderNewBuilder == null) {
                builderNewBuilder = request.newBuilder();
            }
            String str2 = this.f1940c.etag;
            if (str2 != null) {
                builderNewBuilder.addHeader("If-None-Match", str2);
            }
            long j9 = this.f1940c.lastModified;
            if (j9 > 0) {
                builderNewBuilder.addHeader("If-Modified-Since", C2551a.m1790c(j9));
            }
        }
        if (this.f1938a.f1971a.f1911e == 0 && "weex".equalsIgnoreCase(this.f1942e)) {
            if (builderNewBuilder == null) {
                builderNewBuilder = request.newBuilder();
            }
            builderNewBuilder.setReadTimeout(3000);
        }
        return builderNewBuilder == null ? request : builderNewBuilder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m1906a(Session session, Request request) {
        if (session == null || this.f1944g) {
            return;
        }
        Request requestM1904a = m1904a(request);
        RequestStatistic requestStatistic = this.f1938a.f1971a.f1912f;
        requestStatistic.reqStart = System.currentTimeMillis();
        this.f1943f = session.request(requestM1904a, new C2582k(this, requestM1904a, requestStatistic));
    }
}
