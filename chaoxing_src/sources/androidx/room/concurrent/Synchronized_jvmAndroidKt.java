package androidx.room.concurrent;

import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class Synchronized_jvmAndroidKt {
    /* renamed from: synchronized, reason: not valid java name */
    public static final <T> T m170248synchronized(@NotNull Object lock, @NotNull InterfaceC39199a<? extends T> block) {
        T tInvoke;
        C35645f0.m144276p(lock, "lock");
        C35645f0.m144276p(block, "block");
        synchronized (lock) {
            try {
                tInvoke = block.invoke();
                C35639c0.m144233d(1);
            } catch (Throwable th2) {
                C35639c0.m144233d(1);
                C35639c0.m144232c(1);
                throw th2;
            }
        }
        C35639c0.m144232c(1);
        return tInvoke;
    }
}
