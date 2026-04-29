package com.hihonor.push.sdk;

import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.hihonor.push.sdk.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27138a implements InterfaceC27168k0<HonorPushDataMsg> {

    /* renamed from: a */
    public final /* synthetic */ HonorMessageService f102231a;

    public C27138a(HonorMessageService honorMessageService) {
        this.f102231a = honorMessageService;
    }

    @Override // com.hihonor.push.sdk.InterfaceC27168k0
    /* renamed from: a */
    public void mo109257a(C27140a1<HonorPushDataMsg> c27140a1) {
        if (c27140a1.m109264e()) {
            HonorPushDataMsg honorPushDataMsgM109262c = c27140a1.m109262c();
            if (honorPushDataMsgM109262c != null) {
                Log.i("HonorMessageService", "onMessageReceived. msgId is " + honorPushDataMsgM109262c.getMsgId());
                this.f102231a.onMessageReceived(honorPushDataMsgM109262c);
                return;
            }
            Log.i("HonorMessageService", "parse remote data failed.");
            return;
        }
        c27140a1.m109261b();
    }
}
