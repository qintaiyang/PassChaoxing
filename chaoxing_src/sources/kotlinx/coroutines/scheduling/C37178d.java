package kotlinx.coroutines.scheduling;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36762y0;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.RunnableC37169s0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nDeprecated.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Deprecated.kt\nkotlinx/coroutines/scheduling/ExperimentalCoroutineDispatcher\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,213:1\n1#2:214\n*E\n"})
@InterfaceC36762y0
/* renamed from: kotlinx.coroutines.scheduling.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C37178d extends ExecutorCoroutineDispatcher {

    /* renamed from: b */
    public final int f137450b;

    /* renamed from: c */
    public final int f137451c;

    /* renamed from: d */
    public final long f137452d;

    /* renamed from: e */
    @NotNull
    public final String f137453e;

    /* renamed from: f */
    @NotNull
    public CoroutineScheduler f137454f;

    public /* synthetic */ C37178d(int i11, int i12, long j11, String str, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, i12, j11, (i13 & 8) != 0 ? "CoroutineScheduler" : str);
    }

    /* renamed from: n0 */
    public static /* synthetic */ CoroutineDispatcher m152975n0(C37178d c37178d, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: blocking");
        }
        if ((i12 & 1) != 0) {
            i11 = 16;
        }
        return c37178d.m152976m0(i11);
    }

    @Override // kotlinx.coroutines.ExecutorCoroutineDispatcher, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws InterruptedException {
        this.f137454f.close();
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public void dispatch(@NotNull InterfaceC35450i interfaceC35450i, @NotNull Runnable runnable) {
        Runnable runnable2;
        try {
            runnable2 = runnable;
            try {
                CoroutineScheduler.m152943l0(this.f137454f, runnable2, null, false, 6, null);
            } catch (RejectedExecutionException unused) {
                RunnableC37169s0.INSTANCE.dispatch(interfaceC35450i, runnable2);
            }
        } catch (RejectedExecutionException unused2) {
            runnable2 = runnable;
        }
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public void dispatchYield(@NotNull InterfaceC35450i interfaceC35450i, @NotNull Runnable runnable) {
        Runnable runnable2;
        try {
            runnable2 = runnable;
            try {
                CoroutineScheduler.m152943l0(this.f137454f, runnable2, null, true, 2, null);
            } catch (RejectedExecutionException unused) {
                RunnableC37169s0.INSTANCE.dispatchYield(interfaceC35450i, runnable2);
            }
        } catch (RejectedExecutionException unused2) {
            runnable2 = runnable;
        }
    }

    @Override // kotlinx.coroutines.ExecutorCoroutineDispatcher
    @NotNull
    /* renamed from: l0 */
    public Executor mo151022l0() {
        return this.f137454f;
    }

    @NotNull
    /* renamed from: m0 */
    public final CoroutineDispatcher m152976m0(int i11) {
        if (i11 > 0) {
            return new ExecutorC37180f(this, i11, null, 1);
        }
        throw new IllegalArgumentException(("Expected positive parallelism level, but have " + i11).toString());
    }

    /* renamed from: o0 */
    public final CoroutineScheduler m152977o0() {
        return new CoroutineScheduler(this.f137450b, this.f137451c, this.f137452d, this.f137453e);
    }

    /* renamed from: p0 */
    public final void m152978p0(@NotNull Runnable runnable, @NotNull InterfaceC37185k interfaceC37185k, boolean z11) {
        try {
            this.f137454f.m152953i0(runnable, interfaceC37185k, z11);
        } catch (RejectedExecutionException unused) {
            RunnableC37169s0.INSTANCE.enqueue(this.f137454f.m152960q(runnable, interfaceC37185k));
        }
    }

    @NotNull
    /* renamed from: q0 */
    public final CoroutineDispatcher m152979q0(int i11) {
        if (i11 <= 0) {
            throw new IllegalArgumentException(("Expected positive parallelism level, but have " + i11).toString());
        }
        if (i11 <= this.f137450b) {
            return new ExecutorC37180f(this, i11, null, 0);
        }
        throw new IllegalArgumentException(("Expected parallelism level lesser than core pool size (" + this.f137450b + "), but have " + i11).toString());
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    @NotNull
    public String toString() {
        return super.toString() + "[scheduler = " + this.f137454f + ']';
    }

    public C37178d(int i11, int i12, long j11, @NotNull String str) {
        this.f137450b = i11;
        this.f137451c = i12;
        this.f137452d = j11;
        this.f137453e = str;
        this.f137454f = m152977o0();
    }

    public /* synthetic */ C37178d(int i11, int i12, String str, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? C37188n.f137470c : i11, (i13 & 2) != 0 ? C37188n.f137471d : i12, (i13 & 4) != 0 ? C37188n.f137468a : str);
    }

    public C37178d(int i11, int i12, @NotNull String str) {
        this(i11, i12, C37188n.f137472e, str);
    }

    public /* synthetic */ C37178d(int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? C37188n.f137470c : i11, (i13 & 2) != 0 ? C37188n.f137471d : i12);
    }

    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Binary compatibility for Ktor 1.0-beta")
    public /* synthetic */ C37178d(int i11, int i12) {
        this(i11, i12, C37188n.f137472e, null, 8, null);
    }
}
