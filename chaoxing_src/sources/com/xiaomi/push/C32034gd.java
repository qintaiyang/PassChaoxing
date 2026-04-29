package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.service.C32172az;
import com.xiaomi.push.service.C32175ba;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.gd */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32034gd {

    /* renamed from: a */
    private static volatile C32034gd f122873a;

    /* renamed from: a */
    private final Context f122874a;

    /* renamed from: a */
    private Map<String, InterfaceC32035ge> f122875a = new HashMap();

    /* renamed from: a */
    public static C32034gd m129842a(Context context) {
        if (context == null) {
            AbstractC31818b.m128241d("[TinyDataManager]:mContext is null, TinyDataManager.getInstance(Context) failed.");
            return null;
        }
        if (f122873a == null) {
            synchronized (C32034gd.class) {
                try {
                    if (f122873a == null) {
                        f122873a = new C32034gd(context);
                    }
                } finally {
                }
            }
        }
        return f122873a;
    }

    private C32034gd(Context context) {
        this.f122874a = context;
    }

    /* renamed from: a */
    public void m129845a(InterfaceC32035ge interfaceC32035ge, String str) {
        if (interfaceC32035ge == null) {
            AbstractC31818b.m128241d("[TinyDataManager]: please do not add null mUploader to TinyDataManager.");
        } else if (TextUtils.isEmpty(str)) {
            AbstractC31818b.m128241d("[TinyDataManager]: can not add a provider from unkown resource.");
        } else {
            m129844a().put(str, interfaceC32035ge);
        }
    }

    /* renamed from: a */
    public InterfaceC32035ge m129843a() {
        InterfaceC32035ge interfaceC32035ge = this.f122875a.get("UPLOADER_PUSH_CHANNEL");
        if (interfaceC32035ge != null) {
            return interfaceC32035ge;
        }
        InterfaceC32035ge interfaceC32035ge2 = this.f122875a.get("UPLOADER_HTTP");
        if (interfaceC32035ge2 != null) {
            return interfaceC32035ge2;
        }
        return null;
    }

    /* renamed from: a */
    public Map<String, InterfaceC32035ge> m129844a() {
        return this.f122875a;
    }

    /* renamed from: a */
    public boolean m129846a(C32040gj c32040gj, String str) {
        if (TextUtils.isEmpty(str)) {
            AbstractC31818b.m128227a("pkgName is null or empty, upload ClientUploadDataItem failed.");
            return false;
        }
        if (C32172az.m130925a(c32040gj, false)) {
            return false;
        }
        if (TextUtils.isEmpty(c32040gj.m129882d())) {
            c32040gj.m129887f(C32172az.m130922a());
        }
        c32040gj.m129889g(str);
        C32175ba.m130935a(this.f122874a, c32040gj);
        return true;
    }
}
