package com.xiaomi.mipush.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.mipush.sdk.PushMessageHandler;
import com.xiaomi.push.C31873ae;
import com.xiaomi.push.C31969dt;
import com.xiaomi.push.EnumC31980ed;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class MessageHandleService extends BaseService {

    /* renamed from: a */
    private static ConcurrentLinkedQueue<C31830a> f121767a = new ConcurrentLinkedQueue<>();

    /* renamed from: a */
    private static ExecutorService f121768a = new ThreadPoolExecutor(1, 1, 15, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.mipush.sdk.MessageHandleService$a */
    public static class C31830a {

        /* renamed from: a */
        private Intent f121772a;

        /* renamed from: a */
        private PushMessageReceiver f121773a;

        /* renamed from: a */
        public PushMessageReceiver m128314a() {
            return this.f121773a;
        }

        /* renamed from: a */
        public Intent m128313a() {
            return this.f121772a;
        }

        public C31830a(Intent intent, PushMessageReceiver pushMessageReceiver) {
            this.f121773a = pushMessageReceiver;
            this.f121772a = intent;
        }
    }

    @Override // com.xiaomi.mipush.sdk.BaseService, android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    /* renamed from: a */
    public static void m128309a(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        m128311b(context);
    }

    public static void addJob(Context context, C31830a c31830a) {
        if (c31830a != null) {
            f121767a.add(c31830a);
            m128311b(context);
            startService(context);
        }
    }

    /* renamed from: b */
    private static void m128311b(final Context context) {
        if (f121768a.isShutdown()) {
            return;
        }
        f121768a.execute(new Runnable() { // from class: com.xiaomi.mipush.sdk.MessageHandleService.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                MessageHandleService.m128312c(context);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m128312c(Context context) {
        try {
            m128310a(context, f121767a.poll());
        } catch (RuntimeException e11) {
            AbstractC31818b.m128231a(e11);
        }
    }

    public static void startService(final Context context) {
        final Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) MessageHandleService.class));
        C31873ae.m128579a(context).m128584a(new Runnable() { // from class: com.xiaomi.mipush.sdk.MessageHandleService.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    context.startService(intent);
                } catch (Exception e11) {
                    AbstractC31818b.m128227a(e11.getMessage());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* renamed from: a */
    public static void m128310a(Context context, C31830a c31830a) {
        String[] stringArrayExtra;
        if (c31830a == null) {
            return;
        }
        try {
            PushMessageReceiver pushMessageReceiverM128314a = c31830a.m128314a();
            Intent intentM128313a = c31830a.m128313a();
            int intExtra = intentM128313a.getIntExtra("message_type", 1);
            if (intExtra != 1) {
                if (intExtra != 3) {
                    if (intExtra == 5 && PushMessageHelper.ERROR_TYPE_NEED_PERMISSION.equals(intentM128313a.getStringExtra(PushMessageHelper.ERROR_TYPE)) && (stringArrayExtra = intentM128313a.getStringArrayExtra("error_message")) != null) {
                        AbstractC31818b.m128243e("begin execute onRequirePermissions, lack of necessary permissions");
                        pushMessageReceiverM128314a.onRequirePermissions(context, stringArrayExtra);
                        return;
                    }
                    return;
                }
                MiPushCommandMessage miPushCommandMessage = (MiPushCommandMessage) intentM128313a.getSerializableExtra(PushMessageHelper.KEY_COMMAND);
                AbstractC31818b.m128243e("(Local) begin execute onCommandResult, command=" + miPushCommandMessage.getCommand() + ", resultCode=" + miPushCommandMessage.getResultCode() + ", reason=" + miPushCommandMessage.getReason());
                pushMessageReceiverM128314a.onCommandResult(context, miPushCommandMessage);
                if (TextUtils.equals(miPushCommandMessage.getCommand(), EnumC31980ed.COMMAND_REGISTER.f122505a)) {
                    pushMessageReceiverM128314a.onReceiveRegisterResult(context, miPushCommandMessage);
                    PushMessageHandler.m128339a(context, miPushCommandMessage);
                    if (miPushCommandMessage.getResultCode() == 0) {
                        C31848f.m128428b(context);
                        return;
                    }
                    return;
                }
                return;
            }
            PushMessageHandler.InterfaceC31842a interfaceC31842aM128499a = C31862t.m128486a(context).m128499a(intentM128313a);
            int intExtra2 = intentM128313a.getIntExtra("eventMessageType", -1);
            if (interfaceC31842aM128499a == null) {
                AbstractC31818b.m128242d("MessageHandleService", "no message from raw for receiver");
                return;
            }
            if (interfaceC31842aM128499a instanceof MiPushMessage) {
                MiPushMessage miPushMessage = (MiPushMessage) interfaceC31842aM128499a;
                if (!miPushMessage.isArrivedMessage()) {
                    pushMessageReceiverM128314a.onReceiveMessage(context, miPushMessage);
                }
                if (miPushMessage.getPassThrough() == 1) {
                    C31969dt.m129410a(context.getApplicationContext()).m129413a(context.getPackageName(), intentM128313a, 2004, (String) null);
                    AbstractC31818b.m128242d("MessageHandleService", "begin execute onReceivePassThroughMessage from " + miPushMessage.getMessageId());
                    pushMessageReceiverM128314a.onReceivePassThroughMessage(context, miPushMessage);
                    return;
                }
                if (miPushMessage.isNotified()) {
                    if (intExtra2 == 1000) {
                        C31969dt.m129410a(context.getApplicationContext()).m129413a(context.getPackageName(), intentM128313a, 1007, (String) null);
                    } else {
                        C31969dt.m129410a(context.getApplicationContext()).m129413a(context.getPackageName(), intentM128313a, 3007, (String) null);
                    }
                    AbstractC31818b.m128242d("MessageHandleService", "begin execute onNotificationMessageClicked from\u3000" + miPushMessage.getMessageId());
                    pushMessageReceiverM128314a.onNotificationMessageClicked(context, miPushMessage);
                    return;
                }
                AbstractC31818b.m128242d("MessageHandleService", "begin execute onNotificationMessageArrived from " + miPushMessage.getMessageId());
                pushMessageReceiverM128314a.onNotificationMessageArrived(context, miPushMessage);
                return;
            }
            if (interfaceC31842aM128499a instanceof MiPushCommandMessage) {
                MiPushCommandMessage miPushCommandMessage2 = (MiPushCommandMessage) interfaceC31842aM128499a;
                AbstractC31818b.m128242d("MessageHandleService", "begin execute onCommandResult, command=" + miPushCommandMessage2.getCommand() + ", resultCode=" + miPushCommandMessage2.getResultCode() + ", reason=" + miPushCommandMessage2.getReason());
                pushMessageReceiverM128314a.onCommandResult(context, miPushCommandMessage2);
                if (TextUtils.equals(miPushCommandMessage2.getCommand(), EnumC31980ed.COMMAND_REGISTER.f122505a)) {
                    pushMessageReceiverM128314a.onReceiveRegisterResult(context, miPushCommandMessage2);
                    PushMessageHandler.m128339a(context, miPushCommandMessage2);
                    if (miPushCommandMessage2.getResultCode() == 0) {
                        C31848f.m128428b(context);
                        return;
                    }
                    return;
                }
                return;
            }
            AbstractC31818b.m128242d("MessageHandleService", "unknown raw message: " + interfaceC31842aM128499a);
        } catch (RuntimeException e11) {
            AbstractC31818b.m128229a("MessageHandleService", e11);
        }
    }

    @Override // com.xiaomi.mipush.sdk.BaseService, android.app.Service
    public void onStart(Intent intent, int i11) {
        super.onStart(intent, i11);
    }

    @Override // com.xiaomi.mipush.sdk.BaseService
    /* renamed from: a */
    public boolean mo128299a() {
        ConcurrentLinkedQueue<C31830a> concurrentLinkedQueue = f121767a;
        return concurrentLinkedQueue != null && concurrentLinkedQueue.size() > 0;
    }
}
