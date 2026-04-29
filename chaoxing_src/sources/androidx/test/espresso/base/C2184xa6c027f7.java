package androidx.test.espresso.base;

import androidx.camera.view.C0959k;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: androidx.test.espresso.base.AsyncTaskPoolMonitor$IdleMonitor$1$$ExternalSyntheticBackportWithForwarding0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final /* synthetic */ class C2184xa6c027f7 {
    /* renamed from: m */
    public static /* synthetic */ boolean m2166m(AtomicReference atomicReference, Object obj, Object obj2) {
        while (!C0959k.m1530a(atomicReference, obj, obj2)) {
            if (atomicReference.get() != obj) {
                return false;
            }
        }
        return true;
    }
}
