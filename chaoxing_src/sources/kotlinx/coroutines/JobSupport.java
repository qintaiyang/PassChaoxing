package kotlinx.coroutines;

import androidx.activity.C0264s;
import androidx.concurrent.futures.C0995a;
import androidx.exifinterface.media.ExifInterface;
import h50.C33548f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.C35487h2;
import kotlin.C36585s;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35679w0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.C36633q;
import kotlin.sequences.InterfaceC36625m;
import kotlinx.coroutines.InterfaceC36798c2;
import kotlinx.coroutines.internal.AbstractC37047h0;
import kotlinx.coroutines.internal.C37076w;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlinx.coroutines.selects.C37198d;
import kotlinx.coroutines.selects.C37200f;
import kotlinx.coroutines.selects.InterfaceC37197c;
import kotlinx.coroutines.selects.InterfaceC37199e;
import kotlinx.coroutines.selects.InterfaceC37204j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38939x;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;
import q50.InterfaceC39215q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nJobSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JobSupport.kt\nkotlinx/coroutines/JobSupport\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 4 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 Concurrent.kt\nkotlinx/coroutines/internal/ConcurrentKt\n+ 7 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n+ 8 Exceptions.kt\nkotlinx/coroutines/ExceptionsKt\n+ 9 LockFreeLinkedList.kt\nkotlinx/coroutines/internal/LockFreeLinkedListHead\n+ 10 CompletionHandler.common.kt\nkotlinx/coroutines/CompletionHandler_commonKt\n+ 11 CompletionHandler.kt\nkotlinx/coroutines/CompletionHandlerKt\n+ 12 LockFreeLinkedList.kt\nkotlinx/coroutines/internal/LockFreeLinkedListNode\n+ 13 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,1454:1\n706#1,2:1461\n367#1,2:1471\n369#1,4:1476\n373#1,4:1482\n377#1,2:1489\n367#1,2:1491\n369#1,4:1496\n373#1,4:1502\n377#1,2:1509\n178#1,2:1518\n707#1:1520\n178#1,2:1521\n178#1,2:1540\n178#1,2:1555\n706#1,2:1557\n706#1,2:1559\n178#1,2:1561\n706#1,2:1563\n178#1,2:1565\n178#1,2:1572\n178#1,2:1574\n1#2:1455\n1#2:1480\n1#2:1500\n28#3,4:1456\n28#3,4:1523\n28#3,4:1567\n28#3,4:1576\n20#4:1460\n20#4:1527\n20#4:1571\n20#4:1580\n288#5,2:1463\n288#5,2:1465\n19#6:1467\n163#7:1468\n163#7:1469\n153#7,4:1583\n75#8:1470\n75#8:1481\n75#8:1501\n75#8:1514\n341#9,3:1473\n344#9,3:1486\n341#9,3:1493\n344#9,3:1506\n341#9,3:1511\n344#9,3:1515\n47#10:1528\n22#11:1529\n22#11:1530\n13#11:1551\n13#11:1554\n13#11:1581\n13#11:1582\n13#11:1587\n13#11:1588\n134#12:1531\n73#12,3:1532\n135#12,5:1535\n314#13,9:1542\n323#13,2:1552\n*S KotlinDebug\n*F\n+ 1 JobSupport.kt\nkotlinx/coroutines/JobSupport\n*L\n250#1:1461,2\n332#1:1471,2\n332#1:1476,4\n332#1:1482,4\n332#1:1489,2\n364#1:1491,2\n364#1:1496,4\n364#1:1502,4\n364#1:1509,2\n381#1:1518,2\n426#1:1520\n461#1:1521,2\n553#1:1540,2\n594#1:1555,2\n621#1:1557,2\n630#1:1559,2\n694#1:1561,2\n723#1:1563,2\n736#1:1565,2\n809#1:1572,2\n831#1:1574,2\n332#1:1480\n364#1:1500\n213#1:1456,4\n478#1:1523,4\n739#1:1567,4\n884#1:1576,4\n213#1:1460\n478#1:1527\n739#1:1571\n884#1:1580\n261#1:1463,2\n265#1:1465,2\n273#1:1467\n279#1:1468\n281#1:1469\n1218#1:1583,4\n284#1:1470\n332#1:1481\n364#1:1501\n372#1:1514\n332#1:1473,3\n332#1:1486,3\n364#1:1493,3\n364#1:1506,3\n368#1:1511,3\n368#1:1515,3\n483#1:1528\n495#1:1529\n505#1:1530\n561#1:1551\n577#1:1554\n924#1:1581\n974#1:1582\n1237#1:1587\n1259#1:1588\n526#1:1531\n526#1:1532,3\n526#1:1535,5\n559#1:1542,9\n559#1:1552,2\n*E\n"})
@InterfaceC35700o(level = DeprecationLevel.ERROR, message = "This is internal API and may be removed in the future releases")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class JobSupport implements InterfaceC36798c2, InterfaceC37229w, InterfaceC37171s2 {

    @InterfaceC38939x
    @Nullable
    private volatile Object _parentHandle;

    @InterfaceC38939x
    @Nullable
    private volatile Object _state;

    @NotNull
    private static final AtomicReferenceFieldUpdater _state$FU = AtomicReferenceFieldUpdater.newUpdater(JobSupport.class, Object.class, "_state");

    @NotNull
    private static final AtomicReferenceFieldUpdater _parentHandle$FU = AtomicReferenceFieldUpdater.newUpdater(JobSupport.class, Object.class, "_parentHandle");

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nJobSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JobSupport.kt\nkotlinx/coroutines/JobSupport$AwaitContinuation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1454:1\n1#2:1455\n*E\n"})
    /* renamed from: kotlinx.coroutines.JobSupport$a */
    public static final class C36771a<T> extends C37114p<T> {

        @NotNull
        private final JobSupport job;

        public C36771a(@NotNull InterfaceC35446e<? super T> interfaceC35446e, @NotNull JobSupport jobSupport) {
            super(interfaceC35446e, 1);
            this.job = jobSupport;
        }

        @Override // kotlinx.coroutines.C37114p
        @NotNull
        public Throwable getContinuationCancellationCause(@NotNull InterfaceC36798c2 interfaceC36798c2) {
            Throwable thM151068e;
            Object state$kotlinx_coroutines_core = this.job.getState$kotlinx_coroutines_core();
            return (!(state$kotlinx_coroutines_core instanceof C36773c) || (thM151068e = ((C36773c) state$kotlinx_coroutines_core).m151068e()) == null) ? state$kotlinx_coroutines_core instanceof C36796c0 ? ((C36796c0) state$kotlinx_coroutines_core).f136713a : interfaceC36798c2.getCancellationException() : thM151068e;
        }

        @Override // kotlinx.coroutines.C37114p
        @NotNull
        public String nameString() {
            return "AwaitContinuation";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.JobSupport$b */
    public static final class C36772b extends AbstractC37025i2 {

        /* renamed from: e */
        @NotNull
        public final JobSupport f136675e;

        /* renamed from: f */
        @NotNull
        public final C36773c f136676f;

        /* renamed from: g */
        @NotNull
        public final C37225v f136677g;

        /* renamed from: h */
        @Nullable
        public final Object f136678h;

        @Override // kotlinx.coroutines.AbstractC36852e0
        /* renamed from: A */
        public void mo151063A(@Nullable Throwable th2) {
            this.f136675e.m151032E(this.f136676f, this.f136677g, this.f136678h);
        }

        @Override // q50.InterfaceC39210l
        public /* bridge */ /* synthetic */ C35487h2 invoke(Throwable th2) {
            mo151063A(th2);
            return C35487h2.f133515a;
        }

        public C36772b(@NotNull JobSupport jobSupport, @NotNull C36773c c36773c, @NotNull C37225v c37225v, @Nullable Object obj) {
            this.f136675e = jobSupport;
            this.f136676f = c36773c;
            this.f136677g = c37225v;
            this.f136678h = obj;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nJobSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JobSupport.kt\nkotlinx/coroutines/JobSupport$Finishing\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1454:1\n1#2:1455\n*E\n"})
    /* renamed from: kotlinx.coroutines.JobSupport$c */
    public static final class C36773c implements InterfaceC37231w1 {

        /* renamed from: b */
        @NotNull
        public static final AtomicIntegerFieldUpdater f136679b = AtomicIntegerFieldUpdater.newUpdater(C36773c.class, "_isCompleting");

        /* renamed from: c */
        @NotNull
        public static final AtomicReferenceFieldUpdater f136680c = AtomicReferenceFieldUpdater.newUpdater(C36773c.class, Object.class, "_rootCause");

        /* renamed from: d */
        @NotNull
        public static final AtomicReferenceFieldUpdater f136681d = AtomicReferenceFieldUpdater.newUpdater(C36773c.class, Object.class, "_exceptionsHolder");

        @InterfaceC38939x
        @Nullable
        private volatile Object _exceptionsHolder;

        @InterfaceC38939x
        private volatile int _isCompleting;

        @InterfaceC38939x
        @Nullable
        private volatile Object _rootCause;

        /* renamed from: a */
        @NotNull
        public final C37107n2 f136682a;

        @Override // kotlinx.coroutines.InterfaceC37231w1
        @NotNull
        /* renamed from: b */
        public C37107n2 mo151065b() {
            return this.f136682a;
        }

        /* renamed from: c */
        public final ArrayList<Throwable> m151066c() {
            return new ArrayList<>(4);
        }

        /* renamed from: d */
        public final Object m151067d() {
            return f136681d.get(this);
        }

        @Nullable
        /* renamed from: e */
        public final Throwable m151068e() {
            return (Throwable) f136680c.get(this);
        }

        /* renamed from: g */
        public final boolean m151070g() {
            return f136679b.get(this) != 0;
        }

        /* renamed from: j */
        public final void m151073j(boolean z11) {
            f136679b.set(this, z11 ? 1 : 0);
        }

        /* renamed from: k */
        public final void m151074k(Object obj) {
            f136681d.set(this, obj);
        }

        /* renamed from: l */
        public final void m151075l(@Nullable Throwable th2) {
            f136680c.set(this, th2);
        }

        @NotNull
        public String toString() {
            return "Finishing[cancelling=" + m151069f() + ", completing=" + m151070g() + ", rootCause=" + m151068e() + ", exceptions=" + m151067d() + ", list=" + mo151065b() + ']';
        }

        public C36773c(@NotNull C37107n2 c37107n2, boolean z11, @Nullable Throwable th2) {
            this.f136682a = c37107n2;
            this._isCompleting = z11 ? 1 : 0;
            this._rootCause = th2;
        }

        /* renamed from: a */
        public final void m151064a(@NotNull Throwable th2) {
            Throwable thM151068e = m151068e();
            if (thM151068e == null) {
                m151075l(th2);
                return;
            }
            if (th2 != thM151068e) {
                Object objM151067d = m151067d();
                if (objM151067d == null) {
                    m151074k(th2);
                    return;
                }
                if (objM151067d instanceof Throwable) {
                    if (th2 == objM151067d) {
                        return;
                    }
                    ArrayList<Throwable> arrayListM151066c = m151066c();
                    arrayListM151066c.add(objM151067d);
                    arrayListM151066c.add(th2);
                    m151074k(arrayListM151066c);
                    return;
                }
                if (objM151067d instanceof ArrayList) {
                    ((ArrayList) objM151067d).add(th2);
                    return;
                }
                throw new IllegalStateException(("State is " + objM151067d).toString());
            }
        }

        /* renamed from: f */
        public final boolean m151069f() {
            if (m151068e() != null) {
                return true;
            }
            return false;
        }

        /* renamed from: h */
        public final boolean m151071h() {
            if (m151067d() == C37087j2.f137276h) {
                return true;
            }
            return false;
        }

        @NotNull
        /* renamed from: i */
        public final List<Throwable> m151072i(@Nullable Throwable th2) {
            ArrayList<Throwable> arrayListM151066c;
            Object objM151067d = m151067d();
            if (objM151067d == null) {
                arrayListM151066c = m151066c();
            } else if (objM151067d instanceof Throwable) {
                ArrayList<Throwable> arrayListM151066c2 = m151066c();
                arrayListM151066c2.add(objM151067d);
                arrayListM151066c = arrayListM151066c2;
            } else if (objM151067d instanceof ArrayList) {
                arrayListM151066c = (ArrayList) objM151067d;
            } else {
                throw new IllegalStateException(("State is " + objM151067d).toString());
            }
            Throwable thM151068e = m151068e();
            if (thM151068e != null) {
                arrayListM151066c.add(0, thM151068e);
            }
            if (th2 != null && !C35645f0.m144267g(th2, thM151068e)) {
                arrayListM151066c.add(th2);
            }
            m151074k(C37087j2.f137276h);
            return arrayListM151066c;
        }

        @Override // kotlinx.coroutines.InterfaceC37231w1
        public boolean isActive() {
            if (m151068e() == null) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.JobSupport$d */
    public final class C36774d extends AbstractC37025i2 {

        /* renamed from: e */
        @NotNull
        public final InterfaceC37204j<?> f136683e;

        public C36774d(@NotNull InterfaceC37204j<?> interfaceC37204j) {
            this.f136683e = interfaceC37204j;
        }

        @Override // kotlinx.coroutines.AbstractC36852e0
        /* renamed from: A */
        public void mo151063A(@Nullable Throwable th2) {
            Object state$kotlinx_coroutines_core = JobSupport.this.getState$kotlinx_coroutines_core();
            if (!(state$kotlinx_coroutines_core instanceof C36796c0)) {
                state$kotlinx_coroutines_core = C37087j2.m152661h(state$kotlinx_coroutines_core);
            }
            this.f136683e.mo153046k(JobSupport.this, state$kotlinx_coroutines_core);
        }

        @Override // q50.InterfaceC39210l
        public /* bridge */ /* synthetic */ C35487h2 invoke(Throwable th2) {
            mo151063A(th2);
            return C35487h2.f133515a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.JobSupport$e */
    public final class C36775e extends AbstractC37025i2 {

        /* renamed from: e */
        @NotNull
        public final InterfaceC37204j<?> f136685e;

        public C36775e(@NotNull InterfaceC37204j<?> interfaceC37204j) {
            this.f136685e = interfaceC37204j;
        }

        @Override // kotlinx.coroutines.AbstractC36852e0
        /* renamed from: A */
        public void mo151063A(@Nullable Throwable th2) {
            this.f136685e.mo153046k(JobSupport.this, C35487h2.f133515a);
        }

        @Override // q50.InterfaceC39210l
        public /* bridge */ /* synthetic */ C35487h2 invoke(Throwable th2) {
            mo151063A(th2);
            return C35487h2.f133515a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nLockFreeLinkedList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LockFreeLinkedList.kt\nkotlinx/coroutines/internal/LockFreeLinkedListNode$makeCondAddOp$1\n+ 2 JobSupport.kt\nkotlinx/coroutines/JobSupport\n*L\n1#1,367:1\n526#2:368\n*E\n"})
    /* renamed from: kotlinx.coroutines.JobSupport$f */
    public static final class C36776f extends LockFreeLinkedListNode.AbstractC37027a {

        /* renamed from: d */
        public final /* synthetic */ JobSupport f136687d;

        /* renamed from: e */
        public final /* synthetic */ Object f136688e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C36776f(LockFreeLinkedListNode lockFreeLinkedListNode, JobSupport jobSupport, Object obj) {
            super(lockFreeLinkedListNode);
            this.f136687d = jobSupport;
            this.f136688e = obj;
        }

        @Override // kotlinx.coroutines.internal.AbstractC37033b
        @Nullable
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public Object mo151076e(@NotNull LockFreeLinkedListNode lockFreeLinkedListNode) {
            if (this.f136687d.getState$kotlinx_coroutines_core() == this.f136688e) {
                return null;
            }
            return C37076w.m152588a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: Q */
    public final Object m151043Q(Object obj) throws Throwable {
        Object[] objArr = 0;
        Throwable thM151033F = null;
        while (true) {
            Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
            if (state$kotlinx_coroutines_core instanceof C36773c) {
                synchronized (state$kotlinx_coroutines_core) {
                    if (((C36773c) state$kotlinx_coroutines_core).m151071h()) {
                        return C37087j2.f137272d;
                    }
                    boolean zM151069f = ((C36773c) state$kotlinx_coroutines_core).m151069f();
                    if (obj != null || !zM151069f) {
                        if (thM151033F == null) {
                            thM151033F = m151033F(obj);
                        }
                        ((C36773c) state$kotlinx_coroutines_core).m151064a(thM151033F);
                    }
                    Throwable thM151068e = zM151069f ? null : ((C36773c) state$kotlinx_coroutines_core).m151068e();
                    if (thM151068e != null) {
                        m151046T(((C36773c) state$kotlinx_coroutines_core).mo151065b(), thM151068e);
                    }
                    return C37087j2.f137269a;
                }
            }
            if (!(state$kotlinx_coroutines_core instanceof InterfaceC37231w1)) {
                return C37087j2.f137272d;
            }
            if (thM151033F == null) {
                thM151033F = m151033F(obj);
            }
            InterfaceC37231w1 interfaceC37231w1 = (InterfaceC37231w1) state$kotlinx_coroutines_core;
            if (!interfaceC37231w1.isActive()) {
                Object objM151058g0 = m151058g0(state$kotlinx_coroutines_core, new C36796c0(thM151033F, false, 2, objArr == true ? 1 : 0));
                if (objM151058g0 == C37087j2.f137269a) {
                    throw new IllegalStateException(("Cannot happen in " + state$kotlinx_coroutines_core).toString());
                }
                if (objM151058g0 != C37087j2.f137271c) {
                    return objM151058g0;
                }
            } else if (m151057f0(interfaceC37231w1, thM151033F)) {
                return C37087j2.f137269a;
            }
        }
    }

    /* renamed from: R */
    public final AbstractC37025i2 m151044R(InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l, boolean z11) {
        AbstractC37025i2 c36793b2;
        if (z11) {
            c36793b2 = interfaceC39210l instanceof AbstractC36830d2 ? (AbstractC36830d2) interfaceC39210l : null;
            if (c36793b2 == null) {
                c36793b2 = new C36780a2(interfaceC39210l);
            }
        } else {
            c36793b2 = interfaceC39210l instanceof AbstractC37025i2 ? (AbstractC37025i2) interfaceC39210l : null;
            if (c36793b2 == null) {
                c36793b2 = new C36793b2(interfaceC39210l);
            }
        }
        c36793b2.m152392C(this);
        return c36793b2;
    }

    @Override // kotlinx.coroutines.InterfaceC36798c2
    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public /* synthetic */ void cancel() {
        cancel((CancellationException) null);
    }

    public boolean getHandlesException$kotlinx_coroutines_core() {
        return true;
    }

    public boolean getOnCancelComplete$kotlinx_coroutines_core() {
        return false;
    }

    public boolean handleJobException(@NotNull Throwable th2) {
        return false;
    }

    @Override // kotlinx.coroutines.InterfaceC36798c2
    @NotNull
    public final InterfaceC37014g1 invokeOnCompletion(@NotNull InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l) {
        return invokeOnCompletion(false, true, interfaceC39210l);
    }

    public boolean isScopedCoroutine() {
        return false;
    }

    @Override // kotlin.coroutines.InterfaceC35450i
    @NotNull
    public InterfaceC35450i plus(@NotNull InterfaceC35450i interfaceC35450i) {
        return InterfaceC36798c2.a.m151169i(this, interfaceC35450i);
    }

    public static /* synthetic */ JobCancellationException defaultCancellationException$kotlinx_coroutines_core$default(JobSupport jobSupport, String str, Throwable th2, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: defaultCancellationException");
        }
        if ((i11 & 1) != 0) {
            str = null;
        }
        if ((i11 & 2) != 0) {
            th2 = null;
        }
        if (str == null) {
            str = jobSupport.cancellationExceptionMessage();
        }
        return new JobCancellationException(str, th2, jobSupport);
    }

    public static /* synthetic */ CancellationException toCancellationException$default(JobSupport jobSupport, Throwable th2, String str, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
        }
        if ((i11 & 1) != 0) {
            str = null;
        }
        return jobSupport.toCancellationException(th2, str);
    }

    /* renamed from: A */
    public final Object m151028A(InterfaceC35446e<Object> interfaceC35446e) {
        C36771a c36771a = new C36771a(IntrinsicsKt__IntrinsicsJvmKt.m143537e(interfaceC35446e), this);
        c36771a.initCancellability();
        C37124r.m152742a(c36771a, invokeOnCompletion(new C37220t2(c36771a)));
        Object result = c36771a.getResult();
        if (result == C35460b.m143544l()) {
            C33548f.m135800c(interfaceC35446e);
        }
        return result;
    }

    /* renamed from: F */
    public final Throwable m151033F(Object obj) {
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th2 = (Throwable) obj;
            return th2 == null ? new JobCancellationException(cancellationExceptionMessage(), null, this) : th2;
        }
        C35645f0.m144274n(obj, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        return ((InterfaceC37171s2) obj).getChildJobCancellationCause();
    }

    /* renamed from: G */
    public final Object m151034G(C36773c c36773c, Object obj) throws Throwable {
        boolean zM151069f;
        Throwable thM151037J;
        DefaultConstructorMarker defaultConstructorMarker = null;
        C36796c0 c36796c0 = obj instanceof C36796c0 ? (C36796c0) obj : null;
        Throwable th2 = c36796c0 != null ? c36796c0.f136713a : null;
        synchronized (c36773c) {
            zM151069f = c36773c.m151069f();
            List<Throwable> listM151072i = c36773c.m151072i(th2);
            thM151037J = m151037J(c36773c, listM151072i);
            if (thM151037J != null) {
                m151062z(thM151037J, listM151072i);
            }
        }
        if (thM151037J != null && thM151037J != th2) {
            obj = new C36796c0(thM151037J, false, 2, defaultConstructorMarker);
        }
        if (thM151037J != null && (m151030C(thM151037J) || handleJobException(thM151037J))) {
            C35645f0.m144274n(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            ((C36796c0) obj).m151160b();
        }
        if (!zM151069f) {
            onCancelling(thM151037J);
        }
        onCompletionInternal(obj);
        C0995a.m1537a(_state$FU, this, c36773c, C37087j2.m152660g(obj));
        m151031D(c36773c, obj);
        return obj;
    }

    /* renamed from: H */
    public final C37225v m151035H(InterfaceC37231w1 interfaceC37231w1) {
        C37225v c37225v = interfaceC37231w1 instanceof C37225v ? (C37225v) interfaceC37231w1 : null;
        if (c37225v != null) {
            return c37225v;
        }
        C37107n2 c37107n2Mo151065b = interfaceC37231w1.mo151065b();
        if (c37107n2Mo151065b != null) {
            return m151045S(c37107n2Mo151065b);
        }
        return null;
    }

    /* renamed from: I */
    public final Throwable m151036I(Object obj) {
        C36796c0 c36796c0 = obj instanceof C36796c0 ? (C36796c0) obj : null;
        if (c36796c0 != null) {
            return c36796c0.f136713a;
        }
        return null;
    }

    /* renamed from: L */
    public final boolean m151039L(InterfaceC37231w1 interfaceC37231w1) {
        return (interfaceC37231w1 instanceof C36773c) && ((C36773c) interfaceC37231w1).m151069f();
    }

    /* renamed from: N */
    public final Object m151041N(InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        C37114p c37114p = new C37114p(IntrinsicsKt__IntrinsicsJvmKt.m143537e(interfaceC35446e), 1);
        c37114p.initCancellability();
        C37124r.m152742a(c37114p, invokeOnCompletion(new C37224u2(c37114p)));
        Object result = c37114p.getResult();
        if (result == C35460b.m143544l()) {
            C33548f.m135800c(interfaceC35446e);
        }
        return result == C35460b.m143544l() ? result : C35487h2.f133515a;
    }

    /* renamed from: W */
    public final Object m151049W(Object obj, Object obj2) throws Throwable {
        if (obj2 instanceof C36796c0) {
            throw ((C36796c0) obj2).f136713a;
        }
        return obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [kotlinx.coroutines.v1] */
    /* renamed from: Y */
    public final void m151051Y(C37086j1 c37086j1) {
        C37107n2 c37107n2 = new C37107n2();
        if (!c37086j1.isActive()) {
            c37107n2 = new C37227v1(c37107n2);
        }
        C0995a.m1537a(_state$FU, this, c37086j1, c37107n2);
    }

    /* renamed from: Z */
    public final void m151052Z(AbstractC37025i2 abstractC37025i2) {
        abstractC37025i2.m152409k(new C37107n2());
        C0995a.m1537a(_state$FU, this, abstractC37025i2, abstractC37025i2.m152414p());
    }

    @Override // kotlinx.coroutines.InterfaceC36798c2
    @NotNull
    public final InterfaceC37221u attachChild(@NotNull InterfaceC37229w interfaceC37229w) {
        InterfaceC37014g1 interfaceC37014g1M151167g = InterfaceC36798c2.a.m151167g(this, true, false, new C37225v(interfaceC37229w), 2, null);
        C35645f0.m144274n(interfaceC37014g1M151167g, "null cannot be cast to non-null type kotlinx.coroutines.ChildHandle");
        return (InterfaceC37221u) interfaceC37014g1M151167g;
    }

    /* renamed from: b0 */
    public final int m151054b0(Object obj) {
        if (obj instanceof C37086j1) {
            if (((C37086j1) obj).isActive()) {
                return 0;
            }
            if (!C0995a.m1537a(_state$FU, this, obj, C37087j2.f137278j)) {
                return -1;
            }
            onStart();
            return 1;
        }
        if (!(obj instanceof C37227v1)) {
            return 0;
        }
        if (!C0995a.m1537a(_state$FU, this, obj, ((C37227v1) obj).mo151065b())) {
            return -1;
        }
        onStart();
        return 1;
    }

    @Override // kotlinx.coroutines.InterfaceC36798c2
    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Added since 1.2.0 for binary compatibility with versions <= 1.1.x")
    public /* synthetic */ boolean cancel(Throwable th2) throws Throwable {
        Throwable jobCancellationException;
        if (th2 == null || (jobCancellationException = toCancellationException$default(this, th2, null, 1, null)) == null) {
            jobCancellationException = new JobCancellationException(cancellationExceptionMessage(), null, this);
        }
        cancelInternal(jobCancellationException);
        return true;
    }

    @NotNull
    public String cancellationExceptionMessage() {
        return "Job was cancelled";
    }

    public boolean childCancelled(@NotNull Throwable th2) {
        if (th2 instanceof CancellationException) {
            return true;
        }
        return cancelImpl$kotlinx_coroutines_core(th2) && getHandlesException$kotlinx_coroutines_core();
    }

    /* renamed from: d0 */
    public final String m151055d0(Object obj) {
        if (!(obj instanceof C36773c)) {
            return obj instanceof InterfaceC37231w1 ? ((InterfaceC37231w1) obj).isActive() ? "Active" : "New" : obj instanceof C36796c0 ? "Cancelled" : "Completed";
        }
        C36773c c36773c = (C36773c) obj;
        return c36773c.m151069f() ? "Cancelling" : c36773c.m151070g() ? "Completing" : "Active";
    }

    @NotNull
    public final JobCancellationException defaultCancellationException$kotlinx_coroutines_core(@Nullable String str, @Nullable Throwable th2) {
        if (str == null) {
            str = cancellationExceptionMessage();
        }
        return new JobCancellationException(str, th2, this);
    }

    /* renamed from: e0 */
    public final boolean m151056e0(InterfaceC37231w1 interfaceC37231w1, Object obj) throws Throwable {
        if (!C0995a.m1537a(_state$FU, this, interfaceC37231w1, C37087j2.m152660g(obj))) {
            return false;
        }
        onCancelling(null);
        onCompletionInternal(obj);
        m151031D(interfaceC37231w1, obj);
        return true;
    }

    /* renamed from: g0 */
    public final Object m151058g0(Object obj, Object obj2) {
        return !(obj instanceof InterfaceC37231w1) ? C37087j2.f137269a : ((!(obj instanceof C37086j1) && !(obj instanceof AbstractC37025i2)) || (obj instanceof C37225v) || (obj2 instanceof C36796c0)) ? m151059h0((InterfaceC37231w1) obj, obj2) : m151056e0((InterfaceC37231w1) obj, obj2) ? obj2 : C37087j2.f137271c;
    }

    @Override // kotlinx.coroutines.InterfaceC36798c2
    @NotNull
    public final InterfaceC36625m<InterfaceC36798c2> getChildren() {
        return C36633q.m149599b(new JobSupport$children$1(this, null));
    }

    @Override // kotlin.coroutines.InterfaceC35450i.b
    @NotNull
    public final InterfaceC35450i.c<?> getKey() {
        return InterfaceC36798c2.f136715y0;
    }

    @NotNull
    public final InterfaceC37199e<?> getOnAwaitInternal() {
        JobSupport$onAwaitInternal$1 jobSupport$onAwaitInternal$1 = JobSupport$onAwaitInternal$1.INSTANCE;
        C35645f0.m144274n(jobSupport$onAwaitInternal$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'select')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = 'param')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }");
        InterfaceC39215q interfaceC39215q = (InterfaceC39215q) C35679w0.m144486q(jobSupport$onAwaitInternal$1, 3);
        JobSupport$onAwaitInternal$2 jobSupport$onAwaitInternal$2 = JobSupport$onAwaitInternal$2.INSTANCE;
        C35645f0.m144274n(jobSupport$onAwaitInternal$2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'param')] kotlin.Any?, @[ParameterName(name = 'clauseResult')] kotlin.Any?, kotlin.Any?>{ kotlinx.coroutines.selects.SelectKt.ProcessResultFunction }");
        return new C37200f(this, interfaceC39215q, (InterfaceC39215q) C35679w0.m144486q(jobSupport$onAwaitInternal$2, 3), null, 8, null);
    }

    @Override // kotlinx.coroutines.InterfaceC36798c2
    @NotNull
    public final InterfaceC37197c getOnJoin() {
        JobSupport$onJoin$1 jobSupport$onJoin$1 = JobSupport$onJoin$1.INSTANCE;
        C35645f0.m144274n(jobSupport$onJoin$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'select')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = 'param')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }");
        return new C37198d(this, (InterfaceC39215q) C35679w0.m144486q(jobSupport$onJoin$1, 3), null, 4, null);
    }

    @Nullable
    public final InterfaceC37221u getParentHandle$kotlinx_coroutines_core() {
        return (InterfaceC37221u) _parentHandle$FU.get(this);
    }

    @Nullable
    public final Object getState$kotlinx_coroutines_core() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _state$FU;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof AbstractC37047h0)) {
                return obj;
            }
            ((AbstractC37047h0) obj).mo152438b(this);
        }
    }

    public final void initParentJob(@Nullable InterfaceC36798c2 interfaceC36798c2) {
        if (interfaceC36798c2 == null) {
            setParentHandle$kotlinx_coroutines_core(C37117p2.f137308a);
            return;
        }
        interfaceC36798c2.start();
        InterfaceC37221u interfaceC37221uAttachChild = interfaceC36798c2.attachChild(this);
        setParentHandle$kotlinx_coroutines_core(interfaceC37221uAttachChild);
        if (isCompleted()) {
            interfaceC37221uAttachChild.dispose();
            setParentHandle$kotlinx_coroutines_core(C37117p2.f137308a);
        }
    }

    @Override // kotlinx.coroutines.InterfaceC36798c2
    @NotNull
    public final InterfaceC37014g1 invokeOnCompletion(boolean z11, boolean z12, @NotNull InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l) {
        AbstractC37025i2 abstractC37025i2M151044R = m151044R(interfaceC39210l, z11);
        while (true) {
            Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
            if (state$kotlinx_coroutines_core instanceof C37086j1) {
                C37086j1 c37086j1 = (C37086j1) state$kotlinx_coroutines_core;
                if (!c37086j1.isActive()) {
                    m151051Y(c37086j1);
                } else if (C0995a.m1537a(_state$FU, this, state$kotlinx_coroutines_core, abstractC37025i2M151044R)) {
                    break;
                }
            } else {
                if (!(state$kotlinx_coroutines_core instanceof InterfaceC37231w1)) {
                    if (z12) {
                        C36796c0 c36796c0 = state$kotlinx_coroutines_core instanceof C36796c0 ? (C36796c0) state$kotlinx_coroutines_core : null;
                        interfaceC39210l.invoke(c36796c0 != null ? c36796c0.f136713a : null);
                    }
                    return C37117p2.f137308a;
                }
                C37107n2 c37107n2Mo151065b = ((InterfaceC37231w1) state$kotlinx_coroutines_core).mo151065b();
                if (c37107n2Mo151065b == null) {
                    C35645f0.m144274n(state$kotlinx_coroutines_core, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    m151052Z((AbstractC37025i2) state$kotlinx_coroutines_core);
                } else {
                    InterfaceC37014g1 interfaceC37014g1 = C37117p2.f137308a;
                    if (z11 && (state$kotlinx_coroutines_core instanceof C36773c)) {
                        synchronized (state$kotlinx_coroutines_core) {
                            try {
                                thM151068e = ((C36773c) state$kotlinx_coroutines_core).m151068e();
                                if (thM151068e == null || ((interfaceC39210l instanceof C37225v) && !((C36773c) state$kotlinx_coroutines_core).m151070g())) {
                                    if (m151061y(state$kotlinx_coroutines_core, c37107n2Mo151065b, abstractC37025i2M151044R)) {
                                        if (thM151068e == null) {
                                            return abstractC37025i2M151044R;
                                        }
                                        interfaceC37014g1 = abstractC37025i2M151044R;
                                    }
                                }
                                C35487h2 c35487h2 = C35487h2.f133515a;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                    if (thM151068e != null) {
                        if (z12) {
                            interfaceC39210l.invoke(thM151068e);
                        }
                        return interfaceC37014g1;
                    }
                    if (m151061y(state$kotlinx_coroutines_core, c37107n2Mo151065b, abstractC37025i2M151044R)) {
                        break;
                    }
                }
            }
        }
        return abstractC37025i2M151044R;
    }

    /* renamed from: j0 */
    public final boolean m151060j0(C36773c c36773c, C37225v c37225v, Object obj) {
        while (InterfaceC36798c2.a.m151167g(c37225v.f137571e, false, false, new C36772b(this, c36773c, c37225v, obj), 1, null) == C37117p2.f137308a) {
            c37225v = m151045S(c37225v);
            if (c37225v == null) {
                return false;
            }
        }
        return true;
    }

    @Override // kotlinx.coroutines.InterfaceC36798c2
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
    @NotNull
    public InterfaceC36798c2 plus(@NotNull InterfaceC36798c2 interfaceC36798c2) {
        return InterfaceC36798c2.a.m151170j(this, interfaceC36798c2);
    }

    public final void setParentHandle$kotlinx_coroutines_core(@Nullable InterfaceC37221u interfaceC37221u) {
        _parentHandle$FU.set(this, interfaceC37221u);
    }

    @NotNull
    public final CancellationException toCancellationException(@NotNull Throwable th2, @Nullable String str) {
        CancellationException jobCancellationException = th2 instanceof CancellationException ? (CancellationException) th2 : null;
        if (jobCancellationException == null) {
            if (str == null) {
                str = cancellationExceptionMessage();
            }
            jobCancellationException = new JobCancellationException(str, th2, this);
        }
        return jobCancellationException;
    }

    @InterfaceC37239y1
    @NotNull
    public final String toDebugString() {
        return nameString$kotlinx_coroutines_core() + '{' + m151055d0(getState$kotlinx_coroutines_core()) + '}';
    }

    @NotNull
    public String toString() {
        return toDebugString() + '@' + C37125r0.m152749b(this);
    }

    /* renamed from: y */
    public final boolean m151061y(Object obj, C37107n2 c37107n2, AbstractC37025i2 abstractC37025i2) {
        int iM152422y;
        C36776f c36776f = new C36776f(abstractC37025i2, this, obj);
        do {
            iM152422y = c37107n2.m152415q().m152422y(abstractC37025i2, c37107n2, c36776f);
            if (iM152422y == 1) {
                return true;
            }
        } while (iM152422y != 2);
        return false;
    }

    public JobSupport(boolean z11) {
        this._state = z11 ? C37087j2.f137278j : C37087j2.f137277i;
    }

    /* renamed from: O */
    private final void m151027O(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, InterfaceC39210l<Object, C35487h2> interfaceC39210l, Object obj) {
        while (true) {
            interfaceC39210l.invoke(atomicReferenceFieldUpdater.get(obj));
        }
    }

    /* renamed from: B */
    public final Object m151029B(Object obj) {
        Object objM151058g0;
        do {
            Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
            if (!(state$kotlinx_coroutines_core instanceof InterfaceC37231w1) || ((state$kotlinx_coroutines_core instanceof C36773c) && ((C36773c) state$kotlinx_coroutines_core).m151070g())) {
                return C37087j2.f137269a;
            }
            objM151058g0 = m151058g0(state$kotlinx_coroutines_core, new C36796c0(m151033F(obj), false, 2, null));
        } while (objM151058g0 == C37087j2.f137271c);
        return objM151058g0;
    }

    /* renamed from: C */
    public final boolean m151030C(Throwable th2) {
        if (isScopedCoroutine()) {
            return true;
        }
        boolean z11 = th2 instanceof CancellationException;
        InterfaceC37221u parentHandle$kotlinx_coroutines_core = getParentHandle$kotlinx_coroutines_core();
        if (parentHandle$kotlinx_coroutines_core != null && parentHandle$kotlinx_coroutines_core != C37117p2.f137308a) {
            if (parentHandle$kotlinx_coroutines_core.mo152728a(th2) || z11) {
                return true;
            }
            return false;
        }
        return z11;
    }

    /* renamed from: D */
    public final void m151031D(InterfaceC37231w1 interfaceC37231w1, Object obj) throws Throwable {
        C36796c0 c36796c0;
        InterfaceC37221u parentHandle$kotlinx_coroutines_core = getParentHandle$kotlinx_coroutines_core();
        if (parentHandle$kotlinx_coroutines_core != null) {
            parentHandle$kotlinx_coroutines_core.dispose();
            setParentHandle$kotlinx_coroutines_core(C37117p2.f137308a);
        }
        Throwable th2 = null;
        if (obj instanceof C36796c0) {
            c36796c0 = (C36796c0) obj;
        } else {
            c36796c0 = null;
        }
        if (c36796c0 != null) {
            th2 = c36796c0.f136713a;
        }
        if (interfaceC37231w1 instanceof AbstractC37025i2) {
            try {
                ((AbstractC37025i2) interfaceC37231w1).mo151063A(th2);
                return;
            } catch (Throwable th3) {
                handleOnCompletionException$kotlinx_coroutines_core(new CompletionHandlerException("Exception in completion handler " + interfaceC37231w1 + " for " + this, th3));
                return;
            }
        }
        C37107n2 c37107n2Mo151065b = interfaceC37231w1.mo151065b();
        if (c37107n2Mo151065b != null) {
            m151047U(c37107n2Mo151065b, th2);
        }
    }

    /* renamed from: E */
    public final void m151032E(C36773c c36773c, C37225v c37225v, Object obj) {
        C37225v c37225vM151045S = m151045S(c37225v);
        if (c37225vM151045S != null && m151060j0(c36773c, c37225vM151045S, obj)) {
            return;
        }
        afterCompletion(m151034G(c36773c, obj));
    }

    /* renamed from: J */
    public final Throwable m151037J(C36773c c36773c, List<? extends Throwable> list) {
        Object next;
        Object obj = null;
        if (list.isEmpty()) {
            if (!c36773c.m151069f()) {
                return null;
            }
            return new JobCancellationException(cancellationExceptionMessage(), null, this);
        }
        List<? extends Throwable> list2 = list;
        Iterator<T> it = list2.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (!(((Throwable) next) instanceof CancellationException)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Throwable th2 = (Throwable) next;
        if (th2 != null) {
            return th2;
        }
        Throwable th3 = list.get(0);
        if (th3 instanceof TimeoutCancellationException) {
            Iterator<T> it2 = list2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                Throwable th4 = (Throwable) next2;
                if (th4 != th3 && (th4 instanceof TimeoutCancellationException)) {
                    obj = next2;
                    break;
                }
            }
            Throwable th5 = (Throwable) obj;
            if (th5 != null) {
                return th5;
            }
        }
        return th3;
    }

    /* renamed from: K */
    public final C37107n2 m151038K(InterfaceC37231w1 interfaceC37231w1) {
        C37107n2 c37107n2Mo151065b = interfaceC37231w1.mo151065b();
        if (c37107n2Mo151065b == null) {
            if (interfaceC37231w1 instanceof C37086j1) {
                return new C37107n2();
            }
            if (interfaceC37231w1 instanceof AbstractC37025i2) {
                m151052Z((AbstractC37025i2) interfaceC37231w1);
                return null;
            }
            throw new IllegalStateException(("State should have list: " + interfaceC37231w1).toString());
        }
        return c37107n2Mo151065b;
    }

    /* renamed from: M */
    public final boolean m151040M() {
        Object state$kotlinx_coroutines_core;
        do {
            state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
            if (!(state$kotlinx_coroutines_core instanceof InterfaceC37231w1)) {
                return false;
            }
        } while (m151054b0(state$kotlinx_coroutines_core) < 0);
        return true;
    }

    /* renamed from: P */
    public final Void m151042P(InterfaceC39210l<Object, C35487h2> interfaceC39210l) {
        while (true) {
            interfaceC39210l.invoke(getState$kotlinx_coroutines_core());
        }
    }

    /* renamed from: S */
    public final C37225v m151045S(LockFreeLinkedListNode lockFreeLinkedListNode) {
        while (lockFreeLinkedListNode.mo152416r()) {
            lockFreeLinkedListNode = lockFreeLinkedListNode.m152415q();
        }
        while (true) {
            lockFreeLinkedListNode = lockFreeLinkedListNode.m152414p();
            if (!lockFreeLinkedListNode.mo152416r()) {
                if (lockFreeLinkedListNode instanceof C37225v) {
                    return (C37225v) lockFreeLinkedListNode;
                }
                if (lockFreeLinkedListNode instanceof C37107n2) {
                    return null;
                }
            }
        }
    }

    /* renamed from: T */
    public final void m151046T(C37107n2 c37107n2, Throwable th2) throws Throwable {
        onCancelling(th2);
        Object objM152413o = c37107n2.m152413o();
        C35645f0.m144274n(objM152413o, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        CompletionHandlerException completionHandlerException = null;
        for (LockFreeLinkedListNode lockFreeLinkedListNodeM152414p = (LockFreeLinkedListNode) objM152413o; !C35645f0.m144267g(lockFreeLinkedListNodeM152414p, c37107n2); lockFreeLinkedListNodeM152414p = lockFreeLinkedListNodeM152414p.m152414p()) {
            if (lockFreeLinkedListNodeM152414p instanceof AbstractC36830d2) {
                AbstractC37025i2 abstractC37025i2 = (AbstractC37025i2) lockFreeLinkedListNodeM152414p;
                try {
                    abstractC37025i2.mo151063A(th2);
                } catch (Throwable th3) {
                    if (completionHandlerException != null) {
                        C36585s.m149258a(completionHandlerException, th3);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + abstractC37025i2 + " for " + this, th3);
                        C35487h2 c35487h2 = C35487h2.f133515a;
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            handleOnCompletionException$kotlinx_coroutines_core(completionHandlerException);
        }
        m151030C(th2);
    }

    /* renamed from: U */
    public final void m151047U(C37107n2 c37107n2, Throwable th2) throws Throwable {
        Object objM152413o = c37107n2.m152413o();
        C35645f0.m144274n(objM152413o, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        CompletionHandlerException completionHandlerException = null;
        for (LockFreeLinkedListNode lockFreeLinkedListNodeM152414p = (LockFreeLinkedListNode) objM152413o; !C35645f0.m144267g(lockFreeLinkedListNodeM152414p, c37107n2); lockFreeLinkedListNodeM152414p = lockFreeLinkedListNodeM152414p.m152414p()) {
            if (lockFreeLinkedListNodeM152414p instanceof AbstractC37025i2) {
                AbstractC37025i2 abstractC37025i2 = (AbstractC37025i2) lockFreeLinkedListNodeM152414p;
                try {
                    abstractC37025i2.mo151063A(th2);
                } catch (Throwable th3) {
                    if (completionHandlerException != null) {
                        C36585s.m149258a(completionHandlerException, th3);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + abstractC37025i2 + " for " + this, th3);
                        C35487h2 c35487h2 = C35487h2.f133515a;
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            handleOnCompletionException$kotlinx_coroutines_core(completionHandlerException);
        }
    }

    /* renamed from: V */
    public final /* synthetic */ <T extends AbstractC37025i2> void m151048V(C37107n2 c37107n2, Throwable th2) throws Throwable {
        Object objM152413o = c37107n2.m152413o();
        C35645f0.m144274n(objM152413o, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        CompletionHandlerException completionHandlerException = null;
        for (LockFreeLinkedListNode lockFreeLinkedListNodeM152414p = (LockFreeLinkedListNode) objM152413o; !C35645f0.m144267g(lockFreeLinkedListNodeM152414p, c37107n2); lockFreeLinkedListNodeM152414p = lockFreeLinkedListNodeM152414p.m152414p()) {
            C35645f0.m144285y(3, ExifInterface.GPS_DIRECTION_TRUE);
            if (C0264s.m968a(lockFreeLinkedListNodeM152414p)) {
                AbstractC37025i2 abstractC37025i2 = (AbstractC37025i2) lockFreeLinkedListNodeM152414p;
                try {
                    abstractC37025i2.mo151063A(th2);
                } catch (Throwable th3) {
                    if (completionHandlerException != null) {
                        C36585s.m149258a(completionHandlerException, th3);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + abstractC37025i2 + " for " + this, th3);
                        C35487h2 c35487h2 = C35487h2.f133515a;
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            handleOnCompletionException$kotlinx_coroutines_core(completionHandlerException);
        }
    }

    /* renamed from: X */
    public final void m151050X(InterfaceC37204j<?> interfaceC37204j, Object obj) {
        Object state$kotlinx_coroutines_core;
        do {
            state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
            if (!(state$kotlinx_coroutines_core instanceof InterfaceC37231w1)) {
                if (!(state$kotlinx_coroutines_core instanceof C36796c0)) {
                    state$kotlinx_coroutines_core = C37087j2.m152661h(state$kotlinx_coroutines_core);
                }
                interfaceC37204j.mo153043g(state$kotlinx_coroutines_core);
                return;
            }
        } while (m151054b0(state$kotlinx_coroutines_core) < 0);
        interfaceC37204j.mo153044h(invokeOnCompletion(new C36774d(interfaceC37204j)));
    }

    /* renamed from: a0 */
    public final void m151053a0(InterfaceC37204j<?> interfaceC37204j, Object obj) {
        if (!m151040M()) {
            interfaceC37204j.mo153043g(C35487h2.f133515a);
        } else {
            interfaceC37204j.mo153044h(invokeOnCompletion(new C36775e(interfaceC37204j)));
        }
    }

    @Nullable
    public final Object awaitInternal(@NotNull InterfaceC35446e<Object> interfaceC35446e) throws Throwable {
        Object state$kotlinx_coroutines_core;
        do {
            state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
            if (!(state$kotlinx_coroutines_core instanceof InterfaceC37231w1)) {
                if (!(state$kotlinx_coroutines_core instanceof C36796c0)) {
                    return C37087j2.m152661h(state$kotlinx_coroutines_core);
                }
                throw ((C36796c0) state$kotlinx_coroutines_core).f136713a;
            }
        } while (m151054b0(state$kotlinx_coroutines_core) < 0);
        return m151028A(interfaceC35446e);
    }

    public final boolean cancelCoroutine(@Nullable Throwable th2) {
        return cancelImpl$kotlinx_coroutines_core(th2);
    }

    public final boolean cancelImpl$kotlinx_coroutines_core(@Nullable Object obj) throws Throwable {
        Object objM151043Q = C37087j2.f137269a;
        if (getOnCancelComplete$kotlinx_coroutines_core() && (objM151043Q = m151029B(obj)) == C37087j2.f137270b) {
            return true;
        }
        if (objM151043Q == C37087j2.f137269a) {
            objM151043Q = m151043Q(obj);
        }
        if (objM151043Q == C37087j2.f137269a || objM151043Q == C37087j2.f137270b) {
            return true;
        }
        if (objM151043Q == C37087j2.f137272d) {
            return false;
        }
        afterCompletion(objM151043Q);
        return true;
    }

    public void cancelInternal(@NotNull Throwable th2) throws Throwable {
        cancelImpl$kotlinx_coroutines_core(th2);
    }

    /* renamed from: f0 */
    public final boolean m151057f0(InterfaceC37231w1 interfaceC37231w1, Throwable th2) throws Throwable {
        C37107n2 c37107n2M151038K = m151038K(interfaceC37231w1);
        if (c37107n2M151038K == null) {
            return false;
        }
        if (!C0995a.m1537a(_state$FU, this, interfaceC37231w1, new C36773c(c37107n2M151038K, false, th2))) {
            return false;
        }
        m151046T(c37107n2M151038K, th2);
        return true;
    }

    @Override // kotlin.coroutines.InterfaceC35450i.b, kotlin.coroutines.InterfaceC35450i
    public <R> R fold(R r11, @NotNull InterfaceC39214p<? super R, ? super InterfaceC35450i.b, ? extends R> interfaceC39214p) {
        return (R) InterfaceC36798c2.a.m151164d(this, r11, interfaceC39214p);
    }

    @Override // kotlin.coroutines.InterfaceC35450i.b, kotlin.coroutines.InterfaceC35450i
    @Nullable
    public <E extends InterfaceC35450i.b> E get(@NotNull InterfaceC35450i.c<E> cVar) {
        return (E) InterfaceC36798c2.a.m151165e(this, cVar);
    }

    @Override // kotlinx.coroutines.InterfaceC36798c2
    @NotNull
    public final CancellationException getCancellationException() {
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        if (state$kotlinx_coroutines_core instanceof C36773c) {
            Throwable thM151068e = ((C36773c) state$kotlinx_coroutines_core).m151068e();
            if (thM151068e != null) {
                CancellationException cancellationException = toCancellationException(thM151068e, C37125r0.m152748a(this) + " is cancelling");
                if (cancellationException != null) {
                    return cancellationException;
                }
            }
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        if (!(state$kotlinx_coroutines_core instanceof InterfaceC37231w1)) {
            if (state$kotlinx_coroutines_core instanceof C36796c0) {
                return toCancellationException$default(this, ((C36796c0) state$kotlinx_coroutines_core).f136713a, null, 1, null);
            }
            return new JobCancellationException(C37125r0.m152748a(this) + " has completed normally", null, this);
        }
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Throwable] */
    @Override // kotlinx.coroutines.InterfaceC37171s2
    @NotNull
    public CancellationException getChildJobCancellationCause() {
        CancellationException cancellationExceptionM151068e;
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        CancellationException cancellationException = null;
        if (state$kotlinx_coroutines_core instanceof C36773c) {
            cancellationExceptionM151068e = ((C36773c) state$kotlinx_coroutines_core).m151068e();
        } else if (state$kotlinx_coroutines_core instanceof C36796c0) {
            cancellationExceptionM151068e = ((C36796c0) state$kotlinx_coroutines_core).f136713a;
        } else if (!(state$kotlinx_coroutines_core instanceof InterfaceC37231w1)) {
            cancellationExceptionM151068e = null;
        } else {
            throw new IllegalStateException(("Cannot be cancelling child in this state: " + state$kotlinx_coroutines_core).toString());
        }
        if (cancellationExceptionM151068e instanceof CancellationException) {
            cancellationException = cancellationExceptionM151068e;
        }
        if (cancellationException == null) {
            return new JobCancellationException("Parent job is " + m151055d0(state$kotlinx_coroutines_core), cancellationExceptionM151068e, this);
        }
        return cancellationException;
    }

    @Nullable
    public final Object getCompletedInternal$kotlinx_coroutines_core() throws Throwable {
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        if (!(state$kotlinx_coroutines_core instanceof InterfaceC37231w1)) {
            if (!(state$kotlinx_coroutines_core instanceof C36796c0)) {
                return C37087j2.m152661h(state$kotlinx_coroutines_core);
            }
            throw ((C36796c0) state$kotlinx_coroutines_core).f136713a;
        }
        throw new IllegalStateException("This job has not completed yet");
    }

    @Nullable
    public final Throwable getCompletionCause() {
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        if (state$kotlinx_coroutines_core instanceof C36773c) {
            Throwable thM151068e = ((C36773c) state$kotlinx_coroutines_core).m151068e();
            if (thM151068e != null) {
                return thM151068e;
            }
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        if (!(state$kotlinx_coroutines_core instanceof InterfaceC37231w1)) {
            if (state$kotlinx_coroutines_core instanceof C36796c0) {
                return ((C36796c0) state$kotlinx_coroutines_core).f136713a;
            }
            return null;
        }
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    public final boolean getCompletionCauseHandled() {
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        if ((state$kotlinx_coroutines_core instanceof C36796c0) && ((C36796c0) state$kotlinx_coroutines_core).m151159a()) {
            return true;
        }
        return false;
    }

    @Nullable
    public final Throwable getCompletionExceptionOrNull() {
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        if (!(state$kotlinx_coroutines_core instanceof InterfaceC37231w1)) {
            return m151036I(state$kotlinx_coroutines_core);
        }
        throw new IllegalStateException("This job has not completed yet");
    }

    @Override // kotlinx.coroutines.InterfaceC36798c2
    @Nullable
    public InterfaceC36798c2 getParent() {
        InterfaceC37221u parentHandle$kotlinx_coroutines_core = getParentHandle$kotlinx_coroutines_core();
        if (parentHandle$kotlinx_coroutines_core != null) {
            return parentHandle$kotlinx_coroutines_core.getParent();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* renamed from: h0 */
    public final Object m151059h0(InterfaceC37231w1 interfaceC37231w1, Object obj) throws Throwable {
        C36773c c36773c;
        C36796c0 c36796c0;
        C37107n2 c37107n2M151038K = m151038K(interfaceC37231w1);
        if (c37107n2M151038K == null) {
            return C37087j2.f137271c;
        }
        ?? r22 = 0;
        if (interfaceC37231w1 instanceof C36773c) {
            c36773c = (C36773c) interfaceC37231w1;
        } else {
            c36773c = null;
        }
        if (c36773c == null) {
            c36773c = new C36773c(c37107n2M151038K, false, null);
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        synchronized (c36773c) {
            if (c36773c.m151070g()) {
                return C37087j2.f137269a;
            }
            c36773c.m151073j(true);
            if (c36773c != interfaceC37231w1 && !C0995a.m1537a(_state$FU, this, interfaceC37231w1, c36773c)) {
                return C37087j2.f137271c;
            }
            boolean zM151069f = c36773c.m151069f();
            if (obj instanceof C36796c0) {
                c36796c0 = (C36796c0) obj;
            } else {
                c36796c0 = null;
            }
            if (c36796c0 != null) {
                c36773c.m151064a(c36796c0.f136713a);
            }
            Throwable thM151068e = c36773c.m151068e();
            if (!zM151069f) {
                r22 = thM151068e;
            }
            objectRef.element = r22;
            C35487h2 c35487h2 = C35487h2.f133515a;
            if (r22 != 0) {
                m151046T(c37107n2M151038K, r22);
            }
            C37225v c37225vM151035H = m151035H(interfaceC37231w1);
            if (c37225vM151035H != null && m151060j0(c36773c, c37225vM151035H, obj)) {
                return C37087j2.f137270b;
            }
            return m151034G(c36773c, obj);
        }
    }

    @Override // kotlinx.coroutines.InterfaceC36798c2
    public boolean isActive() {
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        if ((state$kotlinx_coroutines_core instanceof InterfaceC37231w1) && ((InterfaceC37231w1) state$kotlinx_coroutines_core).isActive()) {
            return true;
        }
        return false;
    }

    @Override // kotlinx.coroutines.InterfaceC36798c2
    public final boolean isCancelled() {
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        if (!(state$kotlinx_coroutines_core instanceof C36796c0)) {
            if (!(state$kotlinx_coroutines_core instanceof C36773c) || !((C36773c) state$kotlinx_coroutines_core).m151069f()) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // kotlinx.coroutines.InterfaceC36798c2
    public final boolean isCompleted() {
        return !(getState$kotlinx_coroutines_core() instanceof InterfaceC37231w1);
    }

    public final boolean isCompletedExceptionally() {
        return getState$kotlinx_coroutines_core() instanceof C36796c0;
    }

    @Override // kotlinx.coroutines.InterfaceC36798c2
    @Nullable
    public final Object join(@NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        if (!m151040M()) {
            C36859f2.m151785z(interfaceC35446e.getContext());
            return C35487h2.f133515a;
        }
        Object objM151041N = m151041N(interfaceC35446e);
        if (objM151041N == C35460b.m143544l()) {
            return objM151041N;
        }
        return C35487h2.f133515a;
    }

    public final boolean makeCompleting$kotlinx_coroutines_core(@Nullable Object obj) {
        Object objM151058g0;
        do {
            objM151058g0 = m151058g0(getState$kotlinx_coroutines_core(), obj);
            if (objM151058g0 == C37087j2.f137269a) {
                return false;
            }
            if (objM151058g0 == C37087j2.f137270b) {
                return true;
            }
        } while (objM151058g0 == C37087j2.f137271c);
        afterCompletion(objM151058g0);
        return true;
    }

    @Nullable
    public final Object makeCompletingOnce$kotlinx_coroutines_core(@Nullable Object obj) {
        Object objM151058g0;
        do {
            objM151058g0 = m151058g0(getState$kotlinx_coroutines_core(), obj);
            if (objM151058g0 == C37087j2.f137269a) {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + obj, m151036I(obj));
            }
        } while (objM151058g0 == C37087j2.f137271c);
        return objM151058g0;
    }

    @Override // kotlin.coroutines.InterfaceC35450i.b, kotlin.coroutines.InterfaceC35450i
    @NotNull
    public InterfaceC35450i minusKey(@NotNull InterfaceC35450i.c<?> cVar) {
        return InterfaceC36798c2.a.m151168h(this, cVar);
    }

    @NotNull
    public String nameString$kotlinx_coroutines_core() {
        return C37125r0.m152748a(this);
    }

    @Override // kotlinx.coroutines.InterfaceC37229w
    public final void parentCancelled(@NotNull InterfaceC37171s2 interfaceC37171s2) throws Throwable {
        cancelImpl$kotlinx_coroutines_core(interfaceC37171s2);
    }

    public final void removeNode$kotlinx_coroutines_core(@NotNull AbstractC37025i2 abstractC37025i2) {
        Object state$kotlinx_coroutines_core;
        do {
            state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
            if (state$kotlinx_coroutines_core instanceof AbstractC37025i2) {
                if (state$kotlinx_coroutines_core != abstractC37025i2) {
                    return;
                }
            } else {
                if ((state$kotlinx_coroutines_core instanceof InterfaceC37231w1) && ((InterfaceC37231w1) state$kotlinx_coroutines_core).mo151065b() != null) {
                    abstractC37025i2.mo152419v();
                    return;
                }
                return;
            }
        } while (!C0995a.m1537a(_state$FU, this, state$kotlinx_coroutines_core, C37087j2.f137278j));
    }

    @Override // kotlinx.coroutines.InterfaceC36798c2
    public final boolean start() {
        int iM151054b0;
        do {
            iM151054b0 = m151054b0(getState$kotlinx_coroutines_core());
            if (iM151054b0 == 0) {
                return false;
            }
        } while (iM151054b0 != 1);
        return true;
    }

    /* renamed from: z */
    public final void m151062z(Throwable th2, List<? extends Throwable> list) {
        if (list.size() > 1) {
            Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(list.size()));
            for (Throwable th3 : list) {
                if (th3 != th2 && th3 != th2 && !(th3 instanceof CancellationException) && setNewSetFromMap.add(th3)) {
                    C36585s.m149258a(th2, th3);
                }
            }
        }
    }

    @Override // kotlinx.coroutines.InterfaceC36798c2
    public void cancel(@Nullable CancellationException cancellationException) throws Throwable {
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(cancellationExceptionMessage(), null, this);
        }
        cancelInternal(cancellationException);
    }

    public static /* synthetic */ void getOnAwaitInternal$annotations() {
    }

    public static /* synthetic */ void getOnJoin$annotations() {
    }

    public void onStart() {
    }

    public void afterCompletion(@Nullable Object obj) {
    }

    public void handleOnCompletionException$kotlinx_coroutines_core(@NotNull Throwable th2) throws Throwable {
        throw th2;
    }

    public void onCancelling(@Nullable Throwable th2) {
    }

    public void onCompletionInternal(@Nullable Object obj) {
    }
}
