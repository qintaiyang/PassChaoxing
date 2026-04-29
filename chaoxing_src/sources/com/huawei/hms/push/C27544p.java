package com.huawei.hms.push;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import com.huawei.hms.support.log.HMSLog;
import java.net.URISyntaxException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.push.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27544p extends Thread {

    /* renamed from: a */
    private Context f103584a;

    /* renamed from: b */
    private C27543o f103585b;

    /* renamed from: a */
    private static Intent m110809a(Context context, C27543o c27543o) throws URISyntaxException {
        Intent uri;
        if (c27543o == null) {
            return null;
        }
        Intent intentM110739b = C27533e.m110739b(context, c27543o.m110788c());
        if (c27543o.m110798m() == null) {
            if (c27543o.m110785a() != null) {
                Intent intent = new Intent(c27543o.m110785a());
                if (C27533e.m110736a(context, c27543o.m110788c(), intent).booleanValue()) {
                    intentM110739b = intent;
                }
            }
            intentM110739b.setPackage(c27543o.m110788c());
            return intentM110739b;
        }
        try {
            uri = Intent.parseUri(c27543o.m110798m(), 0);
            uri.setSelector(null);
            if (uri.getClipData() == null) {
                uri.setClipData(ClipData.newPlainText("avoid intent add read permission flags", "avoid"));
            }
            HMSLog.m112531d("PushSelfShowLog", "Intent.parseUri(msg.intentUri, 0), action:" + uri.getAction());
        } catch (Exception e11) {
            HMSLog.m112537w("PushSelfShowLog", "intentUri error," + e11.toString());
        }
        return C27533e.m110736a(context, c27543o.m110788c(), uri).booleanValue() ? uri : intentM110739b;
    }

    /* renamed from: b */
    private boolean m110811b(Context context) {
        if ("cosa".equals(this.f103585b.m110793h())) {
            return m110810a(context);
        }
        return true;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        HMSLog.m112536i("PushSelfShowLog", "enter run()");
        try {
            if (m110811b(this.f103584a) && !m110812b(this.f103584a, this.f103585b)) {
                C27542n.m110760a(this.f103584a, this.f103585b);
            }
        } catch (Exception e11) {
            HMSLog.m112534e("PushSelfShowLog", e11.toString());
        }
    }

    public C27544p(Context context, C27543o c27543o) {
        this.f103584a = context;
        this.f103585b = c27543o;
    }

    /* renamed from: b */
    private boolean m110812b(Context context, C27543o c27543o) {
        if (!"cosa".equals(c27543o.m110793h()) || m110809a(context, c27543o) != null) {
            return false;
        }
        HMSLog.m112531d("PushSelfShowLog", "launchCosaApp,intent == null");
        return true;
    }

    /* renamed from: a */
    private boolean m110810a(Context context) {
        return C27533e.m110742c(context, this.f103585b.m110788c());
    }
}
