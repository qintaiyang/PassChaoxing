package com.umeng.message.proguard;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.message.common.UPLog;
import com.vivo.push.PushClientConstants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.k3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31146k3 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Context f120025a;

    /* renamed from: b */
    public final /* synthetic */ int f120026b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31146k3(int i11, Context context) {
        this.f120025a = context;
        this.f120026b = i11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ComponentName component;
        NBSRunnableInstrumentation.preRunMethod(this);
        Boolean bool = AbstractC31150k7.f120031a;
        if (bool != null && !bool.booleanValue()) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        try {
            Context context = this.f120025a;
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
            if (launchIntentForPackage != null) {
                component = launchIntentForPackage.getComponent();
            } else {
                component = null;
            }
            if (component == null) {
                AbstractC31150k7.f120031a = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            Intent intent = new Intent();
            intent.setAction("launcher.action.CHANGE_APPLICATION_NOTIFICATION_NUM");
            intent.putExtra("packageName", component.getPackageName());
            intent.putExtra(PushClientConstants.TAG_CLASS_NAME, component.getClassName());
            intent.putExtra("notificationNum", this.f120026b);
            if (Build.VERSION.SDK_INT >= 26) {
                intent.addFlags(16777216);
            }
            this.f120025a.sendBroadcast(intent);
            UPLog.m126627i("Badge", "vivo setBadgeNum:", Integer.valueOf(this.f120026b));
            AbstractC31150k7.f120031a = Boolean.TRUE;
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable unused) {
            AbstractC31150k7.f120031a = Boolean.FALSE;
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
