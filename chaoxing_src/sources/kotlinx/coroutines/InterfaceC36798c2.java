package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.C35487h2;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.sequences.InterfaceC36625m;
import kotlinx.coroutines.selects.InterfaceC37197c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.c2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC36798c2 extends InterfaceC35450i.b {

    /* renamed from: y0 */
    @NotNull
    public static final b f136715y0 = b.f136716a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.c2$a */
    public static final class a {
        /* renamed from: b */
        public static /* synthetic */ void m151162b(InterfaceC36798c2 interfaceC36798c2, CancellationException cancellationException, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i11 & 1) != 0) {
                cancellationException = null;
            }
            interfaceC36798c2.cancel(cancellationException);
        }

        /* renamed from: c */
        public static /* synthetic */ boolean m151163c(InterfaceC36798c2 interfaceC36798c2, Throwable th2, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i11 & 1) != 0) {
                th2 = null;
            }
            return interfaceC36798c2.cancel(th2);
        }

        /* renamed from: g */
        public static /* synthetic */ InterfaceC37014g1 m151167g(InterfaceC36798c2 interfaceC36798c2, boolean z11, boolean z12, InterfaceC39210l interfaceC39210l, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invokeOnCompletion");
            }
            if ((i11 & 1) != 0) {
                z11 = false;
            }
            if ((i11 & 2) != 0) {
                z12 = true;
            }
            return interfaceC36798c2.invokeOnCompletion(z11, z12, interfaceC39210l);
        }

        /* renamed from: d */
        public static <R> R m151164d(@NotNull InterfaceC36798c2 interfaceC36798c2, R r11, @NotNull InterfaceC39214p<? super R, ? super InterfaceC35450i.b, ? extends R> interfaceC39214p) {
            return (R) InterfaceC35450i.b.a.m143529a(interfaceC36798c2, r11, interfaceC39214p);
        }

        @Nullable
        /* renamed from: e */
        public static <E extends InterfaceC35450i.b> E m151165e(@NotNull InterfaceC36798c2 interfaceC36798c2, @NotNull InterfaceC35450i.c<E> cVar) {
            return (E) InterfaceC35450i.b.a.m143530b(interfaceC36798c2, cVar);
        }

        @NotNull
        /* renamed from: h */
        public static InterfaceC35450i m151168h(@NotNull InterfaceC36798c2 interfaceC36798c2, @NotNull InterfaceC35450i.c<?> cVar) {
            return InterfaceC35450i.b.a.m143531c(interfaceC36798c2, cVar);
        }

        @NotNull
        /* renamed from: i */
        public static InterfaceC35450i m151169i(@NotNull InterfaceC36798c2 interfaceC36798c2, @NotNull InterfaceC35450i interfaceC35450i) {
            return InterfaceC35450i.b.a.m143532d(interfaceC36798c2, interfaceC35450i);
        }

        @InterfaceC37170s1
        /* renamed from: f */
        public static /* synthetic */ void m151166f() {
        }

        @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
        @NotNull
        /* renamed from: j */
        public static InterfaceC36798c2 m151170j(@NotNull InterfaceC36798c2 interfaceC36798c2, @NotNull InterfaceC36798c2 interfaceC36798c22) {
            return interfaceC36798c22;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.c2$b */
    public static final class b implements InterfaceC35450i.c<InterfaceC36798c2> {

        /* renamed from: a */
        public static final /* synthetic */ b f136716a = new b();
    }

    @InterfaceC37239y1
    @NotNull
    InterfaceC37221u attachChild(@NotNull InterfaceC37229w interfaceC37229w);

    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    /* synthetic */ void cancel();

    void cancel(@Nullable CancellationException cancellationException);

    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    /* synthetic */ boolean cancel(Throwable th2);

    @InterfaceC37239y1
    @NotNull
    CancellationException getCancellationException();

    @NotNull
    InterfaceC36625m<InterfaceC36798c2> getChildren();

    @NotNull
    InterfaceC37197c getOnJoin();

    @Nullable
    InterfaceC36798c2 getParent();

    @NotNull
    InterfaceC37014g1 invokeOnCompletion(@NotNull InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l);

    @InterfaceC37239y1
    @NotNull
    InterfaceC37014g1 invokeOnCompletion(boolean z11, boolean z12, @NotNull InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l);

    boolean isActive();

    boolean isCancelled();

    boolean isCompleted();

    @Nullable
    Object join(@NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e);

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
    @NotNull
    InterfaceC36798c2 plus(@NotNull InterfaceC36798c2 interfaceC36798c2);

    boolean start();
}
