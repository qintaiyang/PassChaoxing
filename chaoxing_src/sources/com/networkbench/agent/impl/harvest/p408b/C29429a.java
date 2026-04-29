package com.networkbench.agent.impl.harvest.p408b;

import androidx.annotation.VisibleForTesting;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29712w;
import com.networkbench.agent.impl.util.InterfaceC29699j;
import com.networkbench.agent.impl.util.Logger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.harvest.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29429a {

    /* renamed from: a */
    public static String f111160a = "customError";

    /* renamed from: b */
    public static String f111161b = "crash";

    /* renamed from: c */
    public static String f111162c = "customAction";

    /* renamed from: d */
    public static String f111163d = "isIntDcSucceed";

    /* renamed from: e */
    @VisibleForTesting
    protected static C29429a f111164e = null;

    /* renamed from: g */
    private static final String f111165g = "NBSAgent.NBSInitState";

    /* renamed from: f */
    @VisibleForTesting
    protected InterfaceC29699j f111166f;

    /* renamed from: h */
    private boolean f111167h = true;

    /* renamed from: a */
    public static C29429a m118448a() {
        return f111164e;
    }

    /* renamed from: b */
    public static String m118449b() {
        return "NBS_Init_State_" + ConfigurationName.processName;
    }

    /* renamed from: c */
    public synchronized void m118454c() {
        this.f111166f.mo119778a(true);
        m118450b(f111163d, 0, true);
        m118451a(ConfigurationName.oldFeatures, Harvest.getInstance().getConfiguration().getFeature(), true);
        this.f111167h = false;
    }

    static {
        try {
            f111164e = new C29429a(new C29712w(C29705p.m119822v().m119833K(), m118449b()));
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    private void m118450b(String str, int i11, boolean z11) {
        if (z11) {
            this.f111166f.mo119777a(str, Integer.valueOf(i11));
        } else {
            this.f111166f.mo119780b(str, Integer.valueOf(i11));
        }
    }

    /* renamed from: a */
    public boolean m118452a(String str) {
        return this.f111166f.mo119779a(str);
    }

    @VisibleForTesting
    public C29429a(InterfaceC29699j interfaceC29699j) {
        this.f111166f = interfaceC29699j;
    }

    /* renamed from: a */
    public void m118451a(String str, int i11, boolean z11) {
        try {
            if (!this.f111167h) {
                Logger.debug(f111165g, "SDK已经init成功了, 不再修改崩溃文件");
            } else {
                m118450b(str, i11, z11);
            }
        } catch (Throwable th2) {
            Logger.error(f111165g, "error putValueInSp", th2);
        }
    }

    /* renamed from: b */
    public synchronized int m118453b(String str) {
        return ((Integer) this.f111166f.mo119781c(str, 1)).intValue();
    }
}
