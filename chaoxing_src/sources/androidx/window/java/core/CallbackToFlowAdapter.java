package androidx.window.java.core;

import androidx.annotation.GuardedBy;
import androidx.core.util.Consumer;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.C35487h2;
import kotlin.jvm.internal.C35645f0;
import kotlinx.coroutines.C37084j;
import kotlinx.coroutines.C37115p0;
import kotlinx.coroutines.C37126r1;
import kotlinx.coroutines.InterfaceC36798c2;
import kotlinx.coroutines.flow.InterfaceC36951e;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class CallbackToFlowAdapter {

    @NotNull
    private final ReentrantLock globalLock = new ReentrantLock();

    @GuardedBy("globalLock")
    @NotNull
    private final Map<Consumer<?>, InterfaceC36798c2> consumerToJobMap = new LinkedHashMap();

    public final <T> void connect(@NotNull Executor executor, @NotNull Consumer<T> consumer, @NotNull InterfaceC36951e<? extends T> flow) {
        C35645f0.m144276p(executor, "executor");
        C35645f0.m144276p(consumer, "consumer");
        C35645f0.m144276p(flow, "flow");
        ReentrantLock reentrantLock = this.globalLock;
        reentrantLock.lock();
        try {
            if (this.consumerToJobMap.get(consumer) == null) {
                this.consumerToJobMap.put(consumer, C37084j.m152652f(C37115p0.m152713a(C37126r1.m152753c(executor)), null, null, new CallbackToFlowAdapter$connect$1$1(flow, consumer, null), 3, null));
            }
            C35487h2 c35487h2 = C35487h2.f133515a;
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final void disconnect(@NotNull Consumer<?> consumer) {
        C35645f0.m144276p(consumer, "consumer");
        ReentrantLock reentrantLock = this.globalLock;
        reentrantLock.lock();
        try {
            InterfaceC36798c2 interfaceC36798c2 = this.consumerToJobMap.get(consumer);
            if (interfaceC36798c2 != null) {
                InterfaceC36798c2.a.m151162b(interfaceC36798c2, null, 1, null);
            }
            this.consumerToJobMap.remove(consumer);
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }
}
