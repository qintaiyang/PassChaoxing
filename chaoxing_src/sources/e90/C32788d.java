package e90;

import f90.C33015c;
import p933rx.InterfaceC39624d;
import p933rx.InterfaceC39924m;
import p933rx.exceptions.C39630a;
import p933rx.exceptions.CompositeException;
import p933rx.exceptions.OnCompletedFailedException;
import p933rx.exceptions.OnErrorFailedException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e90.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C32788d implements InterfaceC39624d, InterfaceC39924m {

    /* renamed from: a */
    public final InterfaceC39624d f126389a;

    /* renamed from: b */
    public InterfaceC39924m f126390b;

    /* renamed from: c */
    public boolean f126391c;

    @Override // p933rx.InterfaceC39924m
    public boolean isUnsubscribed() {
        return this.f126391c || this.f126390b.isUnsubscribed();
    }

    @Override // p933rx.InterfaceC39624d
    public void onCompleted() {
        if (this.f126391c) {
            return;
        }
        this.f126391c = true;
        try {
            this.f126389a.onCompleted();
        } catch (Throwable th2) {
            C39630a.m161402e(th2);
            throw new OnCompletedFailedException(th2);
        }
    }

    @Override // p933rx.InterfaceC39624d
    public void onError(Throwable th2) {
        if (this.f126391c) {
            C33015c.m134136I(th2);
            return;
        }
        this.f126391c = true;
        try {
            this.f126389a.onError(th2);
        } catch (Throwable th3) {
            C39630a.m161402e(th3);
            throw new OnErrorFailedException(new CompositeException(th2, th3));
        }
    }

    @Override // p933rx.InterfaceC39624d
    public void onSubscribe(InterfaceC39924m interfaceC39924m) {
        this.f126390b = interfaceC39924m;
        try {
            this.f126389a.onSubscribe(this);
        } catch (Throwable th2) {
            C39630a.m161402e(th2);
            interfaceC39924m.unsubscribe();
            onError(th2);
        }
    }

    @Override // p933rx.InterfaceC39924m
    public void unsubscribe() {
        this.f126390b.unsubscribe();
    }

    public C32788d(InterfaceC39624d interfaceC39624d) {
        this.f126389a = interfaceC39624d;
    }
}
