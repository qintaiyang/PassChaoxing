package com.umeng.message.proguard;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.util.Log;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.c4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class ComponentCallbacks2C31059c4 implements ComponentCallbacks2 {

    /* renamed from: a */
    public final /* synthetic */ C31063c8 f119837a;

    public ComponentCallbacks2C31059c4(C31063c8 c31063c8) {
        this.f119837a = c31063c8;
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i11) {
        try {
            if (i11 == 20) {
                C31063c8 c31063c8 = this.f119837a;
                if (c31063c8.f119842b) {
                    c31063c8.f119842b = false;
                    C31061c6 c31061c6 = c31063c8.f119844d;
                    if (c31061c6 != null && !c31061c6.f119839a.isEmpty()) {
                        Iterator it = c31061c6.f119839a.iterator();
                        while (it.hasNext()) {
                            ((AbstractC31062c7) it.next()).mo126689b();
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (i11 == 40) {
                C31063c8 c31063c82 = this.f119837a;
                if (c31063c82.f119842b) {
                    c31063c82.f119842b = false;
                    C31061c6 c31061c62 = c31063c82.f119844d;
                    if (c31061c62 != null && !c31061c62.f119839a.isEmpty()) {
                        Iterator it2 = c31061c62.f119839a.iterator();
                        while (it2.hasNext()) {
                            ((AbstractC31062c7) it2.next()).mo126689b();
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("AppLC"), AbstractC31242t0.m126822a(Log.getStackTraceString(th2)));
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }
}
