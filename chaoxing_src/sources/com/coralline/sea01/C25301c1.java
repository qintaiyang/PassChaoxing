package com.coralline.sea01;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;
import com.huawei.hms.common.PackageConstants;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.oaid2.repeackage.com.huawei.hms.ads.identifier.AdvertisingIdClient;
import java.io.IOException;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.c1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25301c1 implements InterfaceC25352s0 {

    /* renamed from: a */
    public final Context f96327a;

    /* renamed from: b */
    public final Handler f96328b = new Handler(Looper.getMainLooper());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.coralline.sea01.c1$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC25349r0 f96329a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(InterfaceC25349r0 interfaceC25349r0) {
            this.f96329a = interfaceC25349r0;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C25301c1.this.m103491b(this.f96329a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // com.coralline.sea01.InterfaceC25352s0
    /* renamed from: a */
    public void mo103489a(InterfaceC25349r0 interfaceC25349r0) {
        if (this.f96327a == null || interfaceC25349r0 == null) {
            return;
        }
        Executors.newSingleThreadExecutor().execute(new a(interfaceC25349r0));
    }

    @Override // com.coralline.sea01.InterfaceC25352s0
    /* renamed from: a */
    public boolean mo103490a() {
        Context context = this.f96327a;
        if (context == null) {
            return false;
        }
        if (AdvertisingIdClient.isAdvertisingIdAvailable(context)) {
            return true;
        }
        PackageManager packageManager = this.f96327a.getPackageManager();
        if (packageManager.getPackageInfo("com.huawei.hwid", 0) == null && packageManager.getPackageInfo("com.huawei.hwid.tv", 0) == null) {
            return packageManager.getPackageInfo(PackageConstants.SERVICES_PACKAGE_ALL_SCENE, 0) != null;
        }
        return true;
    }

    /* renamed from: b */
    public final void m103491b(InterfaceC25349r0 interfaceC25349r0) {
        try {
            AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(this.f96327a);
            if (advertisingIdInfo == null) {
                this.f96328b.post(new RunnableC25309e1(this, interfaceC25349r0, new C25355t0("Advertising identifier info is null")));
            } else if (advertisingIdInfo.isLimitAdTrackingEnabled()) {
                this.f96328b.post(new RunnableC25309e1(this, interfaceC25349r0, new C25355t0("User has disabled advertising identifier")));
            } else {
                this.f96328b.post(new RunnableC25305d1(this, interfaceC25349r0, advertisingIdInfo.getId()));
            }
        } catch (IOException e11) {
            this.f96328b.post(new RunnableC25309e1(this, interfaceC25349r0, new C25355t0(e11)));
        }
    }

    public C25301c1(Context context) {
        this.f96327a = context;
    }
}
