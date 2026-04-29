package p933rx.internal.subscriptions;

import java.util.concurrent.atomic.AtomicReference;
import p933rx.InterfaceC39924m;
import p933rx.subscriptions.C39950e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class SequentialSubscription extends AtomicReference<InterfaceC39924m> implements InterfaceC39924m {
    private static final long serialVersionUID = 995205034283130269L;

    public SequentialSubscription() {
    }

    public SequentialSubscription(InterfaceC39924m interfaceC39924m) {
        lazySet(interfaceC39924m);
    }

    public InterfaceC39924m current() {
        InterfaceC39924m interfaceC39924m = (InterfaceC39924m) super.get();
        if (interfaceC39924m == Unsubscribed.INSTANCE) {
            return C39950e.m162414e();
        }
        return interfaceC39924m;
    }

    @Override // p933rx.InterfaceC39924m
    public boolean isUnsubscribed() {
        if (get() == Unsubscribed.INSTANCE) {
            return true;
        }
        return false;
    }

    public boolean replace(InterfaceC39924m interfaceC39924m) {
        InterfaceC39924m interfaceC39924m2;
        do {
            interfaceC39924m2 = get();
            if (interfaceC39924m2 == Unsubscribed.INSTANCE) {
                if (interfaceC39924m != null) {
                    interfaceC39924m.unsubscribe();
                    return false;
                }
                return false;
            }
        } while (!compareAndSet(interfaceC39924m2, interfaceC39924m));
        return true;
    }

    public boolean replaceWeak(InterfaceC39924m interfaceC39924m) {
        InterfaceC39924m interfaceC39924m2 = get();
        Unsubscribed unsubscribed = Unsubscribed.INSTANCE;
        if (interfaceC39924m2 == unsubscribed) {
            if (interfaceC39924m != null) {
                interfaceC39924m.unsubscribe();
            }
            return false;
        }
        if (compareAndSet(interfaceC39924m2, interfaceC39924m) || get() != unsubscribed) {
            return true;
        }
        if (interfaceC39924m != null) {
            interfaceC39924m.unsubscribe();
        }
        return false;
    }

    @Override // p933rx.InterfaceC39924m
    public void unsubscribe() {
        InterfaceC39924m andSet;
        InterfaceC39924m interfaceC39924m = get();
        Unsubscribed unsubscribed = Unsubscribed.INSTANCE;
        if (interfaceC39924m != unsubscribed && (andSet = getAndSet(unsubscribed)) != null && andSet != unsubscribed) {
            andSet.unsubscribe();
        }
    }

    public boolean update(InterfaceC39924m interfaceC39924m) {
        InterfaceC39924m interfaceC39924m2;
        do {
            interfaceC39924m2 = get();
            if (interfaceC39924m2 == Unsubscribed.INSTANCE) {
                if (interfaceC39924m != null) {
                    interfaceC39924m.unsubscribe();
                    return false;
                }
                return false;
            }
        } while (!compareAndSet(interfaceC39924m2, interfaceC39924m));
        if (interfaceC39924m2 != null) {
            interfaceC39924m2.unsubscribe();
            return true;
        }
        return true;
    }

    public boolean updateWeak(InterfaceC39924m interfaceC39924m) {
        InterfaceC39924m interfaceC39924m2 = get();
        Unsubscribed unsubscribed = Unsubscribed.INSTANCE;
        if (interfaceC39924m2 == unsubscribed) {
            if (interfaceC39924m != null) {
                interfaceC39924m.unsubscribe();
            }
            return false;
        }
        if (compareAndSet(interfaceC39924m2, interfaceC39924m)) {
            return true;
        }
        InterfaceC39924m interfaceC39924m3 = get();
        if (interfaceC39924m != null) {
            interfaceC39924m.unsubscribe();
        }
        if (interfaceC39924m3 != unsubscribed) {
            return false;
        }
        return true;
    }
}
