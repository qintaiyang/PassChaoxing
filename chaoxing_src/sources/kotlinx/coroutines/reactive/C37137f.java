package kotlinx.coroutines.reactive;

import java.util.ServiceLoader;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlinx.coroutines.C36829d1;
import kotlinx.coroutines.flow.InterfaceC36951e;
import org.jetbrains.annotations.NotNull;
import org.reactivestreams.Publisher;
import p50.InterfaceC38926k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nReactiveFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReactiveFlow.kt\nkotlinx/coroutines/reactive/ReactiveFlowKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,273:1\n12990#2,3:274\n37#3,2:277\n*S KotlinDebug\n*F\n+ 1 ReactiveFlow.kt\nkotlinx/coroutines/reactive/ReactiveFlowKt\n*L\n169#1:274,3\n166#1:277,2\n*E\n"})
/* renamed from: kotlinx.coroutines.reactive.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37137f {

    /* renamed from: a */
    @NotNull
    public static final InterfaceC37132a[] f137361a = (InterfaceC37132a[]) SequencesKt___SequencesKt.m149335I3(SequencesKt__SequencesKt.m149283j(ServiceLoader.load(InterfaceC37132a.class, InterfaceC37132a.class.getClassLoader()).iterator())).toArray(new InterfaceC37132a[0]);

    @InterfaceC38926k
    @NotNull
    /* renamed from: b */
    public static final <T> Publisher<T> m152826b(@NotNull InterfaceC36951e<? extends T> interfaceC36951e) {
        return m152828d(interfaceC36951e, null, 1, null);
    }

    @NotNull
    /* renamed from: a */
    public static final <T> InterfaceC36951e<T> m152825a(@NotNull Publisher<T> publisher) {
        return new PublisherAsFlow(publisher, null, 0, null, 14, null);
    }

    @InterfaceC38926k
    @NotNull
    /* renamed from: c */
    public static final <T> Publisher<T> m152827c(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC35450i interfaceC35450i) {
        return new C37133b(interfaceC36951e, C36829d1.m151625g().plus(interfaceC35450i));
    }

    /* renamed from: d */
    public static /* synthetic */ Publisher m152828d(InterfaceC36951e interfaceC36951e, InterfaceC35450i interfaceC35450i, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC35450i = EmptyCoroutineContext.INSTANCE;
        }
        return m152827c(interfaceC36951e, interfaceC35450i);
    }

    @NotNull
    /* renamed from: e */
    public static final <T> Publisher<T> m152829e(@NotNull Publisher<T> publisher, @NotNull InterfaceC35450i interfaceC35450i) {
        for (InterfaceC37132a interfaceC37132a : f137361a) {
            publisher = interfaceC37132a.m152818a(publisher, interfaceC35450i);
        }
        return publisher;
    }
}
