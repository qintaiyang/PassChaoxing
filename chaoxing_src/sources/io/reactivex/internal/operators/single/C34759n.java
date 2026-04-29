package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34832o0;
import io.reactivex.disposables.C34339a;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.functions.C34394a;
import java.util.concurrent.atomic.AtomicInteger;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.single.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34759n<T> extends AbstractC34356i0<Boolean> {

    /* renamed from: a */
    public final InterfaceC34832o0<? extends T> f131864a;

    /* renamed from: b */
    public final InterfaceC34832o0<? extends T> f131865b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.single.n$a */
    public static class a<T> implements InterfaceC34826l0<T> {

        /* renamed from: a */
        public final int f131866a;

        /* renamed from: b */
        public final C34339a f131867b;

        /* renamed from: c */
        public final Object[] f131868c;

        /* renamed from: d */
        public final InterfaceC34826l0<? super Boolean> f131869d;

        /* renamed from: e */
        public final AtomicInteger f131870e;

        @Override // io.reactivex.InterfaceC34826l0
        public void onError(Throwable th2) {
            int i11;
            do {
                i11 = this.f131870e.get();
                if (i11 >= 2) {
                    C41128a.m166350Y(th2);
                    return;
                }
            } while (!this.f131870e.compareAndSet(i11, 2));
            this.f131867b.dispose();
            this.f131869d.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            this.f131867b.mo137940c(interfaceC34340b);
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSuccess(T t11) {
            this.f131868c[this.f131866a] = t11;
            if (this.f131870e.incrementAndGet() == 2) {
                InterfaceC34826l0<? super Boolean> interfaceC34826l0 = this.f131869d;
                Object[] objArr = this.f131868c;
                interfaceC34826l0.onSuccess(Boolean.valueOf(C34394a.m138166c(objArr[0], objArr[1])));
            }
        }

        public a(int i11, C34339a c34339a, Object[] objArr, InterfaceC34826l0<? super Boolean> interfaceC34826l0, AtomicInteger atomicInteger) {
            this.f131866a = i11;
            this.f131867b = c34339a;
            this.f131868c = objArr;
            this.f131869d = interfaceC34826l0;
            this.f131870e = atomicInteger;
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super Boolean> interfaceC34826l0) {
        AtomicInteger atomicInteger = new AtomicInteger();
        Object[] objArr = {null, null};
        C34339a c34339a = new C34339a();
        interfaceC34826l0.onSubscribe(c34339a);
        this.f131864a.mo138075d(new a(0, c34339a, objArr, interfaceC34826l0, atomicInteger));
        this.f131865b.mo138075d(new a(1, c34339a, objArr, interfaceC34826l0, atomicInteger));
    }

    public C34759n(InterfaceC34832o0<? extends T> interfaceC34832o0, InterfaceC34832o0<? extends T> interfaceC34832o02) {
        this.f131864a = interfaceC34832o0;
        this.f131865b = interfaceC34832o02;
    }
}
