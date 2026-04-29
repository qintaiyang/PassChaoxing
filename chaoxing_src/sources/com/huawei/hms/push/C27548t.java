package com.huawei.hms.push;

import android.content.Context;
import android.content.Intent;
import com.huawei.hms.push.utils.PluginUtil;
import com.huawei.hms.support.log.HMSLog;
import java.net.URISyntaxException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.push.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27548t {
    /* renamed from: a */
    public static void m110820a(Context context, Intent intent) {
        try {
            if (context == null || intent == null) {
                HMSLog.m112531d("PushSelfShowLog", "enter SelfShowReceiver receiver, context or intent is null");
                return;
            }
            String action = intent.getAction();
            if (!"com.huawei.intent.action.PUSH".equals(action) && !"com.huawei.push.msg.NOTIFY_MSG".equals(action) && !"com.huawei.intent.action.PUSH_DELAY_NOTIFY".equals(action)) {
                return;
            }
            byte[] byteArrayExtra = intent.getByteArrayExtra("selfshow_info");
            byte[] byteArrayExtra2 = intent.getByteArrayExtra("selfshow_token");
            if (byteArrayExtra != null && byteArrayExtra2 != null && byteArrayExtra.length != 0 && byteArrayExtra2.length != 0) {
                m110823a(context, intent, byteArrayExtra, byteArrayExtra2);
                return;
            }
            HMSLog.m112536i("PushSelfShowLog", "self show info or token is null.");
        } catch (RuntimeException e11) {
            HMSLog.m112535e("PushSelfShowLog", "onReceive RuntimeException.", e11);
        } catch (Exception unused) {
            HMSLog.m112531d("PushSelfShowLog", "onReceive Exception.");
        }
    }

    /* renamed from: a */
    private static void m110823a(Context context, Intent intent, byte[] bArr, byte[] bArr2) throws URISyntaxException {
        String stringExtra = intent.getStringExtra("selfshow_event_id");
        int intExtra = intent.getIntExtra("selfshow_notify_id", 0);
        HMSLog.m112536i("PushSelfShowLog", "get notifyId:" + intExtra);
        C27543o c27543o = new C27543o(bArr, bArr2);
        if (!c27543o.m110808y()) {
            HMSLog.m112531d("PushSelfShowLog", "parseMessage failed");
            return;
        }
        HMSLog.m112536i("PushSelfShowLog", "onReceive the msg id = " + c27543o.m110800o() + ",and cmd is " + c27543o.m110793h() + ",and the eventId is " + stringExtra);
        if (stringExtra == null) {
            m110821a(context, intent, c27543o);
        } else {
            m110822a(context, intent, stringExtra, c27543o, intExtra);
        }
    }

    /* renamed from: a */
    private static void m110821a(Context context, Intent intent, C27543o c27543o) {
        HMSLog.m112536i("PushSelfShowLog", "receive a selfshow message, the cmd type is " + c27543o.m110793h());
        if (C27549u.m110828a(c27543o.m110793h())) {
            new C27544p(context, c27543o).start();
        }
    }

    /* renamed from: a */
    private static void m110822a(Context context, Intent intent, String str, C27543o c27543o, int i11) throws URISyntaxException {
        HMSLog.m112531d("PushSelfShowLog", "receive a selfshow user handle message eventId = " + str);
        if ("1".equals(str)) {
            new C27549u(context, c27543o).m110830c();
            PluginUtil.onNotificationClicked(context, c27543o.m110800o(), c27543o.m110787b());
        } else if ("2".equals(str)) {
            C27540l.m110755a(context, c27543o.m110800o(), c27543o.m110787b(), "2");
        } else {
            HMSLog.m112531d("PushSelfShowLog", "other event");
        }
    }
}
