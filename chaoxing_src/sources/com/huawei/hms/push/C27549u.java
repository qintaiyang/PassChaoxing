package com.huawei.hms.push;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import com.huawei.hms.support.log.HMSLog;
import java.net.URISyntaxException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.push.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27549u {

    /* renamed from: c */
    private static final String[] f103599c = {"url", "app", "cosa", "rp"};

    /* renamed from: a */
    private Context f103600a;

    /* renamed from: b */
    private C27543o f103601b;

    /* renamed from: a */
    public static boolean m110828a(String str) {
        for (String str2 : f103599c) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    private void m110829b() throws URISyntaxException {
        Intent uri;
        HMSLog.m112536i("PushSelfShowLog", "run into launchCosaApp");
        try {
            HMSLog.m112536i("PushSelfShowLog", "enter launchExistApp cosa, appPackageName =" + this.f103601b.m110788c() + ",and msg.intentUri is " + this.f103601b.m110798m());
            Intent intentM110739b = C27533e.m110739b(this.f103600a, this.f103601b.m110788c());
            boolean zBooleanValue = false;
            if (this.f103601b.m110798m() != null) {
                try {
                    uri = Intent.parseUri(this.f103601b.m110798m(), 0);
                    uri.setSelector(null);
                    if (uri.getClipData() == null) {
                        uri.setClipData(ClipData.newPlainText("avoid intent add read permission flags", "avoid"));
                    }
                    HMSLog.m112536i("PushSelfShowLog", "Intent.parseUri(msg.intentUri, 0), action:" + uri.getAction());
                    zBooleanValue = C27533e.m110736a(this.f103600a, this.f103601b.m110788c(), uri).booleanValue();
                    if (zBooleanValue) {
                        intentM110739b = uri;
                    }
                } catch (Exception e11) {
                    HMSLog.m112537w("PushSelfShowLog", "intentUri error." + e11.toString());
                }
            } else if (this.f103601b.m110785a() != null) {
                uri = new Intent(this.f103601b.m110785a());
                if (C27533e.m110736a(this.f103600a, this.f103601b.m110788c(), uri).booleanValue()) {
                    intentM110739b = uri;
                }
            }
            if (intentM110739b == null) {
                HMSLog.m112536i("PushSelfShowLog", "launchCosaApp,intent == null");
                return;
            }
            intentM110739b.setPackage(this.f103601b.m110788c());
            if (zBooleanValue) {
                intentM110739b.addFlags(268435456);
            } else {
                intentM110739b.setFlags(805437440);
            }
            this.f103600a.startActivity(intentM110739b);
        } catch (Exception e12) {
            HMSLog.m112534e("PushSelfShowLog", "launch Cosa App exception." + e12.toString());
        }
    }

    /* renamed from: c */
    public void m110830c() throws URISyntaxException {
        C27543o c27543o;
        HMSLog.m112531d("PushSelfShowLog", "enter launchNotify()");
        if (this.f103600a == null || (c27543o = this.f103601b) == null) {
            HMSLog.m112531d("PushSelfShowLog", "launchNotify  context or msg is null");
            return;
        }
        if ("app".equals(c27543o.m110793h())) {
            m110827a();
            return;
        }
        if ("cosa".equals(this.f103601b.m110793h())) {
            m110829b();
            return;
        }
        if ("rp".equals(this.f103601b.m110793h())) {
            HMSLog.m112537w("PushSelfShowLog", this.f103601b.m110793h() + " not support rich message.");
            return;
        }
        if ("url".equals(this.f103601b.m110793h())) {
            HMSLog.m112537w("PushSelfShowLog", this.f103601b.m110793h() + " not support URL.");
            return;
        }
        HMSLog.m112531d("PushSelfShowLog", this.f103601b.m110793h() + " is not exist in hShowType");
    }

    public C27549u(Context context, C27543o c27543o) {
        this.f103600a = context;
        this.f103601b = c27543o;
    }

    /* renamed from: a */
    private void m110827a() {
        try {
            HMSLog.m112536i("PushSelfShowLog", "enter launchApp, appPackageName =" + this.f103601b.m110788c());
            if (C27533e.m110742c(this.f103600a, this.f103601b.m110788c())) {
                m110829b();
            }
        } catch (Exception e11) {
            HMSLog.m112534e("PushSelfShowLog", "launchApp error:" + e11.toString());
        }
    }
}
