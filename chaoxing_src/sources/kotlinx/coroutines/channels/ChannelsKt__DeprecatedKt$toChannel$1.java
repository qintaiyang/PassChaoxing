package kotlinx.coroutines.channels;

import h50.InterfaceC33546d;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.channels.InterfaceC36825s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p1133ys.C41761b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", m135786f = "Deprecated.kt", m135787i = {0, 0, 1, 1}, m135788l = {487, 278}, m135789m = "toChannel", m135790n = {C41761b.f151458f, "$this$consume$iv$iv", C41761b.f151458f, "$this$consume$iv$iv"}, m135791s = {"L$0", "L$1", "L$0", "L$1"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ChannelsKt__DeprecatedKt$toChannel$1<E, C extends InterfaceC36825s<? super E>> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return C36818l.m151568e0(null, null, this);
    }

    public ChannelsKt__DeprecatedKt$toChannel$1(InterfaceC35446e<? super ChannelsKt__DeprecatedKt$toChannel$1> interfaceC35446e) {
        super(interfaceC35446e);
    }
}
