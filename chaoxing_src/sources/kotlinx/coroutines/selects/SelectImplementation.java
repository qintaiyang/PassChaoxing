package kotlinx.coroutines.selects;

import androidx.concurrent.futures.C0995a;
import j50.InterfaceC35066i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36762y0;
import kotlin.InterfaceC36765z0;
import kotlin.collections.C35378g0;
import kotlin.collections.C35411r0;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.AbstractC37099m;
import kotlinx.coroutines.C37114p;
import kotlinx.coroutines.InterfaceC37014g1;
import kotlinx.coroutines.InterfaceC37109o;
import kotlinx.coroutines.InterfaceC37170s1;
import kotlinx.coroutines.internal.AbstractC37057m0;
import kotlinx.coroutines.selects.InterfaceC37196b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;
import p50.InterfaceC38925j;
import p50.InterfaceC38939x;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;
import q50.InterfaceC39215q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSelect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Select.kt\nkotlinx/coroutines/selects/SelectImplementation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 5 CompletionHandler.kt\nkotlinx/coroutines/CompletionHandlerKt\n+ 6 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n*L\n1#1,873:1\n1#2:874\n2624#3,3:875\n1855#3,2:888\n1855#3,2:896\n1855#3,2:898\n314#4,9:878\n323#4,2:890\n19#5:887\n153#6,4:892\n*S KotlinDebug\n*F\n+ 1 Select.kt\nkotlinx/coroutines/selects/SelectImplementation\n*L\n505#1:875,3\n569#1:888,2\n726#1:896,2\n751#1:898,2\n545#1:878,9\n545#1:890,2\n561#1:887\n711#1:892,4\n*E\n"})
@InterfaceC36762y0
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class SelectImplementation<R> extends AbstractC37099m implements InterfaceC37196b<R>, InterfaceC37205k<R> {

    /* renamed from: f */
    @NotNull
    public static final AtomicReferenceFieldUpdater f137494f = AtomicReferenceFieldUpdater.newUpdater(SelectImplementation.class, Object.class, "state");

    /* renamed from: a */
    @NotNull
    public final InterfaceC35450i f137495a;

    /* renamed from: c */
    @Nullable
    public Object f137497c;

    @InterfaceC38939x
    @Nullable
    private volatile Object state = SelectKt.f137514f;

    /* renamed from: b */
    @Nullable
    public List<SelectImplementation<R>.C37193a> f137496b = new ArrayList(2);

    /* renamed from: d */
    public int f137498d = -1;

    /* renamed from: e */
    @Nullable
    public Object f137499e = SelectKt.f137517i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSelect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Select.kt\nkotlinx/coroutines/selects/SelectImplementation$ClauseData\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,873:1\n1#2:874\n*E\n"})
    /* renamed from: kotlinx.coroutines.selects.SelectImplementation$a */
    public final class C37193a {

        /* renamed from: a */
        @InterfaceC38922g
        @NotNull
        public final Object f137500a;

        /* renamed from: b */
        @NotNull
        public final InterfaceC39215q<Object, InterfaceC37204j<?>, Object, C35487h2> f137501b;

        /* renamed from: c */
        @NotNull
        public final InterfaceC39215q<Object, Object, Object, Object> f137502c;

        /* renamed from: d */
        @Nullable
        public final Object f137503d;

        /* renamed from: e */
        @NotNull
        public final Object f137504e;

        /* renamed from: f */
        @InterfaceC38922g
        @Nullable
        public final InterfaceC39215q<InterfaceC37204j<?>, Object, Object, InterfaceC39210l<Throwable, C35487h2>> f137505f;

        /* renamed from: g */
        @InterfaceC38922g
        @Nullable
        public Object f137506g;

        /* renamed from: h */
        @InterfaceC38922g
        public int f137507h = -1;

        /* JADX WARN: Multi-variable type inference failed */
        public C37193a(@NotNull Object obj, @NotNull InterfaceC39215q<Object, ? super InterfaceC37204j<?>, Object, C35487h2> interfaceC39215q, @NotNull InterfaceC39215q<Object, Object, Object, ? extends Object> interfaceC39215q2, @Nullable Object obj2, @NotNull Object obj3, @Nullable InterfaceC39215q<? super InterfaceC37204j<?>, Object, Object, ? extends InterfaceC39210l<? super Throwable, C35487h2>> interfaceC39215q3) {
            this.f137500a = obj;
            this.f137501b = interfaceC39215q;
            this.f137502c = interfaceC39215q2;
            this.f137503d = obj2;
            this.f137504e = obj3;
            this.f137505f = interfaceC39215q3;
        }

        @Nullable
        /* renamed from: a */
        public final InterfaceC39210l<Throwable, C35487h2> m153051a(@NotNull InterfaceC37204j<?> interfaceC37204j, @Nullable Object obj) {
            InterfaceC39215q<InterfaceC37204j<?>, Object, Object, InterfaceC39210l<Throwable, C35487h2>> interfaceC39215q = this.f137505f;
            if (interfaceC39215q != null) {
                return interfaceC39215q.invoke(interfaceC37204j, this.f137503d, obj);
            }
            return null;
        }

        /* renamed from: b */
        public final void m153052b() {
            Object obj = this.f137506g;
            SelectImplementation<R> selectImplementation = SelectImplementation.this;
            if (obj instanceof AbstractC37057m0) {
                ((AbstractC37057m0) obj).mo151525q(this.f137507h, null, selectImplementation.getContext());
                return;
            }
            InterfaceC37014g1 interfaceC37014g1 = obj instanceof InterfaceC37014g1 ? (InterfaceC37014g1) obj : null;
            if (interfaceC37014g1 != null) {
                interfaceC37014g1.dispose();
            }
        }

        @Nullable
        /* renamed from: c */
        public final Object m153053c(@Nullable Object obj, @NotNull InterfaceC35446e<? super R> interfaceC35446e) {
            Object obj2 = this.f137504e;
            if (this.f137503d == SelectKt.m153067l()) {
                C35645f0.m144274n(obj2, "null cannot be cast to non-null type kotlin.coroutines.SuspendFunction0<R of kotlinx.coroutines.selects.SelectImplementation>");
                return ((InterfaceC39210l) obj2).invoke(interfaceC35446e);
            }
            C35645f0.m144274n(obj2, "null cannot be cast to non-null type kotlin.coroutines.SuspendFunction1<kotlin.Any?, R of kotlinx.coroutines.selects.SelectImplementation>");
            return ((InterfaceC39214p) obj2).invoke(obj, interfaceC35446e);
        }

        @Nullable
        /* renamed from: d */
        public final Object m153054d(@Nullable Object obj) {
            return this.f137502c.invoke(this.f137500a, this.f137503d, obj);
        }

        /* renamed from: e */
        public final boolean m153055e(@NotNull SelectImplementation<R> selectImplementation) {
            this.f137501b.invoke(this.f137500a, selectImplementation, this.f137503d);
            return selectImplementation.f137499e == SelectKt.f137517i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D */
    public final boolean m153015D() {
        return f137494f.get(this) == SelectKt.f137516h;
    }

    /* renamed from: I */
    public static /* synthetic */ void m153017I(SelectImplementation selectImplementation, C37193a c37193a, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: register");
        }
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        selectImplementation.m153033H(c37193a, z11);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m153028A(InterfaceC35446e<? super R> interfaceC35446e) throws Throwable {
        SelectImplementation$doSelectSuspend$1 selectImplementation$doSelectSuspend$1;
        SelectImplementation<R> selectImplementation;
        if (interfaceC35446e instanceof SelectImplementation$doSelectSuspend$1) {
            selectImplementation$doSelectSuspend$1 = (SelectImplementation$doSelectSuspend$1) interfaceC35446e;
            int i11 = selectImplementation$doSelectSuspend$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                selectImplementation$doSelectSuspend$1.label = i11 - Integer.MIN_VALUE;
            } else {
                selectImplementation$doSelectSuspend$1 = new SelectImplementation$doSelectSuspend$1(this, interfaceC35446e);
            }
        }
        Object obj = selectImplementation$doSelectSuspend$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = selectImplementation$doSelectSuspend$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            selectImplementation$doSelectSuspend$1.L$0 = this;
            selectImplementation$doSelectSuspend$1.label = 1;
            if (m153038N(selectImplementation$doSelectSuspend$1) != objM143544l) {
                selectImplementation = this;
            }
        }
        if (i12 != 1) {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C35328a1.m140697n(obj);
            return obj;
        }
        selectImplementation = (SelectImplementation) selectImplementation$doSelectSuspend$1.L$0;
        C35328a1.m140697n(obj);
        selectImplementation$doSelectSuspend$1.L$0 = null;
        selectImplementation$doSelectSuspend$1.label = 2;
        Object objM153049x = selectImplementation.m153049x(selectImplementation$doSelectSuspend$1);
        return objM153049x == objM143544l ? objM143544l : objM153049x;
    }

    /* renamed from: B */
    public final SelectImplementation<R>.C37193a m153029B(Object obj) {
        List<SelectImplementation<R>.C37193a> list = this.f137496b;
        Object obj2 = null;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((C37193a) next).f137500a == obj) {
                obj2 = next;
                break;
            }
        }
        SelectImplementation<R>.C37193a c37193a = (C37193a) obj2;
        if (c37193a != null) {
            return c37193a;
        }
        throw new IllegalStateException(("Clause with object " + obj + " is not found").toString());
    }

    /* renamed from: C */
    public final boolean m153030C() {
        Object obj = f137494f.get(this);
        return obj == SelectKt.f137514f || (obj instanceof List);
    }

    /* renamed from: E */
    public final boolean m153031E() {
        return f137494f.get(this) instanceof C37193a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m153032G(SelectImplementation<R>.C37193a c37193a, Object obj, InterfaceC35446e<? super R> interfaceC35446e) throws Throwable {
        C37194xf491fb2a c37194xf491fb2a;
        if (interfaceC35446e instanceof C37194xf491fb2a) {
            c37194xf491fb2a = (C37194xf491fb2a) interfaceC35446e;
            int i11 = c37194xf491fb2a.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c37194xf491fb2a.label = i11 - Integer.MIN_VALUE;
            } else {
                c37194xf491fb2a = new C37194xf491fb2a(this, interfaceC35446e);
            }
        }
        Object obj2 = c37194xf491fb2a.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = c37194xf491fb2a.label;
        if (i12 != 0) {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C35328a1.m140697n(obj2);
            return obj2;
        }
        C35328a1.m140697n(obj2);
        Object objM153054d = c37193a.m153054d(obj);
        c37194xf491fb2a.label = 1;
        Object objM153053c = c37193a.m153053c(objM153054d, c37194xf491fb2a);
        return objM153053c == objM143544l ? objM143544l : objM153053c;
    }

    @InterfaceC38925j(name = "register")
    /* renamed from: H */
    public final void m153033H(@NotNull SelectImplementation<R>.C37193a c37193a, boolean z11) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f137494f;
        if (atomicReferenceFieldUpdater.get(this) instanceof C37193a) {
            return;
        }
        if (!z11) {
            m153047v(c37193a.f137500a);
        }
        if (!c37193a.m153055e(this)) {
            atomicReferenceFieldUpdater.set(this, c37193a);
            return;
        }
        if (!z11) {
            List<SelectImplementation<R>.C37193a> list = this.f137496b;
            C35645f0.m144273m(list);
            list.add(c37193a);
        }
        c37193a.f137506g = this.f137497c;
        c37193a.f137507h = this.f137498d;
        this.f137497c = null;
        this.f137498d = -1;
    }

    /* renamed from: L */
    public final int m153036L(Object obj, Object obj2) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f137494f;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj3 instanceof InterfaceC37109o) {
                SelectImplementation<R>.C37193a c37193aM153029B = m153029B(obj);
                if (c37193aM153029B == null) {
                    continue;
                } else {
                    InterfaceC39210l<Throwable, C35487h2> interfaceC39210lM153051a = c37193aM153029B.m153051a(this, obj2);
                    if (C0995a.m1537a(atomicReferenceFieldUpdater, this, obj3, c37193aM153029B)) {
                        this.f137499e = obj2;
                        if (SelectKt.m153070o((InterfaceC37109o) obj3, interfaceC39210lM153051a)) {
                            return 0;
                        }
                        this.f137499e = null;
                        return 2;
                    }
                }
            } else {
                if (C35645f0.m144267g(obj3, SelectKt.f137515g) ? true : obj3 instanceof C37193a) {
                    return 3;
                }
                if (C35645f0.m144267g(obj3, SelectKt.f137516h)) {
                    return 2;
                }
                if (C35645f0.m144267g(obj3, SelectKt.f137514f)) {
                    if (C0995a.m1537a(atomicReferenceFieldUpdater, this, obj3, C35378g0.m142517l(obj))) {
                        return 1;
                    }
                } else {
                    if (!(obj3 instanceof List)) {
                        throw new IllegalStateException(("Unexpected state: " + obj3).toString());
                    }
                    if (C0995a.m1537a(atomicReferenceFieldUpdater, this, obj3, C35411r0.m143202J4((Collection) obj3, obj))) {
                        return 1;
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0062, code lost:
    
        r0 = r0.getResult();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006a, code lost:
    
        if (r0 != kotlin.coroutines.intrinsics.C35460b.m143544l()) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006c, code lost:
    
        h50.C33548f.m135800c(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0073, code lost:
    
        if (r0 != kotlin.coroutines.intrinsics.C35460b.m143544l()) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0075, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0078, code lost:
    
        return kotlin.C35487h2.f133515a;
     */
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m153038N(InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        C37114p c37114p = new C37114p(IntrinsicsKt__IntrinsicsJvmKt.m143537e(interfaceC35446e), 1);
        c37114p.initCancellability();
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f137494f;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == SelectKt.f137514f) {
                if (C0995a.m1537a(f137494f, this, obj, c37114p)) {
                    c37114p.invokeOnCancellation(this);
                    break;
                }
            } else if (obj instanceof List) {
                if (C0995a.m1537a(f137494f, this, obj, SelectKt.f137514f)) {
                    Iterator it = ((Iterable) obj).iterator();
                    while (it.hasNext()) {
                        m153034J(it.next());
                    }
                }
            } else {
                if (!(obj instanceof C37193a)) {
                    throw new IllegalStateException(("unexpected state: " + obj).toString());
                }
                c37114p.resume(C35487h2.f133515a, ((C37193a) obj).m153051a(this, this.f137499e));
            }
        }
    }

    @Override // kotlinx.coroutines.selects.InterfaceC37196b
    /* renamed from: a */
    public void mo153039a(@NotNull InterfaceC37197c interfaceC37197c, @NotNull InterfaceC39210l<? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39210l) {
        m153017I(this, new C37193a(interfaceC37197c.mo153083d(), interfaceC37197c.mo153082c(), interfaceC37197c.mo153081b(), SelectKt.m153067l(), interfaceC39210l, interfaceC37197c.mo153080a()), false, 1, null);
    }

    @Override // kotlinx.coroutines.selects.InterfaceC37196b
    /* renamed from: b */
    public <Q> void mo153040b(@NotNull InterfaceC37199e<? extends Q> interfaceC37199e, @NotNull InterfaceC39214p<? super Q, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p) {
        m153017I(this, new C37193a(interfaceC37199e.mo153083d(), interfaceC37199e.mo153082c(), interfaceC37199e.mo153081b(), null, interfaceC39214p, interfaceC37199e.mo153080a()), false, 1, null);
    }

    @Override // kotlinx.coroutines.selects.InterfaceC37196b
    /* renamed from: e */
    public <P, Q> void mo153041e(@NotNull InterfaceC37201g<? super P, ? extends Q> interfaceC37201g, P p11, @NotNull InterfaceC39214p<? super Q, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p) {
        m153017I(this, new C37193a(interfaceC37201g.mo153083d(), interfaceC37201g.mo153082c(), interfaceC37201g.mo153081b(), p11, interfaceC39214p, interfaceC37201g.mo153080a()), false, 1, null);
    }

    @Override // kotlinx.coroutines.selects.InterfaceC37204j
    /* renamed from: g */
    public void mo153043g(@Nullable Object obj) {
        this.f137499e = obj;
    }

    @Override // kotlinx.coroutines.selects.InterfaceC37204j
    @NotNull
    public InterfaceC35450i getContext() {
        return this.f137495a;
    }

    @Override // kotlinx.coroutines.selects.InterfaceC37204j
    /* renamed from: h */
    public void mo153044h(@NotNull InterfaceC37014g1 interfaceC37014g1) {
        this.f137497c = interfaceC37014g1;
    }

    @Override // q50.InterfaceC39210l
    public /* bridge */ /* synthetic */ C35487h2 invoke(Throwable th2) {
        mo151744l(th2);
        return C35487h2.f133515a;
    }

    @Override // kotlinx.coroutines.InterfaceC37113o3
    public void invokeOnCancellation(@NotNull AbstractC37057m0<?> abstractC37057m0, int i11) {
        this.f137497c = abstractC37057m0;
        this.f137498d = i11;
    }

    @Override // kotlinx.coroutines.AbstractC37104n
    /* renamed from: l */
    public void mo151744l(@Nullable Throwable th2) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f137494f;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (obj == SelectKt.f137515g) {
                return;
            }
        } while (!C0995a.m1537a(atomicReferenceFieldUpdater, this, obj, SelectKt.f137516h));
        List<SelectImplementation<R>.C37193a> list = this.f137496b;
        if (list == null) {
            return;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((C37193a) it.next()).m153052b();
        }
        this.f137499e = SelectKt.f137517i;
        this.f137496b = null;
    }

    /* renamed from: v */
    public final void m153047v(Object obj) {
        List<SelectImplementation<R>.C37193a> list = this.f137496b;
        C35645f0.m144273m(list);
        List<SelectImplementation<R>.C37193a> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            if (((C37193a) it.next()).f137500a == obj) {
                throw new IllegalStateException(("Cannot use select clauses on the same object: " + obj).toString());
            }
        }
    }

    /* renamed from: w */
    public final void m153048w(SelectImplementation<R>.C37193a c37193a) {
        List<SelectImplementation<R>.C37193a> list = this.f137496b;
        if (list == null) {
            return;
        }
        for (SelectImplementation<R>.C37193a c37193a2 : list) {
            if (c37193a2 != c37193a) {
                c37193a2.m153052b();
            }
        }
        f137494f.set(this, SelectKt.f137515g);
        this.f137499e = SelectKt.f137517i;
        this.f137496b = null;
    }

    /* renamed from: x */
    public final Object m153049x(InterfaceC35446e<? super R> interfaceC35446e) {
        Object obj = f137494f.get(this);
        C35645f0.m144274n(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation.ClauseData<R of kotlinx.coroutines.selects.SelectImplementation>");
        SelectImplementation<R>.C37193a c37193a = (C37193a) obj;
        Object obj2 = this.f137499e;
        m153048w(c37193a);
        return c37193a.m153053c(c37193a.m153054d(obj2), interfaceC35446e);
    }

    public SelectImplementation(@NotNull InterfaceC35450i interfaceC35450i) {
        this.f137495a = interfaceC35450i;
    }

    /* renamed from: F */
    private final void m153016F(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, InterfaceC39210l<Object, C35487h2> interfaceC39210l, Object obj) {
        while (true) {
            interfaceC39210l.invoke(atomicReferenceFieldUpdater.get(obj));
        }
    }

    @InterfaceC36762y0
    /* renamed from: z */
    public static /* synthetic */ <R> Object m153027z(SelectImplementation<R> selectImplementation, InterfaceC35446e<? super R> interfaceC35446e) {
        if (selectImplementation.m153031E()) {
            return selectImplementation.m153049x(interfaceC35446e);
        }
        return selectImplementation.m153028A(interfaceC35446e);
    }

    /* renamed from: J */
    public final void m153034J(Object obj) {
        SelectImplementation<R>.C37193a c37193aM153029B = m153029B(obj);
        C35645f0.m144273m(c37193aM153029B);
        c37193aM153029B.f137506g = null;
        c37193aM153029B.f137507h = -1;
        m153033H(c37193aM153029B, true);
    }

    @NotNull
    /* renamed from: K */
    public final TrySelectDetailedResult m153035K(@NotNull Object obj, @Nullable Object obj2) {
        return SelectKt.m153059d(m153036L(obj, obj2));
    }

    /* renamed from: M */
    public final void m153037M(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, InterfaceC39210l<Object, ? extends Object> interfaceC39210l, Object obj) {
        Object obj2;
        do {
            obj2 = atomicReferenceFieldUpdater.get(obj);
        } while (!C0995a.m1537a(atomicReferenceFieldUpdater, obj, obj2, interfaceC39210l.invoke(obj2)));
    }

    @Override // kotlinx.coroutines.selects.InterfaceC37196b
    /* renamed from: f */
    public <P, Q> void mo153042f(@NotNull InterfaceC37201g<? super P, ? extends Q> interfaceC37201g, @NotNull InterfaceC39214p<? super Q, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p) {
        InterfaceC37196b.a.m153078a(this, interfaceC37201g, interfaceC39214p);
    }

    @Override // kotlinx.coroutines.selects.InterfaceC37196b
    @InterfaceC35066i
    @InterfaceC37170s1
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Replaced with the same extension function", replaceWith = @InterfaceC36765z0(expression = "onTimeout", imports = {"kotlinx.coroutines.selects.onTimeout"}))
    /* renamed from: i */
    public void mo153045i(long j11, @NotNull InterfaceC39210l<? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39210l) {
        InterfaceC37196b.a.m153079b(this, j11, interfaceC39210l);
    }

    @Override // kotlinx.coroutines.selects.InterfaceC37204j
    /* renamed from: k */
    public boolean mo153046k(@NotNull Object obj, @Nullable Object obj2) {
        if (m153036L(obj, obj2) == 0) {
            return true;
        }
        return false;
    }

    @InterfaceC36762y0
    @Nullable
    /* renamed from: y */
    public Object mo153050y(@NotNull InterfaceC35446e<? super R> interfaceC35446e) {
        return m153027z(this, interfaceC35446e);
    }
}
