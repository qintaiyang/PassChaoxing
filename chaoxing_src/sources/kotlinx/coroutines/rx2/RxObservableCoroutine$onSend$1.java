package kotlinx.coroutines.rx2;

import kotlin.C35487h2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.selects.InterfaceC37204j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39215q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public /* synthetic */ class RxObservableCoroutine$onSend$1 extends FunctionReferenceImpl implements InterfaceC39215q<RxObservableCoroutine<?>, InterfaceC37204j<?>, Object, C35487h2> {
    public static final RxObservableCoroutine$onSend$1 INSTANCE = new RxObservableCoroutine$onSend$1();

    @Override // q50.InterfaceC39215q
    public /* bridge */ /* synthetic */ C35487h2 invoke(RxObservableCoroutine<?> rxObservableCoroutine, InterfaceC37204j<?> interfaceC37204j, Object obj) {
        invoke2(rxObservableCoroutine, interfaceC37204j, obj);
        return C35487h2.f133515a;
    }

    public RxObservableCoroutine$onSend$1() {
        super(3, RxObservableCoroutine.class, "registerSelectForSend", "registerSelectForSend(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull RxObservableCoroutine<?> rxObservableCoroutine, @NotNull InterfaceC37204j<?> interfaceC37204j, @Nullable Object obj) {
        rxObservableCoroutine.m152885t0(interfaceC37204j, obj);
    }
}
