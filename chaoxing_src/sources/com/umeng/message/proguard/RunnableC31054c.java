package com.umeng.message.proguard;

import android.app.Activity;
import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.message.MessageSharedPrefs;
import com.umeng.message.api.UPushInAppMessageHandler;
import com.umeng.message.common.UPLog;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31054c implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C31087f f119825a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31054c(C31087f c31087f) {
        this.f119825a = c31087f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            C31252u c31252uM126750a = this.f119825a.f119890c.m126750a();
            if (c31252uM126750a != null) {
                C31265v1 c31265v1 = C31265v1.f120288h;
                if (c31265v1.f120290b) {
                    MessageSharedPrefs messageSharedPrefs = MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a());
                    if (messageSharedPrefs.m126617b() >= messageSharedPrefs.f119613b.m126873a(0, "ia_count")) {
                        UPLog.m126627i("Pop", "count not allow");
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    long j11 = 0;
                    if (Math.abs(System.currentTimeMillis() - messageSharedPrefs.f119613b.m126874a("ia_last", 0L)) >= Math.max(0L, messageSharedPrefs.f119613b.m126874a("ia_ttl", 0L))) {
                        WeakReference weakReference = c31265v1.f120289a;
                        Activity activity = weakReference != null ? (Activity) weakReference.get() : null;
                        if (activity != null && !activity.isFinishing()) {
                            C31153l c31153l = this.f119825a.f119891d;
                            String name = activity.getClass().getName();
                            String[] strArr = c31153l.f120048h;
                            if (strArr != null) {
                                for (String str : strArr) {
                                    if (TextUtils.equals(str, name)) {
                                        UPLog.m126627i("Pop", "trigger activity name not match ", activity.getClass().getName());
                                        NBSRunnableInstrumentation.sufRunMethod(this);
                                        return;
                                    }
                                }
                            }
                            UPushInAppMessageHandler uPushInAppMessageHandler = AbstractC31283w8.f120324a.f120335k;
                            if (uPushInAppMessageHandler == null || uPushInAppMessageHandler.canShowMessage(AbstractC31313z5.m126914a(), c31252uM126750a.f120253a)) {
                                AbstractC31175n.m126786a(activity, c31252uM126750a, new C31028b(this, messageSharedPrefs));
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                return;
                            }
                            this.f119825a.f119890c.m126753b(c31252uM126750a);
                            UPLog.m126627i("Pop", "show allowed: false. msgId:", c31252uM126750a.f120253a.getMsgId());
                            uPushInAppMessageHandler.onMessageIgnored(AbstractC31313z5.m126914a(), c31252uM126750a.f120253a);
                            long jCurrentTimeMillis = System.currentTimeMillis() - messageSharedPrefs.f119613b.m126874a("ia_last", 0L);
                            C31087f c31087f = this.f119825a;
                            C31153l c31153l2 = c31087f.f119891d;
                            long j12 = c31153l2.f120041a;
                            if (jCurrentTimeMillis < j12) {
                                j11 = jCurrentTimeMillis;
                            }
                            c31087f.m126717a(Math.max(c31153l2.f120044d, j12) - j11);
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                        UPLog.m126627i("Pop", "trigger activity finish");
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    UPLog.m126627i("Pop", "ttl not allow");
                    long jMax = Math.max(0L, messageSharedPrefs.f119613b.m126874a("ia_ttl", 0L)) - Math.abs(System.currentTimeMillis() - messageSharedPrefs.f119613b.m126874a("ia_last", 0L));
                    C31087f c31087f2 = this.f119825a;
                    if (!c31087f2.f119890c.f119986b) {
                        c31087f2.m126717a(jMax);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
