package com.vivo.push.p486f;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.heytap.mcssdk.constant.C27108b;
import com.vivo.push.AbstractC31808v;
import com.vivo.push.C31715m;
import com.vivo.push.C31766t;
import com.vivo.push.model.InsideNotificationItem;
import com.vivo.push.model.UPSNotificationMessage;
import com.vivo.push.p481b.C31635p;
import com.vivo.push.p481b.C31643x;
import com.vivo.push.restructure.C31723a;
import com.vivo.push.util.C31802u;
import com.vivo.push.util.C31803v;
import com.vivo.push.util.NotifyAdapterUtil;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.f.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31686e extends AbstractC31673aa {
    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static Intent m127808b(Intent intent, Map<String, String> map) {
        if (map != null && map.entrySet() != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry != null && entry.getKey() != null) {
                    intent.putExtra(entry.getKey(), entry.getValue());
                }
            }
        }
        return intent;
    }

    public C31686e(AbstractC31808v abstractC31808v) {
        super(abstractC31808v);
    }

    @Override // com.vivo.push.AbstractRunnableC31762s
    /* renamed from: a */
    public final void mo127793a(AbstractC31808v abstractC31808v) throws URISyntaxException {
        Intent uri;
        String str;
        C31635p c31635p = (C31635p) abstractC31808v;
        InsideNotificationItem insideNotificationItemM127709f = c31635p.m127709f();
        if (insideNotificationItemM127709f == null) {
            C31802u.m128151d("NotifyOpenClientTask", "current notification item is null");
            return;
        }
        UPSNotificationMessage uPSNotificationMessageM128154a = C31803v.m128154a(insideNotificationItemM127709f);
        boolean zEquals = this.f121596a.getPackageName().equals(c31635p.m127706d());
        if (zEquals) {
            NotifyAdapterUtil.cancelNotify(this.f121596a);
        }
        if (zEquals) {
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
            C31802u.m128151d("NotifyOpenClientTask", "notification is clicked by skip type[" + uPSNotificationMessageM128154a.getSkipType() + "]");
            int skipType = uPSNotificationMessageM128154a.getSkipType();
            if (skipType == 1) {
                new Thread(new RunnableC31687f(this, this.f121596a, uPSNotificationMessageM128154a.getParams())).start();
                m127807a(uPSNotificationMessageM128154a);
                return;
            }
            if (skipType == 2) {
                String skipContent = uPSNotificationMessageM128154a.getSkipContent();
                if (!skipContent.startsWith("http://") && !skipContent.startsWith("https://")) {
                    C31802u.m128134a("NotifyOpenClientTask", "url not legal");
                } else {
                    Uri uri2 = Uri.parse(skipContent);
                    Intent intent = new Intent("android.intent.action.VIEW", uri2);
                    intent.setFlags(268435456);
                    m127808b(intent, uPSNotificationMessageM128154a.getParams());
                    try {
                        this.f121596a.startActivity(intent);
                    } catch (Exception unused) {
                        C31802u.m128134a("NotifyOpenClientTask", "startActivity error : ".concat(String.valueOf(uri2)));
                    }
                }
                m127807a(uPSNotificationMessageM128154a);
                return;
            }
            if (skipType == 3) {
                m127807a(uPSNotificationMessageM128154a);
                return;
            }
            if (skipType != 4) {
                C31802u.m128134a("NotifyOpenClientTask", "illegitmacy skip type error : " + uPSNotificationMessageM128154a.getSkipType());
                return;
            }
            String skipContent2 = uPSNotificationMessageM128154a.getSkipContent();
            try {
                uri = Intent.parseUri(skipContent2, 1);
                str = uri.getPackage();
            } catch (Exception e11) {
                C31802u.m128135a("NotifyOpenClientTask", "open activity error : ".concat(String.valueOf(skipContent2)), e11);
            }
            if (!TextUtils.isEmpty(str) && !this.f121596a.getPackageName().equals(str)) {
                C31802u.m128134a("NotifyOpenClientTask", "open activity error : local pkgName is " + this.f121596a.getPackageName() + "; but remote pkgName is " + uri.getPackage());
                return;
            }
            String packageName = uri.getComponent() == null ? null : uri.getComponent().getPackageName();
            if (!TextUtils.isEmpty(packageName) && !this.f121596a.getPackageName().equals(packageName)) {
                C31802u.m128134a("NotifyOpenClientTask", "open activity component error : local pkgName is " + this.f121596a.getPackageName() + "; but remote pkgName is " + uri.getPackage());
                return;
            }
            uri.setSelector(null);
            uri.setPackage(this.f121596a.getPackageName());
            uri.addFlags(335544320);
            m127808b(uri, uPSNotificationMessageM128154a.getParams());
            ActivityInfo activityInfoResolveActivityInfo = uri.resolveActivityInfo(this.f121596a.getPackageManager(), 65536);
            if (activityInfoResolveActivityInfo != null && !activityInfoResolveActivityInfo.exported) {
                C31802u.m128134a("NotifyOpenClientTask", "activity is not exported : " + activityInfoResolveActivityInfo.toString());
                return;
            } else {
                this.f121596a.startActivity(uri);
                m127807a(uPSNotificationMessageM128154a);
                return;
            }
        }
        C31802u.m128134a("NotifyOpenClientTask", "notify is " + uPSNotificationMessageM128154a + " ; isMatch is " + zEquals);
    }

    /* renamed from: a */
    private void m127807a(UPSNotificationMessage uPSNotificationMessage) {
        C31766t.m128012c(new RunnableC31688g(this, uPSNotificationMessage));
    }
}
