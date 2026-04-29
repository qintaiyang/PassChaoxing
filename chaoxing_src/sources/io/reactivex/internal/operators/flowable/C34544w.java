package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.subscribers.AbstractC34792a;
import io.reactivex.internal.subscribers.AbstractC34793b;
import io.reactivex.internal.util.ExceptionHelper;
import org.reactivestreams.Subscriber;
import p40.InterfaceC38910f;
import r40.InterfaceC39426a;
import r40.InterfaceC39432g;
import t40.InterfaceC40177a;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34544w<T> extends AbstractC34488a<T, T> {

    /* renamed from: b */
    public final InterfaceC39432g<? super T> f130642b;

    /* renamed from: c */
    public final InterfaceC39432g<? super Throwable> f130643c;

    /* renamed from: d */
    public final InterfaceC39426a f130644d;

    /* renamed from: e */
    public final InterfaceC39426a f130645e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.w$a */
    public static final class a<T> extends AbstractC34792a<T, T> {

        /* renamed from: f */
        public final InterfaceC39432g<? super T> f130646f;

        /* renamed from: g */
        public final InterfaceC39432g<? super Throwable> f130647g;

        /* renamed from: h */
        public final InterfaceC39426a f130648h;

        /* renamed from: i */
        public final InterfaceC39426a f130649i;

        @Override // t40.InterfaceC40191o
        @InterfaceC38910f
        public T poll() throws Exception {
            try {
                T tPoll = this.f131996c.poll();
                if (tPoll == null) {
                    if (this.f131998e == 1) {
                        this.f130648h.run();
                        this.f130649i.run();
                    }
                    return tPoll;
                }
                try {
                    this.f130646f.accept(tPoll);
                    this.f130649i.run();
                    return tPoll;
                } catch (Throwable th2) {
                    try {
                        C34348a.m137958b(th2);
                        try {
                            this.f130647g.accept(th2);
                            throw ExceptionHelper.m138445d(th2);
                        } catch (Throwable th3) {
                            throw new CompositeException(th2, th3);
                        }
                    } catch (Throwable th4) {
                        this.f130649i.run();
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                C34348a.m137958b(th5);
                try {
                    this.f130647g.accept(th5);
                    throw ExceptionHelper.m138445d(th5);
                } catch (Throwable th6) {
                    throw new CompositeException(th5, th6);
                }
            }
        }

        @Override // io.reactivex.internal.subscribers.AbstractC34792a, org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f131997d) {
                return;
            }
            try {
                this.f130648h.run();
                this.f131997d = true;
                this.f131994a.onComplete();
                try {
                    this.f130649i.run();
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    C41128a.m166350Y(th2);
                }
            } catch (Throwable th3) {
                m138435c(th3);
            }
        }

        @Override // io.reactivex.internal.subscribers.AbstractC34792a, org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.f131997d) {
                C41128a.m166350Y(th2);
                return;
            }
            this.f131997d = true;
            try {
                this.f130647g.accept(th2);
                this.f131994a.onError(th2);
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                this.f131994a.onError(new CompositeException(th2, th3));
            }
            try {
                this.f130649i.run();
            } catch (Throwable th4) {
                C34348a.m137958b(th4);
                C41128a.m166350Y(th4);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.f131997d) {
                return;
            }
            if (this.f131998e != 0) {
                this.f131994a.onNext(null);
                return;
            }
            try {
                this.f130646f.accept(t11);
                this.f131994a.onNext(t11);
            } catch (Throwable th2) {
                m138435c(th2);
            }
        }

        @Override // t40.InterfaceC40177a
        public boolean tryOnNext(T t11) {
            if (this.f131997d) {
                return false;
            }
            try {
                this.f130646f.accept(t11);
                return this.f131994a.tryOnNext(t11);
            } catch (Throwable th2) {
                m138435c(th2);
                return false;
            }
        }

        public a(InterfaceC40177a<? super T> interfaceC40177a, InterfaceC39432g<? super T> interfaceC39432g, InterfaceC39432g<? super Throwable> interfaceC39432g2, InterfaceC39426a interfaceC39426a, InterfaceC39426a interfaceC39426a2) {
            super(interfaceC40177a);
            this.f130646f = interfaceC39432g;
            this.f130647g = interfaceC39432g2;
            this.f130648h = interfaceC39426a;
            this.f130649i = interfaceC39426a2;
        }

        @Override // t40.InterfaceC40187k
        public int requestFusion(int i11) {
            return m138436d(i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.w$b */
    public static final class b<T> extends AbstractC34793b<T, T> {

        /* renamed from: f */
        public final InterfaceC39432g<? super T> f130650f;

        /* renamed from: g */
        public final InterfaceC39432g<? super Throwable> f130651g;

        /* renamed from: h */
        public final InterfaceC39426a f130652h;

        /* renamed from: i */
        public final InterfaceC39426a f130653i;

        @Override // t40.InterfaceC40191o
        @InterfaceC38910f
        public T poll() throws Exception {
            try {
                T tPoll = this.f132001c.poll();
                if (tPoll == null) {
                    if (this.f132003e == 1) {
                        this.f130652h.run();
                        this.f130653i.run();
                    }
                    return tPoll;
                }
                try {
                    this.f130650f.accept(tPoll);
                    this.f130653i.run();
                    return tPoll;
                } catch (Throwable th2) {
                    try {
                        C34348a.m137958b(th2);
                        try {
                            this.f130651g.accept(th2);
                            throw ExceptionHelper.m138445d(th2);
                        } catch (Throwable th3) {
                            throw new CompositeException(th2, th3);
                        }
                    } catch (Throwable th4) {
                        this.f130653i.run();
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                C34348a.m137958b(th5);
                try {
                    this.f130651g.accept(th5);
                    throw ExceptionHelper.m138445d(th5);
                } catch (Throwable th6) {
                    throw new CompositeException(th5, th6);
                }
            }
        }

        @Override // io.reactivex.internal.subscribers.AbstractC34793b, org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f132002d) {
                return;
            }
            try {
                this.f130652h.run();
                this.f132002d = true;
                this.f131999a.onComplete();
                try {
                    this.f130653i.run();
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    C41128a.m166350Y(th2);
                }
            } catch (Throwable th3) {
                m138439c(th3);
            }
        }

        @Override // io.reactivex.internal.subscribers.AbstractC34793b, org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.f132002d) {
                C41128a.m166350Y(th2);
                return;
            }
            this.f132002d = true;
            try {
                this.f130651g.accept(th2);
                this.f131999a.onError(th2);
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                this.f131999a.onError(new CompositeException(th2, th3));
            }
            try {
                this.f130653i.run();
            } catch (Throwable th4) {
                C34348a.m137958b(th4);
                C41128a.m166350Y(th4);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.f132002d) {
                return;
            }
            if (this.f132003e != 0) {
                this.f131999a.onNext(null);
                return;
            }
            try {
                this.f130650f.accept(t11);
                this.f131999a.onNext(t11);
            } catch (Throwable th2) {
                m138439c(th2);
            }
        }

        public b(Subscriber<? super T> subscriber, InterfaceC39432g<? super T> interfaceC39432g, InterfaceC39432g<? super Throwable> interfaceC39432g2, InterfaceC39426a interfaceC39426a, InterfaceC39426a interfaceC39426a2) {
            super(subscriber);
            this.f130650f = interfaceC39432g;
            this.f130651g = interfaceC39432g2;
            this.f130652h = interfaceC39426a;
            this.f130653i = interfaceC39426a2;
        }

        @Override // t40.InterfaceC40187k
        public int requestFusion(int i11) {
            return m138440d(i11);
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        if (subscriber instanceof InterfaceC40177a) {
            this.f130373a.subscribe((InterfaceC34831o) new a((InterfaceC40177a) subscriber, this.f130642b, this.f130643c, this.f130644d, this.f130645e));
        } else {
            this.f130373a.subscribe((InterfaceC34831o) new b(subscriber, this.f130642b, this.f130643c, this.f130644d, this.f130645e));
        }
    }

    public C34544w(AbstractC34821j<T> abstractC34821j, InterfaceC39432g<? super T> interfaceC39432g, InterfaceC39432g<? super Throwable> interfaceC39432g2, InterfaceC39426a interfaceC39426a, InterfaceC39426a interfaceC39426a2) {
        super(abstractC34821j);
        this.f130642b = interfaceC39432g;
        this.f130643c = interfaceC39432g2;
        this.f130644d = interfaceC39426a;
        this.f130645e = interfaceC39426a2;
    }
}
