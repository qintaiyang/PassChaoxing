package kotlinx.coroutines.reactive;

import h50.InterfaceC33546d;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlinx.coroutines.reactive.PublisherAsFlow", m135786f = "ReactiveFlow.kt", m135787i = {0, 0, 0, 0, 1, 1, 1, 1}, m135788l = {98, 100}, m135789m = "collectImpl", m135790n = {"this", "collector", "subscriber", "consumed", "this", "collector", "subscriber", "consumed"}, m135791s = {"L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "J$0"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class PublisherAsFlow$collectImpl$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PublisherAsFlow<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublisherAsFlow$collectImpl$1(PublisherAsFlow<T> publisherAsFlow, InterfaceC35446e<? super PublisherAsFlow$collectImpl$1> interfaceC35446e) {
        super(interfaceC35446e);
        this.this$0 = publisherAsFlow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m152800p(null, null, this);
    }
}
