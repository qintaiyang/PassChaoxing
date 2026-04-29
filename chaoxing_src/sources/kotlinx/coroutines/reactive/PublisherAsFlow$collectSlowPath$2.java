package kotlinx.coroutines.reactive;

import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.C37115p0;
import kotlinx.coroutines.InterfaceC37110o0;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.C36953g;
import kotlinx.coroutines.flow.InterfaceC36952f;
import kotlinx.coroutines.flow.internal.ChannelFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlinx.coroutines.reactive.PublisherAsFlow$collectSlowPath$2", m135786f = "ReactiveFlow.kt", m135787i = {}, m135788l = {87}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class PublisherAsFlow$collectSlowPath$2 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ InterfaceC36952f<T> $collector;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PublisherAsFlow<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PublisherAsFlow$collectSlowPath$2(InterfaceC36952f<? super T> interfaceC36952f, PublisherAsFlow<T> publisherAsFlow, InterfaceC35446e<? super PublisherAsFlow$collectSlowPath$2> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$collector = interfaceC36952f;
        this.this$0 = publisherAsFlow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        PublisherAsFlow$collectSlowPath$2 publisherAsFlow$collectSlowPath$2 = new PublisherAsFlow$collectSlowPath$2(this.$collector, this.this$0, interfaceC35446e);
        publisherAsFlow$collectSlowPath$2.L$0 = obj;
        return publisherAsFlow$collectSlowPath$2;
    }

    @Override // q50.InterfaceC39214p
    @Nullable
    public final Object invoke(@NotNull InterfaceC37110o0 interfaceC37110o0, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((PublisherAsFlow$collectSlowPath$2) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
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
            InterfaceC37110o0 interfaceC37110o0 = (InterfaceC37110o0) this.L$0;
            InterfaceC36952f<T> interfaceC36952f = this.$collector;
            ChannelFlow channelFlow = this.this$0;
            ReceiveChannel receiveChannelMo152068m = channelFlow.mo152068m(C37115p0.m152725m(interfaceC37110o0, channelFlow.f137084a));
            this.label = 1;
            if (C36953g.m152191l0(interfaceC36952f, receiveChannelMo152068m, this) == objM143544l) {
                return objM143544l;
            }
        }
        return C35487h2.f133515a;
    }
}
