package kotlinx.coroutines.reactive;

import java.util.NoSuchElementException;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.Result;
import kotlinx.coroutines.C37095l0;
import kotlinx.coroutines.InterfaceC37109o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;

/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class AwaitKt$awaitOne$2$1<T> implements Subscriber<T> {

    /* renamed from: a */
    @Nullable
    public Subscription f137328a;

    /* renamed from: b */
    @Nullable
    public T f137329b;

    /* renamed from: c */
    public boolean f137330c;

    /* renamed from: d */
    public boolean f137331d;

    /* renamed from: e */
    public final /* synthetic */ InterfaceC37109o<T> f137332e;

    /* renamed from: f */
    public final /* synthetic */ Mode f137333f;

    /* renamed from: g */
    public final /* synthetic */ T f137334g;

    /* renamed from: c */
    public final synchronized void m152773c(InterfaceC39199a<C35487h2> interfaceC39199a) {
        interfaceC39199a.invoke();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.reactive.AwaitKt$awaitOne$2$1$a */
    public /* synthetic */ class C37128a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f137335a;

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
            try {
                iArr[Mode.SINGLE_OR_DEFAULT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f137335a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AwaitKt$awaitOne$2$1(InterfaceC37109o<? super T> interfaceC37109o, Mode mode, T t11) {
        this.f137332e = interfaceC37109o;
        this.f137333f = mode;
        this.f137334g = t11;
    }

    /* renamed from: b */
    public final boolean m152772b(String str) {
        if (this.f137331d) {
            AwaitKt.m152769o(this.f137332e.getContext(), str);
            return false;
        }
        this.f137331d = true;
        return true;
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        if (m152772b("onComplete")) {
            if (this.f137330c) {
                Mode mode = this.f137333f;
                if (mode == Mode.FIRST_OR_DEFAULT || mode == Mode.FIRST || !this.f137332e.isActive()) {
                    return;
                }
                InterfaceC37109o<T> interfaceC37109o = this.f137332e;
                Result.C35324a c35324a = Result.Companion;
                interfaceC37109o.resumeWith(Result.m170506constructorimpl(this.f137329b));
                return;
            }
            Mode mode2 = this.f137333f;
            if (mode2 == Mode.FIRST_OR_DEFAULT || mode2 == Mode.SINGLE_OR_DEFAULT) {
                InterfaceC37109o<T> interfaceC37109o2 = this.f137332e;
                Result.C35324a c35324a2 = Result.Companion;
                interfaceC37109o2.resumeWith(Result.m170506constructorimpl(this.f137334g));
            } else if (this.f137332e.isActive()) {
                InterfaceC37109o<T> interfaceC37109o3 = this.f137332e;
                Result.C35324a c35324a3 = Result.Companion;
                interfaceC37109o3.resumeWith(Result.m170506constructorimpl(C35328a1.m140684a(new NoSuchElementException("No value received via onNext for " + this.f137333f))));
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(@NotNull Throwable th2) {
        if (m152772b("onError")) {
            InterfaceC37109o<T> interfaceC37109o = this.f137332e;
            Result.C35324a c35324a = Result.Companion;
            interfaceC37109o.resumeWith(Result.m170506constructorimpl(C35328a1.m140684a(th2)));
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(T t11) {
        final Subscription subscription = this.f137328a;
        InterfaceC37109o<T> interfaceC37109o = this.f137332e;
        if (subscription == null) {
            C37095l0.m152673b(interfaceC37109o.getContext(), new IllegalStateException("'onNext' was called before 'onSubscribe'"));
            return;
        }
        if (this.f137331d) {
            AwaitKt.m152769o(interfaceC37109o.getContext(), "onNext");
            return;
        }
        int i11 = C37128a.f137335a[this.f137333f.ordinal()];
        if (i11 == 1 || i11 == 2) {
            if (this.f137330c) {
                AwaitKt.m152770p(this.f137332e.getContext(), this.f137333f);
                return;
            }
            this.f137330c = true;
            m152773c(new InterfaceC39199a<C35487h2>() { // from class: kotlinx.coroutines.reactive.AwaitKt$awaitOne$2$1$onNext$1
                @Override // q50.InterfaceC39199a
                public /* bridge */ /* synthetic */ C35487h2 invoke() {
                    invoke2();
                    return C35487h2.f133515a;
                }

                {
                    super(0);
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    subscription.cancel();
                }
            });
            InterfaceC37109o<T> interfaceC37109o2 = this.f137332e;
            Result.C35324a c35324a = Result.Companion;
            interfaceC37109o2.resumeWith(Result.m170506constructorimpl(t11));
            return;
        }
        if (i11 == 3 || i11 == 4 || i11 == 5) {
            Mode mode = this.f137333f;
            if ((mode != Mode.SINGLE && mode != Mode.SINGLE_OR_DEFAULT) || !this.f137330c) {
                this.f137329b = t11;
                this.f137330c = true;
                return;
            }
            m152773c(new InterfaceC39199a<C35487h2>() { // from class: kotlinx.coroutines.reactive.AwaitKt$awaitOne$2$1$onNext$2
                @Override // q50.InterfaceC39199a
                public /* bridge */ /* synthetic */ C35487h2 invoke() {
                    invoke2();
                    return C35487h2.f133515a;
                }

                {
                    super(0);
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    subscription.cancel();
                }
            });
            if (this.f137332e.isActive()) {
                InterfaceC37109o<T> interfaceC37109o3 = this.f137332e;
                Result.C35324a c35324a2 = Result.Companion;
                interfaceC37109o3.resumeWith(Result.m170506constructorimpl(C35328a1.m140684a(new IllegalArgumentException("More than one onNext value for " + this.f137333f))));
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onSubscribe(@NotNull final Subscription subscription) {
        if (this.f137328a != null) {
            m152773c(new InterfaceC39199a<C35487h2>() { // from class: kotlinx.coroutines.reactive.AwaitKt$awaitOne$2$1$onSubscribe$1
                @Override // q50.InterfaceC39199a
                public /* bridge */ /* synthetic */ C35487h2 invoke() {
                    invoke2();
                    return C35487h2.f133515a;
                }

                {
                    super(0);
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    subscription.cancel();
                }
            });
            return;
        }
        this.f137328a = subscription;
        this.f137332e.invokeOnCancellation(new InterfaceC39210l<Throwable, C35487h2>() { // from class: kotlinx.coroutines.reactive.AwaitKt$awaitOne$2$1$onSubscribe$2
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
                AwaitKt$awaitOne$2$1 awaitKt$awaitOne$2$1 = this.this$0;
                final Subscription subscription2 = subscription;
                awaitKt$awaitOne$2$1.m152773c(new InterfaceC39199a<C35487h2>() { // from class: kotlinx.coroutines.reactive.AwaitKt$awaitOne$2$1$onSubscribe$2.1
                    @Override // q50.InterfaceC39199a
                    public /* bridge */ /* synthetic */ C35487h2 invoke() {
                        invoke2();
                        return C35487h2.f133515a;
                    }

                    {
                        super(0);
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        subscription2.cancel();
                    }
                });
            }
        });
        final Mode mode = this.f137333f;
        m152773c(new InterfaceC39199a<C35487h2>() { // from class: kotlinx.coroutines.reactive.AwaitKt$awaitOne$2$1$onSubscribe$3
            @Override // q50.InterfaceC39199a
            public /* bridge */ /* synthetic */ C35487h2 invoke() {
                invoke2();
                return C35487h2.f133515a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Subscription subscription2 = subscription;
                Mode mode2 = mode;
                subscription2.request((mode2 == Mode.FIRST || mode2 == Mode.FIRST_OR_DEFAULT) ? 1L : Long.MAX_VALUE);
            }
        });
    }
}
