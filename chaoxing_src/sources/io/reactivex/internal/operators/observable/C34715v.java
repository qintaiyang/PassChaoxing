package io.reactivex.internal.operators.observable;

import io.reactivex.C34881y;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import r40.InterfaceC39440o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34715v<T, R> extends AbstractC34652a<T, R> {

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends C34881y<R>> f131537b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.v$a */
    public static final class a<T, R> implements InterfaceC34352g0<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34352g0<? super R> f131538a;

        /* renamed from: b */
        public final InterfaceC39440o<? super T, ? extends C34881y<R>> f131539b;

        /* renamed from: c */
        public boolean f131540c;

        /* renamed from: d */
        public InterfaceC34340b f131541d;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f131541d.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131541d.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            if (this.f131540c) {
                return;
            }
            this.f131540c = true;
            this.f131538a.onComplete();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (this.f131540c) {
                C41128a.m166350Y(th2);
            } else {
                this.f131540c = true;
                this.f131538a.onError(th2);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            if (this.f131540c) {
                if (t11 instanceof C34881y) {
                    C34881y c34881y = (C34881y) t11;
                    if (c34881y.m138804g()) {
                        C41128a.m166350Y(c34881y.m138801d());
                        return;
                    }
                    return;
                }
                return;
            }
            try {
                C34881y c34881y2 = (C34881y) C34394a.m138170g(this.f131539b.apply(t11), "The selector returned a null Notification");
                if (c34881y2.m138804g()) {
                    this.f131541d.dispose();
                    onError(c34881y2.m138801d());
                } else if (!c34881y2.m138803f()) {
                    this.f131538a.onNext((Object) c34881y2.m138802e());
                } else {
                    this.f131541d.dispose();
                    onComplete();
                }
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.f131541d.dispose();
                onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f131541d, interfaceC34340b)) {
                this.f131541d = interfaceC34340b;
                this.f131538a.onSubscribe(this);
            }
        }

        public a(InterfaceC34352g0<? super R> interfaceC34352g0, InterfaceC39440o<? super T, ? extends C34881y<R>> interfaceC39440o) {
            this.f131538a = interfaceC34352g0;
            this.f131539b = interfaceC39440o;
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super R> interfaceC34352g0) {
        this.f131219a.subscribe(new a(interfaceC34352g0, this.f131537b));
    }

    public C34715v(InterfaceC34344e0<T> interfaceC34344e0, InterfaceC39440o<? super T, ? extends C34881y<R>> interfaceC39440o) {
        super(interfaceC34344e0);
        this.f131537b = interfaceC39440o;
    }
}
