package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34829n;
import io.reactivex.exceptions.C34348a;
import org.reactivestreams.Subscriber;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.o0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34529o0<R, T> extends AbstractC34488a<T, R> {

    /* renamed from: b */
    public final InterfaceC34829n<? extends R, ? super T> f130581b;

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super R> subscriber) {
        try {
            Subscriber<? super Object> subscriberM138507a = this.f130581b.m138507a(subscriber);
            if (subscriberM138507a != null) {
                this.f130373a.subscribe(subscriberM138507a);
                return;
            }
            throw new NullPointerException("Operator " + this.f130581b + " returned a null Subscriber");
        } catch (NullPointerException e11) {
            throw e11;
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            C41128a.m166350Y(th2);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th2);
            throw nullPointerException;
        }
    }

    public C34529o0(AbstractC34821j<T> abstractC34821j, InterfaceC34829n<? extends R, ? super T> interfaceC34829n) {
        super(abstractC34821j);
        this.f130581b = interfaceC34829n;
    }
}
