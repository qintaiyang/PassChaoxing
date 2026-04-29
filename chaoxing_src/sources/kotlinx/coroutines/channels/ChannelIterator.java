package kotlinx.coroutines.channels;

import kotlin.C35328a1;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface ChannelIterator<E> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class DefaultImpls {
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @InterfaceC38925j(name = "next")
        @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Since 1.3.0, binary compatibility with versions <= 1.2.x")
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static /* synthetic */ Object m151372a(ChannelIterator channelIterator, InterfaceC35446e interfaceC35446e) throws Throwable {
            ChannelIterator$next0$1 channelIterator$next0$1;
            if (interfaceC35446e instanceof ChannelIterator$next0$1) {
                channelIterator$next0$1 = (ChannelIterator$next0$1) interfaceC35446e;
                int i11 = channelIterator$next0$1.label;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    channelIterator$next0$1.label = i11 - Integer.MIN_VALUE;
                } else {
                    channelIterator$next0$1 = new ChannelIterator$next0$1(interfaceC35446e);
                }
            }
            Object objMo151332b = channelIterator$next0$1.result;
            Object objM143544l = C35460b.m143544l();
            int i12 = channelIterator$next0$1.label;
            if (i12 == 0) {
                C35328a1.m140697n(objMo151332b);
                channelIterator$next0$1.L$0 = channelIterator;
                channelIterator$next0$1.label = 1;
                objMo151332b = channelIterator.mo151332b(channelIterator$next0$1);
                if (objMo151332b == objM143544l) {
                    return objM143544l;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                channelIterator = (ChannelIterator) channelIterator$next0$1.L$0;
                C35328a1.m140697n(objMo151332b);
            }
            if (((Boolean) objMo151332b).booleanValue()) {
                return channelIterator.next();
            }
            throw new ClosedReceiveChannelException(C36818l.f136804a);
        }
    }

    @InterfaceC38925j(name = "next")
    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Since 1.3.0, binary compatibility with versions <= 1.2.x")
    /* renamed from: a */
    /* synthetic */ Object mo151331a(InterfaceC35446e interfaceC35446e);

    @Nullable
    /* renamed from: b */
    Object mo151332b(@NotNull InterfaceC35446e<? super Boolean> interfaceC35446e);

    E next();
}
