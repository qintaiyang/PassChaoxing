package com.vivo.push.p480a;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.text.TextUtils;
import com.vivo.push.AbstractC31808v;
import com.vivo.push.C31653d;
import com.vivo.push.ServiceConnectionC31711i;
import com.vivo.push.p485e.C31669b;
import com.vivo.push.util.C31774a;
import com.vivo.push.util.C31776aa;
import com.vivo.push.util.C31777ab;
import com.vivo.push.util.C31802u;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31616a {
    /* renamed from: a */
    public static void m127669a(Context context, String str, AbstractC31808v abstractC31808v) {
        boolean zMo127725c = abstractC31808v.mo127725c();
        ServiceConnectionC31711i serviceConnectionC31711iM127836a = ServiceConnectionC31711i.m127836a(context, zMo127725c ? "com.vivo.vms.upstageservice" : "com.vivo.vms.aidlservice");
        boolean zM127846a = serviceConnectionC31711iM127836a.m127846a();
        if (TextUtils.isEmpty(abstractC31808v.m128163a())) {
            abstractC31808v.m128166a(context.getPackageName());
        }
        if (zM127846a && !"com.vivo.pushservice".equals(context.getPackageName())) {
            C31653d c31653d = new C31653d(abstractC31808v.m128163a(), str, new Bundle());
            abstractC31808v.m128165a(c31653d);
            if (serviceConnectionC31711iM127836a.m127847a(c31653d.m127764b())) {
                return;
            }
            C31802u.m128143b("CommandBridge", "send command error by aidl");
            C31802u.m128150c(context, "send command error by aidl");
        }
        Intent intent = new Intent("com.vivo.pushservice.action.METHOD");
        intent.setPackage(str);
        intent.setClassName(str, zMo127725c ? "com.vivo.push.sdk.service.UpstageService" : "com.vivo.push.sdk.service.PushService");
        abstractC31808v.m128164a(intent);
        try {
            m127667a(context, intent);
        } catch (Exception e11) {
            C31802u.m128135a("CommandBridge", "CommandBridge startService exception: ", e11);
        }
    }

    /* renamed from: a */
    public static void m127667a(Context context, Intent intent) throws Exception {
        if (context == null) {
            C31802u.m128151d("CommandBridge", "enter startService context is null");
            throw new Exception("context is null");
        }
        try {
            context.startService(intent);
        } catch (Exception e11) {
            C31802u.m128135a("CommandBridge", "start service error", e11);
            intent.setComponent(null);
            context.sendBroadcast(intent);
        }
    }

    /* renamed from: a */
    public static void m127668a(Context context, AbstractC31808v abstractC31808v, String str) {
        try {
            boolean zM128030d = C31776aa.m128030d(context, str);
            String str2 = zM128030d ? "com.vivo.pushservice.action.RECEIVE" : "com.vivo.pushclient.action.RECEIVE";
            if (!TextUtils.isEmpty(str)) {
                if (!zM128030d && !m127670a(context, str2, str)) {
                    return;
                }
                if (TextUtils.isEmpty(abstractC31808v.m128163a())) {
                    abstractC31808v.m128166a(context.getPackageName());
                }
                Intent intent = new Intent();
                intent.setFlags(1048576);
                if (!TextUtils.isEmpty(str2)) {
                    intent.setAction(str2);
                }
                intent.setPackage(str);
                intent.setClassName(str, zM128030d ? "com.vivo.push.sdk.service.CommandService" : "com.vivo.push.sdk.service.CommandClientService");
                intent.putExtra("security_avoid_pull", C31774a.m128015a(context).m128018a("com.vivo.pushservice"));
                abstractC31808v.m128168b(intent);
                intent.putExtra("command_type", "reflect_receiver");
                intent.putExtra("security_avoid_pull_rsa", C31669b.m127784a().m127785a(context).mo127781a("com.vivo.pushservice"));
                intent.putExtra("security_avoid_rsa_public_key", C31777ab.m128034a(C31669b.m127784a().m127785a(context).mo127782a()));
                m127667a(context, intent);
                return;
            }
            C31802u.m128150c(context, "消息接受者包名为空！");
            throw new Exception("消息接受者包名为空！");
        } catch (Exception e11) {
            C31802u.m128135a("CommandBridge", "CommandBridge sendCommandToClient exception", e11);
        }
    }

    /* renamed from: a */
    private static boolean m127670a(Context context, String str, String str2) {
        Intent intent = new Intent(str);
        intent.setPackage(str2);
        try {
            List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 576);
            if (listQueryBroadcastReceivers != null && listQueryBroadcastReceivers.size() > 0) {
                return true;
            }
            C31802u.m128143b("CommandBridge", "action check error：action>>" + str + ";pkgname>>" + str2);
            return false;
        } catch (Exception unused) {
            C31802u.m128143b("CommandBridge", "queryBroadcastReceivers error");
            return false;
        }
    }
}
