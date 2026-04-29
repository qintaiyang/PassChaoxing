package com.vivo.push.util;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.heytap.mcssdk.constant.C27108b;
import com.meizu.cloud.pushsdk.notification.model.AdvertisementOption;
import com.vivo.push.model.InsideNotificationItem;
import com.vivo.push.model.NotifyArriveCallbackByUser;
import com.vivo.push.p481b.C31635p;
import com.vivo.push.p485e.C31669b;
import com.vivo.push.restructure.C31723a;
import java.security.PublicKey;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.util.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC31783b {

    /* renamed from: a */
    protected String f121645a;

    /* renamed from: b */
    protected long f121646b;

    /* renamed from: c */
    protected Context f121647c;

    /* renamed from: d */
    protected NotifyArriveCallbackByUser f121648d;

    /* renamed from: a */
    public static void m128070a(Intent intent, Context context) {
        try {
            intent.putExtra("security_avoid_pull", C31774a.m128015a(context).m128018a("com.vivo.pushservice"));
            String strMo127781a = C31669b.m127784a().m127785a(context).mo127781a("com.vivo.pushservice");
            PublicKey publicKeyMo127782a = C31669b.m127784a().m127785a(context).mo127782a();
            if (TextUtils.isEmpty(strMo127781a)) {
                strMo127781a = "com.vivo.pushservice";
            }
            intent.putExtra("security_avoid_pull_rsa", strMo127781a);
            intent.putExtra("security_avoid_rsa_public_key", publicKeyMo127782a == null ? "com.vivo.pushservice" : C31777ab.m128034a(publicKeyMo127782a));
        } catch (Exception e11) {
            C31802u.m128134a("BaseNotifyClickIntentParam", "pushNotificationBySystem encrypt ：" + e11.getMessage());
            intent.putExtra("security_avoid_pull_rsa", "com.vivo.pushservice");
            intent.putExtra("security_avoid_rsa_public_key", "com.vivo.pushservice");
        }
    }

    /* renamed from: a */
    public abstract int mo128071a();

    /* renamed from: a */
    public abstract PendingIntent mo128072a(Context context, Intent intent);

    /* renamed from: a */
    public abstract Intent mo128073a(Context context, InsideNotificationItem insideNotificationItem, NotifyArriveCallbackByUser notifyArriveCallbackByUser);

    /* renamed from: b */
    public final long m128075b() {
        return this.f121646b;
    }

    /* renamed from: a */
    public final Intent m128074a(Context context, String str, long j11, InsideNotificationItem insideNotificationItem, NotifyArriveCallbackByUser notifyArriveCallbackByUser) {
        this.f121646b = j11;
        this.f121645a = str;
        this.f121647c = context;
        this.f121648d = notifyArriveCallbackByUser;
        Intent intentMo128073a = mo128073a(context, insideNotificationItem, notifyArriveCallbackByUser);
        int iMo128071a = mo128071a();
        if (iMo128071a <= 0) {
            return intentMo128073a;
        }
        HashMap map = new HashMap();
        map.put(C27108b.f102096c, String.valueOf(this.f121646b));
        String strMo127953a = C31723a.m127910a().m127915e().mo127953a();
        if (!TextUtils.isEmpty(strMo127953a)) {
            map.put("remoteAppId", strMo127953a);
        }
        map.put(AdvertisementOption.AD_PACKAGE, this.f121645a);
        map.put("clientsdkver", String.valueOf(C31782ag.m128062c(this.f121647c, this.f121645a)));
        C31787f.m128091a(iMo128071a, (HashMap<String, String>) map);
        return null;
    }

    /* renamed from: a */
    public static Intent m128069a(Context context, String str, long j11, Intent intent, InsideNotificationItem insideNotificationItem) {
        Intent intent2 = new Intent("com.vivo.pushservice.action.RECEIVE");
        intent2.setPackage(context.getPackageName());
        intent2.setClassName(context.getPackageName(), "com.vivo.push.sdk.service.CommandService");
        intent2.putExtra("command_type", "reflect_receiver");
        intent2.putExtras(intent.getExtras());
        m128070a(intent2, context);
        C31635p c31635p = new C31635p(str, j11, insideNotificationItem);
        c31635p.m127704b(intent.getAction());
        if (intent.getComponent() != null) {
            c31635p.m127705c(intent.getComponent().getPackageName());
            c31635p.m127707d(intent.getComponent().getClassName());
        }
        if (intent.getData() != null) {
            c31635p.m127703a(intent.getData());
        }
        c31635p.m128168b(intent2);
        return intent2;
    }
}
