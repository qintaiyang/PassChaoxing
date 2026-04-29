package io.reactivex.observers;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import io.reactivex.C34881y;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.VolatileSizeArrayList;
import io.reactivex.observers.BaseTestConsumer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import r40.InterfaceC39443r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class BaseTestConsumer<T, U extends BaseTestConsumer<T, U>> implements InterfaceC34340b {

    /* renamed from: d */
    public long f132055d;

    /* renamed from: e */
    public Thread f132056e;

    /* renamed from: f */
    public boolean f132057f;

    /* renamed from: g */
    public int f132058g;

    /* renamed from: h */
    public int f132059h;

    /* renamed from: i */
    public CharSequence f132060i;

    /* renamed from: j */
    public boolean f132061j;

    /* renamed from: b */
    public final List<T> f132053b = new VolatileSizeArrayList();

    /* renamed from: c */
    public final List<Throwable> f132054c = new VolatileSizeArrayList();

    /* renamed from: a */
    public final CountDownLatch f132052a = new CountDownLatch(1);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public enum TestWaitStrategy implements Runnable {
        SPIN { // from class: io.reactivex.observers.BaseTestConsumer.TestWaitStrategy.1
            @Override // io.reactivex.observers.BaseTestConsumer.TestWaitStrategy, java.lang.Runnable
            public void run() {
            }
        },
        YIELD { // from class: io.reactivex.observers.BaseTestConsumer.TestWaitStrategy.2
            @Override // io.reactivex.observers.BaseTestConsumer.TestWaitStrategy, java.lang.Runnable
            public void run() {
                Thread.yield();
            }
        },
        SLEEP_1MS { // from class: io.reactivex.observers.BaseTestConsumer.TestWaitStrategy.3
            @Override // io.reactivex.observers.BaseTestConsumer.TestWaitStrategy, java.lang.Runnable
            public void run() throws InterruptedException {
                TestWaitStrategy.sleep(1);
            }
        },
        SLEEP_10MS { // from class: io.reactivex.observers.BaseTestConsumer.TestWaitStrategy.4
            @Override // io.reactivex.observers.BaseTestConsumer.TestWaitStrategy, java.lang.Runnable
            public void run() throws InterruptedException {
                TestWaitStrategy.sleep(10);
            }
        },
        SLEEP_100MS { // from class: io.reactivex.observers.BaseTestConsumer.TestWaitStrategy.5
            @Override // io.reactivex.observers.BaseTestConsumer.TestWaitStrategy, java.lang.Runnable
            public void run() throws InterruptedException {
                TestWaitStrategy.sleep(100);
            }
        },
        SLEEP_1000MS { // from class: io.reactivex.observers.BaseTestConsumer.TestWaitStrategy.6
            @Override // io.reactivex.observers.BaseTestConsumer.TestWaitStrategy, java.lang.Runnable
            public void run() throws InterruptedException {
                TestWaitStrategy.sleep(1000);
            }
        };

        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        TestWaitStrategy() {
        }

        public static void sleep(int i11) throws InterruptedException {
            try {
                Thread.sleep(i11);
            } catch (InterruptedException e11) {
                throw new RuntimeException(e11);
            }
        }

        @Override // java.lang.Runnable
        public abstract void run();
    }

    /* renamed from: O */
    public final U m138524O() {
        this.f132061j = false;
        return this;
    }

    /* renamed from: n */
    public final U m138549n() {
        return (U) m138561z(0);
    }

    /* renamed from: p */
    public abstract U mo138551p();

    /* renamed from: s */
    public abstract U mo138554s();

    /* renamed from: w */
    public final U m138558w(InterfaceC39443r<T> interfaceC39443r) {
        m138560y(0, interfaceC39443r);
        if (this.f132053b.size() <= 1) {
            return this;
        }
        throw m138528S("Value present but other values as well");
    }

    /* renamed from: X */
    public static String m138509X(Object obj) {
        if (obj == null) {
            return "null";
        }
        return obj + " (class: " + obj.getClass().getSimpleName() + ")";
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x005d, code lost:
    
        if (r3 != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x005f, code lost:
    
        if (r2 != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0061, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x007b, code lost:
    
        throw m138528S("Fewer values received than expected (" + r1 + ")");
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0095, code lost:
    
        throw m138528S("More values received than expected (" + r1 + ")");
     */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final U m138510A(Iterable<? extends T> iterable) {
        Iterator<T> it = this.f132053b.iterator();
        Iterator<? extends T> it2 = iterable.iterator();
        int i11 = 0;
        while (true) {
            boolean zHasNext = it2.hasNext();
            boolean zHasNext2 = it.hasNext();
            if (!zHasNext2 || !zHasNext) {
                break;
            }
            T next = it2.next();
            T next2 = it.next();
            if (!C34394a.m138166c(next, next2)) {
                throw m138528S("Values at position " + i11 + " differ; expected: " + m138509X(next) + " but was: " + m138509X(next2));
            }
            i11++;
        }
    }

    /* renamed from: E */
    public final U m138514E(T... tArr) {
        int size = this.f132053b.size();
        if (size != tArr.length) {
            throw m138528S("Value count differs; expected: " + tArr.length + " " + Arrays.toString(tArr) + " but was: " + size + " " + this.f132053b);
        }
        for (int i11 = 0; i11 < size; i11++) {
            T t11 = this.f132053b.get(i11);
            T t12 = tArr[i11];
            if (!C34394a.m138166c(t12, t11)) {
                throw m138528S("Values at position " + i11 + " differ; expected: " + m138509X(t12) + " but was: " + m138509X(t11));
            }
        }
        return this;
    }

    /* renamed from: G */
    public final U m138516G() throws InterruptedException {
        if (this.f132052a.getCount() == 0) {
            return this;
        }
        this.f132052a.await();
        return this;
    }

    /* renamed from: H */
    public final boolean m138517H(long j11, TimeUnit timeUnit) throws InterruptedException {
        boolean z11 = this.f132052a.getCount() == 0 || this.f132052a.await(j11, timeUnit);
        this.f132061j = !z11;
        return z11;
    }

    /* renamed from: I */
    public final U m138518I(int i11) {
        return (U) m138520K(i11, TestWaitStrategy.SLEEP_10MS, 5000L);
    }

    /* renamed from: J */
    public final U m138519J(int i11, Runnable runnable) {
        return (U) m138520K(i11, runnable, 5000L);
    }

    /* renamed from: L */
    public final U m138521L(long j11, TimeUnit timeUnit) {
        try {
            if (this.f132052a.await(j11, timeUnit)) {
                return this;
            }
            this.f132061j = true;
            dispose();
            return this;
        } catch (InterruptedException e11) {
            dispose();
            throw ExceptionHelper.m138447f(e11);
        }
    }

    /* renamed from: P */
    public final long m138525P() {
        return this.f132055d;
    }

    /* renamed from: Q */
    public final int m138526Q() {
        return this.f132054c.size();
    }

    /* renamed from: R */
    public final List<Throwable> m138527R() {
        return this.f132054c;
    }

    /* renamed from: S */
    public final AssertionError m138528S(String str) {
        StringBuilder sb2 = new StringBuilder(str.length() + 64);
        sb2.append(str);
        sb2.append(" (");
        sb2.append("latch = ");
        sb2.append(this.f132052a.getCount());
        sb2.append(", ");
        sb2.append("values = ");
        sb2.append(this.f132053b.size());
        sb2.append(", ");
        sb2.append("errors = ");
        sb2.append(this.f132054c.size());
        sb2.append(", ");
        sb2.append("completions = ");
        sb2.append(this.f132055d);
        if (this.f132061j) {
            sb2.append(", timeout!");
        }
        if (isDisposed()) {
            sb2.append(", disposed!");
        }
        CharSequence charSequence = this.f132060i;
        if (charSequence != null) {
            sb2.append(", tag = ");
            sb2.append(charSequence);
        }
        sb2.append(')');
        AssertionError assertionError = new AssertionError(sb2.toString());
        if (!this.f132054c.isEmpty()) {
            if (this.f132054c.size() == 1) {
                assertionError.initCause(this.f132054c.get(0));
                return assertionError;
            }
            assertionError.initCause(new CompositeException(this.f132054c));
        }
        return assertionError;
    }

    /* renamed from: T */
    public final List<List<Object>> m138529T() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(m138534Z());
        arrayList.add(m138527R());
        ArrayList arrayList2 = new ArrayList();
        for (long j11 = 0; j11 < this.f132055d; j11++) {
            arrayList2.add(C34881y.m138798a());
        }
        arrayList.add(arrayList2);
        return arrayList;
    }

    /* renamed from: U */
    public final boolean m138530U() {
        return this.f132052a.getCount() == 0;
    }

    /* renamed from: V */
    public final boolean m138531V() {
        return this.f132061j;
    }

    /* renamed from: W */
    public final Thread m138532W() {
        return this.f132056e;
    }

    /* renamed from: Y */
    public final int m138533Y() {
        return this.f132053b.size();
    }

    /* renamed from: Z */
    public final List<T> m138534Z() {
        return this.f132053b;
    }

    /* renamed from: a */
    public final U m138535a() {
        long j11 = this.f132055d;
        if (j11 == 0) {
            throw m138528S("Not completed");
        }
        if (j11 <= 1) {
            return this;
        }
        throw m138528S("Multiple completions: " + j11);
    }

    /* renamed from: a0 */
    public final U m138536a0(CharSequence charSequence) {
        this.f132060i = charSequence;
        return this;
    }

    /* renamed from: e */
    public final U m138540e(InterfaceC39443r<Throwable> interfaceC39443r) {
        int size = this.f132054c.size();
        if (size == 0) {
            throw m138528S("No errors");
        }
        Iterator<Throwable> it = this.f132054c.iterator();
        while (it.hasNext()) {
            try {
                if (interfaceC39443r.test(it.next())) {
                    if (size == 1) {
                        return this;
                    }
                    throw m138528S("Error present but other errors as well");
                }
            } catch (Exception e11) {
                throw ExceptionHelper.m138447f(e11);
            }
        }
        throw m138528S("Error not present");
    }

    /* renamed from: f */
    public final U m138541f(String str) {
        int size = this.f132054c.size();
        if (size == 0) {
            throw m138528S("No errors");
        }
        if (size != 1) {
            throw m138528S("Multiple errors");
        }
        String message = this.f132054c.get(0).getMessage();
        if (C34394a.m138166c(str, message)) {
            return this;
        }
        throw m138528S("Error message differs; exptected: " + str + " but was: " + message);
    }

    /* renamed from: j */
    public final U m138545j(T t11) {
        int size = this.f132053b.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (C34394a.m138166c(this.f132053b.get(i11), t11)) {
                throw m138528S("Value at position " + i11 + " is equal to " + m138509X(t11) + "; Expected them to be different");
            }
        }
        return this;
    }

    /* renamed from: k */
    public final U m138546k(InterfaceC39443r<? super T> interfaceC39443r) {
        int size = this.f132053b.size();
        for (int i11 = 0; i11 < size; i11++) {
            try {
                if (interfaceC39443r.test(this.f132053b.get(i11))) {
                    throw m138528S("Value at position " + i11 + " matches predicate " + interfaceC39443r.toString() + ", which was not expected.");
                }
            } catch (Exception e11) {
                throw ExceptionHelper.m138447f(e11);
            }
        }
        return this;
    }

    /* renamed from: l */
    public final U m138547l() {
        if (this.f132054c.size() == 0) {
            return this;
        }
        throw m138528S("Error(s) present: " + this.f132054c);
    }

    /* renamed from: m */
    public final U m138548m() {
        if (this.f132061j) {
            throw m138528S("Timeout?!");
        }
        return this;
    }

    /* renamed from: o */
    public final U m138550o() {
        long j11 = this.f132055d;
        if (j11 == 1) {
            throw m138528S("Completed!");
        }
        if (j11 <= 1) {
            return this;
        }
        throw m138528S("Multiple completions: " + j11);
    }

    /* renamed from: q */
    public final U m138552q() {
        if (this.f132052a.getCount() != 0) {
            return this;
        }
        throw m138528S("Subscriber terminated!");
    }

    /* renamed from: t */
    public final U m138555t() {
        if (this.f132052a.getCount() != 0) {
            throw m138528S("Subscriber still running!");
        }
        long j11 = this.f132055d;
        if (j11 > 1) {
            throw m138528S("Terminated with multiple completions: " + j11);
        }
        int size = this.f132054c.size();
        if (size > 1) {
            throw m138528S("Terminated with multiple errors: " + size);
        }
        if (j11 == 0 || size == 0) {
            return this;
        }
        throw m138528S("Terminated with multiple completions and errors: " + j11);
    }

    /* renamed from: u */
    public final U m138556u() {
        if (this.f132061j) {
            return this;
        }
        throw m138528S("No timeout?!");
    }

    /* renamed from: v */
    public final U m138557v(T t11) {
        if (this.f132053b.size() != 1) {
            throw m138528S("expected: " + m138509X(t11) + " but was: " + this.f132053b);
        }
        T t12 = this.f132053b.get(0);
        if (C34394a.m138166c(t11, t12)) {
            return this;
        }
        throw m138528S("expected: " + m138509X(t11) + " but was: " + m138509X(t12));
    }

    /* renamed from: x */
    public final U m138559x(int i11, T t11) {
        int size = this.f132053b.size();
        if (size == 0) {
            throw m138528S("No values");
        }
        if (i11 >= size) {
            throw m138528S("Invalid index: " + i11);
        }
        T t12 = this.f132053b.get(i11);
        if (C34394a.m138166c(t11, t12)) {
            return this;
        }
        throw m138528S("expected: " + m138509X(t11) + " but was: " + m138509X(t12));
    }

    /* renamed from: y */
    public final U m138560y(int i11, InterfaceC39443r<T> interfaceC39443r) {
        if (this.f132053b.size() == 0) {
            throw m138528S("No values");
        }
        if (i11 >= this.f132053b.size()) {
            throw m138528S("Invalid index: " + i11);
        }
        try {
            if (interfaceC39443r.test(this.f132053b.get(i11))) {
                return this;
            }
            throw m138528S("Value not present");
        } catch (Exception e11) {
            throw ExceptionHelper.m138447f(e11);
        }
    }

    /* renamed from: z */
    public final U m138561z(int i11) {
        int size = this.f132053b.size();
        if (size == i11) {
            return this;
        }
        throw m138528S("Value counts differ; expected: " + i11 + " but was: " + size);
    }

    /* renamed from: B */
    public final U m138511B(Iterable<? extends T> iterable) {
        return (U) mo138554s().m138510A(iterable).m138547l().m138550o();
    }

    /* renamed from: C */
    public final U m138512C(Collection<? extends T> collection) {
        if (collection.isEmpty()) {
            m138549n();
            return this;
        }
        for (T t11 : this.f132053b) {
            if (!collection.contains(t11)) {
                throw m138528S("Value not in the expected collection: " + m138509X(t11));
            }
        }
        return this;
    }

    /* renamed from: D */
    public final U m138513D(Collection<? extends T> collection) {
        return (U) mo138554s().m138512C(collection).m138547l().m138550o();
    }

    /* renamed from: F */
    public final U m138515F(T... tArr) {
        return (U) mo138554s().m138514E(tArr).m138547l().m138550o();
    }

    /* renamed from: K */
    public final U m138520K(int i11, Runnable runnable, long j11) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (true) {
            if (j11 > 0 && System.currentTimeMillis() - jCurrentTimeMillis >= j11) {
                this.f132061j = true;
                return this;
            }
            if (this.f132052a.getCount() == 0 || this.f132053b.size() >= i11) {
                break;
            }
            runnable.run();
        }
        return this;
    }

    /* renamed from: M */
    public final boolean m138522M() {
        try {
            m138516G();
            return true;
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return false;
        }
    }

    /* renamed from: N */
    public final boolean m138523N(long j11, TimeUnit timeUnit) {
        try {
            return m138517H(j11, timeUnit);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return false;
        }
    }

    /* renamed from: b */
    public final U m138537b() {
        return (U) mo138554s().m138549n().m138547l().m138550o();
    }

    /* renamed from: c */
    public final U m138538c(Class<? extends Throwable> cls) {
        return (U) m138540e(Functions.m138131l(cls));
    }

    /* renamed from: d */
    public final U m138539d(Throwable th2) {
        return (U) m138540e(Functions.m138128i(th2));
    }

    /* renamed from: g */
    public final U m138542g(Class<? extends Throwable> cls, T... tArr) {
        return (U) mo138554s().m138514E(tArr).m138538c(cls).m138550o();
    }

    /* renamed from: h */
    public final U m138543h(InterfaceC39443r<Throwable> interfaceC39443r, T... tArr) {
        return (U) mo138554s().m138514E(tArr).m138540e(interfaceC39443r).m138550o();
    }

    /* renamed from: i */
    public final U m138544i(Class<? extends Throwable> cls, String str, T... tArr) {
        return (U) mo138554s().m138514E(tArr).m138538c(cls).m138541f(str).m138550o();
    }

    /* renamed from: r */
    public final U m138553r(T... tArr) {
        return (U) mo138554s().m138514E(tArr).m138547l().m138535a();
    }
}
