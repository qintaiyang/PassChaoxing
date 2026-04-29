package com.networkbench.agent.impl.plugin.p418c;

import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.logtrack.Logan;
import com.networkbench.agent.impl.logtrack.LoganConfig;
import com.networkbench.agent.impl.logtrack.SendLogCallback;
import com.networkbench.agent.impl.logtrack.SendLogRunnable;
import com.networkbench.agent.impl.plugin.p418c.C29574b;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29692c;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.Logger;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.plugin.c.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29579g {

    /* renamed from: a */
    public static int f111661a = 0;

    /* renamed from: c */
    private static final String f111662c = "NBSAgent.LogTrackWrapper";

    /* renamed from: d */
    private static final String f111663d = "nbs_logtrack_v1";

    /* renamed from: e */
    private static int f111664e = 8;

    /* renamed from: f */
    private static int f111665f = 128;

    /* renamed from: g */
    private static int f111666g = 4096;

    /* renamed from: h */
    private static final long f111667h = 104857600;

    /* renamed from: b */
    protected boolean f111668b;

    /* renamed from: i */
    private C29692c f111669i;

    /* renamed from: j */
    private Object f111670j;

    /* renamed from: k */
    private Object f111671k;

    /* renamed from: l */
    private String f111672l;

    /* renamed from: m */
    private String f111673m;

    /* renamed from: n */
    private C29574b f111674n;

    /* renamed from: o */
    private String f111675o = "";

    /* renamed from: d */
    private String m118954d() {
        String str = this.f111672l;
        if (str != null && str.length() == 32) {
            return this.f111672l.substring(0, 16);
        }
        Logger.error(f111662c, "error, secretKey32 is " + this.f111672l);
        return "";
    }

    /* renamed from: a */
    public String m118956a() {
        return this.f111672l;
    }

    /* renamed from: b */
    public void m118964b(String str, String str2, int i11) {
        if (m118962a(C29574b.a.INFO)) {
            Logger.debug(f111662c, "info log is:" + str + ", tag is:" + str2);
            Logan.m118694i(m118950a(str, f111666g), m118950a(str2, f111665f), i11);
            m118963b();
        }
    }

    /* renamed from: c */
    public void m118966c(String str, String str2, int i11) {
        if (m118962a(C29574b.a.WARM)) {
            Logger.debug(f111662c, "warning log is:" + str + ", tag is:" + str2);
            Logan.m118703w(m118950a(str, f111666g), m118950a(str2, f111665f), i11);
            m118963b();
        }
    }

    /* renamed from: e */
    private String m118955e() {
        return this.f111669i.m119749f() + File.separator + f111663d;
    }

    /* renamed from: a */
    public void m118960a(String str) {
        this.f111675o = str;
        Logger.debug(f111662c, "sm2EncryptSecretKey is " + str);
    }

    public C29579g(String str, C29692c c29692c, C29574b c29574b) {
        this.f111668b = C29682ag.m119666i(str);
        Logger.debug(f111662c, "isLoganModuleExist is " + this.f111668b);
        this.f111669i = c29692c;
        if (this.f111668b) {
            this.f111671k = new C29577e();
        }
        this.f111674n = c29574b;
        this.f111672l = c29574b.m118924c();
        this.f111673m = m118954d();
        Logger.debug(f111662c, "sk is " + this.f111672l + ", iv16 is " + this.f111673m);
        m118959a(c29574b);
    }

    /* renamed from: a */
    public void m118959a(C29574b c29574b) {
        if (this.f111668b) {
            LoganConfig loganConfigBuild = new LoganConfig.Builder().setCachePath(this.f111669i.m119748e()).setPath(m118955e()).setEncryptKey16(m118954d().getBytes()).setEncryptIV16(this.f111673m.getBytes()).setMaxFile(c29574b.f111631b * 1024 * 1024).setMinSDCard(104857600L).build();
            m118957a(f111661a);
            Logan.init(loganConfigBuild);
        }
    }

    /* renamed from: b */
    public void m118963b() {
        if (this.f111668b) {
            Logger.debug(f111662c, "flush log to file");
            Logan.m118692f();
        }
    }

    /* renamed from: c */
    public Map<String, Long> m118965c() {
        if (!this.f111668b) {
            return new HashMap();
        }
        Map<String, Long> allFilesInfo = Logan.getAllFilesInfo();
        if (allFilesInfo != null) {
            return allFilesInfo;
        }
        Logger.warning(f111662c, "logTrack get all file info is empty");
        return new HashMap();
    }

    /* renamed from: d */
    public void m118967d(String str, String str2, int i11) {
        if (m118962a(C29574b.a.ERROR)) {
            Logger.debug(f111662c, "error log is:" + str + ", tag is:" + str2);
            Logan.m118690e(m118950a(str, f111666g), m118950a(str2, f111665f), i11);
            m118963b();
        }
    }

    /* renamed from: a */
    public void m118957a(int i11) {
        if (this.f111668b) {
            Logger.debug(f111662c, "setLoganStackInvokeIndex nInxIndex:" + i11);
            Logan.STACK_INVOKE_INDEX = f111664e + f111661a;
        }
    }

    /* renamed from: a */
    public void m118961a(String str, String str2, int i11) {
        if (m118962a(C29574b.a.DEBUG)) {
            Logger.debug(f111662c, "debug log is:" + str + ", tag is:" + str2);
            Logan.m118687d(m118950a(str, f111666g), m118950a(str2, f111665f), i11);
            m118963b();
        }
    }

    /* renamed from: a */
    public boolean m118962a(C29574b.a aVar) {
        if (this.f111668b) {
            return (aVar.m118926a() & this.f111674n.f111630a) != 0;
        }
        return false;
    }

    /* renamed from: a */
    public void m118958a(long j11, long j12, String str) {
        String[] strArrM118930a = new C29575c(j11, j12, m118965c(), m118955e()).m118930a();
        if (strArrM118930a.length == 0) {
            Logger.debug(f111662c, "log date file is empty");
        } else {
            m118953a(strArrM118930a, str);
        }
    }

    /* renamed from: a */
    private void m118953a(String[] strArr, String str) {
        if (this.f111668b) {
            String str2 = this.f111672l;
            if (C29705p.m119822v().f112239C) {
                str2 = this.f111675o;
            }
            C29578f c29578f = new C29578f(Harvest.getInstance().getHarvestConnection().getLogTrackDataProcess(), C29682ag.m119665i(), NBSAgent.getDeviceInformation().initUserHeaderValue(), C29705p.m119822v().m119823A(), str, str2, strArr);
            this.f111670j = c29578f;
            if (c29578f instanceof C29578f) {
                for (int i11 = 0; i11 < strArr.length; i11++) {
                    Logger.debug(f111662c, "current date file is :" + strArr[i11]);
                    Logan.m118698s(new String[]{strArr[i11]}, (SendLogRunnable) this.f111670j);
                }
                return;
            }
            Logger.error(f111662c, "error sendLogRunnable is not instanceof SendLogRunnable");
        }
    }

    /* renamed from: a */
    private void m118951a(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        if (this.f111668b) {
            Object obj = this.f111671k;
            if (obj instanceof SendLogCallback) {
                Logan.m118696s(str, str2, str3, str4, str5, str6, str7, (SendLogCallback) obj);
            } else {
                Logger.error(f111662c, "error sendLogCallback is not instanceof SendLogCallback");
            }
        }
    }

    /* renamed from: a */
    private void m118952a(String str, String str2, Map<String, String> map) {
        if (this.f111668b) {
            Object obj = this.f111671k;
            if (obj instanceof SendLogCallback) {
                Logan.m118697s(str, str2, map, (SendLogCallback) obj);
            } else {
                Logger.error(f111662c, "error sendLogCallback is not instanceof SendLogCallback");
            }
        }
    }

    /* renamed from: a */
    private String m118950a(String str, int i11) {
        if (str == null) {
            return "";
        }
        return str.length() > i11 ? str.substring(0, i11) : str;
    }
}
