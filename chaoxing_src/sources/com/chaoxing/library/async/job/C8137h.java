package com.chaoxing.library.async.job;

import java.util.concurrent.Executor;
import p985ud.C40500e;
import p985ud.InterfaceC40497b;
import p985ud.InterfaceC40498c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.library.async.job.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8137h implements InterfaceC40497b.a {
    /* renamed from: b */
    public <T> InterfaceC40497b<T> m31223b(InterfaceC40498c<T> callable, Executor executor) {
        return new JavaAsyncJob(callable, executor);
    }

    @Override // p985ud.InterfaceC40497b.a
    /* renamed from: a */
    public <T> InterfaceC40497b<T> mo31222a(InterfaceC40498c<T> callable) {
        return m31223b(callable, C40500e.m164888a());
    }
}
