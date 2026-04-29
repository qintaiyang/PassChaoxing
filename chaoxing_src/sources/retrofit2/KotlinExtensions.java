package retrofit2;

import androidx.exifinterface.media.ExifInterface;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import h50.C33548f;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.KotlinNothingValueException;
import kotlin.KotlinNullPointerException;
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
import p50.InterfaceC38925j;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nKotlinExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KotlinExtensions.kt\nretrofit2/KotlinExtensions\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,126:1\n310#2,11:127\n310#2,11:138\n310#2,11:149\n*S KotlinDebug\n*F\n+ 1 KotlinExtensions.kt\nretrofit2/KotlinExtensions\n*L\n32#1:127,11\n66#1:138,11\n93#1:149,11\n*E\n"})
@InterfaceC38925j(name = "KotlinExtensions")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class KotlinExtensions {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.KotlinExtensions$a */
    public static final class C39512a<T> implements InterfaceC39534f<T> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC37109o<T> f143345a;

        /* JADX WARN: Multi-variable type inference failed */
        public C39512a(InterfaceC37109o<? super T> interfaceC37109o) {
            this.f143345a = interfaceC37109o;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(@NotNull InterfaceC39530d<T> call, @NotNull Throwable t11) {
            C35645f0.m144276p(call, "call");
            C35645f0.m144276p(t11, "t");
            InterfaceC37109o<T> interfaceC37109o = this.f143345a;
            Result.C35324a c35324a = Result.Companion;
            interfaceC37109o.resumeWith(Result.m170506constructorimpl(C35328a1.m140684a(t11)));
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(@NotNull InterfaceC39530d<T> call, @NotNull C39533e0<T> response) {
            C35645f0.m144276p(call, "call");
            C35645f0.m144276p(response, "response");
            if (!response.m160417g()) {
                InterfaceC37109o<T> interfaceC37109o = this.f143345a;
                Result.C35324a c35324a = Result.Companion;
                interfaceC37109o.resumeWith(Result.m170506constructorimpl(C35328a1.m140684a(new HttpException(response))));
                return;
            }
            T tM160413a = response.m160413a();
            if (tM160413a != null) {
                InterfaceC37109o<T> interfaceC37109o2 = this.f143345a;
                Result.C35324a c35324a2 = Result.Companion;
                interfaceC37109o2.resumeWith(Result.m170506constructorimpl(tM160413a));
                return;
            }
            Object objTag = call.request().tag(C39554t.class);
            C35645f0.m144273m(objTag);
            C39554t c39554t = (C39554t) objTag;
            KotlinNullPointerException kotlinNullPointerException = new KotlinNullPointerException("Response from " + c39554t.m160495f().getName() + '.' + c39554t.m160494c().getName() + " was null but response body type was declared as non-null");
            InterfaceC37109o<T> interfaceC37109o3 = this.f143345a;
            Result.C35324a c35324a3 = Result.Companion;
            interfaceC37109o3.resumeWith(Result.m170506constructorimpl(C35328a1.m140684a(kotlinNullPointerException)));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.KotlinExtensions$b */
    public static final class C39513b<T> implements InterfaceC39534f<T> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC37109o<T> f143346a;

        /* JADX WARN: Multi-variable type inference failed */
        public C39513b(InterfaceC37109o<? super T> interfaceC37109o) {
            this.f143346a = interfaceC37109o;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(@NotNull InterfaceC39530d<T> call, @NotNull Throwable t11) {
            C35645f0.m144276p(call, "call");
            C35645f0.m144276p(t11, "t");
            InterfaceC37109o<T> interfaceC37109o = this.f143346a;
            Result.C35324a c35324a = Result.Companion;
            interfaceC37109o.resumeWith(Result.m170506constructorimpl(C35328a1.m140684a(t11)));
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(@NotNull InterfaceC39530d<T> call, @NotNull C39533e0<T> response) {
            C35645f0.m144276p(call, "call");
            C35645f0.m144276p(response, "response");
            if (response.m160417g()) {
                InterfaceC37109o<T> interfaceC37109o = this.f143346a;
                Result.C35324a c35324a = Result.Companion;
                interfaceC37109o.resumeWith(Result.m170506constructorimpl(response.m160413a()));
            } else {
                InterfaceC37109o<T> interfaceC37109o2 = this.f143346a;
                Result.C35324a c35324a2 = Result.Companion;
                interfaceC37109o2.resumeWith(Result.m170506constructorimpl(C35328a1.m140684a(new HttpException(response))));
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.KotlinExtensions$c */
    public static final class C39514c<T> implements InterfaceC39534f<T> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC37109o<C39533e0<T>> f143347a;

        /* JADX WARN: Multi-variable type inference failed */
        public C39514c(InterfaceC37109o<? super C39533e0<T>> interfaceC37109o) {
            this.f143347a = interfaceC37109o;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(@NotNull InterfaceC39530d<T> call, @NotNull Throwable t11) {
            C35645f0.m144276p(call, "call");
            C35645f0.m144276p(t11, "t");
            InterfaceC37109o<C39533e0<T>> interfaceC37109o = this.f143347a;
            Result.C35324a c35324a = Result.Companion;
            interfaceC37109o.resumeWith(Result.m170506constructorimpl(C35328a1.m140684a(t11)));
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(@NotNull InterfaceC39530d<T> call, @NotNull C39533e0<T> response) {
            C35645f0.m144276p(call, "call");
            C35645f0.m144276p(response, "response");
            InterfaceC37109o<C39533e0<T>> interfaceC37109o = this.f143347a;
            Result.C35324a c35324a = Result.Companion;
            interfaceC37109o.resumeWith(Result.m170506constructorimpl(response));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: retrofit2.KotlinExtensions$d */
    public static final class RunnableC39515d implements Runnable {
        final /* synthetic */ InterfaceC35446e<?> $continuation;
        final /* synthetic */ Throwable $this_suspendAndThrow;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC39515d(InterfaceC35446e<?> interfaceC35446e, Throwable th2) {
            this.$continuation = interfaceC35446e;
            this.$this_suspendAndThrow = th2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            InterfaceC35446e interfaceC35446eM143537e = IntrinsicsKt__IntrinsicsJvmKt.m143537e(this.$continuation);
            Result.C35324a c35324a = Result.Companion;
            interfaceC35446eM143537e.resumeWith(Result.m170506constructorimpl(C35328a1.m140684a(this.$this_suspendAndThrow)));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Nullable
    /* renamed from: a */
    public static final <T> Object m160347a(@NotNull final InterfaceC39530d<T> interfaceC39530d, @NotNull InterfaceC35446e<? super T> interfaceC35446e) {
        C37114p c37114p = new C37114p(IntrinsicsKt__IntrinsicsJvmKt.m143537e(interfaceC35446e), 1);
        c37114p.initCancellability();
        c37114p.invokeOnCancellation(new InterfaceC39210l<Throwable, C35487h2>() { // from class: retrofit2.KotlinExtensions$await$2$1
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
                interfaceC39530d.cancel();
            }
        });
        interfaceC39530d.mo160392i(new C39512a(c37114p));
        Object result = c37114p.getResult();
        if (result == C35460b.m143544l()) {
            C33548f.m135800c(interfaceC35446e);
        }
        return result;
    }

    @InterfaceC38925j(name = "awaitNullable")
    @Nullable
    /* renamed from: b */
    public static final <T> Object m160348b(@NotNull final InterfaceC39530d<T> interfaceC39530d, @NotNull InterfaceC35446e<? super T> interfaceC35446e) {
        C37114p c37114p = new C37114p(IntrinsicsKt__IntrinsicsJvmKt.m143537e(interfaceC35446e), 1);
        c37114p.initCancellability();
        c37114p.invokeOnCancellation(new InterfaceC39210l<Throwable, C35487h2>() { // from class: retrofit2.KotlinExtensions$await$4$1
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
                interfaceC39530d.cancel();
            }
        });
        interfaceC39530d.mo160392i(new C39513b(c37114p));
        Object result = c37114p.getResult();
        if (result == C35460b.m143544l()) {
            C33548f.m135800c(interfaceC35446e);
        }
        return result;
    }

    @Nullable
    /* renamed from: c */
    public static final <T> Object m160349c(@NotNull final InterfaceC39530d<T> interfaceC39530d, @NotNull InterfaceC35446e<? super C39533e0<T>> interfaceC35446e) {
        C37114p c37114p = new C37114p(IntrinsicsKt__IntrinsicsJvmKt.m143537e(interfaceC35446e), 1);
        c37114p.initCancellability();
        c37114p.invokeOnCancellation(new InterfaceC39210l<Throwable, C35487h2>() { // from class: retrofit2.KotlinExtensions$awaitResponse$2$1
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
                interfaceC39530d.cancel();
            }
        });
        interfaceC39530d.mo160392i(new C39514c(c37114p));
        Object result = c37114p.getResult();
        if (result == C35460b.m143544l()) {
            C33548f.m135800c(interfaceC35446e);
        }
        return result;
    }

    @InterfaceC38925j(name = "awaitUnit")
    @Nullable
    /* renamed from: d */
    public static final Object m160350d(@NotNull InterfaceC39530d<C35487h2> interfaceC39530d, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        C35645f0.m144274n(interfaceC39530d, "null cannot be cast to non-null type retrofit2.Call<kotlin.Unit?>");
        return m160348b(interfaceC39530d, interfaceC35446e);
    }

    /* renamed from: e */
    public static final /* synthetic */ <T> T m160351e(C39535f0 c39535f0) {
        C35645f0.m144276p(c39535f0, "<this>");
        C35645f0.m144285y(4, ExifInterface.GPS_DIRECTION_TRUE);
        T t11 = (T) c39535f0.m160426g(Object.class);
        C35645f0.m144275o(t11, "create(...)");
        return t11;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m160352f(@NotNull Throwable th2, @NotNull InterfaceC35446e<?> interfaceC35446e) throws Throwable {
        KotlinExtensions$suspendAndThrow$1 kotlinExtensions$suspendAndThrow$1;
        if (interfaceC35446e instanceof KotlinExtensions$suspendAndThrow$1) {
            kotlinExtensions$suspendAndThrow$1 = (KotlinExtensions$suspendAndThrow$1) interfaceC35446e;
            int i11 = kotlinExtensions$suspendAndThrow$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                kotlinExtensions$suspendAndThrow$1.label = i11 - Integer.MIN_VALUE;
            } else {
                kotlinExtensions$suspendAndThrow$1 = new KotlinExtensions$suspendAndThrow$1(interfaceC35446e);
            }
        }
        Object obj = kotlinExtensions$suspendAndThrow$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = kotlinExtensions$suspendAndThrow$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            kotlinExtensions$suspendAndThrow$1.L$0 = th2;
            kotlinExtensions$suspendAndThrow$1.label = 1;
            C36829d1.m151619a().dispatch(kotlinExtensions$suspendAndThrow$1.getContext(), new RunnableC39515d(kotlinExtensions$suspendAndThrow$1, th2));
            Object objM143544l2 = C35460b.m143544l();
            if (objM143544l2 == C35460b.m143544l()) {
                C33548f.m135800c(kotlinExtensions$suspendAndThrow$1);
            }
            if (objM143544l2 == objM143544l) {
                return objM143544l;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C35328a1.m140697n(obj);
        }
        throw new KotlinNothingValueException();
    }
}
