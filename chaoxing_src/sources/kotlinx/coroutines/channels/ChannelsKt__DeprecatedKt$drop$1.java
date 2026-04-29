package kotlinx.coroutines.channels;

import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p501d1.InterfaceC32369r;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nDeprecated.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Deprecated.kt\nkotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$drop$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,479:1\n1#2:480\n*E\n"})
@InterfaceC33546d(m135785c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$drop$1", m135786f = "Deprecated.kt", m135787i = {0, 0, 1, 2}, m135788l = {InterfaceC32369r.f125167R0, InterfaceC32369r.f125175V0, InterfaceC32369r.f125177W0}, m135789m = "invokeSuspend", m135790n = {"$this$produce", "remaining", "$this$produce", "$this$produce"}, m135791s = {"L$0", "I$0", "L$0", "L$0"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ChannelsKt__DeprecatedKt$drop$1 extends SuspendLambda implements InterfaceC39214p<InterfaceC36823q<Object>, InterfaceC35446e<? super C35487h2>, Object> {

    /* renamed from: $n */
    final /* synthetic */ int f136776$n;
    final /* synthetic */ ReceiveChannel<Object> $this_drop;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelsKt__DeprecatedKt$drop$1(int i11, ReceiveChannel<Object> receiveChannel, InterfaceC35446e<? super ChannelsKt__DeprecatedKt$drop$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.f136776$n = i11;
        this.$this_drop = receiveChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        ChannelsKt__DeprecatedKt$drop$1 channelsKt__DeprecatedKt$drop$1 = new ChannelsKt__DeprecatedKt$drop$1(this.f136776$n, this.$this_drop, interfaceC35446e);
        channelsKt__DeprecatedKt$drop$1.L$0 = obj;
        return channelsKt__DeprecatedKt$drop$1;
    }

    @Override // q50.InterfaceC39214p
    @Nullable
    public final Object invoke(@NotNull InterfaceC36823q<Object> interfaceC36823q, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((ChannelsKt__DeprecatedKt$drop$1) create(interfaceC36823q, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0066, code lost:
    
        if (r9 == r0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0076, code lost:
    
        if (r1 == 0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a5, code lost:
    
        if (r4.mo151192x(r9, r8) == r0) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a8  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0066 -> B:23:0x0069). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00a5 -> B:8:0x001c). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        InterfaceC36823q interfaceC36823q;
        int i11;
        boolean z11;
        ChannelIterator<Object> it;
        InterfaceC36823q interfaceC36823q2;
        ChannelIterator<Object> it2;
        InterfaceC36823q interfaceC36823q3;
        Object objMo151332b;
        Object objM143544l = C35460b.m143544l();
        int i12 = this.label;
        if (i12 != 0) {
            if (i12 != 1) {
                if (i12 != 2) {
                    if (i12 == 3) {
                        it2 = (ChannelIterator) this.L$1;
                        interfaceC36823q3 = (InterfaceC36823q) this.L$0;
                        C35328a1.m140697n(obj);
                        interfaceC36823q = interfaceC36823q3;
                        this.L$0 = interfaceC36823q;
                        this.L$1 = it2;
                        this.label = 2;
                        objMo151332b = it2.mo151332b(this);
                        if (objMo151332b != objM143544l) {
                            interfaceC36823q3 = interfaceC36823q;
                            obj = objMo151332b;
                            if (!((Boolean) obj).booleanValue()) {
                                Object next = it2.next();
                                this.L$0 = interfaceC36823q3;
                                this.L$1 = it2;
                                this.label = 3;
                            } else {
                                return C35487h2.f133515a;
                            }
                        }
                        return objM143544l;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it2 = (ChannelIterator) this.L$1;
                interfaceC36823q3 = (InterfaceC36823q) this.L$0;
                C35328a1.m140697n(obj);
                if (!((Boolean) obj).booleanValue()) {
                }
            } else {
                i11 = this.I$0;
                it = (ChannelIterator) this.L$1;
                interfaceC36823q2 = (InterfaceC36823q) this.L$0;
                C35328a1.m140697n(obj);
                if (((Boolean) obj).booleanValue()) {
                    it.next();
                    i11--;
                }
                interfaceC36823q = interfaceC36823q2;
                it2 = this.$this_drop.iterator();
                this.L$0 = interfaceC36823q;
                this.L$1 = it2;
                this.label = 2;
                objMo151332b = it2.mo151332b(this);
                if (objMo151332b != objM143544l) {
                }
                return objM143544l;
            }
        } else {
            C35328a1.m140697n(obj);
            interfaceC36823q = (InterfaceC36823q) this.L$0;
            i11 = this.f136776$n;
            if (i11 >= 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                if (i11 > 0) {
                    it = this.$this_drop.iterator();
                    interfaceC36823q2 = interfaceC36823q;
                    this.L$0 = interfaceC36823q2;
                    this.L$1 = it;
                    this.I$0 = i11;
                    this.label = 1;
                    obj = it.mo151332b(this);
                }
                it2 = this.$this_drop.iterator();
                this.L$0 = interfaceC36823q;
                this.L$1 = it2;
                this.label = 2;
                objMo151332b = it2.mo151332b(this);
                if (objMo151332b != objM143544l) {
                }
                return objM143544l;
            }
            throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
        }
    }
}
