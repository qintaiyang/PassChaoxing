package p933rx.internal.subscriptions;

import f90.C33015c;
import java.util.concurrent.atomic.AtomicReference;
import p933rx.InterfaceC39924m;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39657m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class CancellableSubscription extends AtomicReference<InterfaceC39657m> implements InterfaceC39924m {
    private static final long serialVersionUID = 5718521705281392066L;

    public CancellableSubscription(InterfaceC39657m interfaceC39657m) {
        super(interfaceC39657m);
    }

    @Override // p933rx.InterfaceC39924m
    public boolean isUnsubscribed() {
        if (get() == null) {
            return true;
        }
        return false;
    }

    @Override // p933rx.InterfaceC39924m
    public void unsubscribe() {
        InterfaceC39657m andSet;
        if (get() != null && (andSet = getAndSet(null)) != null) {
            try {
                andSet.cancel();
            } catch (Exception e11) {
                C39630a.m161402e(e11);
                C33015c.m134136I(e11);
            }
        }
    }
}
