package kotlinx.coroutines;

import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.C35487h2;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.sequences.InterfaceC36625m;
import kotlinx.coroutines.InterfaceC36798c2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nJob.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Job.kt\nkotlinx/coroutines/JobKt__JobKt\n+ 2 CompletionHandler.kt\nkotlinx/coroutines/CompletionHandlerKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,685:1\n13#2:686\n1295#3,2:687\n1295#3,2:689\n1295#3,2:691\n1295#3,2:693\n*S KotlinDebug\n*F\n+ 1 Job.kt\nkotlinx/coroutines/JobKt__JobKt\n*L\n494#1:686\n521#1:687,2\n535#1:689,2\n629#1:691,2\n653#1:693,2\n*E\n"})
/* renamed from: kotlinx.coroutines.h2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final /* synthetic */ class C37020h2 {
    @Nullable
    /* renamed from: l */
    public static final Object m152368l(@NotNull InterfaceC36798c2 interfaceC36798c2, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        InterfaceC36798c2.a.m151162b(interfaceC36798c2, null, 1, null);
        Object objJoin = interfaceC36798c2.join(interfaceC35446e);
        return objJoin == C35460b.m143544l() ? objJoin : C35487h2.f133515a;
    }

    /* renamed from: A */
    public static final boolean m152355A(@NotNull InterfaceC35450i interfaceC35450i) {
        InterfaceC36798c2 interfaceC36798c2 = (InterfaceC36798c2) interfaceC35450i.get(InterfaceC36798c2.f136715y0);
        if (interfaceC36798c2 != null) {
            return interfaceC36798c2.isActive();
        }
        return true;
    }

    /* renamed from: B */
    public static final Throwable m152356B(Throwable th2, InterfaceC36798c2 interfaceC36798c2) {
        return th2 == null ? new JobCancellationException("Job was cancelled", null, interfaceC36798c2) : th2;
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC36778a0 m152357a(@Nullable InterfaceC36798c2 interfaceC36798c2) {
        return new C36854e2(interfaceC36798c2);
    }

    /* renamed from: c */
    public static /* synthetic */ InterfaceC36778a0 m152359c(InterfaceC36798c2 interfaceC36798c2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC36798c2 = null;
        }
        return C36859f2.m151760a(interfaceC36798c2);
    }

    /* renamed from: d */
    public static /* synthetic */ InterfaceC36798c2 m152360d(InterfaceC36798c2 interfaceC36798c2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC36798c2 = null;
        }
        return m152358b(interfaceC36798c2);
    }

    /* renamed from: f */
    public static final void m152362f(@NotNull InterfaceC35450i interfaceC35450i, @Nullable CancellationException cancellationException) {
        InterfaceC36798c2 interfaceC36798c2 = (InterfaceC36798c2) interfaceC35450i.get(InterfaceC36798c2.f136715y0);
        if (interfaceC36798c2 != null) {
            interfaceC36798c2.cancel(cancellationException);
        }
    }

    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    /* renamed from: h */
    public static final /* synthetic */ boolean m152364h(InterfaceC35450i interfaceC35450i, Throwable th2) throws Throwable {
        InterfaceC35450i.b bVar = interfaceC35450i.get(InterfaceC36798c2.f136715y0);
        JobSupport jobSupport = bVar instanceof JobSupport ? (JobSupport) bVar : null;
        if (jobSupport == null) {
            return false;
        }
        jobSupport.cancelInternal(m152356B(th2, jobSupport));
        return true;
    }

    /* renamed from: i */
    public static /* synthetic */ void m152365i(InterfaceC35450i interfaceC35450i, CancellationException cancellationException, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            cancellationException = null;
        }
        C36859f2.m151765f(interfaceC35450i, cancellationException);
    }

    /* renamed from: j */
    public static /* synthetic */ void m152366j(InterfaceC36798c2 interfaceC36798c2, String str, Throwable th2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            th2 = null;
        }
        C36859f2.m151766g(interfaceC36798c2, str, th2);
    }

    /* renamed from: k */
    public static /* synthetic */ boolean m152367k(InterfaceC35450i interfaceC35450i, Throwable th2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            th2 = null;
        }
        return m152364h(interfaceC35450i, th2);
    }

    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    /* renamed from: n */
    public static final /* synthetic */ void m152370n(InterfaceC35450i interfaceC35450i, Throwable th2) throws Throwable {
        InterfaceC36798c2 interfaceC36798c2 = (InterfaceC36798c2) interfaceC35450i.get(InterfaceC36798c2.f136715y0);
        if (interfaceC36798c2 == null) {
            return;
        }
        for (InterfaceC36798c2 interfaceC36798c22 : interfaceC36798c2.getChildren()) {
            JobSupport jobSupport = interfaceC36798c22 instanceof JobSupport ? (JobSupport) interfaceC36798c22 : null;
            if (jobSupport != null) {
                jobSupport.cancelInternal(m152356B(th2, interfaceC36798c2));
            }
        }
    }

    /* renamed from: o */
    public static final void m152371o(@NotNull InterfaceC35450i interfaceC35450i, @Nullable CancellationException cancellationException) {
        InterfaceC36625m<InterfaceC36798c2> children;
        InterfaceC36798c2 interfaceC36798c2 = (InterfaceC36798c2) interfaceC35450i.get(InterfaceC36798c2.f136715y0);
        if (interfaceC36798c2 == null || (children = interfaceC36798c2.getChildren()) == null) {
            return;
        }
        Iterator<InterfaceC36798c2> it = children.iterator();
        while (it.hasNext()) {
            it.next().cancel(cancellationException);
        }
    }

    /* renamed from: s */
    public static /* synthetic */ void m152375s(InterfaceC35450i interfaceC35450i, Throwable th2, int i11, Object obj) throws Throwable {
        if ((i11 & 1) != 0) {
            th2 = null;
        }
        m152370n(interfaceC35450i, th2);
    }

    /* renamed from: t */
    public static /* synthetic */ void m152376t(InterfaceC35450i interfaceC35450i, CancellationException cancellationException, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            cancellationException = null;
        }
        C36859f2.m151774o(interfaceC35450i, cancellationException);
    }

    /* renamed from: u */
    public static /* synthetic */ void m152377u(InterfaceC36798c2 interfaceC36798c2, Throwable th2, int i11, Object obj) throws Throwable {
        if ((i11 & 1) != 0) {
            th2 = null;
        }
        m152373q(interfaceC36798c2, th2);
    }

    /* renamed from: v */
    public static /* synthetic */ void m152378v(InterfaceC36798c2 interfaceC36798c2, CancellationException cancellationException, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            cancellationException = null;
        }
        C36859f2.m151777r(interfaceC36798c2, cancellationException);
    }

    @NotNull
    /* renamed from: w */
    public static final InterfaceC37014g1 m152379w(@NotNull InterfaceC36798c2 interfaceC36798c2, @NotNull InterfaceC37014g1 interfaceC37014g1) {
        return interfaceC36798c2.invokeOnCompletion(new C37024i1(interfaceC37014g1));
    }

    /* renamed from: x */
    public static final void m152380x(@NotNull InterfaceC35450i interfaceC35450i) {
        InterfaceC36798c2 interfaceC36798c2 = (InterfaceC36798c2) interfaceC35450i.get(InterfaceC36798c2.f136715y0);
        if (interfaceC36798c2 != null) {
            C36859f2.m151757A(interfaceC36798c2);
        }
    }

    @NotNull
    /* renamed from: z */
    public static final InterfaceC36798c2 m152382z(@NotNull InterfaceC35450i interfaceC35450i) {
        InterfaceC36798c2 interfaceC36798c2 = (InterfaceC36798c2) interfaceC35450i.get(InterfaceC36798c2.f136715y0);
        if (interfaceC36798c2 != null) {
            return interfaceC36798c2;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + interfaceC35450i).toString());
    }

    @InterfaceC38925j(name = "Job")
    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    /* renamed from: b */
    public static final /* synthetic */ InterfaceC36798c2 m152358b(InterfaceC36798c2 interfaceC36798c2) {
        return C36859f2.m151760a(interfaceC36798c2);
    }

    /* renamed from: g */
    public static final void m152363g(@NotNull InterfaceC36798c2 interfaceC36798c2, @NotNull String str, @Nullable Throwable th2) {
        interfaceC36798c2.cancel(C37116p1.m152726a(str, th2));
    }

    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    /* renamed from: q */
    public static final /* synthetic */ void m152373q(InterfaceC36798c2 interfaceC36798c2, Throwable th2) throws Throwable {
        JobSupport jobSupport;
        for (InterfaceC36798c2 interfaceC36798c22 : interfaceC36798c2.getChildren()) {
            if (interfaceC36798c22 instanceof JobSupport) {
                jobSupport = (JobSupport) interfaceC36798c22;
            } else {
                jobSupport = null;
            }
            if (jobSupport != null) {
                jobSupport.cancelInternal(m152356B(th2, interfaceC36798c2));
            }
        }
    }

    /* renamed from: r */
    public static final void m152374r(@NotNull InterfaceC36798c2 interfaceC36798c2, @Nullable CancellationException cancellationException) {
        Iterator<InterfaceC36798c2> it = interfaceC36798c2.getChildren().iterator();
        while (it.hasNext()) {
            it.next().cancel(cancellationException);
        }
    }

    /* renamed from: y */
    public static final void m152381y(@NotNull InterfaceC36798c2 interfaceC36798c2) {
        if (interfaceC36798c2.isActive()) {
        } else {
            throw interfaceC36798c2.getCancellationException();
        }
    }
}
