package kotlinx.coroutines.channels;

import kotlin.C35487h2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.selects.InterfaceC37204j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39215q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public /* synthetic */ class BufferedChannel$onReceiveCatching$1 extends FunctionReferenceImpl implements InterfaceC39215q<BufferedChannel<?>, InterfaceC37204j<?>, Object, C35487h2> {
    public static final BufferedChannel$onReceiveCatching$1 INSTANCE = new BufferedChannel$onReceiveCatching$1();

    @Override // q50.InterfaceC39215q
    public /* bridge */ /* synthetic */ C35487h2 invoke(BufferedChannel<?> bufferedChannel, InterfaceC37204j<?> interfaceC37204j, Object obj) {
        invoke2(bufferedChannel, interfaceC37204j, obj);
        return C35487h2.f133515a;
    }

    public BufferedChannel$onReceiveCatching$1() {
        super(3, BufferedChannel.class, "registerSelectForReceive", "registerSelectForReceive(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull BufferedChannel<?> bufferedChannel, @NotNull InterfaceC37204j<?> interfaceC37204j, @Nullable Object obj) {
        bufferedChannel.m151288e1(interfaceC37204j, obj);
    }
}
