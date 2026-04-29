package com.umeng.message.proguard;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.message.common.UPLog;
import me.leolin.shortcutbadger.impl.OPPOHomeBader;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.k2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31145k2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f120023a;

    /* renamed from: b */
    public final /* synthetic */ Context f120024b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31145k2(int i11, Context context) {
        this.f120023a = i11;
        this.f120024b = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        Boolean bool = AbstractC31150k7.f120031a;
        if (bool != null && !bool.booleanValue()) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putInt(OPPOHomeBader.f139277g, this.f120023a);
            this.f120024b.getContentResolver().call(Uri.parse(OPPOHomeBader.f139272b), "setAppBadgeCount", (String) null, bundle);
            UPLog.m126627i("Badge", "oppo setBadgeNum:", Integer.valueOf(this.f120023a));
            AbstractC31150k7.f120031a = Boolean.TRUE;
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable unused) {
            AbstractC31150k7.f120031a = Boolean.FALSE;
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
