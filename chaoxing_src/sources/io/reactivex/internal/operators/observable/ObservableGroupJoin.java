package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.C34339a;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.queue.C34772a;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.subjects.UnicastSubject;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import r40.InterfaceC39428c;
import r40.InterfaceC39440o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableGroupJoin<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AbstractC34652a<TLeft, R> {

    /* renamed from: b */
    public final InterfaceC34344e0<? extends TRight> f131029b;

    /* renamed from: c */
    public final InterfaceC39440o<? super TLeft, ? extends InterfaceC34344e0<TLeftEnd>> f131030c;

    /* renamed from: d */
    public final InterfaceC39440o<? super TRight, ? extends InterfaceC34344e0<TRightEnd>> f131031d;

    /* renamed from: e */
    public final InterfaceC39428c<? super TLeft, ? super AbstractC34882z<TRight>, ? extends R> f131032e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class GroupJoinDisposable<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements InterfaceC34340b, InterfaceC34609a {
        private static final long serialVersionUID = -6071216598687999801L;
        volatile boolean cancelled;
        final InterfaceC34352g0<? super R> downstream;
        final InterfaceC39440o<? super TLeft, ? extends InterfaceC34344e0<TLeftEnd>> leftEnd;
        int leftIndex;
        final InterfaceC39428c<? super TLeft, ? super AbstractC34882z<TRight>, ? extends R> resultSelector;
        final InterfaceC39440o<? super TRight, ? extends InterfaceC34344e0<TRightEnd>> rightEnd;
        int rightIndex;
        static final Integer LEFT_VALUE = 1;
        static final Integer RIGHT_VALUE = 2;
        static final Integer LEFT_CLOSE = 3;
        static final Integer RIGHT_CLOSE = 4;
        final C34339a disposables = new C34339a();
        final C34772a<Object> queue = new C34772a<>(AbstractC34882z.bufferSize());
        final Map<Integer, UnicastSubject<TRight>> lefts = new LinkedHashMap();
        final Map<Integer, TRight> rights = new LinkedHashMap();
        final AtomicReference<Throwable> error = new AtomicReference<>();
        final AtomicInteger active = new AtomicInteger(2);

        @Override // io.reactivex.internal.operators.observable.ObservableGroupJoin.InterfaceC34609a
        public void innerClose(boolean z11, LeftRightEndObserver leftRightEndObserver) {
            synchronized (this) {
                try {
                    this.queue.offer(z11 ? LEFT_CLOSE : RIGHT_CLOSE, leftRightEndObserver);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            drain();
        }

        @Override // io.reactivex.internal.operators.observable.ObservableGroupJoin.InterfaceC34609a
        public void innerValue(boolean z11, Object obj) {
            synchronized (this) {
                try {
                    this.queue.offer(z11 ? LEFT_VALUE : RIGHT_VALUE, obj);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            drain();
        }

        public void cancelAll() {
            this.disposables.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            cancelAll();
            if (getAndIncrement() == 0) {
                this.queue.clear();
            }
        }

        public void errorAll(InterfaceC34352g0<?> interfaceC34352g0) {
            Throwable thM138444c = ExceptionHelper.m138444c(this.error);
            Iterator<UnicastSubject<TRight>> it = this.lefts.values().iterator();
            while (it.hasNext()) {
                it.next().onError(thM138444c);
            }
            this.lefts.clear();
            this.rights.clear();
            interfaceC34352g0.onError(thM138444c);
        }

        @Override // io.reactivex.internal.operators.observable.ObservableGroupJoin.InterfaceC34609a
        public void innerCloseError(Throwable th2) {
            if (ExceptionHelper.m138442a(this.error, th2)) {
                drain();
            } else {
                C41128a.m166350Y(th2);
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableGroupJoin.InterfaceC34609a
        public void innerComplete(LeftRightObserver leftRightObserver) {
            this.disposables.mo137939b(leftRightObserver);
            this.active.decrementAndGet();
            drain();
        }

        @Override // io.reactivex.internal.operators.observable.ObservableGroupJoin.InterfaceC34609a
        public void innerError(Throwable th2) {
            if (!ExceptionHelper.m138442a(this.error, th2)) {
                C41128a.m166350Y(th2);
            } else {
                this.active.decrementAndGet();
                drain();
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.cancelled;
        }

        public GroupJoinDisposable(InterfaceC34352g0<? super R> interfaceC34352g0, InterfaceC39440o<? super TLeft, ? extends InterfaceC34344e0<TLeftEnd>> interfaceC39440o, InterfaceC39440o<? super TRight, ? extends InterfaceC34344e0<TRightEnd>> interfaceC39440o2, InterfaceC39428c<? super TLeft, ? super AbstractC34882z<TRight>, ? extends R> interfaceC39428c) {
            this.downstream = interfaceC34352g0;
            this.leftEnd = interfaceC39440o;
            this.rightEnd = interfaceC39440o2;
            this.resultSelector = interfaceC39428c;
        }

        public void drain() {
            boolean z11;
            boolean z12;
            if (getAndIncrement() == 0) {
                C34772a<?> c34772a = this.queue;
                InterfaceC34352g0<? super R> interfaceC34352g0 = this.downstream;
                int iAddAndGet = 1;
                while (!this.cancelled) {
                    if (this.error.get() != null) {
                        c34772a.clear();
                        cancelAll();
                        errorAll(interfaceC34352g0);
                        return;
                    }
                    if (this.active.get() == 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    Integer num = (Integer) c34772a.poll();
                    if (num == null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (z11 && z12) {
                        Iterator<UnicastSubject<TRight>> it = this.lefts.values().iterator();
                        while (it.hasNext()) {
                            it.next().onComplete();
                        }
                        this.lefts.clear();
                        this.rights.clear();
                        this.disposables.dispose();
                        interfaceC34352g0.onComplete();
                        return;
                    }
                    if (z12) {
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    } else {
                        Object objPoll = c34772a.poll();
                        if (num == LEFT_VALUE) {
                            UnicastSubject unicastSubjectM138741k = UnicastSubject.m138741k();
                            int i11 = this.leftIndex;
                            this.leftIndex = i11 + 1;
                            this.lefts.put(Integer.valueOf(i11), unicastSubjectM138741k);
                            try {
                                InterfaceC34344e0 interfaceC34344e0 = (InterfaceC34344e0) C34394a.m138170g(this.leftEnd.apply(objPoll), "The leftEnd returned a null ObservableSource");
                                LeftRightEndObserver leftRightEndObserver = new LeftRightEndObserver(this, true, i11);
                                this.disposables.mo137940c(leftRightEndObserver);
                                interfaceC34344e0.subscribe(leftRightEndObserver);
                                if (this.error.get() != null) {
                                    c34772a.clear();
                                    cancelAll();
                                    errorAll(interfaceC34352g0);
                                    return;
                                } else {
                                    try {
                                        interfaceC34352g0.onNext((Object) C34394a.m138170g(this.resultSelector.apply(objPoll, unicastSubjectM138741k), "The resultSelector returned a null value"));
                                        Iterator<TRight> it2 = this.rights.values().iterator();
                                        while (it2.hasNext()) {
                                            unicastSubjectM138741k.onNext(it2.next());
                                        }
                                    } catch (Throwable th2) {
                                        fail(th2, interfaceC34352g0, c34772a);
                                        return;
                                    }
                                }
                            } catch (Throwable th3) {
                                fail(th3, interfaceC34352g0, c34772a);
                                return;
                            }
                        } else if (num == RIGHT_VALUE) {
                            int i12 = this.rightIndex;
                            this.rightIndex = i12 + 1;
                            this.rights.put(Integer.valueOf(i12), objPoll);
                            try {
                                InterfaceC34344e0 interfaceC34344e02 = (InterfaceC34344e0) C34394a.m138170g(this.rightEnd.apply(objPoll), "The rightEnd returned a null ObservableSource");
                                LeftRightEndObserver leftRightEndObserver2 = new LeftRightEndObserver(this, false, i12);
                                this.disposables.mo137940c(leftRightEndObserver2);
                                interfaceC34344e02.subscribe(leftRightEndObserver2);
                                if (this.error.get() != null) {
                                    c34772a.clear();
                                    cancelAll();
                                    errorAll(interfaceC34352g0);
                                    return;
                                } else {
                                    Iterator<UnicastSubject<TRight>> it3 = this.lefts.values().iterator();
                                    while (it3.hasNext()) {
                                        it3.next().onNext(objPoll);
                                    }
                                }
                            } catch (Throwable th4) {
                                fail(th4, interfaceC34352g0, c34772a);
                                return;
                            }
                        } else if (num == LEFT_CLOSE) {
                            LeftRightEndObserver leftRightEndObserver3 = (LeftRightEndObserver) objPoll;
                            UnicastSubject<TRight> unicastSubjectRemove = this.lefts.remove(Integer.valueOf(leftRightEndObserver3.index));
                            this.disposables.mo137938a(leftRightEndObserver3);
                            if (unicastSubjectRemove != null) {
                                unicastSubjectRemove.onComplete();
                            }
                        } else if (num == RIGHT_CLOSE) {
                            LeftRightEndObserver leftRightEndObserver4 = (LeftRightEndObserver) objPoll;
                            this.rights.remove(Integer.valueOf(leftRightEndObserver4.index));
                            this.disposables.mo137938a(leftRightEndObserver4);
                        }
                    }
                }
                c34772a.clear();
            }
        }

        public void fail(Throwable th2, InterfaceC34352g0<?> interfaceC34352g0, C34772a<?> c34772a) {
            C34348a.m137958b(th2);
            ExceptionHelper.m138442a(this.error, th2);
            c34772a.clear();
            cancelAll();
            errorAll(interfaceC34352g0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class LeftRightEndObserver extends AtomicReference<InterfaceC34340b> implements InterfaceC34352g0<Object>, InterfaceC34340b {
        private static final long serialVersionUID = 1883890389173668373L;
        final int index;
        final boolean isLeft;
        final InterfaceC34609a parent;

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.parent.innerClose(this.isLeft, this);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.parent.innerCloseError(th2);
        }

        public LeftRightEndObserver(InterfaceC34609a interfaceC34609a, boolean z11, int i11) {
            this.parent = interfaceC34609a;
            this.isLeft = z11;
            this.index = i11;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(Object obj) {
            if (DisposableHelper.dispose(this)) {
                this.parent.innerClose(this.isLeft, this);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.setOnce(this, interfaceC34340b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class LeftRightObserver extends AtomicReference<InterfaceC34340b> implements InterfaceC34352g0<Object>, InterfaceC34340b {
        private static final long serialVersionUID = 1883890389173668373L;
        final boolean isLeft;
        final InterfaceC34609a parent;

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.parent.innerComplete(this);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.parent.innerError(th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(Object obj) {
            this.parent.innerValue(this.isLeft, obj);
        }

        public LeftRightObserver(InterfaceC34609a interfaceC34609a, boolean z11) {
            this.parent = interfaceC34609a;
            this.isLeft = z11;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.setOnce(this, interfaceC34340b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableGroupJoin$a */
    public interface InterfaceC34609a {
        void innerClose(boolean z11, LeftRightEndObserver leftRightEndObserver);

        void innerCloseError(Throwable th2);

        void innerComplete(LeftRightObserver leftRightObserver);

        void innerError(Throwable th2);

        void innerValue(boolean z11, Object obj);
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super R> interfaceC34352g0) {
        GroupJoinDisposable groupJoinDisposable = new GroupJoinDisposable(interfaceC34352g0, this.f131030c, this.f131031d, this.f131032e);
        interfaceC34352g0.onSubscribe(groupJoinDisposable);
        LeftRightObserver leftRightObserver = new LeftRightObserver(groupJoinDisposable, true);
        groupJoinDisposable.disposables.mo137940c(leftRightObserver);
        LeftRightObserver leftRightObserver2 = new LeftRightObserver(groupJoinDisposable, false);
        groupJoinDisposable.disposables.mo137940c(leftRightObserver2);
        this.f131219a.subscribe(leftRightObserver);
        this.f131029b.subscribe(leftRightObserver2);
    }

    public ObservableGroupJoin(InterfaceC34344e0<TLeft> interfaceC34344e0, InterfaceC34344e0<? extends TRight> interfaceC34344e02, InterfaceC39440o<? super TLeft, ? extends InterfaceC34344e0<TLeftEnd>> interfaceC39440o, InterfaceC39440o<? super TRight, ? extends InterfaceC34344e0<TRightEnd>> interfaceC39440o2, InterfaceC39428c<? super TLeft, ? super AbstractC34882z<TRight>, ? extends R> interfaceC39428c) {
        super(interfaceC34344e0);
        this.f131029b = interfaceC34344e02;
        this.f131030c = interfaceC39440o;
        this.f131031d = interfaceC39440o2;
        this.f131032e = interfaceC39428c;
    }
}
