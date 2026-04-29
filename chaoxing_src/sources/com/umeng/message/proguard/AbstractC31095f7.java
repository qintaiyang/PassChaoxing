package com.umeng.message.proguard;

import android.os.PowerManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.f7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC31095f7 {

    /* renamed from: a */
    public static final AtomicBoolean f119903a;

    /* renamed from: b */
    public static volatile boolean f119904b;

    /* renamed from: c */
    public static long f119905c;

    /* renamed from: d */
    public static final C31221r1 f119906d;

    static {
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        f119903a = atomicBoolean;
        f119906d = new C31221r1(atomicBoolean);
    }

    /* renamed from: a */
    public static void m126727a() {
        try {
            PowerManager powerManager = (PowerManager) AbstractC31236s5.m126817a().getSystemService("power");
            if (powerManager != null) {
                f119903a.set(powerManager.isInteractive());
            }
        } catch (Throwable th2) {
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("Screen"), AbstractC31242t0.m126822a("screen on state error:", th2.getMessage()));
        }
    }
}
