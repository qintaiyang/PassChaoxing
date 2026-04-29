package com.xiaomi.push.service.receivers;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.mipush.sdk.C31844b;
import com.xiaomi.mipush.sdk.C31858p;
import com.xiaomi.mipush.sdk.C31863u;
import com.xiaomi.mipush.sdk.COSPushHelper;
import com.xiaomi.mipush.sdk.EnumC31846d;
import com.xiaomi.mipush.sdk.EnumC31864v;
import com.xiaomi.mipush.sdk.FTOSPushHelper;
import com.xiaomi.mipush.sdk.HWPushHelper;
import com.xiaomi.mipush.sdk.MiPushClient;
import com.xiaomi.push.C31889au;
import com.xiaomi.push.C32029fz;
import com.xiaomi.push.C32100m;
import com.xiaomi.push.service.ServiceClient;
import p056c2.C3087b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NetworkStatusReceiver extends BroadcastReceiver {

    /* renamed from: a */
    private static boolean f124190a;

    /* renamed from: b */
    private boolean f124191b = true;

    public NetworkStatusReceiver() {
    }

    /* renamed from: a */
    public static boolean m131119a() {
        return f124190a;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(final Context context, Intent intent) {
        if (this.f124191b) {
            return;
        }
        C31889au.m128678a();
        C32100m.m130584a().post(new Runnable() { // from class: com.xiaomi.push.service.receivers.NetworkStatusReceiver.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                NetworkStatusReceiver.this.m131117a(context);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public NetworkStatusReceiver(Object obj) {
        f124190a = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m131117a(Context context) {
        if (!C31863u.m128507a(context).m128551a() && C31844b.m128356a(context).m128376c() && !C31844b.m128356a(context).m128382f()) {
            try {
                Intent intent = new Intent();
                intent.setComponent(new ComponentName(context, "com.xiaomi.push.service.XMPushService"));
                intent.setAction("com.xiaomi.push.network_status_changed");
                ServiceClient.getInstance(context).startServiceSafely(intent);
            } catch (Exception e11) {
                AbstractC31818b.m128231a(e11);
            }
        }
        C32029fz.m129796a(context);
        if (C31889au.m128680a(context) && C31863u.m128507a(context).m128555b()) {
            C31863u.m128507a(context).m128556c();
        }
        if (C31889au.m128680a(context)) {
            if ("syncing".equals(C31858p.m128467a(context).m128469a(EnumC31864v.DISABLE_PUSH))) {
                MiPushClient.disablePush(context);
            }
            if ("syncing".equals(C31858p.m128467a(context).m128469a(EnumC31864v.ENABLE_PUSH))) {
                MiPushClient.enablePush(context);
            }
            C31858p c31858pM128467a = C31858p.m128467a(context);
            EnumC31864v enumC31864v = EnumC31864v.UPLOAD_HUAWEI_TOKEN;
            if ("syncing".equals(c31858pM128467a.m128469a(enumC31864v))) {
                C31863u.m128507a(context).m128547a((String) null, enumC31864v, EnumC31846d.ASSEMBLE_PUSH_HUAWEI, C3087b.f3580k);
            }
            if ("syncing".equals(C31858p.m128467a(context).m128469a(EnumC31864v.UPLOAD_FCM_TOKEN))) {
                C31863u.m128507a(context).m128547a((String) null, enumC31864v, EnumC31846d.ASSEMBLE_PUSH_HUAWEI, C3087b.f3580k);
            }
            C31858p c31858pM128467a2 = C31858p.m128467a(context);
            EnumC31864v enumC31864v2 = EnumC31864v.UPLOAD_COS_TOKEN;
            if ("syncing".equals(c31858pM128467a2.m128469a(enumC31864v2))) {
                C31863u.m128507a(context).m128547a((String) null, enumC31864v2, EnumC31846d.ASSEMBLE_PUSH_COS, C3087b.f3580k);
            }
            C31858p c31858pM128467a3 = C31858p.m128467a(context);
            EnumC31864v enumC31864v3 = EnumC31864v.UPLOAD_FTOS_TOKEN;
            if ("syncing".equals(c31858pM128467a3.m128469a(enumC31864v3))) {
                C31863u.m128507a(context).m128547a((String) null, enumC31864v3, EnumC31846d.ASSEMBLE_PUSH_FTOS, C3087b.f3580k);
            }
            if (HWPushHelper.needConnect() && HWPushHelper.shouldTryConnect(context)) {
                HWPushHelper.setConnectTime(context);
                HWPushHelper.registerHuaWeiAssemblePush(context);
            }
            COSPushHelper.doInNetworkChange(context);
            FTOSPushHelper.doInNetworkChange(context);
        }
    }
}
