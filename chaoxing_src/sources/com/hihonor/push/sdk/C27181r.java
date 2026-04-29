package com.hihonor.push.sdk;

import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.hihonor.push.sdk.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27181r implements InterfaceC27168k0<List<HonorPushDataMsg>> {

    /* renamed from: a */
    public final /* synthetic */ HonorPushCallback f102302a;

    /* renamed from: b */
    public final /* synthetic */ C27183s f102303b;

    public C27181r(C27183s c27183s, HonorPushCallback honorPushCallback) {
        this.f102303b = c27183s;
        this.f102302a = honorPushCallback;
    }

    @Override // com.hihonor.push.sdk.InterfaceC27168k0
    /* renamed from: a */
    public void mo109257a(C27140a1<List<HonorPushDataMsg>> c27140a1) {
        if (c27140a1.m109264e()) {
            C27183s c27183s = this.f102303b;
            HonorPushCallback honorPushCallback = this.f102302a;
            List<HonorPushDataMsg> listM109262c = c27140a1.m109262c();
            c27183s.getClass();
            C27143b1.m109279a(new RunnableC27185t(c27183s, honorPushCallback, listM109262c));
            return;
        }
        C27183s.m109304a(this.f102303b, this.f102302a, -1, c27140a1.m109261b().toString());
    }
}
