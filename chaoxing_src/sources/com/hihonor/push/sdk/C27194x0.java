package com.hihonor.push.sdk;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.hihonor.push.sdk.x0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27194x0<TResult> implements InterfaceC27166j0<TResult> {

    /* renamed from: a */
    public Executor f102334a;

    /* renamed from: b */
    public InterfaceC27172m0<TResult> f102335b;

    /* renamed from: c */
    public final Object f102336c = new Object();

    public C27194x0(Executor executor, InterfaceC27172m0<TResult> interfaceC27172m0) {
        this.f102335b = interfaceC27172m0;
        this.f102334a = executor;
    }

    @Override // com.hihonor.push.sdk.InterfaceC27166j0
    /* renamed from: a */
    public final void mo109296a(C27140a1<TResult> c27140a1) {
        if (c27140a1.m109264e()) {
            c27140a1.m109263d();
            this.f102334a.execute(new RunnableC27192w0(this, c27140a1));
        }
    }
}
