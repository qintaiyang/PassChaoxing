package kotlinx.coroutines.reactive;

import kotlin.C35328a1;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.C36815i;
import kotlinx.coroutines.channels.C36816j;
import kotlinx.coroutines.channels.InterfaceC36813g;
import kotlinx.coroutines.channels.InterfaceC36825s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nReactiveFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReactiveFlow.kt\nkotlinx/coroutines/reactive/ReactiveSubscriber\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Channel.kt\nkotlinx/coroutines/channels/ChannelKt\n*L\n1#1,273:1\n1#2:274\n501#3,5:275\n*S KotlinDebug\n*F\n+ 1 ReactiveFlow.kt\nkotlinx/coroutines/reactive/ReactiveSubscriber\n*L\n131#1:275,5\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ReactiveSubscriber<T> implements Subscriber<T> {

    /* renamed from: a */
    public final long f137352a;

    /* renamed from: b */
    public Subscription f137353b;

    /* renamed from: c */
    @NotNull
    public final InterfaceC36813g<T> f137354c;

    /* renamed from: a */
    public final void m152815a() {
        Subscription subscription = this.f137353b;
        if (subscription == null) {
            C35645f0.m144260S("subscription");
            subscription = null;
        }
        subscription.cancel();
    }

    /* renamed from: b */
    public final void m152816b() {
        Subscription subscription = this.f137353b;
        if (subscription == null) {
            C35645f0.m144260S("subscription");
            subscription = null;
        }
        subscription.request(this.f137352a);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m152817c(@NotNull InterfaceC35446e<? super T> interfaceC35446e) throws Throwable {
        ReactiveSubscriber$takeNextOrNull$1 reactiveSubscriber$takeNextOrNull$1;
        Object objMo151304o;
        if (interfaceC35446e instanceof ReactiveSubscriber$takeNextOrNull$1) {
            reactiveSubscriber$takeNextOrNull$1 = (ReactiveSubscriber$takeNextOrNull$1) interfaceC35446e;
            int i11 = reactiveSubscriber$takeNextOrNull$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                reactiveSubscriber$takeNextOrNull$1.label = i11 - Integer.MIN_VALUE;
            } else {
                reactiveSubscriber$takeNextOrNull$1 = new ReactiveSubscriber$takeNextOrNull$1(this, interfaceC35446e);
            }
        }
        Object obj = reactiveSubscriber$takeNextOrNull$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = reactiveSubscriber$takeNextOrNull$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            InterfaceC36813g<T> interfaceC36813g = this.f137354c;
            reactiveSubscriber$takeNextOrNull$1.label = 1;
            objMo151304o = interfaceC36813g.mo151304o(reactiveSubscriber$takeNextOrNull$1);
            if (objMo151304o == objM143544l) {
                return objM143544l;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C35328a1.m140697n(obj);
            objMo151304o = ((C36816j) obj).m151516o();
        }
        Throwable thM151507f = C36816j.m151507f(objMo151304o);
        if (thM151507f != null) {
            throw thM151507f;
        }
        if (!(objMo151304o instanceof C36816j.c)) {
            return objMo151304o;
        }
        C36816j.m151507f(objMo151304o);
        return null;
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        InterfaceC36825s.a.m151612a(this.f137354c, null, 1, null);
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(@Nullable Throwable th2) {
        this.f137354c.mo151191w(th2);
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(@NotNull T t11) {
        if (C36816j.m151514m(this.f137354c.mo151188e(t11))) {
            return;
        }
        throw new IllegalArgumentException(("Element " + t11 + " was not added to channel because it was full, " + this.f137354c).toString());
    }

    @Override // org.reactivestreams.Subscriber
    public void onSubscribe(@NotNull Subscription subscription) {
        this.f137353b = subscription;
        m152816b();
    }

    public ReactiveSubscriber(int i11, @NotNull BufferOverflow bufferOverflow, long j11) {
        this.f137352a = j11;
        this.f137354c = C36815i.m151497d(i11 == 0 ? 1 : i11, bufferOverflow, null, 4, null);
    }
}
