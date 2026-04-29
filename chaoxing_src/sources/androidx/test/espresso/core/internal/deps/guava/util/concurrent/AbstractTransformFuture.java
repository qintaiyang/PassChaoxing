package androidx.test.espresso.core.internal.deps.guava.util.concurrent;

import androidx.test.espresso.core.internal.deps.guava.base.Function;
import androidx.test.espresso.core.internal.deps.guava.base.Preconditions;
import androidx.test.espresso.core.internal.deps.guava.util.concurrent.FluentFuture;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import p1001uw.InterfaceFutureC40583a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
abstract class AbstractTransformFuture extends FluentFuture.TrustedFuture implements Runnable {
    Object function;
    InterfaceFutureC40583a inputFuture;

    public abstract Object doTransform(Object obj, Object obj2) throws Exception;

    public abstract void setResult(Object obj);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class TransformFuture extends AbstractTransformFuture {
        @Override // androidx.test.espresso.core.internal.deps.guava.util.concurrent.AbstractTransformFuture
        public Object doTransform(Function function, Object obj) {
            return function.apply(obj);
        }

        public TransformFuture(InterfaceFutureC40583a interfaceFutureC40583a, Function function) {
            super(interfaceFutureC40583a, function);
        }

        @Override // androidx.test.espresso.core.internal.deps.guava.util.concurrent.AbstractTransformFuture
        public void setResult(Object obj) {
            set(obj);
        }
    }

    @Override // androidx.test.espresso.core.internal.deps.guava.util.concurrent.AbstractFuture
    public final void afterDone() {
        maybePropagateCancellationTo(this.inputFuture);
        this.inputFuture = null;
        this.function = null;
    }

    @Override // androidx.test.espresso.core.internal.deps.guava.util.concurrent.AbstractFuture
    public String pendingToString() {
        String str;
        InterfaceFutureC40583a interfaceFutureC40583a = this.inputFuture;
        Object obj = this.function;
        String strPendingToString = super.pendingToString();
        if (interfaceFutureC40583a != null) {
            str = "inputFuture=[" + interfaceFutureC40583a + "], ";
        } else {
            str = "";
        }
        if (obj != null) {
            return str + "function=[" + obj + "]";
        }
        if (strPendingToString == null) {
            return null;
        }
        return str + strPendingToString;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceFutureC40583a interfaceFutureC40583a = this.inputFuture;
        Object obj = this.function;
        if ((isCancelled() | (interfaceFutureC40583a == null)) || (obj == null)) {
            return;
        }
        this.inputFuture = null;
        if (interfaceFutureC40583a.isCancelled()) {
            setFuture(interfaceFutureC40583a);
            return;
        }
        try {
            try {
                Object objDoTransform = doTransform(obj, Futures.getDone(interfaceFutureC40583a));
                this.function = null;
                setResult(objDoTransform);
            } catch (Throwable th2) {
                try {
                    Platform.restoreInterruptIfIsInterruptedException(th2);
                    setException(th2);
                } finally {
                    this.function = null;
                }
            }
        } catch (Error e11) {
            setException(e11);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (RuntimeException e12) {
            setException(e12);
        } catch (ExecutionException e13) {
            setException(e13.getCause());
        }
    }

    public AbstractTransformFuture(InterfaceFutureC40583a interfaceFutureC40583a, Object obj) {
        this.inputFuture = (InterfaceFutureC40583a) Preconditions.checkNotNull(interfaceFutureC40583a);
        this.function = Preconditions.checkNotNull(obj);
    }

    public static InterfaceFutureC40583a create(InterfaceFutureC40583a interfaceFutureC40583a, Function function, Executor executor) {
        Preconditions.checkNotNull(function);
        TransformFuture transformFuture = new TransformFuture(interfaceFutureC40583a, function);
        interfaceFutureC40583a.addListener(transformFuture, MoreExecutors.rejectionPropagatingExecutor(executor, transformFuture));
        return transformFuture;
    }
}
