package kotlinx.coroutines.reactive;

import java.util.concurrent.CancellationException;
import kotlin.C35487h2;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35330b;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.C37095l0;
import kotlinx.coroutines.C37223u1;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.InterfaceC36798c2;
import kotlinx.coroutines.InterfaceC37110o0;
import kotlinx.coroutines.InterfaceC37239y1;
import kotlinx.coroutines.channels.InterfaceC36823q;
import org.jetbrains.annotations.NotNull;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nPublish.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Publish.kt\nkotlinx/coroutines/reactive/PublishKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,339:1\n1#2:340\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class PublishKt {

    /* renamed from: a */
    public static final long f137344a = -1;

    /* renamed from: b */
    public static final long f137345b = -2;

    /* renamed from: c */
    @NotNull
    public static final InterfaceC39214p<Throwable, InterfaceC35450i, C35487h2> f137346c = new InterfaceC39214p<Throwable, InterfaceC35450i, C35487h2>() { // from class: kotlinx.coroutines.reactive.PublishKt$DEFAULT_HANDLER$1
        @Override // q50.InterfaceC39214p
        public /* bridge */ /* synthetic */ C35487h2 invoke(Throwable th2, InterfaceC35450i interfaceC35450i) {
            invoke2(th2, interfaceC35450i);
            return C35487h2.f133515a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull Throwable th2, @NotNull InterfaceC35450i interfaceC35450i) {
            if (th2 instanceof CancellationException) {
                return;
            }
            C37095l0.m152673b(interfaceC35450i, th2);
        }
    };

    @NotNull
    /* renamed from: b */
    public static final <T> Publisher<T> m152791b(@NotNull InterfaceC35450i interfaceC35450i, @InterfaceC35330b @NotNull InterfaceC39214p<? super InterfaceC36823q<? super T>, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p) {
        if (interfaceC35450i.get(InterfaceC36798c2.f136715y0) == null) {
            return m152795f(C37223u1.f137569a, interfaceC35450i, f137346c, interfaceC39214p);
        }
        throw new IllegalArgumentException(("Publisher context cannot contain job in it.Its lifecycle should be managed via subscription. Had " + interfaceC35450i).toString());
    }

    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "CoroutineScope.publish is deprecated in favour of top-level publish", replaceWith = @InterfaceC36765z0(expression = "publish(context, block)", imports = {}))
    /* renamed from: c */
    public static final /* synthetic */ Publisher m152792c(InterfaceC37110o0 interfaceC37110o0, InterfaceC35450i interfaceC35450i, @InterfaceC35330b InterfaceC39214p interfaceC39214p) {
        return m152795f(interfaceC37110o0, interfaceC35450i, f137346c, interfaceC39214p);
    }

    /* renamed from: d */
    public static /* synthetic */ Publisher m152793d(InterfaceC35450i interfaceC35450i, InterfaceC39214p interfaceC39214p, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC35450i = EmptyCoroutineContext.INSTANCE;
        }
        return m152791b(interfaceC35450i, interfaceC39214p);
    }

    /* renamed from: e */
    public static /* synthetic */ Publisher m152794e(InterfaceC37110o0 interfaceC37110o0, InterfaceC35450i interfaceC35450i, InterfaceC39214p interfaceC39214p, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC35450i = EmptyCoroutineContext.INSTANCE;
        }
        return m152792c(interfaceC37110o0, interfaceC35450i, interfaceC39214p);
    }

    @InterfaceC37239y1
    @NotNull
    /* renamed from: f */
    public static final <T> Publisher<T> m152795f(@NotNull final InterfaceC37110o0 interfaceC37110o0, @NotNull final InterfaceC35450i interfaceC35450i, @NotNull final InterfaceC39214p<? super Throwable, ? super InterfaceC35450i, C35487h2> interfaceC39214p, @NotNull final InterfaceC39214p<? super InterfaceC36823q<? super T>, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p2) {
        return new Publisher() { // from class: kotlinx.coroutines.reactive.e
            @Override // org.reactivestreams.Publisher
            public final void subscribe(Subscriber subscriber) {
                PublishKt.m152796g(interfaceC37110o0, interfaceC35450i, interfaceC39214p, interfaceC39214p2, subscriber);
            }
        };
    }

    /* renamed from: g */
    public static final void m152796g(InterfaceC37110o0 interfaceC37110o0, InterfaceC35450i interfaceC35450i, InterfaceC39214p interfaceC39214p, InterfaceC39214p interfaceC39214p2, Subscriber subscriber) {
        if (subscriber == null) {
            throw new NullPointerException("Subscriber cannot be null");
        }
        PublisherCoroutine publisherCoroutine = new PublisherCoroutine(CoroutineContextKt.m151012e(interfaceC37110o0, interfaceC35450i), subscriber, interfaceC39214p);
        subscriber.onSubscribe(publisherCoroutine);
        publisherCoroutine.start(CoroutineStart.DEFAULT, publisherCoroutine, interfaceC39214p2);
    }
}
