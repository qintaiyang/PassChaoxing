package com.meizu.p361p;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.handler.MessageV3;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSettingEx;
import com.meizu.p343g.ExecutorC28933c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.p.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C29000a {

    /* renamed from: a */
    private Context f109122a;

    /* renamed from: b */
    private List<Intent> f109123b;

    /* renamed from: c */
    private BroadcastReceiver f109124c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.meizu.p.a$a */
    public class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Intent f109125a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(Intent intent) {
            this.f109125a = intent;
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                Thread.sleep(1000L);
                DebugLogger.m115482d("BrightNotification", "start bright notification service " + this.f109125a);
                C29000a.this.f109122a.startService(this.f109125a);
            } catch (Exception e11) {
                DebugLogger.m115483e("BrightNotification", "send bright notification error " + e11.getMessage());
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.p.a$b */
    public class b extends BroadcastReceiver {
        public b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.intent.action.USER_PRESENT".equalsIgnoreCase(intent.getAction())) {
                C29000a.this.m116073b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m116073b() {
        List<Intent> list = this.f109123b;
        if (list == null || list.size() == 0) {
            return;
        }
        int size = this.f109123b.size();
        Iterator<Intent> it = this.f109123b.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            Intent next = it.next();
            if (i11 != size - 1) {
                m116072a(next);
            }
            m116074b(next);
            it.remove();
            i11++;
        }
    }

    /* renamed from: a */
    private void m116071a() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        if (this.f109124c == null) {
            this.f109124c = new b();
        }
        this.f109122a.registerReceiver(this.f109124c, intentFilter);
    }

    /* renamed from: b */
    private void m116074b(Intent intent) {
        ExecutorC28933c.m115675a().execute(new a(intent));
    }

    public C29000a(Context context) {
        this.f109122a = context.getApplicationContext();
        m116071a();
    }

    /* renamed from: a */
    private void m116072a(Intent intent) {
        MessageV3 messageV3 = (MessageV3) intent.getParcelableExtra(PushConstants.EXTRA_APP_PUSH_BRIGHT_NOTIFICATION_MESSAGE);
        if (messageV3 == null) {
            return;
        }
        AdvanceSetting advanceSetting = messageV3.getAdvanceSetting();
        AdvanceSettingEx advanceSettingEx = messageV3.getAdvanceSettingEx();
        if (advanceSetting == null || advanceSettingEx == null) {
            return;
        }
        advanceSettingEx.setSoundTitle(null);
        advanceSetting.getNotifyType().setSound(false);
        advanceSetting.getNotifyType().setLights(false);
        advanceSetting.getNotifyType().setVibrate(false);
    }

    /* renamed from: a */
    public void m116076a(Intent intent, String str) {
        if (intent == null || TextUtils.isEmpty(str)) {
            return;
        }
        List<Intent> list = this.f109123b;
        if (list != null) {
            Iterator<Intent> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Intent next = it.next();
                MessageV3 messageV3 = (MessageV3) next.getParcelableExtra(PushConstants.EXTRA_APP_PUSH_BRIGHT_NOTIFICATION_MESSAGE);
                if (messageV3 != null && messageV3.getUploadDataPackageName() != null && str.equalsIgnoreCase(messageV3.getUploadDataPackageName())) {
                    this.f109123b.remove(next);
                    break;
                }
            }
        } else {
            this.f109123b = new ArrayList();
        }
        this.f109123b.add(intent);
        DebugLogger.m115482d("BrightNotification", "add bright notification intent, intent list: " + this.f109123b);
    }
}
