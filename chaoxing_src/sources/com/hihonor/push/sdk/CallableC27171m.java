package com.hihonor.push.sdk;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.hihonor.push.framework.aidl.entity.PushTokenResult;
import com.hihonor.push.sdk.common.data.ApiException;
import com.hihonor.push.sdk.common.data.DownMsgType;
import com.hihonor.push.sdk.common.data.UpMsgType;
import com.ksyun.media.streamer.logstats.StatsConstant;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.hihonor.push.sdk.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CallableC27171m implements Callable<String> {

    /* renamed from: a */
    public final /* synthetic */ boolean f102290a;

    /* renamed from: b */
    public final /* synthetic */ C27183s f102291b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public CallableC27171m(C27183s c27183s, boolean z11) {
        this.f102291b = c27183s;
        this.f102290a = z11;
    }

    @Override // java.util.concurrent.Callable
    public String call() throws Exception {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f102291b.f102308b.getClass();
        try {
            C27153e1 c27153e1 = new C27153e1(UpMsgType.REQUEST_PUSH_TOKEN, null);
            c27153e1.f102263e = C27141b.m109265a();
            String pushToken = ((PushTokenResult) C27141b.m109269a(C27197z.f102340c.m109309a(c27153e1))).getPushToken();
            if (this.f102290a) {
                C27183s c27183s = this.f102291b;
                c27183s.getClass();
                if (!TextUtils.isEmpty(pushToken)) {
                    Bundle bundle = new Bundle();
                    bundle.putString(StatsConstant.EVENT_TYPE, DownMsgType.RECEIVE_TOKEN);
                    bundle.putString("push_token", pushToken);
                    ServiceConnectionC27158g0 serviceConnectionC27158g0 = new ServiceConnectionC27158g0();
                    Context context = c27183s.f102307a;
                    Log.i("MessengerSrvConnection", "start bind service.");
                    try {
                        Intent intent = new Intent();
                        intent.setPackage(context.getPackageName());
                        intent.setAction("com.hihonor.push.action.MESSAGING_EVENT");
                        Context applicationContext = context.getApplicationContext();
                        serviceConnectionC27158g0.f102268c = applicationContext;
                        serviceConnectionC27158g0.f102267b = bundle;
                        if (applicationContext.bindService(intent, serviceConnectionC27158g0, 1)) {
                            Log.i("MessengerSrvConnection", "bind service succeeded.");
                        }
                    } catch (Exception e11) {
                        e11.getMessage();
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return pushToken;
        } catch (Exception e12) {
            ApiException apiExceptionM109268a = C27141b.m109268a(e12);
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw apiExceptionM109268a;
        }
    }
}
