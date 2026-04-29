package kotlinx.coroutines.reactive;

import h50.InterfaceC33554l;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public /* synthetic */ class FlowSubscription$createInitialContinuation$1$1 extends FunctionReferenceImpl implements InterfaceC39210l<InterfaceC35446e<? super C35487h2>, Object>, InterfaceC33554l {
    public FlowSubscription$createInitialContinuation$1$1(Object obj) {
        super(1, obj, FlowSubscription.class, "flowProcessing", "flowProcessing(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // q50.InterfaceC39210l
    @Nullable
    public final Object invoke(@NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((FlowSubscription) this.receiver).m152788q0(interfaceC35446e);
    }
}
