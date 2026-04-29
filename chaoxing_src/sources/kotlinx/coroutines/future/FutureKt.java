package kotlinx.coroutines.future;

import h50.C33548f;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.ExecutionException;
import java.util.function.BiFunction;
import kotlin.C35487h2;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.C36859f2;
import kotlinx.coroutines.C37095l0;
import kotlinx.coroutines.C37114p;
import kotlinx.coroutines.C37116p1;
import kotlinx.coroutines.C37241z;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.InterfaceC36798c2;
import kotlinx.coroutines.InterfaceC37110o0;
import kotlinx.coroutines.InterfaceC37222u0;
import kotlinx.coroutines.InterfaceC37233x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nFuture.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Future.kt\nkotlinx/coroutines/future/FutureKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,197:1\n1#2:198\n314#3,11:199\n*S KotlinDebug\n*F\n+ 1 Future.kt\nkotlinx/coroutines/future/FutureKt\n*L\n172#1:199,11\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FutureKt {
    /* renamed from: k */
    public static final C35487h2 m152323k(InterfaceC36798c2 interfaceC36798c2, Object obj, Throwable th2) {
        if (th2 != null) {
            cancellationExceptionM152726a = th2 instanceof CancellationException ? (CancellationException) th2 : null;
            if (cancellationExceptionM152726a == null) {
                cancellationExceptionM152726a = C37116p1.m152726a("CompletableFuture was completed exceptionally", th2);
            }
        }
        interfaceC36798c2.cancel(cancellationExceptionM152726a);
        return C35487h2.f133515a;
    }

    /* renamed from: i */
    public static /* synthetic */ CompletableFuture m152321i(InterfaceC37110o0 interfaceC37110o0, InterfaceC35450i interfaceC35450i, CoroutineStart coroutineStart, InterfaceC39214p interfaceC39214p, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC35450i = EmptyCoroutineContext.INSTANCE;
        }
        if ((i11 & 2) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        return m152320h(interfaceC37110o0, interfaceC35450i, coroutineStart, interfaceC39214p);
    }

    /* renamed from: j */
    public static final void m152322j(final InterfaceC36798c2 interfaceC36798c2, CompletableFuture<?> completableFuture) {
        completableFuture.handle((BiFunction<? super Object, Throwable, ? extends U>) new BiFunction() { // from class: kotlinx.coroutines.future.p
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return FutureKt.m152323k(interfaceC36798c2, obj, (Throwable) obj2);
            }
        });
    }

    @NotNull
    /* renamed from: c */
    public static final <T> CompletableFuture<T> m152315c(@NotNull final InterfaceC37222u0<? extends T> interfaceC37222u0) {
        final CompletableFuture<T> completableFutureM152337a = C37008n.m152337a();
        m152322j(interfaceC37222u0, completableFutureM152337a);
        interfaceC37222u0.invokeOnCompletion(new InterfaceC39210l<Throwable, C35487h2>() { // from class: kotlinx.coroutines.future.FutureKt$asCompletableFuture$1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(Throwable th2) {
                invoke2(th2);
                return C35487h2.f133515a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable Throwable th2) {
                try {
                    completableFutureM152337a.complete(interfaceC37222u0.mo153159h());
                } catch (Throwable th3) {
                    completableFutureM152337a.completeExceptionally(th3);
                }
            }
        });
        return completableFutureM152337a;
    }

    @NotNull
    /* renamed from: d */
    public static final CompletableFuture<C35487h2> m152316d(@NotNull InterfaceC36798c2 interfaceC36798c2) {
        final CompletableFuture<C35487h2> completableFutureM152337a = C37008n.m152337a();
        m152322j(interfaceC36798c2, completableFutureM152337a);
        interfaceC36798c2.invokeOnCompletion(new InterfaceC39210l<Throwable, C35487h2>() { // from class: kotlinx.coroutines.future.FutureKt$asCompletableFuture$2
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(Throwable th2) {
                invoke2(th2);
                return C35487h2.f133515a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable Throwable th2) {
                if (th2 == null) {
                    completableFutureM152337a.complete(C35487h2.f133515a);
                } else {
                    completableFutureM152337a.completeExceptionally(th2);
                }
            }
        });
        return completableFutureM152337a;
    }

    @NotNull
    /* renamed from: e */
    public static final <T> InterfaceC37222u0<T> m152317e(@NotNull CompletionStage<T> completionStage) {
        ExecutionException executionException;
        Throwable cause;
        CompletableFuture completableFuture = completionStage.toCompletableFuture();
        if (completableFuture.isDone()) {
            try {
                return C37241z.m153191a(completableFuture.get());
            } catch (Throwable th2) {
                th = th2;
                if (th instanceof ExecutionException) {
                    executionException = (ExecutionException) th;
                } else {
                    executionException = null;
                }
                if (executionException != null && (cause = executionException.getCause()) != null) {
                    th = cause;
                }
                InterfaceC37233x interfaceC37233xM153193c = C37241z.m153193c(null, 1, null);
                interfaceC37233xM153193c.mo153177a(th);
                return interfaceC37233xM153193c;
            }
        }
        final InterfaceC37233x interfaceC37233xM153193c2 = C37241z.m153193c(null, 1, null);
        final InterfaceC39214p<T, Throwable, Object> interfaceC39214p = new InterfaceC39214p<T, Throwable, Object>() { // from class: kotlinx.coroutines.future.FutureKt$asDeferred$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // q50.InterfaceC39214p
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Throwable th3) {
                return invoke2((FutureKt$asDeferred$2<T>) obj, th3);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(T t11, Throwable th3) {
                boolean zMo153177a;
                Throwable cause2;
                try {
                    if (th3 == null) {
                        zMo153177a = interfaceC37233xM153193c2.mo153178q(t11);
                    } else {
                        InterfaceC37233x<T> interfaceC37233x = interfaceC37233xM153193c2;
                        CompletionException completionExceptionM152328a = C36998d.m152327a(th3) ? C36999e.m152328a(th3) : null;
                        if (completionExceptionM152328a != null && (cause2 = completionExceptionM152328a.getCause()) != null) {
                            th3 = cause2;
                        }
                        zMo153177a = interfaceC37233x.mo153177a(th3);
                    }
                    return Boolean.valueOf(zMo153177a);
                } catch (Throwable th4) {
                    C37095l0.m152673b(EmptyCoroutineContext.INSTANCE, th4);
                    return C35487h2.f133515a;
                }
            }
        };
        completionStage.handle(new BiFunction() { // from class: kotlinx.coroutines.future.o
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return FutureKt.m152318f(interfaceC39214p, obj, (Throwable) obj2);
            }
        });
        C36859f2.m151783x(interfaceC37233xM153193c2, completableFuture);
        return interfaceC37233xM153193c2;
    }

    /* renamed from: f */
    public static final Object m152318f(InterfaceC39214p interfaceC39214p, Object obj, Throwable th2) {
        return interfaceC39214p.invoke(obj, th2);
    }

    @Nullable
    /* renamed from: g */
    public static final <T> Object m152319g(@NotNull CompletionStage<T> completionStage, @NotNull InterfaceC35446e<? super T> interfaceC35446e) throws Throwable {
        final CompletableFuture completableFuture = completionStage.toCompletableFuture();
        if (completableFuture.isDone()) {
            try {
                return completableFuture.get();
            } catch (ExecutionException e11) {
                Throwable cause = e11.getCause();
                if (cause == null) {
                    throw e11;
                }
                throw cause;
            }
        }
        C37114p c37114p = new C37114p(IntrinsicsKt__IntrinsicsJvmKt.m143537e(interfaceC35446e), 1);
        c37114p.initCancellability();
        final C37001g c37001g = new C37001g(c37114p);
        completionStage.handle(C37005k.m152334a(c37001g));
        c37114p.invokeOnCancellation(new InterfaceC39210l<Throwable, C35487h2>() { // from class: kotlinx.coroutines.future.FutureKt$await$2$1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(Throwable th2) {
                invoke2(th2);
                return C35487h2.f133515a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable Throwable th2) {
                completableFuture.cancel(false);
                c37001g.cont = null;
            }
        });
        Object result = c37114p.getResult();
        if (result == C35460b.m143544l()) {
            C33548f.m135800c(interfaceC35446e);
        }
        return result;
    }

    @NotNull
    /* renamed from: h */
    public static final <T> CompletableFuture<T> m152320h(@NotNull InterfaceC37110o0 interfaceC37110o0, @NotNull InterfaceC35450i interfaceC35450i, @NotNull CoroutineStart coroutineStart, @NotNull InterfaceC39214p<? super InterfaceC37110o0, ? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39214p) {
        if (!coroutineStart.isLazy()) {
            InterfaceC35450i interfaceC35450iM151012e = CoroutineContextKt.m151012e(interfaceC37110o0, interfaceC35450i);
            CompletableFuture<T> completableFutureM152337a = C37008n.m152337a();
            C36997c c36997c = new C36997c(interfaceC35450iM151012e, completableFutureM152337a);
            completableFutureM152337a.handle(C37005k.m152334a(c36997c));
            c36997c.start(coroutineStart, c36997c, interfaceC39214p);
            return completableFutureM152337a;
        }
        throw new IllegalArgumentException((coroutineStart + " start is not supported").toString());
    }
}
