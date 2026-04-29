package com.taobao.accs;

import android.app.Notification;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.ChannelService;
import com.taobao.accs.utl.ALog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.taobao.accs.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class RunnableC30173a implements Runnable {

    /* renamed from: a */
    final /* synthetic */ ChannelService.KernelService f114791a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30173a(ChannelService.KernelService kernelService) {
        this.f114791a = kernelService;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            ChannelService channelService = ChannelService.getInstance();
            int i11 = this.f114791a.f114790b.getPackageManager().getPackageInfo(this.f114791a.getPackageName(), 0).applicationInfo.icon;
            if (i11 != 0) {
                Notification.Builder builder = new Notification.Builder(this.f114791a.f114790b);
                builder.setSmallIcon(i11);
                builder.setContentText("正在运行…");
                channelService.startForeground(9371, builder.build());
                Notification.Builder builder2 = new Notification.Builder(this.f114791a.f114790b);
                builder2.setSmallIcon(i11);
                builder2.setContentText("正在运行…");
                ChannelService.KernelService.f114789a.startForeground(9371, builder2.build());
                ChannelService.KernelService.f114789a.stopForeground(true);
            }
            ChannelService.KernelService.f114789a.stopSelf();
        } catch (Throwable th2) {
            ALog.m122466e("ChannelService", " onStartCommand run", th2, new Object[0]);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
