package kotlinx.coroutines.reactive;

import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.InterfaceC37110o0;
import kotlinx.coroutines.channels.InterfaceC36823q;
import kotlinx.coroutines.selects.InterfaceC37204j;
import kotlinx.coroutines.sync.InterfaceC37214a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlinx.coroutines.reactive.PublisherCoroutine$registerSelectForSend$1", m135786f = "Publish.kt", m135787i = {}, m135788l = {107}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class PublisherCoroutine$registerSelectForSend$1 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ InterfaceC37204j<?> $select;
    int label;
    final /* synthetic */ PublisherCoroutine<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PublisherCoroutine$registerSelectForSend$1(PublisherCoroutine<? super T> publisherCoroutine, InterfaceC37204j<?> interfaceC37204j, InterfaceC35446e<? super PublisherCoroutine$registerSelectForSend$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.this$0 = publisherCoroutine;
        this.$select = interfaceC37204j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        return new PublisherCoroutine$registerSelectForSend$1(this.this$0, this.$select, interfaceC35446e);
    }

    @Override // q50.InterfaceC39214p
    @Nullable
    public final Object invoke(@NotNull InterfaceC37110o0 interfaceC37110o0, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((PublisherCoroutine$registerSelectForSend$1) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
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
            InterfaceC37214a interfaceC37214a = this.this$0.f137351c;
            this.label = 1;
            if (InterfaceC37214a.a.m153146b(interfaceC37214a, null, this, 1, null) == objM143544l) {
                return objM143544l;
            }
        }
        InterfaceC37204j<?> interfaceC37204j = this.$select;
        InterfaceC36823q interfaceC36823q = this.this$0;
        C35487h2 c35487h2 = C35487h2.f133515a;
        if (!interfaceC37204j.mo153046k(interfaceC36823q, c35487h2)) {
            InterfaceC37214a.a.m153148d(this.this$0.f137351c, null, 1, null);
        }
        return c35487h2;
    }
}
