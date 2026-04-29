package v40;

import io.reactivex.AbstractC34354h0;
import io.reactivex.AbstractC34821j;
import io.reactivex.annotations.BackpressureKind;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.operators.parallel.C34732a;
import io.reactivex.internal.operators.parallel.C34733b;
import io.reactivex.internal.operators.parallel.C34734c;
import io.reactivex.internal.operators.parallel.C34735d;
import io.reactivex.internal.operators.parallel.C34736e;
import io.reactivex.internal.operators.parallel.C34737f;
import io.reactivex.internal.operators.parallel.C34738g;
import io.reactivex.internal.operators.parallel.C34739h;
import io.reactivex.internal.operators.parallel.C34740i;
import io.reactivex.internal.operators.parallel.ParallelCollect;
import io.reactivex.internal.operators.parallel.ParallelFromPublisher;
import io.reactivex.internal.operators.parallel.ParallelJoin;
import io.reactivex.internal.operators.parallel.ParallelReduce;
import io.reactivex.internal.operators.parallel.ParallelReduceFull;
import io.reactivex.internal.operators.parallel.ParallelRunOn;
import io.reactivex.internal.operators.parallel.ParallelSortedJoin;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.util.C34813i;
import io.reactivex.internal.util.C34819o;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.ListAddBiConsumer;
import io.reactivex.parallel.ParallelFailureHandling;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.Callable;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import p40.InterfaceC38905a;
import p40.InterfaceC38907c;
import p40.InterfaceC38909e;
import p40.InterfaceC38911g;
import r40.InterfaceC39426a;
import r40.InterfaceC39427b;
import r40.InterfaceC39428c;
import r40.InterfaceC39432g;
import r40.InterfaceC39440o;
import r40.InterfaceC39442q;
import r40.InterfaceC39443r;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v40.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC40645a<T> {
    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: B */
    public static <T> AbstractC40645a<T> m165333B(@InterfaceC38909e Publisher<T>... publisherArr) {
        if (publisherArr.length != 0) {
            return C41128a.m166347V(new C34737f(publisherArr));
        }
        throw new IllegalArgumentException("Zero publishers not supported");
    }

    /* renamed from: F */
    public abstract int mo138371F();

    /* renamed from: Q */
    public abstract void mo138372Q(@InterfaceC38909e Subscriber<? super T>[] subscriberArr);

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: d */
    public final <R> AbstractC40645a<R> m165356d(@InterfaceC38909e InterfaceC39440o<? super T, ? extends Publisher<? extends R>> interfaceC39440o) {
        return m165357e(interfaceC39440o, 2);
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: g */
    public final <R> AbstractC40645a<R> m165359g(@InterfaceC38909e InterfaceC39440o<? super T, ? extends Publisher<? extends R>> interfaceC39440o, boolean z11) {
        return m165358f(interfaceC39440o, 2, z11);
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: A */
    public static <T> AbstractC40645a<T> m165332A(@InterfaceC38909e Publisher<? extends T> publisher, int i11, int i12) {
        C34394a.m138170g(publisher, "source");
        C34394a.m138171h(i11, "parallelism");
        C34394a.m138171h(i12, "prefetch");
        return C41128a.m166347V(new ParallelFromPublisher(publisher, i11, i12));
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: C */
    public final <R> AbstractC40645a<R> m165336C(@InterfaceC38909e InterfaceC39440o<? super T, ? extends R> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "mapper");
        return C41128a.m166347V(new C34738g(this, interfaceC39440o));
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: D */
    public final <R> AbstractC40645a<R> m165337D(@InterfaceC38909e InterfaceC39440o<? super T, ? extends R> interfaceC39440o, @InterfaceC38909e ParallelFailureHandling parallelFailureHandling) {
        C34394a.m138170g(interfaceC39440o, "mapper");
        C34394a.m138170g(parallelFailureHandling, "errorHandler is null");
        return C41128a.m166347V(new C34739h(this, interfaceC39440o, parallelFailureHandling));
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: E */
    public final <R> AbstractC40645a<R> m165338E(@InterfaceC38909e InterfaceC39440o<? super T, ? extends R> interfaceC39440o, @InterfaceC38909e InterfaceC39428c<? super Long, ? super Throwable, ParallelFailureHandling> interfaceC39428c) {
        C34394a.m138170g(interfaceC39440o, "mapper");
        C34394a.m138170g(interfaceC39428c, "errorHandler is null");
        return C41128a.m166347V(new C34739h(this, interfaceC39440o, interfaceC39428c));
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: G */
    public final AbstractC34821j<T> m165339G(@InterfaceC38909e InterfaceC39428c<T, T, T> interfaceC39428c) {
        C34394a.m138170g(interfaceC39428c, "reducer");
        return C41128a.m166341P(new ParallelReduceFull(this, interfaceC39428c));
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: H */
    public final <R> AbstractC40645a<R> m165340H(@InterfaceC38909e Callable<R> callable, @InterfaceC38909e InterfaceC39428c<R, ? super T, R> interfaceC39428c) {
        C34394a.m138170g(callable, "initialSupplier");
        C34394a.m138170g(interfaceC39428c, "reducer");
        return C41128a.m166347V(new ParallelReduce(this, callable, interfaceC39428c));
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: J */
    public final AbstractC40645a<T> m165342J(@InterfaceC38909e AbstractC34354h0 abstractC34354h0, int i11) {
        C34394a.m138170g(abstractC34354h0, "scheduler");
        C34394a.m138171h(i11, "prefetch");
        return C41128a.m166347V(new ParallelRunOn(this, abstractC34354h0, i11));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: L */
    public final AbstractC34821j<T> m165344L(int i11) {
        C34394a.m138171h(i11, "prefetch");
        return C41128a.m166341P(new ParallelJoin(this, i11, false));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: N */
    public final AbstractC34821j<T> m165346N(int i11) {
        C34394a.m138171h(i11, "prefetch");
        return C41128a.m166341P(new ParallelJoin(this, i11, true));
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: O */
    public final AbstractC34821j<T> m165347O(@InterfaceC38909e Comparator<? super T> comparator) {
        return m165348P(comparator, 16);
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: P */
    public final AbstractC34821j<T> m165348P(@InterfaceC38909e Comparator<? super T> comparator, int i11) {
        C34394a.m138170g(comparator, "comparator is null");
        C34394a.m138171h(i11, "capacityHint");
        return C41128a.m166341P(new ParallelSortedJoin(m165340H(Functions.m138125f((i11 / mo138371F()) + 1), ListAddBiConsumer.instance()).m165336C(new C34819o(comparator)), comparator));
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: R */
    public final <U> U m165349R(@InterfaceC38909e InterfaceC39440o<? super AbstractC40645a<T>, U> interfaceC39440o) {
        try {
            return (U) ((InterfaceC39440o) C34394a.m138170g(interfaceC39440o, "converter is null")).apply(this);
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            throw ExceptionHelper.m138447f(th2);
        }
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: S */
    public final AbstractC34821j<List<T>> m165350S(@InterfaceC38909e Comparator<? super T> comparator) {
        return m165351T(comparator, 16);
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: T */
    public final AbstractC34821j<List<T>> m165351T(@InterfaceC38909e Comparator<? super T> comparator, int i11) {
        C34394a.m138170g(comparator, "comparator is null");
        C34394a.m138171h(i11, "capacityHint");
        return C41128a.m166341P(m165340H(Functions.m138125f((i11 / mo138371F()) + 1), ListAddBiConsumer.instance()).m165336C(new C34819o(comparator)).m165339G(new C34813i(comparator)));
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: a */
    public final <R> R m165353a(@InterfaceC38909e InterfaceC40646b<T, R> interfaceC40646b) {
        return (R) ((InterfaceC40646b) C34394a.m138170g(interfaceC40646b, "converter is null")).m165377a(this);
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: b */
    public final <C> AbstractC40645a<C> m165354b(@InterfaceC38909e Callable<? extends C> callable, @InterfaceC38909e InterfaceC39427b<? super C, ? super T> interfaceC39427b) {
        C34394a.m138170g(callable, "collectionSupplier is null");
        C34394a.m138170g(interfaceC39427b, "collector is null");
        return C41128a.m166347V(new ParallelCollect(this, callable, interfaceC39427b));
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: c */
    public final <U> AbstractC40645a<U> m165355c(@InterfaceC38909e InterfaceC40647c<T, U> interfaceC40647c) {
        return C41128a.m166347V(((InterfaceC40647c) C34394a.m138170g(interfaceC40647c, "composer is null")).m165378a(this));
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: e */
    public final <R> AbstractC40645a<R> m165357e(@InterfaceC38909e InterfaceC39440o<? super T, ? extends Publisher<? extends R>> interfaceC39440o, int i11) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        C34394a.m138171h(i11, "prefetch");
        return C41128a.m166347V(new C34732a(this, interfaceC39440o, i11, ErrorMode.IMMEDIATE));
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: f */
    public final <R> AbstractC40645a<R> m165358f(@InterfaceC38909e InterfaceC39440o<? super T, ? extends Publisher<? extends R>> interfaceC39440o, int i11, boolean z11) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        C34394a.m138171h(i11, "prefetch");
        return C41128a.m166347V(new C34732a(this, interfaceC39440o, i11, z11 ? ErrorMode.END : ErrorMode.BOUNDARY));
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: h */
    public final AbstractC40645a<T> m165360h(@InterfaceC38909e InterfaceC39432g<? super T> interfaceC39432g) {
        C34394a.m138170g(interfaceC39432g, "onAfterNext is null");
        InterfaceC39432g interfaceC39432gM138127h = Functions.m138127h();
        InterfaceC39432g interfaceC39432gM138127h2 = Functions.m138127h();
        InterfaceC39426a interfaceC39426a = Functions.f129857c;
        return C41128a.m166347V(new C34740i(this, interfaceC39432gM138127h, interfaceC39432g, interfaceC39432gM138127h2, interfaceC39426a, interfaceC39426a, Functions.m138127h(), Functions.f129861g, interfaceC39426a));
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: i */
    public final AbstractC40645a<T> m165361i(@InterfaceC38909e InterfaceC39426a interfaceC39426a) {
        C34394a.m138170g(interfaceC39426a, "onAfterTerminate is null");
        InterfaceC39432g interfaceC39432gM138127h = Functions.m138127h();
        InterfaceC39432g interfaceC39432gM138127h2 = Functions.m138127h();
        InterfaceC39432g interfaceC39432gM138127h3 = Functions.m138127h();
        InterfaceC39426a interfaceC39426a2 = Functions.f129857c;
        return C41128a.m166347V(new C34740i(this, interfaceC39432gM138127h, interfaceC39432gM138127h2, interfaceC39432gM138127h3, interfaceC39426a2, interfaceC39426a, Functions.m138127h(), Functions.f129861g, interfaceC39426a2));
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: j */
    public final AbstractC40645a<T> m165362j(@InterfaceC38909e InterfaceC39426a interfaceC39426a) {
        C34394a.m138170g(interfaceC39426a, "onCancel is null");
        InterfaceC39432g interfaceC39432gM138127h = Functions.m138127h();
        InterfaceC39432g interfaceC39432gM138127h2 = Functions.m138127h();
        InterfaceC39432g interfaceC39432gM138127h3 = Functions.m138127h();
        InterfaceC39426a interfaceC39426a2 = Functions.f129857c;
        return C41128a.m166347V(new C34740i(this, interfaceC39432gM138127h, interfaceC39432gM138127h2, interfaceC39432gM138127h3, interfaceC39426a2, interfaceC39426a2, Functions.m138127h(), Functions.f129861g, interfaceC39426a));
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: k */
    public final AbstractC40645a<T> m165363k(@InterfaceC38909e InterfaceC39426a interfaceC39426a) {
        C34394a.m138170g(interfaceC39426a, "onComplete is null");
        InterfaceC39432g interfaceC39432gM138127h = Functions.m138127h();
        InterfaceC39432g interfaceC39432gM138127h2 = Functions.m138127h();
        InterfaceC39432g interfaceC39432gM138127h3 = Functions.m138127h();
        InterfaceC39426a interfaceC39426a2 = Functions.f129857c;
        return C41128a.m166347V(new C34740i(this, interfaceC39432gM138127h, interfaceC39432gM138127h2, interfaceC39432gM138127h3, interfaceC39426a, interfaceC39426a2, Functions.m138127h(), Functions.f129861g, interfaceC39426a2));
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: l */
    public final AbstractC40645a<T> m165364l(@InterfaceC38909e InterfaceC39432g<Throwable> interfaceC39432g) {
        C34394a.m138170g(interfaceC39432g, "onError is null");
        InterfaceC39432g interfaceC39432gM138127h = Functions.m138127h();
        InterfaceC39432g interfaceC39432gM138127h2 = Functions.m138127h();
        InterfaceC39426a interfaceC39426a = Functions.f129857c;
        return C41128a.m166347V(new C34740i(this, interfaceC39432gM138127h, interfaceC39432gM138127h2, interfaceC39432g, interfaceC39426a, interfaceC39426a, Functions.m138127h(), Functions.f129861g, interfaceC39426a));
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: m */
    public final AbstractC40645a<T> m165365m(@InterfaceC38909e InterfaceC39432g<? super T> interfaceC39432g) {
        C34394a.m138170g(interfaceC39432g, "onNext is null");
        InterfaceC39432g interfaceC39432gM138127h = Functions.m138127h();
        InterfaceC39432g interfaceC39432gM138127h2 = Functions.m138127h();
        InterfaceC39426a interfaceC39426a = Functions.f129857c;
        return C41128a.m166347V(new C34740i(this, interfaceC39432g, interfaceC39432gM138127h, interfaceC39432gM138127h2, interfaceC39426a, interfaceC39426a, Functions.m138127h(), Functions.f129861g, interfaceC39426a));
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: n */
    public final AbstractC40645a<T> m165366n(@InterfaceC38909e InterfaceC39432g<? super T> interfaceC39432g, @InterfaceC38909e ParallelFailureHandling parallelFailureHandling) {
        C34394a.m138170g(interfaceC39432g, "onNext is null");
        C34394a.m138170g(parallelFailureHandling, "errorHandler is null");
        return C41128a.m166347V(new C34733b(this, interfaceC39432g, parallelFailureHandling));
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: o */
    public final AbstractC40645a<T> m165367o(@InterfaceC38909e InterfaceC39432g<? super T> interfaceC39432g, @InterfaceC38909e InterfaceC39428c<? super Long, ? super Throwable, ParallelFailureHandling> interfaceC39428c) {
        C34394a.m138170g(interfaceC39432g, "onNext is null");
        C34394a.m138170g(interfaceC39428c, "errorHandler is null");
        return C41128a.m166347V(new C34733b(this, interfaceC39432g, interfaceC39428c));
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: p */
    public final AbstractC40645a<T> m165368p(@InterfaceC38909e InterfaceC39442q interfaceC39442q) {
        C34394a.m138170g(interfaceC39442q, "onRequest is null");
        InterfaceC39432g interfaceC39432gM138127h = Functions.m138127h();
        InterfaceC39432g interfaceC39432gM138127h2 = Functions.m138127h();
        InterfaceC39432g interfaceC39432gM138127h3 = Functions.m138127h();
        InterfaceC39426a interfaceC39426a = Functions.f129857c;
        return C41128a.m166347V(new C34740i(this, interfaceC39432gM138127h, interfaceC39432gM138127h2, interfaceC39432gM138127h3, interfaceC39426a, interfaceC39426a, Functions.m138127h(), interfaceC39442q, interfaceC39426a));
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: q */
    public final AbstractC40645a<T> m165369q(@InterfaceC38909e InterfaceC39432g<? super Subscription> interfaceC39432g) {
        C34394a.m138170g(interfaceC39432g, "onSubscribe is null");
        InterfaceC39432g interfaceC39432gM138127h = Functions.m138127h();
        InterfaceC39432g interfaceC39432gM138127h2 = Functions.m138127h();
        InterfaceC39432g interfaceC39432gM138127h3 = Functions.m138127h();
        InterfaceC39426a interfaceC39426a = Functions.f129857c;
        return C41128a.m166347V(new C34740i(this, interfaceC39432gM138127h, interfaceC39432gM138127h2, interfaceC39432gM138127h3, interfaceC39426a, interfaceC39426a, interfaceC39432g, Functions.f129861g, interfaceC39426a));
    }

    @InterfaceC38907c
    /* renamed from: r */
    public final AbstractC40645a<T> m165370r(@InterfaceC38909e InterfaceC39443r<? super T> interfaceC39443r) {
        C34394a.m138170g(interfaceC39443r, "predicate");
        return C41128a.m166347V(new C34734c(this, interfaceC39443r));
    }

    @InterfaceC38907c
    /* renamed from: s */
    public final AbstractC40645a<T> m165371s(@InterfaceC38909e InterfaceC39443r<? super T> interfaceC39443r, @InterfaceC38909e ParallelFailureHandling parallelFailureHandling) {
        C34394a.m138170g(interfaceC39443r, "predicate");
        C34394a.m138170g(parallelFailureHandling, "errorHandler is null");
        return C41128a.m166347V(new C34735d(this, interfaceC39443r, parallelFailureHandling));
    }

    @InterfaceC38907c
    /* renamed from: t */
    public final AbstractC40645a<T> m165372t(@InterfaceC38909e InterfaceC39443r<? super T> interfaceC39443r, @InterfaceC38909e InterfaceC39428c<? super Long, ? super Throwable, ParallelFailureHandling> interfaceC39428c) {
        C34394a.m138170g(interfaceC39443r, "predicate");
        C34394a.m138170g(interfaceC39428c, "errorHandler is null");
        return C41128a.m166347V(new C34735d(this, interfaceC39443r, interfaceC39428c));
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: x */
    public final <R> AbstractC40645a<R> m165376x(@InterfaceC38909e InterfaceC39440o<? super T, ? extends Publisher<? extends R>> interfaceC39440o, boolean z11, int i11, int i12) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        C34394a.m138171h(i11, "maxConcurrency");
        C34394a.m138171h(i12, "prefetch");
        return C41128a.m166347V(new C34736e(this, interfaceC39440o, z11, i11, i12));
    }

    @InterfaceC38907c
    /* renamed from: y */
    public static <T> AbstractC40645a<T> m165334y(@InterfaceC38909e Publisher<? extends T> publisher) {
        return m165332A(publisher, Runtime.getRuntime().availableProcessors(), AbstractC34821j.bufferSize());
    }

    @InterfaceC38907c
    /* renamed from: z */
    public static <T> AbstractC40645a<T> m165335z(@InterfaceC38909e Publisher<? extends T> publisher, int i11) {
        return m165332A(publisher, i11, AbstractC34821j.bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: I */
    public final AbstractC40645a<T> m165341I(@InterfaceC38909e AbstractC34354h0 abstractC34354h0) {
        return m165342J(abstractC34354h0, AbstractC34821j.bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    /* renamed from: K */
    public final AbstractC34821j<T> m165343K() {
        return m165344L(AbstractC34821j.bufferSize());
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: M */
    public final AbstractC34821j<T> m165345M() {
        return m165346N(AbstractC34821j.bufferSize());
    }

    /* renamed from: U */
    public final boolean m165352U(@InterfaceC38909e Subscriber<?>[] subscriberArr) {
        int iMo138371F = mo138371F();
        if (subscriberArr.length != iMo138371F) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("parallelism = " + iMo138371F + ", subscribers = " + subscriberArr.length);
            for (Subscriber<?> subscriber : subscriberArr) {
                EmptySubscription.error(illegalArgumentException, subscriber);
            }
            return false;
        }
        return true;
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: u */
    public final <R> AbstractC40645a<R> m165373u(@InterfaceC38909e InterfaceC39440o<? super T, ? extends Publisher<? extends R>> interfaceC39440o) {
        return m165376x(interfaceC39440o, false, Integer.MAX_VALUE, AbstractC34821j.bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: v */
    public final <R> AbstractC40645a<R> m165374v(@InterfaceC38909e InterfaceC39440o<? super T, ? extends Publisher<? extends R>> interfaceC39440o, boolean z11) {
        return m165376x(interfaceC39440o, z11, Integer.MAX_VALUE, AbstractC34821j.bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: w */
    public final <R> AbstractC40645a<R> m165375w(@InterfaceC38909e InterfaceC39440o<? super T, ? extends Publisher<? extends R>> interfaceC39440o, boolean z11, int i11) {
        return m165376x(interfaceC39440o, z11, i11, AbstractC34821j.bufferSize());
    }
}
