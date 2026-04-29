package kotlinx.coroutines.channels;

import h50.C33548f;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.InterfaceC35330b;
import kotlin.Result;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.C37114p;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.InterfaceC36798c2;
import kotlinx.coroutines.InterfaceC37109o;
import kotlinx.coroutines.InterfaceC37110o0;
import kotlinx.coroutines.InterfaceC37170s1;
import kotlinx.coroutines.InterfaceC37239y1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nProduce.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Produce.kt\nkotlinx/coroutines/channels/ProduceKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,151:1\n1#2:152\n314#3,11:153\n*S KotlinDebug\n*F\n+ 1 Produce.kt\nkotlinx/coroutines/channels/ProduceKt\n*L\n48#1:153,11\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ProduceKt {
    @NotNull
    /* renamed from: d */
    public static final <E> ReceiveChannel<E> m151451d(@NotNull InterfaceC37110o0 interfaceC37110o0, @NotNull InterfaceC35450i interfaceC35450i, int i11, @NotNull BufferOverflow bufferOverflow, @NotNull CoroutineStart coroutineStart, @Nullable InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l, @InterfaceC35330b @NotNull InterfaceC39214p<? super InterfaceC36823q<? super E>, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p) {
        C36822p c36822p = new C36822p(CoroutineContextKt.m151012e(interfaceC37110o0, interfaceC35450i), C36815i.m151497d(i11, bufferOverflow, null, 4, null));
        if (interfaceC39210l != null) {
            c36822p.invokeOnCompletion(interfaceC39210l);
        }
        c36822p.start(coroutineStart, c36822p, interfaceC39214p);
        return c36822p;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m151448a(@NotNull InterfaceC36823q<?> interfaceC36823q, @NotNull InterfaceC39199a<C35487h2> interfaceC39199a, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        ProduceKt$awaitClose$1 produceKt$awaitClose$1;
        if (interfaceC35446e instanceof ProduceKt$awaitClose$1) {
            produceKt$awaitClose$1 = (ProduceKt$awaitClose$1) interfaceC35446e;
            int i11 = produceKt$awaitClose$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                produceKt$awaitClose$1.label = i11 - Integer.MIN_VALUE;
            } else {
                produceKt$awaitClose$1 = new ProduceKt$awaitClose$1(interfaceC35446e);
            }
        }
        Object obj = produceKt$awaitClose$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = produceKt$awaitClose$1.label;
        try {
            if (i12 == 0) {
                C35328a1.m140697n(obj);
                if (produceKt$awaitClose$1.getContext().get(InterfaceC36798c2.f136715y0) != interfaceC36823q) {
                    throw new IllegalStateException("awaitClose() can only be invoked from the producer context");
                }
                produceKt$awaitClose$1.L$0 = interfaceC36823q;
                produceKt$awaitClose$1.L$1 = interfaceC39199a;
                produceKt$awaitClose$1.label = 1;
                final C37114p c37114p = new C37114p(IntrinsicsKt__IntrinsicsJvmKt.m143537e(produceKt$awaitClose$1), 1);
                c37114p.initCancellability();
                interfaceC36823q.mo151299m(new InterfaceC39210l<Throwable, C35487h2>() { // from class: kotlinx.coroutines.channels.ProduceKt$awaitClose$4$1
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
                        InterfaceC37109o<C35487h2> interfaceC37109o = c37114p;
                        Result.C35324a c35324a = Result.Companion;
                        interfaceC37109o.resumeWith(Result.m170506constructorimpl(C35487h2.f133515a));
                    }
                });
                Object result = c37114p.getResult();
                if (result == C35460b.m143544l()) {
                    C33548f.m135800c(produceKt$awaitClose$1);
                }
                if (result == objM143544l) {
                    return objM143544l;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC39199a = (InterfaceC39199a) produceKt$awaitClose$1.L$1;
                C35328a1.m140697n(obj);
            }
            interfaceC39199a.invoke();
            return C35487h2.f133515a;
        } catch (Throwable th2) {
            interfaceC39199a.invoke();
            throw th2;
        }
    }

    /* renamed from: b */
    public static /* synthetic */ Object m151449b(InterfaceC36823q interfaceC36823q, InterfaceC39199a interfaceC39199a, InterfaceC35446e interfaceC35446e, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC39199a = new InterfaceC39199a<C35487h2>() { // from class: kotlinx.coroutines.channels.ProduceKt$awaitClose$2
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                }

                @Override // q50.InterfaceC39199a
                public /* bridge */ /* synthetic */ C35487h2 invoke() {
                    invoke2();
                    return C35487h2.f133515a;
                }
            };
        }
        return m151448a(interfaceC36823q, interfaceC39199a, interfaceC35446e);
    }

    @InterfaceC37239y1
    @NotNull
    /* renamed from: c */
    public static final <E> ReceiveChannel<E> m151450c(@NotNull InterfaceC37110o0 interfaceC37110o0, @NotNull InterfaceC35450i interfaceC35450i, int i11, @NotNull CoroutineStart coroutineStart, @Nullable InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l, @InterfaceC35330b @NotNull InterfaceC39214p<? super InterfaceC36823q<? super E>, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p) {
        return m151451d(interfaceC37110o0, interfaceC35450i, i11, BufferOverflow.SUSPEND, coroutineStart, interfaceC39210l, interfaceC39214p);
    }

    @InterfaceC37170s1
    @NotNull
    /* renamed from: e */
    public static final <E> ReceiveChannel<E> m151452e(@NotNull InterfaceC37110o0 interfaceC37110o0, @NotNull InterfaceC35450i interfaceC35450i, int i11, @InterfaceC35330b @NotNull InterfaceC39214p<? super InterfaceC36823q<? super E>, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p) {
        return m151451d(interfaceC37110o0, interfaceC35450i, i11, BufferOverflow.SUSPEND, CoroutineStart.DEFAULT, null, interfaceC39214p);
    }

    /* renamed from: f */
    public static /* synthetic */ ReceiveChannel m151453f(InterfaceC37110o0 interfaceC37110o0, InterfaceC35450i interfaceC35450i, int i11, CoroutineStart coroutineStart, InterfaceC39210l interfaceC39210l, InterfaceC39214p interfaceC39214p, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            interfaceC35450i = EmptyCoroutineContext.INSTANCE;
        }
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        if ((i12 & 4) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        if ((i12 & 8) != 0) {
            interfaceC39210l = null;
        }
        CoroutineStart coroutineStart2 = coroutineStart;
        return m151450c(interfaceC37110o0, interfaceC35450i, i11, coroutineStart2, interfaceC39210l, interfaceC39214p);
    }

    /* renamed from: g */
    public static /* synthetic */ ReceiveChannel m151454g(InterfaceC37110o0 interfaceC37110o0, InterfaceC35450i interfaceC35450i, int i11, BufferOverflow bufferOverflow, CoroutineStart coroutineStart, InterfaceC39210l interfaceC39210l, InterfaceC39214p interfaceC39214p, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            interfaceC35450i = EmptyCoroutineContext.INSTANCE;
        }
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        if ((i12 & 4) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        if ((i12 & 8) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        if ((i12 & 16) != 0) {
            interfaceC39210l = null;
        }
        InterfaceC39210l interfaceC39210l2 = interfaceC39210l;
        return m151451d(interfaceC37110o0, interfaceC35450i, i11, bufferOverflow, coroutineStart, interfaceC39210l2, interfaceC39214p);
    }

    /* renamed from: h */
    public static /* synthetic */ ReceiveChannel m151455h(InterfaceC37110o0 interfaceC37110o0, InterfaceC35450i interfaceC35450i, int i11, InterfaceC39214p interfaceC39214p, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            interfaceC35450i = EmptyCoroutineContext.INSTANCE;
        }
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return m151452e(interfaceC37110o0, interfaceC35450i, i11, interfaceC39214p);
    }
}
