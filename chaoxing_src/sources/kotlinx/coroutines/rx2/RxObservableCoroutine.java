package kotlinx.coroutines.rx2;

import io.reactivex.InterfaceC34334b0;
import io.reactivex.exceptions.UndeliverableException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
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
import p50.InterfaceC38939x;
import q50.InterfaceC39210l;
import q50.InterfaceC39215q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nRxObservable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RxObservable.kt\nkotlinx/coroutines/rx2/RxObservableCoroutine\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n*L\n1#1,221:1\n1#2:222\n163#3:223\n*S KotlinDebug\n*F\n+ 1 RxObservable.kt\nkotlinx/coroutines/rx2/RxObservableCoroutine\n*L\n169#1:223\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class RxObservableCoroutine<T> extends AbstractC36777a<C35487h2> implements InterfaceC36823q<T> {

    /* renamed from: c */
    @NotNull
    public static final AtomicIntegerFieldUpdater f137390c = AtomicIntegerFieldUpdater.newUpdater(RxObservableCoroutine.class, "_signal");

    @InterfaceC38939x
    private volatile int _signal;

    /* renamed from: a */
    @NotNull
    public final InterfaceC34334b0<T> f137391a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC37214a f137392b;

    public RxObservableCoroutine(@NotNull InterfaceC35450i interfaceC35450i, @NotNull InterfaceC34334b0<T> interfaceC34334b0) {
        super(interfaceC35450i, false, true);
        this.f137391a = interfaceC34334b0;
        this.f137392b = MutexKt.m153112b(false, 1, null);
    }

    /* renamed from: o0 */
    private final void m152882o0(Throwable th2, boolean z11) {
        try {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f137390c;
            if (atomicIntegerFieldUpdater.get(this) != -2) {
                atomicIntegerFieldUpdater.set(this, -2);
                Throwable th3 = th2 != null ? th2 : null;
                if (th3 == null) {
                    try {
                        this.f137391a.onComplete();
                    } catch (Exception e11) {
                        C37150b.m152899a(e11, getContext());
                    }
                } else if ((th3 instanceof UndeliverableException) && !z11) {
                    C37150b.m152899a(th2, getContext());
                } else if (th3 != getCancellationException() || !this.f137391a.isDisposed()) {
                    try {
                        this.f137391a.onError(th2);
                    } catch (Exception e12) {
                        C36585s.m149258a(th2, e12);
                        C37150b.m152899a(th2, getContext());
                    }
                }
            }
        } finally {
            InterfaceC37214a.a.m153148d(this.f137392b, null, 1, null);
        }
    }

    @Override // kotlinx.coroutines.AbstractC36777a
    /* renamed from: r0, reason: merged with bridge method [inline-methods] */
    public void onCompleted(@NotNull C35487h2 c35487h2) {
        m152886u0(null, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: s0 */
    public final Object m152884s0(Object obj, Object obj2) throws Throwable {
        C35645f0.m144274n(obj, "null cannot be cast to non-null type T of kotlinx.coroutines.rx2.RxObservableCoroutine");
        Throwable thM152881n0 = m152881n0(obj);
        if (thM152881n0 == null) {
            return this;
        }
        throw thM152881n0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t0 */
    public final void m152885t0(InterfaceC37204j<?> interfaceC37204j, Object obj) {
        if (InterfaceC37214a.a.m153147c(this.f137392b, null, 1, null)) {
            interfaceC37204j.mo153043g(C35487h2.f133515a);
        } else {
            C37084j.m152652f(this, null, null, new RxObservableCoroutine$registerSelectForSend$1(this, interfaceC37204j, null), 3, null);
        }
    }

    /* renamed from: u0 */
    private final void m152886u0(Throwable th2, boolean z11) {
        if (f137390c.compareAndSet(this, 0, -1) && InterfaceC37214a.a.m153147c(this.f137392b, null, 1, null)) {
            m152882o0(th2, z11);
        }
    }

    /* renamed from: v0 */
    private final void m152887v0() {
        InterfaceC37214a.a.m153148d(this.f137392b, null, 1, null);
        if (isActive() || !InterfaceC37214a.a.m153147c(this.f137392b, null, 1, null)) {
            return;
        }
        m152882o0(getCompletionCause(), getCompletionCauseHandled());
    }

    @Override // kotlinx.coroutines.channels.InterfaceC36825s
    @NotNull
    /* renamed from: c */
    public InterfaceC37201g<T, InterfaceC36825s<T>> mo151282c() {
        RxObservableCoroutine$onSend$1 rxObservableCoroutine$onSend$1 = RxObservableCoroutine$onSend$1.INSTANCE;
        C35645f0.m144274n(rxObservableCoroutine$onSend$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'select')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = 'param')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }");
        InterfaceC39215q interfaceC39215q = (InterfaceC39215q) C35679w0.m144486q(rxObservableCoroutine$onSend$1, 3);
        RxObservableCoroutine$onSend$2 rxObservableCoroutine$onSend$2 = RxObservableCoroutine$onSend$2.INSTANCE;
        C35645f0.m144274n(rxObservableCoroutine$onSend$2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'param')] kotlin.Any?, @[ParameterName(name = 'clauseResult')] kotlin.Any?, kotlin.Any?>{ kotlinx.coroutines.selects.SelectKt.ProcessResultFunction }");
        return new C37202h(this, interfaceC39215q, (InterfaceC39215q) C35679w0.m144486q(rxObservableCoroutine$onSend$2, 3), null, 8, null);
    }

    @Override // kotlinx.coroutines.channels.InterfaceC36825s
    @NotNull
    /* renamed from: e */
    public Object mo151188e(@NotNull T t11) {
        if (!InterfaceC37214a.a.m153147c(this.f137392b, null, 1, null)) {
            return C36816j.f136798b.m151518b();
        }
        Throwable thM152881n0 = m152881n0(t11);
        return thM152881n0 == null ? C36816j.f136798b.m151519c(C35487h2.f133515a) : C36816j.f136798b.m151517a(thM152881n0);
    }

    @Override // kotlinx.coroutines.channels.InterfaceC36825s
    @NotNull
    /* renamed from: q0, reason: merged with bridge method [inline-methods] */
    public Void mo151299m(@NotNull InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l) {
        throw new UnsupportedOperationException("RxObservableCoroutine doesn't support invokeOnClose");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.channels.InterfaceC36825s
    @Nullable
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object mo151192x(@NotNull T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        RxObservableCoroutine$send$1 rxObservableCoroutine$send$1;
        RxObservableCoroutine<T> rxObservableCoroutine;
        if (interfaceC35446e instanceof RxObservableCoroutine$send$1) {
            rxObservableCoroutine$send$1 = (RxObservableCoroutine$send$1) interfaceC35446e;
            int i11 = rxObservableCoroutine$send$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                rxObservableCoroutine$send$1.label = i11 - Integer.MIN_VALUE;
            } else {
                rxObservableCoroutine$send$1 = new RxObservableCoroutine$send$1(this, interfaceC35446e);
            }
        }
        Object obj = rxObservableCoroutine$send$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = rxObservableCoroutine$send$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            InterfaceC37214a interfaceC37214a = this.f137392b;
            rxObservableCoroutine$send$1.L$0 = this;
            rxObservableCoroutine$send$1.L$1 = t11;
            rxObservableCoroutine$send$1.label = 1;
            if (InterfaceC37214a.a.m153146b(interfaceC37214a, null, rxObservableCoroutine$send$1, 1, null) == objM143544l) {
                return objM143544l;
            }
            rxObservableCoroutine = this;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            t11 = (T) rxObservableCoroutine$send$1.L$1;
            rxObservableCoroutine = (RxObservableCoroutine) rxObservableCoroutine$send$1.L$0;
            C35328a1.m140697n(obj);
        }
        Throwable thM152881n0 = rxObservableCoroutine.m152881n0(t11);
        if (thM152881n0 == null) {
            return C35487h2.f133515a;
        }
        throw thM152881n0;
    }

    /* renamed from: n0 */
    private final Throwable m152881n0(T t11) {
        if (!isActive()) {
            m152882o0(getCompletionCause(), getCompletionCauseHandled());
            return getCancellationException();
        }
        try {
            this.f137391a.onNext(t11);
            m152887v0();
            return null;
        } catch (Throwable th2) {
            UndeliverableException undeliverableException = new UndeliverableException(th2);
            boolean zMo151191w = mo151191w(undeliverableException);
            m152887v0();
            if (!zMo151191w) {
                C37150b.m152899a(undeliverableException, getContext());
                return getCancellationException();
            }
            return undeliverableException;
        }
    }

    @Override // kotlinx.coroutines.channels.InterfaceC36825s
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @InterfaceC36765z0(expression = "trySend(element).isSuccess", imports = {}))
    public boolean offer(@NotNull T t11) {
        return InterfaceC36823q.a.m151611a(this, t11);
    }

    @Override // kotlinx.coroutines.AbstractC36777a
    public void onCancelled(@NotNull Throwable th2, boolean z11) {
        m152886u0(th2, z11);
    }

    @Override // kotlinx.coroutines.channels.InterfaceC36825s
    /* renamed from: r */
    public boolean mo151190r() {
        return !isActive();
    }

    @Override // kotlinx.coroutines.channels.InterfaceC36825s
    /* renamed from: w */
    public boolean mo151191w(@Nullable Throwable th2) {
        return cancelCoroutine(th2);
    }

    /* renamed from: p0 */
    public static /* synthetic */ void m152883p0() {
    }

    @Override // kotlinx.coroutines.channels.InterfaceC36823q
    @NotNull
    /* renamed from: g */
    public InterfaceC36825s<T> mo151483g() {
        return this;
    }
}
