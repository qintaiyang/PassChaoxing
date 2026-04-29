package kotlinx.coroutines.channels;

import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p501d1.InterfaceC32369r;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$dropWhile$1", m135786f = "Deprecated.kt", m135787i = {0, 1, 1, 2, 3, 4}, m135788l = {InterfaceC32369r.f125207h1, InterfaceC32369r.f125210i1, InterfaceC32369r.f125213j1, InterfaceC32369r.f125222m1, 188}, m135789m = "invokeSuspend", m135790n = {"$this$produce", "$this$produce", "e", "$this$produce", "$this$produce", "$this$produce"}, m135791s = {"L$0", "L$0", "L$2", "L$0", "L$0", "L$0"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ChannelsKt__DeprecatedKt$dropWhile$1 extends SuspendLambda implements InterfaceC39214p<InterfaceC36823q<Object>, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ InterfaceC39214p<Object, InterfaceC35446e<? super Boolean>, Object> $predicate;
    final /* synthetic */ ReceiveChannel<Object> $this_dropWhile;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ChannelsKt__DeprecatedKt$dropWhile$1(ReceiveChannel<Object> receiveChannel, InterfaceC39214p<Object, ? super InterfaceC35446e<? super Boolean>, ? extends Object> interfaceC39214p, InterfaceC35446e<? super ChannelsKt__DeprecatedKt$dropWhile$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$this_dropWhile = receiveChannel;
        this.$predicate = interfaceC39214p;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        ChannelsKt__DeprecatedKt$dropWhile$1 channelsKt__DeprecatedKt$dropWhile$1 = new ChannelsKt__DeprecatedKt$dropWhile$1(this.$this_dropWhile, this.$predicate, interfaceC35446e);
        channelsKt__DeprecatedKt$dropWhile$1.L$0 = obj;
        return channelsKt__DeprecatedKt$dropWhile$1;
    }

    @Override // q50.InterfaceC39214p
    @Nullable
    public final Object invoke(@NotNull InterfaceC36823q<Object> interfaceC36823q, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((ChannelsKt__DeprecatedKt$dropWhile$1) create(interfaceC36823q, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ee, code lost:
    
        if (r4.mo151192x(r12, r11) == r0) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0062 A[PHI: r1 r8 r12
  0x0062: PHI (r1v3 kotlinx.coroutines.channels.ChannelIterator<java.lang.Object>) = 
  (r1v5 kotlinx.coroutines.channels.ChannelIterator<java.lang.Object>)
  (r1v15 kotlinx.coroutines.channels.ChannelIterator<java.lang.Object>)
 binds: [B:21:0x0080, B:17:0x0057] A[DONT_GENERATE, DONT_INLINE]
  0x0062: PHI (r8v1 kotlinx.coroutines.channels.q) = (r8v4 kotlinx.coroutines.channels.q), (r8v8 kotlinx.coroutines.channels.q) binds: [B:21:0x0080, B:17:0x0057] A[DONT_GENERATE, DONT_INLINE]
  0x0062: PHI (r12v3 java.lang.Object) = (r12v8 java.lang.Object), (r12v0 java.lang.Object) binds: [B:21:0x0080, B:17:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00a1 -> B:16:0x0055). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00ee -> B:10:0x0023). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        ChannelIterator<Object> it;
        InterfaceC36823q interfaceC36823q;
        InterfaceC36823q interfaceC36823q2;
        ChannelIterator<Object> it2;
        InterfaceC36823q interfaceC36823q3;
        ChannelIterator<Object> channelIterator;
        Object objMo151332b;
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        if (i11 != 4) {
                            if (i11 == 5) {
                                channelIterator = (ChannelIterator) this.L$1;
                                interfaceC36823q3 = (InterfaceC36823q) this.L$0;
                                C35328a1.m140697n(obj);
                                it2 = channelIterator;
                                interfaceC36823q2 = interfaceC36823q3;
                                this.L$0 = interfaceC36823q2;
                                this.L$1 = it2;
                                this.label = 4;
                                objMo151332b = it2.mo151332b(this);
                                if (objMo151332b != objM143544l) {
                                    InterfaceC36823q interfaceC36823q4 = interfaceC36823q2;
                                    channelIterator = it2;
                                    obj = objMo151332b;
                                    interfaceC36823q3 = interfaceC36823q4;
                                    if (!((Boolean) obj).booleanValue()) {
                                        Object next = channelIterator.next();
                                        this.L$0 = interfaceC36823q3;
                                        this.L$1 = channelIterator;
                                        this.label = 5;
                                    } else {
                                        return C35487h2.f133515a;
                                    }
                                }
                                return objM143544l;
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        channelIterator = (ChannelIterator) this.L$1;
                        interfaceC36823q3 = (InterfaceC36823q) this.L$0;
                        C35328a1.m140697n(obj);
                        if (!((Boolean) obj).booleanValue()) {
                        }
                    } else {
                        interfaceC36823q2 = (InterfaceC36823q) this.L$0;
                        C35328a1.m140697n(obj);
                        it2 = this.$this_dropWhile.iterator();
                        this.L$0 = interfaceC36823q2;
                        this.L$1 = it2;
                        this.label = 4;
                        objMo151332b = it2.mo151332b(this);
                        if (objMo151332b != objM143544l) {
                        }
                        return objM143544l;
                    }
                } else {
                    Object obj2 = this.L$2;
                    ChannelIterator<Object> channelIterator2 = (ChannelIterator) this.L$1;
                    InterfaceC36823q interfaceC36823q5 = (InterfaceC36823q) this.L$0;
                    C35328a1.m140697n(obj);
                    ChannelIterator<Object> channelIterator3 = channelIterator2;
                    Object obj3 = obj2;
                    it = channelIterator3;
                    if (((Boolean) obj).booleanValue()) {
                        this.L$0 = interfaceC36823q5;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 3;
                        if (interfaceC36823q5.mo151192x(obj3, this) != objM143544l) {
                            interfaceC36823q2 = interfaceC36823q5;
                            it2 = this.$this_dropWhile.iterator();
                            this.L$0 = interfaceC36823q2;
                            this.L$1 = it2;
                            this.label = 4;
                            objMo151332b = it2.mo151332b(this);
                            if (objMo151332b != objM143544l) {
                            }
                        }
                        return objM143544l;
                    }
                    interfaceC36823q = interfaceC36823q5;
                    this.L$0 = interfaceC36823q;
                    this.L$1 = it;
                    this.L$2 = null;
                    this.label = 1;
                    obj = it.mo151332b(this);
                    if (obj != objM143544l) {
                        InterfaceC36823q interfaceC36823q6 = interfaceC36823q;
                        ChannelIterator<Object> channelIterator4 = it;
                        interfaceC36823q2 = interfaceC36823q6;
                        if (((Boolean) obj).booleanValue()) {
                            Object next2 = channelIterator4.next();
                            InterfaceC39214p<Object, InterfaceC35446e<? super Boolean>, Object> interfaceC39214p = this.$predicate;
                            this.L$0 = interfaceC36823q2;
                            this.L$1 = channelIterator4;
                            this.L$2 = next2;
                            this.label = 2;
                            Object objInvoke = interfaceC39214p.invoke(next2, this);
                            if (objInvoke != objM143544l) {
                                channelIterator3 = channelIterator4;
                                obj3 = next2;
                                obj = objInvoke;
                                interfaceC36823q5 = interfaceC36823q2;
                                it = channelIterator3;
                                if (((Boolean) obj).booleanValue()) {
                                }
                            }
                        }
                        it2 = this.$this_dropWhile.iterator();
                        this.L$0 = interfaceC36823q2;
                        this.L$1 = it2;
                        this.label = 4;
                        objMo151332b = it2.mo151332b(this);
                        if (objMo151332b != objM143544l) {
                        }
                    }
                    return objM143544l;
                }
            } else {
                it = (ChannelIterator) this.L$1;
                interfaceC36823q = (InterfaceC36823q) this.L$0;
                C35328a1.m140697n(obj);
                InterfaceC36823q interfaceC36823q62 = interfaceC36823q;
                ChannelIterator<Object> channelIterator42 = it;
                interfaceC36823q2 = interfaceC36823q62;
                if (((Boolean) obj).booleanValue()) {
                }
                it2 = this.$this_dropWhile.iterator();
                this.L$0 = interfaceC36823q2;
                this.L$1 = it2;
                this.label = 4;
                objMo151332b = it2.mo151332b(this);
                if (objMo151332b != objM143544l) {
                }
                return objM143544l;
            }
        } else {
            C35328a1.m140697n(obj);
            InterfaceC36823q interfaceC36823q7 = (InterfaceC36823q) this.L$0;
            it = this.$this_dropWhile.iterator();
            interfaceC36823q = interfaceC36823q7;
            this.L$0 = interfaceC36823q;
            this.L$1 = it;
            this.L$2 = null;
            this.label = 1;
            obj = it.mo151332b(this);
            if (obj != objM143544l) {
            }
            return objM143544l;
        }
    }
}
