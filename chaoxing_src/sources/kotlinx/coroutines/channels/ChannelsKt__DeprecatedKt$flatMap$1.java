package kotlinx.coroutines.channels;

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
@InterfaceC33546d(m135785c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$flatMap$1", m135786f = "Deprecated.kt", m135787i = {0, 1, 2}, m135788l = {321, 322, 322}, m135789m = "invokeSuspend", m135790n = {"$this$produce", "$this$produce", "$this$produce"}, m135791s = {"L$0", "L$0", "L$0"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ChannelsKt__DeprecatedKt$flatMap$1 extends SuspendLambda implements InterfaceC39214p<InterfaceC36823q<Object>, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ ReceiveChannel<Object> $this_flatMap;
    final /* synthetic */ InterfaceC39214p<Object, InterfaceC35446e<? super ReceiveChannel<Object>>, Object> $transform;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ChannelsKt__DeprecatedKt$flatMap$1(ReceiveChannel<Object> receiveChannel, InterfaceC39214p<Object, ? super InterfaceC35446e<? super ReceiveChannel<Object>>, ? extends Object> interfaceC39214p, InterfaceC35446e<? super ChannelsKt__DeprecatedKt$flatMap$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$this_flatMap = receiveChannel;
        this.$transform = interfaceC39214p;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        ChannelsKt__DeprecatedKt$flatMap$1 channelsKt__DeprecatedKt$flatMap$1 = new ChannelsKt__DeprecatedKt$flatMap$1(this.$this_flatMap, this.$transform, interfaceC35446e);
        channelsKt__DeprecatedKt$flatMap$1.L$0 = obj;
        return channelsKt__DeprecatedKt$flatMap$1;
    }

    @Override // q50.InterfaceC39214p
    @Nullable
    public final Object invoke(@NotNull InterfaceC36823q<Object> interfaceC36823q, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((ChannelsKt__DeprecatedKt$flatMap$1) create(interfaceC36823q, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0083  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0080 -> B:13:0x004c). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        ChannelIterator<Object> it;
        InterfaceC36823q interfaceC36823q;
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 == 3) {
                        it = (ChannelIterator) this.L$1;
                        interfaceC36823q = (InterfaceC36823q) this.L$0;
                        C35328a1.m140697n(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    it = (ChannelIterator) this.L$1;
                    interfaceC36823q = (InterfaceC36823q) this.L$0;
                    C35328a1.m140697n(obj);
                    this.L$0 = interfaceC36823q;
                    this.L$1 = it;
                    this.label = 3;
                    if (C36818l.m151568e0((ReceiveChannel) obj, interfaceC36823q, this) != objM143544l) {
                    }
                    return objM143544l;
                }
            } else {
                it = (ChannelIterator) this.L$1;
                interfaceC36823q = (InterfaceC36823q) this.L$0;
                C35328a1.m140697n(obj);
                if (!((Boolean) obj).booleanValue()) {
                    Object next = it.next();
                    InterfaceC39214p<Object, InterfaceC35446e<? super ReceiveChannel<Object>>, Object> interfaceC39214p = this.$transform;
                    this.L$0 = interfaceC36823q;
                    this.L$1 = it;
                    this.label = 2;
                    obj = interfaceC39214p.invoke(next, this);
                    if (obj != objM143544l) {
                        this.L$0 = interfaceC36823q;
                        this.L$1 = it;
                        this.label = 3;
                        if (C36818l.m151568e0((ReceiveChannel) obj, interfaceC36823q, this) != objM143544l) {
                        }
                    }
                    return objM143544l;
                }
                return C35487h2.f133515a;
            }
        } else {
            C35328a1.m140697n(obj);
            InterfaceC36823q interfaceC36823q2 = (InterfaceC36823q) this.L$0;
            it = this.$this_flatMap.iterator();
            interfaceC36823q = interfaceC36823q2;
        }
        this.L$0 = interfaceC36823q;
        this.L$1 = it;
        this.label = 1;
        obj = it.mo151332b(this);
        if (obj != objM143544l) {
            if (!((Boolean) obj).booleanValue()) {
            }
        }
        return objM143544l;
    }
}
