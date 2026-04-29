package kotlinx.coroutines.debug.internal;

import c50.C3132g;
import h50.InterfaceC33545c;
import java.io.PrintStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.C35632j1;
import kotlin.InterfaceC36762y0;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.C35340a0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35388j1;
import kotlin.collections.C35411r0;
import kotlin.concurrent.C35438b;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35679w0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.C36670g0;
import kotlin.text.C36707z;
import kotlinx.coroutines.C36859f2;
import kotlinx.coroutines.C37100m0;
import kotlinx.coroutines.C37105n0;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.InterfaceC36798c2;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.debug.internal.DebugProbesImpl;
import kotlinx.coroutines.internal.C37055l0;
import kotlinx.coroutines.internal.C37061o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p035b.C2827a;
import p50.InterfaceC38922g;
import p50.InterfaceC38925j;
import p50.InterfaceC38939x;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nDebugProbesImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DebugProbesImpl.kt\nkotlinx/coroutines/debug/internal/DebugProbesImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 6 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,620:1\n150#1:638\n151#1,4:640\n156#1,5:645\n150#1:650\n151#1,4:652\n156#1,5:657\n1#2:621\n1#2:639\n1#2:651\n766#3:622\n857#3,2:623\n1208#3,2:625\n1238#3,4:627\n1855#3,2:665\n350#3,7:673\n1819#3,8:680\n603#4:631\n603#4:644\n603#4:656\n603#4:662\n1295#4,2:663\n37#5,2:632\n37#5,2:634\n37#5,2:636\n1627#6,6:667\n1735#6,6:688\n*S KotlinDebug\n*F\n+ 1 DebugProbesImpl.kt\nkotlinx/coroutines/debug/internal/DebugProbesImpl\n*L\n245#1:638\n245#1:640,4\n245#1:645,5\n252#1:650\n252#1:652,4\n252#1:657,5\n245#1:639\n252#1:651\n110#1:622\n110#1:623,2\n111#1:625,2\n111#1:627,4\n307#1:665,2\n416#1:673,7\n506#1:680,8\n154#1:631\n245#1:644\n252#1:656\n287#1:662\n288#1:663,2\n211#1:632,2\n212#1:634,2\n213#1:636,2\n355#1:667,6\n558#1:688,6\n*E\n"})
@InterfaceC36762y0
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class DebugProbesImpl {

    /* renamed from: a */
    @NotNull
    public static final DebugProbesImpl f136841a;

    /* renamed from: b */
    @NotNull
    public static final StackTraceElement f136842b;

    /* renamed from: c */
    @NotNull
    public static final SimpleDateFormat f136843c;

    /* renamed from: d */
    @Nullable
    public static Thread f136844d;

    /* renamed from: e */
    @NotNull
    public static final ConcurrentWeakMap<C36837a<?>, Boolean> f136845e;

    /* renamed from: f */
    public static boolean f136846f;

    /* renamed from: g */
    public static boolean f136847g;

    /* renamed from: h */
    public static boolean f136848h;

    /* renamed from: i */
    @Nullable
    public static final InterfaceC39210l<Boolean, C35487h2> f136849i;

    /* renamed from: j */
    @NotNull
    public static final ConcurrentWeakMap<InterfaceC33545c, DebugCoroutineInfoImpl> f136850j;

    /* renamed from: k */
    @NotNull
    public static final C36838b f136851k;

    /* renamed from: l */
    @NotNull
    public static final C36839c f136852l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.debug.internal.DebugProbesImpl$a */
    public static final class C36837a<T> implements InterfaceC35446e<T>, InterfaceC33545c {

        /* renamed from: a */
        @InterfaceC38922g
        @NotNull
        public final InterfaceC35446e<T> f136853a;

        /* renamed from: b */
        @InterfaceC38922g
        @NotNull
        public final DebugCoroutineInfoImpl f136854b;

        /* renamed from: a */
        public final C36850i m151714a() {
            return this.f136854b.m151658d();
        }

        @Override // kotlin.coroutines.InterfaceC35446e
        @NotNull
        public InterfaceC35450i getContext() {
            return this.f136853a.getContext();
        }

        @Override // kotlin.coroutines.InterfaceC35446e
        public void resumeWith(@NotNull Object obj) {
            DebugProbesImpl.f136841a.m151675F(this);
            this.f136853a.resumeWith(obj);
        }

        @NotNull
        public String toString() {
            return this.f136853a.toString();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public C36837a(@NotNull InterfaceC35446e<? super T> interfaceC35446e, @NotNull DebugCoroutineInfoImpl debugCoroutineInfoImpl) {
            this.f136853a = interfaceC35446e;
            this.f136854b = debugCoroutineInfoImpl;
        }

        @Override // h50.InterfaceC33545c
        @Nullable
        public InterfaceC33545c getCallerFrame() {
            C36850i c36850iM151714a = m151714a();
            if (c36850iM151714a != null) {
                return c36850iM151714a.getCallerFrame();
            }
            return null;
        }

        @Override // h50.InterfaceC33545c
        @Nullable
        public StackTraceElement getStackTraceElement() {
            C36850i c36850iM151714a = m151714a();
            if (c36850iM151714a != null) {
                return c36850iM151714a.getStackTraceElement();
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.debug.internal.DebugProbesImpl$b */
    public static final class C36838b {

        /* renamed from: a */
        @NotNull
        public static final AtomicIntegerFieldUpdater f136855a = AtomicIntegerFieldUpdater.newUpdater(C36838b.class, "installations");

        @InterfaceC38939x
        private volatile int installations;

        public C36838b() {
        }

        public /* synthetic */ C36838b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.debug.internal.DebugProbesImpl$c */
    public static final class C36839c {

        /* renamed from: a */
        @NotNull
        public static final AtomicLongFieldUpdater f136856a = AtomicLongFieldUpdater.newUpdater(C36839c.class, "sequenceNumber");

        @InterfaceC38939x
        private volatile long sequenceNumber;

        public C36839c() {
        }

        public /* synthetic */ C36839c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 DebugProbesImpl.kt\nkotlinx/coroutines/debug/internal/DebugProbesImpl\n*L\n1#1,328:1\n154#2:329\n*E\n"})
    /* renamed from: kotlinx.coroutines.debug.internal.DebugProbesImpl$d */
    public static final class C36840d<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return C3132g.m5184l(Long.valueOf(((C36837a) t11).f136854b.f136838b), Long.valueOf(((C36837a) t12).f136854b.f136838b));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 DebugProbesImpl.kt\nkotlinx/coroutines/debug/internal/DebugProbesImpl\n*L\n1#1,328:1\n287#2:329\n*E\n"})
    /* renamed from: kotlinx.coroutines.debug.internal.DebugProbesImpl$e */
    public static final class C36841e<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return C3132g.m5184l(Long.valueOf(((C36837a) t11).f136854b.f136838b), Long.valueOf(((C36837a) t12).f136854b.f136838b));
        }
    }

    @InterfaceC38925j(name = "dumpCoroutines")
    /* renamed from: f */
    public final void m151694f(@NotNull PrintStream printStream) {
        synchronized (printStream) {
            f136841a.m151698j(printStream);
            C35487h2 c35487h2 = C35487h2.f133515a;
        }
    }

    /* renamed from: o */
    public final Pair<Integer, Integer> m151703o(int i11, StackTraceElement[] stackTraceElementArr, List<StackTraceElement> list) {
        for (int i12 = 0; i12 < 3; i12++) {
            int iM151704p = f136841a.m151704p((i11 - 1) - i12, stackTraceElementArr, list);
            if (iM151704p != -1) {
                return C35632j1.m144207a(Integer.valueOf(iM151704p), Integer.valueOf(i12));
            }
        }
        return C35632j1.m144207a(-1, 0);
    }

    /* renamed from: t */
    public final InterfaceC39210l<Boolean, C35487h2> m151707t() {
        Object objM170506constructorimpl;
        try {
            Result.C35324a c35324a = Result.Companion;
            Object objNewInstance = Class.forName("kotlinx.coroutines.debug.internal.ByteBuddyDynamicAttach").getConstructors()[0].newInstance(null);
            C35645f0.m144274n(objNewInstance, "null cannot be cast to non-null type kotlin.Function1<kotlin.Boolean, kotlin.Unit>");
            objM170506constructorimpl = Result.m170506constructorimpl((InterfaceC39210l) C35679w0.m144486q(objNewInstance, 1));
        } catch (Throwable th2) {
            Result.C35324a c35324a2 = Result.Companion;
            objM170506constructorimpl = Result.m170506constructorimpl(C35328a1.m140684a(th2));
        }
        return (InterfaceC39210l) (Result.m170512isFailureimpl(objM170506constructorimpl) ? null : objM170506constructorimpl);
    }

    static {
        DebugProbesImpl debugProbesImpl = new DebugProbesImpl();
        f136841a = debugProbesImpl;
        f136842b = new C2827a().m3047b();
        f136843c = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        DefaultConstructorMarker defaultConstructorMarker = null;
        f136845e = new ConcurrentWeakMap<>(false, 1, defaultConstructorMarker);
        f136846f = true;
        f136847g = true;
        f136848h = true;
        f136849i = debugProbesImpl.m151707t();
        f136850j = new ConcurrentWeakMap<>(true);
        f136851k = new C36838b(defaultConstructorMarker);
        f136852l = new C36839c(defaultConstructorMarker);
    }

    /* renamed from: C */
    public final C36837a<?> m151672C(InterfaceC33545c interfaceC33545c) {
        while (!(interfaceC33545c instanceof C36837a)) {
            interfaceC33545c = interfaceC33545c.getCallerFrame();
            if (interfaceC33545c == null) {
                return null;
            }
        }
        return (C36837a) interfaceC33545c;
    }

    /* renamed from: D */
    public final C36837a<?> m151673D(InterfaceC35446e<?> interfaceC35446e) {
        InterfaceC33545c interfaceC33545c = interfaceC35446e instanceof InterfaceC33545c ? (InterfaceC33545c) interfaceC35446e : null;
        if (interfaceC33545c != null) {
            return m151672C(interfaceC33545c);
        }
        return null;
    }

    /* renamed from: E */
    public final void m151674E(PrintStream printStream, List<StackTraceElement> list) {
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            printStream.print("\n\tat " + ((StackTraceElement) it.next()));
        }
    }

    /* renamed from: F */
    public final void m151675F(C36837a<?> c36837a) {
        InterfaceC33545c interfaceC33545cM151679J;
        f136845e.remove(c36837a);
        InterfaceC33545c interfaceC33545cM151660f = c36837a.f136854b.m151660f();
        if (interfaceC33545cM151660f == null || (interfaceC33545cM151679J = m151679J(interfaceC33545cM151660f)) == null) {
            return;
        }
        f136850j.remove(interfaceC33545cM151679J);
    }

    /* renamed from: H */
    public final void m151677H(@NotNull InterfaceC35446e<?> interfaceC35446e) {
        m151690U(interfaceC35446e, C36845d.f136873b);
    }

    /* renamed from: I */
    public final void m151678I(@NotNull InterfaceC35446e<?> interfaceC35446e) {
        m151690U(interfaceC35446e, C36845d.f136874c);
    }

    /* renamed from: L */
    public final void m151681L(boolean z11) {
        f136847g = z11;
    }

    /* renamed from: M */
    public final void m151682M(boolean z11) {
        f136848h = z11;
    }

    /* renamed from: N */
    public final void m151683N(boolean z11) {
        f136846f = z11;
    }

    /* renamed from: O */
    public final void m151684O() {
        f136844d = C35438b.m143489c(false, true, null, "Coroutines Debugger Cleaner", 0, new InterfaceC39199a<C35487h2>() { // from class: kotlinx.coroutines.debug.internal.DebugProbesImpl$startWeakRefCleanerThread$1
            @Override // q50.InterfaceC39199a
            public /* bridge */ /* synthetic */ C35487h2 invoke() throws InterruptedException {
                invoke2();
                return C35487h2.f133515a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() throws InterruptedException {
                DebugProbesImpl.f136850j.m151640n();
            }
        }, 21, null);
    }

    /* renamed from: P */
    public final void m151685P() throws InterruptedException {
        Thread thread = f136844d;
        if (thread == null) {
            return;
        }
        f136844d = null;
        thread.interrupt();
        thread.join();
    }

    /* renamed from: n */
    public final List<StackTraceElement> m151702n(String str, Thread thread, List<StackTraceElement> list) {
        Object objM170506constructorimpl;
        if (C35645f0.m144267g(str, C36845d.f136873b) && thread != null) {
            try {
                Result.C35324a c35324a = Result.Companion;
                objM170506constructorimpl = Result.m170506constructorimpl(thread.getStackTrace());
            } catch (Throwable th2) {
                Result.C35324a c35324a2 = Result.Companion;
                objM170506constructorimpl = Result.m170506constructorimpl(C35328a1.m140684a(th2));
            }
            if (Result.m170512isFailureimpl(objM170506constructorimpl)) {
                objM170506constructorimpl = null;
            }
            StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) objM170506constructorimpl;
            if (stackTraceElementArr != null) {
                int length = stackTraceElementArr.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        i11 = -1;
                        break;
                    }
                    StackTraceElement stackTraceElement = stackTraceElementArr[i11];
                    if (C35645f0.m144267g(stackTraceElement.getClassName(), C37061o0.f137216a) && C35645f0.m144267g(stackTraceElement.getMethodName(), "resumeWith") && C35645f0.m144267g(stackTraceElement.getFileName(), "ContinuationImpl.kt")) {
                        break;
                    }
                    i11++;
                }
                Pair<Integer, Integer> pairM151703o = m151703o(i11, stackTraceElementArr, list);
                int iIntValue = pairM151703o.component1().intValue();
                int iIntValue2 = pairM151703o.component2().intValue();
                if (iIntValue != -1) {
                    ArrayList arrayList = new ArrayList((((list.size() + i11) - iIntValue) - 1) - iIntValue2);
                    int i12 = i11 - iIntValue2;
                    for (int i13 = 0; i13 < i12; i13++) {
                        arrayList.add(stackTraceElementArr[i13]);
                    }
                    int size = list.size();
                    for (int i14 = iIntValue + 1; i14 < size; i14++) {
                        arrayList.add(list.get(i14));
                    }
                    return arrayList;
                }
            }
        }
        return list;
    }

    /* renamed from: q */
    public final Set<C36837a<?>> m151705q() {
        return f136845e.keySet();
    }

    /* renamed from: r */
    public final String m151706r(InterfaceC36798c2 interfaceC36798c2) {
        return interfaceC36798c2 instanceof JobSupport ? ((JobSupport) interfaceC36798c2).toDebugString() : interfaceC36798c2.toString();
    }

    /* renamed from: u */
    public final boolean m151708u() {
        return f136847g;
    }

    /* renamed from: v */
    public final boolean m151709v() {
        return f136848h;
    }

    /* renamed from: w */
    public final boolean m151710w() {
        return f136846f;
    }

    /* renamed from: z */
    public final boolean m151713z(C36837a<?> c36837a) {
        InterfaceC36798c2 interfaceC36798c2;
        InterfaceC35450i interfaceC35450iM151657c = c36837a.f136854b.m151657c();
        if (interfaceC35450iM151657c == null || (interfaceC36798c2 = (InterfaceC36798c2) interfaceC35450iM151657c.get(InterfaceC36798c2.f136715y0)) == null || !interfaceC36798c2.isCompleted()) {
            return false;
        }
        f136845e.remove(c36837a);
        return true;
    }

    @InterfaceC38925j(name = "isInstalled$kotlinx_coroutines_debug")
    /* renamed from: A */
    public final boolean m151670A() {
        if (C36838b.f136855a.get(f136851k) > 0) {
            return true;
        }
        return false;
    }

    /* renamed from: B */
    public final boolean m151671B(StackTraceElement stackTraceElement) {
        return C36670g0.m149884J2(stackTraceElement.getClassName(), "kotlinx.coroutines", false, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: G */
    public final <T> InterfaceC35446e<T> m151676G(@NotNull InterfaceC35446e<? super T> interfaceC35446e) {
        C36850i c36850iM151686Q;
        if (!m151670A() || ((f136848h && interfaceC35446e.getContext() == EmptyCoroutineContext.INSTANCE) || m151673D(interfaceC35446e) != null)) {
            return interfaceC35446e;
        }
        if (f136847g) {
            c36850iM151686Q = m151686Q(m151680K(new Exception()));
        } else {
            c36850iM151686Q = null;
        }
        return m151693e(interfaceC35446e, c36850iM151686Q);
    }

    /* renamed from: J */
    public final InterfaceC33545c m151679J(InterfaceC33545c interfaceC33545c) {
        do {
            interfaceC33545c = interfaceC33545c.getCallerFrame();
            if (interfaceC33545c == null) {
                return null;
            }
        } while (interfaceC33545c.getStackTraceElement() == null);
        return interfaceC33545c;
    }

    /* renamed from: K */
    public final <T extends Throwable> List<StackTraceElement> m151680K(T t11) {
        StackTraceElement[] stackTrace = t11.getStackTrace();
        int length = stackTrace.length;
        int i11 = -1;
        int length2 = stackTrace.length - 1;
        if (length2 >= 0) {
            while (true) {
                int i12 = length2 - 1;
                if (C35645f0.m144267g(stackTrace[length2].getClassName(), "kotlin.coroutines.jvm.internal.DebugProbesKt")) {
                    i11 = length2;
                    break;
                }
                if (i12 < 0) {
                    break;
                }
                length2 = i12;
            }
        }
        int i13 = i11 + 1;
        if (!f136846f) {
            int i14 = length - i13;
            ArrayList arrayList = new ArrayList(i14);
            for (int i15 = 0; i15 < i14; i15++) {
                arrayList.add(stackTrace[i15 + i13]);
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList((length - i13) + 1);
        while (i13 < length) {
            if (m151671B(stackTrace[i13])) {
                arrayList2.add(stackTrace[i13]);
                int i16 = i13 + 1;
                while (i16 < length && m151671B(stackTrace[i16])) {
                    i16++;
                }
                int i17 = i16 - 1;
                int i18 = i17;
                while (i18 > i13 && stackTrace[i18].getFileName() == null) {
                    i18--;
                }
                if (i18 > i13 && i18 < i17) {
                    arrayList2.add(stackTrace[i18]);
                }
                arrayList2.add(stackTrace[i17]);
                i13 = i16;
            } else {
                arrayList2.add(stackTrace[i13]);
                i13++;
            }
        }
        return arrayList2;
    }

    /* renamed from: Q */
    public final C36850i m151686Q(List<StackTraceElement> list) {
        C36850i c36850i = null;
        if (!list.isEmpty()) {
            ListIterator<StackTraceElement> listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                c36850i = new C36850i(c36850i, listIterator.previous());
            }
        }
        return new C36850i(c36850i, f136842b);
    }

    /* renamed from: R */
    public final String m151687R(Object obj) {
        return C36846e.m151733b(obj.toString());
    }

    /* renamed from: S */
    public final void m151688S() throws InterruptedException {
        InterfaceC39210l<Boolean, C35487h2> interfaceC39210l;
        if (m151670A()) {
            if (C36838b.f136855a.decrementAndGet(f136851k) == 0) {
                m151685P();
                f136845e.clear();
                f136850j.clear();
                if (!C36842a.f136857a.m151717a() && (interfaceC39210l = f136849i) != null) {
                    interfaceC39210l.invoke(Boolean.FALSE);
                    return;
                }
                return;
            }
            return;
        }
        throw new IllegalStateException("Agent was not installed");
    }

    /* renamed from: T */
    public final void m151689T(InterfaceC33545c interfaceC33545c, String str) {
        InterfaceC33545c interfaceC33545cM151679J;
        boolean z11;
        if (m151670A()) {
            ConcurrentWeakMap<InterfaceC33545c, DebugCoroutineInfoImpl> concurrentWeakMap = f136850j;
            DebugCoroutineInfoImpl debugCoroutineInfoImplRemove = concurrentWeakMap.remove(interfaceC33545c);
            if (debugCoroutineInfoImplRemove != null) {
                z11 = false;
            } else {
                C36837a<?> c36837aM151672C = m151672C(interfaceC33545c);
                if (c36837aM151672C != null && (debugCoroutineInfoImplRemove = c36837aM151672C.f136854b) != null) {
                    InterfaceC33545c interfaceC33545cM151660f = debugCoroutineInfoImplRemove.m151660f();
                    if (interfaceC33545cM151660f != null) {
                        interfaceC33545cM151679J = m151679J(interfaceC33545cM151660f);
                    } else {
                        interfaceC33545cM151679J = null;
                    }
                    if (interfaceC33545cM151679J != null) {
                        concurrentWeakMap.remove(interfaceC33545cM151679J);
                    }
                    z11 = true;
                } else {
                    return;
                }
            }
            C35645f0.m144274n(interfaceC33545c, "null cannot be cast to non-null type kotlin.coroutines.Continuation<*>");
            debugCoroutineInfoImplRemove.m151664j(str, (InterfaceC35446e) interfaceC33545c, z11);
            InterfaceC33545c interfaceC33545cM151679J2 = m151679J(interfaceC33545c);
            if (interfaceC33545cM151679J2 != null) {
                concurrentWeakMap.put(interfaceC33545cM151679J2, debugCoroutineInfoImplRemove);
            }
        }
    }

    /* renamed from: U */
    public final void m151690U(InterfaceC35446e<?> interfaceC35446e, String str) {
        InterfaceC33545c interfaceC33545c;
        if (m151670A()) {
            if (!f136848h || interfaceC35446e.getContext() != EmptyCoroutineContext.INSTANCE) {
                if (C35645f0.m144267g(str, C36845d.f136873b)) {
                    if (interfaceC35446e instanceof InterfaceC33545c) {
                        interfaceC33545c = (InterfaceC33545c) interfaceC35446e;
                    } else {
                        interfaceC33545c = null;
                    }
                    if (interfaceC33545c != null) {
                        m151689T(interfaceC33545c, str);
                        return;
                    }
                    return;
                }
                C36837a<?> c36837aM151673D = m151673D(interfaceC35446e);
                if (c36837aM151673D == null) {
                    return;
                }
                m151691V(c36837aM151673D, interfaceC35446e, str);
            }
        }
    }

    /* renamed from: V */
    public final void m151691V(C36837a<?> c36837a, InterfaceC35446e<?> interfaceC35446e, String str) {
        if (!m151670A()) {
            return;
        }
        c36837a.f136854b.m151664j(str, interfaceC35446e, true);
    }

    /* renamed from: d */
    public final void m151692d(InterfaceC36798c2 interfaceC36798c2, Map<InterfaceC36798c2, DebugCoroutineInfoImpl> map, StringBuilder sb2, String str) {
        DebugCoroutineInfoImpl debugCoroutineInfoImpl = map.get(interfaceC36798c2);
        if (debugCoroutineInfoImpl == null) {
            if (!(interfaceC36798c2 instanceof C37055l0)) {
                sb2.append(str + m151706r(interfaceC36798c2) + '\n');
                StringBuilder sb3 = new StringBuilder();
                sb3.append(str);
                sb3.append('\t');
                str = sb3.toString();
            }
        } else {
            StackTraceElement stackTraceElement = (StackTraceElement) C35411r0.m143210L2(debugCoroutineInfoImpl.m151662h());
            sb2.append(str + m151706r(interfaceC36798c2) + ", continuation is " + debugCoroutineInfoImpl.m151661g() + " at line " + stackTraceElement + '\n');
            StringBuilder sb4 = new StringBuilder();
            sb4.append(str);
            sb4.append('\t');
            str = sb4.toString();
        }
        Iterator<InterfaceC36798c2> it = interfaceC36798c2.getChildren().iterator();
        while (it.hasNext()) {
            m151692d(it.next(), map, sb2, str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public final <T> InterfaceC35446e<T> m151693e(InterfaceC35446e<? super T> interfaceC35446e, C36850i c36850i) {
        if (!m151670A()) {
            return interfaceC35446e;
        }
        C36837a<?> c36837a = new C36837a<>(interfaceC35446e, new DebugCoroutineInfoImpl(interfaceC35446e.getContext(), c36850i, C36839c.f136856a.incrementAndGet(f136852l)));
        ConcurrentWeakMap<C36837a<?>, Boolean> concurrentWeakMap = f136845e;
        concurrentWeakMap.put(c36837a, Boolean.TRUE);
        if (!m151670A()) {
            concurrentWeakMap.clear();
        }
        return c36837a;
    }

    @NotNull
    /* renamed from: g */
    public final List<C36844c> m151695g() {
        if (m151670A()) {
            return SequencesKt___SequencesKt.m149335I3(SequencesKt___SequencesKt.m149373S1(SequencesKt___SequencesKt.m149470q3(C35411r0.m143174E1(m151705q()), new C36840d()), new InterfaceC39210l<C36837a<?>, C36844c>() { // from class: kotlinx.coroutines.debug.internal.DebugProbesImpl$dumpCoroutinesInfo$$inlined$dumpCoroutinesInfoImpl$1
                @Override // q50.InterfaceC39210l
                @Nullable
                public final C36844c invoke(@NotNull DebugProbesImpl.C36837a<?> c36837a) {
                    InterfaceC35450i interfaceC35450iM151657c;
                    if (DebugProbesImpl.f136841a.m151713z(c36837a) || (interfaceC35450iM151657c = c36837a.f136854b.m151657c()) == null) {
                        return null;
                    }
                    return new C36844c(c36837a.f136854b, interfaceC35450iM151657c);
                }
            }));
        }
        throw new IllegalStateException("Debug probes are not installed");
    }

    @NotNull
    /* renamed from: h */
    public final Object[] m151696h() {
        String strM151687R;
        String strM151687R2;
        String name;
        List<C36844c> listM151695g = m151695g();
        int size = listM151695g.size();
        ArrayList arrayList = new ArrayList(size);
        ArrayList arrayList2 = new ArrayList(size);
        ArrayList arrayList3 = new ArrayList(size);
        for (C36844c c36844c : listM151695g) {
            InterfaceC35450i interfaceC35450iM151724a = c36844c.m151724a();
            C37105n0 c37105n0 = (C37105n0) interfaceC35450iM151724a.get(C37105n0.f137295b);
            Long lValueOf = null;
            if (c37105n0 != null && (name = c37105n0.getName()) != null) {
                strM151687R = m151687R(name);
            } else {
                strM151687R = null;
            }
            CoroutineDispatcher coroutineDispatcher = (CoroutineDispatcher) interfaceC35450iM151724a.get(CoroutineDispatcher.Key);
            if (coroutineDispatcher != null) {
                strM151687R2 = m151687R(coroutineDispatcher);
            } else {
                strM151687R2 = null;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("\n                {\n                    \"name\": ");
            sb2.append(strM151687R);
            sb2.append(",\n                    \"id\": ");
            C37100m0 c37100m0 = (C37100m0) interfaceC35450iM151724a.get(C37100m0.f137292b);
            if (c37100m0 != null) {
                lValueOf = Long.valueOf(c37100m0.m152686o0());
            }
            sb2.append(lValueOf);
            sb2.append(",\n                    \"dispatcher\": ");
            sb2.append(strM151687R2);
            sb2.append(",\n                    \"sequenceNumber\": ");
            sb2.append(c36844c.m151729f());
            sb2.append(",\n                    \"state\": \"");
            sb2.append(c36844c.m151730g());
            sb2.append("\"\n                } \n                ");
            arrayList3.add(C36707z.m150560v(sb2.toString()));
            arrayList2.add(c36844c.m151727d());
            arrayList.add(c36844c.m151728e());
        }
        return new Object[]{'[' + C35411r0.m143370r3(arrayList3, null, null, null, 0, null, null, 63, null) + ']', arrayList.toArray(new Thread[0]), arrayList2.toArray(new InterfaceC33545c[0]), listM151695g.toArray(new C36844c[0])};
    }

    /* renamed from: i */
    public final <R> List<R> m151697i(final InterfaceC39214p<? super C36837a<?>, ? super InterfaceC35450i, ? extends R> interfaceC39214p) {
        if (m151670A()) {
            return SequencesKt___SequencesKt.m149335I3(SequencesKt___SequencesKt.m149373S1(SequencesKt___SequencesKt.m149470q3(C35411r0.m143174E1(m151705q()), new C36840d()), new InterfaceC39210l<C36837a<?>, R>() { // from class: kotlinx.coroutines.debug.internal.DebugProbesImpl$dumpCoroutinesInfoImpl$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // q50.InterfaceC39210l
                @Nullable
                public final R invoke(@NotNull DebugProbesImpl.C36837a<?> c36837a) {
                    InterfaceC35450i interfaceC35450iM151657c;
                    if (DebugProbesImpl.f136841a.m151713z(c36837a) || (interfaceC35450iM151657c = c36837a.f136854b.m151657c()) == null) {
                        return null;
                    }
                    return interfaceC39214p.invoke(c36837a, interfaceC35450iM151657c);
                }
            }));
        }
        throw new IllegalStateException("Debug probes are not installed");
    }

    /* renamed from: j */
    public final void m151698j(PrintStream printStream) {
        String strM151661g;
        if (m151670A()) {
            printStream.print("Coroutines dump " + f136843c.format(Long.valueOf(System.currentTimeMillis())));
            for (C36837a c36837a : SequencesKt___SequencesKt.m149470q3(SequencesKt___SequencesKt.m149360P0(C35411r0.m143174E1(m151705q()), new InterfaceC39210l<C36837a<?>, Boolean>() { // from class: kotlinx.coroutines.debug.internal.DebugProbesImpl$dumpCoroutinesSynchronized$2
                @Override // q50.InterfaceC39210l
                @NotNull
                public final Boolean invoke(@NotNull DebugProbesImpl.C36837a<?> c36837a2) {
                    return Boolean.valueOf(!DebugProbesImpl.f136841a.m151713z(c36837a2));
                }
            }), new C36841e())) {
                DebugCoroutineInfoImpl debugCoroutineInfoImpl = c36837a.f136854b;
                List<StackTraceElement> listM151662h = debugCoroutineInfoImpl.m151662h();
                DebugProbesImpl debugProbesImpl = f136841a;
                List<StackTraceElement> listM151702n = debugProbesImpl.m151702n(debugCoroutineInfoImpl.m151661g(), debugCoroutineInfoImpl.lastObservedThread, listM151662h);
                if (C35645f0.m144267g(debugCoroutineInfoImpl.m151661g(), C36845d.f136873b) && listM151702n == listM151662h) {
                    strM151661g = debugCoroutineInfoImpl.m151661g() + " (Last suspension stacktrace, not an actual stacktrace)";
                } else {
                    strM151661g = debugCoroutineInfoImpl.m151661g();
                }
                printStream.print("\n\nCoroutine " + c36837a.f136853a + ", state: " + strM151661g);
                if (listM151662h.isEmpty()) {
                    printStream.print("\n\tat " + f136842b);
                    debugProbesImpl.m151674E(printStream, debugCoroutineInfoImpl.m151659e());
                } else {
                    debugProbesImpl.m151674E(printStream, listM151702n);
                }
            }
            return;
        }
        throw new IllegalStateException("Debug probes are not installed");
    }

    @NotNull
    /* renamed from: k */
    public final List<DebuggerInfo> m151699k() {
        if (m151670A()) {
            return SequencesKt___SequencesKt.m149335I3(SequencesKt___SequencesKt.m149373S1(SequencesKt___SequencesKt.m149470q3(C35411r0.m143174E1(m151705q()), new C36840d()), new InterfaceC39210l<C36837a<?>, DebuggerInfo>() { // from class: kotlinx.coroutines.debug.internal.DebugProbesImpl$dumpDebuggerInfo$$inlined$dumpCoroutinesInfoImpl$1
                @Override // q50.InterfaceC39210l
                @Nullable
                public final DebuggerInfo invoke(@NotNull DebugProbesImpl.C36837a<?> c36837a) {
                    InterfaceC35450i interfaceC35450iM151657c;
                    if (DebugProbesImpl.f136841a.m151713z(c36837a) || (interfaceC35450iM151657c = c36837a.f136854b.m151657c()) == null) {
                        return null;
                    }
                    return new DebuggerInfo(c36837a.f136854b, interfaceC35450iM151657c);
                }
            }));
        }
        throw new IllegalStateException("Debug probes are not installed");
    }

    @NotNull
    /* renamed from: l */
    public final List<StackTraceElement> m151700l(@NotNull C36844c c36844c, @NotNull List<StackTraceElement> list) {
        return m151702n(c36844c.m151730g(), c36844c.m151728e(), list);
    }

    @NotNull
    /* renamed from: m */
    public final String m151701m(@NotNull C36844c c36844c) {
        String strM151687R;
        List<StackTraceElement> listM151700l = m151700l(c36844c, c36844c.m151731h());
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : listM151700l) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("\n                {\n                    \"declaringClass\": \"");
            sb2.append(stackTraceElement.getClassName());
            sb2.append("\",\n                    \"methodName\": \"");
            sb2.append(stackTraceElement.getMethodName());
            sb2.append("\",\n                    \"fileName\": ");
            String fileName = stackTraceElement.getFileName();
            if (fileName != null) {
                strM151687R = m151687R(fileName);
            } else {
                strM151687R = null;
            }
            sb2.append(strM151687R);
            sb2.append(",\n                    \"lineNumber\": ");
            sb2.append(stackTraceElement.getLineNumber());
            sb2.append("\n                }\n                ");
            arrayList.add(C36707z.m150560v(sb2.toString()));
        }
        return '[' + C35411r0.m143370r3(arrayList, null, null, null, 0, null, null, 63, null) + ']';
    }

    /* renamed from: p */
    public final int m151704p(int i11, StackTraceElement[] stackTraceElementArr, List<StackTraceElement> list) {
        StackTraceElement stackTraceElement = (StackTraceElement) C35340a0.m141526Ye(stackTraceElementArr, i11);
        if (stackTraceElement == null) {
            return -1;
        }
        int i12 = 0;
        for (StackTraceElement stackTraceElement2 : list) {
            if (C35645f0.m144267g(stackTraceElement2.getFileName(), stackTraceElement.getFileName()) && C35645f0.m144267g(stackTraceElement2.getClassName(), stackTraceElement.getClassName()) && C35645f0.m144267g(stackTraceElement2.getMethodName(), stackTraceElement.getMethodName())) {
                return i12;
            }
            i12++;
        }
        return -1;
    }

    @NotNull
    /* renamed from: x */
    public final String m151711x(@NotNull InterfaceC36798c2 interfaceC36798c2) {
        if (m151670A()) {
            Set<C36837a<?>> setM151705q = m151705q();
            ArrayList<C36837a> arrayList = new ArrayList();
            for (Object obj : setM151705q) {
                if (((C36837a) obj).f136853a.getContext().get(InterfaceC36798c2.f136715y0) != null) {
                    arrayList.add(obj);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(C35384i0.m142570d0(arrayList, 10)), 16));
            for (C36837a c36837a : arrayList) {
                linkedHashMap.put(C36859f2.m151758B(c36837a.f136853a.getContext()), c36837a.f136854b);
            }
            StringBuilder sb2 = new StringBuilder();
            f136841a.m151692d(interfaceC36798c2, linkedHashMap, sb2, "");
            String string = sb2.toString();
            C35645f0.m144275o(string, "StringBuilder().apply(builderAction).toString()");
            return string;
        }
        throw new IllegalStateException("Debug probes are not installed");
    }

    /* renamed from: y */
    public final void m151712y() {
        InterfaceC39210l<Boolean, C35487h2> interfaceC39210l;
        if (C36838b.f136855a.incrementAndGet(f136851k) <= 1) {
            m151684O();
            if (!C36842a.f136857a.m151717a() && (interfaceC39210l = f136849i) != null) {
                interfaceC39210l.invoke(Boolean.TRUE);
            }
        }
    }

    /* renamed from: s */
    public static /* synthetic */ void m151669s(InterfaceC36798c2 interfaceC36798c2) {
    }
}
