package com.hihonor.push.sdk;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.hihonor.push.sdk.t0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27186t0<TResult> implements InterfaceC27166j0<TResult> {

    /* renamed from: a */
    public Executor f102316a;

    /* renamed from: b */
    public InterfaceC27168k0<TResult> f102317b;

    /* renamed from: c */
    public final Object f102318c = new Object();

    @Override // com.hihonor.push.sdk.InterfaceC27166j0
    /* renamed from: a */
    public final void mo109296a(C27140a1<TResult> c27140a1) {
        this.f102316a.execute(new RunnableC27184s0(this, c27140a1));
    }

    public C27186t0(Executor executor, InterfaceC27168k0<TResult> interfaceC27168k0) {
        this.f102317b = interfaceC27168k0;
        this.f102316a = executor;
    }
}
