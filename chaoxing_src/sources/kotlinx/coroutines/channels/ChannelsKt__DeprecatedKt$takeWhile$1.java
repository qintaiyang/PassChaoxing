package kotlinx.coroutines.channels;

import com.chaoxing.mobile.chat.p217ui.MoveConversationFolderActivity;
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
@InterfaceC33546d(m135785c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$takeWhile$1", m135786f = "Deprecated.kt", m135787i = {0, 1, 1, 2}, m135788l = {MoveConversationFolderActivity.f32498j, 270, 271}, m135789m = "invokeSuspend", m135790n = {"$this$produce", "$this$produce", "e", "$this$produce"}, m135791s = {"L$0", "L$0", "L$2", "L$0"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ChannelsKt__DeprecatedKt$takeWhile$1 extends SuspendLambda implements InterfaceC39214p<InterfaceC36823q<Object>, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ InterfaceC39214p<Object, InterfaceC35446e<? super Boolean>, Object> $predicate;
    final /* synthetic */ ReceiveChannel<Object> $this_takeWhile;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ChannelsKt__DeprecatedKt$takeWhile$1(ReceiveChannel<Object> receiveChannel, InterfaceC39214p<Object, ? super InterfaceC35446e<? super Boolean>, ? extends Object> interfaceC39214p, InterfaceC35446e<? super ChannelsKt__DeprecatedKt$takeWhile$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$this_takeWhile = receiveChannel;
        this.$predicate = interfaceC39214p;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        ChannelsKt__DeprecatedKt$takeWhile$1 channelsKt__DeprecatedKt$takeWhile$1 = new ChannelsKt__DeprecatedKt$takeWhile$1(this.$this_takeWhile, this.$predicate, interfaceC35446e);
        channelsKt__DeprecatedKt$takeWhile$1.L$0 = obj;
        return channelsKt__DeprecatedKt$takeWhile$1;
    }

    @Override // q50.InterfaceC39214p
    @Nullable
    public final Object invoke(@NotNull InterfaceC36823q<Object> interfaceC36823q, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((ChannelsKt__DeprecatedKt$takeWhile$1) create(interfaceC36823q, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0098 -> B:13:0x004e). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        ChannelIterator<Object> it;
        InterfaceC36823q interfaceC36823q;
        InterfaceC36823q interfaceC36823q2;
        ChannelIterator<Object> channelIterator;
        Object obj2;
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
                    obj2 = this.L$2;
                    channelIterator = (ChannelIterator) this.L$1;
                    interfaceC36823q2 = (InterfaceC36823q) this.L$0;
                    C35328a1.m140697n(obj);
                    if (((Boolean) obj).booleanValue()) {
                        return C35487h2.f133515a;
                    }
                    this.L$0 = interfaceC36823q2;
                    this.L$1 = channelIterator;
                    this.L$2 = null;
                    this.label = 3;
                    if (interfaceC36823q2.mo151192x(obj2, this) != objM143544l) {
                        it = channelIterator;
                        interfaceC36823q = interfaceC36823q2;
                    }
                    return objM143544l;
                }
            } else {
                it = (ChannelIterator) this.L$1;
                interfaceC36823q = (InterfaceC36823q) this.L$0;
                C35328a1.m140697n(obj);
                if (!((Boolean) obj).booleanValue()) {
                    Object next = it.next();
                    InterfaceC39214p<Object, InterfaceC35446e<? super Boolean>, Object> interfaceC39214p = this.$predicate;
                    this.L$0 = interfaceC36823q;
                    this.L$1 = it;
                    this.L$2 = next;
                    this.label = 2;
                    Object objInvoke = interfaceC39214p.invoke(next, this);
                    if (objInvoke != objM143544l) {
                        ChannelIterator<Object> channelIterator2 = it;
                        obj2 = next;
                        obj = objInvoke;
                        interfaceC36823q2 = interfaceC36823q;
                        channelIterator = channelIterator2;
                        if (((Boolean) obj).booleanValue()) {
                        }
                    }
                    return objM143544l;
                }
                return C35487h2.f133515a;
            }
        } else {
            C35328a1.m140697n(obj);
            InterfaceC36823q interfaceC36823q3 = (InterfaceC36823q) this.L$0;
            it = this.$this_takeWhile.iterator();
            interfaceC36823q = interfaceC36823q3;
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
