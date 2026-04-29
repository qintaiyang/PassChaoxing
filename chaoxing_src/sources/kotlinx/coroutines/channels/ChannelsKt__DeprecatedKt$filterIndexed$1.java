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
import q50.InterfaceC39215q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterIndexed$1", m135786f = "Deprecated.kt", m135787i = {0, 0, 1, 1, 1, 2, 2}, m135788l = {211, 212, 212}, m135789m = "invokeSuspend", m135790n = {"$this$produce", "index", "$this$produce", "e", "index", "$this$produce", "index"}, m135791s = {"L$0", "I$0", "L$0", "L$2", "I$0", "L$0", "I$0"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ChannelsKt__DeprecatedKt$filterIndexed$1 extends SuspendLambda implements InterfaceC39214p<InterfaceC36823q<Object>, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ InterfaceC39215q<Integer, Object, InterfaceC35446e<? super Boolean>, Object> $predicate;
    final /* synthetic */ ReceiveChannel<Object> $this_filterIndexed;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ChannelsKt__DeprecatedKt$filterIndexed$1(ReceiveChannel<Object> receiveChannel, InterfaceC39215q<? super Integer, Object, ? super InterfaceC35446e<? super Boolean>, ? extends Object> interfaceC39215q, InterfaceC35446e<? super ChannelsKt__DeprecatedKt$filterIndexed$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$this_filterIndexed = receiveChannel;
        this.$predicate = interfaceC39215q;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        ChannelsKt__DeprecatedKt$filterIndexed$1 channelsKt__DeprecatedKt$filterIndexed$1 = new ChannelsKt__DeprecatedKt$filterIndexed$1(this.$this_filterIndexed, this.$predicate, interfaceC35446e);
        channelsKt__DeprecatedKt$filterIndexed$1.L$0 = obj;
        return channelsKt__DeprecatedKt$filterIndexed$1;
    }

    @Override // q50.InterfaceC39214p
    @Nullable
    public final Object invoke(@NotNull InterfaceC36823q<Object> interfaceC36823q, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((ChannelsKt__DeprecatedKt$filterIndexed$1) create(interfaceC36823q, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x005b, code lost:
    
        r7 = r8;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b0  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        InterfaceC36823q interfaceC36823q;
        ChannelIterator<Object> it;
        int i11;
        InterfaceC36823q interfaceC36823q2;
        Object obj2;
        Object objM143544l = C35460b.m143544l();
        int i12 = this.label;
        if (i12 != 0) {
            if (i12 != 1) {
                if (i12 != 2) {
                    if (i12 == 3) {
                        i11 = this.I$0;
                        it = (ChannelIterator) this.L$1;
                        interfaceC36823q = (InterfaceC36823q) this.L$0;
                        C35328a1.m140697n(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    i11 = this.I$0;
                    Object obj3 = this.L$2;
                    ChannelIterator<Object> channelIterator = (ChannelIterator) this.L$1;
                    interfaceC36823q2 = (InterfaceC36823q) this.L$0;
                    C35328a1.m140697n(obj);
                    obj2 = obj3;
                    it = channelIterator;
                    if (!((Boolean) obj).booleanValue()) {
                        this.L$0 = interfaceC36823q2;
                        this.L$1 = it;
                        this.L$2 = null;
                        this.I$0 = i11;
                        this.label = 3;
                        if (interfaceC36823q2.mo151192x(obj2, this) != objM143544l) {
                            interfaceC36823q = interfaceC36823q2;
                        }
                        return objM143544l;
                    }
                }
            } else {
                i11 = this.I$0;
                it = (ChannelIterator) this.L$1;
                interfaceC36823q = (InterfaceC36823q) this.L$0;
                C35328a1.m140697n(obj);
                if (!((Boolean) obj).booleanValue()) {
                    Object next = it.next();
                    InterfaceC39215q<Integer, Object, InterfaceC35446e<? super Boolean>, Object> interfaceC39215q = this.$predicate;
                    int i13 = i11 + 1;
                    Integer numM135782f = C33543a.m135782f(i11);
                    this.L$0 = interfaceC36823q;
                    this.L$1 = it;
                    this.L$2 = next;
                    this.I$0 = i13;
                    this.label = 2;
                    Object objInvoke = interfaceC39215q.invoke(numM135782f, next, this);
                    if (objInvoke != objM143544l) {
                        interfaceC36823q2 = interfaceC36823q;
                        obj2 = next;
                        obj = objInvoke;
                        i11 = i13;
                        if (!((Boolean) obj).booleanValue()) {
                        }
                    }
                    return objM143544l;
                }
                return C35487h2.f133515a;
            }
        } else {
            C35328a1.m140697n(obj);
            interfaceC36823q = (InterfaceC36823q) this.L$0;
            it = this.$this_filterIndexed.iterator();
            i11 = 0;
        }
        this.L$0 = interfaceC36823q;
        this.L$1 = it;
        this.L$2 = null;
        this.I$0 = i11;
        this.label = 1;
        obj = it.mo151332b(this);
        if (obj != objM143544l) {
            if (!((Boolean) obj).booleanValue()) {
            }
        }
        return objM143544l;
    }
}
