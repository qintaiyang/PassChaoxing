package com.alibaba.sdk.android.httpdns.p071m;

import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.m.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3861f {

    /* renamed from: a */
    private final HashMap<String, Long> f7665a = new HashMap<>();

    /* renamed from: a */
    private final Object f7664a = new Object();

    /* renamed from: a */
    private final int f7663a = 300000;

    /* renamed from: a */
    public void m8408a(String str) {
        this.f7665a.remove(str);
    }

    /* renamed from: a */
    public boolean m8409a(String str) {
        Long l9 = this.f7665a.get(str);
        if (l9 != null) {
            if (System.currentTimeMillis() - l9.longValue() > this.f7663a) {
                m8408a(str);
            }
            return false;
        }
        synchronized (this.f7664a) {
            try {
                if (this.f7665a.get(str) != null) {
                    return false;
                }
                this.f7665a.put(str, Long.valueOf(System.currentTimeMillis()));
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
