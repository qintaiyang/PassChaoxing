package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34351g;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.AbstractC34396b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.completable.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34438z<T> extends AbstractC34882z<T> {

    /* renamed from: a */
    public final InterfaceC34351g f130047a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.completable.z$a */
    public static final class a extends AbstractC34396b<Void> implements InterfaceC34337d {

        /* renamed from: a */
        public final InterfaceC34352g0<?> f130048a;

        /* renamed from: b */
        public InterfaceC34340b f130049b;

        @Override // t40.InterfaceC40191o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void poll() throws Exception {
            return null;
        }

        @Override // t40.InterfaceC40191o
        public boolean isEmpty() {
            return true;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f130049b.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f130049b.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onComplete() {
            this.f130048a.onComplete();
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onError(Throwable th2) {
            this.f130048a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f130049b, interfaceC34340b)) {
                this.f130049b = interfaceC34340b;
                this.f130048a.onSubscribe(this);
            }
        }

        @Override // t40.InterfaceC40187k
        public int requestFusion(int i11) {
            return i11 & 2;
        }

        public a(InterfaceC34352g0<?> interfaceC34352g0) {
            this.f130048a = interfaceC34352g0;
        }

        @Override // t40.InterfaceC40191o
        public void clear() {
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        this.f130047a.mo137903d(new a(interfaceC34352g0));
    }

    public C34438z(InterfaceC34351g interfaceC34351g) {
        this.f130047a = interfaceC34351g;
    }
}
