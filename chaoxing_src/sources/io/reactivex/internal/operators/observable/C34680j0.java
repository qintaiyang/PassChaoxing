package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.observers.AbstractC34396b;
import p40.InterfaceC38910f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.j0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34680j0<T> extends AbstractC34882z<T> {

    /* renamed from: a */
    public final T[] f131354a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.j0$a */
    public static final class a<T> extends AbstractC34396b<T> {

        /* renamed from: a */
        public final InterfaceC34352g0<? super T> f131355a;

        /* renamed from: b */
        public final T[] f131356b;

        /* renamed from: c */
        public int f131357c;

        /* renamed from: d */
        public boolean f131358d;

        /* renamed from: e */
        public volatile boolean f131359e;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f131359e = true;
        }

        @Override // t40.InterfaceC40187k
        public int requestFusion(int i11) {
            if ((i11 & 1) == 0) {
                return 0;
            }
            this.f131358d = true;
            return 1;
        }

        /* renamed from: a */
        public void m138353a() {
            T[] tArr = this.f131356b;
            int length = tArr.length;
            for (int i11 = 0; i11 < length && !isDisposed(); i11++) {
                T t11 = tArr[i11];
                if (t11 == null) {
                    this.f131355a.onError(new NullPointerException("The element at index " + i11 + " is null"));
                    return;
                }
                this.f131355a.onNext(t11);
            }
            if (isDisposed()) {
                return;
            }
            this.f131355a.onComplete();
        }

        @Override // t40.InterfaceC40191o
        public void clear() {
            this.f131357c = this.f131356b.length;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131359e;
        }

        @Override // t40.InterfaceC40191o
        public boolean isEmpty() {
            return this.f131357c == this.f131356b.length;
        }

        @Override // t40.InterfaceC40191o
        @InterfaceC38910f
        public T poll() {
            int i11 = this.f131357c;
            T[] tArr = this.f131356b;
            if (i11 == tArr.length) {
                return null;
            }
            this.f131357c = i11 + 1;
            return (T) C34394a.m138170g(tArr[i11], "The array element is null");
        }

        public a(InterfaceC34352g0<? super T> interfaceC34352g0, T[] tArr) {
            this.f131355a = interfaceC34352g0;
            this.f131356b = tArr;
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        a aVar = new a(interfaceC34352g0, this.f131354a);
        interfaceC34352g0.onSubscribe(aVar);
        if (aVar.f131358d) {
            return;
        }
        aVar.m138353a();
    }

    public C34680j0(T[] tArr) {
        this.f131354a = tArr;
    }
}
