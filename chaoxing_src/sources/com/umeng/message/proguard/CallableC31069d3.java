package com.umeng.message.proguard;

import android.app.Activity;
import android.os.SystemClock;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.d3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class CallableC31069d3 implements Callable {

    /* renamed from: a */
    public final /* synthetic */ C31118h8 f119850a;

    /* renamed from: b */
    public final /* synthetic */ Class f119851b;

    /* renamed from: c */
    public final /* synthetic */ C31070d4 f119852c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public CallableC31069d3(C31070d4 c31070d4, C31118h8 c31118h8, Class cls) {
        this.f119852c = c31070d4;
        this.f119850a = c31118h8;
        this.f119851b = cls;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws NumberFormatException {
        Activity activityM126695a;
        C31093f5 c31093f5;
        AbstractC31101g2 abstractC31101g2M126731a;
        C31093f5 c31093f52;
        AbstractC31101g2 abstractC31101g2M126731a2;
        C31093f5 c31093f53;
        AbstractC31101g2 abstractC31101g2M126731a3;
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f119852c.f119854a = null;
        if (!this.f119850a.m126748a(this.f119851b)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j11 = 300;
            try {
                j11 = Long.parseLong(C31240s9.m126818a(this.f119850a.f119942a.m126820a("interval"), String.valueOf(300L)));
            } catch (Exception unused) {
            }
            long jMax = Math.max(j11 * 1000, 60000L);
            long j12 = 0;
            try {
                j12 = Long.parseLong(C31240s9.m126818a(this.f119850a.f119942a.m126820a(HiAnalyticsConstant.Direction.REQUEST), String.valueOf(0L)));
            } catch (Exception unused2) {
            }
            if (Math.abs(jCurrentTimeMillis - j12) >= jMax && (activityM126695a = C31063c8.f119840g.m126695a()) != null && !AbstractC31231s0.m126815a(activityM126695a) && this.f119851b.getName().equals(activityM126695a.getClass().getName())) {
                C31240s9.m126819b(this.f119850a.f119942a.m126820a(HiAnalyticsConstant.Direction.REQUEST), String.valueOf(jCurrentTimeMillis));
                C31068d2 c31068d2 = new C31068d2();
                C31239s8 c31239s8 = AbstractC31238s7.f120234a;
                C31092f4 c31092f4 = c31239s8.f120236b;
                if (c31092f4 != null && (abstractC31101g2M126731a3 = AbstractC31102g3.m126731a((c31093f53 = new C31093f5(EnumC31232s1.f120226a, c31092f4)), c31068d2)) != null) {
                    c31093f53.f119900c = true;
                    abstractC31101g2M126731a3.f119917d = SystemClock.elapsedRealtime();
                    new RunnableC31097f9(abstractC31101g2M126731a3).run();
                }
                C31092f4 c31092f42 = c31239s8.f120235a;
                if (c31092f42 != null && (abstractC31101g2M126731a2 = AbstractC31102g3.m126731a((c31093f52 = new C31093f5(EnumC31232s1.f120227b, c31092f42)), c31068d2)) != null) {
                    c31093f52.f119900c = true;
                    abstractC31101g2M126731a2.f119917d = SystemClock.elapsedRealtime();
                    new RunnableC31097f9(abstractC31101g2M126731a2).run();
                }
                C31092f4 c31092f43 = c31239s8.f120237c;
                if (c31092f43 != null && (abstractC31101g2M126731a = AbstractC31102g3.m126731a((c31093f5 = new C31093f5(EnumC31232s1.f120228c, c31092f43)), c31068d2)) != null) {
                    c31093f5.f119900c = true;
                    abstractC31101g2M126731a.f119917d = SystemClock.elapsedRealtime();
                    new RunnableC31097f9(abstractC31101g2M126731a).run();
                }
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
        return null;
    }
}
