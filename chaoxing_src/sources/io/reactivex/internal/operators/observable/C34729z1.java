package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C34394a;
import java.util.Iterator;
import r40.InterfaceC39428c;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.z1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34729z1<T, U, V> extends AbstractC34882z<V> {

    /* renamed from: a */
    public final AbstractC34882z<? extends T> f131625a;

    /* renamed from: b */
    public final Iterable<U> f131626b;

    /* renamed from: c */
    public final InterfaceC39428c<? super T, ? super U, ? extends V> f131627c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.z1$a */
    public static final class a<T, U, V> implements InterfaceC34352g0<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34352g0<? super V> f131628a;

        /* renamed from: b */
        public final Iterator<U> f131629b;

        /* renamed from: c */
        public final InterfaceC39428c<? super T, ? super U, ? extends V> f131630c;

        /* renamed from: d */
        public InterfaceC34340b f131631d;

        /* renamed from: e */
        public boolean f131632e;

        /* renamed from: a */
        public void m138370a(Throwable th2) {
            this.f131632e = true;
            this.f131631d.dispose();
            this.f131628a.onError(th2);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f131631d.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131631d.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            if (this.f131632e) {
                return;
            }
            this.f131632e = true;
            this.f131628a.onComplete();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (this.f131632e) {
                C41128a.m166350Y(th2);
            } else {
                this.f131632e = true;
                this.f131628a.onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            if (this.f131632e) {
                return;
            }
            try {
                try {
                    this.f131628a.onNext(C34394a.m138170g(this.f131630c.apply(t11, C34394a.m138170g(this.f131629b.next(), "The iterator returned a null value")), "The zipper function returned a null value"));
                    try {
                        if (this.f131629b.hasNext()) {
                            return;
                        }
                        this.f131632e = true;
                        this.f131631d.dispose();
                        this.f131628a.onComplete();
                    } catch (Throwable th2) {
                        C34348a.m137958b(th2);
                        m138370a(th2);
                    }
                } catch (Throwable th3) {
                    C34348a.m137958b(th3);
                    m138370a(th3);
                }
            } catch (Throwable th4) {
                C34348a.m137958b(th4);
                m138370a(th4);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f131631d, interfaceC34340b)) {
                this.f131631d = interfaceC34340b;
                this.f131628a.onSubscribe(this);
            }
        }

        public a(InterfaceC34352g0<? super V> interfaceC34352g0, Iterator<U> it, InterfaceC39428c<? super T, ? super U, ? extends V> interfaceC39428c) {
            this.f131628a = interfaceC34352g0;
            this.f131629b = it;
            this.f131630c = interfaceC39428c;
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super V> interfaceC34352g0) {
        try {
            Iterator it = (Iterator) C34394a.m138170g(this.f131626b.iterator(), "The iterator returned by other is null");
            try {
                if (it.hasNext()) {
                    this.f131625a.subscribe(new a(interfaceC34352g0, it, this.f131627c));
                } else {
                    EmptyDisposable.complete(interfaceC34352g0);
                }
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                EmptyDisposable.error(th2, interfaceC34352g0);
            }
        } catch (Throwable th3) {
            C34348a.m137958b(th3);
            EmptyDisposable.error(th3, interfaceC34352g0);
        }
    }

    public C34729z1(AbstractC34882z<? extends T> abstractC34882z, Iterable<U> iterable, InterfaceC39428c<? super T, ? super U, ? extends V> interfaceC39428c) {
        this.f131625a = abstractC34882z;
        this.f131626b = iterable;
        this.f131627c = interfaceC39428c;
    }
}
