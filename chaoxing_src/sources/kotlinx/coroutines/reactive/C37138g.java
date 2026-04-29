package kotlinx.coroutines.reactive;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.C35487h2;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.channels.BufferedChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import p50.InterfaceC38939x;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Channel.kt\nkotlinx/coroutines/reactive/SubscriptionChannel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,111:1\n1#2:112\n*E\n"})
/* renamed from: kotlinx.coroutines.reactive.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37138g<T> extends BufferedChannel<T> implements Subscriber<T> {

    /* renamed from: n */
    @NotNull
    public static final AtomicReferenceFieldUpdater f137362n = AtomicReferenceFieldUpdater.newUpdater(C37138g.class, Object.class, "_subscription");

    /* renamed from: o */
    @NotNull
    public static final AtomicIntegerFieldUpdater f137363o = AtomicIntegerFieldUpdater.newUpdater(C37138g.class, "_requested");

    @InterfaceC38939x
    private volatile int _requested;

    @InterfaceC38939x
    @Nullable
    private volatile Object _subscription;

    /* renamed from: m */
    public final int f137364m;

    /* JADX WARN: Multi-variable type inference failed */
    public C37138g(int i11) {
        super(Integer.MAX_VALUE, null, 2, 0 == true ? 1 : 0);
        this.f137364m = i11;
        if (i11 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Invalid request size: " + i11).toString());
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        mo151191w(null);
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    /* renamed from: I0 */
    public void mo151253I0() {
        Subscription subscription = (Subscription) f137362n.getAndSet(this, null);
        if (subscription != null) {
            subscription.cancel();
        }
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    /* renamed from: P0 */
    public void mo151261P0() {
        f137363o.incrementAndGet(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0021, code lost:
    
        r2.request(r6.f137364m - r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0028, code lost:
    
        return;
     */
    @Override // kotlinx.coroutines.channels.BufferedChannel
    /* renamed from: Q0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo151263Q0() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f137363o;
        while (true) {
            int i11 = atomicIntegerFieldUpdater.get(this);
            Subscription subscription = (Subscription) f137362n.get(this);
            int i12 = i11 - 1;
            if (subscription != null && i12 < 0) {
                int i13 = this.f137364m;
                if (i11 == i13 || f137363o.compareAndSet(this, i11, i13)) {
                    break;
                }
            } else if (f137363o.compareAndSet(this, i11, i12)) {
                return;
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(T t11) {
        f137363o.decrementAndGet(this);
        mo151188e(t11);
    }

    @Override // org.reactivestreams.Subscriber
    public void onSubscribe(@NotNull Subscription subscription) {
        f137362n.set(this, subscription);
        while (!mo151190r()) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f137363o;
            int i11 = atomicIntegerFieldUpdater.get(this);
            int i12 = this.f137364m;
            if (i11 >= i12) {
                return;
            }
            if (atomicIntegerFieldUpdater.compareAndSet(this, i11, i12)) {
                subscription.request(this.f137364m - i11);
                return;
            }
        }
        subscription.cancel();
    }

    /* renamed from: G1 */
    public final void m152830G1(AtomicIntegerFieldUpdater atomicIntegerFieldUpdater, InterfaceC39210l<? super Integer, C35487h2> interfaceC39210l, Object obj) {
        while (true) {
            interfaceC39210l.invoke(Integer.valueOf(atomicIntegerFieldUpdater.get(obj)));
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(@NotNull Throwable th2) {
        mo151191w(th2);
    }
}
