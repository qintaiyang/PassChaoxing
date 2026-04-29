package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC34860q;
import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.disposables.C34339a;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.atomic.AtomicBoolean;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.maybe.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34567b<T> extends AbstractC34860q<T> {

    /* renamed from: a */
    public final InterfaceC34879w<? extends T>[] f130778a;

    /* renamed from: b */
    public final Iterable<? extends InterfaceC34879w<? extends T>> f130779b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.maybe.b$a */
    public static final class a<T> implements InterfaceC34876t<T> {

        /* renamed from: a */
        public final InterfaceC34876t<? super T> f130780a;

        /* renamed from: b */
        public final AtomicBoolean f130781b;

        /* renamed from: c */
        public final C34339a f130782c;

        /* renamed from: d */
        public InterfaceC34340b f130783d;

        @Override // io.reactivex.InterfaceC34876t
        public void onComplete() {
            if (this.f130781b.compareAndSet(false, true)) {
                this.f130782c.mo137939b(this.f130783d);
                this.f130782c.dispose();
                this.f130780a.onComplete();
            }
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onError(Throwable th2) {
            if (!this.f130781b.compareAndSet(false, true)) {
                C41128a.m166350Y(th2);
                return;
            }
            this.f130782c.mo137939b(this.f130783d);
            this.f130782c.dispose();
            this.f130780a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            this.f130783d = interfaceC34340b;
            this.f130782c.mo137940c(interfaceC34340b);
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSuccess(T t11) {
            if (this.f130781b.compareAndSet(false, true)) {
                this.f130782c.mo137939b(this.f130783d);
                this.f130782c.dispose();
                this.f130780a.onSuccess(t11);
            }
        }

        public a(InterfaceC34876t<? super T> interfaceC34876t, C34339a c34339a, AtomicBoolean atomicBoolean) {
            this.f130780a = interfaceC34876t;
            this.f130782c = c34339a;
            this.f130781b = atomicBoolean;
        }
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super T> interfaceC34876t) {
        int length;
        InterfaceC34879w<? extends T>[] interfaceC34879wArr = this.f130778a;
        if (interfaceC34879wArr == null) {
            interfaceC34879wArr = new InterfaceC34879w[8];
            try {
                length = 0;
                for (InterfaceC34879w<? extends T> interfaceC34879w : this.f130779b) {
                    if (interfaceC34879w == null) {
                        EmptyDisposable.error(new NullPointerException("One of the sources is null"), interfaceC34876t);
                        return;
                    }
                    if (length == interfaceC34879wArr.length) {
                        InterfaceC34879w<? extends T>[] interfaceC34879wArr2 = new InterfaceC34879w[(length >> 2) + length];
                        System.arraycopy(interfaceC34879wArr, 0, interfaceC34879wArr2, 0, length);
                        interfaceC34879wArr = interfaceC34879wArr2;
                    }
                    int i11 = length + 1;
                    interfaceC34879wArr[length] = interfaceC34879w;
                    length = i11;
                }
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                EmptyDisposable.error(th2, interfaceC34876t);
                return;
            }
        } else {
            length = interfaceC34879wArr.length;
        }
        C34339a c34339a = new C34339a();
        interfaceC34876t.onSubscribe(c34339a);
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        for (int i12 = 0; i12 < length; i12++) {
            InterfaceC34879w<? extends T> interfaceC34879w2 = interfaceC34879wArr[i12];
            if (c34339a.isDisposed()) {
                return;
            }
            if (interfaceC34879w2 == null) {
                c34339a.dispose();
                NullPointerException nullPointerException = new NullPointerException("One of the MaybeSources is null");
                if (atomicBoolean.compareAndSet(false, true)) {
                    interfaceC34876t.onError(nullPointerException);
                    return;
                } else {
                    C41128a.m166350Y(nullPointerException);
                    return;
                }
            }
            interfaceC34879w2.subscribe(new a(interfaceC34876t, c34339a, atomicBoolean));
        }
        if (length == 0) {
            interfaceC34876t.onComplete();
        }
    }

    public C34567b(InterfaceC34879w<? extends T>[] interfaceC34879wArr, Iterable<? extends InterfaceC34879w<? extends T>> iterable) {
        this.f130778a = interfaceC34879wArr;
        this.f130779b = iterable;
    }
}
