package e90;

import f90.C33015c;
import f90.C33018f;
import java.util.Arrays;
import p933rx.AbstractC39923l;
import p933rx.exceptions.C39630a;
import p933rx.exceptions.CompositeException;
import p933rx.exceptions.OnCompletedFailedException;
import p933rx.exceptions.OnErrorFailedException;
import p933rx.exceptions.OnErrorNotImplementedException;
import p933rx.exceptions.UnsubscribeFailedException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e90.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C32789e<T> extends AbstractC39923l<T> {

    /* renamed from: f */
    public final AbstractC39923l<? super T> f126392f;

    /* renamed from: g */
    public boolean f126393g;

    /* renamed from: K */
    public AbstractC39923l<? super T> m133284K() {
        return this.f126392f;
    }

    @Override // p933rx.InterfaceC39631f
    public void onCompleted() {
        UnsubscribeFailedException unsubscribeFailedException;
        if (this.f126393g) {
            return;
        }
        this.f126393g = true;
        try {
            this.f126392f.onCompleted();
            try {
                unsubscribe();
            } finally {
            }
        } catch (Throwable th2) {
            try {
                C39630a.m161402e(th2);
                C33015c.m134136I(th2);
                throw new OnCompletedFailedException(th2.getMessage(), th2);
            } catch (Throwable th3) {
                try {
                    unsubscribe();
                    throw th3;
                } finally {
                }
            }
        }
    }

    @Override // p933rx.InterfaceC39631f
    public void onNext(T t11) {
        try {
            if (this.f126393g) {
                return;
            }
            this.f126392f.onNext(t11);
        } catch (Throwable th2) {
            C39630a.m161403f(th2, this);
        }
    }

    public C32789e(AbstractC39923l<? super T> abstractC39923l) {
        super(abstractC39923l);
        this.f126392f = abstractC39923l;
    }

    /* renamed from: J */
    public void m133283J(Throwable th2) {
        C33018f.m134223c().m134227b().m134125a(th2);
        try {
            this.f126392f.onError(th2);
            try {
                unsubscribe();
            } catch (Throwable th3) {
                C33015c.m134136I(th3);
                throw new OnErrorFailedException(th3);
            }
        } catch (OnErrorNotImplementedException e11) {
            try {
                unsubscribe();
                throw e11;
            } catch (Throwable th4) {
                C33015c.m134136I(th4);
                throw new OnErrorNotImplementedException("Observer.onError not implemented and error while unsubscribing.", new CompositeException(Arrays.asList(th2, th4)));
            }
        } catch (Throwable th5) {
            C33015c.m134136I(th5);
            try {
                unsubscribe();
                throw new OnErrorFailedException("Error occurred when trying to propagate error to Observer.onError", new CompositeException(Arrays.asList(th2, th5)));
            } catch (Throwable th6) {
                C33015c.m134136I(th6);
                throw new OnErrorFailedException("Error occurred when trying to propagate error to Observer.onError and during unsubscription.", new CompositeException(Arrays.asList(th2, th5, th6)));
            }
        }
    }

    @Override // p933rx.InterfaceC39631f
    public void onError(Throwable th2) {
        C39630a.m161402e(th2);
        if (!this.f126393g) {
            this.f126393g = true;
            m133283J(th2);
        }
    }
}
