package kotlinx.coroutines.flow;

import h50.C33548f;
import h50.InterfaceC33546d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.Result;
import kotlin.collections.C35381h0;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.C36859f2;
import kotlinx.coroutines.C37114p;
import kotlinx.coroutines.C37124r;
import kotlinx.coroutines.InterfaceC36798c2;
import kotlinx.coroutines.InterfaceC37014g1;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.AbstractC36965a;
import kotlinx.coroutines.flow.internal.AbstractC36967c;
import kotlinx.coroutines.flow.internal.C36966b;
import kotlinx.coroutines.flow.internal.InterfaceC36973i;
import kotlinx.coroutines.internal.C37063p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSharedFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedFlow.kt\nkotlinx/coroutines/flow/SharedFlowImpl\n+ 2 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 3 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n+ 4 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 AbstractSharedFlow.kt\nkotlinx/coroutines/flow/internal/AbstractSharedFlow\n+ 7 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 8 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,731:1\n28#2,4:732\n28#2,4:738\n28#2,4:760\n28#2,4:767\n28#2,4:779\n28#2,4:793\n28#2,4:807\n20#3:736\n20#3:742\n20#3:764\n20#3:771\n20#3:783\n20#3:797\n20#3:811\n329#4:737\n1#5:743\n94#6,2:744\n96#6,2:747\n98#6:750\n94#6,2:772\n96#6,2:775\n98#6:778\n94#6,2:800\n96#6,2:803\n98#6:806\n13579#7:746\n13580#7:749\n13579#7:774\n13580#7:777\n13579#7:802\n13580#7:805\n314#8,9:751\n323#8,2:765\n314#8,9:784\n323#8,2:798\n*S KotlinDebug\n*F\n+ 1 SharedFlow.kt\nkotlinx/coroutines/flow/SharedFlowImpl\n*L\n351#1:732,4\n391#1:738,4\n485#1:760,4\n506#1:767,4\n626#1:779,4\n661#1:793,4\n689#1:807,4\n351#1:736\n391#1:742\n485#1:764\n506#1:771\n626#1:783\n661#1:797\n689#1:811\n373#1:737\n453#1:744,2\n453#1:747,2\n453#1:750\n529#1:772,2\n529#1:775,2\n529#1:778\n676#1:800,2\n676#1:803,2\n676#1:806\n453#1:746\n453#1:749\n529#1:774\n529#1:777\n676#1:802\n676#1:805\n483#1:751,9\n483#1:765,2\n660#1:784,9\n660#1:798,2\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class SharedFlowImpl<T> extends AbstractC36965a<C36986p> implements InterfaceC36955i<T>, InterfaceC36947a<T>, InterfaceC36973i<T> {

    /* renamed from: e */
    public final int f137055e;

    /* renamed from: f */
    public final int f137056f;

    /* renamed from: g */
    @NotNull
    public final BufferOverflow f137057g;

    /* renamed from: h */
    @Nullable
    public Object[] f137058h;

    /* renamed from: i */
    public long f137059i;

    /* renamed from: j */
    public long f137060j;

    /* renamed from: k */
    public int f137061k;

    /* renamed from: l */
    public int f137062l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.flow.SharedFlowImpl$a */
    public static final class C36941a implements InterfaceC37014g1 {

        /* renamed from: a */
        @InterfaceC38922g
        @NotNull
        public final SharedFlowImpl<?> f137063a;

        /* renamed from: b */
        @InterfaceC38922g
        public long f137064b;

        /* renamed from: c */
        @InterfaceC38922g
        @Nullable
        public final Object f137065c;

        /* renamed from: d */
        @InterfaceC38922g
        @NotNull
        public final InterfaceC35446e<C35487h2> f137066d;

        @Override // kotlinx.coroutines.InterfaceC37014g1
        public void dispose() {
            this.f137063a.m152027B(this);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public C36941a(@NotNull SharedFlowImpl<?> sharedFlowImpl, long j11, @Nullable Object obj, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            this.f137063a = sharedFlowImpl;
            this.f137064b = j11;
            this.f137065c = obj;
            this.f137066d = interfaceC35446e;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.SharedFlowImpl", m135786f = "SharedFlow.kt", m135787i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2}, m135788l = {372, 379, 382}, m135789m = "collect$suspendImpl", m135790n = {"$this", "collector", "slot", "$this", "collector", "slot", "collectorJob", "$this", "collector", "slot", "collectorJob"}, m135791s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
    /* renamed from: kotlinx.coroutines.flow.SharedFlowImpl$collect$1 */
    public static final class C369431<T> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ SharedFlowImpl<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C369431(SharedFlowImpl<T> sharedFlowImpl, InterfaceC35446e<? super C369431> interfaceC35446e) {
            super(interfaceC35446e);
            this.this$0 = sharedFlowImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedFlowImpl.m152011D(this.this$0, null, this);
        }
    }

    /* renamed from: B */
    public final void m152027B(C36941a c36941a) {
        synchronized (this) {
            if (c36941a.f137064b < m152037N()) {
                return;
            }
            Object[] objArr = this.f137058h;
            C35645f0.m144273m(objArr);
            if (C36985o.m152289f(objArr, c36941a.f137064b) != c36941a) {
                return;
            }
            C36985o.m152290g(objArr, c36941a.f137064b, C36985o.f137139a);
            m152028C();
            C35487h2 c35487h2 = C35487h2.f133515a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.Object, java.lang.Object[]] */
    /* renamed from: L */
    public final InterfaceC35446e<C35487h2>[] m152035L(InterfaceC35446e<C35487h2>[] interfaceC35446eArr) {
        AbstractC36967c[] abstractC36967cArr;
        C36986p c36986p;
        InterfaceC35446e<? super C35487h2> interfaceC35446e;
        int length = interfaceC35446eArr.length;
        if (this.f137119b != 0 && (abstractC36967cArr = this.f137118a) != null) {
            int length2 = abstractC36967cArr.length;
            int i11 = 0;
            interfaceC35446eArr = interfaceC35446eArr;
            while (i11 < length2) {
                AbstractC36967c abstractC36967c = abstractC36967cArr[i11];
                if (abstractC36967c != null && (interfaceC35446e = (c36986p = (C36986p) abstractC36967c).f137141b) != null && m152046X(c36986p) >= 0) {
                    int length3 = interfaceC35446eArr.length;
                    interfaceC35446eArr = interfaceC35446eArr;
                    if (length >= length3) {
                        ?? CopyOf = Arrays.copyOf(interfaceC35446eArr, Math.max(2, interfaceC35446eArr.length * 2));
                        C35645f0.m144275o(CopyOf, "copyOf(this, newSize)");
                        interfaceC35446eArr = CopyOf;
                    }
                    interfaceC35446eArr[length] = interfaceC35446e;
                    c36986p.f137141b = null;
                    length++;
                }
                i11++;
                interfaceC35446eArr = interfaceC35446eArr;
            }
        }
        return interfaceC35446eArr;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC36984n
    @NotNull
    /* renamed from: a */
    public List<T> mo152049a() {
        synchronized (this) {
            int iM152041S = m152041S();
            if (iM152041S == 0) {
                return C35381h0.m142535J();
            }
            ArrayList arrayList = new ArrayList(iM152041S);
            Object[] objArr = this.f137058h;
            C35645f0.m144273m(objArr);
            for (int i11 = 0; i11 < iM152041S; i11++) {
                arrayList.add(C36985o.m152289f(objArr, this.f137059i + i11));
            }
            return arrayList;
        }
    }

    @Override // kotlinx.coroutines.flow.InterfaceC36955i
    /* renamed from: b */
    public void mo152051b() throws Throwable {
        synchronized (this) {
            try {
                try {
                    m152048Z(m152036M(), this.f137060j, m152036M(), m152040R());
                    C35487h2 c35487h2 = C35487h2.f133515a;
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.flow.SharedFlowImpl$b */
    public /* synthetic */ class C36942b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f137067a;

        static {
            int[] iArr = new int[BufferOverflow.values().length];
            try {
                iArr[BufferOverflow.SUSPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BufferOverflow.DROP_LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BufferOverflow.DROP_OLDEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f137067a = iArr;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0093, code lost:
    
        if (((kotlinx.coroutines.flow.SubscribedFlowCollector) r9).m152065a(r0) == r1) goto L48;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ <T> Object m152011D(SharedFlowImpl<T> sharedFlowImpl, InterfaceC36952f<? super T> interfaceC36952f, InterfaceC35446e<?> interfaceC35446e) throws Throwable {
        C369431 c369431;
        SharedFlowImpl<T> sharedFlowImpl2;
        Throwable th2;
        C36986p c36986p;
        InterfaceC36952f<? super T> interfaceC36952f2;
        InterfaceC36798c2 interfaceC36798c2;
        InterfaceC36952f interfaceC36952f3;
        if (interfaceC35446e instanceof C369431) {
            c369431 = (C369431) interfaceC35446e;
            int i11 = c369431.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c369431.label = i11 - Integer.MIN_VALUE;
            } else {
                c369431 = new C369431(sharedFlowImpl, interfaceC35446e);
            }
        }
        Object obj = c369431.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = c369431.label;
        if (i12 != 0) {
            if (i12 == 1) {
                c36986p = (C36986p) c369431.L$2;
                InterfaceC36952f<? super T> interfaceC36952f4 = (InterfaceC36952f) c369431.L$1;
                SharedFlowImpl<T> sharedFlowImpl3 = (SharedFlowImpl) c369431.L$0;
                try {
                    C35328a1.m140697n(obj);
                    interfaceC36952f2 = interfaceC36952f4;
                    sharedFlowImpl = sharedFlowImpl3;
                    try {
                        interfaceC36798c2 = (InterfaceC36798c2) c369431.getContext().get(InterfaceC36798c2.f136715y0);
                        interfaceC36952f3 = interfaceC36952f2;
                    } catch (Throwable th3) {
                        sharedFlowImpl2 = sharedFlowImpl;
                        th2 = th3;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    sharedFlowImpl2 = sharedFlowImpl3;
                }
            } else {
                if (i12 != 2 && i12 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                InterfaceC36798c2 interfaceC36798c22 = (InterfaceC36798c2) c369431.L$3;
                c36986p = (C36986p) c369431.L$2;
                InterfaceC36952f interfaceC36952f5 = (InterfaceC36952f) c369431.L$1;
                sharedFlowImpl2 = (SharedFlowImpl) c369431.L$0;
                try {
                    C35328a1.m140697n(obj);
                    interfaceC36952f3 = interfaceC36952f5;
                    interfaceC36798c2 = interfaceC36798c22;
                    sharedFlowImpl = sharedFlowImpl2;
                } catch (Throwable th5) {
                    th2 = th5;
                }
            }
            sharedFlowImpl2.m152269l(c36986p);
            throw th2;
        }
        C35328a1.m140697n(obj);
        C36986p c36986pM152267h = sharedFlowImpl.m152267h();
        try {
            if (interfaceC36952f instanceof SubscribedFlowCollector) {
                c369431.L$0 = sharedFlowImpl;
                c369431.L$1 = interfaceC36952f;
                c369431.L$2 = c36986pM152267h;
                c369431.label = 1;
            }
            interfaceC36952f2 = interfaceC36952f;
            c36986p = c36986pM152267h;
            interfaceC36798c2 = (InterfaceC36798c2) c369431.getContext().get(InterfaceC36798c2.f136715y0);
            interfaceC36952f3 = interfaceC36952f2;
        } catch (Throwable th6) {
            sharedFlowImpl2 = sharedFlowImpl;
            th2 = th6;
            c36986p = c36986pM152267h;
        }
        while (true) {
            Object objM152047Y = sharedFlowImpl.m152047Y(c36986p);
            if (objM152047Y == C36985o.f137139a) {
                c369431.L$0 = sharedFlowImpl;
                c369431.L$1 = interfaceC36952f3;
                c369431.L$2 = c36986p;
                c369431.L$3 = interfaceC36798c2;
                c369431.label = 2;
                if (sharedFlowImpl.m152026A(c36986p, c369431) == objM143544l) {
                    break;
                }
            } else {
                if (interfaceC36798c2 != null) {
                    C36859f2.m151757A(interfaceC36798c2);
                }
                c369431.L$0 = sharedFlowImpl;
                c369431.L$1 = interfaceC36952f3;
                c369431.L$2 = c36986p;
                c369431.L$3 = interfaceC36798c2;
                c369431.label = 3;
                if (interfaceC36952f3.emit(objM152047Y, c369431) == objM143544l) {
                    break;
                }
            }
        }
        return objM143544l;
    }

    /* renamed from: A */
    public final Object m152026A(C36986p c36986p, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        C35487h2 c35487h2;
        C37114p c37114p = new C37114p(IntrinsicsKt__IntrinsicsJvmKt.m143537e(interfaceC35446e), 1);
        c37114p.initCancellability();
        synchronized (this) {
            try {
                if (m152046X(c36986p) < 0) {
                    c36986p.f137141b = c37114p;
                } else {
                    Result.C35324a c35324a = Result.Companion;
                    c37114p.resumeWith(Result.m170506constructorimpl(C35487h2.f133515a));
                }
                c35487h2 = C35487h2.f133515a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Object result = c37114p.getResult();
        if (result == C35460b.m143544l()) {
            C33548f.m135800c(interfaceC35446e);
        }
        return result == C35460b.m143544l() ? result : c35487h2;
    }

    /* renamed from: C */
    public final void m152028C() {
        if (this.f137056f != 0 || this.f137062l > 1) {
            Object[] objArr = this.f137058h;
            C35645f0.m144273m(objArr);
            while (this.f137062l > 0 && C36985o.m152289f(objArr, (m152037N() + m152042T()) - 1) == C36985o.f137139a) {
                this.f137062l--;
                C36985o.m152290g(objArr, m152037N() + m152042T(), null);
            }
        }
    }

    @Override // kotlinx.coroutines.flow.internal.AbstractC36965a
    @NotNull
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public C36986p mo152055i() {
        return new C36986p();
    }

    @Override // kotlinx.coroutines.flow.internal.AbstractC36965a
    @NotNull
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public C36986p[] mo152056j(int i11) {
        return new C36986p[i11];
    }

    /* renamed from: H */
    public final void m152032H() {
        Object[] objArr = this.f137058h;
        C35645f0.m144273m(objArr);
        C36985o.m152290g(objArr, m152037N(), null);
        this.f137061k--;
        long jM152037N = m152037N() + 1;
        if (this.f137059i < jM152037N) {
            this.f137059i = jM152037N;
        }
        if (this.f137060j < jM152037N) {
            m152029E(jM152037N);
        }
    }

    /* renamed from: J */
    public final Object m152033J(T t11, InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        Throwable th2;
        InterfaceC35446e<C35487h2>[] interfaceC35446eArrM152035L;
        C36941a c36941a;
        C37114p c37114p = new C37114p(IntrinsicsKt__IntrinsicsJvmKt.m143537e(interfaceC35446e), 1);
        c37114p.initCancellability();
        InterfaceC35446e<C35487h2>[] interfaceC35446eArrM152035L2 = C36966b.f137122a;
        synchronized (this) {
            try {
                if (m152044V(t11)) {
                    try {
                        Result.C35324a c35324a = Result.Companion;
                        c37114p.resumeWith(Result.m170506constructorimpl(C35487h2.f133515a));
                        interfaceC35446eArrM152035L = m152035L(interfaceC35446eArrM152035L2);
                        c36941a = null;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } else {
                    try {
                        c36941a = new C36941a(this, m152037N() + m152042T(), t11, c37114p);
                        m152034K(c36941a);
                        this.f137062l++;
                        if (this.f137056f == 0) {
                            interfaceC35446eArrM152035L2 = m152035L(interfaceC35446eArrM152035L2);
                        }
                        interfaceC35446eArrM152035L = interfaceC35446eArrM152035L2;
                    } catch (Throwable th4) {
                        th = th4;
                        th2 = th;
                        throw th2;
                    }
                }
                if (c36941a != null) {
                    C37124r.m152742a(c37114p, c36941a);
                }
                for (InterfaceC35446e<C35487h2> interfaceC35446e2 : interfaceC35446eArrM152035L) {
                    if (interfaceC35446e2 != null) {
                        Result.C35324a c35324a2 = Result.Companion;
                        interfaceC35446e2.resumeWith(Result.m170506constructorimpl(C35487h2.f133515a));
                    }
                }
                Object result = c37114p.getResult();
                if (result == C35460b.m143544l()) {
                    C33548f.m135800c(interfaceC35446e);
                }
                return result == C35460b.m143544l() ? result : C35487h2.f133515a;
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    /* renamed from: N */
    public final long m152037N() {
        return Math.min(this.f137060j, this.f137059i);
    }

    /* renamed from: O */
    public final T m152038O() {
        Object[] objArr = this.f137058h;
        C35645f0.m144273m(objArr);
        return (T) C36985o.m152289f(objArr, (this.f137059i + m152041S()) - 1);
    }

    /* renamed from: Q */
    public final Object m152039Q(long j11) {
        Object[] objArr = this.f137058h;
        C35645f0.m144273m(objArr);
        Object objM152289f = C36985o.m152289f(objArr, j11);
        return objM152289f instanceof C36941a ? ((C36941a) objM152289f).f137065c : objM152289f;
    }

    /* renamed from: T */
    public final int m152042T() {
        return this.f137061k + this.f137062l;
    }

    /* renamed from: U */
    public final Object[] m152043U(Object[] objArr, int i11, int i12) {
        if (i12 <= 0) {
            throw new IllegalStateException("Buffer size overflow");
        }
        Object[] objArr2 = new Object[i12];
        this.f137058h = objArr2;
        if (objArr != null) {
            long jM152037N = m152037N();
            for (int i13 = 0; i13 < i11; i13++) {
                long j11 = i13 + jM152037N;
                C36985o.m152290g(objArr2, j11, C36985o.m152289f(objArr, j11));
            }
        }
        return objArr2;
    }

    /* renamed from: W */
    public final boolean m152045W(T t11) {
        if (this.f137055e == 0) {
            return true;
        }
        m152034K(t11);
        int i11 = this.f137061k + 1;
        this.f137061k = i11;
        if (i11 > this.f137055e) {
            m152032H();
        }
        this.f137060j = m152037N() + this.f137061k;
        return true;
    }

    /* renamed from: X */
    public final long m152046X(C36986p c36986p) {
        long j11 = c36986p.f137140a;
        if (j11 >= m152036M() && (this.f137056f > 0 || j11 > m152037N() || this.f137062l == 0)) {
            return -1L;
        }
        return j11;
    }

    /* renamed from: Y */
    public final Object m152047Y(C36986p c36986p) {
        Object obj;
        InterfaceC35446e<C35487h2>[] interfaceC35446eArrM152050a0 = C36966b.f137122a;
        synchronized (this) {
            try {
                long jM152046X = m152046X(c36986p);
                if (jM152046X < 0) {
                    obj = C36985o.f137139a;
                } else {
                    long j11 = c36986p.f137140a;
                    Object objM152039Q = m152039Q(jM152046X);
                    c36986p.f137140a = jM152046X + 1;
                    interfaceC35446eArrM152050a0 = m152050a0(j11);
                    obj = objM152039Q;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        for (InterfaceC35446e<C35487h2> interfaceC35446e : interfaceC35446eArrM152050a0) {
            if (interfaceC35446e != null) {
                Result.C35324a c35324a = Result.Companion;
                interfaceC35446e.resumeWith(Result.m170506constructorimpl(C35487h2.f133515a));
            }
        }
        return obj;
    }

    @NotNull
    /* renamed from: a0 */
    public final InterfaceC35446e<C35487h2>[] m152050a0(long j11) {
        long j12;
        long j13;
        long j14;
        AbstractC36967c[] abstractC36967cArr;
        if (j11 > this.f137060j) {
            return C36966b.f137122a;
        }
        long jM152037N = m152037N();
        long j15 = this.f137061k + jM152037N;
        if (this.f137056f == 0 && this.f137062l > 0) {
            j15++;
        }
        if (this.f137119b != 0 && (abstractC36967cArr = this.f137118a) != null) {
            for (AbstractC36967c abstractC36967c : abstractC36967cArr) {
                if (abstractC36967c != null) {
                    long j16 = ((C36986p) abstractC36967c).f137140a;
                    if (j16 >= 0 && j16 < j15) {
                        j15 = j16;
                    }
                }
            }
        }
        if (j15 <= this.f137060j) {
            return C36966b.f137122a;
        }
        long jM152036M = m152036M();
        int iMin = m152270m() > 0 ? Math.min(this.f137062l, this.f137056f - ((int) (jM152036M - j15))) : this.f137062l;
        InterfaceC35446e<C35487h2>[] interfaceC35446eArr = C36966b.f137122a;
        long j17 = this.f137062l + jM152036M;
        if (iMin > 0) {
            interfaceC35446eArr = new InterfaceC35446e[iMin];
            Object[] objArr = this.f137058h;
            C35645f0.m144273m(objArr);
            j14 = 1;
            long j18 = jM152036M;
            int i11 = 0;
            while (true) {
                if (jM152036M >= j17) {
                    j12 = jM152037N;
                    j13 = j15;
                    jM152036M = j18;
                    break;
                }
                Object objM152289f = C36985o.m152289f(objArr, jM152036M);
                j12 = jM152037N;
                C37063p0 c37063p0 = C36985o.f137139a;
                if (objM152289f != c37063p0) {
                    C35645f0.m144274n(objM152289f, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                    C36941a c36941a = (C36941a) objM152289f;
                    int i12 = i11 + 1;
                    j13 = j15;
                    interfaceC35446eArr[i11] = c36941a.f137066d;
                    C36985o.m152290g(objArr, jM152036M, c37063p0);
                    C36985o.m152290g(objArr, j18, c36941a.f137065c);
                    long j19 = j18 + 1;
                    if (i12 >= iMin) {
                        jM152036M = j19;
                        break;
                    }
                    i11 = i12;
                    j18 = j19;
                } else {
                    j13 = j15;
                }
                jM152036M++;
                jM152037N = j12;
                j15 = j13;
            }
        } else {
            j12 = jM152037N;
            j13 = j15;
            j14 = 1;
        }
        InterfaceC35446e<C35487h2>[] interfaceC35446eArr2 = interfaceC35446eArr;
        int i13 = (int) (jM152036M - j12);
        long j21 = m152270m() == 0 ? jM152036M : j13;
        long jMax = Math.max(this.f137059i, jM152036M - Math.min(this.f137055e, i13));
        if (this.f137056f == 0 && jMax < j17) {
            Object[] objArr2 = this.f137058h;
            C35645f0.m144273m(objArr2);
            if (C35645f0.m144267g(C36985o.m152289f(objArr2, jMax), C36985o.f137139a)) {
                jM152036M += j14;
                jMax += j14;
            }
        }
        m152048Z(jMax, j21, jM152036M, j17);
        m152028C();
        return !(interfaceC35446eArr2.length == 0) ? m152035L(interfaceC35446eArr2) : interfaceC35446eArr2;
    }

    /* renamed from: b0 */
    public final long m152052b0() {
        long j11 = this.f137059i;
        if (j11 < this.f137060j) {
            this.f137060j = j11;
        }
        return j11;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC36955i
    /* renamed from: e */
    public boolean mo152054e(T t11) {
        int i11;
        boolean z11;
        InterfaceC35446e<C35487h2>[] interfaceC35446eArrM152035L = C36966b.f137122a;
        synchronized (this) {
            if (m152044V(t11)) {
                interfaceC35446eArrM152035L = m152035L(interfaceC35446eArrM152035L);
                z11 = true;
            } else {
                z11 = false;
            }
        }
        for (InterfaceC35446e<C35487h2> interfaceC35446e : interfaceC35446eArrM152035L) {
            if (interfaceC35446e != null) {
                Result.C35324a c35324a = Result.Companion;
                interfaceC35446e.resumeWith(Result.m170506constructorimpl(C35487h2.f133515a));
            }
        }
        return z11;
    }

    public SharedFlowImpl(int i11, int i12, @NotNull BufferOverflow bufferOverflow) {
        this.f137055e = i11;
        this.f137056f = i12;
        this.f137057g = bufferOverflow;
    }

    /* renamed from: I */
    public static /* synthetic */ <T> Object m152012I(SharedFlowImpl<T> sharedFlowImpl, T t11, InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        if (sharedFlowImpl.mo152054e(t11)) {
            return C35487h2.f133515a;
        }
        Object objM152033J = sharedFlowImpl.m152033J(t11, interfaceC35446e);
        if (objM152033J == C35460b.m143544l()) {
            return objM152033J;
        }
        return C35487h2.f133515a;
    }

    /* renamed from: E */
    public final void m152029E(long j11) {
        AbstractC36967c[] abstractC36967cArr;
        if (this.f137119b != 0 && (abstractC36967cArr = this.f137118a) != null) {
            for (AbstractC36967c abstractC36967c : abstractC36967cArr) {
                if (abstractC36967c != null) {
                    C36986p c36986p = (C36986p) abstractC36967c;
                    long j12 = c36986p.f137140a;
                    if (j12 >= 0 && j12 < j11) {
                        c36986p.f137140a = j11;
                    }
                }
            }
        }
        this.f137060j = j11;
    }

    /* renamed from: K */
    public final void m152034K(Object obj) {
        int iM152042T = m152042T();
        Object[] objArrM152043U = this.f137058h;
        if (objArrM152043U == null) {
            objArrM152043U = m152043U(null, 0, 2);
        } else if (iM152042T >= objArrM152043U.length) {
            objArrM152043U = m152043U(objArrM152043U, iM152042T, objArrM152043U.length * 2);
        }
        C36985o.m152290g(objArrM152043U, m152037N() + iM152042T, obj);
    }

    /* renamed from: M */
    public final long m152036M() {
        return m152037N() + this.f137061k;
    }

    /* renamed from: R */
    public final long m152040R() {
        return m152037N() + this.f137061k + this.f137062l;
    }

    /* renamed from: S */
    public final int m152041S() {
        return (int) ((m152037N() + this.f137061k) - this.f137059i);
    }

    /* renamed from: V */
    public final boolean m152044V(T t11) {
        if (m152270m() == 0) {
            return m152045W(t11);
        }
        if (this.f137061k >= this.f137056f && this.f137060j <= this.f137059i) {
            int i11 = C36942b.f137067a[this.f137057g.ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    return true;
                }
            } else {
                return false;
            }
        }
        m152034K(t11);
        int i12 = this.f137061k + 1;
        this.f137061k = i12;
        if (i12 > this.f137056f) {
            m152032H();
        }
        if (m152041S() > this.f137055e) {
            m152048Z(this.f137059i + 1, this.f137060j, m152036M(), m152040R());
        }
        return true;
    }

    /* renamed from: Z */
    public final void m152048Z(long j11, long j12, long j13, long j14) {
        long jMin = Math.min(j12, j11);
        for (long jM152037N = m152037N(); jM152037N < jMin; jM152037N++) {
            Object[] objArr = this.f137058h;
            C35645f0.m144273m(objArr);
            C36985o.m152290g(objArr, jM152037N, null);
        }
        this.f137059i = j11;
        this.f137060j = j12;
        this.f137061k = (int) (j13 - jMin);
        this.f137062l = (int) (j14 - j13);
    }

    @Override // kotlinx.coroutines.flow.internal.InterfaceC36973i
    @NotNull
    /* renamed from: c */
    public InterfaceC36951e<T> mo152053c(@NotNull InterfaceC35450i interfaceC35450i, int i11, @NotNull BufferOverflow bufferOverflow) {
        return C36985o.m152288e(this, interfaceC35450i, i11, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.InterfaceC36984n, kotlinx.coroutines.flow.InterfaceC36951e
    @Nullable
    public Object collect(@NotNull InterfaceC36952f<? super T> interfaceC36952f, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        return m152011D(this, interfaceC36952f, interfaceC35446e);
    }

    @Override // kotlinx.coroutines.flow.InterfaceC36955i, kotlinx.coroutines.flow.InterfaceC36952f
    @Nullable
    public Object emit(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return m152012I(this, t11, interfaceC35446e);
    }

    /* renamed from: P */
    public static /* synthetic */ void m152013P() {
    }
}
