package kotlinx.coroutines.channels;

import h50.InterfaceC33546d;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt", m135786f = "Channels.common.kt", m135787i = {0, 0}, m135788l = {InterfaceC32369r.f125137C0}, m135789m = "toList", m135790n = {"$this$toList_u24lambda_u243", "$this$consume$iv$iv"}, m135791s = {"L$1", "L$2"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ChannelsKt__Channels_commonKt$toList$1<E> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return C36818l.m151572g0(null, this);
    }

    public ChannelsKt__Channels_commonKt$toList$1(InterfaceC35446e<? super ChannelsKt__Channels_commonKt$toList$1> interfaceC35446e) {
        super(interfaceC35446e);
    }
}
