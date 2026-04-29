package io.reactivex.subjects;

import androidx.camera.view.C0959k;
import io.reactivex.InterfaceC34352g0;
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
public final class PublishSubject<T> extends AbstractC34870c<T> {

    /* renamed from: c */
    public static final PublishDisposable[] f132198c = new PublishDisposable[0];

    /* renamed from: d */
    public static final PublishDisposable[] f132199d = new PublishDisposable[0];

    /* renamed from: a */
    public final AtomicReference<PublishDisposable<T>[]> f132200a = new AtomicReference<>(f132199d);

    /* renamed from: b */
    public Throwable f132201b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class PublishDisposable<T> extends AtomicBoolean implements InterfaceC34340b {
        private static final long serialVersionUID = 3562861878281475070L;
        final InterfaceC34352g0<? super T> downstream;
        final PublishSubject<T> parent;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            if (compareAndSet(false, true)) {
                this.parent.m138715m(this);
            }
        }

        public PublishDisposable(InterfaceC34352g0<? super T> interfaceC34352g0, PublishSubject<T> publishSubject) {
            this.downstream = interfaceC34352g0;
            this.parent = publishSubject;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return get();
        }

        public void onComplete() {
            if (!get()) {
                this.downstream.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (get()) {
                C41128a.m166350Y(th2);
            } else {
                this.downstream.onError(th2);
            }
        }

        public void onNext(T t11) {
            if (!get()) {
                this.downstream.onNext(t11);
            }
        }
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: l */
    public static <T> PublishSubject<T> m138713l() {
        return new PublishSubject<>();
    }

    @Override // io.reactivex.subjects.AbstractC34870c
    @InterfaceC38910f
    /* renamed from: f */
    public Throwable mo138685f() {
        if (this.f132200a.get() == f132198c) {
            return this.f132201b;
        }
        return null;
    }

    @Override // io.reactivex.subjects.AbstractC34870c
    /* renamed from: g */
    public boolean mo138686g() {
        return this.f132200a.get() == f132198c && this.f132201b == null;
    }

    @Override // io.reactivex.subjects.AbstractC34870c
    /* renamed from: h */
    public boolean mo138687h() {
        return this.f132200a.get().length != 0;
    }

    @Override // io.reactivex.subjects.AbstractC34870c
    /* renamed from: i */
    public boolean mo138688i() {
        return this.f132200a.get() == f132198c && this.f132201b != null;
    }

    /* renamed from: k */
    public boolean m138714k(PublishDisposable<T> publishDisposable) {
        PublishDisposable<T>[] publishDisposableArr;
        PublishDisposable[] publishDisposableArr2;
        do {
            publishDisposableArr = this.f132200a.get();
            if (publishDisposableArr == f132198c) {
                return false;
            }
            int length = publishDisposableArr.length;
            publishDisposableArr2 = new PublishDisposable[length + 1];
            System.arraycopy(publishDisposableArr, 0, publishDisposableArr2, 0, length);
            publishDisposableArr2[length] = publishDisposable;
        } while (!C0959k.m1530a(this.f132200a, publishDisposableArr, publishDisposableArr2));
        return true;
    }

    /* renamed from: m */
    public void m138715m(PublishDisposable<T> publishDisposable) {
        PublishDisposable<T>[] publishDisposableArr;
        PublishDisposable[] publishDisposableArr2;
        do {
            publishDisposableArr = this.f132200a.get();
            if (publishDisposableArr == f132198c || publishDisposableArr == f132199d) {
                return;
            }
            int length = publishDisposableArr.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    i11 = -1;
                    break;
                } else if (publishDisposableArr[i11] == publishDisposable) {
                    break;
                } else {
                    i11++;
                }
            }
            if (i11 < 0) {
                return;
            }
            if (length == 1) {
                publishDisposableArr2 = f132199d;
            } else {
                PublishDisposable[] publishDisposableArr3 = new PublishDisposable[length - 1];
                System.arraycopy(publishDisposableArr, 0, publishDisposableArr3, 0, i11);
                System.arraycopy(publishDisposableArr, i11 + 1, publishDisposableArr3, i11, (length - i11) - 1);
                publishDisposableArr2 = publishDisposableArr3;
            }
        } while (!C0959k.m1530a(this.f132200a, publishDisposableArr, publishDisposableArr2));
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onComplete() {
        PublishDisposable<T>[] publishDisposableArr = this.f132200a.get();
        PublishDisposable<T>[] publishDisposableArr2 = f132198c;
        if (publishDisposableArr == publishDisposableArr2) {
            return;
        }
        for (PublishDisposable<T> publishDisposable : this.f132200a.getAndSet(publishDisposableArr2)) {
            publishDisposable.onComplete();
        }
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onError(Throwable th2) {
        C34394a.m138170g(th2, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        PublishDisposable<T>[] publishDisposableArr = this.f132200a.get();
        PublishDisposable<T>[] publishDisposableArr2 = f132198c;
        if (publishDisposableArr == publishDisposableArr2) {
            C41128a.m166350Y(th2);
            return;
        }
        this.f132201b = th2;
        for (PublishDisposable<T> publishDisposable : this.f132200a.getAndSet(publishDisposableArr2)) {
            publishDisposable.onError(th2);
        }
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onNext(T t11) {
        C34394a.m138170g(t11, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        for (PublishDisposable<T> publishDisposable : this.f132200a.get()) {
            publishDisposable.onNext(t11);
        }
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onSubscribe(InterfaceC34340b interfaceC34340b) {
        if (this.f132200a.get() == f132198c) {
            interfaceC34340b.dispose();
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        PublishDisposable<T> publishDisposable = new PublishDisposable<>(interfaceC34352g0, this);
        interfaceC34352g0.onSubscribe(publishDisposable);
        if (m138714k(publishDisposable)) {
            if (publishDisposable.isDisposed()) {
                m138715m(publishDisposable);
            }
        } else {
            Throwable th2 = this.f132201b;
            if (th2 != null) {
                interfaceC34352g0.onError(th2);
            } else {
                interfaceC34352g0.onComplete();
            }
        }
    }
}
