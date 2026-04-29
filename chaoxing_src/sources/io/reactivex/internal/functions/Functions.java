package io.reactivex.internal.functions;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34354h0;
import io.reactivex.C34881y;
import io.reactivex.exceptions.OnErrorNotImplementedException;
import io.reactivex.schedulers.C34866d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Subscription;
import r40.InterfaceC39426a;
import r40.InterfaceC39427b;
import r40.InterfaceC39428c;
import r40.InterfaceC39430e;
import r40.InterfaceC39432g;
import r40.InterfaceC39433h;
import r40.InterfaceC39434i;
import r40.InterfaceC39435j;
import r40.InterfaceC39436k;
import r40.InterfaceC39437l;
import r40.InterfaceC39438m;
import r40.InterfaceC39439n;
import r40.InterfaceC39440o;
import r40.InterfaceC39442q;
import r40.InterfaceC39443r;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class Functions {

    /* renamed from: a */
    public static final InterfaceC39440o<Object, Object> f129855a = new C34390w();

    /* renamed from: b */
    public static final Runnable f129856b = new RunnableC34385r();

    /* renamed from: c */
    public static final InterfaceC39426a f129857c = new C34382o();

    /* renamed from: d */
    public static final InterfaceC39432g<Object> f129858d = new C34383p();

    /* renamed from: e */
    public static final InterfaceC39432g<Throwable> f129859e = new C34387t();

    /* renamed from: f */
    public static final InterfaceC39432g<Throwable> f129860f = new C34368f0();

    /* renamed from: g */
    public static final InterfaceC39442q f129861g = new C34384q();

    /* renamed from: h */
    public static final InterfaceC39443r<Object> f129862h = new C34378k0();

    /* renamed from: i */
    public static final InterfaceC39443r<Object> f129863i = new C34388u();

    /* renamed from: j */
    public static final Callable<Object> f129864j = new CallableC34366e0();

    /* renamed from: k */
    public static final Comparator<Object> f129865k = new C34358a0();

    /* renamed from: l */
    public static final InterfaceC39432g<Subscription> f129866l = new C34393z();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public enum HashSetCallable implements Callable<Set<Object>> {
        INSTANCE;

        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Set<Object> call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            Set<Object> setCall2 = call2();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return setCall2;
        }

        HashSetCallable() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: call, reason: avoid collision after fix types in other method */
        public Set<Object> call2() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            HashSet hashSet = new HashSet();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return hashSet;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum NaturalComparator implements Comparator<Object> {
        INSTANCE;

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo(obj2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.functions.Functions$a */
    public static final class C34357a<T> implements InterfaceC39432g<T> {

        /* renamed from: a */
        public final InterfaceC39426a f129867a;

        @Override // r40.InterfaceC39432g
        public void accept(T t11) throws Exception {
            this.f129867a.run();
        }

        public C34357a(InterfaceC39426a interfaceC39426a) {
            this.f129867a = interfaceC39426a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.functions.Functions$a0 */
    public static final class C34358a0 implements Comparator<Object> {
        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo(obj2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.functions.Functions$b0 */
    public static final class C34360b0<T> implements InterfaceC39426a {

        /* renamed from: a */
        public final InterfaceC39432g<? super C34881y<T>> f129869a;

        @Override // r40.InterfaceC39426a
        public void run() throws Exception {
            this.f129869a.accept(C34881y.m138798a());
        }

        public C34360b0(InterfaceC39432g<? super C34881y<T>> interfaceC39432g) {
            this.f129869a = interfaceC39432g;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.functions.Functions$c0 */
    public static final class C34362c0<T> implements InterfaceC39432g<Throwable> {

        /* renamed from: a */
        public final InterfaceC39432g<? super C34881y<T>> f129871a;

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            this.f129871a.accept(C34881y.m138799b(th2));
        }

        public C34362c0(InterfaceC39432g<? super C34881y<T>> interfaceC39432g) {
            this.f129871a = interfaceC39432g;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.functions.Functions$d0 */
    public static final class C34364d0<T> implements InterfaceC39432g<T> {

        /* renamed from: a */
        public final InterfaceC39432g<? super C34881y<T>> f129873a;

        @Override // r40.InterfaceC39432g
        public void accept(T t11) throws Exception {
            this.f129873a.accept(C34881y.m138800c(t11));
        }

        public C34364d0(InterfaceC39432g<? super C34881y<T>> interfaceC39432g) {
            this.f129873a = interfaceC39432g;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.functions.Functions$f0 */
    public static final class C34368f0 implements InterfaceC39432g<Throwable> {
        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) {
            C41128a.m166350Y(new OnErrorNotImplementedException(th2));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.functions.Functions$g0 */
    public static final class C34370g0<T> implements InterfaceC39440o<T, C34866d<T>> {

        /* renamed from: a */
        public final TimeUnit f129877a;

        /* renamed from: b */
        public final AbstractC34354h0 f129878b;

        @Override // r40.InterfaceC39440o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C34866d<T> apply(T t11) throws Exception {
            return new C34866d<>(t11, this.f129878b.mo137965e(this.f129877a), this.f129877a);
        }

        public C34370g0(TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
            this.f129877a = timeUnit;
            this.f129878b = abstractC34354h0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.functions.Functions$h0 */
    public static final class C34372h0<K, T> implements InterfaceC39427b<Map<K, T>, T> {

        /* renamed from: a */
        public final InterfaceC39440o<? super T, ? extends K> f129880a;

        @Override // r40.InterfaceC39427b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Map<K, T> map, T t11) throws Exception {
            map.put(this.f129880a.apply(t11), t11);
        }

        public C34372h0(InterfaceC39440o<? super T, ? extends K> interfaceC39440o) {
            this.f129880a = interfaceC39440o;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.functions.Functions$i0 */
    public static final class C34374i0<K, V, T> implements InterfaceC39427b<Map<K, V>, T> {

        /* renamed from: a */
        public final InterfaceC39440o<? super T, ? extends V> f129882a;

        /* renamed from: b */
        public final InterfaceC39440o<? super T, ? extends K> f129883b;

        @Override // r40.InterfaceC39427b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Map<K, V> map, T t11) throws Exception {
            map.put(this.f129883b.apply(t11), this.f129882a.apply(t11));
        }

        public C34374i0(InterfaceC39440o<? super T, ? extends V> interfaceC39440o, InterfaceC39440o<? super T, ? extends K> interfaceC39440o2) {
            this.f129882a = interfaceC39440o;
            this.f129883b = interfaceC39440o2;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.reactivex.internal.functions.Functions$j */
    public static final class CallableC34375j<T> implements Callable<List<T>> {
        final int capacity;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Object call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<T> listCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listCall;
        }

        public CallableC34375j(int i11) {
            this.capacity = i11;
        }

        @Override // java.util.concurrent.Callable
        public List<T> call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList(this.capacity);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.functions.Functions$j0 */
    public static final class C34376j0<K, V, T> implements InterfaceC39427b<Map<K, Collection<V>>, T> {

        /* renamed from: a */
        public final InterfaceC39440o<? super K, ? extends Collection<? super V>> f129884a;

        /* renamed from: b */
        public final InterfaceC39440o<? super T, ? extends V> f129885b;

        /* renamed from: c */
        public final InterfaceC39440o<? super T, ? extends K> f129886c;

        @Override // r40.InterfaceC39427b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Map<K, Collection<V>> map, T t11) throws Exception {
            K kApply = this.f129886c.apply(t11);
            Collection<? super V> collectionApply = (Collection) map.get(kApply);
            if (collectionApply == null) {
                collectionApply = this.f129884a.apply(kApply);
                map.put(kApply, collectionApply);
            }
            collectionApply.add(this.f129885b.apply(t11));
        }

        public C34376j0(InterfaceC39440o<? super K, ? extends Collection<? super V>> interfaceC39440o, InterfaceC39440o<? super T, ? extends V> interfaceC39440o2, InterfaceC39440o<? super T, ? extends K> interfaceC39440o3) {
            this.f129884a = interfaceC39440o;
            this.f129885b = interfaceC39440o2;
            this.f129886c = interfaceC39440o3;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.functions.Functions$k */
    public static final class C34377k<T> implements InterfaceC39443r<T> {

        /* renamed from: a */
        public final InterfaceC39430e f129887a;

        @Override // r40.InterfaceC39443r
        public boolean test(T t11) throws Exception {
            return !this.f129887a.getAsBoolean();
        }

        public C34377k(InterfaceC39430e interfaceC39430e) {
            this.f129887a = interfaceC39430e;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.functions.Functions$k0 */
    public static final class C34378k0 implements InterfaceC39443r<Object> {
        @Override // r40.InterfaceC39443r
        public boolean test(Object obj) {
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.functions.Functions$l */
    public static class C34379l implements InterfaceC39432g<Subscription> {

        /* renamed from: a */
        public final int f129888a;

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Subscription subscription) throws Exception {
            subscription.request(this.f129888a);
        }

        public C34379l(int i11) {
            this.f129888a = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.functions.Functions$m */
    public static final class C34380m<T, U> implements InterfaceC39440o<T, U> {

        /* renamed from: a */
        public final Class<U> f129889a;

        @Override // r40.InterfaceC39440o
        public U apply(T t11) throws Exception {
            return this.f129889a.cast(t11);
        }

        public C34380m(Class<U> cls) {
            this.f129889a = cls;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.functions.Functions$n */
    public static final class C34381n<T, U> implements InterfaceC39443r<T> {

        /* renamed from: a */
        public final Class<U> f129890a;

        @Override // r40.InterfaceC39443r
        public boolean test(T t11) throws Exception {
            return this.f129890a.isInstance(t11);
        }

        public C34381n(Class<U> cls) {
            this.f129890a = cls;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.functions.Functions$o */
    public static final class C34382o implements InterfaceC39426a {
        public String toString() {
            return "EmptyAction";
        }

        @Override // r40.InterfaceC39426a
        public void run() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.functions.Functions$p */
    public static final class C34383p implements InterfaceC39432g<Object> {
        public String toString() {
            return "EmptyConsumer";
        }

        @Override // r40.InterfaceC39432g
        public void accept(Object obj) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.reactivex.internal.functions.Functions$r */
    public static final class RunnableC34385r implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public String toString() {
            return "EmptyRunnable";
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.functions.Functions$s */
    public static final class C34386s<T> implements InterfaceC39443r<T> {

        /* renamed from: a */
        public final T f129891a;

        @Override // r40.InterfaceC39443r
        public boolean test(T t11) throws Exception {
            return C34394a.m138166c(t11, this.f129891a);
        }

        public C34386s(T t11) {
            this.f129891a = t11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.functions.Functions$u */
    public static final class C34388u implements InterfaceC39443r<Object> {
        @Override // r40.InterfaceC39443r
        public boolean test(Object obj) {
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.functions.Functions$v */
    public static final class C34389v implements InterfaceC39426a {

        /* renamed from: a */
        public final Future<?> f129892a;

        @Override // r40.InterfaceC39426a
        public void run() throws Exception {
            this.f129892a.get();
        }

        public C34389v(Future<?> future) {
            this.f129892a = future;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.functions.Functions$w */
    public static final class C34390w implements InterfaceC39440o<Object, Object> {
        public String toString() {
            return "IdentityFunction";
        }

        @Override // r40.InterfaceC39440o
        public Object apply(Object obj) {
            return obj;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.reactivex.internal.functions.Functions$x */
    public static final class CallableC34391x<T, U> implements Callable<U>, InterfaceC39440o<T, U> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final U value;

        public CallableC34391x(U u11) {
            this.value = u11;
        }

        @Override // r40.InterfaceC39440o
        public U apply(T t11) throws Exception {
            return this.value;
        }

        @Override // java.util.concurrent.Callable
        public U call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            U u11 = this.value;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return u11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.functions.Functions$y */
    public static final class C34392y<T> implements InterfaceC39440o<List<T>, List<T>> {

        /* renamed from: a */
        public final Comparator<? super T> f129893a;

        @Override // r40.InterfaceC39440o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<T> apply(List<T> list) {
            Collections.sort(list, this.f129893a);
            return list;
        }

        public C34392y(Comparator<? super T> comparator) {
            this.f129893a = comparator;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.functions.Functions$b */
    public static final class C34359b<T1, T2, R> implements InterfaceC39440o<Object[], R> {

        /* renamed from: a */
        public final InterfaceC39428c<? super T1, ? super T2, ? extends R> f129868a;

        @Override // r40.InterfaceC39440o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 2) {
                return this.f129868a.apply(objArr[0], objArr[1]);
            }
            throw new IllegalArgumentException("Array of size 2 expected but got " + objArr.length);
        }

        public C34359b(InterfaceC39428c<? super T1, ? super T2, ? extends R> interfaceC39428c) {
            this.f129868a = interfaceC39428c;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.functions.Functions$c */
    public static final class C34361c<T1, T2, T3, R> implements InterfaceC39440o<Object[], R> {

        /* renamed from: a */
        public final InterfaceC39433h<T1, T2, T3, R> f129870a;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // r40.InterfaceC39440o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 3) {
                return (R) this.f129870a.m160239a(objArr[0], objArr[1], objArr[2]);
            }
            throw new IllegalArgumentException("Array of size 3 expected but got " + objArr.length);
        }

        public C34361c(InterfaceC39433h<T1, T2, T3, R> interfaceC39433h) {
            this.f129870a = interfaceC39433h;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.functions.Functions$d */
    public static final class C34363d<T1, T2, T3, T4, R> implements InterfaceC39440o<Object[], R> {

        /* renamed from: a */
        public final InterfaceC39434i<T1, T2, T3, T4, R> f129872a;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // r40.InterfaceC39440o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 4) {
                return (R) this.f129872a.m160240a(objArr[0], objArr[1], objArr[2], objArr[3]);
            }
            throw new IllegalArgumentException("Array of size 4 expected but got " + objArr.length);
        }

        public C34363d(InterfaceC39434i<T1, T2, T3, T4, R> interfaceC39434i) {
            this.f129872a = interfaceC39434i;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.functions.Functions$e */
    public static final class C34365e<T1, T2, T3, T4, T5, R> implements InterfaceC39440o<Object[], R> {

        /* renamed from: a */
        public final InterfaceC39435j<T1, T2, T3, T4, T5, R> f129874a;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // r40.InterfaceC39440o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 5) {
                return (R) this.f129874a.m160241a(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4]);
            }
            throw new IllegalArgumentException("Array of size 5 expected but got " + objArr.length);
        }

        public C34365e(InterfaceC39435j<T1, T2, T3, T4, T5, R> interfaceC39435j) {
            this.f129874a = interfaceC39435j;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.reactivex.internal.functions.Functions$e0 */
    public static final class CallableC34366e0 implements Callable<Object> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.util.concurrent.Callable
        public Object call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.functions.Functions$f */
    public static final class C34367f<T1, T2, T3, T4, T5, T6, R> implements InterfaceC39440o<Object[], R> {

        /* renamed from: a */
        public final InterfaceC39436k<T1, T2, T3, T4, T5, T6, R> f129875a;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // r40.InterfaceC39440o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 6) {
                return (R) this.f129875a.m160242a(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5]);
            }
            throw new IllegalArgumentException("Array of size 6 expected but got " + objArr.length);
        }

        public C34367f(InterfaceC39436k<T1, T2, T3, T4, T5, T6, R> interfaceC39436k) {
            this.f129875a = interfaceC39436k;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.functions.Functions$g */
    public static final class C34369g<T1, T2, T3, T4, T5, T6, T7, R> implements InterfaceC39440o<Object[], R> {

        /* renamed from: a */
        public final InterfaceC39437l<T1, T2, T3, T4, T5, T6, T7, R> f129876a;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // r40.InterfaceC39440o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 7) {
                return (R) this.f129876a.m160243a(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5], objArr[6]);
            }
            throw new IllegalArgumentException("Array of size 7 expected but got " + objArr.length);
        }

        public C34369g(InterfaceC39437l<T1, T2, T3, T4, T5, T6, T7, R> interfaceC39437l) {
            this.f129876a = interfaceC39437l;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.functions.Functions$h */
    public static final class C34371h<T1, T2, T3, T4, T5, T6, T7, T8, R> implements InterfaceC39440o<Object[], R> {

        /* renamed from: a */
        public final InterfaceC39438m<T1, T2, T3, T4, T5, T6, T7, T8, R> f129879a;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // r40.InterfaceC39440o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 8) {
                return (R) this.f129879a.m160244a(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5], objArr[6], objArr[7]);
            }
            throw new IllegalArgumentException("Array of size 8 expected but got " + objArr.length);
        }

        public C34371h(InterfaceC39438m<T1, T2, T3, T4, T5, T6, T7, T8, R> interfaceC39438m) {
            this.f129879a = interfaceC39438m;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.functions.Functions$i */
    public static final class C34373i<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> implements InterfaceC39440o<Object[], R> {

        /* renamed from: a */
        public final InterfaceC39439n<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> f129881a;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // r40.InterfaceC39440o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 9) {
                return (R) this.f129881a.m160245a(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5], objArr[6], objArr[7], objArr[8]);
            }
            throw new IllegalArgumentException("Array of size 9 expected but got " + objArr.length);
        }

        public C34373i(InterfaceC39439n<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> interfaceC39439n) {
            this.f129881a = interfaceC39439n;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.functions.Functions$t */
    public static final class C34387t implements InterfaceC39432g<Throwable> {
        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) {
            C41128a.m166350Y(th2);
        }
    }

    /* renamed from: A */
    public static <T1, T2, T3, T4, T5, R> InterfaceC39440o<Object[], R> m138112A(InterfaceC39435j<T1, T2, T3, T4, T5, R> interfaceC39435j) {
        C34394a.m138170g(interfaceC39435j, "f is null");
        return new C34365e(interfaceC39435j);
    }

    /* renamed from: B */
    public static <T1, T2, T3, T4, T5, T6, R> InterfaceC39440o<Object[], R> m138113B(InterfaceC39436k<T1, T2, T3, T4, T5, T6, R> interfaceC39436k) {
        C34394a.m138170g(interfaceC39436k, "f is null");
        return new C34367f(interfaceC39436k);
    }

    /* renamed from: C */
    public static <T1, T2, T3, T4, T5, T6, T7, R> InterfaceC39440o<Object[], R> m138114C(InterfaceC39437l<T1, T2, T3, T4, T5, T6, T7, R> interfaceC39437l) {
        C34394a.m138170g(interfaceC39437l, "f is null");
        return new C34369g(interfaceC39437l);
    }

    /* renamed from: D */
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> InterfaceC39440o<Object[], R> m138115D(InterfaceC39438m<T1, T2, T3, T4, T5, T6, T7, T8, R> interfaceC39438m) {
        C34394a.m138170g(interfaceC39438m, "f is null");
        return new C34371h(interfaceC39438m);
    }

    /* renamed from: E */
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> InterfaceC39440o<Object[], R> m138116E(InterfaceC39439n<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> interfaceC39439n) {
        C34394a.m138170g(interfaceC39439n, "f is null");
        return new C34373i(interfaceC39439n);
    }

    /* renamed from: F */
    public static <T, K> InterfaceC39427b<Map<K, T>, T> m138117F(InterfaceC39440o<? super T, ? extends K> interfaceC39440o) {
        return new C34372h0(interfaceC39440o);
    }

    /* renamed from: G */
    public static <T, K, V> InterfaceC39427b<Map<K, V>, T> m138118G(InterfaceC39440o<? super T, ? extends K> interfaceC39440o, InterfaceC39440o<? super T, ? extends V> interfaceC39440o2) {
        return new C34374i0(interfaceC39440o2, interfaceC39440o);
    }

    /* renamed from: H */
    public static <T, K, V> InterfaceC39427b<Map<K, Collection<V>>, T> m138119H(InterfaceC39440o<? super T, ? extends K> interfaceC39440o, InterfaceC39440o<? super T, ? extends V> interfaceC39440o2, InterfaceC39440o<? super K, ? extends Collection<? super V>> interfaceC39440o3) {
        return new C34376j0(interfaceC39440o3, interfaceC39440o2, interfaceC39440o);
    }

    /* renamed from: a */
    public static <T> InterfaceC39432g<T> m138120a(InterfaceC39426a interfaceC39426a) {
        return new C34357a(interfaceC39426a);
    }

    /* renamed from: b */
    public static <T> InterfaceC39443r<T> m138121b() {
        return (InterfaceC39443r<T>) f129863i;
    }

    /* renamed from: c */
    public static <T> InterfaceC39443r<T> m138122c() {
        return (InterfaceC39443r<T>) f129862h;
    }

    /* renamed from: d */
    public static <T> InterfaceC39432g<T> m138123d(int i11) {
        return new C34379l(i11);
    }

    /* renamed from: e */
    public static <T, U> InterfaceC39440o<T, U> m138124e(Class<U> cls) {
        return new C34380m(cls);
    }

    /* renamed from: f */
    public static <T> Callable<List<T>> m138125f(int i11) {
        return new CallableC34375j(i11);
    }

    /* renamed from: g */
    public static <T> Callable<Set<T>> m138126g() {
        return HashSetCallable.INSTANCE;
    }

    /* renamed from: h */
    public static <T> InterfaceC39432g<T> m138127h() {
        return (InterfaceC39432g<T>) f129858d;
    }

    /* renamed from: i */
    public static <T> InterfaceC39443r<T> m138128i(T t11) {
        return new C34386s(t11);
    }

    /* renamed from: j */
    public static InterfaceC39426a m138129j(Future<?> future) {
        return new C34389v(future);
    }

    /* renamed from: k */
    public static <T> InterfaceC39440o<T, T> m138130k() {
        return (InterfaceC39440o<T, T>) f129855a;
    }

    /* renamed from: l */
    public static <T, U> InterfaceC39443r<T> m138131l(Class<U> cls) {
        return new C34381n(cls);
    }

    /* renamed from: m */
    public static <T> Callable<T> m138132m(T t11) {
        return new CallableC34391x(t11);
    }

    /* renamed from: n */
    public static <T, U> InterfaceC39440o<T, U> m138133n(U u11) {
        return new CallableC34391x(u11);
    }

    /* renamed from: o */
    public static <T> InterfaceC39440o<List<T>, List<T>> m138134o(Comparator<? super T> comparator) {
        return new C34392y(comparator);
    }

    /* renamed from: p */
    public static <T> Comparator<T> m138135p() {
        return NaturalComparator.INSTANCE;
    }

    /* renamed from: q */
    public static <T> Comparator<T> m138136q() {
        return (Comparator<T>) f129865k;
    }

    /* renamed from: r */
    public static <T> InterfaceC39426a m138137r(InterfaceC39432g<? super C34881y<T>> interfaceC39432g) {
        return new C34360b0(interfaceC39432g);
    }

    /* renamed from: s */
    public static <T> InterfaceC39432g<Throwable> m138138s(InterfaceC39432g<? super C34881y<T>> interfaceC39432g) {
        return new C34362c0(interfaceC39432g);
    }

    /* renamed from: t */
    public static <T> InterfaceC39432g<T> m138139t(InterfaceC39432g<? super C34881y<T>> interfaceC39432g) {
        return new C34364d0(interfaceC39432g);
    }

    /* renamed from: u */
    public static <T> Callable<T> m138140u() {
        return (Callable<T>) f129864j;
    }

    /* renamed from: v */
    public static <T> InterfaceC39443r<T> m138141v(InterfaceC39430e interfaceC39430e) {
        return new C34377k(interfaceC39430e);
    }

    /* renamed from: w */
    public static <T> InterfaceC39440o<T, C34866d<T>> m138142w(TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return new C34370g0(timeUnit, abstractC34354h0);
    }

    /* renamed from: x */
    public static <T1, T2, R> InterfaceC39440o<Object[], R> m138143x(InterfaceC39428c<? super T1, ? super T2, ? extends R> interfaceC39428c) {
        C34394a.m138170g(interfaceC39428c, "f is null");
        return new C34359b(interfaceC39428c);
    }

    /* renamed from: y */
    public static <T1, T2, T3, R> InterfaceC39440o<Object[], R> m138144y(InterfaceC39433h<T1, T2, T3, R> interfaceC39433h) {
        C34394a.m138170g(interfaceC39433h, "f is null");
        return new C34361c(interfaceC39433h);
    }

    /* renamed from: z */
    public static <T1, T2, T3, T4, R> InterfaceC39440o<Object[], R> m138145z(InterfaceC39434i<T1, T2, T3, T4, R> interfaceC39434i) {
        C34394a.m138170g(interfaceC39434i, "f is null");
        return new C34363d(interfaceC39434i);
    }

    public Functions() {
        throw new IllegalStateException("No instances!");
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.functions.Functions$z */
    public static final class C34393z implements InterfaceC39432g<Subscription> {
        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Subscription subscription) throws Exception {
            subscription.request(Long.MAX_VALUE);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.functions.Functions$q */
    public static final class C34384q implements InterfaceC39442q {
        @Override // r40.InterfaceC39442q
        public void accept(long j11) {
        }
    }
}
