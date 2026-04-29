package com.networkbench.agent.impl.util;

import android.text.TextUtils;
import com.networkbench.agent.impl.session.screen.NBSBitmapBeansControl;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29698i {

    /* renamed from: a */
    private static final String f112202a = "tracestate";

    /* renamed from: b */
    private static final String f112203b = "ty-sid=";

    /* renamed from: c */
    private static C29698i f112204c;

    /* renamed from: d */
    private boolean f112205d = true;

    /* renamed from: a */
    public static C29698i m119798a() {
        if (f112204c == null) {
            synchronized (C29698i.class) {
                try {
                    if (f112204c == null) {
                        f112204c = new C29698i();
                    }
                } finally {
                }
            }
        }
        return f112204c;
    }

    /* renamed from: b */
    public Map<String, String> m119803b() {
        HashMap map = new HashMap();
        if (this.f112205d) {
            String strM119800d = m119800d();
            if (!C29713x.m120074c(strM119800d)) {
                map.put(f112202a, strM119800d);
            }
        }
        return map;
    }

    /* renamed from: c */
    private String m119799c() {
        return new UUID(C29682ag.m119599a().nextLong(), C29682ag.m119599a().nextLong()).toString().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
    }

    private C29698i() {
    }

    /* renamed from: d */
    private String m119800d() {
        String sessionId = NBSBitmapBeansControl.getInstance().getSessionId();
        if (!C29713x.m120074c(sessionId)) {
            sessionId = sessionId.replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
        }
        StringBuilder sb2 = new StringBuilder();
        if (TextUtils.isEmpty(sessionId)) {
            return "";
        }
        sb2.append(f112203b);
        sb2.append(sessionId);
        return sb2.toString();
    }

    /* renamed from: b */
    public boolean m119804b(String str) {
        if (C29713x.m120074c(str)) {
            return false;
        }
        Map<String, String> mapM119803b = m119798a().m119803b();
        return mapM119803b.size() > 0 && mapM119803b.containsKey(str);
    }

    /* renamed from: a */
    public String m119801a(String str) {
        if (!str.contains(",ty-sid=")) {
            return str.startsWith(f112203b) ? "" : str;
        }
        String[] strArrSplit = str.split(",ty-sid=");
        return (strArrSplit == null || strArrSplit.length <= 0) ? str : strArrSplit[0];
    }

    /* renamed from: a */
    public void m119802a(boolean z11) {
        this.f112205d = z11;
    }
}
