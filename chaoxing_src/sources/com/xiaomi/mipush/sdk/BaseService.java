package com.xiaomi.mipush.sdk;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C32097j;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class BaseService extends Service {

    /* renamed from: a */
    private HandlerC31827a f121760a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.xiaomi.mipush.sdk.BaseService$a */
    public static class HandlerC31827a extends Handler {

        /* renamed from: a */
        private WeakReference<BaseService> f121761a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC31827a(WeakReference<BaseService> weakReference) {
            this.f121761a = weakReference;
        }

        /* renamed from: a */
        public void m128300a() {
            if (hasMessages(1001)) {
                removeMessages(1001);
            }
            sendEmptyMessageDelayed(1001, 1000L);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            WeakReference<BaseService> weakReference;
            BaseService baseService;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (message.what == 1001 && (weakReference = this.f121761a) != null && (baseService = weakReference.get()) != null) {
                AbstractC31818b.m128239c("TimeoutHandler " + baseService.toString() + " kill self");
                if (!baseService.mo128299a()) {
                    baseService.stopSelf();
                } else {
                    AbstractC31818b.m128239c("TimeoutHandler has job");
                    sendEmptyMessageDelayed(1001, 1000L);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public abstract boolean mo128299a();

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i11) {
        super.onStart(intent, i11);
        if (this.f121760a == null) {
            this.f121760a = new HandlerC31827a(new WeakReference(this));
        }
        this.f121760a.m128300a();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i11, int i12) {
        int iOnStartCommand = super.onStartCommand(intent, i11, i12);
        if (C32097j.m130562a((Context) this)) {
            return iOnStartCommand;
        }
        return 2;
    }
}
