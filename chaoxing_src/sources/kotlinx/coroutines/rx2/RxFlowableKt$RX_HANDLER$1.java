package kotlinx.coroutines.rx2;

import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public /* synthetic */ class RxFlowableKt$RX_HANDLER$1 extends FunctionReferenceImpl implements InterfaceC39214p<Throwable, InterfaceC35450i, C35487h2> {
    public static final RxFlowableKt$RX_HANDLER$1 INSTANCE = new RxFlowableKt$RX_HANDLER$1();

    @Override // q50.InterfaceC39214p
    public /* bridge */ /* synthetic */ C35487h2 invoke(Throwable th2, InterfaceC35450i interfaceC35450i) {
        invoke2(th2, interfaceC35450i);
        return C35487h2.f133515a;
    }

    public RxFlowableKt$RX_HANDLER$1() {
        super(2, C37150b.class, "handleUndeliverableException", "handleUndeliverableException(Ljava/lang/Throwable;Lkotlin/coroutines/CoroutineContext;)V", 1);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull Throwable th2, @NotNull InterfaceC35450i interfaceC35450i) {
        C37150b.m152899a(th2, interfaceC35450i);
    }
}
