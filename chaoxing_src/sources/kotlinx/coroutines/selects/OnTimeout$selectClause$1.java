package kotlinx.coroutines.selects;

import kotlin.C35487h2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39215q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public /* synthetic */ class OnTimeout$selectClause$1 extends FunctionReferenceImpl implements InterfaceC39215q<OnTimeout, InterfaceC37204j<?>, Object, C35487h2> {
    public static final OnTimeout$selectClause$1 INSTANCE = new OnTimeout$selectClause$1();

    @Override // q50.InterfaceC39215q
    public /* bridge */ /* synthetic */ C35487h2 invoke(OnTimeout onTimeout, InterfaceC37204j<?> interfaceC37204j, Object obj) {
        invoke2(onTimeout, interfaceC37204j, obj);
        return C35487h2.f133515a;
    }

    public OnTimeout$selectClause$1() {
        super(3, OnTimeout.class, "register", "register(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull OnTimeout onTimeout, @NotNull InterfaceC37204j<?> interfaceC37204j, @Nullable Object obj) {
        onTimeout.m153011d(interfaceC37204j, obj);
    }
}
