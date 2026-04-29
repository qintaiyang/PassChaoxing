package com.hihonor.push.sdk;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.text.TextUtils;
import android.util.Log;
import com.hihonor.push.sdk.common.data.DownMsgType;
import com.ksyun.media.streamer.logstats.StatsConstant;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class HonorMessageService extends Service {

    /* renamed from: c */
    public static final /* synthetic */ int f102222c = 0;

    /* renamed from: a */
    public final HandlerC27136a f102223a;

    /* renamed from: b */
    public final Messenger f102224b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.hihonor.push.sdk.HonorMessageService$a */
    public static class HandlerC27136a extends Handler {

        /* renamed from: a */
        public final WeakReference<HonorMessageService> f102225a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC27136a(Looper looper, HonorMessageService honorMessageService) {
            super(looper);
            this.f102225a = new WeakReference<>(honorMessageService);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            HonorMessageService honorMessageService = this.f102225a.get();
            if (honorMessageService == null) {
                Log.w("HonorMessageService", "service is null for release");
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            Log.i("HonorMessageService", "handle message for broadcast.");
            Bundle data = message.getData();
            if (data != null) {
                Intent intent = new Intent();
                intent.putExtras(data);
                int i11 = HonorMessageService.f102222c;
                honorMessageService.m109256a(intent);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public final void m109256a(Intent intent) {
        try {
            if (TextUtils.equals(intent.getStringExtra(StatsConstant.EVENT_TYPE), DownMsgType.RECEIVE_TOKEN)) {
                String stringExtra = intent.getStringExtra("push_token");
                Context contextM109299a = C27169l.f102282e.m109299a();
                C27148d c27148d = C27148d.f102243b;
                if (!TextUtils.equals(stringExtra, c27148d.m109287b(contextM109299a))) {
                    c27148d.m109286a(contextM109299a, stringExtra);
                }
                Log.i("HonorMessageService", "onNewToken");
                onNewToken(stringExtra);
            } else {
                Log.i("HonorMessageService", "parse remote data start.");
                C27140a1 c27140a1M109266a = C27141b.m109266a(new CallableC27180q0(intent));
                C27138a c27138a = new C27138a(this);
                c27140a1M109266a.getClass();
                c27140a1M109266a.m109259a(new C27186t0(C27176o0.f102295c.f102296a, c27138a));
            }
            Log.i("HonorMessageService", "dispatch message end.");
        } catch (Exception e11) {
            e11.getMessage();
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.f102224b.getBinder();
    }

    public HonorMessageService() {
        HandlerC27136a handlerC27136a = new HandlerC27136a(Looper.getMainLooper(), this);
        this.f102223a = handlerC27136a;
        this.f102224b = new Messenger(handlerC27136a);
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i11, int i12) {
        super.onStartCommand(intent, i11, i12);
        Log.i("HonorMessageService", "handle message for service.");
        m109256a(intent);
        return 2;
    }

    public void onMessageReceived(HonorPushDataMsg honorPushDataMsg) {
    }

    public void onNewToken(String str) {
    }
}
