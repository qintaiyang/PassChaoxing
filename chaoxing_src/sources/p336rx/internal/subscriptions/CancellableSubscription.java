package p336rx.internal.subscriptions;

import f90.C5874c;
import java.util.concurrent.atomic.AtomicReference;
import p336rx.InterfaceC7141m;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6874m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class CancellableSubscription extends AtomicReference<InterfaceC6874m> implements InterfaceC7141m {
    private static final long serialVersionUID = 5718521705281392066L;

    public CancellableSubscription(InterfaceC6874m interfaceC6874m) {
        super(interfaceC6874m);
    }

    @Override // p336rx.InterfaceC7141m
    public boolean isUnsubscribed() {
        if (get() == null) {
            return true;
        }
        return false;
    }

    @Override // p336rx.InterfaceC7141m
    public void unsubscribe() {
        InterfaceC6874m andSet;
        if (get() != null && (andSet = getAndSet(null)) != null) {
            try {
                andSet.cancel();
            } catch (Exception e10) {
                C6847a.m22956e(e10);
                C5874c.m19755I(e10);
            }
        }
    }
}
