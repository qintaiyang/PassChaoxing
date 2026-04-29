package com.vivo.push.sdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.HandlerThread;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.vivo.push.C31715m;
import com.vivo.push.PushClient;
import com.vivo.push.cache.ClientConfigManagerImpl;
import com.vivo.push.restructure.C31723a;
import com.vivo.push.util.C31802u;
import com.vivo.push.util.C31805x;
import com.vivo.push.util.ContextDelegate;
import com.vivo.push.util.VivoPushException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PushServiceReceiver extends BroadcastReceiver {

    /* renamed from: a */
    private static HandlerThread f121599a;

    /* renamed from: b */
    private static Handler f121600b;

    /* renamed from: c */
    private static RunnableC31763a f121601c = new RunnableC31763a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.vivo.push.sdk.PushServiceReceiver$a */
    public static class RunnableC31763a implements Runnable {

        /* renamed from: a */
        private Context f121602a;

        /* renamed from: b */
        private String f121603b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* renamed from: a */
        public static /* synthetic */ void m128002a(RunnableC31763a runnableC31763a, Context context, String str) {
            runnableC31763a.f121602a = ContextDelegate.getContext(context);
            runnableC31763a.f121603b = str;
        }

        @Override // java.lang.Runnable
        public final void run() throws PackageManager.NameNotFoundException {
            boolean zIsConnectedOrConnecting;
            NBSRunnableInstrumentation.preRunMethod(this);
            NetworkInfo networkInfoM128157a = C31805x.m128157a(this.f121602a);
            if (networkInfoM128157a != null) {
                zIsConnectedOrConnecting = networkInfoM128157a.isConnectedOrConnecting();
            } else {
                zIsConnectedOrConnecting = false;
            }
            if (!zIsConnectedOrConnecting) {
                C31802u.m128151d("PushServiceReceiver", this.f121602a.getPackageName() + ": 无网络  by " + this.f121603b);
                C31802u.m128139a(this.f121602a, "触发静态广播:无网络(" + this.f121603b + "," + this.f121602a.getPackageName() + ")");
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            C31802u.m128151d("PushServiceReceiver", this.f121602a.getPackageName() + ": 执行开始出发动作: " + this.f121603b);
            C31802u.m128139a(this.f121602a, "触发静态广播(" + this.f121603b + "," + this.f121602a.getPackageName() + ")");
            C31715m.m127857a().m127871a(this.f121602a);
            if (!ClientConfigManagerImpl.getInstance(this.f121602a).isCancleBroadcastReceiver()) {
                try {
                    PushClient.getInstance(this.f121602a).initialize(C31723a.m127910a().m127915e().mo127971l());
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                } catch (VivoPushException e11) {
                    e11.printStackTrace();
                    C31802u.m128139a(this.f121602a, " 初始化异常 error= " + e11.getMessage());
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Context context2 = ContextDelegate.getContext(context);
        String action = intent.getAction();
        if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(action) && !"android.intent.action.ACTION_POWER_CONNECTED".equals(action) && !"android.intent.action.ACTION_POWER_DISCONNECTED".equals(action)) {
            return;
        }
        if (f121599a == null) {
            HandlerThread handlerThread = new HandlerThread("PushServiceReceiver");
            f121599a = handlerThread;
            handlerThread.start();
            f121600b = new Handler(f121599a.getLooper());
        }
        C31802u.m128151d("PushServiceReceiver", context2.getPackageName() + ": start PushSerevice for by " + action + "  ; handler : " + f121600b);
        RunnableC31763a.m128002a(f121601c, context2, action);
        f121600b.removeCallbacks(f121601c);
        f121600b.postDelayed(f121601c, C23470c.f86893b);
    }
}
