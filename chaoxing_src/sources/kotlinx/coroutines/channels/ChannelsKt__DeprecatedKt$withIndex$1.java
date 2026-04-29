package kotlinx.coroutines.channels;

import com.landicorp.android.band.services.bean.LDDeviceOperatorMessage;
import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.collections.C35435z0;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$withIndex$1", m135786f = "Deprecated.kt", m135787i = {0, 0, 1, 1}, m135788l = {370, LDDeviceOperatorMessage.MSG_INNER_RESOONSE_SOCIAL_REMIND}, m135789m = "invokeSuspend", m135790n = {"$this$produce", "index", "$this$produce", "index"}, m135791s = {"L$0", "I$0", "L$0", "I$0"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ChannelsKt__DeprecatedKt$withIndex$1 extends SuspendLambda implements InterfaceC39214p<InterfaceC36823q<? super C35435z0<Object>>, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ ReceiveChannel<Object> $this_withIndex;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelsKt__DeprecatedKt$withIndex$1(ReceiveChannel<Object> receiveChannel, InterfaceC35446e<? super ChannelsKt__DeprecatedKt$withIndex$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$this_withIndex = receiveChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        ChannelsKt__DeprecatedKt$withIndex$1 channelsKt__DeprecatedKt$withIndex$1 = new ChannelsKt__DeprecatedKt$withIndex$1(this.$this_withIndex, interfaceC35446e);
        channelsKt__DeprecatedKt$withIndex$1.L$0 = obj;
        return channelsKt__DeprecatedKt$withIndex$1;
    }

    @Override // q50.InterfaceC39214p
    @Nullable
    public final Object invoke(@NotNull InterfaceC36823q<? super C35435z0<Object>> interfaceC36823q, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((ChannelsKt__DeprecatedKt$withIndex$1) create(interfaceC36823q, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x007c -> B:7:0x001e). Please report as a decompilation issue!!! */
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
        ChannelIterator<Object> channelIterator;
        int i12;
        Object objMo151332b;
        Object objM143544l = C35460b.m143544l();
        int i13 = this.label;
        if (i13 != 0) {
            if (i13 != 1) {
                if (i13 == 2) {
                    int i14 = this.I$0;
                    ChannelIterator<Object> channelIterator2 = (ChannelIterator) this.L$1;
                    interfaceC36823q2 = (InterfaceC36823q) this.L$0;
                    C35328a1.m140697n(obj);
                    i11 = i14;
                    it = channelIterator2;
                    interfaceC36823q = interfaceC36823q2;
                    this.L$0 = interfaceC36823q;
                    this.L$1 = it;
                    this.I$0 = i11;
                    this.label = 1;
                    objMo151332b = it.mo151332b(this);
                    if (objMo151332b != objM143544l) {
                        interfaceC36823q2 = interfaceC36823q;
                        obj = objMo151332b;
                        int i15 = i11;
                        channelIterator = it;
                        i12 = i15;
                        if (!((Boolean) obj).booleanValue()) {
                            int i16 = i12 + 1;
                            C35435z0 c35435z0 = new C35435z0(i12, channelIterator.next());
                            this.L$0 = interfaceC36823q2;
                            this.L$1 = channelIterator;
                            this.I$0 = i16;
                            this.label = 2;
                            if (interfaceC36823q2.mo151192x(c35435z0, this) != objM143544l) {
                                it = channelIterator;
                                i11 = i16;
                                interfaceC36823q = interfaceC36823q2;
                                this.L$0 = interfaceC36823q;
                                this.L$1 = it;
                                this.I$0 = i11;
                                this.label = 1;
                                objMo151332b = it.mo151332b(this);
                                if (objMo151332b != objM143544l) {
                                }
                            }
                        } else {
                            return C35487h2.f133515a;
                        }
                    }
                    return objM143544l;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i12 = this.I$0;
            channelIterator = (ChannelIterator) this.L$1;
            interfaceC36823q2 = (InterfaceC36823q) this.L$0;
            C35328a1.m140697n(obj);
            if (!((Boolean) obj).booleanValue()) {
            }
        } else {
            C35328a1.m140697n(obj);
            interfaceC36823q = (InterfaceC36823q) this.L$0;
            it = this.$this_withIndex.iterator();
            i11 = 0;
            this.L$0 = interfaceC36823q;
            this.L$1 = it;
            this.I$0 = i11;
            this.label = 1;
            objMo151332b = it.mo151332b(this);
            if (objMo151332b != objM143544l) {
            }
            return objM143544l;
        }
    }
}
