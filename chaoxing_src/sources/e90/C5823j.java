package e90;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import p336rx.AbstractC7140l;
import p336rx.InterfaceC6848f;
import p336rx.Notification;
import p336rx.exceptions.CompositeException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e90.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C5823j<T> extends AbstractC7140l<T> {

    /* renamed from: m */
    public static final InterfaceC6848f<Object> f18273m = new a();

    /* renamed from: f */
    public final InterfaceC6848f<T> f18274f;

    /* renamed from: g */
    public final List<T> f18275g;

    /* renamed from: h */
    public final List<Throwable> f18276h;

    /* renamed from: i */
    public int f18277i;

    /* renamed from: j */
    public final CountDownLatch f18278j;

    /* renamed from: k */
    public volatile int f18279k;

    /* renamed from: l */
    public volatile Thread f18280l;

    public C5823j(long j9) {
        this(f18273m, j9);
    }

    /* renamed from: d0 */
    public final void m19634d0(T t9, T... tArr) {
        m19632b0(tArr.length + 1);
        m19623S(t9, 0);
        int i9 = 0;
        while (i9 < tArr.length) {
            T t10 = tArr[i9];
            i9++;
            m19623S(t10, i9);
        }
        this.f18275g.clear();
        this.f18279k = 0;
    }

    public C5823j(InterfaceC6848f<T> interfaceC6848f, long j9) {
        this.f18278j = new CountDownLatch(1);
        interfaceC6848f.getClass();
        this.f18274f = interfaceC6848f;
        if (j9 >= 0) {
            m23798E(j9);
        }
        this.f18275g = new ArrayList();
        this.f18276h = new ArrayList();
    }

    /* renamed from: j0 */
    public static <T> C5823j<T> m19612j0() {
        return new C5823j<>();
    }

    /* renamed from: k0 */
    public static <T> C5823j<T> m19613k0(long j9) {
        return new C5823j<>(j9);
    }

    /* renamed from: l0 */
    public static <T> C5823j<T> m19614l0(InterfaceC6848f<T> interfaceC6848f) {
        return new C5823j<>(interfaceC6848f);
    }

    /* renamed from: m0 */
    public static <T> C5823j<T> m19615m0(InterfaceC6848f<T> interfaceC6848f, long j9) {
        return new C5823j<>(interfaceC6848f, j9);
    }

    /* renamed from: n0 */
    public static <T> C5823j<T> m19616n0(AbstractC7140l<T> abstractC7140l) {
        return new C5823j<>((AbstractC7140l) abstractC7140l);
    }

    /* renamed from: C */
    public Thread m19617C() {
        return this.f18280l;
    }

    /* renamed from: H */
    public final int m19618H() {
        return this.f18279k;
    }

    /* renamed from: J */
    public void m19619J() {
        int i9 = this.f18277i;
        if (i9 == 0) {
            m19635e0("Not completed!");
        } else if (i9 > 1) {
            m19635e0("Completed multiple times: " + i9);
        }
    }

    /* renamed from: K */
    public void m19620K(Class<? extends Throwable> cls) {
        List<Throwable> list = this.f18276h;
        if (list.isEmpty()) {
            m19635e0("No errors");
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
    public List<T> m19621M() {
        return this.f18275g;
    }

    /* renamed from: Q */
    public void m19622Q(Throwable th) {
        List<Throwable> list = this.f18276h;
        if (list.isEmpty()) {
            m19635e0("No errors");
            return;
        }
        if (list.size() > 1) {
            m19635e0("Multiple errors");
            return;
        }
        if (th.equals(list.get(0))) {
            return;
        }
        m19635e0("Exceptions differ; expected: " + th + ", actual: " + list.get(0));
    }

    /* renamed from: S */
    public final void m19623S(T t9, int i9) {
        T t10 = this.f18275g.get(i9);
        if (t9 == null) {
            if (t10 != null) {
                m19635e0("Value at index: " + i9 + " expected: [null] but was: [" + t10 + "]\n");
                return;
            }
            return;
        }
        if (t9.equals(t10)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Value at index: ");
        sb.append(i9);
        sb.append(" expected: [");
        sb.append(t9);
        sb.append("] (");
        sb.append(t9.getClass().getSimpleName());
        sb.append(") but was: [");
        sb.append(t10);
        sb.append("] (");
        sb.append(t10 != null ? t10.getClass().getSimpleName() : "null");
        sb.append(")\n");
        m19635e0(sb.toString());
    }

    /* renamed from: U */
    public void m19625U() {
        List<Throwable> list = this.f18276h;
        int i9 = this.f18277i;
        if (!list.isEmpty() || i9 > 0) {
            if (list.isEmpty()) {
                m19635e0("Found " + list.size() + " errors and " + i9 + " completion events instead of none");
                return;
            }
            if (list.size() == 1) {
                m19635e0("Found " + list.size() + " errors and " + i9 + " completion events instead of none");
                return;
            }
            m19635e0("Found " + list.size() + " errors and " + i9 + " completion events instead of none");
        }
    }

    /* renamed from: V */
    public void m19626V() {
        int size = this.f18275g.size();
        if (size != 0) {
            m19635e0("No onNext events expected yet some received: " + size);
        }
    }

    /* renamed from: W */
    public void m19627W() {
        int i9 = this.f18277i;
        if (i9 == 1) {
            m19635e0("Completed!");
        } else if (i9 > 1) {
            m19635e0("Completed multiple times: " + i9);
        }
    }

    /* renamed from: X */
    public void m19628X(List<T> list) {
        if (this.f18275g.size() != list.size()) {
            m19635e0("Number of items does not match. Provided: " + list.size() + "  Actual: " + this.f18275g.size() + ".\nProvided values: " + list + "\nActual values: " + this.f18275g + "\n");
        }
        for (int i9 = 0; i9 < list.size(); i9++) {
            m19623S(list.get(i9), i9);
        }
    }

    /* renamed from: Y */
    public void m19629Y() {
        if (this.f18276h.size() > 1) {
            m19635e0("Too many onError events: " + this.f18276h.size());
        }
        if (this.f18277i > 1) {
            m19635e0("Too many onCompleted events: " + this.f18277i);
        }
        if (this.f18277i == 1 && this.f18276h.size() == 1) {
            m19635e0("Received both an onError and onCompleted. Should be one or the other.");
        }
        if (this.f18277i == 0 && this.f18276h.isEmpty()) {
            m19635e0("No terminal events received.");
        }
    }

    /* renamed from: b0 */
    public void m19632b0(int i9) {
        int size = this.f18275g.size();
        if (size != i9) {
            m19635e0("Number of onNext events differ; expected: " + i9 + ", actual: " + size);
        }
    }

    /* renamed from: e0 */
    public final void m19635e0(String str) {
        StringBuilder sb = new StringBuilder(str.length() + 32);
        sb.append(str);
        sb.append(" (");
        int i9 = this.f18277i;
        sb.append(i9);
        sb.append(" completion");
        if (i9 != 1) {
            sb.append('s');
        }
        sb.append(')');
        if (!this.f18276h.isEmpty()) {
            int size = this.f18276h.size();
            sb.append(" (+");
            sb.append(size);
            sb.append(" error");
            if (size != 1) {
                sb.append('s');
            }
            sb.append(')');
        }
        AssertionError assertionError = new AssertionError(sb.toString());
        if (this.f18276h.isEmpty()) {
            throw assertionError;
        }
        if (this.f18276h.size() == 1) {
            assertionError.initCause(this.f18276h.get(0));
            throw assertionError;
        }
        assertionError.initCause(new CompositeException(this.f18276h));
        throw assertionError;
    }

    /* renamed from: f0 */
    public void m19636f0() throws InterruptedException {
        try {
            this.f18278j.await();
        } catch (InterruptedException e10) {
            throw new IllegalStateException("Interrupted", e10);
        }
    }

    /* renamed from: g0 */
    public void m19637g0(long j9, TimeUnit timeUnit) throws InterruptedException {
        try {
            this.f18278j.await(j9, timeUnit);
        } catch (InterruptedException e10) {
            throw new IllegalStateException("Interrupted", e10);
        }
    }

    /* renamed from: h0 */
    public void m19638h0(long j9, TimeUnit timeUnit) {
        try {
            if (this.f18278j.await(j9, timeUnit)) {
                return;
            }
            unsubscribe();
        } catch (InterruptedException unused) {
            unsubscribe();
        }
    }

    /* renamed from: i0 */
    public final boolean m19639i0(int i9, long j9, TimeUnit timeUnit) throws InterruptedException {
        while (j9 != 0 && this.f18279k < i9) {
            try {
                timeUnit.sleep(1L);
                j9--;
            } catch (InterruptedException e10) {
                throw new IllegalStateException("Interrupted", e10);
            }
        }
        return this.f18279k >= i9;
    }

    @Deprecated
    /* renamed from: o0 */
    public List<Notification<T>> m19640o0() {
        int i9 = this.f18277i;
        ArrayList arrayList = new ArrayList(i9 != 0 ? i9 : 1);
        for (int i10 = 0; i10 < i9; i10++) {
            arrayList.add(Notification.m22410b());
        }
        return arrayList;
    }

    @Override // p336rx.InterfaceC6848f
    public void onCompleted() {
        try {
            this.f18277i++;
            this.f18280l = Thread.currentThread();
            this.f18274f.onCompleted();
        } finally {
            this.f18278j.countDown();
        }
    }

    /* renamed from: q */
    public List<Throwable> m19642q() {
        return this.f18276h;
    }

    /* renamed from: z */
    public final int m19643z() {
        return this.f18277i;
    }

    /* renamed from: T */
    public void m19624T() {
        if (!m19642q().isEmpty()) {
            m19635e0("Unexpected onError events");
        }
    }

    /* renamed from: Z */
    public void m19630Z() {
        if (!isUnsubscribed()) {
            m19635e0("Not unsubscribed.");
        }
    }

    /* renamed from: a0 */
    public void m19631a0(T t9) {
        m19628X(Collections.singletonList(t9));
    }

    /* renamed from: c0 */
    public void m19633c0(T... tArr) {
        m19628X(Arrays.asList(tArr));
    }

    @Override // p336rx.InterfaceC6848f
    public void onError(Throwable th) {
        try {
            this.f18280l = Thread.currentThread();
            this.f18276h.add(th);
            this.f18274f.onError(th);
        } finally {
            this.f18278j.countDown();
        }
    }

    @Override // p336rx.InterfaceC6848f
    public void onNext(T t9) {
        this.f18280l = Thread.currentThread();
        this.f18275g.add(t9);
        this.f18279k = this.f18275g.size();
        this.f18274f.onNext(t9);
    }

    /* renamed from: p0 */
    public void m19641p0(long j9) {
        m23798E(j9);
    }

    public C5823j(AbstractC7140l<T> abstractC7140l) {
        this(abstractC7140l, -1L);
    }

    public C5823j(InterfaceC6848f<T> interfaceC6848f) {
        this(interfaceC6848f, -1L);
    }

    public C5823j() {
        this(-1L);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: e90.j$a */
    public static class a implements InterfaceC6848f<Object> {
        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(Object obj) {
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
        }
    }
}
