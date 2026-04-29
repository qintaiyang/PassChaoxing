package com.hihonor.push.sdk;

import android.os.Handler;
import android.os.Message;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.hihonor.push.sdk.e0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27152e0 implements Handler.Callback {

    /* renamed from: a */
    public final /* synthetic */ ServiceConnectionC27155f0 f102250a;

    public C27152e0(ServiceConnectionC27155f0 serviceConnectionC27155f0) {
        this.f102250a = serviceConnectionC27155f0;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message == null || message.what != 1001) {
            return false;
        }
        this.f102250a.m109291a(8002003);
        return true;
    }
}
