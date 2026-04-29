package io.reactivex.subjects;

import androidx.camera.view.C0959k;
import io.reactivex.AbstractC34354h0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.util.NotificationLite;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p40.InterfaceC38907c;
import p40.InterfaceC38909e;
import p40.InterfaceC38910f;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ReplaySubject<T> extends AbstractC34870c<T> {

    /* renamed from: d */
    public static final ReplayDisposable[] f132202d = new ReplayDisposable[0];

    /* renamed from: e */
    public static final ReplayDisposable[] f132203e = new ReplayDisposable[0];

    /* renamed from: f */
    public static final Object[] f132204f = new Object[0];

    /* renamed from: a */
    public final InterfaceC34867a<T> f132205a;

    /* renamed from: b */
    public final AtomicReference<ReplayDisposable<T>[]> f132206b = new AtomicReference<>(f132202d);

    /* renamed from: c */
    public boolean f132207c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ReplayDisposable<T> extends AtomicInteger implements InterfaceC34340b {
        private static final long serialVersionUID = 466549804534799122L;
        volatile boolean cancelled;
        final InterfaceC34352g0<? super T> downstream;
        Object index;
        final ReplaySubject<T> state;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.state.m138729x(this);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.cancelled;
        }

        public ReplayDisposable(InterfaceC34352g0<? super T> interfaceC34352g0, ReplaySubject<T> replaySubject) {
            this.downstream = interfaceC34352g0;
            this.state = replaySubject;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SizeAndTimeBoundReplayBuffer<T> extends AtomicReference<Object> implements InterfaceC34867a<T> {
        private static final long serialVersionUID = -8056260896137901749L;
        volatile boolean done;
        volatile TimedNode<Object> head;
        final long maxAge;
        final int maxSize;
        final AbstractC34354h0 scheduler;
        int size;
        TimedNode<Object> tail;
        final TimeUnit unit;

        @Override // io.reactivex.subjects.ReplaySubject.InterfaceC34867a
        public int size() {
            return size(getHead());
        }

        @Override // io.reactivex.subjects.ReplaySubject.InterfaceC34867a
        public void add(T t11) {
            TimedNode<Object> timedNode = new TimedNode<>(t11, this.scheduler.mo137965e(this.unit));
            TimedNode<Object> timedNode2 = this.tail;
            this.tail = timedNode;
            this.size++;
            timedNode2.set(timedNode);
            trim();
        }

        @Override // io.reactivex.subjects.ReplaySubject.InterfaceC34867a
        public void addFinal(Object obj) {
            TimedNode<Object> timedNode = new TimedNode<>(obj, Long.MAX_VALUE);
            TimedNode<Object> timedNode2 = this.tail;
            this.tail = timedNode;
            this.size++;
            timedNode2.lazySet(timedNode);
            trimFinal();
            this.done = true;
        }

        public TimedNode<Object> getHead() {
            TimedNode<Object> timedNode;
            TimedNode<Object> timedNode2 = this.head;
            long jMo137965e = this.scheduler.mo137965e(this.unit) - this.maxAge;
            TimedNode<T> timedNode3 = timedNode2.get();
            while (true) {
                TimedNode<T> timedNode4 = timedNode3;
                timedNode = timedNode2;
                timedNode2 = timedNode4;
                if (timedNode2 == null || timedNode2.time > jMo137965e) {
                    break;
                }
                timedNode3 = timedNode2.get();
            }
            return timedNode;
        }

        @Override // io.reactivex.subjects.ReplaySubject.InterfaceC34867a
        @InterfaceC38910f
        public T getValue() {
            T t11;
            TimedNode<Object> timedNode = this.head;
            TimedNode<Object> timedNode2 = null;
            while (true) {
                TimedNode<T> timedNode3 = timedNode.get();
                if (timedNode3 == null) {
                    break;
                }
                timedNode2 = timedNode;
                timedNode = timedNode3;
            }
            if (timedNode.time >= this.scheduler.mo137965e(this.unit) - this.maxAge && (t11 = (T) timedNode.value) != null) {
                return (NotificationLite.isComplete(t11) || NotificationLite.isError(t11)) ? (T) timedNode2.value : t11;
            }
            return null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0023, code lost:
        
            return r0;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int size(TimedNode<Object> timedNode) {
            int i11 = 0;
            while (true) {
                if (i11 == Integer.MAX_VALUE) {
                    break;
                }
                TimedNode<T> timedNode2 = timedNode.get();
                if (timedNode2 == null) {
                    Object obj = timedNode.value;
                    if (NotificationLite.isComplete(obj) || NotificationLite.isError(obj)) {
                        return i11 - 1;
                    }
                } else {
                    i11++;
                    timedNode = timedNode2;
                }
            }
        }

        public void trim() {
            int i11 = this.size;
            if (i11 > this.maxSize) {
                this.size = i11 - 1;
                this.head = this.head.get();
            }
            long jMo137965e = this.scheduler.mo137965e(this.unit) - this.maxAge;
            TimedNode<Object> timedNode = this.head;
            while (this.size > 1) {
                TimedNode<T> timedNode2 = timedNode.get();
                if (timedNode2 == null) {
                    this.head = timedNode;
                    return;
                } else if (timedNode2.time > jMo137965e) {
                    this.head = timedNode;
                    return;
                } else {
                    this.size--;
                    timedNode = timedNode2;
                }
            }
            this.head = timedNode;
        }

        public void trimFinal() {
            long jMo137965e = this.scheduler.mo137965e(this.unit) - this.maxAge;
            TimedNode<Object> timedNode = this.head;
            while (true) {
                TimedNode<T> timedNode2 = timedNode.get();
                if (timedNode2.get() == null) {
                    if (timedNode.value == null) {
                        this.head = timedNode;
                        return;
                    }
                    TimedNode<Object> timedNode3 = new TimedNode<>(null, 0L);
                    timedNode3.lazySet(timedNode.get());
                    this.head = timedNode3;
                    return;
                }
                if (timedNode2.time > jMo137965e) {
                    if (timedNode.value == null) {
                        this.head = timedNode;
                        return;
                    }
                    TimedNode<Object> timedNode4 = new TimedNode<>(null, 0L);
                    timedNode4.lazySet(timedNode.get());
                    this.head = timedNode4;
                    return;
                }
                timedNode = timedNode2;
            }
        }

        @Override // io.reactivex.subjects.ReplaySubject.InterfaceC34867a
        public void trimHead() {
            TimedNode<Object> timedNode = this.head;
            if (timedNode.value != null) {
                TimedNode<Object> timedNode2 = new TimedNode<>(null, 0L);
                timedNode2.lazySet(timedNode.get());
                this.head = timedNode2;
            }
        }

        public SizeAndTimeBoundReplayBuffer(int i11, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
            this.maxSize = C34394a.m138171h(i11, "maxSize");
            this.maxAge = C34394a.m138172i(j11, "maxAge");
            this.unit = (TimeUnit) C34394a.m138170g(timeUnit, "unit is null");
            this.scheduler = (AbstractC34354h0) C34394a.m138170g(abstractC34354h0, "scheduler is null");
            TimedNode<Object> timedNode = new TimedNode<>(null, 0L);
            this.tail = timedNode;
            this.head = timedNode;
        }

        @Override // io.reactivex.subjects.ReplaySubject.InterfaceC34867a
        public T[] getValues(T[] tArr) {
            TimedNode<T> head = getHead();
            int size = size(head);
            if (size == 0) {
                if (tArr.length != 0) {
                    tArr[0] = null;
                }
                return tArr;
            }
            if (tArr.length < size) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), size));
            }
            for (int i11 = 0; i11 != size; i11++) {
                head = head.get();
                tArr[i11] = head.value;
            }
            if (tArr.length > size) {
                tArr[size] = null;
            }
            return tArr;
        }

        @Override // io.reactivex.subjects.ReplaySubject.InterfaceC34867a
        public void replay(ReplayDisposable<T> replayDisposable) {
            if (replayDisposable.getAndIncrement() == 0) {
                InterfaceC34352g0<? super T> interfaceC34352g0 = replayDisposable.downstream;
                TimedNode<Object> head = (TimedNode) replayDisposable.index;
                if (head == null) {
                    head = getHead();
                }
                int iAddAndGet = 1;
                while (!replayDisposable.cancelled) {
                    while (!replayDisposable.cancelled) {
                        TimedNode<T> timedNode = head.get();
                        if (timedNode == null) {
                            if (head.get() == null) {
                                replayDisposable.index = head;
                                iAddAndGet = replayDisposable.addAndGet(-iAddAndGet);
                                if (iAddAndGet == 0) {
                                    return;
                                }
                            }
                        } else {
                            T t11 = timedNode.value;
                            if (this.done && timedNode.get() == null) {
                                if (NotificationLite.isComplete(t11)) {
                                    interfaceC34352g0.onComplete();
                                } else {
                                    interfaceC34352g0.onError(NotificationLite.getError(t11));
                                }
                                replayDisposable.index = null;
                                replayDisposable.cancelled = true;
                                return;
                            }
                            interfaceC34352g0.onNext(t11);
                            head = timedNode;
                        }
                    }
                    replayDisposable.index = null;
                    return;
                }
                replayDisposable.index = null;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SizeBoundReplayBuffer<T> extends AtomicReference<Object> implements InterfaceC34867a<T> {
        private static final long serialVersionUID = 1107649250281456395L;
        volatile boolean done;
        volatile Node<Object> head;
        final int maxSize;
        int size;
        Node<Object> tail;

        @Override // io.reactivex.subjects.ReplaySubject.InterfaceC34867a
        public void add(T t11) {
            Node<Object> node = new Node<>(t11);
            Node<Object> node2 = this.tail;
            this.tail = node;
            this.size++;
            node2.set(node);
            trim();
        }

        @Override // io.reactivex.subjects.ReplaySubject.InterfaceC34867a
        public void addFinal(Object obj) {
            Node<Object> node = new Node<>(obj);
            Node<Object> node2 = this.tail;
            this.tail = node;
            this.size++;
            node2.lazySet(node);
            trimHead();
            this.done = true;
        }

        @Override // io.reactivex.subjects.ReplaySubject.InterfaceC34867a
        @InterfaceC38910f
        public T getValue() {
            Node<Object> node = this.head;
            Node<Object> node2 = null;
            while (true) {
                Node<T> node3 = node.get();
                if (node3 == null) {
                    break;
                }
                node2 = node;
                node = node3;
            }
            T t11 = (T) node.value;
            if (t11 == null) {
                return null;
            }
            return (NotificationLite.isComplete(t11) || NotificationLite.isError(t11)) ? (T) node2.value : t11;
        }

        @Override // io.reactivex.subjects.ReplaySubject.InterfaceC34867a
        public T[] getValues(T[] tArr) {
            Node<T> node = this.head;
            int size = size();
            if (size == 0) {
                if (tArr.length != 0) {
                    tArr[0] = null;
                }
                return tArr;
            }
            if (tArr.length < size) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), size));
            }
            for (int i11 = 0; i11 != size; i11++) {
                node = node.get();
                tArr[i11] = node.value;
            }
            if (tArr.length > size) {
                tArr[size] = null;
            }
            return tArr;
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0025, code lost:
        
            return r1;
         */
        @Override // io.reactivex.subjects.ReplaySubject.InterfaceC34867a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int size() {
            Node<Object> node = this.head;
            int i11 = 0;
            while (true) {
                if (i11 == Integer.MAX_VALUE) {
                    break;
                }
                Node<T> node2 = node.get();
                if (node2 == null) {
                    Object obj = node.value;
                    if (NotificationLite.isComplete(obj) || NotificationLite.isError(obj)) {
                        return i11 - 1;
                    }
                } else {
                    i11++;
                    node = node2;
                }
            }
        }

        public void trim() {
            int i11 = this.size;
            if (i11 > this.maxSize) {
                this.size = i11 - 1;
                this.head = this.head.get();
            }
        }

        @Override // io.reactivex.subjects.ReplaySubject.InterfaceC34867a
        public void trimHead() {
            Node<Object> node = this.head;
            if (node.value != null) {
                Node<Object> node2 = new Node<>(null);
                node2.lazySet(node.get());
                this.head = node2;
            }
        }

        public SizeBoundReplayBuffer(int i11) {
            this.maxSize = C34394a.m138171h(i11, "maxSize");
            Node<Object> node = new Node<>(null);
            this.tail = node;
            this.head = node;
        }

        @Override // io.reactivex.subjects.ReplaySubject.InterfaceC34867a
        public void replay(ReplayDisposable<T> replayDisposable) {
            if (replayDisposable.getAndIncrement() == 0) {
                InterfaceC34352g0<? super T> interfaceC34352g0 = replayDisposable.downstream;
                Node<Object> node = (Node) replayDisposable.index;
                if (node == null) {
                    node = this.head;
                }
                int iAddAndGet = 1;
                while (!replayDisposable.cancelled) {
                    Node<T> node2 = node.get();
                    if (node2 == null) {
                        if (node.get() != null) {
                            continue;
                        } else {
                            replayDisposable.index = node;
                            iAddAndGet = replayDisposable.addAndGet(-iAddAndGet);
                            if (iAddAndGet == 0) {
                                return;
                            }
                        }
                    } else {
                        T t11 = node2.value;
                        if (this.done && node2.get() == null) {
                            if (NotificationLite.isComplete(t11)) {
                                interfaceC34352g0.onComplete();
                            } else {
                                interfaceC34352g0.onError(NotificationLite.getError(t11));
                            }
                            replayDisposable.index = null;
                            replayDisposable.cancelled = true;
                            return;
                        }
                        interfaceC34352g0.onNext(t11);
                        node = node2;
                    }
                }
                replayDisposable.index = null;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class UnboundedReplayBuffer<T> extends AtomicReference<Object> implements InterfaceC34867a<T> {
        private static final long serialVersionUID = -733876083048047795L;
        final List<Object> buffer;
        volatile boolean done;
        volatile int size;

        @Override // io.reactivex.subjects.ReplaySubject.InterfaceC34867a
        public void add(T t11) {
            this.buffer.add(t11);
            this.size++;
        }

        @Override // io.reactivex.subjects.ReplaySubject.InterfaceC34867a
        public void addFinal(Object obj) {
            this.buffer.add(obj);
            trimHead();
            this.size++;
            this.done = true;
        }

        @Override // io.reactivex.subjects.ReplaySubject.InterfaceC34867a
        @InterfaceC38910f
        public T getValue() {
            int i11 = this.size;
            if (i11 == 0) {
                return null;
            }
            List<Object> list = this.buffer;
            T t11 = (T) list.get(i11 - 1);
            if (!NotificationLite.isComplete(t11) && !NotificationLite.isError(t11)) {
                return t11;
            }
            if (i11 == 1) {
                return null;
            }
            return (T) list.get(i11 - 2);
        }

        @Override // io.reactivex.subjects.ReplaySubject.InterfaceC34867a
        public T[] getValues(T[] tArr) {
            int i11 = this.size;
            if (i11 == 0) {
                if (tArr.length != 0) {
                    tArr[0] = null;
                }
                return tArr;
            }
            List<Object> list = this.buffer;
            Object obj = list.get(i11 - 1);
            if ((NotificationLite.isComplete(obj) || NotificationLite.isError(obj)) && i11 - 1 == 0) {
                if (tArr.length != 0) {
                    tArr[0] = null;
                }
                return tArr;
            }
            if (tArr.length < i11) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i11));
            }
            for (int i12 = 0; i12 < i11; i12++) {
                tArr[i12] = list.get(i12);
            }
            if (tArr.length > i11) {
                tArr[i11] = null;
            }
            return tArr;
        }

        @Override // io.reactivex.subjects.ReplaySubject.InterfaceC34867a
        public int size() {
            int i11 = this.size;
            if (i11 == 0) {
                return 0;
            }
            int i12 = i11 - 1;
            Object obj = this.buffer.get(i12);
            return (NotificationLite.isComplete(obj) || NotificationLite.isError(obj)) ? i12 : i11;
        }

        public UnboundedReplayBuffer(int i11) {
            this.buffer = new ArrayList(C34394a.m138171h(i11, "capacityHint"));
        }

        @Override // io.reactivex.subjects.ReplaySubject.InterfaceC34867a
        public void replay(ReplayDisposable<T> replayDisposable) {
            int iIntValue;
            int i11;
            if (replayDisposable.getAndIncrement() == 0) {
                List<Object> list = this.buffer;
                InterfaceC34352g0<? super T> interfaceC34352g0 = replayDisposable.downstream;
                Integer num = (Integer) replayDisposable.index;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                    replayDisposable.index = 0;
                }
                int iAddAndGet = 1;
                while (!replayDisposable.cancelled) {
                    int i12 = this.size;
                    while (i12 != iIntValue) {
                        if (replayDisposable.cancelled) {
                            replayDisposable.index = null;
                            return;
                        }
                        Object obj = list.get(iIntValue);
                        if (this.done && (i11 = iIntValue + 1) == i12 && i11 == (i12 = this.size)) {
                            if (NotificationLite.isComplete(obj)) {
                                interfaceC34352g0.onComplete();
                            } else {
                                interfaceC34352g0.onError(NotificationLite.getError(obj));
                            }
                            replayDisposable.index = null;
                            replayDisposable.cancelled = true;
                            return;
                        }
                        interfaceC34352g0.onNext(obj);
                        iIntValue++;
                    }
                    if (iIntValue == this.size) {
                        replayDisposable.index = Integer.valueOf(iIntValue);
                        iAddAndGet = replayDisposable.addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    }
                }
                replayDisposable.index = null;
            }
        }

        @Override // io.reactivex.subjects.ReplaySubject.InterfaceC34867a
        public void trimHead() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.subjects.ReplaySubject$a */
    public interface InterfaceC34867a<T> {
        void add(T t11);

        void addFinal(Object obj);

        boolean compareAndSet(Object obj, Object obj2);

        Object get();

        @InterfaceC38910f
        T getValue();

        T[] getValues(T[] tArr);

        void replay(ReplayDisposable<T> replayDisposable);

        int size();

        void trimHead();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Node<T> extends AtomicReference<Node<T>> {
        private static final long serialVersionUID = 6404226426336033100L;
        final T value;

        public Node(T t11) {
            this.value = t11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class TimedNode<T> extends AtomicReference<TimedNode<T>> {
        private static final long serialVersionUID = 6404226426336033100L;
        final long time;
        final T value;

        public TimedNode(T t11, long j11) {
            this.value = t11;
            this.time = j11;
        }
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: m */
    public static <T> ReplaySubject<T> m138716m() {
        return new ReplaySubject<>(new UnboundedReplayBuffer(16));
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: n */
    public static <T> ReplaySubject<T> m138717n(int i11) {
        return new ReplaySubject<>(new UnboundedReplayBuffer(i11));
    }

    /* renamed from: o */
    public static <T> ReplaySubject<T> m138718o() {
        return new ReplaySubject<>(new SizeBoundReplayBuffer(Integer.MAX_VALUE));
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: p */
    public static <T> ReplaySubject<T> m138719p(int i11) {
        return new ReplaySubject<>(new SizeBoundReplayBuffer(i11));
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: q */
    public static <T> ReplaySubject<T> m138720q(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return new ReplaySubject<>(new SizeAndTimeBoundReplayBuffer(Integer.MAX_VALUE, j11, timeUnit, abstractC34354h0));
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: r */
    public static <T> ReplaySubject<T> m138721r(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, int i11) {
        return new ReplaySubject<>(new SizeAndTimeBoundReplayBuffer(i11, j11, timeUnit, abstractC34354h0));
    }

    @Override // io.reactivex.subjects.AbstractC34870c
    @InterfaceC38910f
    /* renamed from: f */
    public Throwable mo138685f() {
        Object obj = this.f132205a.get();
        if (NotificationLite.isError(obj)) {
            return NotificationLite.getError(obj);
        }
        return null;
    }

    @Override // io.reactivex.subjects.AbstractC34870c
    /* renamed from: g */
    public boolean mo138686g() {
        return NotificationLite.isComplete(this.f132205a.get());
    }

    @Override // io.reactivex.subjects.AbstractC34870c
    /* renamed from: h */
    public boolean mo138687h() {
        return this.f132206b.get().length != 0;
    }

    @Override // io.reactivex.subjects.AbstractC34870c
    /* renamed from: i */
    public boolean mo138688i() {
        return NotificationLite.isError(this.f132205a.get());
    }

    /* renamed from: k */
    public boolean m138722k(ReplayDisposable<T> replayDisposable) {
        ReplayDisposable<T>[] replayDisposableArr;
        ReplayDisposable[] replayDisposableArr2;
        do {
            replayDisposableArr = this.f132206b.get();
            if (replayDisposableArr == f132203e) {
                return false;
            }
            int length = replayDisposableArr.length;
            replayDisposableArr2 = new ReplayDisposable[length + 1];
            System.arraycopy(replayDisposableArr, 0, replayDisposableArr2, 0, length);
            replayDisposableArr2[length] = replayDisposable;
        } while (!C0959k.m1530a(this.f132206b, replayDisposableArr, replayDisposableArr2));
        return true;
    }

    /* renamed from: l */
    public void m138723l() {
        this.f132205a.trimHead();
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onComplete() {
        if (this.f132207c) {
            return;
        }
        this.f132207c = true;
        Object objComplete = NotificationLite.complete();
        InterfaceC34867a<T> interfaceC34867a = this.f132205a;
        interfaceC34867a.addFinal(objComplete);
        for (ReplayDisposable<T> replayDisposable : m138731z(objComplete)) {
            interfaceC34867a.replay(replayDisposable);
        }
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onError(Throwable th2) {
        C34394a.m138170g(th2, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f132207c) {
            C41128a.m166350Y(th2);
            return;
        }
        this.f132207c = true;
        Object objError = NotificationLite.error(th2);
        InterfaceC34867a<T> interfaceC34867a = this.f132205a;
        interfaceC34867a.addFinal(objError);
        for (ReplayDisposable<T> replayDisposable : m138731z(objError)) {
            interfaceC34867a.replay(replayDisposable);
        }
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onNext(T t11) {
        C34394a.m138170g(t11, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f132207c) {
            return;
        }
        InterfaceC34867a<T> interfaceC34867a = this.f132205a;
        interfaceC34867a.add(t11);
        for (ReplayDisposable<T> replayDisposable : this.f132206b.get()) {
            interfaceC34867a.replay(replayDisposable);
        }
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onSubscribe(InterfaceC34340b interfaceC34340b) {
        if (this.f132207c) {
            interfaceC34340b.dispose();
        }
    }

    @InterfaceC38910f
    /* renamed from: s */
    public T m138724s() {
        return this.f132205a.getValue();
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        ReplayDisposable<T> replayDisposable = new ReplayDisposable<>(interfaceC34352g0, this);
        interfaceC34352g0.onSubscribe(replayDisposable);
        if (replayDisposable.cancelled) {
            return;
        }
        if (m138722k(replayDisposable) && replayDisposable.cancelled) {
            m138729x(replayDisposable);
        } else {
            this.f132205a.replay(replayDisposable);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: t */
    public Object[] m138725t() {
        Object[] objArr = f132204f;
        Object[] objArrM138726u = m138726u(objArr);
        return objArrM138726u == objArr ? new Object[0] : objArrM138726u;
    }

    /* renamed from: u */
    public T[] m138726u(T[] tArr) {
        return this.f132205a.getValues(tArr);
    }

    /* renamed from: v */
    public boolean m138727v() {
        return this.f132205a.size() != 0;
    }

    /* renamed from: w */
    public int m138728w() {
        return this.f132206b.get().length;
    }

    /* renamed from: x */
    public void m138729x(ReplayDisposable<T> replayDisposable) {
        ReplayDisposable<T>[] replayDisposableArr;
        ReplayDisposable[] replayDisposableArr2;
        do {
            replayDisposableArr = this.f132206b.get();
            if (replayDisposableArr == f132203e || replayDisposableArr == f132202d) {
                return;
            }
            int length = replayDisposableArr.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    i11 = -1;
                    break;
                } else if (replayDisposableArr[i11] == replayDisposable) {
                    break;
                } else {
                    i11++;
                }
            }
            if (i11 < 0) {
                return;
            }
            if (length == 1) {
                replayDisposableArr2 = f132202d;
            } else {
                ReplayDisposable[] replayDisposableArr3 = new ReplayDisposable[length - 1];
                System.arraycopy(replayDisposableArr, 0, replayDisposableArr3, 0, i11);
                System.arraycopy(replayDisposableArr, i11 + 1, replayDisposableArr3, i11, (length - i11) - 1);
                replayDisposableArr2 = replayDisposableArr3;
            }
        } while (!C0959k.m1530a(this.f132206b, replayDisposableArr, replayDisposableArr2));
    }

    /* renamed from: y */
    public int m138730y() {
        return this.f132205a.size();
    }

    /* renamed from: z */
    public ReplayDisposable<T>[] m138731z(Object obj) {
        return this.f132205a.compareAndSet(null, obj) ? this.f132206b.getAndSet(f132203e) : f132203e;
    }

    public ReplaySubject(InterfaceC34867a<T> interfaceC34867a) {
        this.f132205a = interfaceC34867a;
    }
}
