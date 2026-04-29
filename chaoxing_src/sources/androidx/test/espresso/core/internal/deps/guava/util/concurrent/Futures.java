package androidx.test.espresso.core.internal.deps.guava.util.concurrent;

import androidx.test.espresso.core.internal.deps.guava.base.Function;
import androidx.test.espresso.core.internal.deps.guava.base.Preconditions;
import androidx.test.espresso.core.internal.deps.guava.util.concurrent.ImmediateFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import p1001uw.InterfaceFutureC40583a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class Futures extends GwtFuturesCatchingSpecialization {
    public static InterfaceFutureC40583a immediateFuture(Object obj) {
        return obj == null ? ImmediateFuture.NULL : new ImmediateFuture(obj);
    }

    public static Object getDone(Future future) throws ExecutionException {
        Preconditions.checkState(future.isDone(), "Future was expected to be done: %s", future);
        return Uninterruptibles.getUninterruptibly(future);
    }

    public static InterfaceFutureC40583a immediateFailedFuture(Throwable th2) {
        Preconditions.checkNotNull(th2);
        return new ImmediateFuture.ImmediateFailedFuture(th2);
    }

    public static InterfaceFutureC40583a transform(InterfaceFutureC40583a interfaceFutureC40583a, Function function, Executor executor) {
        return AbstractTransformFuture.create(interfaceFutureC40583a, function, executor);
    }
}
