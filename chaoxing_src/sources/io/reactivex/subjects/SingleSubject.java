package io.reactivex.subjects;

import androidx.camera.view.C0959k;
import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.functions.C34394a;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p40.InterfaceC38907c;
import p40.InterfaceC38909e;
import p40.InterfaceC38910f;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class SingleSubject<T> extends AbstractC34356i0<T> implements InterfaceC34826l0<T> {

    /* renamed from: e */
    public static final SingleDisposable[] f132208e = new SingleDisposable[0];

    /* renamed from: f */
    public static final SingleDisposable[] f132209f = new SingleDisposable[0];

    /* renamed from: c */
    public T f132212c;

    /* renamed from: d */
    public Throwable f132213d;

    /* renamed from: b */
    public final AtomicBoolean f132211b = new AtomicBoolean();

    /* renamed from: a */
    public final AtomicReference<SingleDisposable<T>[]> f132210a = new AtomicReference<>(f132208e);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SingleDisposable<T> extends AtomicReference<SingleSubject<T>> implements InterfaceC34340b {
        private static final long serialVersionUID = -7650903191002190468L;
        final InterfaceC34826l0<? super T> downstream;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            SingleSubject<T> andSet = getAndSet(null);
            if (andSet != null) {
                andSet.m138740V1(this);
            }
        }

        public SingleDisposable(InterfaceC34826l0<? super T> interfaceC34826l0, SingleSubject<T> singleSubject) {
            this.downstream = interfaceC34826l0;
            lazySet(singleSubject);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            if (get() == null) {
                return true;
            }
            return false;
        }
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: O1 */
    public static <T> SingleSubject<T> m138732O1() {
        return new SingleSubject<>();
    }

    /* renamed from: N1 */
    public boolean m138733N1(@InterfaceC38909e SingleDisposable<T> singleDisposable) {
        SingleDisposable<T>[] singleDisposableArr;
        SingleDisposable[] singleDisposableArr2;
        do {
            singleDisposableArr = this.f132210a.get();
            if (singleDisposableArr == f132209f) {
                return false;
            }
            int length = singleDisposableArr.length;
            singleDisposableArr2 = new SingleDisposable[length + 1];
            System.arraycopy(singleDisposableArr, 0, singleDisposableArr2, 0, length);
            singleDisposableArr2[length] = singleDisposable;
        } while (!C0959k.m1530a(this.f132210a, singleDisposableArr, singleDisposableArr2));
        return true;
    }

    @InterfaceC38910f
    /* renamed from: P1 */
    public Throwable m138734P1() {
        if (this.f132210a.get() == f132209f) {
            return this.f132213d;
        }
        return null;
    }

    @InterfaceC38910f
    /* renamed from: Q1 */
    public T m138735Q1() {
        if (this.f132210a.get() == f132209f) {
            return this.f132212c;
        }
        return null;
    }

    /* renamed from: R1 */
    public boolean m138736R1() {
        return this.f132210a.get().length != 0;
    }

    /* renamed from: S1 */
    public boolean m138737S1() {
        return this.f132210a.get() == f132209f && this.f132213d != null;
    }

    /* renamed from: T1 */
    public boolean m138738T1() {
        return this.f132210a.get() == f132209f && this.f132212c != null;
    }

    /* renamed from: U1 */
    public int m138739U1() {
        return this.f132210a.get().length;
    }

    /* renamed from: V1 */
    public void m138740V1(@InterfaceC38909e SingleDisposable<T> singleDisposable) {
        SingleDisposable<T>[] singleDisposableArr;
        SingleDisposable[] singleDisposableArr2;
        do {
            singleDisposableArr = this.f132210a.get();
            int length = singleDisposableArr.length;
            if (length == 0) {
                return;
            }
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    i11 = -1;
                    break;
                } else if (singleDisposableArr[i11] == singleDisposable) {
                    break;
                } else {
                    i11++;
                }
            }
            if (i11 < 0) {
                return;
            }
            if (length == 1) {
                singleDisposableArr2 = f132208e;
            } else {
                SingleDisposable[] singleDisposableArr3 = new SingleDisposable[length - 1];
                System.arraycopy(singleDisposableArr, 0, singleDisposableArr3, 0, i11);
                System.arraycopy(singleDisposableArr, i11 + 1, singleDisposableArr3, i11, (length - i11) - 1);
                singleDisposableArr2 = singleDisposableArr3;
            }
        } while (!C0959k.m1530a(this.f132210a, singleDisposableArr, singleDisposableArr2));
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(@InterfaceC38909e InterfaceC34826l0<? super T> interfaceC34826l0) {
        SingleDisposable<T> singleDisposable = new SingleDisposable<>(interfaceC34826l0, this);
        interfaceC34826l0.onSubscribe(singleDisposable);
        if (m138733N1(singleDisposable)) {
            if (singleDisposable.isDisposed()) {
                m138740V1(singleDisposable);
            }
        } else {
            Throwable th2 = this.f132213d;
            if (th2 != null) {
                interfaceC34826l0.onError(th2);
            } else {
                interfaceC34826l0.onSuccess(this.f132212c);
            }
        }
    }

    @Override // io.reactivex.InterfaceC34826l0
    public void onError(@InterfaceC38909e Throwable th2) {
        C34394a.m138170g(th2, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.f132211b.compareAndSet(false, true)) {
            C41128a.m166350Y(th2);
            return;
        }
        this.f132213d = th2;
        for (SingleDisposable<T> singleDisposable : this.f132210a.getAndSet(f132209f)) {
            singleDisposable.downstream.onError(th2);
        }
    }

    @Override // io.reactivex.InterfaceC34826l0
    public void onSubscribe(@InterfaceC38909e InterfaceC34340b interfaceC34340b) {
        if (this.f132210a.get() == f132209f) {
            interfaceC34340b.dispose();
        }
    }

    @Override // io.reactivex.InterfaceC34826l0
    public void onSuccess(@InterfaceC38909e T t11) {
        C34394a.m138170g(t11, "onSuccess called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f132211b.compareAndSet(false, true)) {
            this.f132212c = t11;
            for (SingleDisposable<T> singleDisposable : this.f132210a.getAndSet(f132209f)) {
                singleDisposable.downstream.onSuccess(t11);
            }
        }
    }
}
