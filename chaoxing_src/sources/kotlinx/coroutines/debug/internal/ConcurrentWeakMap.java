package kotlinx.coroutines.debug.internal;

import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import e50.C32727a;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.C35487h2;
import kotlin.KotlinNothingValueException;
import kotlin.collections.AbstractC35383i;
import kotlin.collections.AbstractC35386j;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.debug.internal.ConcurrentWeakMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38939x;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;
import r50.InterfaceC39455d;
import r50.InterfaceC39458g;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nConcurrentWeakMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConcurrentWeakMap.kt\nkotlinx/coroutines/debug/internal/ConcurrentWeakMap\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,284:1\n1#2:285\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ConcurrentWeakMap<K, V> extends AbstractC35383i<K, V> {

    /* renamed from: b */
    @NotNull
    public static final AtomicIntegerFieldUpdater f136818b = AtomicIntegerFieldUpdater.newUpdater(ConcurrentWeakMap.class, "_size");

    /* renamed from: c */
    @NotNull
    public static final AtomicReferenceFieldUpdater f136819c = AtomicReferenceFieldUpdater.newUpdater(ConcurrentWeakMap.class, Object.class, "core");

    @InterfaceC38939x
    private volatile int _size;

    /* renamed from: a */
    @Nullable
    public final ReferenceQueue<K> f136820a;

    @InterfaceC38939x
    @Nullable
    private volatile Object core;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.debug.internal.ConcurrentWeakMap$a */
    public final class C36832a {

        /* renamed from: g */
        @NotNull
        public static final AtomicIntegerFieldUpdater f136821g = AtomicIntegerFieldUpdater.newUpdater(C36832a.class, TrackLoadSettingsAtom.TYPE);

        /* renamed from: a */
        public final int f136822a;

        /* renamed from: b */
        public final int f136823b;

        /* renamed from: c */
        public final int f136824c;

        /* renamed from: d */
        @NotNull
        public final AtomicReferenceArray f136825d;

        /* renamed from: e */
        @NotNull
        public final AtomicReferenceArray f136826e;

        @InterfaceC38939x
        private volatile int load;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @InterfaceC35673t0({"SMAP\nConcurrentWeakMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConcurrentWeakMap.kt\nkotlinx/coroutines/debug/internal/ConcurrentWeakMap$Core$KeyValueIterator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,284:1\n1#2:285\n*E\n"})
        /* renamed from: kotlinx.coroutines.debug.internal.ConcurrentWeakMap$a$a */
        public final class a<E> implements Iterator<E>, InterfaceC39455d {

            /* renamed from: a */
            @NotNull
            public final InterfaceC39214p<K, V, E> f136828a;

            /* renamed from: b */
            public int f136829b = -1;

            /* renamed from: c */
            public K f136830c;

            /* renamed from: d */
            public V f136831d;

            /* JADX WARN: Multi-variable type inference failed */
            public a(@NotNull InterfaceC39214p<? super K, ? super V, ? extends E> interfaceC39214p) {
                this.f136828a = interfaceC39214p;
                m151653a();
            }

            /* renamed from: a */
            public final void m151653a() {
                K k11;
                while (true) {
                    int i11 = this.f136829b + 1;
                    this.f136829b = i11;
                    if (i11 >= C36832a.this.f136822a) {
                        return;
                    }
                    C36848g c36848g = (C36848g) C36832a.this.f136825d.get(this.f136829b);
                    if (c36848g != null && (k11 = (K) c36848g.get()) != null) {
                        this.f136830c = k11;
                        Object obj = (V) C36832a.this.f136826e.get(this.f136829b);
                        if (obj instanceof C36849h) {
                            obj = (V) ((C36849h) obj).f136876a;
                        }
                        if (obj != null) {
                            this.f136831d = (V) obj;
                            return;
                        }
                    }
                }
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f136829b < C36832a.this.f136822a;
            }

            @Override // java.util.Iterator
            public E next() {
                if (this.f136829b >= C36832a.this.f136822a) {
                    throw new NoSuchElementException();
                }
                InterfaceC39214p<K, V, E> interfaceC39214p = this.f136828a;
                K k11 = this.f136830c;
                if (k11 == false) {
                    C35645f0.m144260S("key");
                    k11 = (K) C35487h2.f133515a;
                }
                V v11 = this.f136831d;
                if (v11 == false) {
                    C35645f0.m144260S("value");
                    v11 = (V) C35487h2.f133515a;
                }
                E e11 = (E) interfaceC39214p.invoke(k11, v11);
                m151653a();
                return e11;
            }

            @Override // java.util.Iterator
            @NotNull
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public Void remove() {
                C36843b.m151723e();
                throw new KotlinNothingValueException();
            }
        }

        public C36832a(int i11) {
            this.f136822a = i11;
            this.f136823b = Integer.numberOfLeadingZeros(i11) + 1;
            this.f136824c = (i11 * 2) / 3;
            this.f136825d = new AtomicReferenceArray(i11);
            this.f136826e = new AtomicReferenceArray(i11);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: i */
        public static /* synthetic */ Object m151644i(C36832a c36832a, Object obj, Object obj2, C36848g c36848g, int i11, Object obj3) {
            if ((i11 & 4) != 0) {
                c36848g = null;
            }
            return c36832a.m151649h(obj, obj2, c36848g);
        }

        /* renamed from: d */
        public final void m151645d(@NotNull C36848g<?> c36848g) {
            int iM151647f = m151647f(c36848g.f136875a);
            while (true) {
                C36848g<?> c36848g2 = (C36848g) this.f136825d.get(iM151647f);
                if (c36848g2 == null) {
                    return;
                }
                if (c36848g2 == c36848g) {
                    m151651k(iM151647f);
                    return;
                } else {
                    if (iM151647f == 0) {
                        iM151647f = this.f136822a;
                    }
                    iM151647f--;
                }
            }
        }

        @NotNull
        /* renamed from: g */
        public final <E> Iterator<E> m151648g(@NotNull InterfaceC39214p<? super K, ? super V, ? extends E> interfaceC39214p) {
            return new a(interfaceC39214p);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        /* renamed from: j */
        public final ConcurrentWeakMap<K, V>.C36832a m151650j() {
            int i11;
            Object obj;
            while (true) {
                ConcurrentWeakMap<K, V>.C36832a c36832a = (ConcurrentWeakMap<K, V>.C36832a) ConcurrentWeakMap.this.new C36832a(Integer.highestOneBit(C41577u.m168385u(ConcurrentWeakMap.this.size(), 4)) * 4);
                int i12 = this.f136822a;
                while (i11 < i12) {
                    C36848g c36848g = (C36848g) this.f136825d.get(i11);
                    Object obj2 = c36848g != null ? c36848g.get() : null;
                    if (c36848g != null && obj2 == null) {
                        m151651k(i11);
                    }
                    while (true) {
                        obj = this.f136826e.get(i11);
                        if (obj instanceof C36849h) {
                            obj = ((C36849h) obj).f136876a;
                            break;
                        }
                        if (C32727a.m133099a(this.f136826e, i11, obj, C36843b.m151722d(obj))) {
                            break;
                        }
                    }
                    i11 = (obj2 == null || obj == null || c36832a.m151649h(obj2, obj, c36848g) != C36843b.f136861c) ? i11 + 1 : 0;
                }
                return c36832a;
            }
        }

        /* renamed from: k */
        public final void m151651k(int i11) {
            Object obj;
            do {
                obj = this.f136826e.get(i11);
                if (obj == null || (obj instanceof C36849h)) {
                    return;
                }
            } while (!C32727a.m133099a(this.f136826e, i11, obj, null));
            ConcurrentWeakMap.this.m151638l();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Nullable
        /* renamed from: e */
        public final V m151646e(@NotNull K k11) {
            int iM151647f = m151647f(k11.hashCode());
            while (true) {
                C36848g c36848g = (C36848g) this.f136825d.get(iM151647f);
                if (c36848g == null) {
                    return null;
                }
                T t11 = c36848g.get();
                if (C35645f0.m144267g(k11, t11)) {
                    V v11 = (V) this.f136826e.get(iM151647f);
                    if (v11 instanceof C36849h) {
                        return (V) ((C36849h) v11).f136876a;
                    }
                    return v11;
                }
                if (t11 == 0) {
                    m151651k(iM151647f);
                }
                if (iM151647f == 0) {
                    iM151647f = this.f136822a;
                }
                iM151647f--;
            }
        }

        /* renamed from: f */
        public final int m151647f(int i11) {
            return (i11 * (-1640531527)) >>> this.f136823b;
        }

        @Nullable
        /* renamed from: h */
        public final Object m151649h(@NotNull K k11, @Nullable V v11, @Nullable C36848g<K> c36848g) {
            int i11;
            Object obj;
            int iM151647f = m151647f(k11.hashCode());
            boolean z11 = false;
            while (true) {
                C36848g c36848g2 = (C36848g) this.f136825d.get(iM151647f);
                if (c36848g2 == null) {
                    if (v11 == null) {
                        return null;
                    }
                    if (!z11) {
                        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f136821g;
                        do {
                            i11 = atomicIntegerFieldUpdater.get(this);
                            if (i11 >= this.f136824c) {
                                return C36843b.f136861c;
                            }
                        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i11, i11 + 1));
                        z11 = true;
                    }
                    if (c36848g == null) {
                        c36848g = new C36848g<>(k11, ConcurrentWeakMap.this.f136820a);
                    }
                    if (C32727a.m133099a(this.f136825d, iM151647f, null, c36848g)) {
                        break;
                    }
                } else {
                    T t11 = c36848g2.get();
                    if (C35645f0.m144267g(k11, t11)) {
                        if (z11) {
                            f136821g.decrementAndGet(this);
                        }
                    } else {
                        if (t11 == 0) {
                            m151651k(iM151647f);
                        }
                        if (iM151647f == 0) {
                            iM151647f = this.f136822a;
                        }
                        iM151647f--;
                    }
                }
            }
            do {
                obj = this.f136826e.get(iM151647f);
                if (obj instanceof C36849h) {
                    return C36843b.f136861c;
                }
            } while (!C32727a.m133099a(this.f136826e, iM151647f, obj, v11));
            return obj;
        }

        /* renamed from: l */
        public final void m151652l(AtomicIntegerFieldUpdater atomicIntegerFieldUpdater, InterfaceC39210l<? super Integer, Integer> interfaceC39210l, Object obj) {
            int i11;
            do {
                i11 = atomicIntegerFieldUpdater.get(obj);
            } while (!atomicIntegerFieldUpdater.compareAndSet(obj, i11, interfaceC39210l.invoke(Integer.valueOf(i11)).intValue()));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.debug.internal.ConcurrentWeakMap$b */
    public static final class C36833b<K, V> implements Map.Entry<K, V>, InterfaceC39458g.a {

        /* renamed from: a */
        public final K f136833a;

        /* renamed from: b */
        public final V f136834b;

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f136833a;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f136834b;
        }

        public C36833b(K k11, V v11) {
            this.f136833a = k11;
            this.f136834b = v11;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v11) {
            C36843b.m151723e();
            throw new KotlinNothingValueException();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.debug.internal.ConcurrentWeakMap$c */
    public final class C36834c<E> extends AbstractC35386j<E> {

        /* renamed from: a */
        @NotNull
        public final InterfaceC39214p<K, V, E> f136835a;

        /* JADX WARN: Multi-variable type inference failed */
        public C36834c(@NotNull InterfaceC39214p<? super K, ? super V, ? extends E> interfaceC39214p) {
            this.f136835a = interfaceC39214p;
        }

        @Override // kotlin.collections.AbstractC35386j
        public int getSize() {
            return ConcurrentWeakMap.this.size();
        }

        @Override // kotlin.collections.AbstractC35386j, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean add(E e11) {
            C36843b.m151723e();
            throw new KotlinNothingValueException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        @NotNull
        public Iterator<E> iterator() {
            return ((C36832a) ConcurrentWeakMap.f136819c.get(ConcurrentWeakMap.this)).m151648g(this.f136835a);
        }
    }

    public ConcurrentWeakMap() {
        this(false, 1, null);
    }

    /* renamed from: m */
    public final synchronized V m151639m(K k11, V v11) {
        V v12;
        C36832a c36832aM151650j = (C36832a) f136819c.get(this);
        while (true) {
            K k12 = k11;
            V v13 = v11;
            v12 = (V) C36832a.m151644i(c36832aM151650j, k12, v13, null, 4, null);
            if (v12 == C36843b.f136861c) {
                c36832aM151650j = c36832aM151650j.m151650j();
                f136819c.set(this, c36832aM151650j);
                k11 = k12;
                v11 = v13;
            }
        }
        return v12;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    @Nullable
    public V remove(@Nullable Object obj) {
        if (obj == 0) {
            return null;
        }
        V vM151639m = (V) C36832a.m151644i((C36832a) f136819c.get(this), obj, null, null, 4, null);
        if (vM151639m == C36843b.f136861c) {
            vM151639m = m151639m(obj, null);
        }
        if (vM151639m != null) {
            f136818b.decrementAndGet(this);
        }
        return vM151639m;
    }

    public /* synthetic */ ConcurrentWeakMap(boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z11);
    }

    @Override // kotlin.collections.AbstractC35383i
    @NotNull
    /* renamed from: a */
    public Set<Map.Entry<K, V>> mo142565a() {
        return new C36834c(new InterfaceC39214p<K, V, Map.Entry<K, V>>() { // from class: kotlinx.coroutines.debug.internal.ConcurrentWeakMap$entries$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // q50.InterfaceC39214p
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke((ConcurrentWeakMap$entries$1<K, V>) obj, obj2);
            }

            @Override // q50.InterfaceC39214p
            @NotNull
            public final Map.Entry<K, V> invoke(@NotNull K k11, @NotNull V v11) {
                return new ConcurrentWeakMap.C36833b(k11, v11);
            }
        });
    }

    @Override // kotlin.collections.AbstractC35383i
    @NotNull
    /* renamed from: c */
    public Set<K> mo142566c() {
        return new C36834c(new InterfaceC39214p<K, V, K>() { // from class: kotlinx.coroutines.debug.internal.ConcurrentWeakMap$keys$1
            @Override // q50.InterfaceC39214p
            @NotNull
            public final K invoke(@NotNull K k11, @NotNull V v11) {
                return k11;
            }
        });
    }

    @Override // kotlin.collections.AbstractC35383i
    /* renamed from: d */
    public int mo142567d() {
        return f136818b.get(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    @Nullable
    public V get(@Nullable Object obj) {
        if (obj == null) {
            return null;
        }
        return (V) ((C36832a) f136819c.get(this)).m151646e(obj);
    }

    /* renamed from: k */
    public final void m151637k(C36848g<?> c36848g) {
        ((C36832a) f136819c.get(this)).m151645d(c36848g);
    }

    /* renamed from: l */
    public final void m151638l() {
        f136818b.decrementAndGet(this);
    }

    /* renamed from: n */
    public final void m151640n() throws InterruptedException {
        if (this.f136820a == null) {
            throw new IllegalStateException("Must be created with weakRefQueue = true");
        }
        while (true) {
            try {
                Reference<? extends K> referenceRemove = this.f136820a.remove();
                C35645f0.m144274n(referenceRemove, "null cannot be cast to non-null type kotlinx.coroutines.debug.internal.HashedWeakRef<*>");
                m151637k((C36848g) referenceRemove);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    @Override // kotlin.collections.AbstractC35383i, java.util.AbstractMap, java.util.Map
    @Nullable
    public V put(@NotNull K k11, @NotNull V v11) {
        V vM151639m = (V) C36832a.m151644i((C36832a) f136819c.get(this), k11, v11, null, 4, null);
        if (vM151639m == C36843b.f136861c) {
            vM151639m = m151639m(k11, v11);
        }
        if (vM151639m == null) {
            f136818b.incrementAndGet(this);
        }
        return vM151639m;
    }

    public ConcurrentWeakMap(boolean z11) {
        this.core = new C36832a(16);
        this.f136820a = z11 ? new ReferenceQueue<>() : null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Iterator<K> it = keySet().iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
    }
}
