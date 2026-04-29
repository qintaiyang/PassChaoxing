package kotlinx.coroutines.flow.internal;

import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.flow.InterfaceC36952f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.internal.ChannelFlowOperator$collectWithContextUndispatched$2", m135786f = "ChannelFlow.kt", m135787i = {}, m135788l = {152}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ChannelFlowOperator$collectWithContextUndispatched$2<T> extends SuspendLambda implements InterfaceC39214p<InterfaceC36952f<? super T>, InterfaceC35446e<? super C35487h2>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ChannelFlowOperator<S, T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelFlowOperator$collectWithContextUndispatched$2(ChannelFlowOperator<S, T> channelFlowOperator, InterfaceC35446e<? super ChannelFlowOperator$collectWithContextUndispatched$2> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.this$0 = channelFlowOperator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        ChannelFlowOperator$collectWithContextUndispatched$2 channelFlowOperator$collectWithContextUndispatched$2 = new ChannelFlowOperator$collectWithContextUndispatched$2(this.this$0, interfaceC35446e);
        channelFlowOperator$collectWithContextUndispatched$2.L$0 = obj;
        return channelFlowOperator$collectWithContextUndispatched$2;
    }

    @Override // q50.InterfaceC39214p
    @Nullable
    public final Object invoke(@NotNull InterfaceC36952f<? super T> interfaceC36952f, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((ChannelFlowOperator$collectWithContextUndispatched$2) create(interfaceC36952f, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 == 1) {
                C35328a1.m140697n(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            C35328a1.m140697n(obj);
            InterfaceC36952f<? super T> interfaceC36952f = (InterfaceC36952f) this.L$0;
            ChannelFlowOperator<S, T> channelFlowOperator = this.this$0;
            this.label = 1;
            if (channelFlowOperator.mo152252r(interfaceC36952f, this) == objM143544l) {
                return objM143544l;
            }
        }
        return C35487h2.f133515a;
    }
}
