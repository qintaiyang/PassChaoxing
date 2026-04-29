package com.umeng.message.proguard;

import android.app.Application;
import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.message.MessageSharedPrefs;
import com.umeng.message.common.UPLog;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.ab */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31003ab implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C31008ag f119715a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31003ab(C31008ag c31008ag) {
        this.f119715a = c31008ag;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            Application applicationM126914a = AbstractC31313z5.m126914a();
            MessageSharedPrefs messageSharedPrefs = MessageSharedPrefs.getInstance(applicationM126914a);
            if (messageSharedPrefs.f119613b.m126873a(-1, "launch_send_policy") == 1) {
                UPLog.m126627i("Track", "launch policy 1, skipped.");
                return;
            }
            String strM126871a = C31286x0.m126871a(messageSharedPrefs.f119613b.m126875a("last_app_ver"), "");
            String appVersionName = UMUtils.getAppVersionName(applicationM126914a);
            boolean zEquals = TextUtils.equals(strM126871a, appVersionName);
            String strM126871a2 = C31286x0.m126871a(messageSharedPrefs.f119613b.m126875a("last_ntf_switch"), "");
            String strM126855e = AbstractC31268v4.m126855e(applicationM126914a);
            boolean zEquals2 = TextUtils.equals(strM126871a2, strM126855e);
            if (zEquals && zEquals2 && messageSharedPrefs.m126620d()) {
                return;
            }
            this.f119715a.f119734a.m126654a();
            if (!zEquals) {
                C31286x0.m126872b(messageSharedPrefs.f119613b.m126875a("last_app_ver"), String.valueOf(appVersionName));
            }
            if (!zEquals2) {
                C31286x0.m126872b(messageSharedPrefs.f119613b.m126875a("last_ntf_switch"), String.valueOf(strM126855e));
            }
            if (AbstractC31273v9.m126869c(AbstractC31313z5.m126914a())) {
                AbstractC31173m8.m126780a(this, 1L, TimeUnit.DAYS);
            }
        } catch (Throwable th2) {
            try {
                UPLog.m126625e("Track", th2);
            } finally {
                C31008ag.f119732d = false;
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }
}
