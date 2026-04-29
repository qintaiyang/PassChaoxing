package io.reactivex.internal.operators.observable;

import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C34394a;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableBuffer<T, U extends Collection<? super T>> extends AbstractC34652a<T, U> {

    /* renamed from: b */
    public final int f130956b;

    /* renamed from: c */
    public final int f130957c;

    /* renamed from: d */
    public final Callable<U> f130958d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class BufferSkipObserver<T, U extends Collection<? super T>> extends AtomicBoolean implements InterfaceC34352g0<T>, InterfaceC34340b {
        private static final long serialVersionUID = -8223395059921494546L;
        final Callable<U> bufferSupplier;
        final ArrayDeque<U> buffers = new ArrayDeque<>();
        final int count;
        final InterfaceC34352g0<? super U> downstream;
        long index;
        final int skip;
        InterfaceC34340b upstream;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.upstream.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            while (!this.buffers.isEmpty()) {
                this.downstream.onNext(this.buffers.poll());
            }
            this.downstream.onComplete();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.buffers.clear();
            this.downstream.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            long j11 = this.index;
            this.index = 1 + j11;
            if (j11 % this.skip == 0) {
                try {
                    this.buffers.offer((Collection) C34394a.m138170g(this.bufferSupplier.call(), "The bufferSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources."));
                } catch (Throwable th2) {
                    this.buffers.clear();
                    this.upstream.dispose();
                    this.downstream.onError(th2);
                    return;
                }
            }
            Iterator<U> it = this.buffers.iterator();
            while (it.hasNext()) {
                U next = it.next();
                next.add(t11);
                if (this.count <= next.size()) {
                    it.remove();
                    this.downstream.onNext(next);
                }
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.upstream, interfaceC34340b)) {
                this.upstream = interfaceC34340b;
                this.downstream.onSubscribe(this);
            }
        }

        public BufferSkipObserver(InterfaceC34352g0<? super U> interfaceC34352g0, int i11, int i12, Callable<U> callable) {
            this.downstream = interfaceC34352g0;
            this.count = i11;
            this.skip = i12;
            this.bufferSupplier = callable;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableBuffer$a */
    public static final class C34605a<T, U extends Collection<? super T>> implements InterfaceC34352g0<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34352g0<? super U> f130959a;

        /* renamed from: b */
        public final int f130960b;

        /* renamed from: c */
        public final Callable<U> f130961c;

        /* renamed from: d */
        public U f130962d;

        /* renamed from: e */
        public int f130963e;

        /* renamed from: f */
        public InterfaceC34340b f130964f;

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.f130962d = null;
            this.f130959a.onError(th2);
        }

        /* renamed from: a */
        public boolean m138291a() {
            try {
                this.f130962d = (U) C34394a.m138170g(this.f130961c.call(), "Empty buffer supplied");
                return true;
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.f130962d = null;
                InterfaceC34340b interfaceC34340b = this.f130964f;
                if (interfaceC34340b == null) {
                    EmptyDisposable.error(th2, this.f130959a);
                    return false;
                }
                interfaceC34340b.dispose();
                this.f130959a.onError(th2);
                return false;
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f130964f.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f130964f.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            U u11 = this.f130962d;
            if (u11 != null) {
                this.f130962d = null;
                if (!u11.isEmpty()) {
                    this.f130959a.onNext(u11);
                }
                this.f130959a.onComplete();
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            U u11 = this.f130962d;
            if (u11 != null) {
                u11.add(t11);
                int i11 = this.f130963e + 1;
                this.f130963e = i11;
                if (i11 >= this.f130960b) {
                    this.f130959a.onNext(u11);
                    this.f130963e = 0;
                    m138291a();
                }
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f130964f, interfaceC34340b)) {
                this.f130964f = interfaceC34340b;
                this.f130959a.onSubscribe(this);
            }
        }

        public C34605a(InterfaceC34352g0<? super U> interfaceC34352g0, int i11, Callable<U> callable) {
            this.f130959a = interfaceC34352g0;
            this.f130960b = i11;
            this.f130961c = callable;
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super U> interfaceC34352g0) {
        int i11 = this.f130957c;
        int i12 = this.f130956b;
        if (i11 != i12) {
            this.f131219a.subscribe(new BufferSkipObserver(interfaceC34352g0, this.f130956b, this.f130957c, this.f130958d));
            return;
        }
        C34605a c34605a = new C34605a(interfaceC34352g0, i12, this.f130958d);
        if (c34605a.m138291a()) {
            this.f131219a.subscribe(c34605a);
        }
    }

    public ObservableBuffer(InterfaceC34344e0<T> interfaceC34344e0, int i11, int i12, Callable<U> callable) {
        super(interfaceC34344e0);
        this.f130956b = i11;
        this.f130957c = i12;
        this.f130958d = callable;
    }
}
