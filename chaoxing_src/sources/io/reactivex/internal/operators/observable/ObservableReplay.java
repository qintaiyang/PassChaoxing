package io.reactivex.internal.operators.observable;

import androidx.camera.view.C0959k;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34354h0;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.schedulers.C34866d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import r40.InterfaceC39432g;
import r40.InterfaceC39440o;
import s40.InterfaceC39990c;
import t40.InterfaceC40183g;
import u40.AbstractC40440a;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableReplay<T> extends AbstractC40440a<T> implements InterfaceC40183g<T>, InterfaceC39990c {

    /* renamed from: e */
    public static final InterfaceC34628a f131096e = new C34636i();

    /* renamed from: a */
    public final InterfaceC34344e0<T> f131097a;

    /* renamed from: b */
    public final AtomicReference<ReplayObserver<T>> f131098b;

    /* renamed from: c */
    public final InterfaceC34628a<T> f131099c;

    /* renamed from: d */
    public final InterfaceC34344e0<T> f131100d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class BoundedReplayBuffer<T> extends AtomicReference<Node> implements InterfaceC34632e<T> {
        private static final long serialVersionUID = 2346567790059478686L;
        int size;
        Node tail;

        public abstract void truncate();

        public final void addLast(Node node) {
            this.tail.set(node);
            this.tail = node;
            this.size++;
        }

        public boolean hasCompleted() {
            Object obj = this.tail.value;
            return obj != null && NotificationLite.isComplete(leaveTransform(obj));
        }

        public boolean hasError() {
            Object obj = this.tail.value;
            return obj != null && NotificationLite.isError(leaveTransform(obj));
        }

        public BoundedReplayBuffer() {
            Node node = new Node(null);
            this.tail = node;
            set(node);
        }

        public final void collect(Collection<? super T> collection) {
            Node head = getHead();
            while (true) {
                head = head.get();
                if (head != null) {
                    Object objLeaveTransform = leaveTransform(head.value);
                    if (!NotificationLite.isComplete(objLeaveTransform) && !NotificationLite.isError(objLeaveTransform)) {
                        collection.add((Object) NotificationLite.getValue(objLeaveTransform));
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.InterfaceC34632e
        public final void complete() {
            addLast(new Node(enterTransform(NotificationLite.complete())));
            truncateFinal();
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.InterfaceC34632e
        public final void error(Throwable th2) {
            addLast(new Node(enterTransform(NotificationLite.error(th2))));
            truncateFinal();
        }

        public Node getHead() {
            return get();
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.InterfaceC34632e
        public final void next(T t11) {
            addLast(new Node(enterTransform(NotificationLite.next(t11))));
            truncate();
        }

        public final void removeFirst() {
            this.size--;
            setFirst(get().get());
        }

        public final void removeSome(int i11) {
            Node node = get();
            while (i11 > 0) {
                node = node.get();
                i11--;
                this.size--;
            }
            setFirst(node);
            Node node2 = get();
            if (node2.get() == null) {
                this.tail = node2;
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.InterfaceC34632e
        public final void replay(InnerDisposable<T> innerDisposable) {
            if (innerDisposable.getAndIncrement() == 0) {
                int iAddAndGet = 1;
                do {
                    Node head = (Node) innerDisposable.index();
                    if (head == null) {
                        head = getHead();
                        innerDisposable.index = head;
                    }
                    while (!innerDisposable.isDisposed()) {
                        Node node = head.get();
                        if (node != null) {
                            if (NotificationLite.accept(leaveTransform(node.value), innerDisposable.child)) {
                                innerDisposable.index = null;
                                return;
                            }
                            head = node;
                        } else {
                            innerDisposable.index = head;
                            iAddAndGet = innerDisposable.addAndGet(-iAddAndGet);
                        }
                    }
                    innerDisposable.index = null;
                    return;
                } while (iAddAndGet != 0);
            }
        }

        public final void setFirst(Node node) {
            set(node);
        }

        public final void trimHead() {
            Node node = get();
            if (node.value != null) {
                Node node2 = new Node(null);
                node2.lazySet(node.get());
                set(node2);
            }
        }

        public void truncateFinal() {
            trimHead();
        }

        public Object enterTransform(Object obj) {
            return obj;
        }

        public Object leaveTransform(Object obj) {
            return obj;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class InnerDisposable<T> extends AtomicInteger implements InterfaceC34340b {
        private static final long serialVersionUID = 2728361546769921047L;
        volatile boolean cancelled;
        final InterfaceC34352g0<? super T> child;
        Object index;
        final ReplayObserver<T> parent;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.parent.remove(this);
            this.index = null;
        }

        public <U> U index() {
            return (U) this.index;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.cancelled;
        }

        public InnerDisposable(ReplayObserver<T> replayObserver, InterfaceC34352g0<? super T> interfaceC34352g0) {
            this.parent = replayObserver;
            this.child = interfaceC34352g0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ReplayObserver<T> extends AtomicReference<InterfaceC34340b> implements InterfaceC34352g0<T>, InterfaceC34340b {
        static final InnerDisposable[] EMPTY = new InnerDisposable[0];
        static final InnerDisposable[] TERMINATED = new InnerDisposable[0];
        private static final long serialVersionUID = -533785617179540163L;
        final InterfaceC34632e<T> buffer;
        boolean done;
        final AtomicReference<InnerDisposable[]> observers = new AtomicReference<>(EMPTY);
        final AtomicBoolean shouldConnect = new AtomicBoolean();

        public boolean add(InnerDisposable<T> innerDisposable) {
            InnerDisposable[] innerDisposableArr;
            InnerDisposable[] innerDisposableArr2;
            do {
                innerDisposableArr = this.observers.get();
                if (innerDisposableArr == TERMINATED) {
                    return false;
                }
                int length = innerDisposableArr.length;
                innerDisposableArr2 = new InnerDisposable[length + 1];
                System.arraycopy(innerDisposableArr, 0, innerDisposableArr2, 0, length);
                innerDisposableArr2[length] = innerDisposable;
            } while (!C0959k.m1530a(this.observers, innerDisposableArr, innerDisposableArr2));
            return true;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.observers.set(TERMINATED);
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.observers.get() == TERMINATED;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.buffer.complete();
            replayFinal();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (this.done) {
                C41128a.m166350Y(th2);
                return;
            }
            this.done = true;
            this.buffer.error(th2);
            replayFinal();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            if (this.done) {
                return;
            }
            this.buffer.next(t11);
            replay();
        }

        public void remove(InnerDisposable<T> innerDisposable) {
            InnerDisposable[] innerDisposableArr;
            InnerDisposable[] innerDisposableArr2;
            do {
                innerDisposableArr = this.observers.get();
                int length = innerDisposableArr.length;
                if (length == 0) {
                    return;
                }
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        i11 = -1;
                        break;
                    } else if (innerDisposableArr[i11].equals(innerDisposable)) {
                        break;
                    } else {
                        i11++;
                    }
                }
                if (i11 < 0) {
                    return;
                }
                if (length == 1) {
                    innerDisposableArr2 = EMPTY;
                } else {
                    InnerDisposable[] innerDisposableArr3 = new InnerDisposable[length - 1];
                    System.arraycopy(innerDisposableArr, 0, innerDisposableArr3, 0, i11);
                    System.arraycopy(innerDisposableArr, i11 + 1, innerDisposableArr3, i11, (length - i11) - 1);
                    innerDisposableArr2 = innerDisposableArr3;
                }
            } while (!C0959k.m1530a(this.observers, innerDisposableArr, innerDisposableArr2));
        }

        public void replay() {
            for (InnerDisposable<T> innerDisposable : this.observers.get()) {
                this.buffer.replay(innerDisposable);
            }
        }

        public void replayFinal() {
            for (InnerDisposable<T> innerDisposable : this.observers.getAndSet(TERMINATED)) {
                this.buffer.replay(innerDisposable);
            }
        }

        public ReplayObserver(InterfaceC34632e<T> interfaceC34632e) {
            this.buffer = interfaceC34632e;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.setOnce(this, interfaceC34340b)) {
                replay();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SizeAndTimeBoundReplayBuffer<T> extends BoundedReplayBuffer<T> {
        private static final long serialVersionUID = 3457957419649567404L;
        final int limit;
        final long maxAge;
        final AbstractC34354h0 scheduler;
        final TimeUnit unit;

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BoundedReplayBuffer
        public Object enterTransform(Object obj) {
            return new C34866d(obj, this.scheduler.mo137965e(this.unit), this.unit);
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BoundedReplayBuffer
        public Node getHead() {
            Node node;
            long jMo137965e = this.scheduler.mo137965e(this.unit) - this.maxAge;
            Node node2 = get();
            Node node3 = node2.get();
            while (true) {
                Node node4 = node3;
                node = node2;
                node2 = node4;
                if (node2 == null) {
                    break;
                }
                C34866d c34866d = (C34866d) node2.value;
                if (NotificationLite.isComplete(c34866d.m138683d()) || NotificationLite.isError(c34866d.m138683d()) || c34866d.m138680a() > jMo137965e) {
                    break;
                }
                node3 = node2.get();
            }
            return node;
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BoundedReplayBuffer
        public Object leaveTransform(Object obj) {
            return ((C34866d) obj).m138683d();
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BoundedReplayBuffer
        public void truncate() {
            Node node;
            long jMo137965e = this.scheduler.mo137965e(this.unit) - this.maxAge;
            Node node2 = get();
            Node node3 = node2.get();
            int i11 = 0;
            while (true) {
                Node node4 = node3;
                node = node2;
                node2 = node4;
                if (node2 == null) {
                    break;
                }
                int i12 = this.size;
                if (i12 > this.limit && i12 > 1) {
                    i11++;
                    this.size = i12 - 1;
                    node3 = node2.get();
                } else {
                    if (((C34866d) node2.value).m138680a() > jMo137965e) {
                        break;
                    }
                    i11++;
                    this.size--;
                    node3 = node2.get();
                }
            }
            if (i11 != 0) {
                setFirst(node);
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BoundedReplayBuffer
        public void truncateFinal() {
            Node node;
            long jMo137965e = this.scheduler.mo137965e(this.unit) - this.maxAge;
            Node node2 = get();
            Node node3 = node2.get();
            int i11 = 0;
            while (true) {
                Node node4 = node3;
                node = node2;
                node2 = node4;
                if (node2 == null || this.size <= 1 || ((C34866d) node2.value).m138680a() > jMo137965e) {
                    break;
                }
                i11++;
                this.size--;
                node3 = node2.get();
            }
            if (i11 != 0) {
                setFirst(node);
            }
        }

        public SizeAndTimeBoundReplayBuffer(int i11, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
            this.scheduler = abstractC34354h0;
            this.limit = i11;
            this.maxAge = j11;
            this.unit = timeUnit;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SizeBoundReplayBuffer<T> extends BoundedReplayBuffer<T> {
        private static final long serialVersionUID = -5898283885385201806L;
        final int limit;

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BoundedReplayBuffer
        public void truncate() {
            if (this.size > this.limit) {
                removeFirst();
            }
        }

        public SizeBoundReplayBuffer(int i11) {
            this.limit = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableReplay$a */
    public interface InterfaceC34628a<T> {
        InterfaceC34632e<T> call();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableReplay$b */
    public static final class C34629b<R> implements InterfaceC39432g<InterfaceC34340b> {

        /* renamed from: a */
        public final ObserverResourceWrapper<R> f131101a;

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(InterfaceC34340b interfaceC34340b) {
            this.f131101a.setResource(interfaceC34340b);
        }

        public C34629b(ObserverResourceWrapper<R> observerResourceWrapper) {
            this.f131101a = observerResourceWrapper;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableReplay$c */
    public static final class C34630c<R, U> extends AbstractC34882z<R> {

        /* renamed from: a */
        public final Callable<? extends AbstractC40440a<U>> f131102a;

        /* renamed from: b */
        public final InterfaceC39440o<? super AbstractC34882z<U>, ? extends InterfaceC34344e0<R>> f131103b;

        @Override // io.reactivex.AbstractC34882z
        public void subscribeActual(InterfaceC34352g0<? super R> interfaceC34352g0) {
            try {
                AbstractC40440a abstractC40440a = (AbstractC40440a) C34394a.m138170g(this.f131102a.call(), "The connectableFactory returned a null ConnectableObservable");
                InterfaceC34344e0 interfaceC34344e0 = (InterfaceC34344e0) C34394a.m138170g(this.f131103b.apply(abstractC40440a), "The selector returned a null ObservableSource");
                ObserverResourceWrapper observerResourceWrapper = new ObserverResourceWrapper(interfaceC34352g0);
                interfaceC34344e0.subscribe(observerResourceWrapper);
                abstractC40440a.mo138325j(new C34629b(observerResourceWrapper));
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                EmptyDisposable.error(th2, interfaceC34352g0);
            }
        }

        public C34630c(Callable<? extends AbstractC40440a<U>> callable, InterfaceC39440o<? super AbstractC34882z<U>, ? extends InterfaceC34344e0<R>> interfaceC39440o) {
            this.f131102a = callable;
            this.f131103b = interfaceC39440o;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableReplay$d */
    public static final class C34631d<T> extends AbstractC40440a<T> {

        /* renamed from: a */
        public final AbstractC40440a<T> f131104a;

        /* renamed from: b */
        public final AbstractC34882z<T> f131105b;

        @Override // u40.AbstractC40440a
        /* renamed from: j */
        public void mo138325j(InterfaceC39432g<? super InterfaceC34340b> interfaceC39432g) {
            this.f131104a.mo138325j(interfaceC39432g);
        }

        @Override // io.reactivex.AbstractC34882z
        public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
            this.f131105b.subscribe(interfaceC34352g0);
        }

        public C34631d(AbstractC40440a<T> abstractC40440a, AbstractC34882z<T> abstractC34882z) {
            this.f131104a = abstractC40440a;
            this.f131105b = abstractC34882z;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableReplay$e */
    public interface InterfaceC34632e<T> {
        void complete();

        void error(Throwable th2);

        void next(T t11);

        void replay(InnerDisposable<T> innerDisposable);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableReplay$g */
    public static final class C34634g<T> implements InterfaceC34344e0<T> {

        /* renamed from: a */
        public final AtomicReference<ReplayObserver<T>> f131107a;

        /* renamed from: b */
        public final InterfaceC34628a<T> f131108b;

        @Override // io.reactivex.InterfaceC34344e0
        public void subscribe(InterfaceC34352g0<? super T> interfaceC34352g0) {
            ReplayObserver<T> replayObserver;
            while (true) {
                replayObserver = this.f131107a.get();
                if (replayObserver != null) {
                    break;
                }
                ReplayObserver<T> replayObserver2 = new ReplayObserver<>(this.f131108b.call());
                if (C0959k.m1530a(this.f131107a, null, replayObserver2)) {
                    replayObserver = replayObserver2;
                    break;
                }
            }
            InnerDisposable<T> innerDisposable = new InnerDisposable<>(replayObserver, interfaceC34352g0);
            interfaceC34352g0.onSubscribe(innerDisposable);
            replayObserver.add(innerDisposable);
            if (innerDisposable.isDisposed()) {
                replayObserver.remove(innerDisposable);
            } else {
                replayObserver.buffer.replay(innerDisposable);
            }
        }

        public C34634g(AtomicReference<ReplayObserver<T>> atomicReference, InterfaceC34628a<T> interfaceC34628a) {
            this.f131107a = atomicReference;
            this.f131108b = interfaceC34628a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Node extends AtomicReference<Node> {
        private static final long serialVersionUID = 245354315435971818L;
        final Object value;

        public Node(Object obj) {
            this.value = obj;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class UnboundedReplayBuffer<T> extends ArrayList<Object> implements InterfaceC34632e<T> {
        private static final long serialVersionUID = 7063189396499112664L;
        volatile int size;

        public UnboundedReplayBuffer(int i11) {
            super(i11);
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.InterfaceC34632e
        public void complete() {
            add(NotificationLite.complete());
            this.size++;
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.InterfaceC34632e
        public void error(Throwable th2) {
            add(NotificationLite.error(th2));
            this.size++;
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.InterfaceC34632e
        public void next(T t11) {
            add(NotificationLite.next(t11));
            this.size++;
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.InterfaceC34632e
        public void replay(InnerDisposable<T> innerDisposable) {
            int iIntValue;
            if (innerDisposable.getAndIncrement() == 0) {
                InterfaceC34352g0<? super T> interfaceC34352g0 = innerDisposable.child;
                int iAddAndGet = 1;
                while (!innerDisposable.isDisposed()) {
                    int i11 = this.size;
                    Integer num = (Integer) innerDisposable.index();
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    while (iIntValue < i11) {
                        if (!NotificationLite.accept(get(iIntValue), interfaceC34352g0) && !innerDisposable.isDisposed()) {
                            iIntValue++;
                        } else {
                            return;
                        }
                    }
                    innerDisposable.index = Integer.valueOf(iIntValue);
                    iAddAndGet = innerDisposable.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.reactivex.internal.operators.observable.ObservableReplay$f */
    public static final class C34633f<T> implements InterfaceC34628a<T> {

        /* renamed from: a */
        public final int f131106a;

        public C34633f(int i11) {
            this.f131106a = i11;
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.InterfaceC34628a
        public InterfaceC34632e<T> call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            SizeBoundReplayBuffer sizeBoundReplayBuffer = new SizeBoundReplayBuffer(this.f131106a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return sizeBoundReplayBuffer;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.reactivex.internal.operators.observable.ObservableReplay$h */
    public static final class C34635h<T> implements InterfaceC34628a<T> {

        /* renamed from: a */
        public final int f131109a;

        /* renamed from: b */
        public final long f131110b;

        /* renamed from: c */
        public final TimeUnit f131111c;

        /* renamed from: d */
        public final AbstractC34354h0 f131112d;

        public C34635h(int i11, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
            this.f131109a = i11;
            this.f131110b = j11;
            this.f131111c = timeUnit;
            this.f131112d = abstractC34354h0;
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.InterfaceC34628a
        public InterfaceC34632e<T> call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            SizeAndTimeBoundReplayBuffer sizeAndTimeBoundReplayBuffer = new SizeAndTimeBoundReplayBuffer(this.f131109a, this.f131110b, this.f131111c, this.f131112d);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return sizeAndTimeBoundReplayBuffer;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.reactivex.internal.operators.observable.ObservableReplay$i */
    public static final class C34636i implements InterfaceC34628a<Object> {
        @Override // io.reactivex.internal.operators.observable.ObservableReplay.InterfaceC34628a
        public InterfaceC34632e<Object> call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            UnboundedReplayBuffer unboundedReplayBuffer = new UnboundedReplayBuffer(16);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return unboundedReplayBuffer;
        }
    }

    /* renamed from: t */
    public static <T> AbstractC40440a<T> m138335t(InterfaceC34344e0<T> interfaceC34344e0, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, int i11) {
        return m138336u(interfaceC34344e0, new C34635h(i11, j11, timeUnit, abstractC34354h0));
    }

    /* renamed from: u */
    public static <T> AbstractC40440a<T> m138336u(InterfaceC34344e0<T> interfaceC34344e0, InterfaceC34628a<T> interfaceC34628a) {
        AtomicReference atomicReference = new AtomicReference();
        return C41128a.m166346U(new ObservableReplay(new C34634g(atomicReference, interfaceC34628a), interfaceC34344e0, atomicReference, interfaceC34628a));
    }

    /* renamed from: v */
    public static <T> AbstractC40440a<T> m138337v(InterfaceC34344e0<? extends T> interfaceC34344e0) {
        return m138336u(interfaceC34344e0, f131096e);
    }

    /* renamed from: w */
    public static <U, R> AbstractC34882z<R> m138338w(Callable<? extends AbstractC40440a<U>> callable, InterfaceC39440o<? super AbstractC34882z<U>, ? extends InterfaceC34344e0<R>> interfaceC39440o) {
        return C41128a.m166343R(new C34630c(callable, interfaceC39440o));
    }

    @Override // s40.InterfaceC39990c
    /* renamed from: b */
    public void mo138230b(InterfaceC34340b interfaceC34340b) {
        C0959k.m1530a(this.f131098b, (ReplayObserver) interfaceC34340b, null);
    }

    @Override // u40.AbstractC40440a
    /* renamed from: j */
    public void mo138325j(InterfaceC39432g<? super InterfaceC34340b> interfaceC39432g) {
        ReplayObserver<T> replayObserver;
        while (true) {
            replayObserver = this.f131098b.get();
            if (replayObserver != null && !replayObserver.isDisposed()) {
                break;
            }
            ReplayObserver<T> replayObserver2 = new ReplayObserver<>(this.f131099c.call());
            if (C0959k.m1530a(this.f131098b, replayObserver, replayObserver2)) {
                replayObserver = replayObserver2;
                break;
            }
        }
        boolean z11 = !replayObserver.shouldConnect.get() && replayObserver.shouldConnect.compareAndSet(false, true);
        try {
            interfaceC39432g.accept(replayObserver);
            if (z11) {
                this.f131097a.subscribe(replayObserver);
            }
        } catch (Throwable th2) {
            if (z11) {
                replayObserver.shouldConnect.compareAndSet(true, false);
            }
            C34348a.m137958b(th2);
            throw ExceptionHelper.m138447f(th2);
        }
    }

    @Override // t40.InterfaceC40183g
    public InterfaceC34344e0<T> source() {
        return this.f131097a;
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        this.f131100d.subscribe(interfaceC34352g0);
    }

    public ObservableReplay(InterfaceC34344e0<T> interfaceC34344e0, InterfaceC34344e0<T> interfaceC34344e02, AtomicReference<ReplayObserver<T>> atomicReference, InterfaceC34628a<T> interfaceC34628a) {
        this.f131100d = interfaceC34344e0;
        this.f131097a = interfaceC34344e02;
        this.f131098b = atomicReference;
        this.f131099c = interfaceC34628a;
    }

    /* renamed from: r */
    public static <T> AbstractC40440a<T> m138333r(InterfaceC34344e0<T> interfaceC34344e0, int i11) {
        if (i11 == Integer.MAX_VALUE) {
            return m138337v(interfaceC34344e0);
        }
        return m138336u(interfaceC34344e0, new C34633f(i11));
    }

    /* renamed from: s */
    public static <T> AbstractC40440a<T> m138334s(InterfaceC34344e0<T> interfaceC34344e0, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return m138335t(interfaceC34344e0, j11, timeUnit, abstractC34354h0, Integer.MAX_VALUE);
    }

    /* renamed from: x */
    public static <T> AbstractC40440a<T> m138339x(AbstractC40440a<T> abstractC40440a, AbstractC34354h0 abstractC34354h0) {
        return C41128a.m166346U(new C34631d(abstractC40440a, abstractC40440a.observeOn(abstractC34354h0)));
    }
}
