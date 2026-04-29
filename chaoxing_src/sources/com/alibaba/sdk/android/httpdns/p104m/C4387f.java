package com.alibaba.sdk.android.httpdns.p104m;

import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.m.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4387f {

    /* renamed from: a */
    private final HashMap<String, Long> f9392a = new HashMap<>();

    /* renamed from: a */
    private final Object f9391a = new Object();

    /* renamed from: a */
    private final int f9390a = 300000;

    /* renamed from: a */
    public void m11690a(String str) {
        this.f9392a.remove(str);
    }

    /* renamed from: a */
    public boolean m11691a(String str) {
        Long l11 = this.f9392a.get(str);
        if (l11 != null) {
            if (System.currentTimeMillis() - l11.longValue() > this.f9390a) {
                m11690a(str);
            }
            return false;
        }
        synchronized (this.f9391a) {
            try {
                if (this.f9392a.get(str) != null) {
                    return false;
                }
                this.f9392a.put(str, Long.valueOf(System.currentTimeMillis()));
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
