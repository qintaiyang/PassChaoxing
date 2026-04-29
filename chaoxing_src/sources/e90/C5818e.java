package e90;

import f90.C5874c;
import f90.C5877f;
import java.util.Arrays;
import p336rx.AbstractC7140l;
import p336rx.exceptions.C6847a;
import p336rx.exceptions.CompositeException;
import p336rx.exceptions.OnCompletedFailedException;
import p336rx.exceptions.OnErrorFailedException;
import p336rx.exceptions.OnErrorNotImplementedException;
import p336rx.exceptions.UnsubscribeFailedException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e90.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C5818e<T> extends AbstractC7140l<T> {

    /* renamed from: f */
    public final AbstractC7140l<? super T> f18251f;

    /* renamed from: g */
    public boolean f18252g;

    /* renamed from: K */
    public AbstractC7140l<? super T> m19597K() {
        return this.f18251f;
    }

    @Override // p336rx.InterfaceC6848f
    public void onCompleted() {
        UnsubscribeFailedException unsubscribeFailedException;
        if (this.f18252g) {
            return;
        }
        this.f18252g = true;
        try {
            this.f18251f.onCompleted();
            try {
                unsubscribe();
            } finally {
            }
        } catch (Throwable th) {
            try {
                C6847a.m22956e(th);
                C5874c.m19755I(th);
                throw new OnCompletedFailedException(th.getMessage(), th);
            } catch (Throwable th2) {
                try {
                    unsubscribe();
                    throw th2;
                } finally {
                }
            }
        }
    }

    @Override // p336rx.InterfaceC6848f
    public void onNext(T t9) {
        try {
            if (this.f18252g) {
                return;
            }
            this.f18251f.onNext(t9);
        } catch (Throwable th) {
            C6847a.m22957f(th, this);
        }
    }

    public C5818e(AbstractC7140l<? super T> abstractC7140l) {
        super(abstractC7140l);
        this.f18251f = abstractC7140l;
    }

    /* renamed from: J */
    public void m19596J(Throwable th) {
        C5877f.m19842c().m19846b().m19744a(th);
        try {
            this.f18251f.onError(th);
            try {
                unsubscribe();
            } catch (Throwable th2) {
                C5874c.m19755I(th2);
                throw new OnErrorFailedException(th2);
            }
        } catch (OnErrorNotImplementedException e10) {
            try {
                unsubscribe();
                throw e10;
            } catch (Throwable th3) {
                C5874c.m19755I(th3);
                throw new OnErrorNotImplementedException("Observer.onError not implemented and error while unsubscribing.", new CompositeException(Arrays.asList(th, th3)));
            }
        } catch (Throwable th4) {
            C5874c.m19755I(th4);
            try {
                unsubscribe();
                throw new OnErrorFailedException("Error occurred when trying to propagate error to Observer.onError", new CompositeException(Arrays.asList(th, th4)));
            } catch (Throwable th5) {
                C5874c.m19755I(th5);
                throw new OnErrorFailedException("Error occurred when trying to propagate error to Observer.onError and during unsubscription.", new CompositeException(Arrays.asList(th, th4, th5)));
            }
        }
    }

    @Override // p336rx.InterfaceC6848f
    public void onError(Throwable th) {
        C6847a.m22956e(th);
        if (!this.f18252g) {
            this.f18252g = true;
            m19596J(th);
        }
    }
}
