package kotlinx.coroutines.channels;

import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.Result;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.InterfaceC37110o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nChannels.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Channels.kt\nkotlinx/coroutines/channels/ChannelsKt__ChannelsKt$trySendBlocking$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,61:1\n1#2:62\n*E\n"})
@InterfaceC33546d(m135785c = "kotlinx.coroutines.channels.ChannelsKt__ChannelsKt$trySendBlocking$2", m135786f = "Channels.kt", m135787i = {}, m135788l = {39}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ChannelsKt__ChannelsKt$trySendBlocking$2 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C36816j<? extends C35487h2>>, Object> {
    final /* synthetic */ E $element;
    final /* synthetic */ InterfaceC36825s<E> $this_trySendBlocking;
    private /* synthetic */ Object L$0;
    int label;

    @Override // q50.InterfaceC39214p
    public /* bridge */ /* synthetic */ Object invoke(InterfaceC37110o0 interfaceC37110o0, InterfaceC35446e<? super C36816j<? extends C35487h2>> interfaceC35446e) {
        return invoke2(interfaceC37110o0, (InterfaceC35446e<? super C36816j<C35487h2>>) interfaceC35446e);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ChannelsKt__ChannelsKt$trySendBlocking$2(InterfaceC36825s<? super E> interfaceC36825s, E e11, InterfaceC35446e<? super ChannelsKt__ChannelsKt$trySendBlocking$2> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$this_trySendBlocking = interfaceC36825s;
        this.$element = e11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        ChannelsKt__ChannelsKt$trySendBlocking$2 channelsKt__ChannelsKt$trySendBlocking$2 = new ChannelsKt__ChannelsKt$trySendBlocking$2(this.$this_trySendBlocking, this.$element, interfaceC35446e);
        channelsKt__ChannelsKt$trySendBlocking$2.L$0 = obj;
        return channelsKt__ChannelsKt$trySendBlocking$2;
    }

    @Nullable
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull InterfaceC37110o0 interfaceC37110o0, @Nullable InterfaceC35446e<? super C36816j<C35487h2>> interfaceC35446e) {
        return ((ChannelsKt__ChannelsKt$trySendBlocking$2) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object objM170506constructorimpl;
        Object objM151517a;
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    C35328a1.m140697n(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                C35328a1.m140697n(obj);
                InterfaceC36825s<E> interfaceC36825s = this.$this_trySendBlocking;
                E e11 = this.$element;
                Result.C35324a c35324a = Result.Companion;
                this.label = 1;
                if (interfaceC36825s.mo151192x(e11, this) == objM143544l) {
                    return objM143544l;
                }
            }
            objM170506constructorimpl = Result.m170506constructorimpl(C35487h2.f133515a);
        } catch (Throwable th2) {
            Result.C35324a c35324a2 = Result.Companion;
            objM170506constructorimpl = Result.m170506constructorimpl(C35328a1.m140684a(th2));
        }
        if (Result.m170513isSuccessimpl(objM170506constructorimpl)) {
            objM151517a = C36816j.f136798b.m151519c(C35487h2.f133515a);
        } else {
            objM151517a = C36816j.f136798b.m151517a(Result.m170509exceptionOrNullimpl(objM170506constructorimpl));
        }
        return C36816j.m151503b(objM151517a);
    }
}
