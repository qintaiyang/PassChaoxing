package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC34329a;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34351g;
import io.reactivex.disposables.C34339a;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.atomic.AtomicBoolean;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.completable.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34412a extends AbstractC34329a {

    /* renamed from: a */
    public final InterfaceC34351g[] f129975a;

    /* renamed from: b */
    public final Iterable<? extends InterfaceC34351g> f129976b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.completable.a$a */
    public static final class a implements InterfaceC34337d {

        /* renamed from: a */
        public final AtomicBoolean f129977a;

        /* renamed from: b */
        public final C34339a f129978b;

        /* renamed from: c */
        public final InterfaceC34337d f129979c;

        /* renamed from: d */
        public InterfaceC34340b f129980d;

        @Override // io.reactivex.InterfaceC34337d
        public void onComplete() {
            if (this.f129977a.compareAndSet(false, true)) {
                this.f129978b.mo137939b(this.f129980d);
                this.f129978b.dispose();
                this.f129979c.onComplete();
            }
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onError(Throwable th2) {
            if (!this.f129977a.compareAndSet(false, true)) {
                C41128a.m166350Y(th2);
                return;
            }
            this.f129978b.mo137939b(this.f129980d);
            this.f129978b.dispose();
            this.f129979c.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            this.f129980d = interfaceC34340b;
            this.f129978b.mo137940c(interfaceC34340b);
        }

        public a(AtomicBoolean atomicBoolean, C34339a c34339a, InterfaceC34337d interfaceC34337d) {
            this.f129977a = atomicBoolean;
            this.f129978b = c34339a;
            this.f129979c = interfaceC34337d;
        }
    }

    @Override // io.reactivex.AbstractC34329a
    /* renamed from: I0 */
    public void mo137877I0(InterfaceC34337d interfaceC34337d) {
        int length;
        InterfaceC34351g[] interfaceC34351gArr = this.f129975a;
        if (interfaceC34351gArr == null) {
            interfaceC34351gArr = new InterfaceC34351g[8];
            try {
                length = 0;
                for (InterfaceC34351g interfaceC34351g : this.f129976b) {
                    if (interfaceC34351g == null) {
                        EmptyDisposable.error(new NullPointerException("One of the sources is null"), interfaceC34337d);
                        return;
                    }
                    if (length == interfaceC34351gArr.length) {
                        InterfaceC34351g[] interfaceC34351gArr2 = new InterfaceC34351g[(length >> 2) + length];
                        System.arraycopy(interfaceC34351gArr, 0, interfaceC34351gArr2, 0, length);
                        interfaceC34351gArr = interfaceC34351gArr2;
                    }
                    int i11 = length + 1;
                    interfaceC34351gArr[length] = interfaceC34351g;
                    length = i11;
                }
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                EmptyDisposable.error(th2, interfaceC34337d);
                return;
            }
        } else {
            length = interfaceC34351gArr.length;
        }
        C34339a c34339a = new C34339a();
        interfaceC34337d.onSubscribe(c34339a);
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        for (int i12 = 0; i12 < length; i12++) {
            InterfaceC34351g interfaceC34351g2 = interfaceC34351gArr[i12];
            if (c34339a.isDisposed()) {
                return;
            }
            if (interfaceC34351g2 == null) {
                Throwable nullPointerException = new NullPointerException("One of the sources is null");
                if (!atomicBoolean.compareAndSet(false, true)) {
                    C41128a.m166350Y(nullPointerException);
                    return;
                } else {
                    c34339a.dispose();
                    interfaceC34337d.onError(nullPointerException);
                    return;
                }
            }
            interfaceC34351g2.mo137903d(new a(atomicBoolean, c34339a, interfaceC34337d));
        }
        if (length == 0) {
            interfaceC34337d.onComplete();
        }
    }

    public C34412a(InterfaceC34351g[] interfaceC34351gArr, Iterable<? extends InterfaceC34351g> iterable) {
        this.f129975a = interfaceC34351gArr;
        this.f129976b = iterable;
    }
}
