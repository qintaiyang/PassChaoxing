package com.vivo.push.p486f;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.heytap.mcssdk.constant.C27108b;
import com.vivo.push.AbstractC31808v;
import com.vivo.push.C31715m;
import com.vivo.push.model.InsideNotificationItem;
import com.vivo.push.model.UPSNotificationMessage;
import com.vivo.push.p481b.C31635p;
import com.vivo.push.p481b.C31643x;
import com.vivo.push.restructure.C31723a;
import com.vivo.push.util.C31802u;
import com.vivo.push.util.C31803v;
import com.vivo.push.util.NotifyAdapterUtil;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.f.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31685d extends AbstractC31673aa {
    @Override // com.vivo.push.AbstractRunnableC31762s
    /* renamed from: a */
    public final void mo127793a(AbstractC31808v abstractC31808v) {
        Intent intent;
        C31635p c31635p = (C31635p) abstractC31808v;
        if (c31635p == null) {
            C31802u.m128151d("NotifyInnerClientTask", "current onNotifyArrivedCommand is null");
            return;
        }
        InsideNotificationItem insideNotificationItemM127709f = c31635p.m127709f();
        if (insideNotificationItemM127709f == null) {
            C31802u.m128151d("NotifyInnerClientTask", "current notification item is null");
            return;
        }
        UPSNotificationMessage uPSNotificationMessageM128154a = C31803v.m128154a(insideNotificationItemM127709f);
        boolean zEquals = this.f121596a.getPackageName().equals(c31635p.m127706d());
        if (zEquals) {
            NotifyAdapterUtil.cancelNotify(this.f121596a);
        }
        if (!zEquals) {
            C31802u.m128134a("NotifyInnerClientTask", "notify is " + uPSNotificationMessageM128154a + " ; isMatch is " + zEquals);
            return;
        }
        C31643x c31643x = new C31643x(1030L);
        HashMap<String, String> map = new HashMap<>();
        map.put("type", "2");
        map.put(C27108b.f102096c, String.valueOf(c31635p.m127708e()));
        map.put("platform", this.f121596a.getPackageName());
        String strMo127953a = C31723a.m127910a().m127915e().mo127953a();
        if (!TextUtils.isEmpty(strMo127953a)) {
            map.put("remoteAppId", strMo127953a);
        }
        c31643x.m127727a(map);
        C31715m.m127857a().m127873a(c31643x);
        C31802u.m128151d("NotifyInnerClientTask", "notification is clicked by skip type[" + uPSNotificationMessageM128154a.getSkipType() + "]");
        C31802u.m128151d("NotifyInnerClientTask", "notification is clicked by skip content[" + uPSNotificationMessageM128154a.getSkipContent() + "]");
        try {
            if (uPSNotificationMessageM128154a.getSkipType() == 2) {
                String skipContent = uPSNotificationMessageM128154a.getSkipContent();
                if (TextUtils.isEmpty(skipContent)) {
                    return;
                }
                String lowerCase = skipContent.toLowerCase();
                if (!lowerCase.startsWith("http://") && !lowerCase.startsWith("https://")) {
                    return;
                }
                intent = new Intent("android.intent.action.VIEW", Uri.parse(skipContent));
                intent.setFlags(268435456);
            } else {
                intent = new Intent(c31635p.m127710g());
                if (!TextUtils.isEmpty(c31635p.m127711h()) && !TextUtils.isEmpty(c31635p.m127712i())) {
                    intent.setComponent(new ComponentName(c31635p.m127711h(), c31635p.m127712i()));
                }
                String packageName = intent.getComponent() == null ? null : intent.getComponent().getPackageName();
                if (!TextUtils.isEmpty(packageName) && !this.f121596a.getPackageName().equals(packageName)) {
                    C31802u.m128134a("NotifyInnerClientTask", "inner activity component error : local pkgName is " + this.f121596a.getPackageName() + "; but remote pkgName is " + packageName);
                    return;
                }
                if (c31635p.m127713j() != null) {
                    intent.setData(c31635p.m127713j());
                }
                intent.setSelector(null);
                intent.setPackage(this.f121596a.getPackageName());
                intent.addFlags(335544320);
                ActivityInfo activityInfoResolveActivityInfo = intent.resolveActivityInfo(this.f121596a.getPackageManager(), 65536);
                if (activityInfoResolveActivityInfo != null && !activityInfoResolveActivityInfo.exported) {
                    C31802u.m128151d("NotifyInnerClientTask", "activity is not exported : " + activityInfoResolveActivityInfo.toString());
                }
            }
            intent.putExtras(c31635p.m127714k());
            this.f121596a.startActivity(intent);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C31685d(AbstractC31808v abstractC31808v) {
        super(abstractC31808v);
    }
}
