package io.reactivex.internal.operators.observable;

import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.C34772a;
import io.reactivex.internal.util.C34807c;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class BlockingObservableIterable<T> implements Iterable<T> {

    /* renamed from: a */
    public final InterfaceC34344e0<? extends T> f130949a;

    /* renamed from: b */
    public final int f130950b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class BlockingObservableIterator<T> extends AtomicReference<InterfaceC34340b> implements InterfaceC34352g0<T>, Iterator<T>, InterfaceC34340b {
        private static final long serialVersionUID = 6695226475494099826L;
        final Condition condition;
        volatile boolean done;
        volatile Throwable error;
        final Lock lock;
        final C34772a<T> queue;

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.done = true;
            signalConsumer();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.error = th2;
            this.done = true;
            signalConsumer();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            this.queue.offer(t11);
            signalConsumer();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("remove");
        }

        public void signalConsumer() {
            this.lock.lock();
            try {
                this.condition.signalAll();
            } finally {
                this.lock.unlock();
            }
        }

        public BlockingObservableIterator(int i11) {
            this.queue = new C34772a<>(i11);
            ReentrantLock reentrantLock = new ReentrantLock();
            this.lock = reentrantLock;
            this.condition = reentrantLock.newCondition();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            DisposableHelper.dispose(this);
            signalConsumer();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (!isDisposed()) {
                boolean z11 = this.done;
                boolean zIsEmpty = this.queue.isEmpty();
                if (z11) {
                    Throwable th2 = this.error;
                    if (th2 == null) {
                        if (zIsEmpty) {
                            return false;
                        }
                    } else {
                        throw ExceptionHelper.m138447f(th2);
                    }
                }
                if (zIsEmpty) {
                    try {
                        C34807c.m138461b();
                        this.lock.lock();
                        while (!this.done && this.queue.isEmpty() && !isDisposed()) {
                            try {
                                this.condition.await();
                            } finally {
                            }
                        }
                        this.lock.unlock();
                    } catch (InterruptedException e11) {
                        DisposableHelper.dispose(this);
                        signalConsumer();
                        throw ExceptionHelper.m138447f(e11);
                    }
                } else {
                    return true;
                }
            }
            Throwable th3 = this.error;
            if (th3 == null) {
                return false;
            }
            throw ExceptionHelper.m138447f(th3);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // java.util.Iterator
        public T next() {
            if (hasNext()) {
                return this.queue.poll();
            }
            throw new NoSuchElementException();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.setOnce(this, interfaceC34340b);
        }
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        BlockingObservableIterator blockingObservableIterator = new BlockingObservableIterator(this.f130950b);
        this.f130949a.subscribe(blockingObservableIterator);
        return blockingObservableIterator;
    }

    public BlockingObservableIterable(InterfaceC34344e0<? extends T> interfaceC34344e0, int i11) {
        this.f130949a = interfaceC34344e0;
        this.f130950b = i11;
    }
}
