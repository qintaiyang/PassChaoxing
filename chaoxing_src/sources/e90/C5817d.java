package e90;

import f90.C5874c;
import p336rx.InterfaceC6841d;
import p336rx.InterfaceC7141m;
import p336rx.exceptions.C6847a;
import p336rx.exceptions.CompositeException;
import p336rx.exceptions.OnCompletedFailedException;
import p336rx.exceptions.OnErrorFailedException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e90.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C5817d implements InterfaceC6841d, InterfaceC7141m {

    /* renamed from: a */
    public final InterfaceC6841d f18248a;

    /* renamed from: b */
    public InterfaceC7141m f18249b;

    /* renamed from: c */
    public boolean f18250c;

    @Override // p336rx.InterfaceC7141m
    public boolean isUnsubscribed() {
        return this.f18250c || this.f18249b.isUnsubscribed();
    }

    @Override // p336rx.InterfaceC6841d
    public void onCompleted() {
        if (this.f18250c) {
            return;
        }
        this.f18250c = true;
        try {
            this.f18248a.onCompleted();
        } catch (Throwable th) {
            C6847a.m22956e(th);
            throw new OnCompletedFailedException(th);
        }
    }

    @Override // p336rx.InterfaceC6841d
    public void onError(Throwable th) {
        if (this.f18250c) {
            C5874c.m19755I(th);
            return;
        }
        this.f18250c = true;
        try {
            this.f18248a.onError(th);
        } catch (Throwable th2) {
            C6847a.m22956e(th2);
            throw new OnErrorFailedException(new CompositeException(th, th2));
        }
    }

    @Override // p336rx.InterfaceC6841d
    public void onSubscribe(InterfaceC7141m interfaceC7141m) {
        this.f18249b = interfaceC7141m;
        try {
            this.f18248a.onSubscribe(this);
        } catch (Throwable th) {
            C6847a.m22956e(th);
            interfaceC7141m.unsubscribe();
            onError(th);
        }
    }

    @Override // p336rx.InterfaceC7141m
    public void unsubscribe() {
        this.f18249b.unsubscribe();
    }

    public C5817d(InterfaceC6841d interfaceC6841d) {
        this.f18248a = interfaceC6841d;
    }
}
