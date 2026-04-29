package androidx.test.espresso.core.internal.deps.guava.util.concurrent;

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final class OverflowAvoidingLockSupport {
    public static void parkNanos(Object obj, long j11) {
        LockSupport.parkNanos(obj, Math.min(j11, 2147483647999999999L));
    }
}
