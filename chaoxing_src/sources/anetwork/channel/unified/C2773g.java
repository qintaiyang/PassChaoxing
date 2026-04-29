package anetwork.channel.unified;

import android.text.TextUtils;
import anet.channel.Config;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.NoAvailStrategyException;
import anet.channel.Session;
import anet.channel.SessionCenter;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.bytes.ByteArray;
import anet.channel.entity.C2638a;
import anet.channel.entity.C2640c;
import anet.channel.entity.ENV;
import anet.channel.request.Cancelable;
import anet.channel.request.Request;
import anet.channel.session.C2670d;
import anet.channel.statist.ExceptionStatistic;
import anet.channel.statist.RequestStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anet.channel.util.AppLifecycle;
import anet.channel.util.ErrorConstant;
import anet.channel.util.HttpConstant;
import anet.channel.util.HttpUrl;
import anet.channel.util.StringUtils;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.cache.C2746a;
import anetwork.channel.cache.Cache;
import anetwork.channel.cookie.C2747a;
import anetwork.channel.entity.C2763k;
import anetwork.channel.http.NetworkSdkSetting;
import com.tencent.open.utils.HttpUtils;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.http.HttpHeaders;
import p796o.C38032b;
import p904r.InterfaceC39358a;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.unified.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2773g implements InterfaceRunnableC2767a {
    public static final int MAX_RSP_BUFFER_LENGTH = 131072;
    public static final String TAG = "anet.NetworkTask";

    /* renamed from: a */
    C2778l f2668a;

    /* renamed from: b */
    Cache f2669b;

    /* renamed from: c */
    Cache.Entry f2670c;

    /* renamed from: e */
    String f2672e;

    /* renamed from: h */
    volatile AtomicBoolean f2675h;

    /* renamed from: d */
    ByteArrayOutputStream f2671d = null;

    /* renamed from: f */
    volatile Cancelable f2673f = null;

    /* renamed from: g */
    volatile boolean f2674g = false;

    /* renamed from: i */
    int f2676i = 0;

    /* renamed from: j */
    int f2677j = 0;

    /* renamed from: k */
    boolean f2678k = false;

    /* renamed from: l */
    boolean f2679l = false;

    /* renamed from: m */
    a f2680m = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anetwork.channel.unified.g$a */
    public static class a {

        /* renamed from: a */
        public int f2681a;

        /* renamed from: b */
        public Map<String, List<String>> f2682b;

        /* renamed from: c */
        public List<ByteArray> f2683c = new ArrayList();

        /* renamed from: a */
        public int m2846a(InterfaceC39358a interfaceC39358a, int i11) {
            interfaceC39358a.onResponseCode(this.f2681a, this.f2682b);
            Iterator<ByteArray> it = this.f2683c.iterator();
            int i12 = 1;
            while (it.hasNext()) {
                interfaceC39358a.mo2802a(i12, i11, it.next());
                i12++;
            }
            return i12;
        }

        /* renamed from: b */
        public void m2847b() {
            Iterator<ByteArray> it = this.f2683c.iterator();
            while (it.hasNext()) {
                it.next().recycle();
            }
        }

        public a(int i11, Map<String, List<String>> map) {
            this.f2681a = i11;
            this.f2682b = map;
        }
    }

    @Override // anet.channel.request.Cancelable
    public void cancel() {
        this.f2674g = true;
        if (this.f2673f != null) {
            this.f2673f.cancel();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f2674g) {
            return;
        }
        RequestStatistic requestStatistic = this.f2668a.f2701a.f2642f;
        requestStatistic.f_refer = this.f2672e;
        if (!NetworkStatusHelper.isConnected()) {
            if (C38032b.m156690q() && requestStatistic.statusCode != -200) {
                requestStatistic.statusCode = ErrorConstant.ERROR_NO_NETWORK;
                ThreadPoolExecutorFactory.submitScheduledTask(new RunnableC2774h(this), 1000L, TimeUnit.MILLISECONDS);
                return;
            }
            if (ALog.isPrintLog(2)) {
                ALog.m2655i(TAG, HttpUtils.NetworkUnavailableException.ERROR_INFO, this.f2668a.f2703c, "NetworkStatus", NetworkStatusHelper.getStatus());
            }
            this.f2675h.set(true);
            this.f2668a.m2848a();
            requestStatistic.isDone.set(true);
            requestStatistic.statusCode = ErrorConstant.ERROR_NO_NETWORK;
            requestStatistic.msg = ErrorConstant.getErrMsg(ErrorConstant.ERROR_NO_NETWORK);
            requestStatistic.rspEnd = System.currentTimeMillis();
            this.f2668a.f2702b.mo2803b(new DefaultFinishEvent(ErrorConstant.ERROR_NO_NETWORK, (String) null, this.f2668a.f2701a.m2806a()));
            return;
        }
        if (!C38032b.m156681h() || !GlobalAppRuntimeInfo.isAppBackground() || AppLifecycle.lastEnterBackgroundTime <= 0 || AppLifecycle.isGoingForeground || System.currentTimeMillis() - AppLifecycle.lastEnterBackgroundTime <= C38032b.m156675b() || C38032b.m156696w(this.f2668a.f2701a.m2816k()) || C38032b.m156683j(this.f2668a.f2701a.m2806a().getBizId()) || this.f2668a.f2701a.m2806a().isAllowRequestInBg()) {
            if (ALog.isPrintLog(2)) {
                C2778l c2778l = this.f2668a;
                ALog.m2655i(TAG, "exec request", c2778l.f2703c, "retryTimes", Integer.valueOf(c2778l.f2701a.f2641e));
            }
            if (C38032b.m156686m()) {
                m2845c();
                return;
            }
            try {
                Session sessionM2844b = m2844b();
                if (sessionM2844b == null) {
                    return;
                }
                m2842a(sessionM2844b, this.f2668a.f2701a.m2806a());
                return;
            } catch (Exception e11) {
                ALog.m2653e(TAG, "send request failed.", this.f2668a.f2703c, e11, new Object[0]);
                return;
            }
        }
        this.f2675h.set(true);
        this.f2668a.m2848a();
        if (ALog.isPrintLog(2)) {
            C2778l c2778l2 = this.f2668a;
            ALog.m2655i(TAG, "request forbidden in background", c2778l2.f2703c, "url", c2778l2.f2701a.m2816k());
        }
        requestStatistic.isDone.set(true);
        requestStatistic.statusCode = ErrorConstant.ERROR_REQUEST_FORBIDDEN_IN_BG;
        requestStatistic.msg = ErrorConstant.getErrMsg(ErrorConstant.ERROR_REQUEST_FORBIDDEN_IN_BG);
        requestStatistic.rspEnd = System.currentTimeMillis();
        this.f2668a.f2702b.mo2803b(new DefaultFinishEvent(ErrorConstant.ERROR_REQUEST_FORBIDDEN_IN_BG, (String) null, this.f2668a.f2701a.m2806a()));
        ExceptionStatistic exceptionStatistic = new ExceptionStatistic(ErrorConstant.ERROR_REQUEST_FORBIDDEN_IN_BG, null, "rt");
        exceptionStatistic.host = this.f2668a.f2701a.m2816k().host();
        exceptionStatistic.url = this.f2668a.f2701a.m2817l();
        AppMonitor.getInstance().commitStat(exceptionStatistic);
    }

    public C2773g(C2778l c2778l, Cache cache, Cache.Entry entry) {
        this.f2669b = null;
        this.f2670c = null;
        this.f2672e = "other";
        this.f2675h = null;
        this.f2668a = c2778l;
        this.f2675h = c2778l.f2704d;
        this.f2669b = cache;
        this.f2670c = entry;
        this.f2672e = c2778l.f2701a.m2818m().get(HttpConstant.F_REFER);
    }

    /* renamed from: a */
    private HttpUrl m2841a(HttpUrl httpUrl) {
        HttpUrl httpUrl2;
        String str = this.f2668a.f2701a.m2818m().get(HttpConstant.X_HOST_CNAME);
        return (TextUtils.isEmpty(str) || (httpUrl2 = HttpUrl.parse(httpUrl.urlString().replaceFirst(httpUrl.host(), str))) == null) ? httpUrl : httpUrl2;
    }

    /* renamed from: b */
    private Session m2844b() {
        Session throwsException;
        SessionCenter sessionCenterM2839a = m2839a();
        HttpUrl httpUrlM2816k = this.f2668a.f2701a.m2816k();
        boolean zContainsNonDefaultPort = httpUrlM2816k.containsNonDefaultPort();
        C2763k c2763k = this.f2668a.f2701a;
        RequestStatistic requestStatistic = c2763k.f2642f;
        if (c2763k.f2646j == 1 && C38032b.m156694u() && this.f2668a.f2701a.f2641e == 0 && !zContainsNonDefaultPort) {
            HttpUrl httpUrlM2841a = m2841a(httpUrlM2816k);
            try {
                throwsException = sessionCenterM2839a.getThrowsException(httpUrlM2841a, C2640c.f2113a, 0L);
            } catch (NoAvailStrategyException unused) {
                return m2837a(null, sessionCenterM2839a, httpUrlM2816k, zContainsNonDefaultPort);
            } catch (Exception unused2) {
                throwsException = null;
            }
            if (throwsException == null) {
                ThreadPoolExecutorFactory.submitPriorityTask(new RunnableC2775i(this, sessionCenterM2839a, httpUrlM2841a, requestStatistic, httpUrlM2816k, zContainsNonDefaultPort), ThreadPoolExecutorFactory.Priority.NORMAL);
                return null;
            }
            ALog.m2655i(TAG, "tryGetSession", this.f2668a.f2703c, "Session", throwsException);
            requestStatistic.spdyRequestSend = true;
            return throwsException;
        }
        return m2837a(null, sessionCenterM2839a, httpUrlM2816k, zContainsNonDefaultPort);
    }

    /* renamed from: c */
    private void m2845c() {
        SessionCenter sessionCenterM2839a = m2839a();
        HttpUrl httpUrlM2816k = this.f2668a.f2701a.m2816k();
        boolean zContainsNonDefaultPort = httpUrlM2816k.containsNonDefaultPort();
        C2763k c2763k = this.f2668a.f2701a;
        RequestStatistic requestStatistic = c2763k.f2642f;
        Request requestM2806a = c2763k.m2806a();
        if (this.f2668a.f2701a.f2646j == 1 && C38032b.m156694u() && this.f2668a.f2701a.f2641e == 0 && !zContainsNonDefaultPort) {
            sessionCenterM2839a.asyncGet(m2841a(httpUrlM2816k), C2640c.f2113a, 3000L, new C2776j(this, requestStatistic, System.currentTimeMillis(), requestM2806a, sessionCenterM2839a, httpUrlM2816k, zContainsNonDefaultPort));
            return;
        }
        m2842a(m2837a(null, sessionCenterM2839a, httpUrlM2816k, zContainsNonDefaultPort), requestM2806a);
    }

    /* renamed from: a */
    private SessionCenter m2839a() {
        String strM2807b = this.f2668a.f2701a.m2807b(C40111a.f146191a);
        if (TextUtils.isEmpty(strM2807b)) {
            return SessionCenter.getInstance();
        }
        ENV env = ENV.ONLINE;
        String strM2807b2 = this.f2668a.f2701a.m2807b(C40111a.f146192b);
        if (C40111a.f146203m.equalsIgnoreCase(strM2807b2)) {
            env = ENV.PREPARE;
        } else if ("test".equalsIgnoreCase(strM2807b2)) {
            env = ENV.TEST;
        }
        if (env != NetworkSdkSetting.CURRENT_ENV) {
            NetworkSdkSetting.CURRENT_ENV = env;
            SessionCenter.switchEnvironment(env);
        }
        Config config = Config.getConfig(strM2807b, env);
        if (config == null) {
            config = new Config.Builder().setAppkey(strM2807b).setEnv(env).setAuthCode(this.f2668a.f2701a.m2807b(C40111a.f146193c)).build();
        }
        return SessionCenter.getInstance(config);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public Session m2837a(Session session, SessionCenter sessionCenter, HttpUrl httpUrl, boolean z11) {
        C2763k c2763k = this.f2668a.f2701a;
        RequestStatistic requestStatistic = c2763k.f2642f;
        if (session == null && c2763k.m2815j() && !z11 && !NetworkStatusHelper.isProxy()) {
            session = sessionCenter.get(httpUrl, C2640c.f2114b, 0L);
        }
        if (session == null) {
            ALog.m2655i(TAG, "create HttpSession with local DNS", this.f2668a.f2703c, new Object[0]);
            session = new C2670d(GlobalAppRuntimeInfo.getContext(), new C2638a(StringUtils.concatString(httpUrl.scheme(), HttpConstant.SCHEME_SPLIT, httpUrl.host()), this.f2668a.f2703c, null));
        }
        if (requestStatistic.spdyRequestSend) {
            requestStatistic.degraded = 1;
        }
        ALog.m2655i(TAG, "tryGetHttpSession", this.f2668a.f2703c, "Session", session);
        return session;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Request m2840a(Request request) {
        Request.Builder builderNewBuilder;
        if (this.f2668a.f2701a.m2819n()) {
            String strM2737j = C2747a.m2737j(this.f2668a.f2701a.m2817l());
            if (TextUtils.isEmpty(strM2737j)) {
                builderNewBuilder = null;
            } else {
                builderNewBuilder = request.newBuilder();
                String str = request.getHeaders().get(HttpConstant.COOKIE);
                if (!TextUtils.isEmpty(str)) {
                    strM2737j = StringUtils.concatString(str, "; ", strM2737j);
                }
                builderNewBuilder.addHeader(HttpConstant.COOKIE, strM2737j);
            }
        }
        if (this.f2670c != null) {
            if (builderNewBuilder == null) {
                builderNewBuilder = request.newBuilder();
            }
            String str2 = this.f2670c.etag;
            if (str2 != null) {
                builderNewBuilder.addHeader(HttpHeaders.IF_NONE_MATCH, str2);
            }
            long j11 = this.f2670c.lastModified;
            if (j11 > 0) {
                builderNewBuilder.addHeader(HttpHeaders.IF_MODIFIED_SINCE, C2746a.m2726c(j11));
            }
        }
        if (this.f2668a.f2701a.f2641e == 0 && "weex".equalsIgnoreCase(this.f2672e)) {
            if (builderNewBuilder == null) {
                builderNewBuilder = request.newBuilder();
            }
            builderNewBuilder.setReadTimeout(3000);
        }
        return builderNewBuilder == null ? request : builderNewBuilder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m2842a(Session session, Request request) {
        if (session == null || this.f2674g) {
            return;
        }
        Request requestM2840a = m2840a(request);
        RequestStatistic requestStatistic = this.f2668a.f2701a.f2642f;
        requestStatistic.reqStart = System.currentTimeMillis();
        this.f2673f = session.request(requestM2840a, new C2777k(this, requestM2840a, requestStatistic));
    }
}
