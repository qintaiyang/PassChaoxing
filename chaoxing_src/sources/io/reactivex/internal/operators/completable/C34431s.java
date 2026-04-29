package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC34329a;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34351g;
import io.reactivex.disposables.C34339a;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.completable.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34431s extends AbstractC34329a {

    /* renamed from: a */
    public final InterfaceC34351g[] f130016a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.completable.s$a */
    public static final class a implements InterfaceC34337d {

        /* renamed from: a */
        public final InterfaceC34337d f130017a;

        /* renamed from: b */
        public final C34339a f130018b;

        /* renamed from: c */
        public final AtomicThrowable f130019c;

        /* renamed from: d */
        public final AtomicInteger f130020d;

        /* renamed from: a */
        public void m138186a() {
            if (this.f130020d.decrementAndGet() == 0) {
                Throwable thTerminate = this.f130019c.terminate();
                if (thTerminate == null) {
                    this.f130017a.onComplete();
                } else {
                    this.f130017a.onError(thTerminate);
                }
            }
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onError(Throwable th2) {
            if (this.f130019c.addThrowable(th2)) {
                m138186a();
            } else {
                C41128a.m166350Y(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            this.f130018b.mo137940c(interfaceC34340b);
        }

        public a(InterfaceC34337d interfaceC34337d, C34339a c34339a, AtomicThrowable atomicThrowable, AtomicInteger atomicInteger) {
            this.f130017a = interfaceC34337d;
            this.f130018b = c34339a;
            this.f130019c = atomicThrowable;
            this.f130020d = atomicInteger;
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onComplete() {
            m138186a();
        }
    }

    @Override // io.reactivex.AbstractC34329a
    /* renamed from: I0 */
    public void mo137877I0(InterfaceC34337d interfaceC34337d) {
        C34339a c34339a = new C34339a();
        AtomicInteger atomicInteger = new AtomicInteger(this.f130016a.length + 1);
        AtomicThrowable atomicThrowable = new AtomicThrowable();
        interfaceC34337d.onSubscribe(c34339a);
        for (InterfaceC34351g interfaceC34351g : this.f130016a) {
            if (c34339a.isDisposed()) {
                return;
            }
            if (interfaceC34351g == null) {
                atomicThrowable.addThrowable(new NullPointerException("A completable source is null"));
                atomicInteger.decrementAndGet();
            } else {
                interfaceC34351g.mo137903d(new a(interfaceC34337d, c34339a, atomicThrowable, atomicInteger));
            }
        }
        if (atomicInteger.decrementAndGet() == 0) {
            Throwable thTerminate = atomicThrowable.terminate();
            if (thTerminate == null) {
                interfaceC34337d.onComplete();
            } else {
                interfaceC34337d.onError(thTerminate);
            }
        }
    }

    public C34431s(InterfaceC34351g[] interfaceC34351gArr) {
        this.f130016a = interfaceC34351gArr;
    }
}
