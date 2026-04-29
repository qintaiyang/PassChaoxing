package kotlinx.coroutines.rx2;

import h50.C33548f;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34351g;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34832o0;
import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.disposables.InterfaceC34340b;
import java.util.NoSuchElementException;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.Result;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.C37114p;
import kotlinx.coroutines.InterfaceC37109o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nRxAwait.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RxAwait.kt\nkotlinx/coroutines/rx2/RxAwaitKt\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,298:1\n314#2,11:299\n314#2,11:310\n314#2,11:321\n314#2,11:332\n*S KotlinDebug\n*F\n+ 1 RxAwait.kt\nkotlinx/coroutines/rx2/RxAwaitKt\n*L\n25#1:299,11\n52#1:310,11\n138#1:321,11\n243#1:332,11\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class RxAwaitKt {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.rx2.RxAwaitKt$a */
    public static final class C37142a implements InterfaceC34337d {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC37109o<C35487h2> f137375a;

        /* JADX WARN: Multi-variable type inference failed */
        public C37142a(InterfaceC37109o<? super C35487h2> interfaceC37109o) {
            this.f137375a = interfaceC37109o;
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onComplete() {
            InterfaceC37109o<C35487h2> interfaceC37109o = this.f137375a;
            Result.C35324a c35324a = Result.Companion;
            interfaceC37109o.resumeWith(Result.m170506constructorimpl(C35487h2.f133515a));
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onError(@NotNull Throwable th2) {
            InterfaceC37109o<C35487h2> interfaceC37109o = this.f137375a;
            Result.C35324a c35324a = Result.Companion;
            interfaceC37109o.resumeWith(Result.m170506constructorimpl(C35328a1.m140684a(th2)));
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onSubscribe(@NotNull InterfaceC34340b interfaceC34340b) {
            RxAwaitKt.m152848p(this.f137375a, interfaceC34340b);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.rx2.RxAwaitKt$b */
    public static final class C37144b<T> implements InterfaceC34826l0<T> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC37109o<T> f137383a;

        /* JADX WARN: Multi-variable type inference failed */
        public C37144b(InterfaceC37109o<? super T> interfaceC37109o) {
            this.f137383a = interfaceC37109o;
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onError(@NotNull Throwable th2) {
            InterfaceC37109o<T> interfaceC37109o = this.f137383a;
            Result.C35324a c35324a = Result.Companion;
            interfaceC37109o.resumeWith(Result.m170506constructorimpl(C35328a1.m140684a(th2)));
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSubscribe(@NotNull InterfaceC34340b interfaceC34340b) {
            RxAwaitKt.m152848p(this.f137383a, interfaceC34340b);
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSuccess(@NotNull T t11) {
            InterfaceC37109o<T> interfaceC37109o = this.f137383a;
            Result.C35324a c35324a = Result.Companion;
            interfaceC37109o.resumeWith(Result.m170506constructorimpl(t11));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.rx2.RxAwaitKt$c */
    public static final class C37145c<T> implements InterfaceC34876t<T> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC37109o<T> f137384a;

        /* JADX WARN: Multi-variable type inference failed */
        public C37145c(InterfaceC37109o<? super T> interfaceC37109o) {
            this.f137384a = interfaceC37109o;
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onComplete() {
            InterfaceC37109o<T> interfaceC37109o = this.f137384a;
            Result.C35324a c35324a = Result.Companion;
            interfaceC37109o.resumeWith(Result.m170506constructorimpl(null));
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onError(@NotNull Throwable th2) {
            InterfaceC37109o<T> interfaceC37109o = this.f137384a;
            Result.C35324a c35324a = Result.Companion;
            interfaceC37109o.resumeWith(Result.m170506constructorimpl(C35328a1.m140684a(th2)));
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSubscribe(@NotNull InterfaceC34340b interfaceC34340b) {
            RxAwaitKt.m152848p(this.f137384a, interfaceC34340b);
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSuccess(@NotNull T t11) {
            InterfaceC37109o<T> interfaceC37109o = this.f137384a;
            Result.C35324a c35324a = Result.Companion;
            interfaceC37109o.resumeWith(Result.m170506constructorimpl(t11));
        }
    }

    @Nullable
    /* renamed from: b */
    public static final Object m152834b(@NotNull InterfaceC34351g interfaceC34351g, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        C37114p c37114p = new C37114p(IntrinsicsKt__IntrinsicsJvmKt.m143537e(interfaceC35446e), 1);
        c37114p.initCancellability();
        interfaceC34351g.mo137903d(new C37142a(c37114p));
        Object result = c37114p.getResult();
        if (result == C35460b.m143544l()) {
            C33548f.m135800c(interfaceC35446e);
        }
        return result == C35460b.m143544l() ? result : C35487h2.f133515a;
    }

    @Nullable
    /* renamed from: d */
    public static final <T> Object m152836d(@NotNull InterfaceC34832o0<T> interfaceC34832o0, @NotNull InterfaceC35446e<? super T> interfaceC35446e) {
        C37114p c37114p = new C37114p(IntrinsicsKt__IntrinsicsJvmKt.m143537e(interfaceC35446e), 1);
        c37114p.initCancellability();
        interfaceC34832o0.mo138075d(new C37144b(c37114p));
        Object result = c37114p.getResult();
        if (result == C35460b.m143544l()) {
            C33548f.m135800c(interfaceC35446e);
        }
        return result;
    }

    @Nullable
    /* renamed from: e */
    public static final <T> Object m152837e(@NotNull InterfaceC34344e0<T> interfaceC34344e0, @NotNull InterfaceC35446e<? super T> interfaceC35446e) {
        return m152843k(interfaceC34344e0, Mode.FIRST, null, interfaceC35446e, 2, null);
    }

    @Nullable
    /* renamed from: f */
    public static final <T> Object m152838f(@NotNull InterfaceC34344e0<T> interfaceC34344e0, T t11, @NotNull InterfaceC35446e<? super T> interfaceC35446e) {
        return m152842j(interfaceC34344e0, Mode.FIRST_OR_DEFAULT, t11, interfaceC35446e);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object m152839g(@NotNull InterfaceC34344e0<T> interfaceC34344e0, @NotNull InterfaceC39199a<? extends T> interfaceC39199a, @NotNull InterfaceC35446e<? super T> interfaceC35446e) throws Throwable {
        RxAwaitKt$awaitFirstOrElse$1 rxAwaitKt$awaitFirstOrElse$1;
        if (interfaceC35446e instanceof RxAwaitKt$awaitFirstOrElse$1) {
            rxAwaitKt$awaitFirstOrElse$1 = (RxAwaitKt$awaitFirstOrElse$1) interfaceC35446e;
            int i11 = rxAwaitKt$awaitFirstOrElse$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                rxAwaitKt$awaitFirstOrElse$1.label = i11 - Integer.MIN_VALUE;
            } else {
                rxAwaitKt$awaitFirstOrElse$1 = new RxAwaitKt$awaitFirstOrElse$1(interfaceC35446e);
            }
        }
        RxAwaitKt$awaitFirstOrElse$1 rxAwaitKt$awaitFirstOrElse$12 = rxAwaitKt$awaitFirstOrElse$1;
        Object objM152843k = rxAwaitKt$awaitFirstOrElse$12.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = rxAwaitKt$awaitFirstOrElse$12.label;
        if (i12 == 0) {
            C35328a1.m140697n(objM152843k);
            Mode mode = Mode.FIRST_OR_DEFAULT;
            rxAwaitKt$awaitFirstOrElse$12.L$0 = interfaceC39199a;
            rxAwaitKt$awaitFirstOrElse$12.label = 1;
            objM152843k = m152843k(interfaceC34344e0, mode, null, rxAwaitKt$awaitFirstOrElse$12, 2, null);
            if (objM152843k == objM143544l) {
                return objM143544l;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC39199a = (InterfaceC39199a) rxAwaitKt$awaitFirstOrElse$12.L$0;
            C35328a1.m140697n(objM152843k);
        }
        return objM152843k == null ? interfaceC39199a.invoke() : objM152843k;
    }

    @Nullable
    /* renamed from: h */
    public static final <T> Object m152840h(@NotNull InterfaceC34344e0<T> interfaceC34344e0, @NotNull InterfaceC35446e<? super T> interfaceC35446e) {
        return m152843k(interfaceC34344e0, Mode.FIRST_OR_DEFAULT, null, interfaceC35446e, 2, null);
    }

    @Nullable
    /* renamed from: i */
    public static final <T> Object m152841i(@NotNull InterfaceC34344e0<T> interfaceC34344e0, @NotNull InterfaceC35446e<? super T> interfaceC35446e) {
        return m152843k(interfaceC34344e0, Mode.LAST, null, interfaceC35446e, 2, null);
    }

    /* renamed from: j */
    public static final <T> Object m152842j(InterfaceC34344e0<T> interfaceC34344e0, final Mode mode, final T t11, InterfaceC35446e<? super T> interfaceC35446e) {
        final C37114p c37114p = new C37114p(IntrinsicsKt__IntrinsicsJvmKt.m143537e(interfaceC35446e), 1);
        c37114p.initCancellability();
        interfaceC34344e0.subscribe(new InterfaceC34352g0<T>() { // from class: kotlinx.coroutines.rx2.RxAwaitKt$awaitOne$2$1

            /* renamed from: a */
            public InterfaceC34340b f137376a;

            /* renamed from: b */
            @Nullable
            public T f137377b;

            /* renamed from: c */
            public boolean f137378c;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: kotlinx.coroutines.rx2.RxAwaitKt$awaitOne$2$1$a */
            public /* synthetic */ class C37143a {

                /* renamed from: a */
                public static final /* synthetic */ int[] f137382a;

                static {
                    int[] iArr = new int[Mode.values().length];
                    try {
                        iArr[Mode.FIRST.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[Mode.FIRST_OR_DEFAULT.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[Mode.LAST.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[Mode.SINGLE.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    f137382a = iArr;
                }
            }

            @Override // io.reactivex.InterfaceC34352g0
            public void onComplete() {
                if (this.f137378c) {
                    if (c37114p.isActive()) {
                        InterfaceC37109o<T> interfaceC37109o = c37114p;
                        Result.C35324a c35324a = Result.Companion;
                        interfaceC37109o.resumeWith(Result.m170506constructorimpl(this.f137377b));
                        return;
                    }
                    return;
                }
                if (mode == Mode.FIRST_OR_DEFAULT) {
                    InterfaceC37109o<T> interfaceC37109o2 = c37114p;
                    Result.C35324a c35324a2 = Result.Companion;
                    interfaceC37109o2.resumeWith(Result.m170506constructorimpl(t11));
                } else if (c37114p.isActive()) {
                    InterfaceC37109o<T> interfaceC37109o3 = c37114p;
                    Result.C35324a c35324a3 = Result.Companion;
                    interfaceC37109o3.resumeWith(Result.m170506constructorimpl(C35328a1.m140684a(new NoSuchElementException("No value received via onNext for " + mode))));
                }
            }

            @Override // io.reactivex.InterfaceC34352g0
            public void onError(@NotNull Throwable th2) {
                InterfaceC37109o<T> interfaceC37109o = c37114p;
                Result.C35324a c35324a = Result.Companion;
                interfaceC37109o.resumeWith(Result.m170506constructorimpl(C35328a1.m140684a(th2)));
            }

            @Override // io.reactivex.InterfaceC34352g0
            public void onNext(@NotNull T t12) {
                int i11 = C37143a.f137382a[mode.ordinal()];
                InterfaceC34340b interfaceC34340b = null;
                if (i11 == 1 || i11 == 2) {
                    if (this.f137378c) {
                        return;
                    }
                    this.f137378c = true;
                    InterfaceC37109o<T> interfaceC37109o = c37114p;
                    Result.C35324a c35324a = Result.Companion;
                    interfaceC37109o.resumeWith(Result.m170506constructorimpl(t12));
                    InterfaceC34340b interfaceC34340b2 = this.f137376a;
                    if (interfaceC34340b2 == null) {
                        C35645f0.m144260S("subscription");
                    } else {
                        interfaceC34340b = interfaceC34340b2;
                    }
                    interfaceC34340b.dispose();
                    return;
                }
                if (i11 == 3 || i11 == 4) {
                    if (mode != Mode.SINGLE || !this.f137378c) {
                        this.f137377b = t12;
                        this.f137378c = true;
                        return;
                    }
                    if (c37114p.isActive()) {
                        InterfaceC37109o<T> interfaceC37109o2 = c37114p;
                        Result.C35324a c35324a2 = Result.Companion;
                        interfaceC37109o2.resumeWith(Result.m170506constructorimpl(C35328a1.m140684a(new IllegalArgumentException("More than one onNext value for " + mode))));
                    }
                    InterfaceC34340b interfaceC34340b3 = this.f137376a;
                    if (interfaceC34340b3 == null) {
                        C35645f0.m144260S("subscription");
                    } else {
                        interfaceC34340b = interfaceC34340b3;
                    }
                    interfaceC34340b.dispose();
                }
            }

            @Override // io.reactivex.InterfaceC34352g0
            public void onSubscribe(@NotNull final InterfaceC34340b interfaceC34340b) {
                this.f137376a = interfaceC34340b;
                c37114p.invokeOnCancellation(new InterfaceC39210l<Throwable, C35487h2>() { // from class: kotlinx.coroutines.rx2.RxAwaitKt$awaitOne$2$1$onSubscribe$1
                    @Override // q50.InterfaceC39210l
                    public /* bridge */ /* synthetic */ C35487h2 invoke(Throwable th2) {
                        invoke2(th2);
                        return C35487h2.f133515a;
                    }

                    {
                        super(1);
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@Nullable Throwable th2) {
                        interfaceC34340b.dispose();
                    }
                });
            }
        });
        Object result = c37114p.getResult();
        if (result == C35460b.m143544l()) {
            C33548f.m135800c(interfaceC35446e);
        }
        return result;
    }

    /* renamed from: k */
    public static /* synthetic */ Object m152843k(InterfaceC34344e0 interfaceC34344e0, Mode mode, Object obj, InterfaceC35446e interfaceC35446e, int i11, Object obj2) {
        if ((i11 & 2) != 0) {
            obj = null;
        }
        return m152842j(interfaceC34344e0, mode, obj, interfaceC35446e);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Deprecated in favor of awaitSingleOrNull()", replaceWith = @InterfaceC36765z0(expression = "this.awaitSingleOrNull() ?: default", imports = {}))
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object m152844l(InterfaceC34879w interfaceC34879w, Object obj, InterfaceC35446e interfaceC35446e) throws Throwable {
        RxAwaitKt$awaitOrDefault$1 rxAwaitKt$awaitOrDefault$1;
        if (interfaceC35446e instanceof RxAwaitKt$awaitOrDefault$1) {
            rxAwaitKt$awaitOrDefault$1 = (RxAwaitKt$awaitOrDefault$1) interfaceC35446e;
            int i11 = rxAwaitKt$awaitOrDefault$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                rxAwaitKt$awaitOrDefault$1.label = i11 - Integer.MIN_VALUE;
            } else {
                rxAwaitKt$awaitOrDefault$1 = new RxAwaitKt$awaitOrDefault$1(interfaceC35446e);
            }
        }
        Object objM152847o = rxAwaitKt$awaitOrDefault$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = rxAwaitKt$awaitOrDefault$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(objM152847o);
            rxAwaitKt$awaitOrDefault$1.L$0 = obj;
            rxAwaitKt$awaitOrDefault$1.label = 1;
            objM152847o = m152847o(interfaceC34879w, rxAwaitKt$awaitOrDefault$1);
            if (objM152847o == objM143544l) {
                return objM143544l;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = rxAwaitKt$awaitOrDefault$1.L$0;
            C35328a1.m140697n(objM152847o);
        }
        return objM152847o == null ? obj : objM152847o;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object m152845m(@NotNull InterfaceC34879w<T> interfaceC34879w, @NotNull InterfaceC35446e<? super T> interfaceC35446e) throws Throwable {
        RxAwaitKt$awaitSingle$1 rxAwaitKt$awaitSingle$1;
        if (interfaceC35446e instanceof RxAwaitKt$awaitSingle$1) {
            rxAwaitKt$awaitSingle$1 = (RxAwaitKt$awaitSingle$1) interfaceC35446e;
            int i11 = rxAwaitKt$awaitSingle$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                rxAwaitKt$awaitSingle$1.label = i11 - Integer.MIN_VALUE;
            } else {
                rxAwaitKt$awaitSingle$1 = new RxAwaitKt$awaitSingle$1(interfaceC35446e);
            }
        }
        Object objM152847o = rxAwaitKt$awaitSingle$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = rxAwaitKt$awaitSingle$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(objM152847o);
            rxAwaitKt$awaitSingle$1.label = 1;
            objM152847o = m152847o(interfaceC34879w, rxAwaitKt$awaitSingle$1);
            if (objM152847o == objM143544l) {
                return objM143544l;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C35328a1.m140697n(objM152847o);
        }
        if (objM152847o != null) {
            return objM152847o;
        }
        throw new NoSuchElementException();
    }

    @Nullable
    /* renamed from: n */
    public static final <T> Object m152846n(@NotNull InterfaceC34344e0<T> interfaceC34344e0, @NotNull InterfaceC35446e<? super T> interfaceC35446e) {
        return m152843k(interfaceC34344e0, Mode.SINGLE, null, interfaceC35446e, 2, null);
    }

    @Nullable
    /* renamed from: o */
    public static final <T> Object m152847o(@NotNull InterfaceC34879w<T> interfaceC34879w, @NotNull InterfaceC35446e<? super T> interfaceC35446e) {
        C37114p c37114p = new C37114p(IntrinsicsKt__IntrinsicsJvmKt.m143537e(interfaceC35446e), 1);
        c37114p.initCancellability();
        interfaceC34879w.subscribe(new C37145c(c37114p));
        Object result = c37114p.getResult();
        if (result == C35460b.m143544l()) {
            C33548f.m135800c(interfaceC35446e);
        }
        return result;
    }

    /* renamed from: p */
    public static final void m152848p(@NotNull InterfaceC37109o<?> interfaceC37109o, @NotNull final InterfaceC34340b interfaceC34340b) {
        interfaceC37109o.invokeOnCancellation(new InterfaceC39210l<Throwable, C35487h2>() { // from class: kotlinx.coroutines.rx2.RxAwaitKt$disposeOnCancellation$1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(Throwable th2) {
                invoke2(th2);
                return C35487h2.f133515a;
            }

            {
                super(1);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable Throwable th2) {
                interfaceC34340b.dispose();
            }
        });
    }
}
