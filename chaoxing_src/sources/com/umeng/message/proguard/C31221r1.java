package com.umeng.message.proguard;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.r1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31221r1 extends BroadcastReceiver {

    /* renamed from: a */
    public final AtomicBoolean f120197a;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        if ("android.intent.action.SCREEN_ON".equals(intent.getAction())) {
            this.f120197a.set(true);
        } else if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
            this.f120197a.set(false);
        }
    }

    public C31221r1(AtomicBoolean atomicBoolean) {
        this.f120197a = atomicBoolean;
    }
}
