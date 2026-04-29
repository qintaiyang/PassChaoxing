package kotlinx.coroutines.flow;

import h50.InterfaceC33546d;
import hk.C33666o;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.collections.C35378g0;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.C36859f2;
import kotlinx.coroutines.InterfaceC36798c2;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.AbstractC36965a;
import kotlinx.coroutines.flow.internal.C36976l;
import kotlinx.coroutines.flow.internal.InterfaceC36973i;
import kotlinx.coroutines.internal.C37063p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38939x;
import p775n3.C37860b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nStateFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowImpl\n+ 2 Symbol.kt\nkotlinx/coroutines/internal/Symbol\n+ 3 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 4 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 6 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,428:1\n18#2:429\n18#2:443\n28#3,4:430\n28#3,4:437\n20#4:434\n20#4:441\n13579#5,2:435\n329#6:442\n*S KotlinDebug\n*F\n+ 1 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowImpl\n*L\n315#1:429\n396#1:443\n324#1:430,4\n352#1:437,4\n324#1:434\n352#1:441\n348#1:435,2\n385#1:442\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class StateFlowImpl<T> extends AbstractC36965a<C36993w> implements InterfaceC36980j<T>, InterfaceC36947a<T>, InterfaceC36973i<T> {

    /* renamed from: f */
    @NotNull
    public static final AtomicReferenceFieldUpdater f137072f = AtomicReferenceFieldUpdater.newUpdater(StateFlowImpl.class, Object.class, "_state");

    @InterfaceC38939x
    @Nullable
    private volatile Object _state;

    /* renamed from: e */
    public int f137073e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.StateFlowImpl", m135786f = "StateFlow.kt", m135787i = {0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2}, m135788l = {C37860b.f139807b, 396, 401}, m135789m = C33666o.f128687U, m135790n = {"this", "collector", "slot", "this", "collector", "slot", "collectorJob", "newState", "this", "collector", "slot", "collectorJob", "oldState"}, m135791s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4"})
    /* renamed from: kotlinx.coroutines.flow.StateFlowImpl$collect$1 */
    public static final class C369451 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ StateFlowImpl<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C369451(StateFlowImpl<T> stateFlowImpl, InterfaceC35446e<? super C369451> interfaceC35446e) {
            super(interfaceC35446e);
            this.this$0 = stateFlowImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.collect(null, this);
        }
    }

    /* renamed from: r */
    public final boolean m152064r(Object obj, Object obj2) {
        int i11;
        C36993w[] c36993wArrM152271n;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f137072f;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !C35645f0.m144267g(obj3, obj)) {
                return false;
            }
            if (C35645f0.m144267g(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i12 = this.f137073e;
            if ((i12 & 1) != 0) {
                this.f137073e = i12 + 2;
                return true;
            }
            int i13 = i12 + 1;
            this.f137073e = i13;
            C36993w[] c36993wArrM152271n2 = m152271n();
            C35487h2 c35487h2 = C35487h2.f133515a;
            while (true) {
                C36993w[] c36993wArr = c36993wArrM152271n2;
                if (c36993wArr != null) {
                    for (C36993w c36993w : c36993wArr) {
                        if (c36993w != null) {
                            c36993w.m152311h();
                        }
                    }
                }
                synchronized (this) {
                    i11 = this.f137073e;
                    if (i11 == i13) {
                        this.f137073e = i13 + 1;
                        return true;
                    }
                    c36993wArrM152271n = m152271n();
                    C35487h2 c35487h22 = C35487h2.f133515a;
                }
                c36993wArrM152271n2 = c36993wArrM152271n;
                i13 = i11;
            }
        }
    }

    @Override // kotlinx.coroutines.flow.InterfaceC36955i
    /* renamed from: b */
    public void mo152051b() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0094, code lost:
    
        if (((kotlinx.coroutines.flow.SubscribedFlowCollector) r11).m152065a(r0) == r1) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00bd, code lost:
    
        if (kotlin.jvm.internal.C35645f0.m144267g(r11, r12) == false) goto L42;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:36:0x00ac, B:52:0x00e0], limit reached: 56 */
    /* JADX WARN: Path cross not found for [B:40:0x00b9, B:42:0x00bf], limit reached: 56 */
    /* JADX WARN: Path cross not found for [B:42:0x00bf, B:40:0x00b9], limit reached: 56 */
    /* JADX WARN: Path cross not found for [B:42:0x00bf, B:50:0x00da], limit reached: 56 */
    /* JADX WARN: Path cross not found for [B:52:0x00e0, B:36:0x00ac], limit reached: 56 */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b4 A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:14:0x003e, B:36:0x00ac, B:38:0x00b4, B:40:0x00b9, B:50:0x00da, B:52:0x00e0, B:42:0x00bf, B:46:0x00c6, B:21:0x0061, B:24:0x0074, B:35:0x009d), top: B:57:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b9 A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:14:0x003e, B:36:0x00ac, B:38:0x00b4, B:40:0x00b9, B:50:0x00da, B:52:0x00e0, B:42:0x00bf, B:46:0x00c6, B:21:0x0061, B:24:0x0074, B:35:0x009d), top: B:57:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e0 A[Catch: all -> 0x0043, TRY_LEAVE, TryCatch #0 {all -> 0x0043, blocks: (B:14:0x003e, B:36:0x00ac, B:38:0x00b4, B:40:0x00b9, B:50:0x00da, B:52:0x00e0, B:42:0x00bf, B:46:0x00c6, B:21:0x0061, B:24:0x0074, B:35:0x009d), top: B:57:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r12v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v2, types: [kotlinx.coroutines.flow.internal.c] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x00de -> B:36:0x00ac). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x00f0 -> B:36:0x00ac). Please report as a decompilation issue!!! */
    @Override // kotlinx.coroutines.flow.InterfaceC36984n, kotlinx.coroutines.flow.InterfaceC36951e
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(@NotNull InterfaceC36952f<? super T> interfaceC36952f, @NotNull InterfaceC35446e<?> interfaceC35446e) throws Throwable {
        C369451 c369451;
        StateFlowImpl<T> stateFlowImpl;
        C36993w c36993w;
        InterfaceC36952f interfaceC36952f2;
        InterfaceC36798c2 interfaceC36798c2;
        Object obj;
        C36993w c36993w2;
        boolean zM152312i;
        T t11;
        if (interfaceC35446e instanceof C369451) {
            c369451 = (C369451) interfaceC35446e;
            int i11 = c369451.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c369451.label = i11 - Integer.MIN_VALUE;
            } else {
                c369451 = new C369451(this, interfaceC35446e);
            }
        }
        Object obj2 = c369451.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = c369451.label;
        ?? r62 = 1;
        try {
            if (i12 == 0) {
                C35328a1.m140697n(obj2);
                C36993w c36993wM152267h = m152267h();
                try {
                    if (interfaceC36952f instanceof SubscribedFlowCollector) {
                        c369451.L$0 = this;
                        c369451.L$1 = interfaceC36952f;
                        c369451.L$2 = c36993wM152267h;
                        c369451.label = 1;
                    }
                    stateFlowImpl = this;
                    c36993w = c36993wM152267h;
                } catch (Throwable th2) {
                    th = th2;
                    stateFlowImpl = this;
                    r62 = c36993wM152267h;
                    stateFlowImpl.m152269l(r62);
                    throw th;
                }
            } else if (i12 == 1) {
                C36993w c36993w3 = (C36993w) c369451.L$2;
                interfaceC36952f = (InterfaceC36952f) c369451.L$1;
                stateFlowImpl = (StateFlowImpl) c369451.L$0;
                C35328a1.m140697n(obj2);
                c36993w = c36993w3;
            } else if (i12 == 2) {
                obj = c369451.L$4;
                interfaceC36798c2 = (InterfaceC36798c2) c369451.L$3;
                C36993w c36993w4 = (C36993w) c369451.L$2;
                interfaceC36952f2 = (InterfaceC36952f) c369451.L$1;
                stateFlowImpl = (StateFlowImpl) c369451.L$0;
                C35328a1.m140697n(obj2);
                c36993w2 = c36993w4;
                zM152312i = c36993w2.m152312i();
                r62 = c36993w2;
                if (!zM152312i) {
                }
                ?? r12 = f137072f.get(stateFlowImpl);
                if (interfaceC36798c2 != null) {
                }
                if (obj != null) {
                }
                if (r12 != C36976l.f137128a) {
                }
                c369451.L$0 = stateFlowImpl;
                c369451.L$1 = interfaceC36952f2;
                c369451.L$2 = r62;
                c369451.L$3 = interfaceC36798c2;
                c369451.L$4 = r12;
                c369451.label = 2;
                if (interfaceC36952f2.emit(t11, c369451) != objM143544l) {
                }
            } else {
                if (i12 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj = c369451.L$4;
                interfaceC36798c2 = (InterfaceC36798c2) c369451.L$3;
                C36993w c36993w5 = (C36993w) c369451.L$2;
                interfaceC36952f2 = (InterfaceC36952f) c369451.L$1;
                stateFlowImpl = (StateFlowImpl) c369451.L$0;
                C35328a1.m140697n(obj2);
                r62 = c36993w5;
                ?? r122 = f137072f.get(stateFlowImpl);
                if (interfaceC36798c2 != null) {
                    C36859f2.m151757A(interfaceC36798c2);
                }
                if (obj != null) {
                    c36993w2 = r62;
                }
                t11 = r122 != C36976l.f137128a ? null : r122;
                c369451.L$0 = stateFlowImpl;
                c369451.L$1 = interfaceC36952f2;
                c369451.L$2 = r62;
                c369451.L$3 = interfaceC36798c2;
                c369451.L$4 = r122;
                c369451.label = 2;
                if (interfaceC36952f2.emit(t11, c369451) != objM143544l) {
                    return objM143544l;
                }
                obj = r122;
                c36993w2 = r62;
                zM152312i = c36993w2.m152312i();
                r62 = c36993w2;
                if (!zM152312i) {
                    c369451.L$0 = stateFlowImpl;
                    c369451.L$1 = interfaceC36952f2;
                    c369451.L$2 = c36993w2;
                    c369451.L$3 = interfaceC36798c2;
                    c369451.L$4 = obj;
                    c369451.label = 3;
                    Object objM152308e = c36993w2.m152308e(c369451);
                    r62 = c36993w2;
                    if (objM152308e != objM143544l) {
                    }
                    return objM143544l;
                }
                ?? r1222 = f137072f.get(stateFlowImpl);
                if (interfaceC36798c2 != null) {
                }
                if (obj != null) {
                }
                if (r1222 != C36976l.f137128a) {
                }
                c369451.L$0 = stateFlowImpl;
                c369451.L$1 = interfaceC36952f2;
                c369451.L$2 = r62;
                c369451.L$3 = interfaceC36798c2;
                c369451.L$4 = r1222;
                c369451.label = 2;
                if (interfaceC36952f2.emit(t11, c369451) != objM143544l) {
                }
            }
            interfaceC36952f2 = interfaceC36952f;
            interfaceC36798c2 = (InterfaceC36798c2) c369451.getContext().get(InterfaceC36798c2.f136715y0);
            obj = null;
            r62 = c36993w;
            ?? r12222 = f137072f.get(stateFlowImpl);
            if (interfaceC36798c2 != null) {
            }
            if (obj != null) {
            }
            if (r12222 != C36976l.f137128a) {
            }
            c369451.L$0 = stateFlowImpl;
            c369451.L$1 = interfaceC36952f2;
            c369451.L$2 = r62;
            c369451.L$3 = interfaceC36798c2;
            c369451.L$4 = r12222;
            c369451.label = 2;
            if (interfaceC36952f2.emit(t11, c369451) != objM143544l) {
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // kotlinx.coroutines.flow.InterfaceC36980j
    public boolean compareAndSet(T t11, T t12) {
        if (t11 == null) {
            t11 = (T) C36976l.f137128a;
        }
        if (t12 == null) {
            t12 = (T) C36976l.f137128a;
        }
        return m152064r(t11, t12);
    }

    @Override // kotlinx.coroutines.flow.InterfaceC36980j, kotlinx.coroutines.flow.InterfaceC36991u
    public T getValue() {
        C37063p0 c37063p0 = C36976l.f137128a;
        T t11 = (T) f137072f.get(this);
        if (t11 == c37063p0) {
            return null;
        }
        return t11;
    }

    @Override // kotlinx.coroutines.flow.internal.AbstractC36965a
    @NotNull
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public C36993w mo152055i() {
        return new C36993w();
    }

    @Override // kotlinx.coroutines.flow.internal.AbstractC36965a
    @NotNull
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public C36993w[] mo152056j(int i11) {
        return new C36993w[i11];
    }

    @Override // kotlinx.coroutines.flow.InterfaceC36980j
    public void setValue(T t11) {
        if (t11 == null) {
            t11 = (T) C36976l.f137128a;
        }
        m152064r(null, t11);
    }

    public StateFlowImpl(@NotNull Object obj) {
        this._state = obj;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC36984n
    @NotNull
    /* renamed from: a */
    public List<T> mo152049a() {
        return C35378g0.m142517l(getValue());
    }

    @Override // kotlinx.coroutines.flow.internal.InterfaceC36973i
    @NotNull
    /* renamed from: c */
    public InterfaceC36951e<T> mo152053c(@NotNull InterfaceC35450i interfaceC35450i, int i11, @NotNull BufferOverflow bufferOverflow) {
        return C36992v.m152302d(this, interfaceC35450i, i11, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.InterfaceC36955i
    /* renamed from: e */
    public boolean mo152054e(T t11) {
        setValue(t11);
        return true;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC36955i, kotlinx.coroutines.flow.InterfaceC36952f
    @Nullable
    public Object emit(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        setValue(t11);
        return C35487h2.f133515a;
    }

    /* renamed from: q */
    public static /* synthetic */ void m152061q() {
    }
}
