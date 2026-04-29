package com.meizu.cloud.pushsdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.meizu.cloud.pushinternal.C28884R;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.handler.MzPushMessage;
import com.meizu.cloud.pushsdk.notification.PushNotificationBuilder;
import com.meizu.cloud.pushsdk.platform.message.PushSwitchStatus;
import com.meizu.cloud.pushsdk.platform.message.RegisterStatus;
import com.meizu.cloud.pushsdk.platform.message.SubAliasStatus;
import com.meizu.cloud.pushsdk.platform.message.SubTagsStatus;
import com.meizu.cloud.pushsdk.platform.message.UnRegisterStatus;
import com.meizu.p331a.C28870b;
import com.meizu.p343g.ExecutorC28932b;
import com.meizu.p345h.AbstractC28942a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class MzPushMessageReceiver extends BroadcastReceiver {
    private static final String TAG = "MzPushMessageReceiver";
    private static boolean bInitLog;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.meizu.cloud.pushsdk.MzPushMessageReceiver$a */
    public class RunnableC28885a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f108746a;

        /* renamed from: b */
        final /* synthetic */ Intent f108747b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC28885a(Context context, Intent intent) {
            this.f108746a = context;
            this.f108747b = intent;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!MzPushMessageReceiver.bInitLog) {
                boolean unused = MzPushMessageReceiver.bInitLog = true;
                DebugLogger.init(this.f108746a);
            }
            MzPushMessageReceiver.this.onHandleIntent(this.f108746a, this.f108747b);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.cloud.pushsdk.MzPushMessageReceiver$b */
    public class C28886b extends AbstractC28942a {
        @Override // com.meizu.p345h.AbstractC28942a
        /* renamed from: a */
        public void mo115409a(Context context, Intent intent) {
            DebugLogger.m115485i(MzPushMessageReceiver.TAG, "onMessage Flyme3 " + intent);
            MzPushMessageReceiver.this.onMessage(context, intent);
        }

        @Override // com.meizu.p345h.InterfaceC28943b
        /* renamed from: b */
        public void mo115420b(Context context, MzPushMessage mzPushMessage) {
            DebugLogger.m115485i(MzPushMessageReceiver.TAG, "onNotificationArrived title " + mzPushMessage.getTitle() + "content " + mzPushMessage.getContent() + " selfDefineContentString " + mzPushMessage.getSelfDefineContentString());
            MzPushMessageReceiver.this.onNotificationArrived(context, mzPushMessage);
        }

        @Override // com.meizu.p345h.InterfaceC28943b
        /* renamed from: c */
        public void mo115422c(Context context, MzPushMessage mzPushMessage) {
            DebugLogger.m115485i(MzPushMessageReceiver.TAG, "onNotificationDeleted title " + mzPushMessage.getTitle() + "content " + mzPushMessage.getContent() + " selfDefineContentString " + mzPushMessage.getSelfDefineContentString());
            MzPushMessageReceiver.this.onNotificationDeleted(context, mzPushMessage);
        }

        public C28886b() {
        }

        @Override // com.meizu.p345h.InterfaceC28943b
        /* renamed from: a */
        public void mo115410a(Context context, MzPushMessage mzPushMessage) {
            DebugLogger.m115485i(MzPushMessageReceiver.TAG, "onNotificationClicked title " + mzPushMessage.getTitle() + "content " + mzPushMessage.getContent() + " selfDefineContentString " + mzPushMessage.getSelfDefineContentString());
            MzPushMessageReceiver.this.onNotificationClicked(context, mzPushMessage);
        }

        @Override // com.meizu.p345h.InterfaceC28943b
        /* renamed from: b */
        public void mo115421b(Context context, String str) {
            DebugLogger.m115485i(MzPushMessageReceiver.TAG, "onNotifyMessageArrived " + str);
            MzPushMessageReceiver.this.onNotifyMessageArrived(context, str);
        }

        @Override // com.meizu.p345h.InterfaceC28943b
        /* renamed from: c */
        public void mo115423c(Context context, String str) {
            MzPushMessageReceiver.this.onMessage(context, str);
            DebugLogger.m115485i(MzPushMessageReceiver.TAG, "receive message " + str);
        }

        @Override // com.meizu.p345h.InterfaceC28943b
        /* renamed from: a */
        public void mo115411a(Context context, PushSwitchStatus pushSwitchStatus) {
            DebugLogger.m115485i(MzPushMessageReceiver.TAG, "onPushStatus " + pushSwitchStatus);
            MzPushMessageReceiver.this.onPushStatus(context, pushSwitchStatus);
        }

        @Override // com.meizu.p345h.InterfaceC28943b
        /* renamed from: a */
        public void mo115412a(Context context, RegisterStatus registerStatus) {
            DebugLogger.m115485i(MzPushMessageReceiver.TAG, "onRegisterStatus " + registerStatus);
            MzPushMessageReceiver.this.onRegisterStatus(context, registerStatus);
        }

        @Override // com.meizu.p345h.InterfaceC28943b
        /* renamed from: a */
        public void mo115413a(Context context, SubAliasStatus subAliasStatus) {
            DebugLogger.m115485i(MzPushMessageReceiver.TAG, "onSubAliasStatus " + subAliasStatus);
            MzPushMessageReceiver.this.onSubAliasStatus(context, subAliasStatus);
        }

        @Override // com.meizu.p345h.InterfaceC28943b
        /* renamed from: a */
        public void mo115414a(Context context, SubTagsStatus subTagsStatus) {
            DebugLogger.m115485i(MzPushMessageReceiver.TAG, "onSubTagsStatus " + subTagsStatus);
            MzPushMessageReceiver.this.onSubTagsStatus(context, subTagsStatus);
        }

        @Override // com.meizu.p345h.InterfaceC28943b
        /* renamed from: a */
        public void mo115415a(Context context, UnRegisterStatus unRegisterStatus) {
            DebugLogger.m115485i(MzPushMessageReceiver.TAG, "onUnRegisterStatus " + unRegisterStatus);
            MzPushMessageReceiver.this.onUnRegisterStatus(context, unRegisterStatus);
        }

        @Override // com.meizu.p345h.InterfaceC28943b
        /* renamed from: a */
        public void mo115416a(Context context, String str) {
            DebugLogger.m115485i(MzPushMessageReceiver.TAG, "onRegister " + str);
            MzPushMessageReceiver.this.onRegister(context, str);
        }

        @Override // com.meizu.p345h.InterfaceC28943b
        /* renamed from: a */
        public void mo115417a(Context context, String str, String str2) {
            MzPushMessageReceiver.this.onMessage(context, str, str2);
            DebugLogger.m115485i(MzPushMessageReceiver.TAG, "receive message " + str + " platformExtra " + str2);
        }

        @Override // com.meizu.p345h.InterfaceC28943b
        /* renamed from: a */
        public void mo115418a(Context context, boolean z11) {
            DebugLogger.m115485i(MzPushMessageReceiver.TAG, "onUnRegister " + z11);
            MzPushMessageReceiver.this.onUnRegister(context, z11);
        }

        @Override // com.meizu.p345h.InterfaceC28943b
        /* renamed from: a */
        public void mo115419a(PushNotificationBuilder pushNotificationBuilder) {
            MzPushMessageReceiver.this.onUpdateNotificationBuilder(pushNotificationBuilder);
        }
    }

    public void onMessage(Context context, Intent intent) {
    }

    public abstract void onPushStatus(Context context, PushSwitchStatus pushSwitchStatus);

    public abstract void onRegisterStatus(Context context, RegisterStatus registerStatus);

    public abstract void onSubAliasStatus(Context context, SubAliasStatus subAliasStatus);

    public abstract void onSubTagsStatus(Context context, SubTagsStatus subTagsStatus);

    public abstract void onUnRegisterStatus(Context context, UnRegisterStatus unRegisterStatus);

    private AbstractC28942a getAbstractAppLogicListener() {
        return new C28886b();
    }

    public void onMessage(Context context, String str) {
    }

    public void onUpdateNotificationBuilder(PushNotificationBuilder pushNotificationBuilder) {
        pushNotificationBuilder.setStatusBarIcon(C28884R.drawable.stat_sys_third_app_notify);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onHandleIntent(Context context, Intent intent) {
        C28870b.m115401a(context).m115404a(TAG, getAbstractAppLogicListener()).m115407a(intent);
    }

    public void onMessage(Context context, String str, String str2) {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        ExecutorC28932b.m115673a().execute(new RunnableC28885a(context.getApplicationContext(), intent));
    }

    public void onNotificationArrived(Context context, MzPushMessage mzPushMessage) {
    }

    public void onNotificationClicked(Context context, MzPushMessage mzPushMessage) {
    }

    public void onNotificationDeleted(Context context, MzPushMessage mzPushMessage) {
    }

    public void onNotifyMessageArrived(Context context, String str) {
    }

    @Deprecated
    public void onRegister(Context context, String str) {
    }

    @Deprecated
    public void onUnRegister(Context context, boolean z11) {
    }
}
