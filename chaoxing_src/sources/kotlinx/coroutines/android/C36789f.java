package kotlinx.coroutines.android;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.annotation.VisibleForTesting;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import h50.C33548f;
import java.lang.reflect.InvocationTargetException;
import kotlin.C35328a1;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.Result;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.C36829d1;
import kotlinx.coroutines.C37114p;
import kotlinx.coroutines.InterfaceC37109o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;
import p50.InterfaceC38925j;
import p50.InterfaceC38926k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nHandlerDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HandlerDispatcher.kt\nkotlinx/coroutines/android/HandlerDispatcherKt\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 Runnable.kt\nkotlinx/coroutines/RunnableKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,217:1\n314#2,11:218\n314#2,9:229\n323#2,2:239\n17#3:238\n1#4:241\n*S KotlinDebug\n*F\n+ 1 HandlerDispatcher.kt\nkotlinx/coroutines/android/HandlerDispatcherKt\n*L\n189#1:218,11\n197#1:229,9\n197#1:239,2\n201#1:238\n*E\n"})
/* renamed from: kotlinx.coroutines.android.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36789f {

    /* renamed from: a */
    public static final long f136698a = 4611686018427387903L;

    /* renamed from: b */
    @InterfaceC38922g
    @Nullable
    public static final AbstractC36787d f136699b;

    @Nullable
    private static volatile Choreographer choreographer;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nRunnable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Runnable.kt\nkotlinx/coroutines/RunnableKt$Runnable$1\n+ 2 HandlerDispatcher.kt\nkotlinx/coroutines/android/HandlerDispatcherKt\n*L\n1#1,18:1\n202#2,2:19\n*E\n"})
    @NBSInstrumented
    /* renamed from: kotlinx.coroutines.android.f$a */
    public static final class a implements Runnable {
        final /* synthetic */ InterfaceC37109o $cont$inlined;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(InterfaceC37109o interfaceC37109o) {
            this.$cont$inlined = interfaceC37109o;
        }

        @Override // java.lang.Runnable
        public final void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C36789f.m151116n(this.$cont$inlined);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    static {
        Object objM170506constructorimpl;
        try {
            Result.C35324a c35324a = Result.Companion;
            objM170506constructorimpl = Result.m170506constructorimpl(new HandlerContext(m151107e(Looper.getMainLooper(), true), null, 2, null));
        } catch (Throwable th2) {
            Result.C35324a c35324a2 = Result.Companion;
            objM170506constructorimpl = Result.m170506constructorimpl(C35328a1.m140684a(th2));
        }
        f136699b = (AbstractC36787d) (Result.m170512isFailureimpl(objM170506constructorimpl) ? null : objM170506constructorimpl);
    }

    @InterfaceC38925j(name = "from")
    @InterfaceC38926k
    @NotNull
    /* renamed from: h */
    public static final AbstractC36787d m151110h(@NotNull Handler handler) {
        return m151112j(handler, null, 1, null);
    }

    @VisibleForTesting
    @NotNull
    /* renamed from: e */
    public static final Handler m151107e(@NotNull Looper looper, boolean z11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (!z11) {
            return new Handler(looper);
        }
        if (Build.VERSION.SDK_INT < 28) {
            try {
                return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
            } catch (NoSuchMethodException unused) {
                return new Handler(looper);
            }
        }
        Object objInvoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
        C35645f0.m144274n(objInvoke, "null cannot be cast to non-null type android.os.Handler");
        return (Handler) objInvoke;
    }

    @Nullable
    /* renamed from: f */
    public static final Object m151108f(@NotNull InterfaceC35446e<? super Long> interfaceC35446e) {
        Choreographer choreographer2 = choreographer;
        if (choreographer2 == null) {
            return m151109g(interfaceC35446e);
        }
        C37114p c37114p = new C37114p(IntrinsicsKt__IntrinsicsJvmKt.m143537e(interfaceC35446e), 1);
        c37114p.initCancellability();
        m151114l(choreographer2, c37114p);
        Object result = c37114p.getResult();
        if (result == C35460b.m143544l()) {
            C33548f.m135800c(interfaceC35446e);
        }
        return result;
    }

    /* renamed from: g */
    public static final Object m151109g(InterfaceC35446e<? super Long> interfaceC35446e) {
        C37114p c37114p = new C37114p(IntrinsicsKt__IntrinsicsJvmKt.m143537e(interfaceC35446e), 1);
        c37114p.initCancellability();
        if (Looper.myLooper() == Looper.getMainLooper()) {
            m151116n(c37114p);
        } else {
            C36829d1.m151623e().dispatch(c37114p.getContext(), new a(c37114p));
        }
        Object result = c37114p.getResult();
        if (result == C35460b.m143544l()) {
            C33548f.m135800c(interfaceC35446e);
        }
        return result;
    }

    @InterfaceC38925j(name = "from")
    @InterfaceC38926k
    @NotNull
    /* renamed from: i */
    public static final AbstractC36787d m151111i(@NotNull Handler handler, @Nullable String str) {
        return new HandlerContext(handler, str);
    }

    /* renamed from: j */
    public static /* synthetic */ AbstractC36787d m151112j(Handler handler, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        return m151111i(handler, str);
    }

    /* renamed from: l */
    public static final void m151114l(Choreographer choreographer2, final InterfaceC37109o<? super Long> interfaceC37109o) {
        choreographer2.postFrameCallback(new Choreographer.FrameCallback() { // from class: kotlinx.coroutines.android.e
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j11) {
                C36789f.m151115m(interfaceC37109o, j11);
            }
        });
    }

    /* renamed from: n */
    public static final void m151116n(InterfaceC37109o<? super Long> interfaceC37109o) {
        Choreographer choreographer2 = choreographer;
        if (choreographer2 == null) {
            choreographer2 = Choreographer.getInstance();
            C35645f0.m144273m(choreographer2);
            choreographer = choreographer2;
        }
        m151114l(choreographer2, interfaceC37109o);
    }

    /* renamed from: m */
    public static final void m151115m(InterfaceC37109o interfaceC37109o, long j11) {
        interfaceC37109o.resumeUndispatched(C36829d1.m151623e(), Long.valueOf(j11));
    }

    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Use Dispatchers.Main instead")
    /* renamed from: k */
    public static /* synthetic */ void m151113k() {
    }
}
