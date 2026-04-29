package com.huawei.hms.framework.network.grs.local.model;

import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.framework.network.grs.local.model.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27397a {

    /* renamed from: a */
    private String f103166a;

    /* renamed from: b */
    private final Map<String, C27399c> f103167b = new ConcurrentHashMap(16);

    /* renamed from: a */
    public C27399c m110079a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return this.f103167b.get(str);
        }
        Logger.m109882w("ApplicationBean", "In getServing(String serviceName), the serviceName is Empty or null");
        return null;
    }

    /* renamed from: a */
    public String m110080a() {
        return this.f103166a;
    }

    /* renamed from: b */
    public void m110083b(String str) {
        this.f103166a = str;
    }

    /* renamed from: a */
    public void m110081a(long j11) {
    }

    /* renamed from: a */
    public void m110082a(String str, C27399c c27399c) {
        if (TextUtils.isEmpty(str) || c27399c == null) {
            return;
        }
        this.f103167b.put(str, c27399c);
    }
}
