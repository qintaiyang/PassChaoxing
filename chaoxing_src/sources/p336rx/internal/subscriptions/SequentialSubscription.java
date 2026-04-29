package p336rx.internal.subscriptions;

import java.util.concurrent.atomic.AtomicReference;
import p336rx.InterfaceC7141m;
import p336rx.subscriptions.C7167e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class SequentialSubscription extends AtomicReference<InterfaceC7141m> implements InterfaceC7141m {
    private static final long serialVersionUID = 995205034283130269L;

    public SequentialSubscription() {
    }

    public SequentialSubscription(InterfaceC7141m interfaceC7141m) {
        lazySet(interfaceC7141m);
    }

    public InterfaceC7141m current() {
        InterfaceC7141m interfaceC7141m = (InterfaceC7141m) super.get();
        if (interfaceC7141m == Unsubscribed.INSTANCE) {
            return C7167e.m23968e();
        }
        return interfaceC7141m;
    }

    @Override // p336rx.InterfaceC7141m
    public boolean isUnsubscribed() {
        if (get() == Unsubscribed.INSTANCE) {
            return true;
        }
        return false;
    }

    public boolean replace(InterfaceC7141m interfaceC7141m) {
        InterfaceC7141m interfaceC7141m2;
        do {
            interfaceC7141m2 = get();
            if (interfaceC7141m2 == Unsubscribed.INSTANCE) {
                if (interfaceC7141m != null) {
                    interfaceC7141m.unsubscribe();
                    return false;
                }
                return false;
            }
        } while (!compareAndSet(interfaceC7141m2, interfaceC7141m));
        return true;
    }

    public boolean replaceWeak(InterfaceC7141m interfaceC7141m) {
        InterfaceC7141m interfaceC7141m2 = get();
        Unsubscribed unsubscribed = Unsubscribed.INSTANCE;
        if (interfaceC7141m2 == unsubscribed) {
            if (interfaceC7141m != null) {
                interfaceC7141m.unsubscribe();
            }
            return false;
        }
        if (compareAndSet(interfaceC7141m2, interfaceC7141m) || get() != unsubscribed) {
            return true;
        }
        if (interfaceC7141m != null) {
            interfaceC7141m.unsubscribe();
        }
        return false;
    }

    @Override // p336rx.InterfaceC7141m
    public void unsubscribe() {
        InterfaceC7141m andSet;
        InterfaceC7141m interfaceC7141m = get();
        Unsubscribed unsubscribed = Unsubscribed.INSTANCE;
        if (interfaceC7141m != unsubscribed && (andSet = getAndSet(unsubscribed)) != null && andSet != unsubscribed) {
            andSet.unsubscribe();
        }
    }

    public boolean update(InterfaceC7141m interfaceC7141m) {
        InterfaceC7141m interfaceC7141m2;
        do {
            interfaceC7141m2 = get();
            if (interfaceC7141m2 == Unsubscribed.INSTANCE) {
                if (interfaceC7141m != null) {
                    interfaceC7141m.unsubscribe();
                    return false;
                }
                return false;
            }
        } while (!compareAndSet(interfaceC7141m2, interfaceC7141m));
        if (interfaceC7141m2 != null) {
            interfaceC7141m2.unsubscribe();
            return true;
        }
        return true;
    }

    public boolean updateWeak(InterfaceC7141m interfaceC7141m) {
        InterfaceC7141m interfaceC7141m2 = get();
        Unsubscribed unsubscribed = Unsubscribed.INSTANCE;
        if (interfaceC7141m2 == unsubscribed) {
            if (interfaceC7141m != null) {
                interfaceC7141m.unsubscribe();
            }
            return false;
        }
        if (compareAndSet(interfaceC7141m2, interfaceC7141m)) {
            return true;
        }
        InterfaceC7141m interfaceC7141m3 = get();
        if (interfaceC7141m != null) {
            interfaceC7141m.unsubscribe();
        }
        if (interfaceC7141m3 != unsubscribed) {
            return false;
        }
        return true;
    }
}
