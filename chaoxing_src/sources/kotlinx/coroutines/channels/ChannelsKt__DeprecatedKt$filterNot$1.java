package kotlinx.coroutines.channels;

import h50.C33543a;
import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterNot$1", m135786f = "Deprecated.kt", m135787i = {}, m135788l = {222}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ChannelsKt__DeprecatedKt$filterNot$1 extends SuspendLambda implements InterfaceC39214p<Object, InterfaceC35446e<? super Boolean>, Object> {
    final /* synthetic */ InterfaceC39214p<Object, InterfaceC35446e<? super Boolean>, Object> $predicate;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ChannelsKt__DeprecatedKt$filterNot$1(InterfaceC39214p<Object, ? super InterfaceC35446e<? super Boolean>, ? extends Object> interfaceC39214p, InterfaceC35446e<? super ChannelsKt__DeprecatedKt$filterNot$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$predicate = interfaceC39214p;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        ChannelsKt__DeprecatedKt$filterNot$1 channelsKt__DeprecatedKt$filterNot$1 = new ChannelsKt__DeprecatedKt$filterNot$1(this.$predicate, interfaceC35446e);
        channelsKt__DeprecatedKt$filterNot$1.L$0 = obj;
        return channelsKt__DeprecatedKt$filterNot$1;
    }

    @Override // q50.InterfaceC39214p
    @Nullable
    public final Object invoke(Object obj, @Nullable InterfaceC35446e<? super Boolean> interfaceC35446e) {
        return ((ChannelsKt__DeprecatedKt$filterNot$1) create(obj, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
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
            Object obj2 = this.L$0;
            InterfaceC39214p<Object, InterfaceC35446e<? super Boolean>, Object> interfaceC39214p = this.$predicate;
            this.label = 1;
            obj = interfaceC39214p.invoke(obj2, this);
            if (obj == objM143544l) {
                return objM143544l;
            }
        }
        return C33543a.m135777a(!((Boolean) obj).booleanValue());
    }
}
