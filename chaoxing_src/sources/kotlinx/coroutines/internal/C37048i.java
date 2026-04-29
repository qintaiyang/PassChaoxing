package kotlinx.coroutines.internal;

import java.util.Collection;
import java.util.ServiceLoader;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlinx.coroutines.InterfaceC37090k0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nCoroutineExceptionHandlerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandlerImpl.kt\nkotlinx/coroutines/internal/CoroutineExceptionHandlerImplKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,50:1\n1#2:51\n*E\n"})
/* renamed from: kotlinx.coroutines.internal.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37048i {

    /* renamed from: a */
    @NotNull
    public static final Collection<InterfaceC37090k0> f137206a = SequencesKt___SequencesKt.m149335I3(SequencesKt__SequencesKt.m149283j(ServiceLoader.load(InterfaceC37090k0.class, InterfaceC37090k0.class.getClassLoader()).iterator()));

    /* renamed from: a */
    public static final void m152489a(@NotNull InterfaceC37090k0 interfaceC37090k0) {
        if (!f137206a.contains(interfaceC37090k0)) {
            throw new IllegalStateException("Exception handler was not found via a ServiceLoader");
        }
    }

    @NotNull
    /* renamed from: b */
    public static final Collection<InterfaceC37090k0> m152490b() {
        return f137206a;
    }

    /* renamed from: c */
    public static final void m152491c(@NotNull Throwable th2) {
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th2);
    }
}
