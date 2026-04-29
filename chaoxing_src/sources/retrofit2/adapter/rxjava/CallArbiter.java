package retrofit2.adapter.rxjava;

import f90.C33018f;
import java.util.concurrent.atomic.AtomicInteger;
import p933rx.AbstractC39923l;
import p933rx.InterfaceC39671g;
import p933rx.InterfaceC39924m;
import p933rx.exceptions.C39630a;
import p933rx.exceptions.CompositeException;
import p933rx.exceptions.OnCompletedFailedException;
import p933rx.exceptions.OnErrorFailedException;
import p933rx.exceptions.OnErrorNotImplementedException;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
final class CallArbiter<T> extends AtomicInteger implements InterfaceC39924m, InterfaceC39671g {
    private static final int STATE_HAS_RESPONSE = 2;
    private static final int STATE_REQUESTED = 1;
    private static final int STATE_TERMINATED = 3;
    private static final int STATE_WAITING = 0;
    private final InterfaceC39530d<T> call;
    private volatile C39533e0<T> response;
    private final AbstractC39923l<? super C39533e0<T>> subscriber;
    private volatile boolean unsubscribed;

    public CallArbiter(InterfaceC39530d<T> interfaceC39530d, AbstractC39923l<? super C39533e0<T>> abstractC39923l) {
        super(0);
        this.call = interfaceC39530d;
        this.subscriber = abstractC39923l;
    }

    public void emitError(Throwable th2) {
        set(3);
        if (isUnsubscribed()) {
            return;
        }
        try {
            this.subscriber.onError(th2);
        } catch (OnCompletedFailedException e11) {
            e = e11;
            C33018f.m134223c().m134227b().m134125a(e);
        } catch (OnErrorFailedException e12) {
            e = e12;
            C33018f.m134223c().m134227b().m134125a(e);
        } catch (OnErrorNotImplementedException e13) {
            e = e13;
            C33018f.m134223c().m134227b().m134125a(e);
        } catch (Throwable th3) {
            C39630a.m161402e(th3);
            C33018f.m134223c().m134227b().m134125a(new CompositeException(th2, th3));
        }
    }

    @Override // p933rx.InterfaceC39924m
    public void unsubscribe() {
        this.unsubscribed = true;
        this.call.cancel();
    }

    @Override // p933rx.InterfaceC39924m
    public boolean isUnsubscribed() {
        return this.unsubscribed;
    }

    @Override // p933rx.InterfaceC39671g
    public void request(long j11) {
        if (j11 == 0) {
            return;
        }
        while (true) {
            int i11 = get();
            if (i11 != 0) {
                if (i11 == 1) {
                    return;
                }
                if (i11 != 2) {
                    if (i11 == 3) {
                        return;
                    }
                    throw new IllegalStateException("Unknown state: " + i11);
                }
                if (compareAndSet(2, 3)) {
                    deliverResponse(this.response);
                    return;
                }
            } else if (compareAndSet(0, 1)) {
                return;
            }
        }
    }

    private void deliverResponse(C39533e0<T> c39533e0) {
        try {
            if (!isUnsubscribed()) {
                this.subscriber.onNext(c39533e0);
            }
            try {
                if (!isUnsubscribed()) {
                    this.subscriber.onCompleted();
                }
            } catch (OnCompletedFailedException e11) {
                e = e11;
                C33018f.m134223c().m134227b().m134125a(e);
            } catch (OnErrorFailedException e12) {
                e = e12;
                C33018f.m134223c().m134227b().m134125a(e);
            } catch (OnErrorNotImplementedException e13) {
                e = e13;
                C33018f.m134223c().m134227b().m134125a(e);
            } catch (Throwable th2) {
                C39630a.m161402e(th2);
                C33018f.m134223c().m134227b().m134125a(th2);
            }
        } catch (OnCompletedFailedException e14) {
            e = e14;
            C33018f.m134223c().m134227b().m134125a(e);
        } catch (OnErrorFailedException e15) {
            e = e15;
            C33018f.m134223c().m134227b().m134125a(e);
        } catch (OnErrorNotImplementedException e16) {
            e = e16;
            C33018f.m134223c().m134227b().m134125a(e);
        } catch (Throwable th3) {
            C39630a.m161402e(th3);
            try {
                this.subscriber.onError(th3);
            } catch (OnCompletedFailedException e17) {
                e = e17;
                C33018f.m134223c().m134227b().m134125a(e);
            } catch (OnErrorFailedException e18) {
                e = e18;
                C33018f.m134223c().m134227b().m134125a(e);
            } catch (OnErrorNotImplementedException e19) {
                e = e19;
                C33018f.m134223c().m134227b().m134125a(e);
            } catch (Throwable th4) {
                C39630a.m161402e(th4);
                C33018f.m134223c().m134227b().m134125a(new CompositeException(th3, th4));
            }
        }
    }

    public void emitResponse(C39533e0<T> c39533e0) {
        while (true) {
            int i11 = get();
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 != 2 && i11 != 3) {
                        throw new IllegalStateException("Unknown state: " + i11);
                    }
                    throw new AssertionError();
                }
                if (compareAndSet(1, 3)) {
                    deliverResponse(c39533e0);
                    return;
                }
            } else {
                this.response = c39533e0;
                if (compareAndSet(0, 2)) {
                    return;
                }
            }
        }
    }
}
