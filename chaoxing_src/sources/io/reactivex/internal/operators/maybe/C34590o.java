package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.observers.AbstractC34396b;
import java.util.Iterator;
import p40.InterfaceC38910f;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.maybe.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34590o<T, R> extends AbstractC34882z<R> {

    /* renamed from: a */
    public final InterfaceC34879w<T> f130850a;

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends Iterable<? extends R>> f130851b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.maybe.o$a */
    public static final class a<T, R> extends AbstractC34396b<R> implements InterfaceC34876t<T> {

        /* renamed from: a */
        public final InterfaceC34352g0<? super R> f130852a;

        /* renamed from: b */
        public final InterfaceC39440o<? super T, ? extends Iterable<? extends R>> f130853b;

        /* renamed from: c */
        public InterfaceC34340b f130854c;

        /* renamed from: d */
        public volatile Iterator<? extends R> f130855d;

        /* renamed from: e */
        public volatile boolean f130856e;

        /* renamed from: f */
        public boolean f130857f;

        @Override // t40.InterfaceC40191o
        public void clear() {
            this.f130855d = null;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f130856e = true;
            this.f130854c.dispose();
            this.f130854c = DisposableHelper.DISPOSED;
        }

        @Override // t40.InterfaceC40187k
        public int requestFusion(int i11) {
            if ((i11 & 2) == 0) {
                return 0;
            }
            this.f130857f = true;
            return 2;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f130856e;
        }

        @Override // t40.InterfaceC40191o
        public boolean isEmpty() {
            return this.f130855d == null;
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onComplete() {
            this.f130852a.onComplete();
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onError(Throwable th2) {
            this.f130854c = DisposableHelper.DISPOSED;
            this.f130852a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f130854c, interfaceC34340b)) {
                this.f130854c = interfaceC34340b;
                this.f130852a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSuccess(T t11) {
            InterfaceC34352g0<? super R> interfaceC34352g0 = this.f130852a;
            try {
                Iterator<? extends R> it = this.f130853b.apply(t11).iterator();
                if (!it.hasNext()) {
                    interfaceC34352g0.onComplete();
                    return;
                }
                this.f130855d = it;
                if (this.f130857f) {
                    interfaceC34352g0.onNext(null);
                    interfaceC34352g0.onComplete();
                    return;
                }
                while (!this.f130856e) {
                    try {
                        interfaceC34352g0.onNext(it.next());
                        if (this.f130856e) {
                            return;
                        }
                        try {
                            if (!it.hasNext()) {
                                interfaceC34352g0.onComplete();
                                return;
                            }
                        } catch (Throwable th2) {
                            C34348a.m137958b(th2);
                            interfaceC34352g0.onError(th2);
                            return;
                        }
                    } catch (Throwable th3) {
                        C34348a.m137958b(th3);
                        interfaceC34352g0.onError(th3);
                        return;
                    }
                }
            } catch (Throwable th4) {
                C34348a.m137958b(th4);
                interfaceC34352g0.onError(th4);
            }
        }

        @Override // t40.InterfaceC40191o
        @InterfaceC38910f
        public R poll() throws Exception {
            Iterator<? extends R> it = this.f130855d;
            if (it == null) {
                return null;
            }
            R r11 = (R) C34394a.m138170g(it.next(), "The iterator returned a null value");
            if (!it.hasNext()) {
                this.f130855d = null;
            }
            return r11;
        }

        public a(InterfaceC34352g0<? super R> interfaceC34352g0, InterfaceC39440o<? super T, ? extends Iterable<? extends R>> interfaceC39440o) {
            this.f130852a = interfaceC34352g0;
            this.f130853b = interfaceC39440o;
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super R> interfaceC34352g0) {
        this.f130850a.subscribe(new a(interfaceC34352g0, this.f130851b));
    }

    public C34590o(InterfaceC34879w<T> interfaceC34879w, InterfaceC39440o<? super T, ? extends Iterable<? extends R>> interfaceC39440o) {
        this.f130850a = interfaceC34879w;
        this.f130851b = interfaceC39440o;
    }
}
