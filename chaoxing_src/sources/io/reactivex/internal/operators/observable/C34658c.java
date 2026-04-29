package io.reactivex.internal.operators.observable;

import io.reactivex.InterfaceC34344e0;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.observers.AbstractC34840a;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34658c<T> implements Iterable<T> {

    /* renamed from: a */
    public final InterfaceC34344e0<T> f131246a;

    /* renamed from: b */
    public final T f131247b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.c$a */
    public static final class a<T> extends AbstractC34840a<T> {

        /* renamed from: b */
        public volatile Object f131248b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: io.reactivex.internal.operators.observable.c$a$a, reason: collision with other inner class name */
        public final class C42238a implements Iterator<T> {

            /* renamed from: a */
            public Object f131249a;

            @Override // java.util.Iterator
            public T next() {
                try {
                    if (this.f131249a == null) {
                        this.f131249a = a.this.f131248b;
                    }
                    if (NotificationLite.isComplete(this.f131249a)) {
                        throw new NoSuchElementException();
                    }
                    if (NotificationLite.isError(this.f131249a)) {
                        throw ExceptionHelper.m138447f(NotificationLite.getError(this.f131249a));
                    }
                    T t11 = (T) NotificationLite.getValue(this.f131249a);
                    this.f131249a = null;
                    return t11;
                } catch (Throwable th2) {
                    this.f131249a = null;
                    throw th2;
                }
            }

            public C42238a() {
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                this.f131249a = a.this.f131248b;
                return !NotificationLite.isComplete(r0);
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException("Read only iterator");
            }
        }

        /* renamed from: c */
        public a<T>.C42238a m138345c() {
            return new C42238a();
        }

        public a(T t11) {
            this.f131248b = NotificationLite.next(t11);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.f131248b = NotificationLite.complete();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.f131248b = NotificationLite.error(th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            this.f131248b = NotificationLite.next(t11);
        }
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        a aVar = new a(this.f131247b);
        this.f131246a.subscribe(aVar);
        return aVar.m138345c();
    }

    public C34658c(InterfaceC34344e0<T> interfaceC34344e0, T t11) {
        this.f131246a = interfaceC34344e0;
        this.f131247b = t11;
    }
}
