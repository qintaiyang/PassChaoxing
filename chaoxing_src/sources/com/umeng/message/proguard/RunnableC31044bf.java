package com.umeng.message.proguard;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.message.UTrack;
import com.umeng.message.api.UPushMessageHandler;
import com.umeng.message.common.UPLog;
import com.umeng.message.entity.UMessage;
import java.util.Locale;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.bf */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31044bf implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Intent f119807a;

    /* renamed from: b */
    public final /* synthetic */ Context f119808b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31044bf(Context context, Intent intent) {
        this.f119807a = intent;
        this.f119808b = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String stringExtra;
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            Intent intent = this.f119807a;
            if (intent != null && (stringExtra = intent.getStringExtra("MSG")) != null) {
                int intExtra = this.f119807a.getIntExtra("ACTION", -1);
                UPLog.m126627i("NotificationProxy", String.format(Locale.getDefault(), "onReceive[msg=%s, action=%d]", stringExtra, Integer.valueOf(intExtra)));
                UMessage uMessage = new UMessage(new JSONObject(stringExtra));
                if (intExtra == 11) {
                    UPLog.m126627i("NotificationProxy", "notification ignored!");
                    if (!TextUtils.isEmpty(uMessage.getMsgId())) {
                        UTrack.getInstance().trackMsgDismissed(uMessage);
                    }
                    uMessage.dismiss = true;
                    UPushMessageHandler notificationClickHandler = AbstractC31283w8.f120324a.getNotificationClickHandler();
                    if (notificationClickHandler != null) {
                        notificationClickHandler.handleMessage(this.f119808b, uMessage);
                    }
                }
                C31299y2 c31299y2M126898a = C31299y2.m126898a();
                C31259u6 c31259u6M126899a = c31299y2M126898a.m126899a(uMessage.getMsgId());
                if (c31259u6M126899a != null) {
                    c31299y2M126898a.m126902b(c31259u6M126899a);
                    AbstractC31308z0.m126908a(c31259u6M126899a);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable th2) {
            UPLog.m126625e("NotificationProxy", th2);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
