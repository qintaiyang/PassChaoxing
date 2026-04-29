package com.networkbench.agent.impl.data.type;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import com.networkbench.agent.impl.NBSLogger;
import com.networkbench.agent.impl.PrivacyDataType;
import com.networkbench.agent.impl.data.type.C29297f;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.harvest.p408b.C29429a;
import com.networkbench.agent.impl.harvest.p408b.C29430b;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p400f.C29330b;
import com.networkbench.agent.impl.util.C29677ab;
import com.networkbench.agent.impl.util.C29692c;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.Logger;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.type.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29295d {

    /* renamed from: b */
    private static final String f110656b = "NBSAgent.AppLaunchConfig";

    /* renamed from: c */
    private static volatile C29295d f110657c;

    /* renamed from: a */
    protected String f110658a;

    /* renamed from: f */
    private C29692c f110661f;

    /* renamed from: e */
    private boolean f110660e = false;

    /* renamed from: d */
    private boolean f110659d = true;

    /* renamed from: a */
    private boolean m117905a(int i11) {
        return i11 == -1;
    }

    /* renamed from: b */
    private void m117907b(C29677ab c29677ab) {
        if (!c29677ab.m119497e()) {
            c29677ab.m119492d(2);
            return;
        }
        int iM119505h = c29677ab.m119505h();
        C29245h.m117490q("saveSdkEnabled   enabledInt : " + iM119505h);
        if (iM119505h != 0) {
            c29677ab.m119492d(2);
        }
    }

    /* renamed from: c */
    private void m117908c(C29677ab c29677ab) {
        int iM119505h = c29677ab.m119505h();
        if (iM119505h == 1) {
            C29705p.m119822v().m119915d(true);
            C29705p.m119822v().m119907c(c29677ab.m119465M());
            C29245h.m117490q("冷启动 ,enabledInt = 1  , setModuleSwitch :  " + c29677ab.m119465M());
            c29677ab.m119471a(0);
            C29705p.m119822v().m119918e(c29677ab.m119508i());
            return;
        }
        C29705p.m119822v().m119907c(0);
        C29705p.m119822v().m119918e(0);
        C29245h.m117490q("冷启动 ,enabledInt : " + iM119505h + ", setModuleSwitch :  ");
        C29430b.m118455a().m118457a(false);
        if (iM119505h == 2) {
            C29430b.m118455a().m118457a(true);
        }
    }

    /* renamed from: a */
    private boolean m117906a(int i11, int i12) {
        return i11 != i12;
    }

    @VisibleForTesting
    public C29295d(C29692c c29692c) {
        this.f110661f = c29692c;
    }

    /* renamed from: a */
    public static C29295d m117904a(Context context) {
        C29295d c29295d;
        C29295d c29295d2 = f110657c;
        if (f110657c != null) {
            return c29295d2;
        }
        synchronized (C29295d.class) {
            try {
                c29295d = f110657c;
                if (c29295d == null) {
                    c29295d = new C29295d(new C29692c(context));
                    f110657c = c29295d;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c29295d;
    }

    /* renamed from: b */
    public boolean m117911b() {
        return this.f110660e;
    }

    /* renamed from: a */
    public boolean m117910a() {
        return this.f110659d;
    }

    /* renamed from: a */
    public void m117909a(C29677ab c29677ab) {
        try {
            C29705p.m119822v().m119902b(TimeUnit.SECONDS.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS));
            C29705p.m119822v().m119909c(c29677ab.m119491d());
            C29705p.m119822v().m119923f(c29677ab.m119486c());
            C29705p.m119822v().f112310j = C29330b.m118055a(PrivacyDataType.PrivacyDataAppVersion);
            if (!C29429a.m118448a().m118452a(C29429a.f111163d)) {
                C29430b.m118455a().m118465e(0);
            }
            if (m117905a(c29677ab.m119499f())) {
                Logger.debug(f110656b, "isRealFirstRuning true");
                this.f110659d = true;
                this.f110660e = true;
                if (this.f110661f.m119746c() && !c29677ab.m119497e()) {
                    C29705p.m119822v().m119907c(131071);
                    Logger.debug(f110656b, "first launch, debug model,set opt value 511");
                }
                C29430b.m118455a().m118465e(2);
                C29430b.m118455a().m118466f();
                if (this.f110661f.m119747d()) {
                    m117907b(c29677ab);
                }
                C29297f.f110663a.m117914a(C29297f.a.FIRST_RUN);
            } else {
                Logger.debug(f110656b, "isRealFirstRuning false");
                if (this.f110661f.m119747d()) {
                    m117908c(c29677ab);
                    m117907b(c29677ab);
                } else {
                    if (!TextUtils.isEmpty(ConfigurationName.processName)) {
                        m117908c(c29677ab);
                    }
                    this.f110658a = c29677ab.m119523o();
                }
                this.f110659d = C29705p.m119822v().m119883ah();
                C29430b.m118455a().m118464e();
            }
            C29705p.m119822v().m119955n(c29677ab.m119523o());
            if (m117905a(c29677ab.m119499f())) {
                C29297f.f110663a.m117914a(C29297f.a.FIRST_RUN);
            } else {
                C29297f.f110663a.m117914a(C29297f.a.COLD_RUN);
            }
            if (C29705p.m119822v().m119884ai()) {
                Logger.debug(f110656b, "begin initLogTrack");
                NBSLogger.initLogTrack(C29705p.m119822v().m119833K(), c29677ab.m119481b());
            } else {
                Logger.debug(f110656b, "isLogModuleEnabled false, skip init log track");
            }
        } catch (Throwable th2) {
            Logger.error(f110656b, "sdkConfig error:", th2);
        }
    }

    /* renamed from: c */
    public C29692c m117912c() {
        return this.f110661f;
    }
}
