package kotlinx.coroutines.reactive;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.C36585s;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35679w0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.AbstractC36777a;
import kotlinx.coroutines.C37084j;
import kotlinx.coroutines.C37095l0;
import kotlinx.coroutines.InterfaceC37239y1;
import kotlinx.coroutines.channels.C36816j;
import kotlinx.coroutines.channels.InterfaceC36823q;
import kotlinx.coroutines.channels.InterfaceC36825s;
import kotlinx.coroutines.selects.C37202h;
import kotlinx.coroutines.selects.InterfaceC37201g;
import kotlinx.coroutines.selects.InterfaceC37204j;
import kotlinx.coroutines.sync.InterfaceC37214a;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import p50.InterfaceC38939x;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;
import q50.InterfaceC39215q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nPublish.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Publish.kt\nkotlinx/coroutines/reactive/PublisherCoroutine\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,339:1\n1#2:340\n*E\n"})
@InterfaceC37239y1
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class PublisherCoroutine<T> extends AbstractC36777a<C35487h2> implements InterfaceC36823q<T>, Subscription {

    /* renamed from: d */
    @NotNull
    public static final AtomicLongFieldUpdater f137348d = AtomicLongFieldUpdater.newUpdater(PublisherCoroutine.class, "_nRequested");

    @InterfaceC38939x
    private volatile long _nRequested;

    /* renamed from: a */
    @NotNull
    public final Subscriber<T> f137349a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC39214p<Throwable, InterfaceC35450i, C35487h2> f137350b;

    /* renamed from: c */
    @NotNull
    public final InterfaceC37214a f137351c;
    private volatile boolean cancelled;

    /* JADX WARN: Multi-variable type inference failed */
    public PublisherCoroutine(@NotNull InterfaceC35450i interfaceC35450i, @NotNull Subscriber<T> subscriber, @NotNull InterfaceC39214p<? super Throwable, ? super InterfaceC35450i, C35487h2> interfaceC39214p) {
        super(interfaceC35450i, false, true);
        this.f137349a = subscriber;
        this.f137350b = interfaceC39214p;
        this.f137351c = MutexKt.m153111a(true);
    }

    @Override // kotlinx.coroutines.JobSupport, kotlinx.coroutines.InterfaceC36798c2
    public void cancel() throws Throwable {
        this.cancelled = true;
        super.cancel((CancellationException) null);
    }

    /* renamed from: o0 */
    public final void m152809o0(Throwable th2, boolean z11) {
        try {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f137348d;
            if (atomicLongFieldUpdater.get(this) != -2) {
                atomicLongFieldUpdater.set(this, -2L);
                if (this.cancelled) {
                    if (th2 != null && !z11) {
                        this.f137350b.invoke(th2, getContext());
                    }
                } else if (th2 == null) {
                    try {
                        this.f137349a.onComplete();
                    } catch (Throwable th3) {
                        C37095l0.m152673b(getContext(), th3);
                    }
                } else {
                    try {
                        this.f137349a.onError(th2);
                    } catch (Throwable th4) {
                        if (th4 != th2) {
                            C36585s.m149258a(th2, th4);
                        }
                        C37095l0.m152673b(getContext(), th2);
                    }
                }
            }
        } finally {
            InterfaceC37214a.a.m153148d(this.f137351c, null, 1, null);
        }
    }

    @Override // kotlinx.coroutines.AbstractC36777a
    /* renamed from: r0, reason: merged with bridge method [inline-methods] */
    public void onCompleted(@NotNull C35487h2 c35487h2) {
        m152813u0(null, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t0 */
    public final void m152807t0(InterfaceC37204j<?> interfaceC37204j, Object obj) {
        if (InterfaceC37214a.a.m153147c(this.f137351c, null, 1, null)) {
            interfaceC37204j.mo153043g(C35487h2.f133515a);
        } else {
            C37084j.m152652f(this, null, null, new PublisherCoroutine$registerSelectForSend$1(this, interfaceC37204j, null), 3, null);
        }
    }

    @Override // kotlinx.coroutines.channels.InterfaceC36825s
    @NotNull
    /* renamed from: c */
    public InterfaceC37201g<T, InterfaceC36825s<T>> mo151282c() {
        PublisherCoroutine$onSend$1 publisherCoroutine$onSend$1 = PublisherCoroutine$onSend$1.INSTANCE;
        C35645f0.m144274n(publisherCoroutine$onSend$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'select')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = 'param')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }");
        InterfaceC39215q interfaceC39215q = (InterfaceC39215q) C35679w0.m144486q(publisherCoroutine$onSend$1, 3);
        PublisherCoroutine$onSend$2 publisherCoroutine$onSend$2 = PublisherCoroutine$onSend$2.INSTANCE;
        C35645f0.m144274n(publisherCoroutine$onSend$2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'param')] kotlin.Any?, @[ParameterName(name = 'clauseResult')] kotlin.Any?, kotlin.Any?>{ kotlinx.coroutines.selects.SelectKt.ProcessResultFunction }");
        return new C37202h(this, interfaceC39215q, (InterfaceC39215q) C35679w0.m144486q(publisherCoroutine$onSend$2, 3), null, 8, null);
    }

    @Override // kotlinx.coroutines.channels.InterfaceC36825s
    @NotNull
    /* renamed from: e */
    public Object mo151188e(T t11) {
        if (!InterfaceC37214a.a.m153147c(this.f137351c, null, 1, null)) {
            return C36816j.f136798b.m151518b();
        }
        Throwable thM152808n0 = m152808n0(t11);
        return thM152808n0 == null ? C36816j.f136798b.m151519c(C35487h2.f133515a) : C36816j.f136798b.m151517a(thM152808n0);
    }

    /* renamed from: n0 */
    public final Throwable m152808n0(T t11) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j11;
        long j12;
        if (t11 == null) {
            m152814v0();
            throw new NullPointerException("Attempted to emit `null` inside a reactive publisher");
        }
        if (!isActive()) {
            m152814v0();
            return getCancellationException();
        }
        try {
            this.f137349a.onNext(t11);
            do {
                atomicLongFieldUpdater = f137348d;
                j11 = atomicLongFieldUpdater.get(this);
                if (j11 < 0 || j11 == Long.MAX_VALUE) {
                    break;
                }
                j12 = j11 - 1;
            } while (!atomicLongFieldUpdater.compareAndSet(this, j11, j12));
            if (j12 == 0) {
                return null;
            }
            m152814v0();
            return null;
        } catch (Throwable th2) {
            this.cancelled = true;
            boolean zMo151191w = mo151191w(th2);
            m152814v0();
            if (zMo151191w) {
                return th2;
            }
            this.f137350b.invoke(th2, getContext());
            return getCancellationException();
        }
    }

    @Override // kotlinx.coroutines.channels.InterfaceC36825s
    @NotNull
    /* renamed from: q0, reason: merged with bridge method [inline-methods] */
    public Void mo151299m(@NotNull InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l) {
        throw new UnsupportedOperationException("PublisherCoroutine doesn't support invokeOnClose");
    }

    @Override // org.reactivestreams.Subscription
    public void request(long j11) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j12;
        long j13;
        if (j11 <= 0) {
            cancelCoroutine(new IllegalArgumentException("non-positive subscription request " + j11));
            return;
        }
        do {
            atomicLongFieldUpdater = f137348d;
            j12 = atomicLongFieldUpdater.get(this);
            if (j12 < 0) {
                return;
            }
            j13 = j12 + j11;
            if (j13 < 0 || j11 == Long.MAX_VALUE) {
                j13 = Long.MAX_VALUE;
            }
            if (j12 == j13) {
                return;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j12, j13));
        if (j12 == 0) {
            m152814v0();
        }
    }

    /* renamed from: u0 */
    public final void m152813u0(Throwable th2, boolean z11) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j11;
        do {
            atomicLongFieldUpdater = f137348d;
            j11 = atomicLongFieldUpdater.get(this);
            if (j11 == -2) {
                return;
            }
            if (j11 < 0) {
                throw new IllegalStateException("Check failed.");
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j11, -1L));
        if (j11 == 0) {
            m152809o0(th2, z11);
        } else if (InterfaceC37214a.a.m153147c(this.f137351c, null, 1, null)) {
            m152809o0(th2, z11);
        }
    }

    /* renamed from: v0 */
    public final void m152814v0() {
        InterfaceC37214a.a.m153148d(this.f137351c, null, 1, null);
        if (isCompleted() && InterfaceC37214a.a.m153147c(this.f137351c, null, 1, null)) {
            m152809o0(getCompletionCause(), getCompletionCauseHandled());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.channels.InterfaceC36825s
    @Nullable
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object mo151192x(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        PublisherCoroutine$send$1 publisherCoroutine$send$1;
        PublisherCoroutine<T> publisherCoroutine;
        if (interfaceC35446e instanceof PublisherCoroutine$send$1) {
            publisherCoroutine$send$1 = (PublisherCoroutine$send$1) interfaceC35446e;
            int i11 = publisherCoroutine$send$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                publisherCoroutine$send$1.label = i11 - Integer.MIN_VALUE;
            } else {
                publisherCoroutine$send$1 = new PublisherCoroutine$send$1(this, interfaceC35446e);
            }
        }
        Object obj = publisherCoroutine$send$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = publisherCoroutine$send$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            InterfaceC37214a interfaceC37214a = this.f137351c;
            publisherCoroutine$send$1.L$0 = this;
            publisherCoroutine$send$1.L$1 = t11;
            publisherCoroutine$send$1.label = 1;
            if (InterfaceC37214a.a.m153146b(interfaceC37214a, null, publisherCoroutine$send$1, 1, null) == objM143544l) {
                return objM143544l;
            }
            publisherCoroutine = this;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            t11 = (T) publisherCoroutine$send$1.L$1;
            publisherCoroutine = (PublisherCoroutine) publisherCoroutine$send$1.L$0;
            C35328a1.m140697n(obj);
        }
        Throwable thM152808n0 = publisherCoroutine.m152808n0(t11);
        if (thM152808n0 == null) {
            return C35487h2.f133515a;
        }
        throw thM152808n0;
    }

    @Override // kotlinx.coroutines.channels.InterfaceC36825s
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @InterfaceC36765z0(expression = "trySend(element).isSuccess", imports = {}))
    public boolean offer(T t11) {
        return InterfaceC36823q.a.m151611a(this, t11);
    }

    @Override // kotlinx.coroutines.AbstractC36777a
    public void onCancelled(@NotNull Throwable th2, boolean z11) {
        m152813u0(th2, z11);
    }

    @Override // kotlinx.coroutines.channels.InterfaceC36825s
    /* renamed from: r */
    public boolean mo151190r() {
        return !isActive();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: s0 */
    public final Object m152812s0(Object obj, Object obj2) throws Throwable {
        Throwable thM152808n0 = m152808n0(obj);
        if (thM152808n0 == null) {
            return this;
        }
        throw thM152808n0;
    }

    @Override // kotlinx.coroutines.channels.InterfaceC36825s
    /* renamed from: w */
    public boolean mo151191w(@Nullable Throwable th2) {
        return cancelCoroutine(th2);
    }

    /* renamed from: p0 */
    public static /* synthetic */ void m152806p0() {
    }

    @Override // kotlinx.coroutines.channels.InterfaceC36823q
    @NotNull
    /* renamed from: g */
    public InterfaceC36825s<T> mo151483g() {
        return this;
    }
}
