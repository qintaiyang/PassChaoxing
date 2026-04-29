package kotlinx.coroutines.channels;

import com.chaoxing.input.ime.widget.RimeInputLayout;
import h50.InterfaceC33546d;
import java.util.HashSet;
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
@InterfaceC33546d(m135785c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$distinctBy$1", m135786f = "Deprecated.kt", m135787i = {0, 0, 1, 1, 1, 2, 2, 2}, m135788l = {RimeInputLayout.f24678m, 388, 390}, m135789m = "invokeSuspend", m135790n = {"$this$produce", "keys", "$this$produce", "keys", "e", "$this$produce", "keys", "k"}, m135791s = {"L$0", "L$1", "L$0", "L$1", "L$3", "L$0", "L$1", "L$3"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ChannelsKt__DeprecatedKt$distinctBy$1<E> extends SuspendLambda implements InterfaceC39214p<InterfaceC36823q<? super E>, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ InterfaceC39214p<E, InterfaceC35446e<? super K>, Object> $selector;
    final /* synthetic */ ReceiveChannel<E> $this_distinctBy;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ChannelsKt__DeprecatedKt$distinctBy$1(ReceiveChannel<? extends E> receiveChannel, InterfaceC39214p<? super E, ? super InterfaceC35446e<? super K>, ? extends Object> interfaceC39214p, InterfaceC35446e<? super ChannelsKt__DeprecatedKt$distinctBy$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$this_distinctBy = receiveChannel;
        this.$selector = interfaceC39214p;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        ChannelsKt__DeprecatedKt$distinctBy$1 channelsKt__DeprecatedKt$distinctBy$1 = new ChannelsKt__DeprecatedKt$distinctBy$1(this.$this_distinctBy, this.$selector, interfaceC35446e);
        channelsKt__DeprecatedKt$distinctBy$1.L$0 = obj;
        return channelsKt__DeprecatedKt$distinctBy$1;
    }

    @Override // q50.InterfaceC39214p
    @Nullable
    public final Object invoke(@NotNull InterfaceC36823q<? super E> interfaceC36823q, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((ChannelsKt__DeprecatedKt$distinctBy$1) create(interfaceC36823q, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x007a A[PHI: r1 r5 r6 r11
  0x007a: PHI (r1v5 kotlinx.coroutines.channels.ChannelIterator<E>) = (r1v6 kotlinx.coroutines.channels.ChannelIterator<E>), (r1v11 kotlinx.coroutines.channels.ChannelIterator<E>) binds: [B:14:0x0077, B:11:0x0042] A[DONT_GENERATE, DONT_INLINE]
  0x007a: PHI (r5v6 java.util.HashSet) = (r5v8 java.util.HashSet), (r5v12 java.util.HashSet) binds: [B:14:0x0077, B:11:0x0042] A[DONT_GENERATE, DONT_INLINE]
  0x007a: PHI (r6v3 kotlinx.coroutines.channels.q) = (r6v5 kotlinx.coroutines.channels.q), (r6v10 kotlinx.coroutines.channels.q) binds: [B:14:0x0077, B:11:0x0042] A[DONT_GENERATE, DONT_INLINE]
  0x007a: PHI (r11v4 java.lang.Object) = (r11v11 java.lang.Object), (r11v0 java.lang.Object) binds: [B:14:0x0077, B:11:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00be  */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.util.Collection] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00a2 -> B:29:0x00bb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00b5 -> B:28:0x00b7). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        HashSet hashSet;
        ChannelIterator<E> it;
        InterfaceC36823q interfaceC36823q;
        InterfaceC36823q interfaceC36823q2;
        HashSet hashSet2;
        E e11;
        boolean zContains;
        HashSet hashSet3;
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 == 3) {
                        Object obj2 = this.L$3;
                        ChannelIterator<E> channelIterator = (ChannelIterator) this.L$2;
                        HashSet hashSet4 = (HashSet) this.L$1;
                        interfaceC36823q2 = (InterfaceC36823q) this.L$0;
                        C35328a1.m140697n(obj);
                        ?? r62 = hashSet4;
                        r62.add(obj2);
                        it = channelIterator;
                        hashSet3 = r62;
                        hashSet = hashSet3;
                        interfaceC36823q = interfaceC36823q2;
                        this.L$0 = interfaceC36823q;
                        this.L$1 = hashSet;
                        this.L$2 = it;
                        this.L$3 = null;
                        this.label = 1;
                        obj = it.mo151332b(this);
                        if (obj != objM143544l) {
                            if (!((Boolean) obj).booleanValue()) {
                                E next = it.next();
                                InterfaceC39214p interfaceC39214p = this.$selector;
                                this.L$0 = interfaceC36823q;
                                this.L$1 = hashSet;
                                this.L$2 = it;
                                this.L$3 = next;
                                this.label = 2;
                                Object objInvoke = interfaceC39214p.invoke(next, this);
                                if (objInvoke != objM143544l) {
                                    HashSet hashSet5 = hashSet;
                                    e11 = next;
                                    obj = objInvoke;
                                    interfaceC36823q2 = interfaceC36823q;
                                    hashSet2 = hashSet5;
                                    zContains = hashSet2.contains(obj);
                                    hashSet3 = hashSet2;
                                    if (!zContains) {
                                        this.L$0 = interfaceC36823q2;
                                        this.L$1 = hashSet2;
                                        this.L$2 = it;
                                        this.L$3 = obj;
                                        this.label = 3;
                                        if (interfaceC36823q2.mo151192x(e11, this) != objM143544l) {
                                            channelIterator = it;
                                            obj2 = obj;
                                            r62 = hashSet2;
                                            r62.add(obj2);
                                            it = channelIterator;
                                            hashSet3 = r62;
                                        }
                                    }
                                    hashSet = hashSet3;
                                    interfaceC36823q = interfaceC36823q2;
                                    this.L$0 = interfaceC36823q;
                                    this.L$1 = hashSet;
                                    this.L$2 = it;
                                    this.L$3 = null;
                                    this.label = 1;
                                    obj = it.mo151332b(this);
                                    if (obj != objM143544l) {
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
                ?? r12 = this.L$3;
                ChannelIterator<E> channelIterator2 = (ChannelIterator) this.L$2;
                HashSet hashSet6 = (HashSet) this.L$1;
                interfaceC36823q2 = (InterfaceC36823q) this.L$0;
                C35328a1.m140697n(obj);
                e11 = r12;
                it = channelIterator2;
                hashSet2 = hashSet6;
                zContains = hashSet2.contains(obj);
                hashSet3 = hashSet2;
                if (!zContains) {
                }
                hashSet = hashSet3;
                interfaceC36823q = interfaceC36823q2;
                this.L$0 = interfaceC36823q;
                this.L$1 = hashSet;
                this.L$2 = it;
                this.L$3 = null;
                this.label = 1;
                obj = it.mo151332b(this);
                if (obj != objM143544l) {
                }
                return objM143544l;
            }
            it = (ChannelIterator) this.L$2;
            hashSet = (HashSet) this.L$1;
            interfaceC36823q = (InterfaceC36823q) this.L$0;
            C35328a1.m140697n(obj);
            if (!((Boolean) obj).booleanValue()) {
            }
        } else {
            C35328a1.m140697n(obj);
            InterfaceC36823q interfaceC36823q3 = (InterfaceC36823q) this.L$0;
            HashSet hashSet7 = new HashSet();
            hashSet = hashSet7;
            it = this.$this_distinctBy.iterator();
            interfaceC36823q = interfaceC36823q3;
            this.L$0 = interfaceC36823q;
            this.L$1 = hashSet;
            this.L$2 = it;
            this.L$3 = null;
            this.label = 1;
            obj = it.mo151332b(this);
            if (obj != objM143544l) {
            }
            return objM143544l;
        }
    }
}
