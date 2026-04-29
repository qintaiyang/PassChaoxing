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

/* JADX INFO: Add missing generic type declarations: [E] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterNotNull$1", m135786f = "Deprecated.kt", m135787i = {}, m135788l = {}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ChannelsKt__DeprecatedKt$filterNotNull$1<E> extends SuspendLambda implements InterfaceC39214p<E, InterfaceC35446e<? super Boolean>, Object> {
    /* synthetic */ Object L$0;
    int label;

    public ChannelsKt__DeprecatedKt$filterNotNull$1(InterfaceC35446e<? super ChannelsKt__DeprecatedKt$filterNotNull$1> interfaceC35446e) {
        super(2, interfaceC35446e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // q50.InterfaceC39214p
    public /* bridge */ /* synthetic */ Object invoke(Object obj, InterfaceC35446e<? super Boolean> interfaceC35446e) {
        return invoke2((ChannelsKt__DeprecatedKt$filterNotNull$1<E>) obj, interfaceC35446e);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        ChannelsKt__DeprecatedKt$filterNotNull$1 channelsKt__DeprecatedKt$filterNotNull$1 = new ChannelsKt__DeprecatedKt$filterNotNull$1(interfaceC35446e);
        channelsKt__DeprecatedKt$filterNotNull$1.L$0 = obj;
        return channelsKt__DeprecatedKt$filterNotNull$1;
    }

    @Nullable
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@Nullable E e11, @Nullable InterfaceC35446e<? super Boolean> interfaceC35446e) {
        return ((ChannelsKt__DeprecatedKt$filterNotNull$1) create(e11, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        boolean z11;
        C35460b.m143544l();
        if (this.label == 0) {
            C35328a1.m140697n(obj);
            if (this.L$0 != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            return C33543a.m135777a(z11);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
