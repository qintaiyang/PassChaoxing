package com.vivo.push.p486f;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.vivo.push.util.C31802u;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.vivo.push.f.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class RunnableC31687f implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f121433a;

    /* renamed from: b */
    final /* synthetic */ Map f121434b;

    /* renamed from: c */
    final /* synthetic */ C31686e f121435c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31687f(C31686e c31686e, Context context, Map map) {
        this.f121435c = c31686e;
        this.f121433a = context;
        this.f121434b = map;
    }

    @Override // java.lang.Runnable
    public final void run() throws SecurityException {
        NBSRunnableInstrumentation.preRunMethod(this);
        String packageName = this.f121433a.getPackageName();
        try {
            List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) this.f121433a.getSystemService("activity")).getRunningTasks(100);
            if (runningTasks != null) {
                Iterator<ActivityManager.RunningTaskInfo> it = runningTasks.iterator();
                while (it.hasNext()) {
                    ComponentName componentName = it.next().topActivity;
                    if (componentName.getPackageName().equals(packageName)) {
                        C31802u.m128151d("NotifyOpenClientTask", "topClassName=" + componentName.getClassName());
                        Intent intent = new Intent();
                        intent.setComponent(componentName);
                        intent.setFlags(335544320);
                        C31686e.m127808b(intent, this.f121434b);
                        this.f121433a.startActivity(intent);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                }
            }
        } catch (Exception e11) {
            C31802u.m128135a("NotifyOpenClientTask", "start recentIntent is error", e11);
        }
        Intent launchIntentForPackage = this.f121433a.getPackageManager().getLaunchIntentForPackage(this.f121433a.getPackageName());
        if (launchIntentForPackage == null) {
            C31802u.m128134a("NotifyOpenClientTask", "LaunchIntent is null");
            NBSRunnableInstrumentation.sufRunMethod(this);
        } else {
            launchIntentForPackage.setFlags(268435456);
            C31686e.m127808b(launchIntentForPackage, this.f121434b);
            this.f121433a.startActivity(launchIntentForPackage);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
