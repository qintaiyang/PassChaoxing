package com.taobao.accs.net;

import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.Session;
import anet.channel.SessionCenter;
import anet.channel.entity.ConnType;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.data.Message;
import com.taobao.accs.p440ut.monitor.TrafficsMonitor;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.C30256k;
import com.taobao.accs.utl.C30265t;
import java.net.URL;
import java.util.Objects;
import mt.C37812b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.taobao.accs.net.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class RunnableC30228o implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Message f114997a;

    /* renamed from: b */
    final /* synthetic */ C30224k f114998b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30228o(C30224k c30224k, Message message) {
        this.f114998b = c30224k;
        this.f114997a = message;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e4 A[Catch: all -> 0x0281, TRY_LEAVE, TryCatch #1 {all -> 0x0281, blocks: (B:22:0x007d, B:28:0x0099, B:41:0x00e4, B:39:0x00cf), top: B:151:0x007d }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x028c  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws Exception {
        Object obj;
        char c11;
        char c12;
        String string;
        Session throwsException;
        String str;
        Object obj2;
        char c13;
        boolean z11;
        String str2;
        NBSRunnableInstrumentation.preRunMethod(this);
        Message message = this.f114997a;
        if (message != null) {
            if (message.getNetPermanceMonitor() != null) {
                this.f114997a.getNetPermanceMonitor().onTakeFromQueue();
            }
            int type = this.f114997a.getType();
            try {
                if (ALog.isPrintLog(ALog.Level.D) || "accs-impaas".equals(this.f114997a.serviceId)) {
                    c11 = 3;
                    try {
                        c12 = 2;
                        ALog.m122467e(this.f114998b.mo122385d(), "sendMessage start", "dataId", this.f114997a.getDataId(), "type", Message.MsgType.name(type));
                    } catch (Throwable th2) {
                        th = th2;
                        obj = "status";
                        try {
                            C30256k.m122538a("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, this.f114997a.serviceId, "", this.f114998b.f114944c + th.toString());
                            ALog.m122466e(this.f114998b.mo122385d(), "sendMessage", th, new Object[0]);
                            if (!"accs".equals(this.f114997a.serviceId) || "accs-impaas".equals(this.f114997a.serviceId)) {
                                String strMo122385d = this.f114998b.mo122385d();
                                String dataId = this.f114997a.getDataId();
                                Object[] objArr = new Object[4];
                                objArr[0] = "dataId";
                                objArr[1] = dataId;
                                objArr[2] = obj;
                                objArr[c11] = Boolean.TRUE;
                                ALog.m122467e(strMo122385d, "sendMessage end", objArr);
                            } else {
                                String strMo122385d2 = this.f114998b.mo122385d();
                                String dataId2 = this.f114997a.getDataId();
                                Object[] objArr2 = new Object[4];
                                objArr2[0] = "dataId";
                                objArr2[1] = dataId2;
                                objArr2[2] = obj;
                                objArr2[c11] = Boolean.TRUE;
                                ALog.m122467e(strMo122385d2, "sendMessage end", objArr2);
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        } finally {
                            if ("accs".equals(this.f114997a.serviceId) || "accs-impaas".equals(this.f114997a.serviceId)) {
                                String strMo122385d3 = this.f114998b.mo122385d();
                                String dataId3 = this.f114997a.getDataId();
                                Object[] objArr3 = new Object[4];
                                objArr3[0] = "dataId";
                                objArr3[1] = dataId3;
                                objArr3[2] = obj;
                                objArr3[c11] = Boolean.TRUE;
                                ALog.m122467e(strMo122385d3, "sendMessage end", objArr3);
                            } else {
                                String strMo122385d4 = this.f114998b.mo122385d();
                                String dataId4 = this.f114997a.getDataId();
                                Object[] objArr4 = new Object[4];
                                objArr4[0] = "dataId";
                                objArr4[1] = dataId4;
                                objArr4[2] = obj;
                                objArr4[c11] = Boolean.TRUE;
                                ALog.m122467e(strMo122385d4, "sendMessage end", objArr4);
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    }
                } else {
                    c11 = 3;
                    c12 = 2;
                }
                try {
                    if (type == 1) {
                        try {
                            Message message2 = this.f114997a;
                            if (message2.host == null) {
                                this.f114998b.f114946e.m122311a(message2, -5);
                                obj2 = "status";
                                c13 = 0;
                            } else {
                                SessionCenter sessionCenter = SessionCenter.getInstance(this.f114998b.f114950i.getAppKey());
                                this.f114998b.m122415a(sessionCenter, this.f114997a.host.getHost(), false);
                                try {
                                    try {
                                        throwsException = sessionCenter.getThrowsException(this.f114997a.host.toString(), ConnType.TypeLevel.SPDY, C30265t.m122566d());
                                        string = null;
                                    } catch (Exception e11) {
                                        e = e11;
                                        ALog.m122466e(this.f114998b.mo122385d(), "get session null", e, new Object[0]);
                                        string = e.toString();
                                        throwsException = null;
                                        if (throwsException == null) {
                                        }
                                        str2 = str;
                                        if (!z11) {
                                        }
                                        if ("accs".equals(this.f114997a.serviceId)) {
                                        }
                                        NBSRunnableInstrumentation.sufRunMethod(this);
                                    }
                                } catch (Exception e12) {
                                    e = e12;
                                } catch (Throwable th3) {
                                    th = th3;
                                    obj = "status";
                                    C30256k.m122538a("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, this.f114997a.serviceId, "", this.f114998b.f114944c + th.toString());
                                    ALog.m122466e(this.f114998b.mo122385d(), "sendMessage", th, new Object[0]);
                                    if ("accs".equals(this.f114997a.serviceId)) {
                                    }
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                }
                                if (throwsException == null) {
                                    Message message3 = this.f114997a;
                                    C30224k c30224k = this.f114998b;
                                    byte[] bArrBuild = message3.build(c30224k.f114945d, c30224k.f114944c);
                                    try {
                                        if (!str.equals(str)) {
                                            try {
                                                if ("accs-impaas".equals(this.f114997a.serviceId)) {
                                                    str = string;
                                                    c13 = 0;
                                                    String strMo122385d5 = this.f114998b.mo122385d();
                                                    String dataId5 = this.f114997a.getDataId();
                                                    Message message4 = this.f114997a;
                                                    Integer num = message4.command;
                                                    URL url = message4.host;
                                                    Integer numValueOf = Integer.valueOf(bArrBuild == null ? 0 : bArrBuild.length);
                                                    String str3 = this.f114998b.f114951j;
                                                    obj2 = "status";
                                                    Object[] objArr5 = new Object[10];
                                                    objArr5[0] = "dataId";
                                                    objArr5[1] = dataId5;
                                                    objArr5[c12] = "command";
                                                    objArr5[c11] = num;
                                                    objArr5[4] = "host";
                                                    objArr5[5] = url;
                                                    objArr5[6] = C37812b.f139587j;
                                                    objArr5[7] = numValueOf;
                                                    objArr5[8] = "utdid";
                                                    objArr5[9] = str3;
                                                    ALog.m122467e(strMo122385d5, "sendMessage", objArr5);
                                                } else {
                                                    if (ALog.isPrintLog(ALog.Level.I)) {
                                                        String strMo122385d6 = this.f114998b.mo122385d();
                                                        try {
                                                            String dataId6 = this.f114997a.getDataId();
                                                            c13 = 0;
                                                            try {
                                                                Message message5 = this.f114997a;
                                                                Integer num2 = message5.command;
                                                                URL url2 = message5.host;
                                                                Integer numValueOf2 = Integer.valueOf(bArrBuild == null ? 0 : bArrBuild.length);
                                                                str = string;
                                                                String str4 = this.f114998b.f114951j;
                                                                Object[] objArr6 = new Object[10];
                                                                objArr6[0] = "dataId";
                                                                objArr6[1] = dataId6;
                                                                objArr6[c12] = "command";
                                                                objArr6[c11] = num2;
                                                                objArr6[4] = "host";
                                                                objArr6[5] = url2;
                                                                objArr6[6] = C37812b.f139587j;
                                                                objArr6[7] = numValueOf2;
                                                                objArr6[8] = "utdid";
                                                                objArr6[9] = str4;
                                                                ALog.m122465d(strMo122385d6, "sendMessage", objArr6);
                                                            } catch (Throwable th4) {
                                                                th = th4;
                                                                obj = "status";
                                                                C30256k.m122538a("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, this.f114997a.serviceId, "", this.f114998b.f114944c + th.toString());
                                                                ALog.m122466e(this.f114998b.mo122385d(), "sendMessage", th, new Object[0]);
                                                                if ("accs".equals(this.f114997a.serviceId)) {
                                                                    String strMo122385d7 = this.f114998b.mo122385d();
                                                                    String dataId7 = this.f114997a.getDataId();
                                                                    Object[] objArr7 = new Object[4];
                                                                    objArr7[0] = "dataId";
                                                                    objArr7[1] = dataId7;
                                                                    objArr7[2] = obj;
                                                                    objArr7[c11] = Boolean.TRUE;
                                                                    ALog.m122467e(strMo122385d7, "sendMessage end", objArr7);
                                                                }
                                                                NBSRunnableInstrumentation.sufRunMethod(this);
                                                            }
                                                        } catch (Throwable th5) {
                                                            th = th5;
                                                            obj = "status";
                                                            C30256k.m122538a("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, this.f114997a.serviceId, "", this.f114998b.f114944c + th.toString());
                                                            ALog.m122466e(this.f114998b.mo122385d(), "sendMessage", th, new Object[0]);
                                                            if ("accs".equals(this.f114997a.serviceId)) {
                                                            }
                                                            NBSRunnableInstrumentation.sufRunMethod(this);
                                                        }
                                                    } else {
                                                        str = string;
                                                        c13 = 0;
                                                    }
                                                    obj2 = "status";
                                                }
                                                this.f114997a.setSendTime(System.currentTimeMillis());
                                                Objects.requireNonNull(bArrBuild);
                                                if (bArrBuild.length <= 49152 || this.f114997a.command.intValue() == 102) {
                                                    this.f114998b.f114946e.m122310a(this.f114997a);
                                                    Message message6 = this.f114997a;
                                                    int id2 = message6.isAck ? -message6.getMsgId().getId() : message6.getMsgId().getId();
                                                    if (this.f114997a.isAck) {
                                                        this.f114998b.f114953l.put(Integer.valueOf(id2), this.f114997a);
                                                    }
                                                    throwsException.sendCustomFrame(id2, bArrBuild, 200);
                                                    if (this.f114997a.getNetPermanceMonitor() != null) {
                                                        this.f114997a.getNetPermanceMonitor().onSendData();
                                                    }
                                                    this.f114998b.mo122371a(this.f114997a.getDataId(), this.f114998b.f114950i.isQuickReconnect(), this.f114997a.timeout);
                                                    this.f114998b.f114946e.m122314a(new TrafficsMonitor.C30245a(this.f114997a.serviceId, GlobalAppRuntimeInfo.isAppBackground(), this.f114997a.host.toString(), bArrBuild.length));
                                                } else {
                                                    this.f114998b.f114946e.m122311a(this.f114997a, -4);
                                                }
                                                z11 = true;
                                            } catch (Throwable th6) {
                                                th = th6;
                                            }
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                    }
                                } else {
                                    str = string;
                                    obj2 = "status";
                                    c13 = 0;
                                    z11 = false;
                                }
                                str2 = str;
                                if (!z11) {
                                    if (type == 1) {
                                        if (this.f114997a.isTimeOut() || !this.f114998b.m122374a(this.f114997a, 2000)) {
                                            this.f114998b.f114946e.m122311a(this.f114997a, -11);
                                            String str5 = this.f114997a.serviceId;
                                            if (str2 == null) {
                                                str2 = "conn time out";
                                            }
                                            C30256k.m122538a("accs", BaseMonitor.COUNT_SESSION_ERROR, str5, str2, String.valueOf(-11));
                                        }
                                        Message message7 = this.f114997a;
                                        if (message7.retryTimes == 1 && message7.getNetPermanceMonitor() != null) {
                                            C30256k.m122537a("accs", BaseMonitor.COUNT_POINT_RESEND, "total_accs", 0.0d);
                                        }
                                    } else {
                                        this.f114998b.f114946e.m122311a(this.f114997a, -11);
                                        String str6 = this.f114997a.serviceId;
                                        if (str2 == null) {
                                            str2 = "conn time out";
                                        }
                                        C30256k.m122538a("accs", BaseMonitor.COUNT_SESSION_ERROR, str6, str2, String.valueOf(-11));
                                    }
                                }
                                if ("accs".equals(this.f114997a.serviceId) || "accs-impaas".equals(this.f114997a.serviceId)) {
                                    String strMo122385d8 = this.f114998b.mo122385d();
                                    String dataId8 = this.f114997a.getDataId();
                                    Boolean boolValueOf = Boolean.valueOf(z11);
                                    Object[] objArr8 = new Object[4];
                                    objArr8[c13] = "dataId";
                                    objArr8[1] = dataId8;
                                    objArr8[2] = obj2;
                                    objArr8[c11] = boolValueOf;
                                    ALog.m122467e(strMo122385d8, "sendMessage end", objArr8);
                                } else {
                                    String strMo122385d9 = this.f114998b.mo122385d();
                                    String dataId9 = this.f114997a.getDataId();
                                    Boolean boolValueOf2 = Boolean.valueOf(z11);
                                    Object[] objArr9 = new Object[4];
                                    objArr9[c13] = "dataId";
                                    objArr9[1] = dataId9;
                                    objArr9[2] = obj2;
                                    objArr9[c11] = boolValueOf2;
                                    ALog.m122467e(strMo122385d9, "sendMessage end", objArr9);
                                }
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            obj = "status";
                        }
                    } else {
                        obj2 = "status";
                        c13 = 0;
                        ALog.m122467e(this.f114998b.mo122385d(), "sendMessage skip", "type", Message.MsgType.name(type));
                    }
                    z11 = true;
                    str2 = null;
                    if (!z11) {
                    }
                    if ("accs".equals(this.f114997a.serviceId)) {
                        String strMo122385d82 = this.f114998b.mo122385d();
                        String dataId82 = this.f114997a.getDataId();
                        Boolean boolValueOf3 = Boolean.valueOf(z11);
                        Object[] objArr82 = new Object[4];
                        objArr82[c13] = "dataId";
                        objArr82[1] = dataId82;
                        objArr82[2] = obj2;
                        objArr82[c11] = boolValueOf3;
                        ALog.m122467e(strMo122385d82, "sendMessage end", objArr82);
                    }
                } catch (Throwable th9) {
                    th = th9;
                }
            } catch (Throwable th10) {
                th = th10;
                obj = "status";
                c11 = 3;
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
