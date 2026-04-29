package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC34860q;
import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.operators.maybe.C34570c0;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import r40.InterfaceC39440o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class MaybeZipArray<T, R> extends AbstractC34860q<R> {

    /* renamed from: a */
    public final InterfaceC34879w<? extends T>[] f130774a;

    /* renamed from: b */
    public final InterfaceC39440o<? super Object[], ? extends R> f130775b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ZipCoordinator<T, R> extends AtomicInteger implements InterfaceC34340b {
        private static final long serialVersionUID = -5556924161382950569L;
        final InterfaceC34876t<? super R> downstream;
        final ZipMaybeObserver<T>[] observers;
        final Object[] values;
        final InterfaceC39440o<? super Object[], ? extends R> zipper;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            if (getAndSet(0) > 0) {
                for (ZipMaybeObserver<T> zipMaybeObserver : this.observers) {
                    zipMaybeObserver.dispose();
                }
            }
        }

        public void innerComplete(int i11) {
            if (getAndSet(0) > 0) {
                disposeExcept(i11);
                this.downstream.onComplete();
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
            ZipMaybeObserver<T>[] zipMaybeObserverArr = this.observers;
            int length = zipMaybeObserverArr.length;
            for (int i12 = 0; i12 < i11; i12++) {
                zipMaybeObserverArr[i12].dispose();
            }
            while (true) {
                i11++;
                if (i11 >= length) {
                    return;
                } else {
                    zipMaybeObserverArr[i11].dispose();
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

        public ZipCoordinator(InterfaceC34876t<? super R> interfaceC34876t, int i11, InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o) {
            super(i11);
            this.downstream = interfaceC34876t;
            this.zipper = interfaceC39440o;
            ZipMaybeObserver<T>[] zipMaybeObserverArr = new ZipMaybeObserver[i11];
            for (int i12 = 0; i12 < i11; i12++) {
                zipMaybeObserverArr[i12] = new ZipMaybeObserver<>(this, i12);
            }
            this.observers = zipMaybeObserverArr;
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
    public static final class ZipMaybeObserver<T> extends AtomicReference<InterfaceC34340b> implements InterfaceC34876t<T> {
        private static final long serialVersionUID = 3323743579927613702L;
        final int index;
        final ZipCoordinator<T, ?> parent;

        @Override // io.reactivex.InterfaceC34876t
        public void onComplete() {
            this.parent.innerComplete(this.index);
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onError(Throwable th2) {
            this.parent.innerError(th2, this.index);
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSuccess(T t11) {
            this.parent.innerSuccess(t11, this.index);
        }

        public ZipMaybeObserver(ZipCoordinator<T, ?> zipCoordinator, int i11) {
            this.parent = zipCoordinator;
            this.index = i11;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.setOnce(this, interfaceC34340b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.maybe.MaybeZipArray$a */
    public final class C34564a implements InterfaceC39440o<T, R> {
        public C34564a() {
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.lang.Object[]] */
        @Override // r40.InterfaceC39440o
        public R apply(T t11) throws Exception {
            return (R) C34394a.m138170g(MaybeZipArray.this.f130775b.apply(new Object[]{t11}), "The zipper returned a null value");
        }
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super R> interfaceC34876t) {
        InterfaceC34879w<? extends T>[] interfaceC34879wArr = this.f130774a;
        int length = interfaceC34879wArr.length;
        if (length == 1) {
            interfaceC34879wArr[0].subscribe(new C34570c0.a(interfaceC34876t, new C34564a()));
            return;
        }
        ZipCoordinator zipCoordinator = new ZipCoordinator(interfaceC34876t, length, this.f130775b);
        interfaceC34876t.onSubscribe(zipCoordinator);
        for (int i11 = 0; i11 < length && !zipCoordinator.isDisposed(); i11++) {
            InterfaceC34879w<? extends T> interfaceC34879w = interfaceC34879wArr[i11];
            if (interfaceC34879w == null) {
                zipCoordinator.innerError(new NullPointerException("One of the sources is null"), i11);
                return;
            }
            interfaceC34879w.subscribe(zipCoordinator.observers[i11]);
        }
    }

    public MaybeZipArray(InterfaceC34879w<? extends T>[] interfaceC34879wArr, InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o) {
        this.f130774a = interfaceC34879wArr;
        this.f130775b = interfaceC39440o;
    }
}
