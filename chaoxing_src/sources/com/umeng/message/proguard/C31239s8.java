package com.umeng.message.proguard;

import android.content.IntentFilter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.s8 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31239s8 {

    /* renamed from: a */
    public C31092f4 f120235a;

    /* renamed from: b */
    public C31092f4 f120236b;

    /* renamed from: c */
    public C31092f4 f120237c;

    /* renamed from: d */
    public boolean f120238d = false;

    public C31239s8() {
        synchronized (AbstractC31095f7.class) {
            if (AbstractC31095f7.f119904b) {
                return;
            }
            try {
                AbstractC31095f7.m126727a();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
                AbstractC31236s5.m126817a().registerReceiver(AbstractC31095f7.f119906d, intentFilter);
                AbstractC31095f7.f119904b = true;
            } catch (Throwable th2) {
                C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("Screen"), AbstractC31242t0.m126822a("screen state error:" + th2.getMessage()));
            }
        }
    }
}
