package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34832o0;
import io.reactivex.disposables.C34339a;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.atomic.AtomicBoolean;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.single.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34746a<T> extends AbstractC34356i0<T> {

    /* renamed from: a */
    public final InterfaceC34832o0<? extends T>[] f131804a;

    /* renamed from: b */
    public final Iterable<? extends InterfaceC34832o0<? extends T>> f131805b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.single.a$a */
    public static final class a<T> implements InterfaceC34826l0<T> {

        /* renamed from: a */
        public final C34339a f131806a;

        /* renamed from: b */
        public final InterfaceC34826l0<? super T> f131807b;

        /* renamed from: c */
        public final AtomicBoolean f131808c;

        /* renamed from: d */
        public InterfaceC34340b f131809d;

        @Override // io.reactivex.InterfaceC34826l0
        public void onError(Throwable th2) {
            if (!this.f131808c.compareAndSet(false, true)) {
                C41128a.m166350Y(th2);
                return;
            }
            this.f131806a.mo137939b(this.f131809d);
            this.f131806a.dispose();
            this.f131807b.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            this.f131809d = interfaceC34340b;
            this.f131806a.mo137940c(interfaceC34340b);
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSuccess(T t11) {
            if (this.f131808c.compareAndSet(false, true)) {
                this.f131806a.mo137939b(this.f131809d);
                this.f131806a.dispose();
                this.f131807b.onSuccess(t11);
            }
        }

        public a(InterfaceC34826l0<? super T> interfaceC34826l0, C34339a c34339a, AtomicBoolean atomicBoolean) {
            this.f131807b = interfaceC34826l0;
            this.f131806a = c34339a;
            this.f131808c = atomicBoolean;
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super T> interfaceC34826l0) {
        int length;
        InterfaceC34832o0<? extends T>[] interfaceC34832o0Arr = this.f131804a;
        if (interfaceC34832o0Arr == null) {
            interfaceC34832o0Arr = new InterfaceC34832o0[8];
            try {
                length = 0;
                for (InterfaceC34832o0<? extends T> interfaceC34832o0 : this.f131805b) {
                    if (interfaceC34832o0 == null) {
                        EmptyDisposable.error(new NullPointerException("One of the sources is null"), interfaceC34826l0);
                        return;
                    }
                    if (length == interfaceC34832o0Arr.length) {
                        InterfaceC34832o0<? extends T>[] interfaceC34832o0Arr2 = new InterfaceC34832o0[(length >> 2) + length];
                        System.arraycopy(interfaceC34832o0Arr, 0, interfaceC34832o0Arr2, 0, length);
                        interfaceC34832o0Arr = interfaceC34832o0Arr2;
                    }
                    int i11 = length + 1;
                    interfaceC34832o0Arr[length] = interfaceC34832o0;
                    length = i11;
                }
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                EmptyDisposable.error(th2, interfaceC34826l0);
                return;
            }
        } else {
            length = interfaceC34832o0Arr.length;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        C34339a c34339a = new C34339a();
        interfaceC34826l0.onSubscribe(c34339a);
        for (int i12 = 0; i12 < length; i12++) {
            InterfaceC34832o0<? extends T> interfaceC34832o02 = interfaceC34832o0Arr[i12];
            if (c34339a.isDisposed()) {
                return;
            }
            if (interfaceC34832o02 == null) {
                c34339a.dispose();
                NullPointerException nullPointerException = new NullPointerException("One of the sources is null");
                if (atomicBoolean.compareAndSet(false, true)) {
                    interfaceC34826l0.onError(nullPointerException);
                    return;
                } else {
                    C41128a.m166350Y(nullPointerException);
                    return;
                }
            }
            interfaceC34832o02.mo138075d(new a(interfaceC34826l0, c34339a, atomicBoolean));
        }
    }

    public C34746a(InterfaceC34832o0<? extends T>[] interfaceC34832o0Arr, Iterable<? extends InterfaceC34832o0<? extends T>> iterable) {
        this.f131804a = interfaceC34832o0Arr;
        this.f131805b = iterable;
    }
}
