package anet.channel.session;

import android.content.Context;
import android.text.TextUtils;
import anet.channel.AwcnConfig;
import anet.channel.Config;
import anet.channel.DataFrameCb;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.IAuth;
import anet.channel.RequestCb;
import anet.channel.Session;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.bytes.ByteArray;
import anet.channel.bytes.C2609a;
import anet.channel.entity.C2638a;
import anet.channel.entity.C2639b;
import anet.channel.entity.ConnType;
import anet.channel.heartbeat.HeartbeatManager;
import anet.channel.heartbeat.IHeartbeat;
import anet.channel.heartbeat.RunnableC2648c;
import anet.channel.request.C2661c;
import anet.channel.request.Cancelable;
import anet.channel.request.Request;
import anet.channel.security.ISecurity;
import anet.channel.statist.ExceptionStatistic;
import anet.channel.statist.RequestStatistic;
import anet.channel.statist.SessionMonitor;
import anet.channel.statist.SessionStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.ConnEvent;
import anet.channel.strategy.StrategyCenter;
import anet.channel.strategy.utils.C2708d;
import anet.channel.util.ALog;
import anet.channel.util.ErrorConstant;
import anet.channel.util.HttpHelper;
import anet.channel.util.Utils;
import bf.C2967t;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.taobao.accs.common.Constants;
import com.umeng.analytics.pro.C30836f;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mt.C37812b;
import org.android.spdy.RequestPriority;
import org.android.spdy.SessionCb;
import org.android.spdy.SessionInfo;
import org.android.spdy.SpdyAgent;
import org.android.spdy.SpdyByteArray;
import org.android.spdy.SpdyDataProvider;
import org.android.spdy.SpdyErrorException;
import org.android.spdy.SpdyRequest;
import org.android.spdy.SpdySession;
import org.android.spdy.SpdySessionKind;
import org.android.spdy.SpdyVersion;
import org.android.spdy.SuperviseConnectInfo;
import org.android.spdy.SuperviseData;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class TnetSpdySession extends Session implements SessionCb {

    /* renamed from: A */
    protected long f2233A;

    /* renamed from: B */
    protected int f2234B;

    /* renamed from: C */
    protected DataFrameCb f2235C;

    /* renamed from: D */
    protected IHeartbeat f2236D;

    /* renamed from: E */
    protected IAuth f2237E;

    /* renamed from: F */
    protected String f2238F;

    /* renamed from: G */
    protected ISecurity f2239G;

    /* renamed from: H */
    private int f2240H;

    /* renamed from: I */
    private boolean f2241I;

    /* renamed from: w */
    protected SpdyAgent f2242w;

    /* renamed from: x */
    protected SpdySession f2243x;

    /* renamed from: y */
    protected volatile boolean f2244y;

    /* renamed from: z */
    protected long f2245z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anet.channel.session.TnetSpdySession$a */
    public class C2666a extends C2667a {

        /* renamed from: b */
        private Request f2247b;

        /* renamed from: c */
        private RequestCb f2248c;

        /* renamed from: d */
        private int f2249d = 0;

        /* renamed from: e */
        private long f2250e = 0;

        @Override // anet.channel.session.C2667a, org.android.spdy.Spdycb
        public void spdyDataChunkRecvCB(SpdySession spdySession, boolean z11, long j11, SpdyByteArray spdyByteArray, Object obj) {
            if (ALog.isPrintLog(1)) {
                ALog.m2652d("awcn.TnetSpdySession", "spdyDataChunkRecvCB", this.f2247b.getSeq(), C37812b.f139587j, Integer.valueOf(spdyByteArray.getDataLength()), "fin", Boolean.valueOf(z11));
            }
            this.f2250e += spdyByteArray.getDataLength();
            this.f2247b.f2186a.recDataSize += spdyByteArray.getDataLength();
            IHeartbeat iHeartbeat = TnetSpdySession.this.f2236D;
            if (iHeartbeat != null) {
                iHeartbeat.reSchedule();
            }
            if (this.f2248c != null) {
                ByteArray byteArrayM2386a = C2609a.a.f2035a.m2386a(spdyByteArray.getByteArray(), spdyByteArray.getDataLength());
                spdyByteArray.recycle();
                this.f2248c.onDataReceive(byteArrayM2386a, z11);
            }
            TnetSpdySession.this.handleCallbacks(32, null);
        }

        @Override // anet.channel.session.C2667a, org.android.spdy.Spdycb
        public void spdyStreamCloseCallback(SpdySession spdySession, long j11, int i11, Object obj, SuperviseData superviseData) {
            String msg;
            if (ALog.isPrintLog(1)) {
                ALog.m2652d("awcn.TnetSpdySession", "spdyStreamCloseCallback", this.f2247b.getSeq(), "streamId", Long.valueOf(j11), Constants.KEY_ERROR_CODE, Integer.valueOf(i11));
            }
            if (i11 != 0) {
                this.f2249d = ErrorConstant.ERROR_TNET_REQUEST_FAIL;
                msg = ErrorConstant.formatMsg(ErrorConstant.ERROR_TNET_REQUEST_FAIL, String.valueOf(i11));
                if (i11 != -2005) {
                    AppMonitor.getInstance().commitStat(new ExceptionStatistic(ErrorConstant.ERROR_TNET_EXCEPTION, msg, this.f2247b.f2186a, null));
                }
                ALog.m2654e("awcn.TnetSpdySession", "spdyStreamCloseCallback error", this.f2247b.getSeq(), C30836f.f118337aC, TnetSpdySession.this.f1968p, "status code", Integer.valueOf(i11), "URL", this.f2247b.getHttpUrl().simpleUrlString());
            } else {
                msg = "SUCCESS";
            }
            this.f2247b.f2186a.tnetErrorCode = i11;
            m2538a(superviseData, this.f2249d, msg);
            RequestCb requestCb = this.f2248c;
            if (requestCb != null) {
                requestCb.onFinish(this.f2249d, msg, this.f2247b.f2186a);
            }
            if (i11 == -2004) {
                if (!TnetSpdySession.this.f2244y) {
                    TnetSpdySession.this.ping(true);
                }
                if (TnetSpdySession.m2534e(TnetSpdySession.this) >= 2) {
                    ConnEvent connEvent = new ConnEvent();
                    connEvent.isSuccess = false;
                    connEvent.isAccs = TnetSpdySession.this.f2241I;
                    StrategyCenter.getInstance().notifyConnEvent(((Session) TnetSpdySession.this).f1956d, ((Session) TnetSpdySession.this).f1963k, connEvent);
                    TnetSpdySession.this.close(true);
                }
            }
        }

        public C2666a(Request request, RequestCb requestCb) {
            this.f2247b = request;
            this.f2248c = requestCb;
        }

        /* renamed from: a */
        private void m2538a(SuperviseData superviseData, int i11, String str) {
            try {
                this.f2247b.f2186a.rspEnd = System.currentTimeMillis();
                if (this.f2247b.f2186a.isDone.get()) {
                    return;
                }
                if (i11 > 0) {
                    this.f2247b.f2186a.ret = 1;
                }
                this.f2247b.f2186a.statusCode = i11;
                this.f2247b.f2186a.msg = str;
                if (superviseData != null) {
                    this.f2247b.f2186a.rspEnd = superviseData.responseEnd;
                    this.f2247b.f2186a.sendBeforeTime = superviseData.sendStart - superviseData.requestStart;
                    RequestStatistic requestStatistic = this.f2247b.f2186a;
                    requestStatistic.sendDataTime = superviseData.sendEnd - requestStatistic.sendStart;
                    this.f2247b.f2186a.firstDataTime = superviseData.responseStart - superviseData.sendEnd;
                    this.f2247b.f2186a.recDataTime = superviseData.responseEnd - superviseData.responseStart;
                    this.f2247b.f2186a.sendDataSize = superviseData.bodySize + superviseData.compressSize;
                    this.f2247b.f2186a.recDataSize = this.f2250e + superviseData.recvUncompressSize;
                    this.f2247b.f2186a.reqHeadInflateSize = superviseData.uncompressSize;
                    this.f2247b.f2186a.reqHeadDeflateSize = superviseData.compressSize;
                    this.f2247b.f2186a.reqBodyInflateSize = superviseData.bodySize;
                    this.f2247b.f2186a.reqBodyDeflateSize = superviseData.bodySize;
                    this.f2247b.f2186a.rspHeadDeflateSize = superviseData.recvCompressSize;
                    this.f2247b.f2186a.rspHeadInflateSize = superviseData.recvUncompressSize;
                    this.f2247b.f2186a.rspBodyDeflateSize = superviseData.recvBodySize;
                    this.f2247b.f2186a.rspBodyInflateSize = this.f2250e;
                    if (this.f2247b.f2186a.contentLength == 0) {
                        this.f2247b.f2186a.contentLength = superviseData.originContentLength;
                    }
                    SessionStatistic sessionStatistic = TnetSpdySession.this.f1969q;
                    sessionStatistic.recvSizeCount += superviseData.recvBodySize + superviseData.recvCompressSize;
                    sessionStatistic.sendSizeCount += superviseData.bodySize + superviseData.compressSize;
                }
            } catch (Exception unused) {
            }
        }

        @Override // anet.channel.session.C2667a, org.android.spdy.Spdycb
        public void spdyOnStreamResponse(SpdySession spdySession, long j11, Map<String, List<String>> map, Object obj) {
            this.f2247b.f2186a.firstDataTime = System.currentTimeMillis() - this.f2247b.f2186a.sendStart;
            this.f2249d = HttpHelper.parseStatusCode(map);
            TnetSpdySession.this.f2240H = 0;
            ALog.m2655i("awcn.TnetSpdySession", "", this.f2247b.getSeq(), HiAnalyticsConstant.HaKey.BI_KEY_RESULT, Integer.valueOf(this.f2249d));
            ALog.m2655i("awcn.TnetSpdySession", "", this.f2247b.getSeq(), "response headers", map);
            RequestCb requestCb = this.f2248c;
            if (requestCb != null) {
                requestCb.onResponseCode(this.f2249d, HttpHelper.cloneMap(map));
            }
            TnetSpdySession.this.handleCallbacks(16, null);
            this.f2247b.f2186a.contentEncoding = HttpHelper.getSingleHeaderFieldByKey(map, "Content-Encoding");
            this.f2247b.f2186a.contentType = HttpHelper.getSingleHeaderFieldByKey(map, "Content-Type");
            this.f2247b.f2186a.contentLength = HttpHelper.parseContentLength(map);
            this.f2247b.f2186a.serverRT = HttpHelper.parseServerRT(map);
            TnetSpdySession.this.handleResponseCode(this.f2247b, this.f2249d);
            TnetSpdySession.this.handleResponseHeaders(this.f2247b, map);
            IHeartbeat iHeartbeat = TnetSpdySession.this.f2236D;
            if (iHeartbeat != null) {
                iHeartbeat.reSchedule();
            }
        }
    }

    /* renamed from: e */
    public static /* synthetic */ int m2534e(TnetSpdySession tnetSpdySession) {
        int i11 = tnetSpdySession.f2240H + 1;
        tnetSpdySession.f2240H = i11;
        return i11;
    }

    @Override // anet.channel.Session
    public void onDisconnect() {
        this.f2244y = false;
    }

    @Override // anet.channel.Session
    public void ping(boolean z11) {
        ping(z11, this.f1971s);
    }

    @Override // anet.channel.Session
    public void sendCustomFrame(int i11, byte[] bArr, int i12) {
        SpdySession spdySession;
        try {
            if (this.f2235C == null) {
                return;
            }
            ALog.m2654e("awcn.TnetSpdySession", "sendCustomFrame", this.f1968p, "dataId", Integer.valueOf(i11), "type", Integer.valueOf(i12));
            if (this.f1966n != 4 || (spdySession = this.f2243x) == null) {
                ALog.m2654e("awcn.TnetSpdySession", "sendCustomFrame", this.f1968p, "sendCustomFrame con invalid mStatus:" + this.f1966n);
                m2523a(i11, ErrorConstant.ERROR_SESSION_INVALID, true, "session invalid");
                return;
            }
            if (bArr != null && bArr.length > 16384) {
                m2523a(i11, ErrorConstant.ERROR_DATA_TOO_LARGE, false, null);
                return;
            }
            spdySession.sendCustomControlFrame(i11, i12, 0, bArr == null ? 0 : bArr.length, bArr);
            SessionStatistic sessionStatistic = this.f1969q;
            sessionStatistic.requestCount++;
            sessionStatistic.cfRCount++;
            this.f2245z = System.currentTimeMillis();
            IHeartbeat iHeartbeat = this.f2236D;
            if (iHeartbeat != null) {
                iHeartbeat.reSchedule();
            }
        } catch (SpdyErrorException e11) {
            ALog.m2653e("awcn.TnetSpdySession", "sendCustomFrame error", this.f1968p, e11, new Object[0]);
            m2523a(i11, ErrorConstant.ERROR_TNET_EXCEPTION, true, "SpdyErrorException: " + e11.toString());
        } catch (Exception e12) {
            ALog.m2653e("awcn.TnetSpdySession", "sendCustomFrame error", this.f1968p, e12, new Object[0]);
            m2523a(i11, -101, true, e12.toString());
        }
    }

    @Override // org.android.spdy.SessionCb
    public void spdyPingRecvCallback(SpdySession spdySession, long j11, Object obj) {
        if (ALog.isPrintLog(2)) {
            ALog.m2655i("awcn.TnetSpdySession", "ping receive", this.f1968p, "Host", this.f1955c, "id", Long.valueOf(j11));
        }
        if (j11 < 0) {
            return;
        }
        this.f2244y = false;
        this.f2240H = 0;
        IHeartbeat iHeartbeat = this.f2236D;
        if (iHeartbeat != null) {
            iHeartbeat.reSchedule();
        }
        handleCallbacks(128, null);
    }

    @Override // org.android.spdy.SessionCb
    public void spdySessionFailedError(SpdySession spdySession, int i11, Object obj) {
        if (spdySession != null) {
            try {
                spdySession.cleanUp();
            } catch (Exception e11) {
                ALog.m2653e("awcn.TnetSpdySession", "[spdySessionFailedError]session clean up failed!", null, e11, new Object[0]);
            }
        }
        notifyStatus(2, new C2639b(256, i11, "tnet connect fail"));
        ALog.m2654e("awcn.TnetSpdySession", null, this.f1968p, " errorId:", Integer.valueOf(i11));
        SessionStatistic sessionStatistic = this.f1969q;
        sessionStatistic.errorCode = i11;
        sessionStatistic.ret = 0;
        sessionStatistic.netType = NetworkStatusHelper.getNetworkSubType();
        AppMonitor.getInstance().commitStat(this.f1969q);
        if (C2708d.m2647b(this.f1969q.f2274ip)) {
            AppMonitor.getInstance().commitStat(new SessionMonitor(this.f1969q));
        }
        AppMonitor.getInstance().commitAlarm(this.f1969q.getAlarmObject());
    }

    public void auth() {
        IAuth iAuth = this.f2237E;
        if (iAuth != null) {
            iAuth.auth(this, new C2675i(this));
            return;
        }
        notifyStatus(4, null);
        this.f1969q.ret = 1;
        IHeartbeat iHeartbeat = this.f2236D;
        if (iHeartbeat != null) {
            iHeartbeat.start(this);
        }
    }

    @Override // anet.channel.Session
    public void close() {
        ALog.m2654e("awcn.TnetSpdySession", "force close!", this.f1968p, C30836f.f118337aC, this);
        notifyStatus(7, null);
        try {
            IHeartbeat iHeartbeat = this.f2236D;
            if (iHeartbeat != null) {
                iHeartbeat.stop();
                this.f2236D = null;
            }
            SpdySession spdySession = this.f2243x;
            if (spdySession != null) {
                spdySession.closeSession();
            }
        } catch (Exception unused) {
        }
    }

    @Override // anet.channel.Session
    public void connect() {
        int xquicCongControl;
        int i11 = this.f1966n;
        if (i11 == 1 || i11 == 0 || i11 == 4) {
            return;
        }
        try {
            if (this.f2242w == null) {
                m2522a();
            }
            String strValueOf = String.valueOf(System.currentTimeMillis());
            ALog.m2654e("awcn.TnetSpdySession", "connect", this.f1968p, "host", this.f1955c, IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, this.f1958f, "port", Integer.valueOf(this.f1959g), C2967t.f3098i, strValueOf, "SpdyProtocol,", this.f1962j, "proxyIp,", this.f1960h, "proxyPort,", Integer.valueOf(this.f1961i));
            SessionInfo sessionInfo = new SessionInfo(this.f1958f, this.f1959g, this.f1955c + "_" + this.f2238F, this.f1960h, this.f1961i, strValueOf, this, this.f1962j.getTnetConType());
            sessionInfo.setConnectionTimeoutMs((int) (((float) this.f1970r) * Utils.getNetworkTimeFactor()));
            if (this.f1962j.isPublicKeyAuto() || this.f1962j.isH2S() || this.f1962j.isHTTP3()) {
                sessionInfo.setCertHost(this.f1965m ? this.f1957e : this.f1956d);
            } else {
                int i12 = this.f2234B;
                if (i12 >= 0) {
                    sessionInfo.setPubKeySeqNum(i12);
                } else {
                    ConnType connType = this.f1962j;
                    ISecurity iSecurity = this.f2239G;
                    int tnetPublicKey = connType.getTnetPublicKey(iSecurity != null ? iSecurity.isSecOff() : true);
                    this.f2234B = tnetPublicKey;
                    sessionInfo.setPubKeySeqNum(tnetPublicKey);
                }
            }
            if (this.f1962j.isHTTP3() && (xquicCongControl = AwcnConfig.getXquicCongControl()) >= 0) {
                sessionInfo.setXquicCongControl(xquicCongControl);
            }
            SpdySession spdySessionCreateSession = this.f2242w.createSession(sessionInfo);
            this.f2243x = spdySessionCreateSession;
            if (spdySessionCreateSession.getRefCount() > 1) {
                ALog.m2654e("awcn.TnetSpdySession", "get session ref count > 1!!!", this.f1968p, new Object[0]);
                notifyStatus(0, new C2639b(1));
                auth();
                return;
            }
            notifyStatus(1, null);
            this.f2245z = System.currentTimeMillis();
            this.f1969q.isProxy = !TextUtils.isEmpty(this.f1960h) ? 1 : 0;
            SessionStatistic sessionStatistic = this.f1969q;
            sessionStatistic.isTunnel = "false";
            sessionStatistic.isBackground = GlobalAppRuntimeInfo.isAppBackground();
            this.f2233A = 0L;
        } catch (Throwable th2) {
            notifyStatus(2, null);
            ALog.m2653e("awcn.TnetSpdySession", "connect exception ", this.f1968p, th2, new Object[0]);
        }
    }

    @Override // anet.channel.Session
    public Runnable getRecvTimeOutRunnable() {
        return new RunnableC2674h(this);
    }

    public void initConfig(Config config) {
        if (config != null) {
            this.f2238F = config.getAppkey();
            this.f2239G = config.getSecurity();
        }
    }

    public void initSessionInfo(anet.channel.SessionInfo sessionInfo) {
        if (sessionInfo != null) {
            this.f2235C = sessionInfo.dataFrameCb;
            this.f2237E = sessionInfo.auth;
            if (sessionInfo.isKeepAlive) {
                this.f1969q.isKL = 1L;
                this.f1972t = true;
                IHeartbeat iHeartbeat = sessionInfo.heartbeat;
                this.f2236D = iHeartbeat;
                boolean z11 = sessionInfo.isAccs;
                this.f2241I = z11;
                if (iHeartbeat == null) {
                    if (!z11 || AwcnConfig.isAccsSessionCreateForbiddenInBg()) {
                        this.f2236D = HeartbeatManager.getDefaultHeartbeat();
                    } else {
                        this.f2236D = HeartbeatManager.getDefaultBackgroundAccsHeartbeat();
                    }
                }
            }
        }
        if (AwcnConfig.isIdleSessionCloseEnable() && this.f2236D == null) {
            this.f2236D = new RunnableC2648c();
        }
    }

    @Override // anet.channel.Session
    public boolean isAvailable() {
        return this.f1966n == 4;
    }

    @Override // anet.channel.Session
    public void ping(boolean z11, int i11) {
        if (ALog.isPrintLog(1)) {
            ALog.m2652d("awcn.TnetSpdySession", "ping", this.f1968p, "host", this.f1955c, "thread", Thread.currentThread().getName());
        }
        if (z11) {
            try {
                if (this.f2243x == null) {
                    SessionStatistic sessionStatistic = this.f1969q;
                    if (sessionStatistic != null) {
                        sessionStatistic.closeReason = "session null";
                    }
                    ALog.m2654e("awcn.TnetSpdySession", this.f1955c + " session null", this.f1968p, new Object[0]);
                    close();
                    return;
                }
                int i12 = this.f1966n;
                if (i12 == 0 || i12 == 4) {
                    handleCallbacks(64, null);
                    if (this.f2244y) {
                        return;
                    }
                    this.f2244y = true;
                    this.f1969q.ppkgCount++;
                    this.f2243x.submitPing();
                    if (ALog.isPrintLog(1)) {
                        ALog.m2652d("awcn.TnetSpdySession", this.f1955c + " submit ping ms:" + (System.currentTimeMillis() - this.f2245z) + " force:" + z11, this.f1968p, new Object[0]);
                    }
                    setPingTimeout(i11);
                    this.f2245z = System.currentTimeMillis();
                    IHeartbeat iHeartbeat = this.f2236D;
                    if (iHeartbeat != null) {
                        iHeartbeat.reSchedule();
                    }
                }
            } catch (SpdyErrorException e11) {
                if (e11.SpdyErrorGetCode() == -1104 || e11.SpdyErrorGetCode() == -1103) {
                    ALog.m2654e("awcn.TnetSpdySession", "Send request on closed session!!!", this.f1968p, new Object[0]);
                    notifyStatus(6, new C2639b(2));
                }
                ALog.m2653e("awcn.TnetSpdySession", "ping", this.f1968p, e11, new Object[0]);
            } catch (Exception e12) {
                ALog.m2653e("awcn.TnetSpdySession", "ping", this.f1968p, e12, new Object[0]);
            }
        }
    }

    @Override // anet.channel.Session
    public Cancelable request(Request request, RequestCb requestCb) {
        int i11;
        String str;
        SpdyRequest spdyRequest;
        C2661c c2661c = C2661c.NULL;
        RequestStatistic requestStatistic = request != null ? request.f2186a : new RequestStatistic(this.f1956d, null);
        requestStatistic.setConnType(this.f1962j);
        if (requestStatistic.start == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            requestStatistic.reqStart = jCurrentTimeMillis;
            requestStatistic.start = jCurrentTimeMillis;
        }
        requestStatistic.setIPAndPort(this.f1958f, this.f1959g);
        requestStatistic.ipRefer = this.f1963k.getIpSource();
        requestStatistic.ipType = this.f1963k.getIpType();
        requestStatistic.unit = this.f1964l;
        if (request == null || requestCb == null) {
            if (requestCb != null) {
                requestCb.onFinish(-102, ErrorConstant.getErrMsg(-102), requestStatistic);
            }
            return c2661c;
        }
        try {
            if (this.f2243x == null || !((i11 = this.f1966n) == 0 || i11 == 4)) {
                requestCb.onFinish(ErrorConstant.ERROR_SESSION_INVALID, ErrorConstant.getErrMsg(ErrorConstant.ERROR_SESSION_INVALID), request.f2186a);
                return c2661c;
            }
            if (this.f1965m) {
                request.setDnsOptimize(this.f1957e, this.f1959g);
            }
            request.setUrlScheme(this.f1962j.isSSL());
            URL url = request.getUrl();
            if (ALog.isPrintLog(2)) {
                ALog.m2655i("awcn.TnetSpdySession", "", request.getSeq(), "request URL", url.toString());
                ALog.m2655i("awcn.TnetSpdySession", "", request.getSeq(), "request Method", request.getMethod());
                ALog.m2655i("awcn.TnetSpdySession", "", request.getSeq(), "request headers", request.getHeaders());
            }
            if (TextUtils.isEmpty(this.f1960h) || this.f1961i <= 0) {
                str = "";
                spdyRequest = new SpdyRequest(url, request.getMethod(), RequestPriority.DEFAULT_PRIORITY, -1, request.getConnectTimeout());
            } else {
                str = "";
                spdyRequest = new SpdyRequest(url, url.getHost(), url.getPort(), this.f1960h, this.f1961i, request.getMethod(), RequestPriority.DEFAULT_PRIORITY, -1, request.getConnectTimeout(), 0);
            }
            spdyRequest.setRequestRdTimeoutMs(request.getReadTimeout());
            Map<String, String> headers = request.getHeaders();
            if (headers.containsKey("Host")) {
                HashMap map = new HashMap(request.getHeaders());
                String strRemove = map.remove("Host");
                if (this.f1965m) {
                    strRemove = this.f1957e;
                }
                map.put(":host", strRemove);
                spdyRequest.addHeaders(map);
            } else {
                spdyRequest.addHeaders(headers);
                spdyRequest.addHeader(":host", this.f1965m ? this.f1957e : request.getHost());
            }
            SpdyDataProvider spdyDataProvider = new SpdyDataProvider(request.getBodyBytes());
            request.f2186a.sendStart = System.currentTimeMillis();
            RequestStatistic requestStatistic2 = request.f2186a;
            requestStatistic2.processTime = requestStatistic2.sendStart - request.f2186a.start;
            int iSubmitRequest = this.f2243x.submitRequest(spdyRequest, spdyDataProvider, this, new C2666a(request, requestCb));
            if (ALog.isPrintLog(1)) {
                ALog.m2652d("awcn.TnetSpdySession", str, request.getSeq(), "streamId", Integer.valueOf(iSubmitRequest));
            }
            C2661c c2661c2 = new C2661c(this.f2243x, iSubmitRequest, request.getSeq());
            try {
                SessionStatistic sessionStatistic = this.f1969q;
                sessionStatistic.requestCount++;
                sessionStatistic.stdRCount++;
                this.f2245z = System.currentTimeMillis();
                IHeartbeat iHeartbeat = this.f2236D;
                if (iHeartbeat == null) {
                    return c2661c2;
                }
                iHeartbeat.reSchedule();
                return c2661c2;
            } catch (SpdyErrorException e11) {
                e = e11;
                c2661c = c2661c2;
                if (e.SpdyErrorGetCode() == -1104 || e.SpdyErrorGetCode() == -1103) {
                    ALog.m2654e("awcn.TnetSpdySession", "Send request on closed session!!!", this.f1968p, new Object[0]);
                    notifyStatus(6, new C2639b(2));
                }
                requestCb.onFinish(ErrorConstant.ERROR_TNET_EXCEPTION, ErrorConstant.formatMsg(ErrorConstant.ERROR_TNET_EXCEPTION, String.valueOf(e.SpdyErrorGetCode())), requestStatistic);
                return c2661c;
            } catch (Exception unused) {
                c2661c = c2661c2;
                requestCb.onFinish(-101, ErrorConstant.getErrMsg(-101), requestStatistic);
                return c2661c;
            }
        } catch (SpdyErrorException e12) {
            e = e12;
        } catch (Exception unused2) {
        }
    }

    public void setTnetPublicKey(int i11) {
        this.f2234B = i11;
    }

    @Override // org.android.spdy.SessionCb
    public void spdyCustomControlFrameFailCallback(SpdySession spdySession, Object obj, int i11, int i12) {
        ALog.m2654e("awcn.TnetSpdySession", "spdyCustomControlFrameFailCallback", this.f1968p, "dataId", Integer.valueOf(i11));
        m2523a(i11, i12, true, "tnet error");
    }

    @Override // org.android.spdy.SessionCb
    public void spdyCustomControlFrameRecvCallback(SpdySession spdySession, Object obj, int i11, int i12, int i13, int i14, byte[] bArr) {
        ALog.m2654e("awcn.TnetSpdySession", "[spdyCustomControlFrameRecvCallback]", this.f1968p, C37812b.f139587j, Integer.valueOf(i14), "frameCb", this.f2235C);
        if (ALog.isPrintLog(1) && i14 < 512) {
            String str = "";
            for (byte b11 : bArr) {
                str = str + Integer.toHexString(b11 & 255) + " ";
            }
            ALog.m2654e("awcn.TnetSpdySession", null, this.f1968p, "str", str);
        }
        DataFrameCb dataFrameCb = this.f2235C;
        if (dataFrameCb != null) {
            dataFrameCb.onDataReceive(this, bArr, i11, i12);
        } else {
            ALog.m2654e("awcn.TnetSpdySession", "AccsFrameCb is null", this.f1968p, new Object[0]);
            AppMonitor.getInstance().commitStat(new ExceptionStatistic(-105, null, "rt"));
        }
        this.f1969q.inceptCount++;
        IHeartbeat iHeartbeat = this.f2236D;
        if (iHeartbeat != null) {
            iHeartbeat.reSchedule();
        }
    }

    @Override // org.android.spdy.SessionCb
    public void spdySessionCloseCallback(SpdySession spdySession, Object obj, SuperviseConnectInfo superviseConnectInfo, int i11) {
        ALog.m2654e("awcn.TnetSpdySession", "spdySessionCloseCallback", this.f1968p, " errorCode:", Integer.valueOf(i11));
        IHeartbeat iHeartbeat = this.f2236D;
        if (iHeartbeat != null) {
            iHeartbeat.stop();
            this.f2236D = null;
        }
        if (spdySession != null) {
            try {
                spdySession.cleanUp();
            } catch (Exception e11) {
                ALog.m2653e("awcn.TnetSpdySession", "session clean up failed!", null, e11, new Object[0]);
            }
        }
        if (i11 == -3516) {
            ConnEvent connEvent = new ConnEvent();
            connEvent.isSuccess = false;
            StrategyCenter.getInstance().notifyConnEvent(this.f1956d, this.f1963k, connEvent);
        }
        notifyStatus(6, new C2639b(2));
        if (superviseConnectInfo != null) {
            SessionStatistic sessionStatistic = this.f1969q;
            sessionStatistic.requestCount = superviseConnectInfo.reused_counter;
            sessionStatistic.liveTime = superviseConnectInfo.keepalive_period_second;
            try {
                if (this.f1962j.isHTTP3()) {
                    if (spdySession != null) {
                        ALog.m2654e("awcn.TnetSpdySession", "[HTTP3 spdySessionCloseCallback]", this.f1968p, "connectInfo", spdySession.getConnectInfoOnDisConnected());
                    }
                    this.f1969q.xqc0RttStatus = superviseConnectInfo.xqc0RttStatus;
                    this.f1969q.retransmissionRate = superviseConnectInfo.retransmissionRate;
                    this.f1969q.lossRate = superviseConnectInfo.lossRate;
                    this.f1969q.tlpCount = superviseConnectInfo.tlpCount;
                    this.f1969q.rtoCount = superviseConnectInfo.rtoCount;
                    this.f1969q.srtt = superviseConnectInfo.srtt;
                }
            } catch (Exception unused) {
            }
        }
        SessionStatistic sessionStatistic2 = this.f1969q;
        if (sessionStatistic2.errorCode == 0) {
            sessionStatistic2.errorCode = i11;
        }
        sessionStatistic2.lastPingInterval = (int) (System.currentTimeMillis() - this.f2245z);
        AppMonitor.getInstance().commitStat(this.f1969q);
        if (C2708d.m2647b(this.f1969q.f2274ip)) {
            AppMonitor.getInstance().commitStat(new SessionMonitor(this.f1969q));
        }
        AppMonitor.getInstance().commitAlarm(this.f1969q.getAlarmObject());
    }

    @Override // org.android.spdy.SessionCb
    public void spdySessionConnectCB(SpdySession spdySession, SuperviseConnectInfo superviseConnectInfo) {
        SessionStatistic sessionStatistic = this.f1969q;
        sessionStatistic.connectionTime = superviseConnectInfo.connectTime;
        sessionStatistic.sslTime = superviseConnectInfo.handshakeTime;
        sessionStatistic.sslCalTime = superviseConnectInfo.doHandshakeTime;
        sessionStatistic.netType = NetworkStatusHelper.getNetworkSubType();
        this.f2233A = System.currentTimeMillis();
        notifyStatus(0, new C2639b(1));
        auth();
        ALog.m2654e("awcn.TnetSpdySession", "spdySessionConnectCB connect", this.f1968p, "connectTime", Integer.valueOf(superviseConnectInfo.connectTime), "sslTime", Integer.valueOf(superviseConnectInfo.handshakeTime));
        if (this.f1962j.isHTTP3()) {
            this.f1969q.scid = superviseConnectInfo.scid;
            this.f1969q.dcid = superviseConnectInfo.dcid;
            this.f1969q.congControlKind = superviseConnectInfo.congControlKind;
            ALog.m2654e("awcn.TnetSpdySession", "[HTTP3 spdySessionConnectCB]", this.f1968p, "connectInfo", spdySession.getConnectInfoOnConnected());
        }
    }

    public TnetSpdySession(Context context, C2638a c2638a) {
        super(context, c2638a);
        this.f2244y = false;
        this.f2233A = 0L;
        this.f2240H = 0;
        this.f2234B = -1;
        this.f2235C = null;
        this.f2236D = null;
        this.f2237E = null;
        this.f2238F = null;
        this.f2239G = null;
        this.f2241I = false;
    }

    @Override // org.android.spdy.SessionCb
    public byte[] getSSLMeta(SpdySession spdySession) {
        String domain = spdySession.getDomain();
        if (TextUtils.isEmpty(domain)) {
            ALog.m2655i("awcn.TnetSpdySession", "get sslticket host is null", null, new Object[0]);
            return null;
        }
        try {
            ISecurity iSecurity = this.f2239G;
            if (iSecurity == null) {
                return null;
            }
            return iSecurity.getBytes(this.f1953a, "accs_ssl_key2_" + domain);
        } catch (Throwable th2) {
            ALog.m2653e("awcn.TnetSpdySession", "getSSLMeta", null, th2, new Object[0]);
            return null;
        }
    }

    @Override // org.android.spdy.SessionCb
    public int putSSLMeta(SpdySession spdySession, byte[] bArr) {
        String domain = spdySession.getDomain();
        if (!TextUtils.isEmpty(domain)) {
            try {
                ISecurity iSecurity = this.f2239G;
                if (iSecurity != null) {
                    if (!iSecurity.saveBytes(this.f1953a, "accs_ssl_key2_" + domain, bArr)) {
                        return -1;
                    }
                    return 0;
                }
            } catch (Throwable th2) {
                ALog.m2653e("awcn.TnetSpdySession", "putSSLMeta", null, th2, new Object[0]);
                return -1;
            }
        }
        return -1;
    }

    /* renamed from: a */
    private void m2523a(int i11, int i12, boolean z11, String str) {
        DataFrameCb dataFrameCb = this.f2235C;
        if (dataFrameCb != null) {
            dataFrameCb.onException(i11, i12, z11, str);
        }
    }

    /* renamed from: a */
    private void m2522a() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        SpdyAgent.enableDebug = false;
        this.f2242w = SpdyAgent.getInstance(this.f1953a, SpdyVersion.SPDY3, SpdySessionKind.NONE_SESSION);
        ISecurity iSecurity = this.f2239G;
        if (iSecurity != null && !iSecurity.isSecOff()) {
            this.f2242w.setAccsSslCallback(new C2676j(this));
        }
        if (AwcnConfig.isTnetHeaderCacheEnable()) {
            return;
        }
        try {
            this.f2242w.getClass().getDeclaredMethod("disableHeaderCache", null).invoke(this.f2242w, null);
            ALog.m2655i("awcn.TnetSpdySession", "tnet disableHeaderCache", null, new Object[0]);
        } catch (Exception e11) {
            ALog.m2653e("awcn.TnetSpdySession", "tnet disableHeaderCache", null, e11, new Object[0]);
        }
    }

    @Override // org.android.spdy.SessionCb
    public void bioPingRecvCallback(SpdySession spdySession, int i11) {
    }
}
