package com.hihonor.push.sdk;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.hihonor.push.sdk.v0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27190v0<TResult> implements InterfaceC27166j0<TResult> {

    /* renamed from: a */
    public Executor f102326a;

    /* renamed from: b */
    public InterfaceC27170l0 f102327b;

    /* renamed from: c */
    public final Object f102328c = new Object();

    public C27190v0(Executor executor, InterfaceC27170l0 interfaceC27170l0) {
        this.f102327b = interfaceC27170l0;
        this.f102326a = executor;
    }

    @Override // com.hihonor.push.sdk.InterfaceC27166j0
    /* renamed from: a */
    public final void mo109296a(C27140a1<TResult> c27140a1) {
        if (!c27140a1.m109264e()) {
            c27140a1.m109263d();
            this.f102326a.execute(new RunnableC27188u0(this, c27140a1));
        }
    }
}
