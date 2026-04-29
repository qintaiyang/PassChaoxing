package com.xiaomi.mipush.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.os.IBinder;
import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.mipush.sdk.MessageHandleService;
import com.xiaomi.mipush.sdk.MiPushClient;
import com.xiaomi.push.C31969dt;
import com.xiaomi.push.C32040gj;
import com.xiaomi.push.C32073hp;
import com.xiaomi.push.C32106r;
import com.xiaomi.push.EnumC31980ed;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PushMessageHandler extends BaseService {

    /* renamed from: a */
    private static List<MiPushClient.ICallbackResult> f121792a = new ArrayList();

    /* renamed from: b */
    private static List<MiPushClient.MiPushClientCallback> f121794b = new ArrayList();

    /* renamed from: a */
    private static ThreadPoolExecutor f121793a = new ThreadPoolExecutor(1, 1, 15, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.mipush.sdk.PushMessageHandler$a */
    public interface InterfaceC31842a extends Serializable {
    }

    /* renamed from: a */
    public static void m128336a(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) PushMessageHandler.class));
        try {
            context.startService(intent);
        } catch (Exception e11) {
            AbstractC31818b.m128228a("PushMessageHandler", e11.getMessage());
        }
    }

    /* renamed from: b */
    public static void m128347b() {
        synchronized (f121792a) {
            f121792a.clear();
        }
    }

    @Override // com.xiaomi.mipush.sdk.BaseService, android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    /* renamed from: c */
    private static void m128352c(final Context context, final Intent intent) {
        if (intent != null && !f121793a.isShutdown()) {
            f121793a.execute(new Runnable() { // from class: com.xiaomi.mipush.sdk.PushMessageHandler.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    PushMessageHandler.m128349b(context, intent);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("-->scheduleJob() fail, case");
        sb2.append(intent == null ? "0" : "1");
        AbstractC31818b.m128242d("PushMessageHandler", sb2.toString());
    }

    @Override // com.xiaomi.mipush.sdk.BaseService, android.app.Service
    public void onStart(Intent intent, int i11) {
        super.onStart(intent, i11);
        m128352c(getApplicationContext(), intent);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00fd A[Catch: all -> 0x006f, Exception -> 0x00f8, TryCatch #1 {Exception -> 0x00f8, blocks: (B:27:0x00c1, B:29:0x00c7, B:30:0x00cb, B:32:0x00d1, B:34:0x00db, B:36:0x00e7, B:43:0x00fd, B:44:0x0101), top: B:59:0x00c1, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0101 A[Catch: all -> 0x006f, Exception -> 0x00f8, TRY_LEAVE, TryCatch #1 {Exception -> 0x00f8, blocks: (B:27:0x00c1, B:29:0x00c7, B:30:0x00cb, B:32:0x00d1, B:34:0x00db, B:36:0x00e7, B:43:0x00fd, B:44:0x0101), top: B:59:0x00c1, outer: #3 }] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m128349b(Context context, Intent intent) {
        boolean booleanExtra;
        ResolveInfo next;
        try {
            booleanExtra = intent.getBooleanExtra("is_clicked_activity_call", false);
        } catch (Throwable th2) {
            AbstractC31818b.m128228a("PushMessageHandler", "intent unparcel error:" + th2);
            booleanExtra = false;
        }
        try {
            AbstractC31818b.m128230a("PushMessageHandler", "-->onHandleIntent(): action=", intent.getAction());
        } catch (Throwable th3) {
            try {
                AbstractC31818b.m128229a("PushMessageHandler", th3);
                C31969dt.m129410a(context).m129414a(context.getPackageName(), intent, "10");
                if (!booleanExtra) {
                    return;
                }
            } finally {
                if (booleanExtra) {
                    m128348b(context);
                }
            }
        }
        if ("com.xiaomi.mipush.SEND_TINYDATA".equals(intent.getAction())) {
            C32040gj c32040gj = new C32040gj();
            C32073hp.m130447a(c32040gj, intent.getByteArrayExtra("mipush_payload"));
            AbstractC31818b.m128237b("PushMessageHandler", "PushMessageHandler.onHandleIntent " + c32040gj.m129882d());
            MiTinyDataClient.upload(context, c32040gj);
        } else if (1 == PushMessageHelper.getPushMode(context)) {
            if (m128351b()) {
                AbstractC31818b.m128240c("PushMessageHandler", "receive a message before application calling initialize");
                if (!booleanExtra) {
                    return;
                }
            } else {
                InterfaceC31842a interfaceC31842aM128499a = C31862t.m128486a(context).m128499a(intent);
                if (interfaceC31842aM128499a != null) {
                    m128341a(context, interfaceC31842aM128499a);
                }
            }
        } else if (!"com.xiaomi.mipush.sdk.SYNC_LOG".equals(intent.getAction())) {
            Intent intent2 = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
            intent2.setPackage(context.getPackageName());
            intent2.putExtras(intent);
            try {
                List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent2, 32);
                if (listQueryBroadcastReceivers != null) {
                    Iterator<ResolveInfo> it = listQueryBroadcastReceivers.iterator();
                    while (it.hasNext()) {
                        next = it.next();
                        ActivityInfo activityInfo = next.activityInfo;
                        if (activityInfo != null && activityInfo.packageName.equals(context.getPackageName()) && PushMessageReceiver.class.isAssignableFrom(C32106r.m130597a(context, next.activityInfo.name))) {
                            break;
                        }
                    }
                    next = null;
                    if (next != null) {
                        AbstractC31818b.m128240c("PushMessageHandler", "cannot find the receiver to handler this message, check your manifest");
                        C31969dt.m129410a(context).m129414a(context.getPackageName(), intent, "11");
                    } else {
                        m128338a(context, intent2, next, booleanExtra);
                    }
                } else {
                    next = null;
                    if (next != null) {
                    }
                }
            } catch (Exception e11) {
                AbstractC31818b.m128229a("PushMessageHandler", e11);
                C31969dt.m129410a(context).m129414a(context.getPackageName(), intent, "9");
            }
        }
        if (!booleanExtra) {
        }
    }

    /* renamed from: a */
    public static void m128337a(Context context, Intent intent) {
        AbstractC31818b.m128237b("PushMessageHandler", "addjob PushMessageHandler " + intent);
        if (intent != null) {
            m128352c(context, intent);
            m128336a(context);
        }
    }

    /* renamed from: a */
    public static void m128345a(MiPushClient.MiPushClientCallback miPushClientCallback) {
        synchronized (f121794b) {
            try {
                if (!f121794b.contains(miPushClientCallback)) {
                    f121794b.add(miPushClientCallback);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public static void m128344a(MiPushClient.ICallbackResult iCallbackResult) {
        synchronized (f121792a) {
            try {
                if (!f121792a.contains(iCallbackResult)) {
                    f121792a.add(iCallbackResult);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public static void m128334a() {
        synchronized (f121794b) {
            f121794b.clear();
        }
    }

    /* renamed from: a */
    private static void m128338a(Context context, Intent intent, ResolveInfo resolveInfo, boolean z11) {
        try {
            MessageHandleService.C31830a c31830a = new MessageHandleService.C31830a(intent, (PushMessageReceiver) C32106r.m130597a(context, resolveInfo.activityInfo.name).newInstance());
            if (z11) {
                MessageHandleService.m128310a(context.getApplicationContext(), c31830a);
            } else {
                MessageHandleService.addJob(context.getApplicationContext(), c31830a);
            }
            MessageHandleService.m128309a(context, new Intent(context.getApplicationContext(), (Class<?>) MessageHandleService.class));
        } catch (Throwable th2) {
            AbstractC31818b.m128231a(th2);
        }
    }

    @Override // com.xiaomi.mipush.sdk.BaseService
    /* renamed from: a */
    public boolean mo128299a() {
        ThreadPoolExecutor threadPoolExecutor = f121793a;
        return (threadPoolExecutor == null || threadPoolExecutor.getQueue() == null || f121793a.getQueue().size() <= 0) ? false : true;
    }

    /* renamed from: a */
    public static void m128341a(Context context, InterfaceC31842a interfaceC31842a) {
        if (interfaceC31842a instanceof MiPushMessage) {
            m128340a(context, (MiPushMessage) interfaceC31842a);
            return;
        }
        if (interfaceC31842a instanceof MiPushCommandMessage) {
            MiPushCommandMessage miPushCommandMessage = (MiPushCommandMessage) interfaceC31842a;
            String command = miPushCommandMessage.getCommand();
            String str = null;
            if (EnumC31980ed.COMMAND_REGISTER.f122505a.equals(command)) {
                List<String> commandArguments = miPushCommandMessage.getCommandArguments();
                if (commandArguments != null && !commandArguments.isEmpty()) {
                    str = commandArguments.get(0);
                }
                m128335a(miPushCommandMessage.getResultCode(), miPushCommandMessage.getReason(), str);
                return;
            }
            if (!EnumC31980ed.COMMAND_SET_ALIAS.f122505a.equals(command) && !EnumC31980ed.COMMAND_UNSET_ALIAS.f122505a.equals(command) && !EnumC31980ed.COMMAND_SET_ACCEPT_TIME.f122505a.equals(command)) {
                if (EnumC31980ed.COMMAND_SUBSCRIBE_TOPIC.f122505a.equals(command)) {
                    List<String> commandArguments2 = miPushCommandMessage.getCommandArguments();
                    if (commandArguments2 != null && !commandArguments2.isEmpty()) {
                        str = commandArguments2.get(0);
                    }
                    m128342a(context, miPushCommandMessage.getCategory(), miPushCommandMessage.getResultCode(), miPushCommandMessage.getReason(), str);
                    return;
                }
                if (EnumC31980ed.COMMAND_UNSUBSCRIBE_TOPIC.f122505a.equals(command)) {
                    List<String> commandArguments3 = miPushCommandMessage.getCommandArguments();
                    if (commandArguments3 != null && !commandArguments3.isEmpty()) {
                        str = commandArguments3.get(0);
                    }
                    m128350b(context, miPushCommandMessage.getCategory(), miPushCommandMessage.getResultCode(), miPushCommandMessage.getReason(), str);
                    return;
                }
                return;
            }
            m128343a(context, miPushCommandMessage.getCategory(), command, miPushCommandMessage.getResultCode(), miPushCommandMessage.getReason(), miPushCommandMessage.getCommandArguments());
        }
    }

    /* renamed from: b */
    private static void m128348b(Context context) {
        try {
            Intent intent = new Intent();
            intent.setPackage(context.getPackageName());
            intent.setAction("action_clicked_activity_finish");
            context.sendBroadcast(intent, C31845c.m128396a(context));
        } catch (Exception e11) {
            AbstractC31818b.m128228a("PushMessageHandler", "callback sync error" + e11);
        }
    }

    /* renamed from: b */
    public static boolean m128351b() {
        return f121794b.isEmpty();
    }

    /* renamed from: b */
    public static void m128350b(Context context, String str, long j11, String str2, String str3) {
        synchronized (f121794b) {
            try {
                for (MiPushClient.MiPushClientCallback miPushClientCallback : f121794b) {
                    if (m128346a(str, miPushClientCallback.getCategory())) {
                        miPushClientCallback.onUnsubscribeResult(j11, str2, str3);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public static void m128340a(Context context, MiPushMessage miPushMessage) {
        synchronized (f121794b) {
            try {
                for (MiPushClient.MiPushClientCallback miPushClientCallback : f121794b) {
                    if (m128346a(miPushMessage.getCategory(), miPushClientCallback.getCategory())) {
                        miPushClientCallback.onReceiveMessage(miPushMessage.getContent(), miPushMessage.getAlias(), miPushMessage.getTopic(), miPushMessage.isNotified());
                        miPushClientCallback.onReceiveMessage(miPushMessage);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public static void m128335a(long j11, String str, String str2) {
        synchronized (f121794b) {
            try {
                Iterator<MiPushClient.MiPushClientCallback> it = f121794b.iterator();
                while (it.hasNext()) {
                    it.next().onInitializeResult(j11, str, str2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public static void m128342a(Context context, String str, long j11, String str2, String str3) {
        synchronized (f121794b) {
            try {
                for (MiPushClient.MiPushClientCallback miPushClientCallback : f121794b) {
                    if (m128346a(str, miPushClientCallback.getCategory())) {
                        miPushClientCallback.onSubscribeResult(j11, str2, str3);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public static void m128343a(Context context, String str, String str2, long j11, String str3, List<String> list) {
        String str4;
        long j12;
        String str5;
        List<String> list2;
        synchronized (f121794b) {
            try {
                for (MiPushClient.MiPushClientCallback miPushClientCallback : f121794b) {
                    if (m128346a(str, miPushClientCallback.getCategory())) {
                        str4 = str2;
                        j12 = j11;
                        str5 = str3;
                        list2 = list;
                        miPushClientCallback.onCommandResult(str4, j12, str5, list2);
                    } else {
                        str4 = str2;
                        j12 = j11;
                        str5 = str3;
                        list2 = list;
                    }
                    str2 = str4;
                    j11 = j12;
                    str3 = str5;
                    list = list2;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public static boolean m128346a(String str, String str2) {
        return (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) || TextUtils.equals(str, str2);
    }

    /* renamed from: a */
    public static void m128339a(Context context, MiPushCommandMessage miPushCommandMessage) {
        synchronized (f121792a) {
            try {
                for (MiPushClient.ICallbackResult iCallbackResult : f121792a) {
                    if (iCallbackResult instanceof MiPushClient.UPSRegisterCallBack) {
                        MiPushClient.TokenResult tokenResult = new MiPushClient.TokenResult();
                        if (miPushCommandMessage != null && miPushCommandMessage.getCommandArguments() != null && miPushCommandMessage.getCommandArguments().size() > 0) {
                            tokenResult.setResultCode(miPushCommandMessage.getResultCode());
                            tokenResult.setToken(miPushCommandMessage.getCommandArguments().get(0));
                        }
                        iCallbackResult.onResult(tokenResult);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
