package kotlinx.coroutines.flow.internal;

import h50.InterfaceC33546d;
import java.util.ArrayList;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.collections.C35411r0;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.C37115p0;
import kotlinx.coroutines.C37125r0;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.InterfaceC37110o0;
import kotlinx.coroutines.InterfaceC37239y1;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.InterfaceC36823q;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.C36953g;
import kotlinx.coroutines.flow.InterfaceC36951e;
import kotlinx.coroutines.flow.InterfaceC36952f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nChannelFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChannelFlow.kt\nkotlinx/coroutines/flow/internal/ChannelFlow\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,245:1\n1#2:246\n*E\n"})
@InterfaceC37239y1
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class ChannelFlow<T> implements InterfaceC36973i<T> {

    /* renamed from: a */
    @InterfaceC38922g
    @NotNull
    public final InterfaceC35450i f137084a;

    /* renamed from: b */
    @InterfaceC38922g
    public final int f137085b;

    /* renamed from: c */
    @InterfaceC38922g
    @NotNull
    public final BufferOverflow f137086c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.internal.ChannelFlow$collect$2", m135786f = "ChannelFlow.kt", m135787i = {}, m135788l = {123}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: kotlinx.coroutines.flow.internal.ChannelFlow$collect$2 */
    public static final class C369562 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
        final /* synthetic */ InterfaceC36952f<T> $collector;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ ChannelFlow<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C369562(InterfaceC36952f<? super T> interfaceC36952f, ChannelFlow<T> channelFlow, InterfaceC35446e<? super C369562> interfaceC35446e) {
            super(2, interfaceC35446e);
            this.$collector = interfaceC36952f;
            this.this$0 = channelFlow;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
            C369562 c369562 = new C369562(this.$collector, this.this$0, interfaceC35446e);
            c369562.L$0 = obj;
            return c369562;
        }

        @Override // q50.InterfaceC39214p
        @Nullable
        public final Object invoke(@NotNull InterfaceC37110o0 interfaceC37110o0, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            return ((C369562) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objM143544l = C35460b.m143544l();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 == 1) {
                    C35328a1.m140697n(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                C35328a1.m140697n(obj);
                InterfaceC37110o0 interfaceC37110o0 = (InterfaceC37110o0) this.L$0;
                InterfaceC36952f<T> interfaceC36952f = this.$collector;
                ReceiveChannel<T> receiveChannelMo152068m = this.this$0.mo152068m(interfaceC37110o0);
                this.label = 1;
                if (C36953g.m152191l0(interfaceC36952f, receiveChannelMo152068m, this) == objM143544l) {
                    return objM143544l;
                }
            }
            return C35487h2.f133515a;
        }
    }

    @Nullable
    /* renamed from: d */
    public String mo152066d() {
        return null;
    }

    @Nullable
    /* renamed from: h */
    public abstract Object mo151789h(@NotNull InterfaceC36823q<? super T> interfaceC36823q, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e);

    @NotNull
    /* renamed from: i */
    public abstract ChannelFlow<T> mo151790i(@NotNull InterfaceC35450i interfaceC35450i, int i11, @NotNull BufferOverflow bufferOverflow);

    @Nullable
    /* renamed from: j */
    public InterfaceC36951e<T> mo152067j() {
        return null;
    }

    /* renamed from: g */
    public static /* synthetic */ <T> Object m152244g(ChannelFlow<T> channelFlow, InterfaceC36952f<? super T> interfaceC36952f, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        Object objM152719g = C37115p0.m152719g(new C369562(interfaceC36952f, channelFlow, null), interfaceC35446e);
        return objM152719g == C35460b.m143544l() ? objM152719g : C35487h2.f133515a;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0013  */
    @Override // kotlinx.coroutines.flow.internal.InterfaceC36973i
    @NotNull
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC36951e<T> mo152053c(@NotNull InterfaceC35450i interfaceC35450i, int i11, @NotNull BufferOverflow bufferOverflow) {
        InterfaceC35450i interfaceC35450iPlus = interfaceC35450i.plus(this.f137084a);
        if (bufferOverflow == BufferOverflow.SUSPEND) {
            int i12 = this.f137085b;
            if (i12 != -3) {
                if (i11 != -3) {
                    if (i12 != -2) {
                        if (i11 == -2) {
                            i11 = i12;
                        } else {
                            i11 += i12;
                            if (i11 < 0) {
                                i11 = Integer.MAX_VALUE;
                            }
                        }
                    }
                }
            }
            bufferOverflow = this.f137086c;
        }
        return (C35645f0.m144267g(interfaceC35450iPlus, this.f137084a) && i11 == this.f137085b && bufferOverflow == this.f137086c) ? this : mo151790i(interfaceC35450iPlus, i11, bufferOverflow);
    }

    @NotNull
    /* renamed from: k */
    public final InterfaceC39214p<InterfaceC36823q<? super T>, InterfaceC35446e<? super C35487h2>, Object> m152245k() {
        return new ChannelFlow$collectToFun$1(this, null);
    }

    /* renamed from: l */
    public final int m152246l() {
        int i11 = this.f137085b;
        if (i11 == -3) {
            return -2;
        }
        return i11;
    }

    @NotNull
    /* renamed from: m */
    public ReceiveChannel<T> mo152068m(@NotNull InterfaceC37110o0 interfaceC37110o0) {
        return ProduceKt.m151454g(interfaceC37110o0, this.f137084a, m152246l(), this.f137086c, CoroutineStart.ATOMIC, null, m152245k(), 16, null);
    }

    @NotNull
    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strMo152066d = mo152066d();
        if (strMo152066d != null) {
            arrayList.add(strMo152066d);
        }
        if (this.f137084a != EmptyCoroutineContext.INSTANCE) {
            arrayList.add("context=" + this.f137084a);
        }
        if (this.f137085b != -3) {
            arrayList.add("capacity=" + this.f137085b);
        }
        if (this.f137086c != BufferOverflow.SUSPEND) {
            arrayList.add("onBufferOverflow=" + this.f137086c);
        }
        return C37125r0.m152748a(this) + '[' + C35411r0.m143370r3(arrayList, ", ", null, null, 0, null, null, 62, null) + ']';
    }

    public ChannelFlow(@NotNull InterfaceC35450i interfaceC35450i, int i11, @NotNull BufferOverflow bufferOverflow) {
        this.f137084a = interfaceC35450i;
        this.f137085b = i11;
        this.f137086c = bufferOverflow;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC36951e
    @Nullable
    public Object collect(@NotNull InterfaceC36952f<? super T> interfaceC36952f, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return m152244g(this, interfaceC36952f, interfaceC35446e);
    }
}
