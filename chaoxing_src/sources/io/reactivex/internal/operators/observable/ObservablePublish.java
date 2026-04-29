package io.reactivex.internal.operators.observable;

import androidx.camera.view.C0959k;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import r40.InterfaceC39432g;
import t40.InterfaceC40183g;
import u40.AbstractC40440a;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservablePublish<T> extends AbstractC40440a<T> implements InterfaceC40183g<T>, InterfaceC34663d1<T> {

    /* renamed from: a */
    public final InterfaceC34344e0<T> f131067a;

    /* renamed from: b */
    public final AtomicReference<C34625a<T>> f131068b;

    /* renamed from: c */
    public final InterfaceC34344e0<T> f131069c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.ObservablePublish$a */
    public static final class C34625a<T> implements InterfaceC34352g0<T>, InterfaceC34340b {

        /* renamed from: e */
        public static final InnerDisposable[] f131070e = new InnerDisposable[0];

        /* renamed from: f */
        public static final InnerDisposable[] f131071f = new InnerDisposable[0];

        /* renamed from: a */
        public final AtomicReference<C34625a<T>> f131072a;

        /* renamed from: d */
        public final AtomicReference<InterfaceC34340b> f131075d = new AtomicReference<>();

        /* renamed from: b */
        public final AtomicReference<InnerDisposable<T>[]> f131073b = new AtomicReference<>(f131070e);

        /* renamed from: c */
        public final AtomicBoolean f131074c = new AtomicBoolean();

        /* renamed from: a */
        public boolean m138326a(InnerDisposable<T> innerDisposable) {
            InnerDisposable<T>[] innerDisposableArr;
            InnerDisposable[] innerDisposableArr2;
            do {
                innerDisposableArr = this.f131073b.get();
                if (innerDisposableArr == f131071f) {
                    return false;
                }
                int length = innerDisposableArr.length;
                innerDisposableArr2 = new InnerDisposable[length + 1];
                System.arraycopy(innerDisposableArr, 0, innerDisposableArr2, 0, length);
                innerDisposableArr2[length] = innerDisposable;
            } while (!C0959k.m1530a(this.f131073b, innerDisposableArr, innerDisposableArr2));
            return true;
        }

        /* renamed from: b */
        public void m138327b(InnerDisposable<T> innerDisposable) {
            InnerDisposable<T>[] innerDisposableArr;
            InnerDisposable[] innerDisposableArr2;
            do {
                innerDisposableArr = this.f131073b.get();
                int length = innerDisposableArr.length;
                if (length == 0) {
                    return;
                }
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        i11 = -1;
                        break;
                    } else if (innerDisposableArr[i11].equals(innerDisposable)) {
                        break;
                    } else {
                        i11++;
                    }
                }
                if (i11 < 0) {
                    return;
                }
                if (length == 1) {
                    innerDisposableArr2 = f131070e;
                } else {
                    InnerDisposable[] innerDisposableArr3 = new InnerDisposable[length - 1];
                    System.arraycopy(innerDisposableArr, 0, innerDisposableArr3, 0, i11);
                    System.arraycopy(innerDisposableArr, i11 + 1, innerDisposableArr3, i11, (length - i11) - 1);
                    innerDisposableArr2 = innerDisposableArr3;
                }
            } while (!C0959k.m1530a(this.f131073b, innerDisposableArr, innerDisposableArr2));
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            AtomicReference<InnerDisposable<T>[]> atomicReference = this.f131073b;
            InnerDisposable<T>[] innerDisposableArr = f131071f;
            if (atomicReference.getAndSet(innerDisposableArr) != innerDisposableArr) {
                C0959k.m1530a(this.f131072a, this, null);
                DisposableHelper.dispose(this.f131075d);
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131073b.get() == f131071f;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            C0959k.m1530a(this.f131072a, this, null);
            for (InnerDisposable<T> innerDisposable : this.f131073b.getAndSet(f131071f)) {
                innerDisposable.child.onComplete();
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            C0959k.m1530a(this.f131072a, this, null);
            InnerDisposable<T>[] andSet = this.f131073b.getAndSet(f131071f);
            if (andSet.length == 0) {
                C41128a.m166350Y(th2);
                return;
            }
            for (InnerDisposable<T> innerDisposable : andSet) {
                innerDisposable.child.onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            for (InnerDisposable<T> innerDisposable : this.f131073b.get()) {
                innerDisposable.child.onNext(t11);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.setOnce(this.f131075d, interfaceC34340b);
        }

        public C34625a(AtomicReference<C34625a<T>> atomicReference) {
            this.f131072a = atomicReference;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.ObservablePublish$b */
    public static final class C34626b<T> implements InterfaceC34344e0<T> {

        /* renamed from: a */
        public final AtomicReference<C34625a<T>> f131076a;

        @Override // io.reactivex.InterfaceC34344e0
        public void subscribe(InterfaceC34352g0<? super T> interfaceC34352g0) {
            InnerDisposable innerDisposable = new InnerDisposable(interfaceC34352g0);
            interfaceC34352g0.onSubscribe(innerDisposable);
            while (true) {
                C34625a<T> c34625a = this.f131076a.get();
                if (c34625a == null || c34625a.isDisposed()) {
                    C34625a<T> c34625a2 = new C34625a<>(this.f131076a);
                    if (C0959k.m1530a(this.f131076a, c34625a, c34625a2)) {
                        c34625a = c34625a2;
                    } else {
                        continue;
                    }
                }
                if (c34625a.m138326a(innerDisposable)) {
                    innerDisposable.setParent(c34625a);
                    return;
                }
            }
        }

        public C34626b(AtomicReference<C34625a<T>> atomicReference) {
            this.f131076a = atomicReference;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class InnerDisposable<T> extends AtomicReference<Object> implements InterfaceC34340b {
        private static final long serialVersionUID = -1100270633763673112L;
        final InterfaceC34352g0<? super T> child;

        public void setParent(C34625a<T> c34625a) {
            if (compareAndSet(null, c34625a)) {
                return;
            }
            c34625a.m138327b(this);
        }

        public InnerDisposable(InterfaceC34352g0<? super T> interfaceC34352g0) {
            this.child = interfaceC34352g0;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            Object andSet = getAndSet(this);
            if (andSet != null && andSet != this) {
                ((C34625a) andSet).m138327b(this);
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            if (get() == this) {
                return true;
            }
            return false;
        }
    }

    /* renamed from: r */
    public static <T> AbstractC40440a<T> m138323r(InterfaceC34344e0<T> interfaceC34344e0) {
        AtomicReference atomicReference = new AtomicReference();
        return C41128a.m166346U(new ObservablePublish(new C34626b(atomicReference), interfaceC34344e0, atomicReference));
    }

    @Override // io.reactivex.internal.operators.observable.InterfaceC34663d1
    /* renamed from: a */
    public InterfaceC34344e0<T> mo138324a() {
        return this.f131067a;
    }

    @Override // u40.AbstractC40440a
    /* renamed from: j */
    public void mo138325j(InterfaceC39432g<? super InterfaceC34340b> interfaceC39432g) {
        C34625a<T> c34625a;
        while (true) {
            c34625a = this.f131068b.get();
            if (c34625a != null && !c34625a.isDisposed()) {
                break;
            }
            C34625a<T> c34625a2 = new C34625a<>(this.f131068b);
            if (C0959k.m1530a(this.f131068b, c34625a, c34625a2)) {
                c34625a = c34625a2;
                break;
            }
        }
        boolean z11 = false;
        if (!c34625a.f131074c.get() && c34625a.f131074c.compareAndSet(false, true)) {
            z11 = true;
        }
        try {
            interfaceC39432g.accept(c34625a);
            if (z11) {
                this.f131067a.subscribe(c34625a);
            }
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            throw ExceptionHelper.m138447f(th2);
        }
    }

    @Override // t40.InterfaceC40183g
    public InterfaceC34344e0<T> source() {
        return this.f131067a;
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        this.f131069c.subscribe(interfaceC34352g0);
    }

    public ObservablePublish(InterfaceC34344e0<T> interfaceC34344e0, InterfaceC34344e0<T> interfaceC34344e02, AtomicReference<C34625a<T>> atomicReference) {
        this.f131069c = interfaceC34344e0;
        this.f131067a = interfaceC34344e02;
        this.f131068b = atomicReference;
    }
}
