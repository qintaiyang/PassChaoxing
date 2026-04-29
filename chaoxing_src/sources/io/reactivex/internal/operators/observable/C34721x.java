package io.reactivex.internal.operators.observable;

import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.observers.AbstractC34395a;
import java.util.Collection;
import java.util.concurrent.Callable;
import p40.InterfaceC38910f;
import r40.InterfaceC39440o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34721x<T, K> extends AbstractC34652a<T, T> {

    /* renamed from: b */
    public final InterfaceC39440o<? super T, K> f131560b;

    /* renamed from: c */
    public final Callable<? extends Collection<? super K>> f131561c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.x$a */
    public static final class a<T, K> extends AbstractC34395a<T, T> {

        /* renamed from: f */
        public final Collection<? super K> f131562f;

        /* renamed from: g */
        public final InterfaceC39440o<? super T, K> f131563g;

        @Override // io.reactivex.internal.observers.AbstractC34395a, t40.InterfaceC40191o
        public void clear() {
            this.f131562f.clear();
            super.clear();
        }

        @Override // io.reactivex.internal.observers.AbstractC34395a, io.reactivex.InterfaceC34352g0
        public void onComplete() {
            if (this.f129898d) {
                return;
            }
            this.f129898d = true;
            this.f131562f.clear();
            this.f129895a.onComplete();
        }

        @Override // io.reactivex.internal.observers.AbstractC34395a, io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (this.f129898d) {
                C41128a.m166350Y(th2);
                return;
            }
            this.f129898d = true;
            this.f131562f.clear();
            this.f129895a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            if (this.f129898d) {
                return;
            }
            if (this.f129899e != 0) {
                this.f129895a.onNext(null);
                return;
            }
            try {
                if (this.f131562f.add(C34394a.m138170g(this.f131563g.apply(t11), "The keySelector returned a null key"))) {
                    this.f129895a.onNext(t11);
                }
            } catch (Throwable th2) {
                m138175c(th2);
            }
        }

        @Override // t40.InterfaceC40191o
        @InterfaceC38910f
        public T poll() throws Exception {
            T tPoll;
            do {
                tPoll = this.f129897c.poll();
                if (tPoll == null) {
                    break;
                }
            } while (!this.f131562f.add((Object) C34394a.m138170g(this.f131563g.apply(tPoll), "The keySelector returned a null key")));
            return tPoll;
        }

        public a(InterfaceC34352g0<? super T> interfaceC34352g0, InterfaceC39440o<? super T, K> interfaceC39440o, Collection<? super K> collection) {
            super(interfaceC34352g0);
            this.f131563g = interfaceC39440o;
            this.f131562f = collection;
        }

        @Override // t40.InterfaceC40187k
        public int requestFusion(int i11) {
            return m138176d(i11);
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        try {
            this.f131219a.subscribe(new a(interfaceC34352g0, this.f131560b, (Collection) C34394a.m138170g(this.f131561c.call(), "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.")));
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            EmptyDisposable.error(th2, interfaceC34352g0);
        }
    }

    public C34721x(InterfaceC34344e0<T> interfaceC34344e0, InterfaceC39440o<? super T, K> interfaceC39440o, Callable<? extends Collection<? super K>> callable) {
        super(interfaceC34344e0);
        this.f131560b = interfaceC39440o;
        this.f131561c = callable;
    }
}
