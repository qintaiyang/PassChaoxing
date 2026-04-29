package kotlinx.coroutines.channels;

import kotlin.C35487h2;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35330b;
import kotlin.InterfaceC35700o;
import kotlin.coroutines.AbstractC35442a;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.AbstractC36777a;
import kotlinx.coroutines.C36829d1;
import kotlinx.coroutines.C37115p0;
import kotlinx.coroutines.C37223u1;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.InterfaceC37090k0;
import kotlinx.coroutines.InterfaceC37110o0;
import kotlinx.coroutines.InterfaceC37127r2;
import kotlinx.coroutines.JobSupport;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nBroadcast.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Broadcast.kt\nkotlinx/coroutines/channels/BroadcastKt\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,202:1\n48#2,4:203\n*S KotlinDebug\n*F\n+ 1 Broadcast.kt\nkotlinx/coroutines/channels/BroadcastKt\n*L\n51#1:203,4\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class BroadcastKt {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 Broadcast.kt\nkotlinx/coroutines/channels/BroadcastKt\n*L\n1#1,110:1\n51#2:111\n*E\n"})
    /* renamed from: kotlinx.coroutines.channels.BroadcastKt$a */
    public static final class C36802a extends AbstractC35442a implements InterfaceC37090k0 {
        public C36802a(InterfaceC37090k0.b bVar) {
            super(bVar);
        }

        @Override // kotlinx.coroutines.InterfaceC37090k0
        /* renamed from: v */
        public void mo151102v(@NotNull InterfaceC35450i interfaceC35450i, @NotNull Throwable th2) {
        }
    }

    @InterfaceC35700o(level = DeprecationLevel.WARNING, message = "BroadcastChannel is deprecated in the favour of SharedFlow and is no longer supported")
    @InterfaceC37127r2
    @NotNull
    /* renamed from: b */
    public static final <E> InterfaceC36810d<E> m151196b(@NotNull final ReceiveChannel<? extends E> receiveChannel, int i11, @NotNull CoroutineStart coroutineStart) {
        return m151197c(C37115p0.m152725m(C37115p0.m152725m(C37223u1.f137569a, C36829d1.m151625g()), new C36802a(InterfaceC37090k0.f137284x0)), null, i11, coroutineStart, new InterfaceC39210l<Throwable, C35487h2>() { // from class: kotlinx.coroutines.channels.BroadcastKt$broadcast$1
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
                C36818l.m151561b(receiveChannel, th2);
            }
        }, new BroadcastKt$broadcast$2(receiveChannel, null), 1, null);
    }

    /* renamed from: c */
    public static /* synthetic */ InterfaceC36810d m151197c(InterfaceC37110o0 interfaceC37110o0, InterfaceC35450i interfaceC35450i, int i11, CoroutineStart coroutineStart, InterfaceC39210l interfaceC39210l, InterfaceC39214p interfaceC39214p, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            interfaceC35450i = EmptyCoroutineContext.INSTANCE;
        }
        if ((i12 & 2) != 0) {
            i11 = 1;
        }
        if ((i12 & 4) != 0) {
            coroutineStart = CoroutineStart.LAZY;
        }
        if ((i12 & 8) != 0) {
            interfaceC39210l = null;
        }
        CoroutineStart coroutineStart2 = coroutineStart;
        return m151195a(interfaceC37110o0, interfaceC35450i, i11, coroutineStart2, interfaceC39210l, interfaceC39214p);
    }

    /* renamed from: d */
    public static /* synthetic */ InterfaceC36810d m151198d(ReceiveChannel receiveChannel, int i11, CoroutineStart coroutineStart, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 1;
        }
        if ((i12 & 2) != 0) {
            coroutineStart = CoroutineStart.LAZY;
        }
        return m151196b(receiveChannel, i11, coroutineStart);
    }

    @InterfaceC35700o(level = DeprecationLevel.WARNING, message = "BroadcastChannel is deprecated in the favour of SharedFlow and is no longer supported")
    @InterfaceC37127r2
    @NotNull
    /* renamed from: a */
    public static final <E> InterfaceC36810d<E> m151195a(@NotNull InterfaceC37110o0 interfaceC37110o0, @NotNull InterfaceC35450i interfaceC35450i, int i11, @NotNull CoroutineStart coroutineStart, @Nullable InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l, @InterfaceC35330b @NotNull InterfaceC39214p<? super InterfaceC36823q<? super E>, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p) {
        C36812f c36812f;
        InterfaceC35450i interfaceC35450iM151012e = CoroutineContextKt.m151012e(interfaceC37110o0, interfaceC35450i);
        InterfaceC36810d interfaceC36810dM151481a = C36811e.m151481a(i11);
        if (coroutineStart.isLazy()) {
            c36812f = new C36821o(interfaceC35450iM151012e, interfaceC36810dM151481a, interfaceC39214p);
        } else {
            c36812f = new C36812f(interfaceC35450iM151012e, interfaceC36810dM151481a, true);
        }
        if (interfaceC39210l != null) {
            ((JobSupport) c36812f).invokeOnCompletion(interfaceC39210l);
        }
        ((AbstractC36777a) c36812f).start(coroutineStart, c36812f, interfaceC39214p);
        return (InterfaceC36810d<E>) c36812f;
    }
}
