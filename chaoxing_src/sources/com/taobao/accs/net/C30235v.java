package com.taobao.accs.net;

import android.content.Context;
import android.text.TextUtils;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.strategy.IConnStrategy;
import com.chaoxing.camera.JCameraView;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.ErrorCode;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.data.C30199d;
import com.taobao.accs.data.Message;
import com.taobao.accs.p440ut.monitor.SessionMonitor;
import com.taobao.accs.p440ut.monitor.TrafficsMonitor;
import com.taobao.accs.p440ut.p441a.C30241c;
import com.taobao.accs.p440ut.p441a.C30242d;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.C30256k;
import com.taobao.accs.utl.C30262q;
import com.taobao.accs.utl.C30267v;
import com.taobao.accs.utl.UTMini;
import com.taobao.accs.utl.UtilityImpl;
import com.xiaomi.mipush.sdk.Constants;
import java.net.URL;
import java.net.URLEncoder;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import mt.C37812b;
import org.android.spdy.RequestPriority;
import org.android.spdy.SessionCb;
import org.android.spdy.SessionInfo;
import org.android.spdy.SpdyAgent;
import org.android.spdy.SpdyByteArray;
import org.android.spdy.SpdyDataProvider;
import org.android.spdy.SpdyRequest;
import org.android.spdy.SpdySession;
import org.android.spdy.SpdySessionKind;
import org.android.spdy.SpdyVersion;
import org.android.spdy.Spdycb;
import org.android.spdy.SuperviseConnectInfo;
import org.android.spdy.SuperviseData;
import p865pv.C39136a;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.taobao.accs.net.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30235v extends AbstractC30214a implements SessionCb, Spdycb {

    /* renamed from: A */
    private SpdySession f115014A;

    /* renamed from: B */
    private Object f115015B;

    /* renamed from: C */
    private long f115016C;

    /* renamed from: D */
    private long f115017D;

    /* renamed from: E */
    private long f115018E;

    /* renamed from: F */
    private long f115019F;

    /* renamed from: G */
    private int f115020G;

    /* renamed from: H */
    private String f115021H;

    /* renamed from: I */
    private SessionMonitor f115022I;

    /* renamed from: J */
    private C30241c f115023J;

    /* renamed from: K */
    private boolean f115024K;

    /* renamed from: L */
    private String f115025L;

    /* renamed from: M */
    private boolean f115026M;

    /* renamed from: N */
    private C30221h f115027N;

    /* renamed from: O */
    private String f115028O;

    /* renamed from: o */
    protected ScheduledFuture<?> f115029o;

    /* renamed from: p */
    protected String f115030p;

    /* renamed from: q */
    protected int f115031q;

    /* renamed from: r */
    protected String f115032r;

    /* renamed from: s */
    protected int f115033s;

    /* renamed from: t */
    private int f115034t;

    /* renamed from: u */
    private LinkedList<Message> f115035u;

    /* renamed from: v */
    private a f115036v;

    /* renamed from: w */
    private boolean f115037w;

    /* renamed from: x */
    private String f115038x;

    /* renamed from: y */
    private String f115039y;

    /* renamed from: z */
    private SpdyAgent f115040z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.taobao.accs.net.v$a */
    public class a extends Thread {

        /* renamed from: a */
        public int f115041a;

        /* renamed from: b */
        long f115042b;

        /* renamed from: d */
        private final String f115044d;

        public a(String str) {
            super(str);
            this.f115044d = getName();
            this.f115041a = 0;
        }

        /* renamed from: a */
        private void m122448a(boolean z11) throws InterruptedException {
            if (C30235v.this.f115034t == 1) {
                if (C30235v.this.f115034t != 1 || System.currentTimeMillis() - this.f115042b <= 5000) {
                    return;
                }
                this.f115041a = 0;
                return;
            }
            ALog.m122465d(C30235v.this.mo122385d(), "tryConnect", "force", Boolean.valueOf(z11));
            if (!UtilityImpl.m122512i(C30235v.this.f114945d)) {
                ALog.m122467e(this.f115044d, "Network not available", new Object[0]);
                return;
            }
            if (z11) {
                this.f115041a = 0;
            }
            ALog.m122468i(this.f115044d, "tryConnect", "force", Boolean.valueOf(z11), "failTimes", Integer.valueOf(this.f115041a));
            if (C30235v.this.f115034t != 1 && this.f115041a >= 4) {
                C30235v.this.f115024K = true;
                ALog.m122467e(this.f115044d, "tryConnect fail", "maxTimes", 4);
                return;
            }
            if (C30235v.this.f115034t != 1) {
                if (C30235v.this.f114944c == 1 && this.f115041a == 0) {
                    ALog.m122468i(this.f115044d, "tryConnect in app, no sleep", new Object[0]);
                } else {
                    ALog.m122468i(this.f115044d, "tryConnect, need sleep", new Object[0]);
                    try {
                        Thread.sleep(5000L);
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                    }
                }
                C30235v.this.f115025L = "";
                if (this.f115041a == 3) {
                    C30235v.this.f115027N.m122409b(C30235v.this.m122446p());
                }
                C30235v.this.m122434d((String) null);
                C30235v.this.f115022I.setRetryTimes(this.f115041a);
                if (C30235v.this.f115034t == 1) {
                    this.f115042b = System.currentTimeMillis();
                    return;
                }
                this.f115041a++;
                ALog.m122467e(this.f115044d, "try connect fail, ready for reconnect", new Object[0]);
                m122448a(false);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:127:0x0390 A[Catch: all -> 0x032a, TryCatch #5 {all -> 0x032a, blocks: (B:100:0x0310, B:102:0x031d, B:105:0x032d, B:106:0x0333, B:126:0x038f, B:127:0x0390, B:128:0x03a0, B:134:0x03af, B:107:0x0334, B:109:0x0342, B:111:0x0350, B:113:0x0354, B:115:0x035a, B:120:0x0365, B:121:0x0375, B:122:0x0378, B:123:0x038b, B:129:0x03a1, B:130:0x03aa), top: B:230:0x0310, inners: #0, #9 }] */
        /* JADX WARN: Removed duplicated region for block: B:166:0x0471 A[Catch: all -> 0x040b, TryCatch #7 {all -> 0x040b, blocks: (B:139:0x03f1, B:141:0x03fe, B:144:0x040e, B:145:0x0414, B:165:0x0470, B:166:0x0471, B:167:0x0481, B:173:0x0490, B:146:0x0415, B:148:0x0423, B:150:0x0431, B:152:0x0435, B:154:0x043b, B:159:0x0446, B:160:0x0456, B:161:0x0459, B:162:0x046c, B:168:0x0482, B:169:0x048b), top: B:233:0x03f1, inners: #1, #10 }] */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0069 A[Catch: all -> 0x0049, TryCatch #4 {, blocks: (B:7:0x0029, B:9:0x0035, B:17:0x0053, B:19:0x0069, B:21:0x007b, B:23:0x0083, B:14:0x004d, B:15:0x0050), top: B:228:0x0029, inners: #6 }] */
        /* JADX WARN: Removed duplicated region for block: B:230:0x0310 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:233:0x03f1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            Message message;
            Integer num;
            Integer num2;
            Integer num3;
            ALog.m122468i(this.f115044d, "NetworkThread run", new Object[0]);
            this.f115041a = 0;
            Message message2 = null;
            while (C30235v.this.f115037w) {
                ALog.m122465d(this.f115044d, "ready to get message", new Object[0]);
                synchronized (C30235v.this.f115035u) {
                    if (C30235v.this.f115035u.size() == 0) {
                        try {
                            ALog.m122465d(this.f115044d, "no message, wait", new Object[0]);
                            C30235v.this.f115035u.wait();
                            ALog.m122465d(this.f115044d, "try get message", new Object[0]);
                            if (C30235v.this.f115035u.size() != 0) {
                                message2 = (Message) C30235v.this.f115035u.getFirst();
                                if (message2.getNetPermanceMonitor() != null) {
                                    message2.getNetPermanceMonitor().onTakeFromQueue();
                                }
                            }
                            message = message2;
                        } catch (InterruptedException e11) {
                            e11.printStackTrace();
                        }
                    } else {
                        ALog.m122465d(this.f115044d, "try get message", new Object[0]);
                        if (C30235v.this.f115035u.size() != 0) {
                        }
                        message = message2;
                    }
                }
                if (!C30235v.this.f115037w) {
                    break;
                }
                if (message != null) {
                    ALog.m122465d(this.f115044d, "sendMessage not null", new Object[0]);
                    boolean z11 = true;
                    try {
                        int type = message.getType();
                        ALog.m122468i(this.f115044d, "sendMessage", "type", Message.MsgType.name(type), "status", Integer.valueOf(C30235v.this.f115034t));
                        if (type == 2) {
                            try {
                                if (C30235v.this.f114944c == 1) {
                                    ALog.m122465d(this.f115044d, "sendMessage INAPP ping, skip", new Object[0]);
                                    try {
                                        ALog.m122465d(this.f115044d, "send succ, remove it", new Object[0]);
                                        synchronized (C30235v.this.f115035u) {
                                            C30235v.this.f115035u.remove(message);
                                        }
                                    } catch (Throwable th2) {
                                        ALog.m122466e(this.f115044d, " run finally error", th2, new Object[0]);
                                    }
                                } else {
                                    try {
                                        if (System.currentTimeMillis() - C30235v.this.f115016C >= (AbstractC30220g.m122397a(C30235v.this.f114945d).m122400b() - 1) * 1000 || message.force) {
                                            ALog.m122465d(this.f115044d, "sendMessage", "force", Boolean.valueOf(message.force), "last ping", Long.valueOf(System.currentTimeMillis() - C30235v.this.f115016C));
                                            m122448a(true);
                                            if (C30235v.this.f115014A == null || C30235v.this.f115034t != 1) {
                                                z11 = false;
                                                C30235v.this.m122443t();
                                                if (z11) {
                                                    try {
                                                        C30235v.this.m122445o();
                                                        if (C30235v.this.f115022I != null) {
                                                            C30235v.this.f115022I.setCloseReason("send fail");
                                                        }
                                                        synchronized (C30235v.this.f115035u) {
                                                            try {
                                                                for (int size = C30235v.this.f115035u.size() - 1; size >= 0; size--) {
                                                                    Message message3 = (Message) C30235v.this.f115035u.get(size);
                                                                    if (message3 != null && (num3 = message3.command) != null && (num3.intValue() == 100 || message3.command.intValue() == 201)) {
                                                                        C30235v.this.f114946e.m122311a(message3, -1);
                                                                        C30235v.this.f115035u.remove(size);
                                                                    }
                                                                }
                                                                ALog.m122467e(this.f115044d, "network disconnected, wait", new Object[0]);
                                                                C30235v.this.f115035u.wait();
                                                            } finally {
                                                            }
                                                        }
                                                    } catch (Throwable th3) {
                                                        ALog.m122466e(this.f115044d, " run finally error", th3, new Object[0]);
                                                    }
                                                } else {
                                                    ALog.m122465d(this.f115044d, "send succ, remove it", new Object[0]);
                                                    synchronized (C30235v.this.f115035u) {
                                                        C30235v.this.f115035u.remove(message);
                                                    }
                                                }
                                            } else if (System.currentTimeMillis() - C30235v.this.f115016C >= (AbstractC30220g.m122397a(C30235v.this.f114945d).m122400b() - 1) * 1000) {
                                                ALog.m122468i(this.f115044d, "sendMessage onSendPing", new Object[0]);
                                                C30235v.this.f114946e.m122308a();
                                                C30235v.this.f115014A.submitPing();
                                                C30235v.this.f115022I.onSendPing();
                                                C30235v.this.f115016C = System.currentTimeMillis();
                                                C30235v.this.f115017D = System.nanoTime();
                                                C30235v.this.m122387f();
                                            }
                                        } else {
                                            m122448a(false);
                                        }
                                        C30235v.this.m122443t();
                                        if (z11) {
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        try {
                                            C30256k.m122538a("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, message.serviceId, "1", C30235v.this.f114944c + th.toString());
                                            th.printStackTrace();
                                            ALog.m122466e(this.f115044d, "service connection run", th, new Object[0]);
                                            if (z11) {
                                            }
                                            message2 = message;
                                        } catch (Throwable th5) {
                                            try {
                                                if (z11) {
                                                    ALog.m122465d(this.f115044d, "send succ, remove it", new Object[0]);
                                                    synchronized (C30235v.this.f115035u) {
                                                        C30235v.this.f115035u.remove(message);
                                                        throw th5;
                                                    }
                                                }
                                                C30235v.this.m122445o();
                                                if (C30235v.this.f115022I != null) {
                                                    C30235v.this.f115022I.setCloseReason("send fail");
                                                }
                                                synchronized (C30235v.this.f115035u) {
                                                    try {
                                                        for (int size2 = C30235v.this.f115035u.size() - 1; size2 >= 0; size2--) {
                                                            Message message4 = (Message) C30235v.this.f115035u.get(size2);
                                                            if (message4 != null && (num = message4.command) != null && (num.intValue() == 100 || message4.command.intValue() == 201)) {
                                                                C30235v.this.f114946e.m122311a(message4, -1);
                                                                C30235v.this.f115035u.remove(size2);
                                                            }
                                                        }
                                                        ALog.m122467e(this.f115044d, "network disconnected, wait", new Object[0]);
                                                        C30235v.this.f115035u.wait();
                                                        throw th5;
                                                    } finally {
                                                    }
                                                }
                                            } catch (Throwable th6) {
                                                ALog.m122466e(this.f115044d, " run finally error", th6, new Object[0]);
                                                throw th5;
                                            }
                                            ALog.m122466e(this.f115044d, " run finally error", th6, new Object[0]);
                                            throw th5;
                                        }
                                    }
                                    z11 = true;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                C30256k.m122538a("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, message.serviceId, "1", C30235v.this.f114944c + th.toString());
                                th.printStackTrace();
                                ALog.m122466e(this.f115044d, "service connection run", th, new Object[0]);
                                if (z11) {
                                }
                                message2 = message;
                            }
                        } else {
                            if (type == 1) {
                                m122448a(true);
                                if (C30235v.this.f115034t != 1 || C30235v.this.f115014A == null) {
                                    z11 = false;
                                    C30235v.this.m122443t();
                                    if (z11) {
                                    }
                                } else {
                                    C30235v c30235v = C30235v.this;
                                    byte[] bArrBuild = message.build(c30235v.f114945d, c30235v.f114944c);
                                    message.setSendTime(System.currentTimeMillis());
                                    if (bArrBuild.length <= 49152 || message.command.intValue() == 102) {
                                        int id2 = message.isAck ? -message.getMsgId().getId() : message.getMsgId().getId();
                                        C30235v.this.f115014A.sendCustomControlFrame(id2, 200, 0, bArrBuild.length, bArrBuild);
                                        try {
                                            ALog.m122467e(this.f115044d, "send data", C39136a.f142301d, Integer.valueOf(bArrBuild.length), "dataId", message.getDataId(), "utdid", C30235v.this.f114951j);
                                            C30235v.this.f114946e.m122310a(message);
                                            if (message.isAck) {
                                                ALog.m122467e(this.f115044d, "sendCFrame end ack", "dataId", Integer.valueOf(id2));
                                                C30235v.this.f114953l.put(Integer.valueOf(id2), message);
                                            }
                                            if (message.getNetPermanceMonitor() != null) {
                                                message.getNetPermanceMonitor().onSendData();
                                            }
                                            C30235v.this.mo122371a(message.getDataId(), C30235v.this.f114950i.isQuickReconnect(), message.timeout);
                                            C30235v.this.f114946e.m122314a(new TrafficsMonitor.C30245a(message.serviceId, GlobalAppRuntimeInfo.isAppBackground(), C30235v.this.m122446p(), bArrBuild.length));
                                        } catch (Throwable th8) {
                                            th = th8;
                                            z11 = true;
                                            C30256k.m122538a("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, message.serviceId, "1", C30235v.this.f114944c + th.toString());
                                            th.printStackTrace();
                                            ALog.m122466e(this.f115044d, "service connection run", th, new Object[0]);
                                            if (z11) {
                                                ALog.m122465d(this.f115044d, "send succ, remove it", new Object[0]);
                                                synchronized (C30235v.this.f115035u) {
                                                    C30235v.this.f115035u.remove(message);
                                                }
                                            } else {
                                                try {
                                                    C30235v.this.m122445o();
                                                    if (C30235v.this.f115022I != null) {
                                                        C30235v.this.f115022I.setCloseReason("send fail");
                                                    }
                                                    synchronized (C30235v.this.f115035u) {
                                                        try {
                                                            for (int size3 = C30235v.this.f115035u.size() - 1; size3 >= 0; size3--) {
                                                                Message message5 = (Message) C30235v.this.f115035u.get(size3);
                                                                if (message5 != null && (num2 = message5.command) != null && (num2.intValue() == 100 || message5.command.intValue() == 201)) {
                                                                    C30235v.this.f114946e.m122311a(message5, -1);
                                                                    C30235v.this.f115035u.remove(size3);
                                                                }
                                                            }
                                                            ALog.m122467e(this.f115044d, "network disconnected, wait", new Object[0]);
                                                            C30235v.this.f115035u.wait();
                                                        } finally {
                                                        }
                                                    }
                                                } catch (Throwable th9) {
                                                    ALog.m122466e(this.f115044d, " run finally error", th9, new Object[0]);
                                                }
                                            }
                                            message2 = message;
                                        }
                                    } else {
                                        C30235v.this.f114946e.m122311a(message, -4);
                                    }
                                }
                            } else {
                                m122448a(false);
                                ALog.m122467e(this.f115044d, "skip msg", "type", Integer.valueOf(type));
                            }
                            z11 = true;
                            C30235v.this.m122443t();
                            if (z11) {
                            }
                        }
                    } catch (Throwable th10) {
                        th = th10;
                    }
                }
                message2 = message;
            }
            C30235v.this.m122445o();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public synchronized void m122443t() {
        if (this.f114944c == 1) {
            return;
        }
        this.f115016C = System.currentTimeMillis();
        this.f115017D = System.nanoTime();
        AbstractC30220g.m122397a(this.f114945d).m122399a();
    }

    @Override // com.taobao.accs.net.AbstractC30214a
    /* renamed from: h */
    public boolean mo122389h() {
        return false;
    }

    @Override // org.android.spdy.SessionCb
    public void spdySessionFailedError(SpdySession spdySession, int i11, Object obj) {
        if (spdySession != null) {
            try {
                spdySession.cleanUp();
            } catch (Exception e11) {
                ALog.m122467e(mo122385d(), "session cleanUp has exception: " + e11, new Object[0]);
            }
        }
        a aVar = this.f115036v;
        int i12 = aVar != null ? aVar.f115041a : 0;
        ALog.m122467e(mo122385d(), "spdySessionFailedError", "retryTimes", Integer.valueOf(i12), "errorId", Integer.valueOf(i11));
        this.f115024K = false;
        this.f115026M = true;
        m122433d(3);
        this.f115022I.setFailReason(i11);
        this.f115022I.onConnectStop();
        String str = this.f114944c == 0 ? "service" : "inapp";
        UTMini.getInstance().commitEvent(66001, "DISCONNECT " + str, (Object) Integer.valueOf(i11), (Object) Integer.valueOf(i12), (Object) 221, this.f115039y, this.f115025L);
        C30256k.m122538a("accs", "connect", "retrytimes:" + i12, i11 + "", "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m122434d(String str) {
        char c11;
        SessionInfo sessionInfo;
        int i11 = this.f115034t;
        if (i11 == 2 || i11 == 1) {
            return;
        }
        if (this.f115027N == null) {
            this.f115027N = new C30221h(m122446p());
        }
        List<IConnStrategy> listM122407a = this.f115027N.m122407a(m122446p());
        if (listM122407a == null || listM122407a.size() <= 0) {
            c11 = 1;
            if (str != null) {
                this.f115030p = str;
            } else {
                this.f115030p = m122446p();
            }
            this.f115031q = System.currentTimeMillis() % 2 == 0 ? 80 : 443;
            C30256k.m122537a("accs", BaseMonitor.COUNT_POINT_DNS, "localdns", 0.0d);
            ALog.m122468i(mo122385d(), "connect get ip from amdc fail!!", new Object[0]);
        } else {
            for (IConnStrategy iConnStrategy : listM122407a) {
                if (iConnStrategy != null) {
                    ALog.m122467e(mo122385d(), "connect", IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, iConnStrategy.getIp(), "port", Integer.valueOf(iConnStrategy.getPort()));
                }
            }
            c11 = 1;
            if (this.f115026M) {
                this.f115027N.m122408b();
                this.f115026M = false;
            }
            IConnStrategy iConnStrategyM122405a = this.f115027N.m122405a();
            this.f115030p = iConnStrategyM122405a == null ? m122446p() : iConnStrategyM122405a.getIp();
            this.f115031q = iConnStrategyM122405a != null ? iConnStrategyM122405a.getPort() : 443;
            C30256k.m122537a("accs", BaseMonitor.COUNT_POINT_DNS, "httpdns", 0.0d);
            ALog.m122467e(mo122385d(), "connect from amdc succ", IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, this.f115030p, "port", Integer.valueOf(this.f115031q), "originPos", Integer.valueOf(this.f115027N.m122410c()));
        }
        this.f115038x = "https://" + this.f115030p + Constants.COLON_SEPARATOR + this.f115031q + "/accs/";
        String strMo122385d = mo122385d();
        String str2 = this.f115038x;
        Object[] objArr = new Object[2];
        objArr[0] = "URL";
        objArr[c11] = str2;
        ALog.m122467e(strMo122385d, "connect", objArr);
        this.f115028O = String.valueOf(System.currentTimeMillis());
        if (this.f115022I != null) {
            AppMonitor.getInstance().commitStat(this.f115022I);
        }
        SessionMonitor sessionMonitor = new SessionMonitor();
        this.f115022I = sessionMonitor;
        sessionMonitor.setConnectType(this.f114944c == 0 ? "service" : "inapp");
        if (this.f115040z != null) {
            try {
                this.f115018E = System.currentTimeMillis();
                this.f115019F = System.nanoTime();
                this.f115032r = UtilityImpl.m122481a(this.f114945d);
                this.f115033s = UtilityImpl.m122493b(this.f114945d);
                this.f115016C = System.currentTimeMillis();
                this.f115022I.onStartConnect();
                m122433d(2);
                synchronized (this.f115015B) {
                    try {
                        try {
                            if (TextUtils.isEmpty(this.f115032r) || this.f115033s < 0 || !this.f115024K) {
                                ALog.m122467e(mo122385d(), "connect normal", new Object[0]);
                                sessionInfo = new SessionInfo(this.f115030p, this.f115031q, m122446p() + "_" + this.f114943b, null, 0, this.f115028O, this, 4226);
                                this.f115025L = "";
                            } else {
                                String strMo122385d2 = mo122385d();
                                String str3 = this.f115032r;
                                Integer numValueOf = Integer.valueOf(this.f115033s);
                                Object[] objArr2 = new Object[4];
                                objArr2[0] = "proxy";
                                objArr2[c11] = str3;
                                objArr2[2] = "port";
                                objArr2[3] = numValueOf;
                                ALog.m122467e(strMo122385d2, "connect", objArr2);
                                sessionInfo = new SessionInfo(this.f115030p, this.f115031q, m122446p() + "_" + this.f114943b, this.f115032r, this.f115033s, this.f115028O, this, 4226);
                                this.f115025L = this.f115032r + Constants.COLON_SEPARATOR + this.f115033s;
                            }
                            sessionInfo.setPubKeySeqNum(m122441r());
                            sessionInfo.setConnectionTimeoutMs(AbstractC30214a.ACCS_RECEIVE_TIMEOUT);
                            this.f115014A = this.f115040z.createSession(sessionInfo);
                            this.f115022I.connection_stop_date = 0L;
                            this.f115015B.wait();
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                    } catch (Exception e12) {
                        e12.printStackTrace();
                        this.f115024K = false;
                    }
                }
            } catch (Exception e13) {
                e13.printStackTrace();
            }
        }
    }

    /* renamed from: s */
    private void m122442s() {
        if (this.f115014A == null) {
            m122433d(3);
            return;
        }
        try {
            String strEncode = URLEncoder.encode(UtilityImpl.m122513j(this.f114945d));
            String strM122482a = UtilityImpl.m122482a(m122390i(), this.f114950i.getAppSecret(), UtilityImpl.m122513j(this.f114945d));
            String strM122383c = m122383c(this.f115038x);
            ALog.m122467e(mo122385d(), "auth", "url", strM122383c);
            this.f115039y = strM122383c;
            if (!m122426a(strEncode, m122390i(), strM122482a)) {
                ALog.m122467e(mo122385d(), "auth param error!", new Object[0]);
                m122436e(-6);
            } else {
                SpdyRequest spdyRequest = new SpdyRequest(new URL(strM122383c), "GET", RequestPriority.DEFAULT_PRIORITY, JCameraView.MEDIA_QUALITY_SORRY, AbstractC30214a.ACCS_RECEIVE_TIMEOUT);
                spdyRequest.setDomain(m122446p());
                this.f115014A.submitRequest(spdyRequest, new SpdyDataProvider((byte[]) null), m122446p(), this);
            }
        } catch (Throwable th2) {
            ALog.m122466e(mo122385d(), "auth exception ", th2, new Object[0]);
            m122436e(-7);
        }
    }

    /* renamed from: u */
    private void m122444u() {
        try {
            SpdyAgent.enableDebug = ALog.isPrintLog();
            this.f115040z = SpdyAgent.getInstance(this.f114945d, SpdyVersion.SPDY3, SpdySessionKind.NONE_SESSION);
            if (SpdyAgent.checkLoadSucc()) {
                C30262q.m122551a();
                return;
            }
            ALog.m122467e(mo122385d(), "initClient", new Object[0]);
            this.f115040z = null;
            C30262q.m122552b();
        } catch (Throwable th2) {
            ALog.m122466e(mo122385d(), "initClient", th2, new Object[0]);
        }
    }

    @Override // com.taobao.accs.net.AbstractC30214a
    /* renamed from: c */
    public C30241c mo122382c() {
        if (this.f115023J == null) {
            this.f115023J = new C30241c();
        }
        C30241c c30241c = this.f115023J;
        c30241c.f115065b = this.f114944c;
        c30241c.f115067d = this.f115035u.size();
        this.f115023J.f115072i = UtilityImpl.m122512i(this.f114945d);
        C30241c c30241c2 = this.f115023J;
        c30241c2.f115069f = this.f115025L;
        c30241c2.f115064a = this.f115034t;
        SessionMonitor sessionMonitor = this.f115022I;
        c30241c2.f115066c = sessionMonitor != null && sessionMonitor.getRet();
        this.f115023J.f115073j = m122447q();
        C30241c c30241c3 = this.f115023J;
        C30199d c30199d = this.f114946e;
        c30241c3.f115068e = c30199d != null ? c30199d.m122321d() : 0;
        C30241c c30241c4 = this.f115023J;
        c30241c4.f115070g = this.f115039y;
        return c30241c4;
    }

    @Override // com.taobao.accs.net.AbstractC30214a
    /* renamed from: e */
    public void mo122386e() {
        super.mo122386e();
        this.f115037w = false;
        ThreadPoolExecutorFactory.getScheduledExecutor().execute(new RunnableC30237x(this));
        ALog.m122467e(mo122385d(), "shut down", new Object[0]);
    }

    /* renamed from: p */
    public String m122446p() {
        String channelHost = this.f114950i.getChannelHost();
        ALog.m122468i(mo122385d(), "getChannelHost", "host", channelHost);
        return channelHost == null ? "" : channelHost;
    }

    /* renamed from: q */
    public boolean m122447q() {
        return this.f115037w;
    }

    @Override // org.android.spdy.SessionCb
    public void spdySessionConnectCB(SpdySession spdySession, SuperviseConnectInfo superviseConnectInfo) {
        this.f115020G = superviseConnectInfo.connectTime;
        int i11 = superviseConnectInfo.handshakeTime;
        ALog.m122467e(mo122385d(), "spdySessionConnectCB", "sessionConnectInterval", Integer.valueOf(this.f115020G), "sslTime", Integer.valueOf(i11), "reuse", Integer.valueOf(superviseConnectInfo.sessionTicketReused));
        m122442s();
        this.f115022I.setRet(true);
        this.f115022I.onConnectStop();
        SessionMonitor sessionMonitor = this.f115022I;
        sessionMonitor.tcp_time = this.f115020G;
        sessionMonitor.ssl_time = i11;
        String str = this.f114944c == 0 ? "service" : "inapp";
        UTMini.getInstance().commitEvent(66001, "CONNECTED " + str + " " + superviseConnectInfo.sessionTicketReused, (Object) String.valueOf(this.f115020G), (Object) String.valueOf(i11), (Object) 221, String.valueOf(superviseConnectInfo.sessionTicketReused), this.f115039y, this.f115025L);
        C30256k.m122536a("accs", "connect", "");
    }

    public C30235v(Context context, int i11, String str) {
        super(context, i11, str);
        this.f115034t = 3;
        this.f115035u = new LinkedList<>();
        this.f115037w = true;
        this.f115040z = null;
        this.f115014A = null;
        this.f115015B = new Object();
        this.f115020G = -1;
        this.f115021H = null;
        this.f115024K = false;
        this.f115025L = "";
        this.f115026M = false;
        this.f115027N = new C30221h(m122446p());
        m122444u();
    }

    /* renamed from: r */
    private int m122441r() {
        boolean zM122393l = m122393l();
        if (AccsClientConfig.mEnv == 2) {
            return 0;
        }
        int channelPubKey = this.f114950i.getChannelPubKey();
        if (channelPubKey > 0) {
            ALog.m122468i(mo122385d(), "getPublicKeyType use custom pub key", "pubKey", Integer.valueOf(channelPubKey));
            return channelPubKey;
        }
        if (zM122393l) {
            return 4;
        }
        return 3;
    }

    @Override // org.android.spdy.SessionCb
    public void bioPingRecvCallback(SpdySession spdySession, int i11) {
        ALog.m122471w(mo122385d(), "bioPingRecvCallback uniId:" + i11, new Object[0]);
    }

    @Override // org.android.spdy.SessionCb
    public byte[] getSSLMeta(SpdySession spdySession) {
        spdySession.getDomain();
        return UtilityImpl.m122499c();
    }

    /* renamed from: o */
    public void m122445o() {
        ALog.m122467e(mo122385d(), " force close!", new Object[0]);
        try {
            this.f115014A.closeSession();
            this.f115022I.setCloseType(1);
        } catch (Exception unused) {
        }
        m122433d(3);
    }

    @Override // org.android.spdy.SessionCb
    public int putSSLMeta(SpdySession spdySession, byte[] bArr) {
        spdySession.getDomain();
        return UtilityImpl.m122492b();
    }

    @Override // org.android.spdy.SessionCb
    public void spdyCustomControlFrameFailCallback(SpdySession spdySession, Object obj, int i11, int i12) {
        m122378b(i11);
    }

    @Override // org.android.spdy.SessionCb
    public void spdyCustomControlFrameRecvCallback(SpdySession spdySession, Object obj, int i11, int i12, int i13, int i14, byte[] bArr) {
        String str;
        m122443t();
        ALog.m122467e(mo122385d(), "onFrame", "type", Integer.valueOf(i12), C37812b.f139587j, Integer.valueOf(bArr.length));
        StringBuilder sb2 = new StringBuilder();
        if (ALog.isPrintLog(ALog.Level.D) && bArr.length < 512) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (byte b11 : bArr) {
                sb2.append(Integer.toHexString(b11 & 255));
                sb2.append(" ");
            }
            ALog.m122465d(mo122385d(), ((Object) sb2) + " log time:" + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
        }
        if (i12 == 200) {
            try {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                this.f114946e.m122315a(bArr);
                C30242d c30242dM122324g = this.f114946e.m122324g();
                if (c30242dM122324g != null) {
                    c30242dM122324g.f115077c = String.valueOf(jCurrentTimeMillis2);
                    if (this.f114944c == 0) {
                        str = "service";
                    } else {
                        str = "inapp";
                    }
                    c30242dM122324g.f115081g = str;
                    c30242dM122324g.m122458a();
                }
            } catch (Throwable th2) {
                ALog.m122466e(mo122385d(), "onDataReceive ", th2, new Object[0]);
                UTMini.getInstance().commitEvent(66001, "SERVICE_DATA_RECEIVE", UtilityImpl.m122483a(th2));
            }
            ALog.m122465d(mo122385d(), "try handle msg", new Object[0]);
            m122388g();
        } else {
            ALog.m122467e(mo122385d(), "drop frame", C37812b.f139587j, Integer.valueOf(bArr.length));
        }
        ALog.m122465d(mo122385d(), "spdyCustomControlFrameRecvCallback", new Object[0]);
    }

    @Override // org.android.spdy.Spdycb
    public void spdyDataChunkRecvCB(SpdySession spdySession, boolean z11, long j11, SpdyByteArray spdyByteArray, Object obj) {
        ALog.m122465d(mo122385d(), "spdyDataChunkRecvCB", new Object[0]);
    }

    @Override // org.android.spdy.Spdycb
    public void spdyDataRecvCallback(SpdySession spdySession, boolean z11, long j11, int i11, Object obj) {
        ALog.m122465d(mo122385d(), "spdyDataRecvCallback", new Object[0]);
    }

    @Override // org.android.spdy.Spdycb
    public void spdyDataSendCallback(SpdySession spdySession, boolean z11, long j11, int i11, Object obj) {
        ALog.m122465d(mo122385d(), "spdyDataSendCallback", new Object[0]);
    }

    @Override // org.android.spdy.Spdycb
    public void spdyOnStreamResponse(SpdySession spdySession, long j11, Map<String, List<String>> map, Object obj) throws NumberFormatException {
        String str;
        this.f115016C = System.currentTimeMillis();
        this.f115017D = System.nanoTime();
        try {
            Map<String, String> mapM122485a = UtilityImpl.m122485a(map);
            ALog.m122465d("SilenceConn_", "spdyOnStreamResponse", "header", map);
            int i11 = Integer.parseInt(mapM122485a.get(":status"));
            ALog.m122467e(mo122385d(), "spdyOnStreamResponse", "httpStatusCode", Integer.valueOf(i11));
            if (i11 == 200) {
                m122433d(1);
                String str2 = mapM122485a.get("x-at");
                if (!TextUtils.isEmpty(str2)) {
                    this.f114952k = str2;
                }
                SessionMonitor sessionMonitor = this.f115022I;
                long jCurrentTimeMillis = 0;
                if (sessionMonitor.connection_stop_date > 0) {
                    jCurrentTimeMillis = System.currentTimeMillis() - this.f115022I.connection_stop_date;
                }
                sessionMonitor.auth_time = jCurrentTimeMillis;
                if (this.f114944c == 0) {
                    str = "service";
                } else {
                    str = "inapp";
                }
                UTMini.getInstance().commitEvent(66001, "CONNECTED 200 " + str, (Object) this.f115039y, (Object) this.f115025L, (Object) 221, "0");
                C30256k.m122536a("accs", "auth", "");
            } else {
                m122436e(i11);
            }
        } catch (Exception e11) {
            ALog.m122467e(mo122385d(), e11.toString(), new Object[0]);
            m122445o();
            this.f115022I.setCloseReason("exception");
        }
        ALog.m122465d(mo122385d(), "spdyOnStreamResponse", new Object[0]);
    }

    @Override // org.android.spdy.SessionCb
    public void spdyPingRecvCallback(SpdySession spdySession, long j11, Object obj) {
        ALog.m122465d(mo122385d(), "spdyPingRecvCallback uniId:" + j11, new Object[0]);
        if (j11 >= 0) {
            this.f114946e.m122318b();
            AbstractC30220g.m122397a(this.f114945d).m122403e();
            AbstractC30220g.m122397a(this.f114945d).m122399a();
            this.f115022I.onPingCBReceive();
            if (this.f115022I.ping_rec_times % 2 == 0) {
                UtilityImpl.m122486a(this.f114945d, com.taobao.accs.common.Constants.SP_KEY_SERVICE_END, System.currentTimeMillis());
            }
        }
    }

    @Override // org.android.spdy.Spdycb
    public void spdyRequestRecvCallback(SpdySession spdySession, long j11, Object obj) {
        ALog.m122465d(mo122385d(), "spdyRequestRecvCallback", new Object[0]);
    }

    @Override // org.android.spdy.SessionCb
    public void spdySessionCloseCallback(SpdySession spdySession, Object obj, SuperviseConnectInfo superviseConnectInfo, int i11) {
        String str;
        ALog.m122467e(mo122385d(), "spdySessionCloseCallback", com.taobao.accs.common.Constants.KEY_ERROR_CODE, Integer.valueOf(i11));
        if (spdySession != null) {
            try {
                spdySession.cleanUp();
            } catch (Exception e11) {
                ALog.m122467e(mo122385d(), "session cleanUp has exception: " + e11, new Object[0]);
            }
        }
        m122433d(3);
        this.f115022I.onCloseConnect();
        if (this.f115022I.getConCloseDate() > 0 && this.f115022I.getConStopDate() > 0) {
            this.f115022I.getConCloseDate();
            this.f115022I.getConStopDate();
        }
        this.f115022I.setCloseReason(this.f115022I.getCloseReason() + "tnet error:" + i11);
        if (superviseConnectInfo != null) {
            this.f115022I.live_time = superviseConnectInfo.keepalive_period_second;
        }
        AppMonitor.getInstance().commitStat(this.f115022I);
        for (Message message : this.f114946e.m122322e()) {
            if (message.getNetPermanceMonitor() != null) {
                message.getNetPermanceMonitor().setRet(false);
                message.getNetPermanceMonitor().setFailReason("session close");
                AppMonitor.getInstance().commitStat(message.getNetPermanceMonitor());
            }
        }
        if (this.f114944c == 0) {
            str = "service";
        } else {
            str = "inapp";
        }
        ALog.m122465d(mo122385d(), "spdySessionCloseCallback, conKeepTime:" + this.f115022I.live_time + " connectType:" + str, new Object[0]);
        UTMini uTMini = UTMini.getInstance();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("DISCONNECT CLOSE ");
        sb2.append(str);
        uTMini.commitEvent(66001, sb2.toString(), (Object) Integer.valueOf(i11), (Object) Long.valueOf(this.f115022I.live_time), (Object) 221, this.f115039y, this.f115025L);
    }

    @Override // org.android.spdy.Spdycb
    public void spdyStreamCloseCallback(SpdySession spdySession, long j11, int i11, Object obj, SuperviseData superviseData) {
        ALog.m122465d(mo122385d(), "spdyStreamCloseCallback", new Object[0]);
        if (i11 != 0) {
            ALog.m122467e(mo122385d(), "spdyStreamCloseCallback", HiAnalyticsConstant.HaKey.BI_KEY_RESULT, Integer.valueOf(i11));
            m122436e(i11);
        }
    }

    @Override // com.taobao.accs.net.AbstractC30214a
    /* renamed from: b */
    public void mo122377b() {
        this.f115024K = false;
        this.f114947f = 0;
    }

    /* renamed from: e */
    private void m122436e(int i11) {
        this.f114952k = null;
        m122445o();
        a aVar = this.f115036v;
        int i12 = aVar != null ? aVar.f115041a : 0;
        this.f115022I.setCloseReason("code not 200 is" + i11);
        this.f115026M = true;
        String str = this.f114944c == 0 ? "service" : "inapp";
        UTMini.getInstance().commitEvent(66001, "CONNECTED NO 200 " + str, (Object) Integer.valueOf(i11), (Object) Integer.valueOf(i12), (Object) 221, this.f115039y, this.f115025L);
        C30256k.m122538a("accs", "auth", "", i11 + "", "");
    }

    @Override // com.taobao.accs.net.AbstractC30214a
    /* renamed from: a */
    public void mo122367a() {
        this.f115037w = true;
        ALog.m122465d(mo122385d(), "start", new Object[0]);
        mo122368a(this.f114945d);
        if (this.f115036v == null) {
            ALog.m122468i(mo122385d(), "start thread", new Object[0]);
            a aVar = new a("NetworkThread_" + this.f114954m);
            this.f115036v = aVar;
            aVar.setPriority(2);
            this.f115036v.start();
        }
        mo122373a(false, false);
    }

    @Override // com.taobao.accs.net.AbstractC30214a
    /* renamed from: b */
    public String mo122376b(String str) {
        return "https://" + this.f114950i.getChannelHost();
    }

    @Override // com.taobao.accs.net.AbstractC30214a
    /* renamed from: a */
    public void mo122370a(Message message, boolean z11) {
        if (this.f115037w && message != null) {
            try {
                if (ThreadPoolExecutorFactory.getScheduledExecutor().getQueue().size() <= 1000) {
                    ScheduledFuture<?> scheduledFutureSchedule = ThreadPoolExecutorFactory.getScheduledExecutor().schedule(new RunnableC30236w(this, message, z11), message.delyTime, TimeUnit.MILLISECONDS);
                    if (message.getType() == 1 && message.cunstomDataId != null) {
                        if (message.isControlFrame()) {
                            mo122375a(message.cunstomDataId);
                        }
                        this.f114946e.f114888a.put(message.cunstomDataId, scheduledFutureSchedule);
                    }
                    if (message.getNetPermanceMonitor() != null) {
                        message.getNetPermanceMonitor().setDeviceId(UtilityImpl.m122513j(this.f114945d));
                        message.getNetPermanceMonitor().setConnType(this.f114944c);
                        message.getNetPermanceMonitor().onEnterQueueData();
                        return;
                    }
                    return;
                }
                throw new RejectedExecutionException("accs");
            } catch (RejectedExecutionException unused) {
                this.f114946e.m122311a(message, ErrorCode.MESSAGE_QUEUE_FULL);
                ALog.m122467e(mo122385d(), "send queue full count:" + ThreadPoolExecutorFactory.getScheduledExecutor().getQueue().size(), new Object[0]);
                return;
            } catch (Throwable th2) {
                this.f114946e.m122311a(message, -8);
                ALog.m122466e(mo122385d(), "send error", th2, new Object[0]);
                return;
            }
        }
        ALog.m122467e(mo122385d(), "not running or msg null! " + this.f115037w, new Object[0]);
    }

    @Override // com.taobao.accs.net.AbstractC30214a
    /* renamed from: a */
    public void mo122373a(boolean z11, boolean z12) {
        ALog.m122465d(mo122385d(), "try ping, force:" + z11, new Object[0]);
        if (this.f114944c == 1) {
            ALog.m122465d(mo122385d(), "INAPP, skip", new Object[0]);
            return;
        }
        Message messageBuildPing = Message.BuildPing(z11, (int) (z12 ? Math.random() * 10.0d * 1000.0d : 0.0d));
        int pingTimeout = this.f114950i.getPingTimeout();
        if (pingTimeout > 0) {
            messageBuildPing.timeout = pingTimeout;
        }
        m122381b(messageBuildPing, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m122423a(Message message) {
        if (message.command == null || this.f115035u.size() == 0) {
            return;
        }
        for (int size = this.f115035u.size() - 1; size >= 0; size--) {
            Message message2 = this.f115035u.get(size);
            if (message2 != null && message2.command != null && message2.getPackageName().equals(message.getPackageName())) {
                switch (message.command.intValue()) {
                    case 1:
                    case 2:
                        if (message2.command.intValue() == 1 || message2.command.intValue() == 2) {
                            this.f115035u.remove(size);
                            break;
                        }
                        break;
                    case 3:
                    case 4:
                        if (message2.command.intValue() == 3 || message2.command.intValue() == 4) {
                            this.f115035u.remove(size);
                            break;
                        }
                        break;
                    case 5:
                    case 6:
                        if (message2.command.intValue() == 5 || message2.command.intValue() == 6) {
                            this.f115035u.remove(size);
                            break;
                        }
                        break;
                }
                ALog.m122465d(mo122385d(), "clearRepeatControlCommand message:" + message2.command + "/" + message2.getPackageName(), new Object[0]);
            }
        }
        C30199d c30199d = this.f114946e;
        if (c30199d != null) {
            c30199d.m122319b(message);
        }
    }

    /* renamed from: d */
    private synchronized void m122433d(int i11) {
        ALog.m122467e(mo122385d(), "notifyStatus start", "status", m122366a(i11));
        if (i11 == this.f115034t) {
            ALog.m122468i(mo122385d(), "ignore notifyStatus", new Object[0]);
            return;
        }
        this.f115034t = i11;
        if (i11 == 1) {
            AbstractC30220g.m122397a(this.f114945d).m122404f();
            m122443t();
            ScheduledFuture<?> scheduledFuture = this.f115029o;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            }
            synchronized (this.f115015B) {
                try {
                    this.f115015B.notifyAll();
                } catch (Exception unused) {
                }
            }
            synchronized (this.f115035u) {
                try {
                    this.f115035u.notifyAll();
                } catch (Exception unused2) {
                }
            }
            ALog.m122468i(mo122385d(), "notifyStatus end", "status", m122366a(i11));
        }
        if (i11 == 2) {
            ScheduledFuture<?> scheduledFuture2 = this.f115029o;
            if (scheduledFuture2 != null) {
                scheduledFuture2.cancel(true);
            }
            ThreadPoolExecutorFactory.getScheduledExecutor().schedule(new RunnableC30238y(this, this.f115028O), 120000L, TimeUnit.MILLISECONDS);
        } else if (i11 == 3) {
            m122443t();
            AbstractC30220g.m122397a(this.f114945d).m122402d();
            synchronized (this.f115015B) {
                try {
                    this.f115015B.notifyAll();
                } catch (Exception unused3) {
                }
            }
            this.f114946e.m122309a(-10);
            mo122373a(false, true);
        }
        ALog.m122468i(mo122385d(), "notifyStatus end", "status", m122366a(i11));
    }

    /* renamed from: a */
    private boolean m122426a(String str, String str2, String str3) {
        int i11 = 1;
        if (C30267v.m122573b(this.f114945d) == 2 || (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3))) {
            return true;
        }
        m122433d(3);
        if (!TextUtils.isEmpty(str)) {
            if (TextUtils.isEmpty(str2)) {
                i11 = 2;
            } else if (TextUtils.isEmpty(str3)) {
                i11 = 3;
            }
        }
        this.f115022I.setFailReason(i11);
        this.f115022I.onConnectStop();
        String str4 = this.f114944c == 0 ? "service" : "inapp";
        a aVar = this.f115036v;
        int i12 = aVar != null ? aVar.f115041a : 0;
        UTMini.getInstance().commitEvent(66001, "DISCONNECT " + str4, (Object) Integer.valueOf(i11), (Object) Integer.valueOf(i12), (Object) 221, this.f115039y, this.f115025L);
        C30256k.m122538a("accs", "connect", "retrytimes:" + i12, i11 + "", "");
        return false;
    }

    @Override // com.taobao.accs.net.AbstractC30214a
    /* renamed from: a */
    public void mo122372a(String str, boolean z11, String str2) {
        try {
            m122433d(4);
            m122445o();
            this.f115022I.setCloseReason(str2);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.taobao.accs.net.AbstractC30214a
    /* renamed from: a */
    public boolean mo122375a(String str) {
        boolean z11;
        String str2;
        synchronized (this.f115035u) {
            try {
                z11 = true;
                int size = this.f115035u.size() - 1;
                while (true) {
                    if (size >= 0) {
                        Message message = this.f115035u.get(size);
                        if (message != null && message.getType() == 1 && (str2 = message.cunstomDataId) != null && str2.equals(str)) {
                            this.f115035u.remove(size);
                            break;
                        }
                        size--;
                    } else {
                        z11 = false;
                        break;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z11;
    }

    @Override // com.taobao.accs.net.AbstractC30214a
    /* renamed from: a */
    public void mo122368a(Context context) {
        if (this.f114948g) {
            return;
        }
        super.mo122368a(context);
        GlobalAppRuntimeInfo.setBackground(false);
        this.f114948g = true;
        ALog.m122468i(mo122385d(), "init awcn success!", new Object[0]);
    }

    @Override // com.taobao.accs.net.AbstractC30214a
    /* renamed from: d */
    public String mo122385d() {
        return "SilenceConn_" + this.f114954m;
    }
}
