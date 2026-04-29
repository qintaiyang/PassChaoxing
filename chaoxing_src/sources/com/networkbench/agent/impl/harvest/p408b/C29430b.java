package com.networkbench.agent.impl.harvest.p408b;

import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.Logger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.harvest.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29430b {

    /* renamed from: a */
    private static final String f111168a = "NBSAgent.NBSInitSwichControl";

    /* renamed from: b */
    private static int f111169b = -1;

    /* renamed from: c */
    private static int f111170c = 1;

    /* renamed from: d */
    private static C29430b f111171d;

    /* renamed from: e */
    private boolean f111172e = true;

    /* renamed from: f */
    private boolean f111173f = true;

    /* renamed from: g */
    private boolean f111174g = true;

    /* renamed from: h */
    private boolean f111175h = true;

    /* renamed from: i */
    private C29429a f111176i;

    /* renamed from: a */
    public static C29430b m118455a() {
        if (f111171d == null) {
            synchronized (C29430b.class) {
                f111171d = new C29430b(C29429a.m118448a());
            }
        }
        return f111171d;
    }

    /* renamed from: b */
    public boolean m118459b() {
        return this.f111172e && this.f111173f;
    }

    /* renamed from: c */
    public boolean m118461c() {
        Logger.debug(f111168a, "customAction : " + this.f111174g + ", sdkInitEnabled : " + this.f111173f);
        return this.f111174g && this.f111173f;
    }

    /* renamed from: d */
    public boolean m118463d() {
        return this.f111175h && this.f111173f;
    }

    /* renamed from: e */
    public void m118464e() {
        m118466f();
        if (f111170c != 0) {
            C29705p.m119822v().m119851a(this.f111176i.m118453b(ConfigurationName.oldFeatures));
        } else {
            m118465e(1);
        }
    }

    /* renamed from: b */
    public void m118458b(int i11) {
        if (i11 == 1) {
            this.f111174g = true;
        } else {
            this.f111174g = false;
        }
    }

    /* renamed from: d */
    public void m118462d(int i11) {
        C29245h.m117490q("首次启动设置opt , setModuleSwitch :" + i11);
        f111169b = i11;
    }

    /* renamed from: f */
    public void m118466f() {
        m118460c(this.f111176i.m118453b(C29429a.f111161b));
        m118458b(this.f111176i.m118453b(C29429a.f111162c));
        m118456a(this.f111176i.m118453b(C29429a.f111160a));
        f111170c = this.f111176i.m118453b(C29429a.f111163d);
    }

    /* renamed from: g */
    public boolean m118467g() {
        C29245h.m117490q("            ");
        C29245h.m117490q("checkSwitchOfError ----------");
        int i11 = f111170c;
        if (i11 == 0) {
            C29245h.m117490q("自定义错误 判断,上次init成功..根据下发开关, 采集数据 ....");
            return C29705p.m119822v().m119876aa();
        }
        if (i11 == 2) {
            return f111169b == -1 ? m118463d() : m118463d() && (f111169b & 128) != 0;
        }
        int iM119906c = C29705p.m119822v().m119906c();
        C29245h.m117490q("自定义错误判断,上次没有init成功...开关受历史开关 和 崩溃文件开关控制....");
        return (iM119906c & 128) != 0 && m118463d();
    }

    /* renamed from: h */
    public boolean m118468h() {
        C29245h.m117490q("checkSwitchOfCrash ----------");
        int i11 = f111170c;
        if (i11 == 0) {
            C29245h.m117490q("崩溃采集 判断,上次init成功..根据下发开关, 采集数据 ....");
            return C29705p.m119822v().m119879ad();
        }
        if (i11 == 2) {
            return f111169b == -1 ? m118459b() : m118459b() && (f111169b & 4) != 0;
        }
        int iM119906c = C29705p.m119822v().m119906c();
        C29245h.m117490q("自定义事件判断,上次没有init成功...开关受历史开关 和 崩溃文件开关控制....");
        return (iM119906c & 4) != 0 && m118459b();
    }

    /* renamed from: i */
    public boolean m118469i() {
        C29245h.m117490q("            ");
        C29245h.m117490q("checkSwitchOfAction ----------");
        int i11 = f111170c;
        if (i11 == 0) {
            C29245h.m117490q("自定义事件判断,上次init成功..根据下发开关, 采集数据 ....");
            C29245h.m117490q("checkSwitchOfAction : " + C29705p.m119822v().m119876aa());
            return C29705p.m119822v().m119876aa();
        }
        if (i11 == 2) {
            C29245h.m117490q("按照首次启动方式开启开关...");
            if (f111169b != -1) {
                return m118461c() && (f111169b & 128) != 0;
            }
            C29245h.m117490q("setStartOption 没有被调用过...只判断tag值...");
            return m118461c();
        }
        int iM119906c = C29705p.m119822v().m119906c();
        C29245h.m117490q("oldFeature : " + iM119906c);
        C29245h.m117490q("自定义事件判断,上次没有init成功...开关受历史开关 和 崩溃文件开关控制....");
        return (iM119906c & 128) != 0 && m118461c();
    }

    public C29430b(C29429a c29429a) {
        this.f111176i = c29429a;
    }

    /* renamed from: c */
    public void m118460c(int i11) {
        if (i11 == 1) {
            this.f111172e = true;
        } else {
            this.f111172e = false;
        }
    }

    /* renamed from: e */
    public void m118465e(int i11) {
        this.f111176i.m118451a(C29429a.f111163d, i11, true);
    }

    /* renamed from: a */
    public void m118457a(boolean z11) {
        this.f111173f = z11;
    }

    /* renamed from: a */
    public void m118456a(int i11) {
        if (i11 == 1) {
            this.f111175h = true;
        } else {
            this.f111175h = false;
        }
    }
}
