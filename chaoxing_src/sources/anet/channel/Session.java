package anet.channel;

import android.content.Context;
import android.text.TextUtils;
import anet.channel.entity.C2638a;
import anet.channel.entity.C2639b;
import anet.channel.entity.ConnType;
import anet.channel.entity.EventCb;
import anet.channel.request.Cancelable;
import anet.channel.request.Request;
import anet.channel.statist.SessionStatistic;
import anet.channel.strategy.IConnStrategy;
import anet.channel.strategy.StrategyCenter;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anet.channel.util.HttpConstant;
import anet.channel.util.HttpHelper;
import anet.channel.util.StringUtils;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.android.spdy.SpdyAgent;
import org.android.spdy.SpdyErrorException;
import org.android.spdy.SpdySessionKind;
import org.android.spdy.SpdyVersion;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class Session implements Comparable<Session> {

    /* renamed from: v */
    static ExecutorService f1952v = Executors.newSingleThreadExecutor();

    /* renamed from: a */
    protected Context f1953a;

    /* renamed from: c */
    protected String f1955c;

    /* renamed from: d */
    protected String f1956d;

    /* renamed from: e */
    protected String f1957e;

    /* renamed from: f */
    protected String f1958f;

    /* renamed from: g */
    protected int f1959g;

    /* renamed from: h */
    protected String f1960h;

    /* renamed from: i */
    protected int f1961i;

    /* renamed from: j */
    protected ConnType f1962j;

    /* renamed from: k */
    protected IConnStrategy f1963k;

    /* renamed from: m */
    protected boolean f1965m;

    /* renamed from: o */
    protected Runnable f1967o;

    /* renamed from: p */
    public final String f1968p;

    /* renamed from: q */
    public final SessionStatistic f1969q;

    /* renamed from: r */
    protected int f1970r;

    /* renamed from: s */
    protected int f1971s;

    /* renamed from: x */
    private Future<?> f1975x;

    /* renamed from: b */
    Map<EventCb, Integer> f1954b = new LinkedHashMap();

    /* renamed from: w */
    private boolean f1974w = false;

    /* renamed from: l */
    protected String f1964l = null;

    /* renamed from: n */
    protected int f1966n = 6;

    /* renamed from: t */
    protected boolean f1972t = false;

    /* renamed from: u */
    protected boolean f1973u = true;

    /* renamed from: y */
    private List<Long> f1976y = null;

    /* renamed from: z */
    private long f1977z = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anet.channel.Session$a */
    public static class C2594a {
        public static final int AUTHING = 3;
        public static final int AUTH_FAIL = 5;
        public static final int AUTH_SUCC = 4;
        public static final int CONNECTED = 0;
        public static final int CONNECTING = 1;
        public static final int CONNETFAIL = 2;
        public static final int DISCONNECTED = 6;
        public static final int DISCONNECTING = 7;

        /* renamed from: a */
        static final String[] f1978a = {"CONNECTED", "CONNECTING", "CONNETFAIL", "AUTHING", "AUTH_SUCC", "AUTH_FAIL", "DISCONNECTED", "DISCONNECTING"};

        /* renamed from: a */
        public static String m2349a(int i11) {
            return f1978a[i11];
        }
    }

    public void checkAvailable() {
        ping(true);
    }

    public abstract void close();

    public void close(boolean z11) {
        this.f1972t = z11;
        close();
    }

    public abstract Runnable getRecvTimeOutRunnable();

    public abstract boolean isAvailable();

    public synchronized void notifyStatus(int i11, C2639b c2639b) {
        ALog.m2654e("awcn.Session", "notifyStatus", this.f1968p, "status", C2594a.m2349a(i11));
        if (i11 == this.f1966n) {
            ALog.m2655i("awcn.Session", "ignore notifyStatus", this.f1968p, new Object[0]);
            return;
        }
        this.f1966n = i11;
        if (i11 == 0) {
            handleCallbacks(1, c2639b);
        } else if (i11 == 2) {
            handleCallbacks(256, c2639b);
        } else if (i11 == 4) {
            this.f1964l = StrategyCenter.getInstance().getUnitByHost(this.f1956d);
            handleCallbacks(512, c2639b);
        } else if (i11 == 5) {
            handleCallbacks(1024, c2639b);
        } else if (i11 == 6) {
            onDisconnect();
            if (!this.f1974w) {
                handleCallbacks(2, c2639b);
            }
        }
    }

    public void ping(boolean z11) {
    }

    public abstract Cancelable request(Request request, RequestCb requestCb);

    public static void configTnetALog(Context context, String str, int i11, int i12) throws SpdyErrorException, UnsatisfiedLinkError {
        SpdyAgent spdyAgent = SpdyAgent.getInstance(context, SpdyVersion.SPDY3, SpdySessionKind.NONE_SESSION);
        if (spdyAgent == null || !SpdyAgent.checkLoadSucc()) {
            ALog.m2654e("agent null or configTnetALog load so fail!!!", null, "loadso", Boolean.valueOf(SpdyAgent.checkLoadSucc()));
        } else {
            spdyAgent.configLogFile(str, i11, i12);
        }
    }

    public void cancelTimeout() {
        Future<?> future;
        if (this.f1967o == null || (future = this.f1975x) == null) {
            return;
        }
        future.cancel(true);
    }

    @Override // java.lang.Comparable
    public int compareTo(Session session) {
        return ConnType.compare(this.f1962j, session.f1962j);
    }

    public IConnStrategy getConnStrategy() {
        return this.f1963k;
    }

    public ConnType getConnType() {
        return this.f1962j;
    }

    public String getHost() {
        return this.f1955c;
    }

    public String getIp() {
        return this.f1957e;
    }

    public int getPort() {
        return this.f1959g;
    }

    public String getRealHost() {
        return this.f1956d;
    }

    public String getUnit() {
        return this.f1964l;
    }

    public void handleCallbacks(int i11, C2639b c2639b) {
        f1952v.submit(new RunnableC2604b(this, i11, c2639b));
    }

    public void handleResponseHeaders(Request request, Map<String, List<String>> map) {
        try {
            if (map.containsKey(HttpConstant.X_SWITCH_UNIT)) {
                String singleHeaderFieldByKey = HttpHelper.getSingleHeaderFieldByKey(map, HttpConstant.X_SWITCH_UNIT);
                if (TextUtils.isEmpty(singleHeaderFieldByKey)) {
                    singleHeaderFieldByKey = null;
                }
                if (StringUtils.isStringEqual(this.f1964l, singleHeaderFieldByKey)) {
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.f1977z > 60000) {
                    StrategyCenter.getInstance().forceRefreshStrategy(request.getHost());
                    this.f1977z = jCurrentTimeMillis;
                }
            }
        } catch (Exception unused) {
        }
    }

    public void ping(boolean z11, int i11) {
    }

    public void registerEventcb(int i11, EventCb eventCb) {
        Map<EventCb, Integer> map = this.f1954b;
        if (map != null) {
            map.put(eventCb, Integer.valueOf(i11));
        }
    }

    public void setPingTimeout(int i11) {
        if (this.f1967o == null) {
            this.f1967o = getRecvTimeOutRunnable();
        }
        cancelTimeout();
        Runnable runnable = this.f1967o;
        if (runnable != null) {
            this.f1975x = ThreadPoolExecutorFactory.submitScheduledTask(runnable, i11, TimeUnit.MILLISECONDS);
        }
    }

    public String toString() {
        return "Session@[" + this.f1968p + '|' + this.f1962j + ']';
    }

    public void unReceiveEventCb(EventCb eventCb) {
        Map<EventCb, Integer> map = this.f1954b;
        if (map != null) {
            map.remove(eventCb);
        }
    }

    public Session(Context context, C2638a c2638a) {
        boolean z11 = false;
        this.f1965m = false;
        this.f1953a = context;
        String strM2447a = c2638a.m2447a();
        this.f1957e = strM2447a;
        this.f1958f = strM2447a;
        this.f1959g = c2638a.m2448b();
        this.f1962j = c2638a.m2449c();
        String strM2452f = c2638a.m2452f();
        this.f1955c = strM2452f;
        this.f1956d = strM2452f.substring(strM2452f.indexOf(HttpConstant.SCHEME_SPLIT) + 3);
        this.f1971s = c2638a.m2451e();
        this.f1970r = c2638a.m2450d();
        IConnStrategy iConnStrategy = c2638a.f2105a;
        this.f1963k = iConnStrategy;
        if (iConnStrategy != null && iConnStrategy.getIpType() == -1) {
            z11 = true;
        }
        this.f1965m = z11;
        this.f1968p = c2638a.m2454h();
        SessionStatistic sessionStatistic = new SessionStatistic(c2638a);
        this.f1969q = sessionStatistic;
        sessionStatistic.host = this.f1956d;
    }

    public void handleResponseCode(Request request, int i11) {
        if (request.getHeaders().containsKey(HttpConstant.X_PV) && i11 >= 500 && i11 < 600) {
            synchronized (this) {
                try {
                    if (this.f1976y == null) {
                        this.f1976y = new LinkedList();
                    }
                    if (this.f1976y.size() < 5) {
                        this.f1976y.add(Long.valueOf(System.currentTimeMillis()));
                    } else {
                        long jLongValue = this.f1976y.remove(0).longValue();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (jCurrentTimeMillis - jLongValue <= 60000) {
                            StrategyCenter.getInstance().forceRefreshStrategy(request.getHost());
                            this.f1976y.clear();
                        } else {
                            this.f1976y.add(Long.valueOf(jCurrentTimeMillis));
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public void connect() {
    }

    public void onDisconnect() {
    }

    public void sendCustomFrame(int i11, byte[] bArr, int i12) {
    }
}
