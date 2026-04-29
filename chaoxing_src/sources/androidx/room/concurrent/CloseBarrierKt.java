package androidx.room.concurrent;

import kotlin.C35487h2;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class CloseBarrierKt {
    public static final void ifNotClosed(@NotNull CloseBarrier closeBarrier, @NotNull InterfaceC39199a<C35487h2> action) {
        C35645f0.m144276p(closeBarrier, "<this>");
        C35645f0.m144276p(action, "action");
        if (closeBarrier.block$room_runtime_release()) {
            try {
                action.invoke();
            } finally {
                C35639c0.m144233d(1);
                closeBarrier.unblock$room_runtime_release();
                C35639c0.m144232c(1);
            }
        }
    }
}
