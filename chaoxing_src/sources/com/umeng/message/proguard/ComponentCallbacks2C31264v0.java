package com.umeng.message.proguard;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.v0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class ComponentCallbacks2C31264v0 implements ComponentCallbacks2 {

    /* renamed from: a */
    public final /* synthetic */ C31265v1 f120287a;

    public ComponentCallbacks2C31264v0(C31265v1 c31265v1) {
        this.f120287a = c31265v1;
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i11) {
        if (i11 == 20) {
            C31265v1 c31265v1 = this.f120287a;
            if (c31265v1.f120290b) {
                c31265v1.f120290b = false;
                c31265v1.f120293e = 0L;
                System.currentTimeMillis();
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }
}
