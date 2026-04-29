package kotlinx.coroutines.flow;

import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.InterfaceC37110o0;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.internal.C36976l;
import kotlinx.coroutines.internal.C37063p0;
import kotlinx.coroutines.selects.C37195a;
import kotlinx.coroutines.selects.SelectImplementation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import q50.InterfaceC39215q;

/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$debounceInternal$1\n+ 2 Symbol.kt\nkotlinx/coroutines/internal/Symbol\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Select.kt\nkotlinx/coroutines/selects/SelectKt\n*L\n1#1,415:1\n18#2:416\n18#2:418\n1#3:417\n55#4,8:419\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$debounceInternal$1\n*L\n218#1:416\n221#1:418\n228#1:419,8\n*E\n"})
@InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1", m135786f = "Delay.kt", m135787i = {0, 0, 0, 0, 1, 1, 1}, m135788l = {221, 426}, m135789m = "invokeSuspend", m135790n = {"downstream", "values", "lastValue", "timeoutMillis", "downstream", "values", "lastValue"}, m135791s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__DelayKt$debounceInternal$1<T> extends SuspendLambda implements InterfaceC39215q<InterfaceC37110o0, InterfaceC36952f<? super T>, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ InterfaceC36951e<T> $this_debounceInternal;
    final /* synthetic */ InterfaceC39210l<T, Long> $timeoutMillisSelector;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__DelayKt$debounceInternal$1(InterfaceC39210l<? super T, Long> interfaceC39210l, InterfaceC36951e<? extends T> interfaceC36951e, InterfaceC35446e<? super FlowKt__DelayKt$debounceInternal$1> interfaceC35446e) {
        super(3, interfaceC35446e);
        this.$timeoutMillisSelector = interfaceC39210l;
        this.$this_debounceInternal = interfaceC36951e;
    }

    @Override // q50.InterfaceC39215q
    @Nullable
    public final Object invoke(@NotNull InterfaceC37110o0 interfaceC37110o0, @NotNull InterfaceC36952f<? super T> interfaceC36952f, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        FlowKt__DelayKt$debounceInternal$1 flowKt__DelayKt$debounceInternal$1 = new FlowKt__DelayKt$debounceInternal$1(this.$timeoutMillisSelector, this.$this_debounceInternal, interfaceC35446e);
        flowKt__DelayKt$debounceInternal$1.L$0 = interfaceC37110o0;
        flowKt__DelayKt$debounceInternal$1.L$1 = interfaceC36952f;
        return flowKt__DelayKt$debounceInternal$1.invokeSuspend(C35487h2.f133515a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a0, code lost:
    
        if (r7.emit(r15, r14) == r0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e4, code lost:
    
        if (r7.mo153050y(r14) != r0) goto L7;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a5 A[PHI: r1 r5 r6 r7
  0x00a5: PHI (r1v3 kotlin.jvm.internal.Ref$LongRef) = (r1v5 kotlin.jvm.internal.Ref$LongRef), (r1v7 kotlin.jvm.internal.Ref$LongRef), (r1v7 kotlin.jvm.internal.Ref$LongRef) binds: [B:29:0x00a3, B:15:0x006e, B:22:0x008b] A[DONT_GENERATE, DONT_INLINE]
  0x00a5: PHI (r5v3 kotlin.jvm.internal.Ref$ObjectRef) = 
  (r5v5 kotlin.jvm.internal.Ref$ObjectRef)
  (r5v6 kotlin.jvm.internal.Ref$ObjectRef)
  (r5v6 kotlin.jvm.internal.Ref$ObjectRef)
 binds: [B:29:0x00a3, B:15:0x006e, B:22:0x008b] A[DONT_GENERATE, DONT_INLINE]
  0x00a5: PHI (r6v2 kotlinx.coroutines.channels.ReceiveChannel) = 
  (r6v4 kotlinx.coroutines.channels.ReceiveChannel)
  (r6v5 kotlinx.coroutines.channels.ReceiveChannel)
  (r6v5 kotlinx.coroutines.channels.ReceiveChannel)
 binds: [B:29:0x00a3, B:15:0x006e, B:22:0x008b] A[DONT_GENERATE, DONT_INLINE]
  0x00a5: PHI (r7v2 kotlinx.coroutines.flow.f) = (r7v4 kotlinx.coroutines.flow.f), (r7v5 kotlinx.coroutines.flow.f), (r7v5 kotlinx.coroutines.flow.f) binds: [B:29:0x00a3, B:15:0x006e, B:22:0x008b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e7  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00e4 -> B:7:0x001e). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Ref.ObjectRef objectRef;
        InterfaceC36952f interfaceC36952f;
        ReceiveChannel receiveChannel;
        Ref.LongRef longRef;
        Ref.ObjectRef objectRef2;
        ReceiveChannel receiveChannel2;
        InterfaceC36952f interfaceC36952f2;
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 == 2) {
                    objectRef2 = (Ref.ObjectRef) this.L$2;
                    receiveChannel2 = (ReceiveChannel) this.L$1;
                    interfaceC36952f2 = (InterfaceC36952f) this.L$0;
                    C35328a1.m140697n(obj);
                    interfaceC36952f = interfaceC36952f2;
                    receiveChannel = receiveChannel2;
                    objectRef = objectRef2;
                    if (objectRef.element != C36976l.f137130c) {
                        longRef = new Ref.LongRef();
                        T t11 = objectRef.element;
                        if (t11 != null) {
                            InterfaceC39210l<T, Long> interfaceC39210l = this.$timeoutMillisSelector;
                            C37063p0 c37063p0 = C36976l.f137128a;
                            if (t11 == c37063p0) {
                                t11 = null;
                            }
                            long jLongValue = interfaceC39210l.invoke(t11).longValue();
                            longRef.element = jLongValue;
                            if (jLongValue >= 0) {
                                if (jLongValue == 0) {
                                    T t12 = objectRef.element;
                                    if (t12 == c37063p0) {
                                        t12 = null;
                                    }
                                    this.L$0 = interfaceC36952f;
                                    this.L$1 = receiveChannel;
                                    this.L$2 = objectRef;
                                    this.L$3 = longRef;
                                    this.label = 1;
                                } else {
                                    Ref.LongRef longRef2 = longRef;
                                    objectRef2 = objectRef;
                                    receiveChannel2 = receiveChannel;
                                    interfaceC36952f2 = interfaceC36952f;
                                    SelectImplementation selectImplementation = new SelectImplementation(getContext());
                                    if (objectRef2.element != null) {
                                        C37195a.m153076a(selectImplementation, longRef2.element, new FlowKt__DelayKt$debounceInternal$1$3$1(interfaceC36952f2, objectRef2, null));
                                    }
                                    selectImplementation.mo153040b(receiveChannel2.mo151289f(), new FlowKt__DelayKt$debounceInternal$1$3$2(objectRef2, interfaceC36952f2, null));
                                    this.L$0 = interfaceC36952f2;
                                    this.L$1 = receiveChannel2;
                                    this.L$2 = objectRef2;
                                    this.L$3 = null;
                                    this.label = 2;
                                }
                                return objM143544l;
                            }
                            throw new IllegalArgumentException("Debounce timeout should not be negative");
                        }
                        if (objectRef.element != C36976l.f137130c) {
                            return C35487h2.f133515a;
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                longRef = (Ref.LongRef) this.L$3;
                objectRef = (Ref.ObjectRef) this.L$2;
                receiveChannel = (ReceiveChannel) this.L$1;
                interfaceC36952f = (InterfaceC36952f) this.L$0;
                C35328a1.m140697n(obj);
                objectRef.element = null;
                Ref.LongRef longRef22 = longRef;
                objectRef2 = objectRef;
                receiveChannel2 = receiveChannel;
                interfaceC36952f2 = interfaceC36952f;
                SelectImplementation selectImplementation2 = new SelectImplementation(getContext());
                if (objectRef2.element != null) {
                }
                selectImplementation2.mo153040b(receiveChannel2.mo151289f(), new FlowKt__DelayKt$debounceInternal$1$3$2(objectRef2, interfaceC36952f2, null));
                this.L$0 = interfaceC36952f2;
                this.L$1 = receiveChannel2;
                this.L$2 = objectRef2;
                this.L$3 = null;
                this.label = 2;
            }
        } else {
            C35328a1.m140697n(obj);
            InterfaceC37110o0 interfaceC37110o0 = (InterfaceC37110o0) this.L$0;
            InterfaceC36952f interfaceC36952f3 = (InterfaceC36952f) this.L$1;
            ReceiveChannel receiveChannelM151455h = ProduceKt.m151455h(interfaceC37110o0, null, 0, new FlowKt__DelayKt$debounceInternal$1$values$1(this.$this_debounceInternal, null), 3, null);
            objectRef = new Ref.ObjectRef();
            interfaceC36952f = interfaceC36952f3;
            receiveChannel = receiveChannelM151455h;
            if (objectRef.element != C36976l.f137130c) {
            }
        }
    }
}
