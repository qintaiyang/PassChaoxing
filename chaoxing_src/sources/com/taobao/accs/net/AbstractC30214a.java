package com.taobao.accs.net;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import anet.channel.Config;
import anet.channel.SessionCenter;
import anet.channel.entity.ConnType;
import anet.channel.entity.ENV;
import anet.channel.strategy.ConnProtocol;
import anet.channel.strategy.StrategyTemplate;
import com.chaoxing.monitor.utils.C23439f;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.ErrorCode;
import com.taobao.accs.base.AccsConnectStateListener;
import com.taobao.accs.client.C30192b;
import com.taobao.accs.common.Constants;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.data.C30199d;
import com.taobao.accs.data.Message;
import com.taobao.accs.p440ut.monitor.NetPerformanceMonitor;
import com.taobao.accs.p440ut.p441a.C30241c;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.C30256k;
import com.taobao.accs.utl.UtilityImpl;
import com.umeng.message.api.UPushRegisterCallback;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.taobao.accs.net.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC30214a {
    public static final int ACCS_RECEIVE_TIMEOUT = 40000;
    public static final int INAPP = 1;
    public static final int SERVICE = 0;

    /* renamed from: n */
    protected static int f114941n;

    /* renamed from: b */
    public String f114943b;

    /* renamed from: c */
    protected int f114944c;

    /* renamed from: d */
    protected Context f114945d;

    /* renamed from: e */
    protected C30199d f114946e;

    /* renamed from: h */
    public C30192b f114949h;

    /* renamed from: i */
    public AccsClientConfig f114950i;

    /* renamed from: j */
    protected String f114951j;

    /* renamed from: m */
    public String f114954m;

    /* renamed from: r */
    private Runnable f114958r;

    /* renamed from: s */
    private ScheduledFuture<?> f114959s;

    /* renamed from: a */
    public String f114942a = "android@umeng";

    /* renamed from: f */
    protected int f114947f = 0;

    /* renamed from: o */
    private long f114955o = 0;

    /* renamed from: g */
    protected volatile boolean f114948g = false;

    /* renamed from: k */
    protected String f114952k = null;

    /* renamed from: p */
    private boolean f114956p = false;

    /* renamed from: l */
    protected LinkedHashMap<Integer, Message> f114953l = new LinkedHashMap<Integer, Message>() { // from class: com.taobao.accs.net.BaseConnection$1
        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<Integer, Message> entry) {
            if (size() > 10) {
                return true;
            }
            return false;
        }
    };

    /* renamed from: q */
    private final ArrayList<AccsConnectStateListener> f114957q = new ArrayList<>();

    /* renamed from: a */
    public String m122366a(int i11) {
        return i11 != 1 ? i11 != 2 ? (i11 == 3 || i11 != 4) ? "DISCONNECTED" : "DISCONNECTING" : "CONNECTING" : "CONNECTED";
    }

    /* renamed from: a */
    public abstract void mo122367a();

    /* renamed from: a */
    public abstract void mo122370a(Message message, boolean z11);

    /* renamed from: a */
    public abstract void mo122372a(String str, boolean z11, String str2);

    /* renamed from: a */
    public abstract void mo122373a(boolean z11, boolean z12);

    /* renamed from: a */
    public abstract boolean mo122375a(String str);

    /* renamed from: b */
    public abstract void mo122377b();

    /* renamed from: b */
    public void m122381b(Message message, boolean z11) {
        char c11;
        char c12;
        if (!message.isAck && !UtilityImpl.m122512i(this.f114945d)) {
            ALog.m122467e(mo122385d(), "sendMessage ready no network", "dataId", message.dataId);
            this.f114946e.m122311a(message, -13);
            return;
        }
        long jM122341a = message.getType() != 2 ? this.f114946e.f114891d.m122341a(message.serviceId, message.bizId) : 0L;
        if (jM122341a == -1) {
            ALog.m122467e(mo122385d(), "sendMessage ready server limit high", "dataId", message.dataId);
            this.f114946e.m122311a(message, ErrorCode.SERVIER_HIGH_LIMIT);
            return;
        }
        if (jM122341a == -1000) {
            ALog.m122467e(mo122385d(), "sendMessage ready server limit high for brush", "dataId", message.dataId);
            this.f114946e.m122311a(message, ErrorCode.SERVIER_HIGH_LIMIT_BRUSH);
            return;
        }
        if (jM122341a > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            c11 = 1;
            c12 = 0;
            long j11 = this.f114955o;
            if (jCurrentTimeMillis > j11) {
                message.delyTime = jM122341a;
            } else {
                message.delyTime = (j11 + jM122341a) - System.currentTimeMillis();
            }
            this.f114955o = System.currentTimeMillis() + message.delyTime;
            ALog.m122467e(mo122385d(), "sendMessage ready", "dataId", message.dataId, "type", Message.MsgType.name(message.getType()), "delay", Long.valueOf(message.delyTime));
        } else {
            c11 = 1;
            c12 = 0;
            if ("accs".equals(message.serviceId)) {
                ALog.m122467e(mo122385d(), "sendMessage ready", "dataId", message.dataId, "type", Message.MsgType.name(message.getType()), "delay", Long.valueOf(message.delyTime));
            } else if (ALog.isPrintLog(ALog.Level.D)) {
                ALog.m122465d(mo122385d(), "sendMessage ready", "dataId", message.dataId, "type", Message.MsgType.name(message.getType()), "delay", Long.valueOf(message.delyTime));
            }
        }
        try {
            if (TextUtils.isEmpty(this.f114951j)) {
                this.f114951j = UtilityImpl.m122513j(this.f114945d);
            }
            if (message.isTimeOut()) {
                this.f114946e.m122311a(message, -9);
            } else {
                mo122370a(message, z11);
            }
        } catch (RejectedExecutionException unused) {
            this.f114946e.m122311a(message, ErrorCode.MESSAGE_QUEUE_FULL);
            String strMo122385d = mo122385d();
            Integer numValueOf = Integer.valueOf(ThreadPoolExecutorFactory.getSendScheduledExecutor().getQueue().size());
            Object[] objArr = new Object[2];
            objArr[c12] = "size";
            objArr[c11] = numValueOf;
            ALog.m122467e(strMo122385d, "sendMessage ready queue full", objArr);
        }
    }

    /* renamed from: c */
    public abstract C30241c mo122382c();

    /* renamed from: c */
    public String m122383c(String str) {
        String strEncode;
        String strM122513j = UtilityImpl.m122513j(this.f114945d);
        try {
            strEncode = URLEncoder.encode(strM122513j);
        } catch (Throwable th2) {
            ALog.m122466e(mo122385d(), "buildAuthUrl", th2, new Object[0]);
            strEncode = strM122513j;
        }
        String strM122482a = UtilityImpl.m122482a(m122390i(), this.f114950i.getAppSecret(), strM122513j);
        StringBuilder sb2 = new StringBuilder(256);
        sb2.append(str);
        sb2.append("auth?1=");
        sb2.append(strEncode);
        sb2.append("&2=");
        sb2.append(strM122482a);
        sb2.append("&3=");
        sb2.append(m122390i());
        if (this.f114952k != null) {
            sb2.append("&4=");
            sb2.append(this.f114952k);
        }
        sb2.append("&5=");
        sb2.append(this.f114944c);
        sb2.append("&6=");
        sb2.append(UtilityImpl.m122508g(this.f114945d));
        sb2.append("&7=");
        sb2.append(UtilityImpl.m122500d());
        sb2.append("&8=");
        sb2.append(this.f114944c == 1 ? C23439f.f86717c : 221);
        sb2.append("&9=");
        sb2.append(System.currentTimeMillis());
        sb2.append("&10=");
        sb2.append(1);
        sb2.append("&11=");
        sb2.append(Build.VERSION.SDK_INT);
        sb2.append("&12=");
        sb2.append(this.f114945d.getPackageName());
        sb2.append("&13=");
        sb2.append(UtilityImpl.m122517l(this.f114945d));
        sb2.append("&14=");
        sb2.append(this.f114942a);
        sb2.append("&15=");
        sb2.append(UtilityImpl.m122494b(Build.MODEL));
        sb2.append("&16=");
        sb2.append(UtilityImpl.m122494b(Build.BRAND));
        sb2.append("&17=");
        sb2.append("221");
        sb2.append("&19=");
        sb2.append(!m122393l() ? 1 : 0);
        sb2.append("&20=");
        sb2.append(this.f114950i.getStoreId());
        return sb2.toString();
    }

    /* renamed from: d */
    public abstract String mo122385d();

    /* renamed from: h */
    public boolean mo122389h() {
        return true;
    }

    /* renamed from: m */
    public boolean mo122394m() {
        return false;
    }

    /* renamed from: f */
    public void m122387f() {
        if (this.f114958r == null) {
            this.f114958r = new RunnableC30216c(this);
        }
        m122388g();
        this.f114959s = ThreadPoolExecutorFactory.getScheduledExecutor().schedule(this.f114958r, 40000L, TimeUnit.MILLISECONDS);
    }

    /* renamed from: g */
    public void m122388g() {
        ScheduledFuture<?> scheduledFuture = this.f114959s;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
    }

    /* renamed from: i */
    public String m122390i() {
        return this.f114943b;
    }

    /* renamed from: j */
    public C30192b m122391j() {
        if (this.f114949h == null) {
            ALog.m122465d(mo122385d(), "new ClientManager", Constants.KEY_CONFIG_TAG, this.f114954m);
            this.f114949h = new C30192b(this.f114945d, this.f114954m);
        }
        return this.f114949h;
    }

    /* renamed from: k */
    public void m122392k() {
        try {
            ThreadPoolExecutorFactory.schedule(new RunnableC30217d(this), 10000L, TimeUnit.MILLISECONDS);
        } catch (Throwable th2) {
            ALog.m122470w(mo122385d(), "startChannelService", th2, new Object[0]);
        }
    }

    /* renamed from: l */
    public boolean m122393l() {
        return 2 == this.f114950i.getSecurity();
    }

    /* renamed from: n */
    public ArrayList<AccsConnectStateListener> m122395n() {
        return this.f114957q;
    }

    public AbstractC30214a(Context context, int i11, String str) {
        this.f114943b = "";
        this.f114944c = i11;
        this.f114945d = context.getApplicationContext();
        AccsClientConfig configByTag = AccsClientConfig.getConfigByTag(str);
        this.f114950i = configByTag;
        if (configByTag == null) {
            ALog.m122467e(mo122385d(), "BaseConnection config null!!", new Object[0]);
            try {
                Class<?> cls = Class.forName("com.umeng.message.PushAgent");
                Object objInvoke = cls.getMethod("getInstance", Context.class).invoke(null, context);
                cls.getMethod("register", UPushRegisterCallback.class).invoke(objInvoke, cls.getMethod("getRegisterCallback", null).invoke(objInvoke, null));
                this.f114950i = AccsClientConfig.getConfigByTag(str);
            } catch (Throwable th2) {
                ALog.m122466e(mo122385d(), "BaseConnection build config", th2, new Object[0]);
            }
        }
        AccsClientConfig accsClientConfig = this.f114950i;
        if (accsClientConfig != null) {
            this.f114954m = accsClientConfig.getTag();
            this.f114943b = this.f114950i.getAppKey();
        }
        C30199d c30199d = new C30199d(context, this);
        this.f114946e = c30199d;
        c30199d.f114889b = this.f114944c;
        ALog.m122465d(mo122385d(), "new connection", new Object[0]);
    }

    /* renamed from: a */
    public void mo122371a(String str, boolean z11, long j11) {
        ThreadPoolExecutorFactory.getScheduledExecutor().schedule(new RunnableC30215b(this, str, z11), j11, TimeUnit.MILLISECONDS);
    }

    /* renamed from: a */
    public boolean m122374a(Message message, int i11) {
        boolean z11;
        try {
            int i12 = message.retryTimes;
            if (i12 > 3) {
                return false;
            }
            z11 = true;
            message.retryTimes = i12 + 1;
            message.delyTime = i11;
            ALog.m122467e(mo122385d(), "reSend dataid:" + message.dataId + " retryTimes:" + message.retryTimes, new Object[0]);
            m122381b(message, true);
            try {
                if (message.getNetPermanceMonitor() != null) {
                    message.getNetPermanceMonitor().take_date = 0L;
                    message.getNetPermanceMonitor().to_tnet_date = 0L;
                    NetPerformanceMonitor netPermanceMonitor = message.getNetPermanceMonitor();
                    int i13 = message.retryTimes;
                    netPermanceMonitor.retry_times = i13;
                    if (i13 == 1) {
                        C30256k.m122537a("accs", BaseMonitor.COUNT_POINT_RESEND, "total", 0.0d);
                        return true;
                    }
                }
                return true;
            } catch (Throwable th2) {
                th = th2;
                this.f114946e.m122311a(message, -8);
                ALog.m122466e(mo122385d(), "reSend error", th, new Object[0]);
                return z11;
            }
        } catch (Throwable th3) {
            th = th3;
            z11 = false;
        }
    }

    /* renamed from: a */
    public void mo122368a(Context context) {
        try {
            ENV env = ENV.ONLINE;
            int i11 = AccsClientConfig.mEnv;
            if (i11 == 2) {
                env = ENV.TEST;
                SessionCenter.switchEnvironment(env);
            } else if (i11 == 1) {
                env = ENV.PREPARE;
                SessionCenter.switchEnvironment(env);
            }
            SessionCenter.init(context, new Config.Builder().setAppkey(this.f114943b).setAppSecret(this.f114950i.getAppSecret()).setAuthCode(this.f114950i.getAuthCode()).setEnv(env).setTag(this.f114950i.getAppKey()).build());
            String str = ConnType.PK_ACS;
            if (this.f114950i.getInappPubKey() == 10 || this.f114950i.getInappPubKey() == 11) {
                str = "open";
            }
            ALog.m122468i(mo122385d(), "init awcn register new conn protocol host:", this.f114950i.getInappHost());
            StrategyTemplate.getInstance().registerConnProtocol(this.f114950i.getInappHost(), ConnProtocol.valueOf(ConnType.HTTP2, ConnType.RTT_0, str, false));
        } catch (Throwable th2) {
            ALog.m122466e(mo122385d(), "initAwcn", th2, new Object[0]);
        }
    }

    /* renamed from: e */
    public void mo122386e() {
    }

    /* renamed from: b */
    public void m122378b(int i11) {
        if (i11 < 0) {
            ALog.m122467e(mo122385d(), "reSendAck", "dataId", Integer.valueOf(i11));
            Message message = this.f114953l.get(Integer.valueOf(i11));
            if (message != null) {
                m122374a(message, 5000);
                C30256k.m122537a("accs", BaseMonitor.COUNT_POINT_RESEND, "ack", 0.0d);
            }
        }
    }

    /* renamed from: c */
    public void mo122384c(int i11) {
        f114941n = i11 != 1 ? 0 : 1;
    }

    /* renamed from: b */
    public String mo122376b(String str) {
        String inappHost = this.f114950i.getInappHost();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("https://");
        sb2.append(TextUtils.isEmpty(str) ? "" : str);
        sb2.append(inappHost);
        String string = sb2.toString();
        try {
            StringBuilder sb3 = new StringBuilder();
            sb3.append("https://");
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            sb3.append(str);
            sb3.append(inappHost);
            return sb3.toString();
        } catch (Throwable th2) {
            ALog.m122466e("InAppConnection", "getHost", th2, new Object[0]);
            return string;
        }
    }

    /* renamed from: b */
    public void m122380b(Message message, int i11) {
        this.f114946e.m122311a(message, i11);
    }

    /* renamed from: b */
    public void m122379b(AccsConnectStateListener accsConnectStateListener) {
        synchronized (this.f114957q) {
            this.f114957q.remove(accsConnectStateListener);
        }
    }

    /* renamed from: a */
    public void m122369a(AccsConnectStateListener accsConnectStateListener) {
        synchronized (this.f114957q) {
            this.f114957q.add(accsConnectStateListener);
        }
    }
}
