package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC34329a;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34351g;
import io.reactivex.disposables.C34339a;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.operators.completable.C34431s;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.completable.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34432t extends AbstractC34329a {

    /* renamed from: a */
    public final Iterable<? extends InterfaceC34351g> f130021a;

    @Override // io.reactivex.AbstractC34329a
    /* renamed from: I0 */
    public void mo137877I0(InterfaceC34337d interfaceC34337d) {
        C34339a c34339a = new C34339a();
        interfaceC34337d.onSubscribe(c34339a);
        try {
            Iterator it = (Iterator) C34394a.m138170g(this.f130021a.iterator(), "The source iterator returned is null");
            AtomicInteger atomicInteger = new AtomicInteger(1);
            AtomicThrowable atomicThrowable = new AtomicThrowable();
            while (!c34339a.isDisposed()) {
                try {
                    if (it.hasNext()) {
                        if (c34339a.isDisposed()) {
                            return;
                        }
                        try {
                            InterfaceC34351g interfaceC34351g = (InterfaceC34351g) C34394a.m138170g(it.next(), "The iterator returned a null CompletableSource");
                            if (c34339a.isDisposed()) {
                                return;
                            }
                            atomicInteger.getAndIncrement();
                            interfaceC34351g.mo137903d(new C34431s.a(interfaceC34337d, c34339a, atomicThrowable, atomicInteger));
                        } catch (Throwable th2) {
                            C34348a.m137958b(th2);
                            atomicThrowable.addThrowable(th2);
                        }
                    }
                } catch (Throwable th3) {
                    C34348a.m137958b(th3);
                    atomicThrowable.addThrowable(th3);
                }
                if (atomicInteger.decrementAndGet() == 0) {
                    Throwable thTerminate = atomicThrowable.terminate();
                    if (thTerminate == null) {
                        interfaceC34337d.onComplete();
                        return;
                    } else {
                        interfaceC34337d.onError(thTerminate);
                        return;
                    }
                }
                return;
            }
        } catch (Throwable th4) {
            C34348a.m137958b(th4);
            interfaceC34337d.onError(th4);
        }
    }

    public C34432t(Iterable<? extends InterfaceC34351g> iterable) {
        this.f130021a = iterable;
    }
}
