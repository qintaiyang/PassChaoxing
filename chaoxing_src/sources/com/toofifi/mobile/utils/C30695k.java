package com.toofifi.mobile.utils;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.utils.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C30695k {

    /* renamed from: a */
    public ExecutorService f117363a;

    /* renamed from: b */
    public int f117364b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.utils.k$b */
    public interface b {

        /* renamed from: a */
        public static final C30695k f117365a = new C30695k();
    }

    public C30695k() {
        int iAvailableProcessors = (Runtime.getRuntime().availableProcessors() * 2) + 1;
        this.f117364b = iAvailableProcessors;
        this.f117363a = Executors.newFixedThreadPool(iAvailableProcessors);
    }

    /* renamed from: a */
    public static C30695k m124499a() {
        return b.f117365a;
    }

    /* renamed from: b */
    public void m124500b(Runnable runnable) {
        if (this.f117363a == null) {
            this.f117363a = Executors.newFixedThreadPool(this.f117364b);
        }
        this.f117363a.execute(runnable);
    }
}
