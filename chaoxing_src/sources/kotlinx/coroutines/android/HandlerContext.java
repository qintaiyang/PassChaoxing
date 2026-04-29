package kotlinx.coroutines.android;

import android.os.Handler;
import android.os.Looper;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.CancellationException;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.C36829d1;
import kotlinx.coroutines.C36859f2;
import kotlinx.coroutines.C37117p2;
import kotlinx.coroutines.InterfaceC37014g1;
import kotlinx.coroutines.InterfaceC37109o;
import kotlinx.coroutines.InterfaceC37230w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nHandlerDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HandlerDispatcher.kt\nkotlinx/coroutines/android/HandlerContext\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Runnable.kt\nkotlinx/coroutines/RunnableKt\n*L\n1#1,217:1\n1#2:218\n17#3:219\n*S KotlinDebug\n*F\n+ 1 HandlerDispatcher.kt\nkotlinx/coroutines/android/HandlerContext\n*L\n147#1:219\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class HandlerContext extends AbstractC36787d implements InterfaceC37230w0 {

    @Nullable
    private volatile HandlerContext _immediate;

    /* renamed from: a */
    @NotNull
    public final Handler f136691a;

    /* renamed from: b */
    @Nullable
    public final String f136692b;

    /* renamed from: c */
    public final boolean f136693c;

    /* renamed from: d */
    @NotNull
    public final HandlerContext f136694d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nRunnable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Runnable.kt\nkotlinx/coroutines/RunnableKt$Runnable$1\n+ 2 HandlerDispatcher.kt\nkotlinx/coroutines/android/HandlerContext\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,18:1\n148#2:19\n149#2:21\n1#3:20\n*E\n"})
    @NBSInstrumented
    /* renamed from: kotlinx.coroutines.android.HandlerContext$a */
    public static final class RunnableC36782a implements Runnable {
        final /* synthetic */ InterfaceC37109o $continuation$inlined;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ HandlerContext this$0;

        public RunnableC36782a(InterfaceC37109o interfaceC37109o, HandlerContext handlerContext) {
            this.$continuation$inlined = interfaceC37109o;
            this.this$0 = handlerContext;
        }

        @Override // java.lang.Runnable
        public final void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.$continuation$inlined.resumeUndispatched(this.this$0, C35487h2.f133515a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public HandlerContext(Handler handler, String str, boolean z11) {
        super(null);
        this.f136691a = handler;
        this.f136692b = str;
        this.f136693c = z11;
        this._immediate = z11 ? this : null;
        HandlerContext handlerContext = this._immediate;
        if (handlerContext == null) {
            handlerContext = new HandlerContext(handler, str, true);
            this._immediate = handlerContext;
        }
        this.f136694d = handlerContext;
    }

    /* renamed from: s0 */
    public static final void m151093s0(HandlerContext handlerContext, Runnable runnable) {
        handlerContext.f136691a.removeCallbacks(runnable);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public void dispatch(@NotNull InterfaceC35450i interfaceC35450i, @NotNull Runnable runnable) {
        if (this.f136691a.post(runnable)) {
            return;
        }
        m151096q0(interfaceC35450i, runnable);
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof HandlerContext) && ((HandlerContext) obj).f136691a == this.f136691a;
    }

    public int hashCode() {
        return System.identityHashCode(this.f136691a);
    }

    @Override // kotlinx.coroutines.android.AbstractC36787d, kotlinx.coroutines.InterfaceC37230w0
    @NotNull
    public InterfaceC37014g1 invokeOnTimeout(long j11, @NotNull final Runnable runnable, @NotNull InterfaceC35450i interfaceC35450i) {
        if (this.f136691a.postDelayed(runnable, C41577u.m168254C(j11, 4611686018427387903L))) {
            return new InterfaceC37014g1() { // from class: kotlinx.coroutines.android.c
                @Override // kotlinx.coroutines.InterfaceC37014g1
                public final void dispose() {
                    HandlerContext.m151093s0(this.f136695a, runnable);
                }
            };
        }
        m151096q0(interfaceC35450i, runnable);
        return C37117p2.f137308a;
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public boolean isDispatchNeeded(@NotNull InterfaceC35450i interfaceC35450i) {
        return (this.f136693c && C35645f0.m144267g(Looper.myLooper(), this.f136691a.getLooper())) ? false : true;
    }

    /* renamed from: q0 */
    public final void m151096q0(InterfaceC35450i interfaceC35450i, Runnable runnable) {
        C36859f2.m151765f(interfaceC35450i, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        C36829d1.m151621c().dispatch(interfaceC35450i, runnable);
    }

    @Override // kotlinx.coroutines.android.AbstractC36787d
    @NotNull
    /* renamed from: r0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public HandlerContext mo151095n0() {
        return this.f136694d;
    }

    @Override // kotlinx.coroutines.InterfaceC37230w0
    public void scheduleResumeAfterDelay(long j11, @NotNull InterfaceC37109o<? super C35487h2> interfaceC37109o) {
        final RunnableC36782a runnableC36782a = new RunnableC36782a(interfaceC37109o, this);
        if (this.f136691a.postDelayed(runnableC36782a, C41577u.m168254C(j11, 4611686018427387903L))) {
            interfaceC37109o.invokeOnCancellation(new InterfaceC39210l<Throwable, C35487h2>() { // from class: kotlinx.coroutines.android.HandlerContext.scheduleResumeAfterDelay.1
                @Override // q50.InterfaceC39210l
                public /* bridge */ /* synthetic */ C35487h2 invoke(Throwable th2) {
                    invoke2(th2);
                    return C35487h2.f133515a;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@Nullable Throwable th2) {
                    HandlerContext.this.f136691a.removeCallbacks(runnableC36782a);
                }
            });
        } else {
            m151096q0(interfaceC37109o.getContext(), runnableC36782a);
        }
    }

    @Override // kotlinx.coroutines.AbstractC37102m2, kotlinx.coroutines.CoroutineDispatcher
    @NotNull
    public String toString() {
        String strM152689m0 = m152689m0();
        if (strM152689m0 == null) {
            String string = this.f136692b;
            if (string == null) {
                string = this.f136691a.toString();
            }
            if (this.f136693c) {
                return string + ".immediate";
            }
            return string;
        }
        return strM152689m0;
    }

    public /* synthetic */ HandlerContext(Handler handler, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(handler, (i11 & 2) != 0 ? null : str);
    }

    public HandlerContext(@NotNull Handler handler, @Nullable String str) {
        this(handler, str, false);
    }
}
