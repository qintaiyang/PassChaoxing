package kotlinx.coroutines.flow;

import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.time.C36723h;
import kotlinx.coroutines.TimeoutCancellationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1$1$2", m135786f = "Delay.kt", m135787i = {}, m135788l = {}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__DelayKt$timeoutInternal$1$1$2 extends SuspendLambda implements InterfaceC39210l<InterfaceC35446e<?>, Object> {
    final /* synthetic */ long $timeout;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__DelayKt$timeoutInternal$1$1$2(long j11, InterfaceC35446e<? super FlowKt__DelayKt$timeoutInternal$1$1$2> interfaceC35446e) {
        super(1, interfaceC35446e);
        this.$timeout = j11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@NotNull InterfaceC35446e<?> interfaceC35446e) {
        return new FlowKt__DelayKt$timeoutInternal$1$1$2(this.$timeout, interfaceC35446e);
    }

    @Override // q50.InterfaceC39210l
    @Nullable
    public final Object invoke(@Nullable InterfaceC35446e<?> interfaceC35446e) {
        return ((FlowKt__DelayKt$timeoutInternal$1$1$2) create(interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        C35460b.m143544l();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C35328a1.m140697n(obj);
        throw new TimeoutCancellationException("Timed out waiting for " + ((Object) C36723h.m150680j0(this.$timeout)));
    }
}
