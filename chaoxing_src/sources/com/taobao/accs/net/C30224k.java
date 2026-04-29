package com.taobao.accs.net;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import anet.channel.DataFrameCb;
import anet.channel.IAuth;
import anet.channel.ISessionListener;
import anet.channel.Session;
import anet.channel.SessionCenter;
import anet.channel.SessionInfo;
import anet.channel.entity.ConnType;
import anet.channel.request.Request;
import anet.channel.session.TnetSpdySession;
import anet.channel.strategy.ConnProtocol;
import anet.channel.strategy.StrategyTemplate;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.ErrorCode;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.data.Message;
import com.taobao.accs.p440ut.monitor.NetPerformanceMonitor;
import com.taobao.accs.p440ut.p441a.C30241c;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.C30265t;
import com.taobao.accs.utl.UtilityImpl;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.taobao.accs.net.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30224k extends AbstractC30214a implements DataFrameCb {

    /* renamed from: o */
    private boolean f114980o;

    /* renamed from: p */
    private long f114981p;

    /* renamed from: q */
    private ScheduledFuture f114982q;

    /* renamed from: r */
    private Handler f114983r;

    /* renamed from: s */
    private Runnable f114984s;

    /* renamed from: t */
    private ISessionListener f114985t;

    /* renamed from: u */
    private Runnable f114986u;

    /* renamed from: v */
    private Set<String> f114987v;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.taobao.accs.net.k$a */
    public static class a implements IAuth {

        /* renamed from: a */
        private String f114988a;

        /* renamed from: b */
        private int f114989b;

        /* renamed from: c */
        private String f114990c;

        /* renamed from: d */
        private AbstractC30214a f114991d;

        @Override // anet.channel.IAuth
        public void auth(Session session, IAuth.AuthCallback authCallback) {
            ALog.m122467e(this.f114990c, "auth", "URL", this.f114988a);
            session.request(new Request.Builder().setUrl(this.f114988a).build(), new C30234u(this, authCallback));
        }

        public a(AbstractC30214a abstractC30214a, String str) {
            this.f114990c = abstractC30214a.mo122385d();
            this.f114988a = abstractC30214a.m122383c("https://" + str + "/accs/");
            this.f114989b = abstractC30214a.f114944c;
            this.f114991d = abstractC30214a;
        }
    }

    public C30224k(Context context, int i11, String str) {
        super(context, i11, str);
        this.f114980o = true;
        this.f114981p = 3600000L;
        this.f114983r = new Handler(Looper.getMainLooper());
        this.f114984s = new RunnableC30225l(this);
        this.f114985t = new C30226m(this);
        this.f114986u = new RunnableC30233t(this);
        this.f114987v = Collections.synchronizedSet(new HashSet());
        ThreadPoolExecutorFactory.getScheduledExecutor().schedule(this.f114986u, 120000L, TimeUnit.MILLISECONDS);
    }

    @Override // com.taobao.accs.net.AbstractC30214a
    /* renamed from: c */
    public C30241c mo122382c() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public void m122414o() {
        if (this.f114950i.isAccsHeartbeatEnable()) {
            ALog.m122467e(mo122385d(), "startAccsHeartBeat", new Object[0]);
            ScheduledFuture scheduledFuture = this.f114982q;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            }
            ScheduledThreadPoolExecutor scheduledExecutor = ThreadPoolExecutorFactory.getScheduledExecutor();
            Runnable runnable = this.f114984s;
            long j11 = this.f114981p;
            this.f114982q = scheduledExecutor.scheduleAtFixedRate(runnable, j11, j11, TimeUnit.MILLISECONDS);
        }
    }

    @Override // com.taobao.accs.net.AbstractC30214a
    /* renamed from: a */
    public synchronized void mo122367a() {
        ALog.m122465d(mo122385d(), "start", new Object[0]);
        this.f114980o = true;
        mo122368a(this.f114945d);
    }

    @Override // com.taobao.accs.net.AbstractC30214a
    /* renamed from: b */
    public void mo122377b() {
        this.f114947f = 0;
    }

    @Override // com.taobao.accs.net.AbstractC30214a
    /* renamed from: d */
    public String mo122385d() {
        return "InAppConn_" + this.f114954m;
    }

    @Override // com.taobao.accs.net.AbstractC30214a
    /* renamed from: m */
    public boolean mo122394m() {
        if (this.f114948g) {
            try {
                Session session = SessionCenter.getInstance(this.f114950i.getAppKey()).get(mo122376b((String) null), ConnType.TypeLevel.SPDY, 0L);
                ALog.m122467e("InAppConn_", "isConnected", "state", Boolean.valueOf(session == null || session.isAvailable()));
                if (session != null) {
                    if (session.isAvailable()) {
                        return true;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    @Override // anet.channel.DataFrameCb
    public void onDataReceive(TnetSpdySession tnetSpdySession, byte[] bArr, int i11, int i12) {
        if (ALog.isPrintLog(ALog.Level.E)) {
            ALog.m122467e(mo122385d(), "onDataReceive", "type", Integer.valueOf(i12), "dataid", Integer.valueOf(i11));
        }
        ThreadPoolExecutorFactory.getScheduledExecutor().execute(new RunnableC30231r(this, i12, bArr, tnetSpdySession));
    }

    @Override // com.taobao.accs.net.AbstractC30214a
    /* renamed from: c */
    public void mo122384c(int i11) {
        super.mo122384c(i11);
    }

    @Override // com.taobao.accs.net.AbstractC30214a
    /* renamed from: e */
    public void mo122386e() {
        ALog.m122467e(mo122385d(), "shut down", new Object[0]);
        this.f114980o = false;
    }

    @Override // anet.channel.DataFrameCb
    public void onException(int i11, int i12, boolean z11, String str) {
        ALog.m122467e(mo122385d(), "errorId:" + i12 + "detail:" + str + " dataId:" + i11 + " needRetry:" + z11, new Object[0]);
        ThreadPoolExecutorFactory.getScheduledExecutor().execute(new RunnableC30232s(this, i11, z11, i12));
    }

    @Override // com.taobao.accs.net.AbstractC30214a
    /* renamed from: a */
    public void mo122370a(Message message, boolean z11) {
        if (this.f114980o && message != null) {
            try {
                if (ThreadPoolExecutorFactory.getSendScheduledExecutor().getQueue().size() <= 1000) {
                    ScheduledFuture<?> scheduledFutureSchedule = ThreadPoolExecutorFactory.getSendScheduledExecutor().schedule(new RunnableC30228o(this, message), message.delyTime, TimeUnit.MILLISECONDS);
                    if (message.getType() == 1 && message.cunstomDataId != null) {
                        if (message.isControlFrame() && mo122375a(message.cunstomDataId)) {
                            this.f114946e.m122319b(message);
                        }
                        this.f114946e.f114888a.put(message.cunstomDataId, scheduledFutureSchedule);
                    }
                    NetPerformanceMonitor netPermanceMonitor = message.getNetPermanceMonitor();
                    if (netPermanceMonitor != null) {
                        netPermanceMonitor.setDeviceId(UtilityImpl.m122513j(this.f114945d));
                        netPermanceMonitor.setConnType(this.f114944c);
                        netPermanceMonitor.onEnterQueueData();
                        return;
                    }
                    return;
                }
                throw new RejectedExecutionException("accs");
            } catch (RejectedExecutionException unused) {
                this.f114946e.m122311a(message, ErrorCode.MESSAGE_QUEUE_FULL);
                ALog.m122467e(mo122385d(), "send queue full count:" + ThreadPoolExecutorFactory.getSendScheduledExecutor().getQueue().size(), new Object[0]);
                return;
            } catch (Throwable th2) {
                this.f114946e.m122311a(message, -8);
                ALog.m122466e(mo122385d(), "send error", th2, new Object[0]);
                return;
            }
        }
        ALog.m122467e(mo122385d(), "not running or msg null! " + this.f114980o, new Object[0]);
    }

    public C30224k(Context context, int i11, String str, int i12) {
        super(context, i11, str);
        this.f114980o = true;
        this.f114981p = 3600000L;
        this.f114983r = new Handler(Looper.getMainLooper());
        this.f114984s = new RunnableC30225l(this);
        this.f114985t = new C30226m(this);
        this.f114986u = new RunnableC30233t(this);
        this.f114987v = Collections.synchronizedSet(new HashSet());
        mo122384c(i12);
        ThreadPoolExecutorFactory.getScheduledExecutor().schedule(this.f114986u, 120000L, TimeUnit.MILLISECONDS);
    }

    @Override // com.taobao.accs.net.AbstractC30214a
    /* renamed from: a */
    public void mo122371a(String str, boolean z11, long j11) {
        ThreadPoolExecutorFactory.getScheduledExecutor().schedule(new RunnableC30229p(this, str, z11), j11, TimeUnit.MILLISECONDS);
    }

    @Override // com.taobao.accs.net.AbstractC30214a
    /* renamed from: a */
    public void mo122373a(boolean z11, boolean z12) {
        ThreadPoolExecutorFactory.getSendScheduledExecutor().execute(new RunnableC30230q(this));
    }

    @Override // com.taobao.accs.net.AbstractC30214a
    /* renamed from: a */
    public void mo122372a(String str, boolean z11, String str2) {
        Session session;
        try {
            Message messageM122317b = this.f114946e.m122317b(str);
            if (messageM122317b == null || messageM122317b.host == null || (session = SessionCenter.getInstance(this.f114950i.getAppKey()).get(messageM122317b.host.toString(), 0L)) == null) {
                return;
            }
            if (z11) {
                ALog.m122467e(mo122385d(), "close session by time out", new Object[0]);
                session.close(true);
            } else {
                session.ping(true);
            }
        } catch (Exception e11) {
            ALog.m122466e(mo122385d(), "onTimeOut", e11, new Object[0]);
        }
    }

    @Override // com.taobao.accs.net.AbstractC30214a
    /* renamed from: a */
    public boolean mo122375a(String str) {
        if (str == null) {
            return false;
        }
        ScheduledFuture<?> scheduledFuture = this.f114946e.f114888a.get(str);
        boolean zCancel = scheduledFuture != null ? scheduledFuture.cancel(false) : false;
        if (zCancel) {
            ALog.m122467e(mo122385d(), "cancel", "customDataId", str);
        }
        return zCancel;
    }

    /* renamed from: a */
    public void m122417a(JSONObject jSONObject) {
        if (jSONObject == null) {
            ALog.m122467e(mo122385d(), "onReceiveAccsHeartbeatResp response data is null", new Object[0]);
            return;
        }
        if (ALog.isPrintLog(ALog.Level.I)) {
            ALog.m122468i(mo122385d(), "onReceiveAccsHeartbeatResp", "data", jSONObject);
        }
        try {
            int i11 = jSONObject.getInt("timeInterval");
            if (i11 == -1) {
                ScheduledFuture scheduledFuture = this.f114982q;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(true);
                    return;
                }
                return;
            }
            long j11 = i11 * 1000;
            if (this.f114981p != j11) {
                if (i11 == 0) {
                    j11 = 3600000;
                }
                this.f114981p = j11;
                ScheduledFuture scheduledFuture2 = this.f114982q;
                if (scheduledFuture2 != null) {
                    scheduledFuture2.cancel(true);
                }
                ScheduledThreadPoolExecutor scheduledExecutor = ThreadPoolExecutorFactory.getScheduledExecutor();
                Runnable runnable = this.f114984s;
                long j12 = this.f114981p;
                this.f114982q = scheduledExecutor.scheduleAtFixedRate(runnable, j12, j12, TimeUnit.MILLISECONDS);
            }
        } catch (JSONException e11) {
            ALog.m122467e(mo122385d(), "onReceiveAccsHeartbeatResp", "e", e11.getMessage());
        }
    }

    @Override // com.taobao.accs.net.AbstractC30214a
    /* renamed from: a */
    public void mo122368a(Context context) {
        boolean z11;
        try {
            if (this.f114948g) {
                return;
            }
            super.mo122368a(context);
            if (C30265t.m122565c()) {
                SessionCenter.getInstance(this.f114950i.getAppKey()).registerAccsSessionListener(this.f114985t);
            }
            String inappHost = this.f114950i.getInappHost();
            if (mo122389h() && this.f114950i.isKeepalive()) {
                z11 = true;
            } else {
                ALog.m122465d(mo122385d(), "initAwcn close keepalive", new Object[0]);
                z11 = false;
            }
            m122415a(SessionCenter.getInstance(this.f114950i.getAppKey()), inappHost, z11);
            this.f114948g = true;
            ALog.m122468i(mo122385d(), "initAwcn success!", new Object[0]);
        } catch (Throwable th2) {
            ALog.m122466e(mo122385d(), "initAwcn", th2, new Object[0]);
        }
    }

    /* renamed from: a */
    public void m122415a(SessionCenter sessionCenter, String str, boolean z11) {
        if (this.f114987v.contains(str)) {
            return;
        }
        sessionCenter.registerSessionInfo(SessionInfo.create(str, z11, true, new a(this, str), null, this));
        sessionCenter.registerPublicKey(str, this.f114950i.getInappPubKey());
        this.f114987v.add(str);
        ALog.m122468i(mo122385d(), "registerSessionInfo", "host", str);
    }

    /* renamed from: a */
    public void m122416a(AccsClientConfig accsClientConfig) {
        if (accsClientConfig == null) {
            ALog.m122468i(mo122385d(), "updateConfig null", new Object[0]);
            return;
        }
        if (accsClientConfig.equals(this.f114950i)) {
            ALog.m122471w(mo122385d(), "updateConfig not any changed", new Object[0]);
            return;
        }
        if (this.f114948g) {
            try {
                boolean z11 = true;
                ALog.m122471w(mo122385d(), "updateConfig", "old", this.f114950i, "new", accsClientConfig);
                String inappHost = this.f114950i.getInappHost();
                String inappHost2 = accsClientConfig.getInappHost();
                SessionCenter sessionCenter = SessionCenter.getInstance(this.f114950i.getAppKey());
                if (sessionCenter == null) {
                    ALog.m122471w(mo122385d(), "updateConfig not need update", new Object[0]);
                    return;
                }
                sessionCenter.unregisterSessionInfo(inappHost);
                ALog.m122471w(mo122385d(), "updateConfig unregisterSessionInfo", "host", inappHost);
                if (this.f114987v.contains(inappHost)) {
                    this.f114987v.remove(inappHost);
                    ALog.m122471w(mo122385d(), "updateConfig removeSessionRegistered", "oldHost", inappHost);
                }
                this.f114950i = accsClientConfig;
                this.f114943b = accsClientConfig.getAppKey();
                this.f114954m = this.f114950i.getTag();
                String str = ConnType.PK_ACS;
                if (this.f114950i.getInappPubKey() == 10 || this.f114950i.getInappPubKey() == 11) {
                    str = "open";
                }
                ALog.m122468i(mo122385d(), "update config register new conn protocol host:", this.f114950i.getInappHost());
                StrategyTemplate.getInstance().registerConnProtocol(this.f114950i.getInappHost(), ConnProtocol.valueOf(ConnType.HTTP2, ConnType.RTT_0, str, false));
                if (!mo122389h() || !this.f114950i.isKeepalive()) {
                    ALog.m122468i(mo122385d(), "updateConfig close keepalive", new Object[0]);
                    z11 = false;
                }
                m122415a(sessionCenter, inappHost2, z11);
                return;
            } catch (Throwable th2) {
                ALog.m122466e(mo122385d(), "updateConfig", th2, new Object[0]);
                return;
            }
        }
        if (UtilityImpl.isMainProcess(this.f114945d)) {
            this.f114950i = accsClientConfig;
            mo122368a(this.f114945d);
        }
    }
}
