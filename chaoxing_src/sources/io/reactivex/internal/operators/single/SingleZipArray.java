package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34832o0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.operators.single.C34767v;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import r40.InterfaceC39440o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class SingleZipArray<T, R> extends AbstractC34356i0<R> {

    /* renamed from: a */
    public final InterfaceC34832o0<? extends T>[] f131801a;

    /* renamed from: b */
    public final InterfaceC39440o<? super Object[], ? extends R> f131802b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ZipCoordinator<T, R> extends AtomicInteger implements InterfaceC34340b {
        private static final long serialVersionUID = -5556924161382950569L;
        final InterfaceC34826l0<? super R> downstream;
        final ZipSingleObserver<T>[] observers;
        final Object[] values;
        final InterfaceC39440o<? super Object[], ? extends R> zipper;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            if (getAndSet(0) > 0) {
                for (ZipSingleObserver<T> zipSingleObserver : this.observers) {
                    zipSingleObserver.dispose();
                }
            }
        }

        public void innerError(Throwable th2, int i11) {
            if (getAndSet(0) <= 0) {
                C41128a.m166350Y(th2);
            } else {
                disposeExcept(i11);
                this.downstream.onError(th2);
            }
        }

        public void disposeExcept(int i11) {
            ZipSingleObserver<T>[] zipSingleObserverArr = this.observers;
            int length = zipSingleObserverArr.length;
            for (int i12 = 0; i12 < i11; i12++) {
                zipSingleObserverArr[i12].dispose();
            }
            while (true) {
                i11++;
                if (i11 >= length) {
                    return;
                } else {
                    zipSingleObserverArr[i11].dispose();
                }
            }
        }

        public void innerSuccess(T t11, int i11) {
            this.values[i11] = t11;
            if (decrementAndGet() == 0) {
                try {
                    this.downstream.onSuccess(C34394a.m138170g(this.zipper.apply(this.values), "The zipper returned a null value"));
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    this.downstream.onError(th2);
                }
            }
        }

        public ZipCoordinator(InterfaceC34826l0<? super R> interfaceC34826l0, int i11, InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o) {
            super(i11);
            this.downstream = interfaceC34826l0;
            this.zipper = interfaceC39440o;
            ZipSingleObserver<T>[] zipSingleObserverArr = new ZipSingleObserver[i11];
            for (int i12 = 0; i12 < i11; i12++) {
                zipSingleObserverArr[i12] = new ZipSingleObserver<>(this, i12);
            }
            this.observers = zipSingleObserverArr;
            this.values = new Object[i11];
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            if (get() <= 0) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ZipSingleObserver<T> extends AtomicReference<InterfaceC34340b> implements InterfaceC34826l0<T> {
        private static final long serialVersionUID = 3323743579927613702L;
        final int index;
        final ZipCoordinator<T, ?> parent;

        @Override // io.reactivex.InterfaceC34826l0
        public void onError(Throwable th2) {
            this.parent.innerError(th2, this.index);
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSuccess(T t11) {
            this.parent.innerSuccess(t11, this.index);
        }

        public ZipSingleObserver(ZipCoordinator<T, ?> zipCoordinator, int i11) {
            this.parent = zipCoordinator;
            this.index = i11;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.setOnce(this, interfaceC34340b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.single.SingleZipArray$a */
    public final class C34745a implements InterfaceC39440o<T, R> {
        public C34745a() {
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.lang.Object[]] */
        @Override // r40.InterfaceC39440o
        public R apply(T t11) throws Exception {
            return (R) C34394a.m138170g(SingleZipArray.this.f131802b.apply(new Object[]{t11}), "The zipper returned a null value");
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super R> interfaceC34826l0) {
        InterfaceC34832o0<? extends T>[] interfaceC34832o0Arr = this.f131801a;
        int length = interfaceC34832o0Arr.length;
        if (length == 1) {
            interfaceC34832o0Arr[0].mo138075d(new C34767v.a(interfaceC34826l0, new C34745a()));
            return;
        }
        ZipCoordinator zipCoordinator = new ZipCoordinator(interfaceC34826l0, length, this.f131802b);
        interfaceC34826l0.onSubscribe(zipCoordinator);
        for (int i11 = 0; i11 < length && !zipCoordinator.isDisposed(); i11++) {
            InterfaceC34832o0<? extends T> interfaceC34832o0 = interfaceC34832o0Arr[i11];
            if (interfaceC34832o0 == null) {
                zipCoordinator.innerError(new NullPointerException("One of the sources is null"), i11);
                return;
            }
            interfaceC34832o0.mo138075d(zipCoordinator.observers[i11]);
        }
    }

    public SingleZipArray(InterfaceC34832o0<? extends T>[] interfaceC34832o0Arr, InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o) {
        this.f131801a = interfaceC34832o0Arr;
        this.f131802b = interfaceC39440o;
    }
}
