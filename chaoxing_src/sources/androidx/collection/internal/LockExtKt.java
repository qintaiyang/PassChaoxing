package androidx.collection.internal;

import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nLockExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LockExt.kt\nandroidx/collection/internal/LockExtKt\n+ 2 Lock.jvm.kt\nandroidx/collection/internal/Lock\n*L\n1#1,27:1\n26#2:28\n*S KotlinDebug\n*F\n+ 1 LockExt.kt\nandroidx/collection/internal/LockExtKt\n*L\n25#1:28\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class LockExtKt {
    /* renamed from: synchronized, reason: not valid java name */
    public static final <T> T m170230synchronized(@NotNull Lock lock, @NotNull InterfaceC39199a<? extends T> block) {
        T tInvoke;
        C35645f0.m144276p(lock, "<this>");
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
