package e90;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import p933rx.AbstractC39923l;
import p933rx.InterfaceC39631f;
import p933rx.Notification;
import p933rx.exceptions.CompositeException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e90.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C32794j<T> extends AbstractC39923l<T> {

    /* renamed from: m */
    public static final InterfaceC39631f<Object> f126414m = new a();

    /* renamed from: f */
    public final InterfaceC39631f<T> f126415f;

    /* renamed from: g */
    public final List<T> f126416g;

    /* renamed from: h */
    public final List<Throwable> f126417h;

    /* renamed from: i */
    public int f126418i;

    /* renamed from: j */
    public final CountDownLatch f126419j;

    /* renamed from: k */
    public volatile int f126420k;

    /* renamed from: l */
    public volatile Thread f126421l;

    public C32794j(long j11) {
        this(f126414m, j11);
    }

    /* renamed from: d0 */
    public final void m133321d0(T t11, T... tArr) {
        m133319b0(tArr.length + 1);
        m133310S(t11, 0);
        int i11 = 0;
        while (i11 < tArr.length) {
            T t12 = tArr[i11];
            i11++;
            m133310S(t12, i11);
        }
        this.f126416g.clear();
        this.f126420k = 0;
    }

    public C32794j(InterfaceC39631f<T> interfaceC39631f, long j11) {
        this.f126419j = new CountDownLatch(1);
        interfaceC39631f.getClass();
        this.f126415f = interfaceC39631f;
        if (j11 >= 0) {
            m162244E(j11);
        }
        this.f126416g = new ArrayList();
        this.f126417h = new ArrayList();
    }

    /* renamed from: j0 */
    public static <T> C32794j<T> m133299j0() {
        return new C32794j<>();
    }

    /* renamed from: k0 */
    public static <T> C32794j<T> m133300k0(long j11) {
        return new C32794j<>(j11);
    }

    /* renamed from: l0 */
    public static <T> C32794j<T> m133301l0(InterfaceC39631f<T> interfaceC39631f) {
        return new C32794j<>(interfaceC39631f);
    }

    /* renamed from: m0 */
    public static <T> C32794j<T> m133302m0(InterfaceC39631f<T> interfaceC39631f, long j11) {
        return new C32794j<>(interfaceC39631f, j11);
    }

    /* renamed from: n0 */
    public static <T> C32794j<T> m133303n0(AbstractC39923l<T> abstractC39923l) {
        return new C32794j<>((AbstractC39923l) abstractC39923l);
    }

    /* renamed from: C */
    public Thread m133304C() {
        return this.f126421l;
    }

    /* renamed from: H */
    public final int m133305H() {
        return this.f126420k;
    }

    /* renamed from: J */
    public void m133306J() {
        int i11 = this.f126418i;
        if (i11 == 0) {
            m133322e0("Not completed!");
        } else if (i11 > 1) {
            m133322e0("Completed multiple times: " + i11);
        }
    }

    /* renamed from: K */
    public void m133307K(Class<? extends Throwable> cls) {
        List<Throwable> list = this.f126417h;
        if (list.isEmpty()) {
            m133322e0("No errors");
            return;
        }
        if (list.size() > 1) {
            AssertionError assertionError = new AssertionError("Multiple errors: " + list.size());
            assertionError.initCause(new CompositeException(list));
            throw assertionError;
        }
        if (cls.isInstance(list.get(0))) {
            return;
        }
        AssertionError assertionError2 = new AssertionError("Exceptions differ; expected: " + cls + ", actual: " + list.get(0));
        assertionError2.initCause(list.get(0));
        throw assertionError2;
    }

    /* renamed from: M */
    public List<T> m133308M() {
        return this.f126416g;
    }

    /* renamed from: Q */
    public void m133309Q(Throwable th2) {
        List<Throwable> list = this.f126417h;
        if (list.isEmpty()) {
            m133322e0("No errors");
            return;
        }
        if (list.size() > 1) {
            m133322e0("Multiple errors");
            return;
        }
        if (th2.equals(list.get(0))) {
            return;
        }
        m133322e0("Exceptions differ; expected: " + th2 + ", actual: " + list.get(0));
    }

    /* renamed from: S */
    public final void m133310S(T t11, int i11) {
        T t12 = this.f126416g.get(i11);
        if (t11 == null) {
            if (t12 != null) {
                m133322e0("Value at index: " + i11 + " expected: [null] but was: [" + t12 + "]\n");
                return;
            }
            return;
        }
        if (t11.equals(t12)) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Value at index: ");
        sb2.append(i11);
        sb2.append(" expected: [");
        sb2.append(t11);
        sb2.append("] (");
        sb2.append(t11.getClass().getSimpleName());
        sb2.append(") but was: [");
        sb2.append(t12);
        sb2.append("] (");
        sb2.append(t12 != null ? t12.getClass().getSimpleName() : "null");
        sb2.append(")\n");
        m133322e0(sb2.toString());
    }

    /* renamed from: U */
    public void m133312U() {
        List<Throwable> list = this.f126417h;
        int i11 = this.f126418i;
        if (!list.isEmpty() || i11 > 0) {
            if (list.isEmpty()) {
                m133322e0("Found " + list.size() + " errors and " + i11 + " completion events instead of none");
                return;
            }
            if (list.size() == 1) {
                m133322e0("Found " + list.size() + " errors and " + i11 + " completion events instead of none");
                return;
            }
            m133322e0("Found " + list.size() + " errors and " + i11 + " completion events instead of none");
        }
    }

    /* renamed from: V */
    public void m133313V() {
        int size = this.f126416g.size();
        if (size != 0) {
            m133322e0("No onNext events expected yet some received: " + size);
        }
    }

    /* renamed from: W */
    public void m133314W() {
        int i11 = this.f126418i;
        if (i11 == 1) {
            m133322e0("Completed!");
        } else if (i11 > 1) {
            m133322e0("Completed multiple times: " + i11);
        }
    }

    /* renamed from: X */
    public void m133315X(List<T> list) {
        if (this.f126416g.size() != list.size()) {
            m133322e0("Number of items does not match. Provided: " + list.size() + "  Actual: " + this.f126416g.size() + ".\nProvided values: " + list + "\nActual values: " + this.f126416g + "\n");
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            m133310S(list.get(i11), i11);
        }
    }

    /* renamed from: Y */
    public void m133316Y() {
        if (this.f126417h.size() > 1) {
            m133322e0("Too many onError events: " + this.f126417h.size());
        }
        if (this.f126418i > 1) {
            m133322e0("Too many onCompleted events: " + this.f126418i);
        }
        if (this.f126418i == 1 && this.f126417h.size() == 1) {
            m133322e0("Received both an onError and onCompleted. Should be one or the other.");
        }
        if (this.f126418i == 0 && this.f126417h.isEmpty()) {
            m133322e0("No terminal events received.");
        }
    }

    /* renamed from: b0 */
    public void m133319b0(int i11) {
        int size = this.f126416g.size();
        if (size != i11) {
            m133322e0("Number of onNext events differ; expected: " + i11 + ", actual: " + size);
        }
    }

    /* renamed from: e0 */
    public final void m133322e0(String str) {
        StringBuilder sb2 = new StringBuilder(str.length() + 32);
        sb2.append(str);
        sb2.append(" (");
        int i11 = this.f126418i;
        sb2.append(i11);
        sb2.append(" completion");
        if (i11 != 1) {
            sb2.append('s');
        }
        sb2.append(')');
        if (!this.f126417h.isEmpty()) {
            int size = this.f126417h.size();
            sb2.append(" (+");
            sb2.append(size);
            sb2.append(" error");
            if (size != 1) {
                sb2.append('s');
            }
            sb2.append(')');
        }
        AssertionError assertionError = new AssertionError(sb2.toString());
        if (this.f126417h.isEmpty()) {
            throw assertionError;
        }
        if (this.f126417h.size() == 1) {
            assertionError.initCause(this.f126417h.get(0));
            throw assertionError;
        }
        assertionError.initCause(new CompositeException(this.f126417h));
        throw assertionError;
    }

    /* renamed from: f0 */
    public void m133323f0() throws InterruptedException {
        try {
            this.f126419j.await();
        } catch (InterruptedException e11) {
            throw new IllegalStateException("Interrupted", e11);
        }
    }

    /* renamed from: g0 */
    public void m133324g0(long j11, TimeUnit timeUnit) throws InterruptedException {
        try {
            this.f126419j.await(j11, timeUnit);
        } catch (InterruptedException e11) {
            throw new IllegalStateException("Interrupted", e11);
        }
    }

    /* renamed from: h0 */
    public void m133325h0(long j11, TimeUnit timeUnit) {
        try {
            if (this.f126419j.await(j11, timeUnit)) {
                return;
            }
            unsubscribe();
        } catch (InterruptedException unused) {
            unsubscribe();
        }
    }

    /* renamed from: i0 */
    public final boolean m133326i0(int i11, long j11, TimeUnit timeUnit) throws InterruptedException {
        while (j11 != 0 && this.f126420k < i11) {
            try {
                timeUnit.sleep(1L);
                j11--;
            } catch (InterruptedException e11) {
                throw new IllegalStateException("Interrupted", e11);
            }
        }
        return this.f126420k >= i11;
    }

    @Deprecated
    /* renamed from: o0 */
    public List<Notification<T>> m133327o0() {
        int i11 = this.f126418i;
        ArrayList arrayList = new ArrayList(i11 != 0 ? i11 : 1);
        for (int i12 = 0; i12 < i11; i12++) {
            arrayList.add(Notification.m160856b());
        }
        return arrayList;
    }

    @Override // p933rx.InterfaceC39631f
    public void onCompleted() {
        try {
            this.f126418i++;
            this.f126421l = Thread.currentThread();
            this.f126415f.onCompleted();
        } finally {
            this.f126419j.countDown();
        }
    }

    /* renamed from: q */
    public List<Throwable> m133329q() {
        return this.f126417h;
    }

    /* renamed from: z */
    public final int m133330z() {
        return this.f126418i;
    }

    /* renamed from: T */
    public void m133311T() {
        if (!m133329q().isEmpty()) {
            m133322e0("Unexpected onError events");
        }
    }

    /* renamed from: Z */
    public void m133317Z() {
        if (!isUnsubscribed()) {
            m133322e0("Not unsubscribed.");
        }
    }

    /* renamed from: a0 */
    public void m133318a0(T t11) {
        m133315X(Collections.singletonList(t11));
    }

    /* renamed from: c0 */
    public void m133320c0(T... tArr) {
        m133315X(Arrays.asList(tArr));
    }

    @Override // p933rx.InterfaceC39631f
    public void onError(Throwable th2) {
        try {
            this.f126421l = Thread.currentThread();
            this.f126417h.add(th2);
            this.f126415f.onError(th2);
        } finally {
            this.f126419j.countDown();
        }
    }

    @Override // p933rx.InterfaceC39631f
    public void onNext(T t11) {
        this.f126421l = Thread.currentThread();
        this.f126416g.add(t11);
        this.f126420k = this.f126416g.size();
        this.f126415f.onNext(t11);
    }

    /* renamed from: p0 */
    public void m133328p0(long j11) {
        m162244E(j11);
    }

    public C32794j(AbstractC39923l<T> abstractC39923l) {
        this(abstractC39923l, -1L);
    }

    public C32794j(InterfaceC39631f<T> interfaceC39631f) {
        this(interfaceC39631f, -1L);
    }

    public C32794j() {
        this(-1L);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: e90.j$a */
    public static class a implements InterfaceC39631f<Object> {
        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(Object obj) {
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
        }
    }
}
