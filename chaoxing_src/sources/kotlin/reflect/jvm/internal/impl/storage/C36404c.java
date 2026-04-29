package kotlin.reflect.jvm.internal.impl.storage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.C35487h2;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.storage.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36404c extends C36405d {

    /* renamed from: c */
    @NotNull
    public final Runnable f135978c;

    /* renamed from: d */
    @NotNull
    public final InterfaceC39210l<InterruptedException, C35487h2> f135979d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C36404c(@NotNull Lock lock, @NotNull Runnable checkCancelled, @NotNull InterfaceC39210l<? super InterruptedException, C35487h2> interruptedExceptionHandler) {
        super(lock);
        C35645f0.m144276p(lock, "lock");
        C35645f0.m144276p(checkCancelled, "checkCancelled");
        C35645f0.m144276p(interruptedExceptionHandler, "interruptedExceptionHandler");
        this.f135978c = checkCancelled;
        this.f135979d = interruptedExceptionHandler;
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.C36405d, kotlin.reflect.jvm.internal.impl.storage.InterfaceC36411j
    public void lock() {
        while (!m148592a().tryLock(50L, TimeUnit.MILLISECONDS)) {
            try {
                this.f135978c.run();
            } catch (InterruptedException e11) {
                this.f135979d.invoke(e11);
                return;
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C36404c(@NotNull Runnable checkCancelled, @NotNull InterfaceC39210l<? super InterruptedException, C35487h2> interruptedExceptionHandler) {
        this(new ReentrantLock(), checkCancelled, interruptedExceptionHandler);
        C35645f0.m144276p(checkCancelled, "checkCancelled");
        C35645f0.m144276p(interruptedExceptionHandler, "interruptedExceptionHandler");
    }
}
